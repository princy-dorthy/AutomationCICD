package listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public abstract class RetryTest implements IRetryAnalyzer {

    int count =0;
    int maxtry = 1;

    public boolean retryFailedTest(ITestResult result){
        if(count<maxtry){
            count++;
            return true;
        }
        return false;
    }
}
