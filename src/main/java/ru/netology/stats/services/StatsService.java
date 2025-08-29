package ru.netology.stats.services;

class StatsService {
    // 1. Метод для расчета суммы всех продаж
    public long calculateSum(long[] sales) {
        long sum = 0;
        for (long sale : sales) {
            sum += sale;
        }
        return sum;
    }

    // 2. Метод для расчета средней суммы продаж в месяц
    public double calculateAverage(long[] sales) {
        return (double) calculateSum(sales) / sales.length;
    }

    // 3. Метод для нахождения номера месяца с максимальными продажами
    public int findMaxSalesMonth(long[] sales) {
        int maxMonth = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[maxMonth]) {
                maxMonth = i;
            }
        }
        return maxMonth + 1;
    }

    // 4. Метод для нахождения номера месяца с минимальными продажами
    public int findMinSalesMonth(long[] sales) {
        int minMonth = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[minMonth]) {
                minMonth = i;
            }
        }
        return minMonth + 1;
    }

    // 5. Метод для подсчета месяцев с продажами ниже среднего
    public int countMonthsBelowAverage(long[] sales) {
        double average = calculateAverage(sales);
        int count = 0;
        for (long sale : sales) {
            if (sale < average) {
                count++;
            }
        }
        return count;
    }

    // 6. Метод для подсчета месяцев с продажами выше среднего
    public int countMonthsAboveAverage(long[] sales) {
        double average = calculateAverage(sales);
        int count = 0;
        for (long sale : sales) {
            if (sale > average) {
                count++;
            }
        }
        return count;
    }
}
