package praktikum.steps;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import praktikum.client.UserClient;
import praktikum.model.UserRequest;

public class UserSteps {

    private final UserClient client = new UserClient();

    @Step("Создание пользователя: {user.email}")
    public Response createUser(UserRequest user) {
        return client.createUser(user);
    }

    @Step("Логин пользователя: {user.email}")
    public Response login(UserRequest user) {
        return client.login(user);
    }

    @Step("Удаление пользователя по токену")
    public void deleteUser(String token) {
        client.deleteUser(token);
    }
}