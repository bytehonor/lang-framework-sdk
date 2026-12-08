package com.bytehonor.sdk.framework.lang.match;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import com.bytehonor.sdk.framework.lang.core.CollectionKit;
import com.bytehonor.sdk.framework.lang.core.StringKit;
import com.bytehonor.sdk.framework.lang.exception.LangFrameworkException;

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
public class WordFilter {

    private final Set<String> targets;
    
    private WordFilter() {
        this.targets = new HashSet<String>();
    }

    public static WordFilter of(String... words) {
        return of(Arrays.asList(words));
    }

    /**
     * 统一转换成小写
     * 
     * @param words
     * @return
     */
    public static WordFilter of(List<String> words) {
        if (CollectionKit.isEmpty(words)) {
            throw new LangFrameworkException("words cannt be empty");
        }

        WordFilter filter = new WordFilter();
        for (String word : words) {
            filter.add(format(word));
        }
        if (filter.isEmpty()) {
            throw new LangFrameworkException("words cannt be empty");
        }

        return filter;
    }

    public static String format(String word) {
        if (StringKit.isEmpty(word)) {
            return "";
        }
        return word.trim().toLowerCase(Locale.ROOT);
    }

    public boolean match(Set<String> words) {
        if (CollectionKit.isEmpty(words) || isEmpty()) {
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
        return CollectionKit.strings(targets);
    }

}
