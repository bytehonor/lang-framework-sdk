package com.bytehonor.sdk.framework.lang.util;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Tag("network")
public class FileDownloaderTest {

    private static final Logger LOG = LoggerFactory.getLogger(FileDownloaderTest.class);

    @Test   
    public void testDownload() {
        String url = "https://huajietaojin.oss-cn-hangzhou.aliyuncs.com/columbus/91d27a04666b49d4be9da5562ae6059a/store/logo/5a5dd285046116257b1d8c97d208b70e.jpg";
        File file = null;
        try {
            file = FileDownloader.download(url, "D:/test/11/22", "mylogo.jpg");
            LOG.info("fileName:{}, length:{}", file.getName(), file.length());
        } catch (Exception e) {
            LOG.error("error", e);
        }
        assertTrue(file != null, "*testDownload*");
    }
}
