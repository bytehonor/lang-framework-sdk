package com.bytehonor.sdk.framework.lang.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * {@link PathKit#connect(String...)} 单元测试（等价于原 ResourceKit.pathWith）。
 */
public class PathKitTestConnect {

    @Test
    public void testConnectPath() {
        assertEquals("/dir/name", PathKit.connect("/dir/", "name"));
        assertEquals("/dir/name", PathKit.connect("/dir/", "/name"));
    }

    @Test
    public void testConnectNormal() {
        assertEquals("/a/b", PathKit.connect("a", "b"));
        assertEquals("/images/2026/a.png", PathKit.connect("images", "2026", "a.png"));
    }

    @Test
    public void testConnectNormalizeSlashes() {
        // 每段仅保留一个前导斜杠，去除尾部斜杠
        assertEquals("/a/b", PathKit.connect("/a/", "/b/"));
        assertEquals("/a/b", PathKit.connect("/a", "b/"));
        assertEquals("/a/b", PathKit.connect("a/", "/b"));
        assertEquals("/a/b/c", PathKit.connect("a", "/b", "c/"));
        assertEquals("/a/b", PathKit.connect("//a//", "//b//"));
    }

    @Test
    public void testConnectSinglePath() {
        assertEquals("/a", PathKit.connect("a"));
        assertEquals("/a", PathKit.connect("a/"));
        assertEquals("/a", PathKit.connect("/a"));
        assertEquals("/a", PathKit.connect("//a"));
        assertEquals("/a/b/c", PathKit.connect("a/b/c"));
    }

    @Test
    public void testConnectSkipsNullAndBlank() {
        assertEquals("/a/b", PathKit.connect(null, "a", null, "b", null));
        assertEquals("/a/b", PathKit.connect("a", "", "  ", "b"));
        assertEquals("/a/b", PathKit.connect("", "a", "\t", "b", ""));
    }

    @Test
    public void testConnectEmptyOrAllBlank() {
        assertEquals("", PathKit.connect());
        assertEquals("", PathKit.connect(""));
        assertEquals("", PathKit.connect("  "));
        assertEquals("", PathKit.connect(null, "", "   "));
    }

    @Test
    public void testConnectRootOnly() {
        // 与 format("/") 语义一致：纯斜杠段视为空路径
        assertEquals("", PathKit.connect("/"));
        assertEquals("", PathKit.connect("///"));
    }

    @Test
    public void testConnectNullArrayThrows() {
        NullPointerException ex = assertThrows(NullPointerException.class,
                () -> PathKit.connect((String[]) null));
        assertEquals("paths", ex.getMessage());
    }
}
