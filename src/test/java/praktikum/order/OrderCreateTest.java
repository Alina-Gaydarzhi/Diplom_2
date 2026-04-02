package praktikum.order;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.Before;
import org.junit.Test;
import praktikum.data.BaseTest;
import praktikum.model.OrderRequest;
import praktikum.steps.OrderSteps;

import static org.apache.http.HttpStatus.*;
import static org.hamcrest.Matchers.*;
import static praktikum.data.TestsData.*;

public class OrderCreateTest extends BaseTest {

    private OrderSteps orderSteps;
    private String accessToken;

    @Before
    public void setUpOrderCreateTest() {
        orderSteps = new OrderSteps();
        response = userSteps.createUser(testUser);
        accessToken = response.path("accessToken");
    }

    @Test
    @DisplayName("Создание заказа с авторизацией и ингредиентами -> 200")
    @Description("Авторизованный пользователь, несколько ингредиентов")
    public void createOrderWithAuthSuccessTest() {
        OrderRequest order = new OrderRequest(VALID_INGREDIENTS);
        Response orderResponse = orderSteps.createOrderWithAuth(order, accessToken);
        orderResponse.then()
                .statusCode(SC_OK)
                .body("success", is(true));
    }

    @Test
    @DisplayName("Создание заказа с авторизацией и одним ингредиентом -> 200")
    @Description("Авторизованный пользователь, один ингредиент")
    public void createOrderWithSingleIngredientSuccessTest() {
        OrderRequest order = new OrderRequest(SINGLE_INGREDIENT);
        Response orderResponse = orderSteps.createOrderWithAuth(order, accessToken);
        orderResponse.then()
                .statusCode(SC_OK)
                .body("success", is(true));
    }

    @Test
    @DisplayName("Создание заказа без авторизации с ингредиентами -> 200")
    @Description("Неавторизованный пользователь, валидные ингредиенты")
    public void createOrderWithoutAuthSuccessTest() {
        OrderRequest order = new OrderRequest(VALID_INGREDIENTS);
        Response orderResponse = orderSteps.createOrderWithoutAuth(order);
        orderResponse.then()
                .statusCode(SC_OK)
                .body("success", is(true));
    }

    @Test
    @DisplayName("Создание заказа с авторизацией без ингредиентов -> 400")
    @Description("Отсутствуют ингредиенты")
    public void createOrderWithNoIngredientsFailureTest() {
        OrderRequest order = new OrderRequest(null);
        Response orderResponse = orderSteps.createOrderWithAuth(order, accessToken);
        orderResponse.then()
                .statusCode(SC_BAD_REQUEST)
                .body("success", is(false))
                .body("message", equalTo(ERROR_NO_INGREDIENTS));
    }

    @Test
    @DisplayName("Создание заказа с неверным хешем ингредиента -> 500")
    @Description("Невалидный идентификатор ингредиента")
    public void createOrderWithInvalidIngredientHashFailureTest() {
        OrderRequest order = new OrderRequest(INVALID_INGREDIENTS);
        Response orderResponse = orderSteps.createOrderWithAuth(order, accessToken);
        orderResponse.then()
                .statusCode(SC_INTERNAL_SERVER_ERROR);
    }
}