package praktikum.client;

import io.restassured.response.Response;
import praktikum.model.UserRequest;

import static io.restassured.RestAssured.given;
import static praktikum.data.TestsData.*;

public class UserClient {

    public Response createUser(UserRequest user) {
        return given()
                .header("Content-type", "application/json")
                .body(user)
                .post(REGISTER_PATH);
    }

    public Response login(UserRequest user) {
        return given()
                .header("Content-type", "application/json")
                .body(user)
                .post(LOGIN_PATH);
    }

    public void deleteUser(String token) {
        given()
                .header("Authorization", token)
                .delete(USER_PATH);
    }
}