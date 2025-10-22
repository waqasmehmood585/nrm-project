package listners;


import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import PageFactory.constant;

public class RetryAnalyzer implements IRetryAnalyzer {
    public static ThreadLocal<Integer> reTryCount = new ThreadLocal<>();

    @Override
    public boolean retry(ITestResult result) {
        if (reTryCount.get() < constant.maxReTryCount) {
            return true;
        }
        reTryCount.remove();
        return false;
    }
}