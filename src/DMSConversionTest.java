import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DMSConversionTest {
    DMSConversion convert;

    @BeforeEach
    void setUp() {
        convert = new DMSConversion();
    }

    // ---- Valid ---- DMS to Decimal

    @Test
    void dmsToDecimalZero() {
        assertEquals(0.0, convert.dmsToDecimalSeconds(0, 0, 0), 0.000001);
    }

    @Test
    void dmsToDecimalRegular() {
        assertEquals(15.254166666666666,convert.dmsToDecimalSeconds(15,15,15), 0.000001);
    }

    @Test
    void dmsToDecimalUpperBounds() {
        assertEquals(359.99972222222226, convert.dmsToDecimalSeconds(359, 59, 59), 0.000001);
    }

    @Test
    void dmsMinutesLowerBounds() {
        assertEquals(10.0, convert.dmsToDecimalSeconds(10, 0, 0), 0.000001);
    }

    @Test
    void dmsMinutesUpperBounds() {
        assertEquals(10 + 59.0 / 60, convert.dmsToDecimalSeconds(10, 59, 0), 0.000001);
    }

    @Test
    void dmsSecondsUpperBounds() {
        assertEquals(10 + 59.0 / 3600, convert.dmsToDecimalSeconds(10, 0, 59), 0.000001);
    }

    // ---- Invalid ---- DMS to Decimal

    @Test
    void dmsNegativeDegree() {
        assertThrows(IllegalArgumentException.class, () -> convert.dmsToDecimalSeconds(-1, 0, 0));
    }

    @Test
    void dmsMinuteLow() {
        assertThrows(IllegalArgumentException.class, () -> convert.dmsToDecimalSeconds(10, -1, 0));
    }

    @Test
    void dmsMinuteHigh() {
        assertThrows(IllegalArgumentException.class, () -> convert.dmsToDecimalSeconds(10, 60, 0));
    }

    @Test
    void dmsSecondLow() {
        assertThrows(IllegalArgumentException.class, () -> convert.dmsToDecimalSeconds(10, 0, -1));
    }

    @Test
    void dmsSecondHigh() {
        assertThrows(IllegalArgumentException.class, () -> convert.dmsToDecimalSeconds(10, 0, 60));
    }

    // ---- Valid ---- Decimal to DMS

    @Test
    void decimalToDMSZero() {
        assertArrayEquals(new int[]{0, 0, 0}, convert.decimalToDMS(0.0));
    }

    @Test
    void decimalToDMSNormal() {
        assertArrayEquals(new int[]{15, 15, 15}, convert.decimalToDMS(15.254166666666666));
    }

    @Test
    void decimalToDMSNoMinutesOrSeconds() {
        assertArrayEquals(new int[]{30, 0, 0}, convert.decimalToDMS(30.0));
    }

    @Test
    void decimalRolloverSeconds() {
        assertArrayEquals(new int[]{11, 0, 0}, convert.decimalToDMS(10.9999999));
    }

    // ---- Invalid ---- Decimal to DMS

    @Test
    void decimalNegative() {
        assertThrows(IllegalArgumentException.class, () -> convert.decimalToDMS(-5));
    }

    // ---- 360 sum test case ----

    @Test
    void sumTo360DegreesTest() {
        double x = convert.dmsToDecimalSeconds(120, 0, 0);
        double y = convert.dmsToDecimalSeconds(120, 0, 0);
        double z = convert.dmsToDecimalSeconds(120, 0, 0);

        double sum = x + y + z;

        assertEquals(360.0, sum, 0.000001);
    }
}