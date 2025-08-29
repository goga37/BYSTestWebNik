package tests;

import driver.DriverSingleton;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pages.HomePage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LanguageTest {
    private HomePage homePage;

    @BeforeEach
    public void setUp() {
        homePage = new HomePage();
        homePage.open();
    }

    @AfterEach
    public void tearDown() {
        DriverSingleton.quitDriver();
    }

    @Test
    public void testNorwegianLanguageIsPresent() {
        homePage.openLanguageDropdown();
        assertTrue(homePage.isNorwegianPresent(), "Норвежский язык должен присутствовать в списке");
    }
}
