package com.bytehonor.sdk.framework.lang.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * {@link PathKit} 单元测试：路径格式化、斜杠处理与后缀解析。
 */
public class PathKitTest {

    private static final String VIDEO_URL = "http://f.video.weibocdn.com/004mshS7lx07z4oHvPUk01041200FWUO0E010.mp4?label=mp4_720p&template=1280x720.25.0&trans_finger=1f0da16358befad33323e3a1b7f95fc9&Expires=1576037951&ssig=Tut2Nr0831&KID=unistore,video";

    @Test
    public void testSubfix() {
        assertEquals("mp4", PathKit.subfix(VIDEO_URL));
        assertTrue("mp4".equals(PathKit.subfix(VIDEO_URL)));
    }

    @Test
    public void testSubfixWithDot() {
        assertEquals(".mp4", PathKit.subfixWithDot(VIDEO_URL));
    }

    @Test
    public void testFormatNormal() {
        assertEquals("/a", PathKit.format("a"));
        assertEquals("/a", PathKit.format("/a"));
        assertEquals("/a", PathKit.format("a/"));
        assertEquals("/a", PathKit.format("/a/"));
        assertEquals("/a/b/c", PathKit.format("a/b/c"));
        assertEquals("/a/b", PathKit.format("/a/b/"));
    }

    @Test
    public void testFormatCollapseExtraSlashes() {
        assertEquals("/a", PathKit.format("//a"));
        assertEquals("/a", PathKit.format("//a//"));
        assertEquals("/a/b", PathKit.format("///a/b///"));
        assertEquals("", PathKit.format("/"));
        assertEquals("", PathKit.format("///"));
    }

    @Test
    public void testFormatInvalidArgs() {
        IllegalArgumentException ex1 = assertThrows(IllegalArgumentException.class,
                () -> PathKit.format(null));
        assertEquals("path required", ex1.getMessage());

        IllegalArgumentException ex2 = assertThrows(IllegalArgumentException.class,
                () -> PathKit.format("   "));
        assertEquals("path required", ex2.getMessage());
    }

    @Test
    public void testWithLeftSlash() {
        assertEquals("/a", PathKit.withLeftSlash("a"));
        assertEquals("/a", PathKit.withLeftSlash("/a"));
        assertEquals("/a", PathKit.withLeftSlash("//a"));
        assertEquals("/a/b", PathKit.withLeftSlash("a/b"));
        assertEquals("/", PathKit.withLeftSlash("/"));
        assertEquals("/", PathKit.withLeftSlash("///"));
    }

