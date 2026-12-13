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

    public static WordFilter of(String... terms) {
        return of(Arrays.asList(terms));
    }

    /**
     * 统一转换成小写
     * 
     * @param terms
     * @return
     */
    public static WordFilter of(List<String> terms) {
        if (CollectionKit.isEmpty(terms)) {
            throw new LangFrameworkException("terms cannt be empty");
        }

        WordFilter filter = new WordFilter();
        for (String term : terms) {
            filter.add(term);
        }
        if (filter.isEmpty()) {
            throw new LangFrameworkException("terms cannt be empty");
        }

        return filter;
    }

    public static String format(String term) {
        if (StringKit.isEmpty(term)) {
            return "";
        }
        return term.trim().toLowerCase(Locale.ROOT);
    }

    public boolean match(Set<String> terms) {
        if (CollectionKit.isEmpty(terms) || isEmpty()) {
            return false;
        }

        for (String target : targets) {
            if (terms.contains(target) == false) {
                return false;
            }
        }
        return true;
    }

    public Set<String> getWords() {
        return targets;
    }

    private void add(String target) {
        String format = format(target);
        if (StringKit.isEmpty(format)) {
            return;
        }
        targets.add(format);
    }

    public boolean isEmpty() {
        return targets.isEmpty();
    }

    @Override
    public String toString() {
        return CollectionKit.strings(targets);
    }

}
