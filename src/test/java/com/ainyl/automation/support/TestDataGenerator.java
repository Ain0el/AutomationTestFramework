package com.ainyl.automation.support;

import java.util.UUID;

/** Pembuat data unik supaya test bisa dijalankan berulang kali tanpa bentrok. */
public final class TestDataGenerator {

    private TestDataGenerator() {
    }

    private static String randomSuffix() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 10);
    }

    public static String randomEmail() {
        return "qa." + randomSuffix() + "@example.com";
    }

    public static String randomUsername() {
        return "qa_" + randomSuffix();
    }

    public static String defaultPassword() {
        return "Test@12345";
    }
}
