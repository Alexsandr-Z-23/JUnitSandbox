package org.top.finance;

// Money - денежное значение, хранящее данные в целочисленном виде
public class Money {
    private int mainPart;   // основная часть - рубли
    private int subPart;    // не основная часть - копейки

    public Money() {
        this(0, 0);
    }

    public Money(int mainPart) {
        this(mainPart, 0);
    }

    public Money(int mainPart, int subPart) {
        if (mainPart < 0 || subPart < 0) {
            throw new IllegalArgumentException("negative money are not allowed");
        }
        this.mainPart = mainPart;
        this.subPart = subPart;
        normalize();
    }

    // getters&setters

    public int getMainPart() {
        return mainPart;
    }

    public void setMainPart(int mainPart) {
        this.mainPart = mainPart;
        normalize();
    }

    public int getSubPart() {
        return subPart;
    }

    public void setSubPart(int subPart) {
        this.subPart = subPart;
        normalize();
    }

    // методы

    // получение абсолютной величины
    public int absolute() {
        // 2 руб. 20 коп. -> 220 абс. ед.
        return mainPart * 100 + subPart;
    }

    // сложить 2 денежки
    public Money sum(Money other) {
        return new Money(mainPart + other.mainPart, subPart + other.subPart);
    }

    // sub - отнять от текущей денежки другую - разность по модулю
    // не важно кто кого вызвал, всегда отнимается от большей денежки меньшая
    public Money sub(Money other) {
        int thisAbsolute = this.absolute();
        int otherAbsolute = other.absolute();

        if (thisAbsolute >= otherAbsolute) {
            int resultAbsolute = thisAbsolute - otherAbsolute;
            return new Money(0, resultAbsolute);
        } else {
            int resultAbsolute = otherAbsolute - thisAbsolute;
            return new Money(0, resultAbsolute);
        }
    }

    // increase - увеличить текущую денежку на заданный процент
    // 2 руб 50 коп. увеличить на 20% то получим 3 руб.
    public Money increase(int percent) {
        if (percent < 0) {
            throw new IllegalArgumentException("Percent cannot be negative");
        }
        // посчитаем, сколько надо добавить
        int toIncrease = (int)Math.round(absolute() * percent / 100.0);
        return new Money(0, absolute() + toIncrease);
    }

    private void normalize() {
        // 2 руб. 520 коп. -> 7 руб. 20 коп.
        this.mainPart += this.subPart / 100;
        this.subPart %= 100;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Money money = (Money) obj;
        return mainPart == money.mainPart && subPart == money.subPart;
    }

    @Override
    public int hashCode() {
        return 31 * mainPart + subPart;
    }

    @Override
    public String toString() {
        return String.format("%d руб. %d коп.", mainPart, subPart);
    }
}