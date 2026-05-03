package sit707_week5;

import java.util.Date;

/**
 * Clock interface for time abstraction.
 * Allows tests to mock/control the system time.
 */
public interface Clock {
    /**
     * Get current date and time.
     * @return Current date
     */
    Date now();
}