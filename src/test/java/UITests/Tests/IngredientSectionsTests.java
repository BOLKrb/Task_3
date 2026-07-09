package UITests.Tests;

import UITests.BaseTest.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.junit.jupiter.api.Test;

public class IngredientSectionsTests extends BaseTest {

    @Test
    @Description("Проверка переключения на раздел 'Булки' и отображения списка булок")
    public void bunIngredientSection() {
        String bun = "Булки";
        String filling = "Начинки";

        selectIngredientSection(filling);
        selectIngredientSection(bun);
        checkActiveIngredientsSection(bun);
    }

    @Test
    @Description("Проверка переключения на раздел 'Соусы' и отображения списка соусов")
    public void sauceIngredientSection() {
        String sauce = "Соусы";

        selectIngredientSection(sauce);
        checkActiveIngredientsSection(sauce);
    }

    @Test
    @Description("Проверка переключения на раздел 'Начинки' и отображения списка начинок")
    public void fillingIngredientSection() {
        String filling = "Начинки";

        selectIngredientSection(filling);
        checkActiveIngredientsSection(filling);
    }

    @Step("Нажать на раздел ингредиентов: {section}")
    private void selectIngredientSection(String section) {
        mainPage.pressIngredientsSection(section);
        mainPage.waitForScrollToSelectedIngredient(section);
    }

    @Step("Проверить активный раздел: {section} и название списка ингридиентов")
    private void checkActiveIngredientsSection(String section) {
        mainPage.checkActiveIngredientsSection(section);
        mainPage.checkIngredientsListHeader(section);
    }
}