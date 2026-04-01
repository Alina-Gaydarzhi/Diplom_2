package praktikum.client;

import io.restassured.response.Response;
import praktikum.model.OrderRequest;

import static io.restassured.RestAssured.given;
import static praktikum.data.TestsData.ORDERS_PATH;

public class OrderClient {

    public Response createOrderWithAuth(OrderRequest order, String token) {
        return given()
                .header("Content-type", "application/json")
                .header("Authorization", token)
                .body(order)
                .post(ORDERS_PATH);
    }

    public Response createOrderWithoutAuth(OrderRequest order) {
        return given()
                .header("Content-type", "application/json")
                .body(order)
                .post(ORDERS_PATH);
    }
}