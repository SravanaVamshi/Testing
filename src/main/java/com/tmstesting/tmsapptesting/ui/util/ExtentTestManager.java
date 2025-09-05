package com.tmstesting.tmsapptesting.ui.util;

import com.aventstack.extentreports.ExtentTest;

public class ExtentTestManager {

    private static final ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    public static ExtentTest getTest() {
        ExtentTest test = extentTest.get();
        if (test == null) throw new IllegalStateException("ExtentTest not initialized for this thread.");
        return test;
    }

    public static void setTest(ExtentTest test) {
        extentTest.set(test);
    }

    public static void unload() {
        extentTest.remove();
    }
}
