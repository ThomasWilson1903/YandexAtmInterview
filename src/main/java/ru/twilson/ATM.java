package ru.twilson;

import java.util.*;

public class ATM {

    Map<Bill, Integer> bills = new TreeMap<>();

    public ATM(Map<Bill, Integer> bills) {
        this.bills.putAll(bills);
    }

    public void putBill(Bill bill, int count) {
        bills.put(bill, count);
    }

    public Map<Bill, Integer> getCount(int value) {
        Map<Bill, Integer> result = new LinkedHashMap<>();
        //todo можно добавит логику фильтрации по типу валюты,
        // в параметр метода передавать тип, а фильтровать через stream().filter()
        for (Map.Entry<Bill, Integer> bill : bills.entrySet()) {
            if (bill.getValue() <= 0) continue;
            int maxCount = value / bill.getKey().getValue();
            int count = 0;
            if (bill.getValue() > maxCount) {
                bill.setValue(bill.getValue() - maxCount);
                count = maxCount;
            } else {
                count = bill.getValue();
                bill.setValue(0);
            }
            result.put(bill.getKey(), count);
            value -= bill.getKey().getValue() * count;
        }
        if (value != 0) throw new RuntimeException(
                "Error: Ошибка неделимого остатка. Остаток: " + value);
        return result;
    }
}
