package com.bytehonor.sdk.framework.lang.match;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

import com.bytehonor.sdk.framework.lang.constant.CharConstants;
import com.bytehonor.sdk.framework.lang.core.CollectionKit;
import com.bytehonor.sdk.framework.lang.core.StringKit;
import com.bytehonor.sdk.framework.lang.text.TextRemover;
import com.bytehonor.sdk.framework.lang.text.TextSlicer;
import com.bytehonor.sdk.framework.lang.text.TextSplitter;
import com.bytehonor.sdk.framework.lang.util.PatternKit;

/**
 * 文本关键词匹配：将输入拆成词项（term）集合后，与多组 {@link TermRule} 比较。
 *
 * <p>
 * 支持的字符类别见 {@link #prepare(String)} / {@link #terms(String)}：英文、数字、汉字及空格；
 * 英文与数字可混合为一段；纯汉字超过 {@value #CHINESE_MAX_LENGTH} 个字时会再切成更短片段参与匹配。
 * 参与匹配的词项长度下限为 {@value #TERM_MIN_LENGTH}。
 * </p>
 *
 * <p>
 * 规则（组间均为 OR，组内为 AND，与 {@link TermRule} 一致）：
 * </p>
 * <ol>
 * <li>先判断排除：任一排除组的词项全部出现在拆分结果中 → 整体不匹配；</li>
 * <li>再判断包含：任一包含组的词项全部出现 → 匹配成功；否则不匹配。</li>
 * </ol>
 *
 * @author lijianqiang
 */
public class TermMatcher {

    private enum TokenType {
        ALNUM,
        CHINESE,
        INVALID
    }

    private static final int TERM_MIN_LENGTH = 2;
    private static final int CHINESE_MAX_LENGTH = 4;

    private final int termMinLength;
    private final int chineseMaxLength;
    /**
     * 排除的条件, 满足一组就排除 or
     */
    private final List<TermRule> excluders;

    /**
     * 满足的条件, 满足一组就可以 or
     */
    private final List<TermRule> includers;
    
    private TermMatcher(int termMinLength, int chineseMaxLength) {
        this.termMinLength = termMinLength;
        this.chineseMaxLength = chineseMaxLength;
        this.excluders = new ArrayList<TermRule>();
        this.includers = new ArrayList<TermRule>();
    }

    public static TermMatcher plain() {
        return plain(TERM_MIN_LENGTH, CHINESE_MAX_LENGTH);
    }
    
    public static TermMatcher plain(int termMinLength, int chineseMaxLength) {
        return new TermMatcher(termMinLength, chineseMaxLength);
    }
    
    public TermMatcher exclude(String... terms) {
        Objects.requireNonNull(terms, "terms");

        this.excluders.add(TermRule.of(terms));
        return this;
    }

    public TermMatcher include(String... terms) {
        Objects.requireNonNull(terms, "terms");

        this.includers.add(TermRule.of(terms));
        return this;
    }

    public boolean match(String text) {
        if (StringKit.isEmpty(text)) {
            return false;
        }
        // 没有包含条件时，整体语义恒为“不匹配”
        if (CollectionKit.isEmpty(this.includers)) {
            return false;
        }

        final Set<String> terms = terms(text);
        if (CollectionKit.isEmpty(terms)) {
            return false;
        }

        if (doMatch(terms, this.excluders)) {
            return false;
        }
        return doMatch(terms, this.includers);
    }

    public List<TermRule> getExcluders() {
        return excluders;
    }

    public List<TermRule> getIncluders() {
        return includers;
    }

    @Override
    public String toString() {
        return "excluders:" + excluders.size() + ", includers:" + includers.size();
    }

    /**
     * <pre>
     * 全小写
     * 
     * 非中文按空格自然分割, 中文超过4个字的重新切割成4字以下的字块
     * </pre>
     * 
     * @param text
     * @return
     */
    public Set<String> terms(String text) {
        // 只保留 英文,数字,汉字,空格
        text = prepare(text);
        if (StringKit.isEmpty(text)) {
            return new HashSet<String>();
        }
        Set<String> raws = TextSplitter.toSet(text, CharConstants.BLANK);
        int size = raws.size();
        Set<String> result = new HashSet<String>(size * 10);
        for (String raw : raws) {
            if (raw.length() < termMinLength) {
                continue;
            }
            TokenType type = tokenType(raw);
            if (type == TokenType.ALNUM) {
                result.add(raw); // 英文、数字、英文数字, 直接使用
                continue;
            }
            if (type == TokenType.CHINESE) {
                addChineseParts(raw, result); // 汉字块二次分割
                continue;
            }
        }
        return result;
    }

    private static TokenType tokenType(String raw) {
        boolean hasLetter = false;
        boolean hasNumber = false;
        boolean hasChinese = false;
        int len = raw.length();
        for (int i = 0; i < len; i++) {
            char ch = raw.charAt(i);
            if (PatternKit.isLetterChar(ch)) {
                if (hasChinese) {
                    return TokenType.INVALID;
                }
                hasLetter = true;
                continue;
            }
            if (PatternKit.isNumberChar(ch)) {
                if (hasChinese) {
                    return TokenType.INVALID;
                }
                hasNumber = true;
                continue;
            }
            if (PatternKit.isChineseChar(ch)) {
                if (hasLetter || hasNumber) {
                    return TokenType.INVALID;
                }
                hasChinese = true;
                continue;
            }
            return TokenType.INVALID;
        }
        if (hasChinese) {
            if (!hasLetter && !hasNumber) {
                return TokenType.CHINESE;
            }
            return TokenType.INVALID;
        }
        if (hasLetter || hasNumber) {
            return TokenType.ALNUM;
        }
        return TokenType.INVALID;
    }

    private void addChineseParts(String chinese, Set<String> result) {
        Set<String> parts = TextSlicer.slice(chinese, chineseMaxLength);
        for (String part : parts) {
            if (part.length() < termMinLength) {
                continue;
            }
            result.add(part);
        }
    }

    /**
     * 只保留 英文,汉字,数字,空格 4种. 非中文之间插入空格, 全小写
     * 
     * @param text
     * @return
     */
    public static String prepare(String text) {
        if (StringKit.isEmpty(text)) {
            return "";
        }
        text = TextRemover.removeHttp(text);
        text = TextRemover.replaceNonNormalWithBlank(text);
        if (StringKit.isEmpty(text)) {
            return "";
        }
        text = text.toLowerCase(Locale.ROOT); // 全小写;
        int length = text.length();
        char[] source = text.toCharArray();
        char[] target = new char[length * 2];
        int at = 0;
        for (int i = 0; i < length; i++) {
            if (PatternKit.isNormalChar(source[i])) {
                if (i > 0 && blank(source[i - 1], source[i])) {
                    // 非中文之间补个空格
                    target[at++] = CharConstants.BLANK;
                }
                target[at++] = source[i];
                continue;
            }
            target[at++] = CharConstants.BLANK;
        }
        return new String(target, 0, at);
    }

    private static boolean blank(char last, char now) {
        if (last == CharConstants.BLANK || now == CharConstants.BLANK) {
            return false;
        }
        return PatternKit.isChineseChar(last) != PatternKit.isChineseChar(now);
    }

    private static boolean doMatch(Set<String> terms, List<TermRule> rules) {
        if (CollectionKit.isEmpty(terms) || CollectionKit.isEmpty(rules)) {
            return false;
        }

        for (TermRule rule : rules) {
            if (rule.match(terms)) {
                return true;
            }
        }
        return false;
    }
}
