package praktikum.user;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.Test;
import praktikum.data.BaseTest;
import praktikum.model.UserRequest;

import static org.apache.http.HttpStatus.*;
import static org.hamcrest.Matchers.*;
import static praktikum.data.TestsData.*;

public class UserCreateTest extends BaseTest {

    @Test
    @DisplayName("Создание уникального пользователя -> 200")
    @Description("Проверяет успешное создание нового пользователя")
    public void createUniqueUserSuccessTest() {
        response = userSteps.createUser(testUser);
        response.then()
                .statusCode(SC_OK)
                .body("success", is(true));
    }

    @Test
    @DisplayName("Создание уже существующего пользователя -> 403")
    @Description("Попытка создать пользователя с уже использованным email")
    public void createExistingUserFailureTest() {
        response = userSteps.createUser(testUser);
        Response secondResponse = userSteps.createUser(testUser);
        secondResponse.then()
                .statusCode(SC_FORBIDDEN)
                .body("success", is(false))
                .body("message", equalTo(ERROR_USER_EXISTS));
    }

    @Test
    @DisplayName("Создание пользователя без email -> 403")
    @Description("Пропущено обязательное поле email")
    public void createUserWithoutEmail() {
        UserRequest user = new UserRequest(null, "pass", "name");
        response = userSteps.createUser(user);
        response.then()
                .statusCode(SC_FORBIDDEN)
                .body("success", is(false))
                .body("message", equalTo(ERROR_REQUIRED_FIELD));
    }

    @Test
    @DisplayName("Создание пользователя без пароля -> 403")
    @Description("Пропущено обязательное поле password")
    public void createUserWithoutPassword() {
        UserRequest user = new UserRequest("test@mail.com", null, "name");
        response = userSteps.createUser(user);
        response.then()
                .statusCode(SC_FORBIDDEN)
                .body("success", is(false))
                .body("message", equalTo(ERROR_REQUIRED_FIELD));
    }

    @Test
    @DisplayName("Создание пользователя без имени -> 403")
    @Description("Пропущено обязательное поле name")
    public void createUserWithoutName() {
        UserRequest user = new UserRequest("test@mail.com", "pass", null);
        response = userSteps.createUser(user);
        response.then()
                .statusCode(SC_FORBIDDEN)
                .body("success", is(false))
                .body("message", equalTo(ERROR_REQUIRED_FIELD));
    }
}