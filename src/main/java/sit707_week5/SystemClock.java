package sit707_week5;

import java.util.Date;

/**
 * SystemClock - Real implementation of Clock interface.
 * Used in production to get actual system time.
 */
public class SystemClock implements Clock {
    
    private static SystemClock instance;
    
    private SystemClock() {
    }
    
    public static synchronized SystemClock getInstance() {
        if (instance == null) {
            instance = new SystemClock();
        }
        return instance;
    }
    
    @Override
    public Date now() {
        return new Date();
    }
}