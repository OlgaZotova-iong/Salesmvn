package ru.netology.stats.services;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StatsServiceTest {

    @Test
    void calculateSum() {
        StatsService service = new StatsService();
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        long actual = service.calculateSum(sales);
        long expected = 180; // Исправлено ожидаемое значение
        assertEquals(expected, actual);
    }

    @Test
    void calculateAverage() {
        StatsService service = new StatsService();
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        double actual = service.calculateAverage(sales);
        double expected = 15.0; // Исправлено ожидаемое значение
        assertEquals(expected, actual);
    }

    @Test
    void findMaxSalesMonth() {
        StatsService service = new StatsService();
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        int actual = service.findMaxSalesMonth(sales);
        int expected = 8;
        assertEquals(expected, actual);
    }

    @Test
    void findMinSalesMonth() {
        StatsService service = new StatsService();
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        int actual = service.findMinSalesMonth(sales);
        int expected = 9;
        assertEquals(expected, actual);
    }

    @Test
    void countMonthsBelowAverage() {
        StatsService service = new StatsService();
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        int actual = service.countMonthsBelowAverage(sales);
        int expected = 5;
        assertEquals(expected, actual);
    }

    @Test
    void countMonthsAboveAverage() {
        StatsService service = new StatsService();
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        int actual = service.countMonthsAboveAverage(sales);
        int expected = 5;
        assertEquals(expected, actual);
    }
}