    @Test
    public void testWithLeftSlashInvalidArgs() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> PathKit.withLeftSlash(""));
        assertEquals("text required", ex.getMessage());
    }

    @Test
    public void testWithRightSlash() {
        assertEquals("a/", PathKit.withRightSlash("a"));
        assertEquals("a/", PathKit.withRightSlash("a/"));
        assertEquals("a/", PathKit.withRightSlash("a//"));
        assertEquals("a/b/", PathKit.withRightSlash("a/b"));
        assertEquals("/", PathKit.withRightSlash("/"));
        assertEquals("/", PathKit.withRightSlash("//"));
    }

    @Test
    public void testWithRightSlashInvalidArgs() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> PathKit.withRightSlash(null));
        assertEquals("text required", ex.getMessage());
    }

    @Test
    public void testClearLeftSlash() {
        assertEquals("a", PathKit.clearLeftSlash("a"));
        assertEquals("a", PathKit.clearLeftSlash("/a"));
        assertEquals("a/b", PathKit.clearLeftSlash("/a/b"));
        assertEquals("", PathKit.clearLeftSlash("/"));
        assertEquals("a", PathKit.clearLeftSlash("//a"));
        assertEquals("", PathKit.clearLeftSlash("///"));
    }

    @Test
    public void testClearLeftSlashInvalidArgs() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> PathKit.clearLeftSlash(" "));
        assertEquals("text required", ex.getMessage());
    }

    @Test
    public void testClearRightSlash() {
        assertEquals("a", PathKit.clearRightSlash("a"));
        assertEquals("a", PathKit.clearRightSlash("a/"));
        assertEquals("a/b", PathKit.clearRightSlash("a/b/"));
        assertEquals("", PathKit.clearRightSlash("/"));
        assertEquals("a", PathKit.clearRightSlash("a//"));
        assertEquals("", PathKit.clearRightSlash("///"));
    }

    @Test
    public void testClearRightSlashInvalidArgs() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> PathKit.clearRightSlash(""));
        assertEquals("text required", ex.getMessage());
    }

    @Test
    public void testSubfixNormal() {
        assertEquals("png", PathKit.subfix("https://res.digitcdn.com/path/image.png?time=123"));
        assertEquals("jpg", PathKit.subfix("https://res.digitcdn.com/path/IMAGE.JPG?size=large"));
        assertEquals("gz", PathKit.subfix("https://res.digitcdn.com/path/archive.tar.gz"));
        assertEquals("png", PathKit.subfix("https://res.digitcdn.com/path/image.png?next=a.jpg"));
        assertEquals("gitignore", PathKit.subfix("https://localhost/.gitignore"));
        // fragment 不参与后缀解析
        assertEquals("png", PathKit.subfix("https://res.digitcdn.com/path/image.PNG#frag"));
        assertEquals("png", PathKit.subfix("//res.digitcdn.com/path/image.png"));
        assertEquals("png", PathKit.subfix("path/image.png"));
        assertEquals("png", PathKit.subfix("image.png"));
    }

    @Test
    public void testSubfixNoSubfix() {
        // 主机名带点、路径无后缀时不能把主机名/目录名中的点误判为后缀
        assertEquals("", PathKit.subfix("https://res.digitcdn.com/path/image"));
        assertEquals("", PathKit.subfix("https://res.digitcdn.com/path/dir.v1/image"));
        assertEquals("", PathKit.subfix("https://res.digitcdn.com"));
        assertEquals("", PathKit.subfix("//res.digitcdn.com"));
        // 末尾点号后无内容返回空串
        assertEquals("", PathKit.subfix("https://res.digitcdn.com/path/image."));
        assertEquals("", PathKit.subfix("https://localhost/path/image"));
        assertEquals("", PathKit.subfix(""));
    }

    @Test
    public void testSubfixQueryOrFragmentOnly() {
        // 仅查询串/片段中带点号不会作为后缀
        assertEquals("", PathKit.subfix("https://res.digitcdn.com/path/image?file=a.png"));
        assertEquals("", PathKit.subfix("https://res.digitcdn.com/path/image#a.png"));
        assertEquals("", PathKit.subfix("https://localhost/path/image?file=a.png"));
    }

    @Test
    public void testSubfixInvalidArgs() {
        NullPointerException ex = assertThrows(NullPointerException.class,
                () -> PathKit.subfix(null));
        assertEquals("path", ex.getMessage());
    }

    @Test
    public void testSubfixWithDotNormal() {
        assertEquals(".png", PathKit.subfixWithDot("https://res.digitcdn.com/path/image.png?time=123"));
        assertEquals(".jpg", PathKit.subfixWithDot("https://res.digitcdn.com/path/IMAGE.JPG?size=large"));
        assertEquals(".gz", PathKit.subfixWithDot("https://res.digitcdn.com/path/archive.tar.gz"));
        assertEquals(".png", PathKit.subfixWithDot("https://res.digitcdn.com/path/image.png#frag"));
        assertEquals(".png", PathKit.subfixWithDot("path/image.png"));
        assertEquals(".png", PathKit.subfixWithDot("image.png"));
        assertEquals(".gitignore", PathKit.subfixWithDot("https://localhost/.gitignore"));
    }

    @Test
    public void testSubfixWithDotNoSubfix() {
        assertEquals("", PathKit.subfixWithDot("https://res.digitcdn.com/path/image"));
        assertEquals("", PathKit.subfixWithDot("https://res.digitcdn.com/path/dir.v1/image"));
        assertEquals("", PathKit.subfixWithDot("https://res.digitcdn.com"));
        assertEquals("", PathKit.subfixWithDot("https://res.digitcdn.com/path/image."));
        assertEquals("", PathKit.subfixWithDot("https://res.digitcdn.com/path/image?file=a.png"));
        assertEquals("", PathKit.subfixWithDot("https://res.digitcdn.com/path/image#a.png"));
        assertEquals("", PathKit.subfixWithDot(""));
    }

    @Test
    public void testSubfixWithDotInvalidArgs() {
        NullPointerException ex = assertThrows(NullPointerException.class,
                () -> PathKit.subfixWithDot(null));
        assertEquals("path", ex.getMessage());
    }
}
