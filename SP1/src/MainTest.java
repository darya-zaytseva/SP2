import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class MainTest {
    @Test
    void m1() {
        assertEquals(-15, Main.m1(-5, 3));
    }
    @Test
    void m2() {
        assertEquals(6, Main.m2(2, 3));
    }
    @Test
    void m3() {
        assertEquals(-4, Main.m3(2, -2));
    }
    @Test
    void m4() {
        assertEquals(6, Main.m4(2, 3));
    }
    @Test
    void m5() {
        assertEquals(18, Main.m5(3, 6));
    }
    @Test
    void m6() {
        assertEquals(0, Main.m6(3, 0));
    }
    @Test
    void m7() {
        assertEquals(30, Main.m7(5, 6));
    }
    @Test
    void m8() {
        assertEquals(16, Main.m8(4, 4));
    }
    @Test
    void m9() {
        assertEquals(42, Main.m9(7, 6));
    }
    @Test
    void m10() {
        assertEquals(56, Main.m10(8, 7));
    }
    @Test
    void m11() {
        assertEquals(-20, Main.m11(-4, 5));
    }
    @Test
    void m12() {
        assertEquals(-12, Main.m12(-2, 6));
    }
    @Test
    void m13() {
        assertEquals(9, Main.m13(3, 3));
    }
    @Test
    void m14() {
        assertEquals(-50, Main.m14(-5, 10));
    }
    @Test
    void m15() {
        assertEquals(-21, Main.m15(3, -7));
    }
    @Test
    void m16() {
        assertEquals(-81, Main.m16(-9, 9));
    }
    @Test
    void m17() {
        assertEquals(-5, Main.m17(-5, 1));
    }
    @Test
    void m18() {
        assertEquals(22, Main.m18(11, 2));
    }
    @Test
    void m19() {
        assertEquals(-14, Main.m19(2, -7));
    }
    @Test
    void m20() {
        assertEquals(-8, Main.m20(-2, 4));
    }
    @Test
    void m21() {
        assertEquals(8, Main.m21(2, 4));
    }
}