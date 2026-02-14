package parceltype;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;



public class ParcelTest {

    private ParcelBox <StandardParcel> standardParcelBox;
    private ParcelBox <FragileParcel> fragileParcelBox;
    private ParcelBox <PerishableParcel> perishableParcelBox;

    @BeforeEach
    public void setUp() {
        standardParcelBox = new ParcelBox <>(50);  // Емкость 50 кг
        fragileParcelBox = new ParcelBox<>(30);   // Емкость 30 кг
        perishableParcelBox = new ParcelBox<>(40); // Емкость 40 кг
    }

    @Test
    public void calculateStandardCost() {
        StandardParcel standardParcel = new StandardParcel(
                "Книга",
                10,
                "Екатеринбург",
                23
        );
        double totalCost = standardParcel.calculateDeliveryCost();
        assertEquals(20, totalCost, "Ошибка в расчете стоимости!");
    }

    @Test
    public void calculateFragileCost() {
        FragileParcel fragileParcel = new FragileParcel(
                "Хрустальная посуда",
                7,
                "Москва",
                12
        );
        double totalCost = fragileParcel.calculateDeliveryCost();
        assertEquals(28, totalCost, "Ошибка в расчете стоимости!");
    }

    @Test
    public void calculatePerishableCost() {
        PerishableParcel perishableParcel = new PerishableParcel(
                "Колбаса",
                12,
                "Смоленск",
                13,
                7
        );
        double totalCost = perishableParcel.calculateDeliveryCost();
        assertEquals(36, totalCost, "Ошибка в расчете стоимости!");
    }

    @Test
    public void testMinimalWeightCost() {
        StandardParcel minimalParcel = new StandardParcel(
                "Книга",
                1,
                "Челябинск",
                3
        );
        double totalCost = minimalParcel.calculateDeliveryCost();
        assertEquals(2, totalCost, "Расчет стоимости для минимальной посылки произведен!");
    }

    @Test
    public void testMaximumWeightCost() {
        StandardParcel maximumParcel = new StandardParcel(
                "Тренажер",
                50,
                "Тюмень",
                4
        );
        double totalCost = maximumParcel.calculateDeliveryCost();
        assertEquals(100, totalCost, "Расчет стоимости для максимальной посылки произведен!");
    }

    @Test
    public void testIsExpired() {
        PerishableParcel perishableParcel = new PerishableParcel(
                "Сыр",
                2,
                "Краснодар",
                7,
                5
        );
        assertFalse(perishableParcel.isExpired(12), "Посылка должна быть свежей!");
        assertTrue(perishableParcel.isExpired(13), "Посылка испортилась!");
    }

    @Test
    public void testIsExpiredBoundaryCase() {
        PerishableParcel perishableParcel = new PerishableParcel(
                "Молоко",
                1,
                "Волгоград",
                10,
                7
        );
        assertFalse(perishableParcel.isExpired(17), "Посылка должна быть свежей");
        assertTrue(perishableParcel.isExpired(18), "Посылка испортилась");
    }

    @Test
    public void testAddParcelUnderCapacity() {
        StandardParcel lightParcel = new StandardParcel("Книга", 10, "Екатеринбург", 23);
        standardParcelBox.addParcel(lightParcel);
        assertEquals(1, standardParcelBox.getAllParcels().size(), "Посылка должна быть добавлена в коробку");
    }

    @Test
    public void testAddMediumParcelInPartiallyFilledBox() {
        StandardParcel mediumParcel = new StandardParcel(
                "Электроника",
                25,
                "Саратов",
                15
        );
        standardParcelBox.addParcel(mediumParcel);
        assertEquals(1, standardParcelBox.getAllParcels().size(), "Посылка добавлена");
    }

    @Test
    public void testAddAtExactRemainingSpace() {
        StandardParcel borderlineParcel = new StandardParcel(
                "Музыкальное оборудование",
                50,
                " Калининград",
                1
        );
        standardParcelBox.addParcel(borderlineParcel);
        assertEquals(1, standardParcelBox.getAllParcels().size(), "Посылка добавлена!");
    }

    @Test
    public void testAddParcelExceedsCapacity() {
        StandardParcel heavyParcel = new StandardParcel(
                "Тренажер",
                60,
                "Тюмень",
                4
        );
        standardParcelBox.addParcel(heavyParcel);
        assertEquals(0, standardParcelBox.getAllParcels().size(), "Посылка не добавлена!");

    }
}
