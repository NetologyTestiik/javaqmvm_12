import org.testng.annotations.Test;
import ru.netology.javaga.StatsService;

import static org.junit.jupiter.api.Assertions.*;


public class StatsServiceTest {
    // Тестовые данные из задания
    private final long[] testSales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

    @Test
    void shouldCalculateTotalSales() {
        StatsService service = new StatsService();

        long expected = 8 + 15 + 13 + 15 + 17 + 20 + 19 + 20 + 7 + 14 + 14 + 18;
        long actual = service.calculateTotalSales(testSales);

        assertEquals(expected, actual);
    }

    @Test
    void shouldCalculateAverageSales() {
        StatsService service = new StatsService();

        double expected = (8 + 15 + 13 + 15 + 17 + 20 + 19 + 20 + 7 + 14 + 14 + 18) / 12.0;
        double actual = service.calculateAverageSales(testSales);

        assertEquals(expected, actual, 0.001);
    }

    @Test
    void shouldFindPeakSalesMonth() {
        StatsService service = new StatsService();

        // Максимальные продажи 20 в месяцах 6 и 8, должен вернуть последний (8)
        int expected = 8;
        int actual = service.findPeakSalesMonth(testSales);

        assertEquals(expected, actual);
    }

    @Test
    void shouldFindMinSalesMonth() {
        StatsService service = new StatsService();

        // Минимальные продажи 7 в месяце 9
        int expected = 9;
        int actual = service.findMinSalesMonth(testSales);

        assertEquals(expected, actual);
    }

    @Test
    void shouldCountMonthsBelowAverage() {
        StatsService service = new StatsService();

        // Среднее значение: 180 / 12 = 15
        // Месяцы с продажами ниже 15: 1(8), 3(13), 9(7), 10(14), 11(14) - всего 5 месяцев
        int expected = 5;
        int actual = service.countMonthsBelowAverage(testSales);

        assertEquals(expected, actual);
    }

    @Test
    void shouldCountMonthsAboveAverage() {
        StatsService service = new StatsService();

        // Среднее значение: 180 / 12 = 15
        // Месяцы с продажами выше 15: 5(17), 6(20), 7(19), 8(20), 12(18) - всего 5 месяцев
        int expected = 5;
        int actual = service.countMonthsAboveAverage(testSales);

        assertEquals(expected, actual);
    }

    // Дополнительные тесты для проверки граничных случаев
    @Test
    void shouldHandleEmptyArray() {
        StatsService service = new StatsService();
        long[] emptySales = {};

        assertEquals(0, service.calculateTotalSales(emptySales));
        assertEquals(0, service.calculateAverageSales(emptySales));
        assertEquals(0, service.countMonthsBelowAverage(emptySales));
        assertEquals(0, service.countMonthsAboveAverage(emptySales));
    }

    @Test
    void shouldHandleSingleElement() {
        StatsService service = new StatsService();
        long[] singleSale = {100};

        assertEquals(100, service.calculateTotalSales(singleSale));
        assertEquals(100, service.calculateAverageSales(singleSale));
        assertEquals(1, service.findPeakSalesMonth(singleSale));
        assertEquals(1, service.findMinSalesMonth(singleSale));
        assertEquals(0, service.countMonthsBelowAverage(singleSale));
        assertEquals(0, service.countMonthsAboveAverage(singleSale));
    }

    @Test
    void shouldHandleLargeNumbers() {
        StatsService service = new StatsService();
        long[] largeSales = {5_000_000_000L, 3_000_000_000L, 4_000_000_000L};

        assertEquals(12_000_000_000L, service.calculateTotalSales(largeSales));
        assertEquals(4_000_000_000.0, service.calculateAverageSales(largeSales));
        assertEquals(1, service.findPeakSalesMonth(largeSales));
        assertEquals(2, service.findMinSalesMonth(largeSales));
    }
}
