package disaster;

import static org.junit.Assert.*;
import org.junit.Test;

public class DisasterMDTest {

    @Test
    public void testValidNormalNumber() {
        assertTrue(DisasterMD.isAffectedValid("500"));
    }

    @Test
    public void testEmptyString() {
        assertFalse(DisasterMD.isAffectedValid(""));
    }

    @Test
    public void testAlphabetInput() {
        assertFalse(DisasterMD.isAffectedValid("abc"));
    }

    @Test
    public void testExceedMaximumLimit() {
        assertFalse(DisasterMD.isAffectedValid("200000"));
    }

    @Test
    public void testZeroValue() {
        assertFalse(DisasterMD.isAffectedValid("0"));
    }

    @Test
    public void testNegativeNumber() {
        assertFalse(DisasterMD.isAffectedValid("-10"));
    }

    @Test
    public void testNullValue() {
        assertFalse(DisasterMD.isAffectedValid(null));
    }

    @Test
    public void testValidLowerBoundary() {
        assertTrue(DisasterMD.isAffectedValid("1"));
    }

    @Test
    public void testValidUpperBoundary() {
        assertTrue(DisasterMD.isAffectedValid("100000"));
    }

    @Test
    public void testDecimalValue() {
        assertFalse(DisasterMD.isAffectedValid("10.5"));
    }
}