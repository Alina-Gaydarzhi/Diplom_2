package praktikum.steps;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import praktikum.client.OrderClient;
import praktikum.model.OrderRequest;

public class OrderSteps {

    private final OrderClient client = new OrderClient();

    @Step("Создание заказа с авторизацией")
    public Response createOrderWithAuth(OrderRequest order, String token) {
        return client.createOrderWithAuth(order, token);
    }

    @Step("Создание заказа без авторизации")
    public Response createOrderWithoutAuth(OrderRequest order) {
        return client.createOrderWithoutAuth(order);
    }
}