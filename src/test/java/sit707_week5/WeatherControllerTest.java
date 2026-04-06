package sit707_week5;

import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;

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

        // Act
        double expectedMin = 1000;
        for (int i = 0; i < nHours; i++) {
            if (hourlyTemperatures[i] < expectedMin) {
                expectedMin = hourlyTemperatures[i];
            }
        }

        double actualMin = wController.getTemperatureMinFromCache();

        // Assert
        Assert.assertEquals(expectedMin, actualMin, 0.0001);
    }

    @Test
    public void testTemperatureMax() {
        System.out.println("+++ testTemperatureMax +++");

        // Act
        double expectedMax = -1;
        for (int i = 0; i < nHours; i++) {
            if (hourlyTemperatures[i] > expectedMax) {
                expectedMax = hourlyTemperatures[i];
            }
        }

        double actualMax = wController.getTemperatureMaxFromCache();

        // Assert
        Assert.assertEquals(expectedMax, actualMax, 0.0001);
    }

    @Test
    public void testTemperatureAverage() {
        System.out.println("+++ testTemperatureAverage +++");

        // Act
        double sum = 0;
        for (int i = 0; i < nHours; i++) {
            sum += hourlyTemperatures[i];
        }
        double expectedAverage = sum / nHours;

        double actualAverage = wController.getTemperatureAverageFromCache();

        // Assert
        Assert.assertEquals(expectedAverage, actualAverage, 0.0001);
    }

    @Test
    public void testTemperaturePersist() {
        
//      wController.close();
    }
}