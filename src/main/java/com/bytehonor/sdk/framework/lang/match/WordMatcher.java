package com.bytehonor.sdk.framework.lang.match;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import com.bytehonor.sdk.framework.lang.core.ListKit;
import com.bytehonor.sdk.framework.lang.core.SetKit;
import com.bytehonor.sdk.framework.lang.exception.SpringLangException;
import com.bytehonor.sdk.framework.lang.string.StringKit;
import com.bytehonor.sdk.framework.lang.util.JoinUtils;

/**
 * <pre>
 * 一律转为小写进行匹配
 * 
 * 英文 汉字 数字 3种
 * </pre>
 * 
 * @author lijianqiang
 *
 */
public class WordMatcher {

    private final Set<String> targets;
    
    private WordMatcher() {
        this.targets = new HashSet<String>();
    }

    public static WordMatcher of(String... words) {
        return of(Arrays.asList(words));
    }

    /**
     * 统一转换成小写
     * 
     * @param words
     * @return
     */
    public static WordMatcher of(List<String> words) {
        if (ListKit.isEmpty(words)) {
            throw new SpringLangException("words cannt be empty");
        }

        WordMatcher matcher = new WordMatcher();
        for (String word : words) {
            matcher.add(format(word));
        }
        if (matcher.isEmpty()) {
            throw new SpringLangException("words cannt be empty");
        }

        return matcher;
    }

    public static String format(String word) {
        StringKit.requireText(word, "word");
        return word.trim().toLowerCase(Locale.ROOT);
    }

    public boolean match(Set<String> words) {
        if (SetKit.isEmpty(words) || isEmpty()) {
            return false;
        }

        for (String target : targets) {
            if (words.contains(target) == false) {
                return false;
            }
        }
        return true;
    }

    public Set<String> getWords() {
        return targets;
    }
    
    private void add(String target) {
        if (StringKit.isEmpty(target)) {
            return;
        }
        targets.add(target);
    }
    
    public boolean isEmpty() {
        return targets.isEmpty();
    }
    
    @Override
    public String toString() {
        return JoinUtils.strings(targets);
    }

}
