package sit707_week5;

import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;
import java.util.Date;

public class WeatherControllerTest {
    private static WeatherController wController;
    private static double[] hourlyTemperatures;
    private static int nHours;
    
    @BeforeClass
    public static void setUpClass() {
        System.out.println("=== setUpClass ===");
        // Arrange
        wController = WeatherController.getInstance();
        nHours = wController.getTotalHours();
        hourlyTemperatures = new double[nHours];
        // Read all hourly temperatures once only
        for (int i = 0; i < nHours; i++) {
            hourlyTemperatures[i] = wController.getTemperatureForHour(i + 1);
        }
    }
    
    @AfterClass
    public static void tearDownClass() {
        System.out.println("=== tearDownClass ===");
        if (wController != null) {
            wController.close();
        }
    }
    
    @Test
    public void testStudentIdentity() {
        String studentId = "225616844";
        Assert.assertNotNull("Student ID is null", studentId);
    }
    
    @Test
    public void testStudentName() {
        String studentName = "Karunjot Singh";
        Assert.assertNotNull("Student name is null", studentName);
    }
    
    @Test
    public void testTemperatureMin() {
        System.out.println("+++ testTemperatureMin +++");
        // Arrange
        double expectedMin = 1000;
        for (int i = 0; i < nHours; i++) {
            if (hourlyTemperatures[i] < expectedMin) {
                expectedMin = hourlyTemperatures[i];
            }
        }
        
        // Act
        double actualMin = wController.getTemperatureMinFromCache();
        
        // Assert
        Assert.assertEquals(expectedMin, actualMin, 0.0001);
    }
    
    @Test
    public void testTemperatureMax() {
        System.out.println("+++ testTemperatureMax +++");
        // Arrange
        double expectedMax = -1;
        for (int i = 0; i < nHours; i++) {
            if (hourlyTemperatures[i] > expectedMax) {
                expectedMax = hourlyTemperatures[i];
            }
        }
        
        // Act
        double actualMax = wController.getTemperatureMaxFromCache();
        
        // Assert
        Assert.assertEquals(expectedMax, actualMax, 0.0001);
    }
    
    @Test
    public void testTemperatureAverage() {
        System.out.println("+++ testTemperatureAverage +++");
        // Arrange
        double sum = 0;
        for (int i = 0; i < nHours; i++) {
            sum += hourlyTemperatures[i];
        }
        double expectedAverage = sum / nHours;
        
        // Act
        double actualAverage = wController.getTemperatureAverageFromCache();
        
        // Assert
        Assert.assertEquals(expectedAverage, actualAverage, 0.0001);
    }
    
    @Test
    public void testTemperaturePersist() {
        System.out.println("+++ testTemperaturePersist +++");
        
        // ARRANGE
        // Create a MockClock that freezes time at a specific moment
        Date fixedTime = new Date();
        MockClock mockClock = new MockClock(fixedTime);
        
        // Create a new WeatherController instance with the MockClock
        WeatherController testController = new WeatherController(mockClock);
        
        // Expected time in H:m:s format
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("H:m:s");
        String expectedTime = sdf.format(fixedTime);
        
        // ACT
        // Call persistTemperature with mocked clock
        // The returned time should match our expected time (clock is frozen)
        String persistedTime = testController.persistTemperature(1, 25.5);
        
        // ASSERT
        // Verify that the persisted time matches expected time
        // Since clock is frozen, there should be no timing discrepancy
        Assert.assertEquals("Persisted time should match frozen clock time", 
                           expectedTime, persistedTime);
        
        System.out.println("Expected time: " + expectedTime);
        System.out.println("Persisted time: " + persistedTime);
    }
}