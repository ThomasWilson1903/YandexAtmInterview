package ru.twilson;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static ru.twilson.Bill.Currency.RUB;

class ATMTest {

    @Test
    @DisplayName("Получение количества купюр для выдачи")
    void getCount_fullATM() {
        Map<Bill, Integer> map = new HashMap<>();
        Bill bill1 = new Bill(5000, RUB);
        Bill bill2 = new Bill(1000, RUB);
        Bill bill3 = new Bill(100, RUB);
        Bill bill4 = new Bill(50, RUB);
        map.put(bill1, 1);
        map.put(bill2, 5);
        map.put(bill3, 200);
        map.put(bill4, 1);
        ATM atm = new ATM(map);
        int value = 13550;
        Map<Bill, Integer> count = atm.getCount(value);
        for (var entry : count.entrySet()) {
            System.out.println(entry.getKey().getValue() +
                    " " + entry.getKey().getCurrency() +
                    ": " + entry.getValue());
        }
        Assertions.assertEquals(4, count.size());
        Assertions.assertEquals(1, count.get(bill1));
        Assertions.assertEquals(5, count.get(bill2));
        Assertions.assertEquals(35, count.get(bill3));
        Assertions.assertEquals(1, count.get(bill4));
        Assertions.assertEquals(value,
                count.entrySet().stream()
                        .map(keyValue -> keyValue.getKey().getValue() * keyValue.getValue())
                        .reduce(0, Integer::sum)
        );
    }

    @Test
    @DisplayName("Получение количества купюр для выдачи, в кассе остались купюры одного наменала")
    void getCount_minBill() {
        Map<Bill, Integer> map = new HashMap<>();
        Bill bill2 = new Bill(1000, RUB);
        Bill bill1 = new Bill(5000, RUB);
        Bill bill4 = new Bill(50, RUB);
        Bill bill3 = new Bill(100, RUB);
        map.put(bill1, 0);
        map.put(bill2, 0);
        map.put(bill3, 0);
        map.put(bill4, 50000);
        ATM atm = new ATM(map);
        int value = 13550;
        Map<Bill, Integer> count = atm.getCount(value);
        for (var entry : count.entrySet()) {
            System.out.println(entry.getKey().getValue() +
                    " " + entry.getKey().getCurrency() +
                    ": " + entry.getValue());
        }
        Assertions.assertEquals(1, count.size());
        Assertions.assertEquals(271, count.get(bill4));
        Assertions.assertEquals(value,
                count.entrySet().stream()
                        .map(keyValue -> keyValue.getKey().getValue() * keyValue.getValue())
                        .reduce(0, Integer::sum)
        );
    }

    @Test
    @DisplayName("При получение количества купюр произошла ошибка")
    void getCount_IndivisibleRemainder_ThrowsException() {
        Map<Bill, Integer> map = new HashMap<>();
        map.put(new Bill(5000, RUB), 1);
        map.put(new Bill(1000, RUB), 5);
        map.put(new Bill(100, RUB), 200);
        map.put(new Bill(50, RUB), 1);
        ATM atm = new ATM(map);
        Assertions.assertThrows(RuntimeException.class, () -> atm.getCount(13560));
    }

    @Test
    @DisplayName("Первый вызов корректно, второй ошибка, в кассе закончилась наличность")
    void getCount_getFirstGoodAfterError_ThrowsException() {
        Map<Bill, Integer> map = new LinkedHashMap<>();
        Bill bill1 = new Bill(5000, RUB);
        map.put(bill1, 1);
        ATM atm = new ATM(map);
        atm.getCount(5000);
        Assertions.assertThrows(RuntimeException.class, () -> atm.getCount(13560));
    }
}