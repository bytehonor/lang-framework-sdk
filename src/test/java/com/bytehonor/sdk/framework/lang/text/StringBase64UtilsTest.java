package com.bytehonor.sdk.framework.lang.text;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StringBase64UtilsTest {

    private static final Logger LOG = LoggerFactory.getLogger(StringBase64UtilsTest.class);

    @Test
    public void test() {
        String enc = "eyJwbGF0Zm9ybSI6InBjIiwibm9uY2UiOiIybVlBem4iLCJ0aW1lc3RhbXAiOjE2NTM2MTgzNjk5ODAsInNpZyI6IjFkNGQwMDg4ZDRkMmJmMDQ3MTA3ZTNlZDZmYTM0MTZkIn0=";
        String target = "{\"platform\":\"pc\",\"nonce\":\"2mYAzn\",\"timestamp\":1653618369980,\"sig\":\"1d4d0088d4d2bf047107e3ed6fa3416d\"}";
        String dec = StringBase64Utils.decode(enc);

        LOG.info("dec:{}", dec);
        assertTrue(target.equals(dec), "test");
    }

    @Test
    public void test2() {
        String text = "佩洛西";// "5L2p5rSb6KW_"
        String base = StringBase64Utils.encodeSafe(text);
        String decoded = StringBase64Utils.decodeSafe(base);
        LOG.info("test2: {}, {}, {}", text, base, decoded);
        assertTrue(text.equals(decoded), "test2");
    }

    @Test
    public void test3() {
        List<String> texts = new ArrayList<String>();
        texts.add("中文");
        texts.add("中文abc");
        texts.add("中文abc_+");
        texts.add("abced");
        texts.add("比特币");
        texts.add("挖矿");
        texts.add("加密货币");

        int success = 0;
        for (String text : texts) {
            String base = StringBase64Utils.encodeSafe(text);
            String decoded = StringBase64Utils.decodeSafe(base);
            LOG.info("test3 {}, {}, {}", text, base, decoded);
            if (text.equals(decoded)) {
                success++;
            }
        }

        assertTrue(texts.size() == success, "test");
    }
}
