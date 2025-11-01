package ru.twilson;

public class Bill implements Comparable<Bill> {
    private final int value;
    private final Currency currency;

    public Bill(int value, Bill.Currency currency) {
        this.value = value;
        this.currency = currency;
    }

    public int getValue() {
        return value;
    }

    public Currency getCurrency() {
        return currency;
    }

    @Override
    public int compareTo(Bill o) {
        return o.value - this.value;
    }

    enum Currency {
        USD,
        GBP,
        RUB
    }
}
