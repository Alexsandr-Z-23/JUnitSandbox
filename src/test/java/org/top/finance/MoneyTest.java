package org.top.finance;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class MoneyTest {

    @Test
    public void testAbsolute() {
        int expected = 631;
        Money money = new Money(0, expected);
        int actual = money.absolute();
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void testIncrease() {
        int origin = 250;
        int percent = 20;
        int expected = 300;
        Money money = new Money(0, origin);
        money = money.increase(percent);
        int actual = money.absolute();
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void testIncreaseWithRoundingToSmaller() {
        int origin = 260;
        int percent = 17;
        int expected = 304;
        Money money = new Money(0, origin);
        money = money.increase(percent);
        int actual = money.absolute();
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void testIncreaseWithRoundingToBigger() {
        int origin = 100;
        int percent = 15;
        int expected = 115;
        Money money = new Money(0, origin);
        money = money.increase(percent);
        int actual = money.absolute();
        Assertions.assertEquals(expected, actual);

        // Дополнительный тест с округлением в большую сторону
        origin = 133;
        percent = 10;
        expected = 146; // 133 + 13.3 → округляется до 13
        money = new Money(0, origin);
        money = money.increase(percent);
        actual = money.absolute();
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void testIncreaseNegativePercent() {
        Money money = new Money(2, 50);
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            money.increase(-10);
        });
    }

    @Test
    public void testSum() {
        Money money1 = new Money(2, 50);
        Money money2 = new Money(1, 75);
        Money result = money1.sum(money2);

        Assertions.assertEquals(4, result.getMainPart());
        Assertions.assertEquals(25, result.getSubPart());
    }

    @Test
    public void testSumWithOverflow() {
        Money money1 = new Money(0, 75);
        Money money2 = new Money(0, 50);
        Money result = money1.sum(money2);

        Assertions.assertEquals(1, result.getMainPart());
        Assertions.assertEquals(25, result.getSubPart());
    }

    @Test
    public void testSubFirstGreater() {
        Money money1 = new Money(5, 75); // 575
        Money money2 = new Money(2, 50); // 250
        Money result = money1.sub(money2);

        Assertions.assertEquals(3, result.getMainPart());
        Assertions.assertEquals(25, result.getSubPart()); // 575 - 250 = 325
    }

    @Test
    public void testSubSecondGreater() {
        Money money1 = new Money(2, 30); // 230
        Money money2 = new Money(3, 75); // 375
        Money result = money1.sub(money2);

        Assertions.assertEquals(1, result.getMainPart());
        Assertions.assertEquals(45, result.getSubPart()); // 375 - 230 = 145
    }

    @Test
    public void testSubEqualValues() {
        Money money1 = new Money(3, 50);
        Money money2 = new Money(3, 50);
        Money result = money1.sub(money2);

        Assertions.assertEquals(0, result.getMainPart());
        Assertions.assertEquals(0, result.getSubPart());
    }

    @Test
    public void testSubWithBorrow() {
        Money money1 = new Money(3, 30); // 330
        Money money2 = new Money(1, 75); // 175
        Money result = money1.sub(money2);

        Assertions.assertEquals(1, result.getMainPart());
        Assertions.assertEquals(55, result.getSubPart()); // 330 - 175 = 155
    }

    @Test
    public void testConstructorDefault() {
        Money money = new Money();
        Assertions.assertEquals(0, money.getMainPart());
        Assertions.assertEquals(0, money.getSubPart());
    }

    @Test
    public void testConstructorWithMainPart() {
        Money money = new Money(10);
        Assertions.assertEquals(10, money.getMainPart());
        Assertions.assertEquals(0, money.getSubPart());
    }

    @Test
    public void testConstructorWithMainAndSubPart() {
        Money money = new Money(5, 50);
        Assertions.assertEquals(5, money.getMainPart());
        Assertions.assertEquals(50, money.getSubPart());
    }

    @Test
    public void testConstructorWithNormalization() {
        Money money = new Money(2, 520);
        Assertions.assertEquals(7, money.getMainPart());
        Assertions.assertEquals(20, money.getSubPart());
    }

    @Test
    public void testConstructorNegativeMainPart() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Money(-5, 0);
        });
    }

    @Test
    public void testConstructorNegativeSubPart() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Money(5, -10);
        });
    }

    @Test
    public void testSetMainPart() {
        Money money = new Money(2, 50);
        money.setMainPart(5);
        Assertions.assertEquals(5, money.getMainPart());
        Assertions.assertEquals(50, money.getSubPart());
    }

    @Test
    public void testSetSubPart() {
        Money money = new Money(2, 50);
        money.setSubPart(75);
        Assertions.assertEquals(2, money.getMainPart());
        Assertions.assertEquals(75, money.getSubPart());
    }

    @Test
    public void testSetSubPartWithNormalization() {
        Money money = new Money(2, 50);
        money.setSubPart(150);
        Assertions.assertEquals(3, money.getMainPart());
        Assertions.assertEquals(50, money.getSubPart());
    }

    @Test
    public void testEqualsSameObject() {
        Money money = new Money(2, 50);
        Assertions.assertEquals(money, money);
    }

    @Test
    public void testEqualsSameValues() {
        Money money1 = new Money(2, 50);
        Money money2 = new Money(2, 50);
        Assertions.assertEquals(money1, money2);
    }

    @Test
    public void testEqualsDifferentValues() {
        Money money1 = new Money(2, 50);
        Money money2 = new Money(3, 50);
        Assertions.assertNotEquals(money1, money2);
    }

    @Test
    public void testHashCodeConsistency() {
        Money money = new Money(2, 50);
        Assertions.assertEquals(money.hashCode(), money.hashCode());
    }

    @Test
    public void testHashCodeSameValues() {
        Money money1 = new Money(2, 50);
        Money money2 = new Money(2, 50);
        Assertions.assertEquals(money1.hashCode(), money2.hashCode());
    }

    @Test
    public void testToString() {
        Money money = new Money(2, 50);
        String result = money.toString();
        Assertions.assertTrue(result.contains("2 руб."));
        Assertions.assertTrue(result.contains("50 коп."));
    }
}