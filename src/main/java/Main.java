package ru.netology.stats.services;
public class Main {
    public static void main(String[] args) {
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        StatsService service = new StatsService();

        System.out.println("Сумма всех продаж: " + service.calculateSum(sales));
        System.out.println("Средняя сумма продаж в месяц: " + service.calculateAverage(sales));
        System.out.println("Номер месяца с максимальными продажами: " + service.findMaxSalesMonth(sales));
        System.out.println("Номер месяца с минимальными продажами: " + service.findMinSalesMonth(sales));
        System.out.println("Количество месяцев с продажами ниже среднего: " + service.countMonthsBelowAverage(sales));
        System.out.println("Количество месяцев с продажами выше среднего: " + service.countMonthsAboveAverage(sales));
    }
}
