package sit707_week5;

import java.util.Date;

/**
 * MockClock - Test implementation of Clock interface.
 * Freezes time for consistent, repeatable tests.
 */
public class MockClock implements Clock {
    
    private Date fixedTime;
    
    /**
     * Create MockClock with a fixed time.
     * @param fixedTime The time to return for all now() calls
     */
    public MockClock(Date fixedTime) {
        this.fixedTime = fixedTime;
    }
    
    /**
     * Create MockClock with current system time (frozen at creation).
     */
    public MockClock() {
        this.fixedTime = new Date();
    }
    
    @Override
    public Date now() {
        return fixedTime;
    }
    
    /**
     * Update the fixed time.
     * @param newTime New time to return
     */
    public void setTime(Date newTime) {
        this.fixedTime = newTime;
    }
}