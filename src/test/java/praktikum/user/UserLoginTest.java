package praktikum.user;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.Before;
import org.junit.Test;
import praktikum.data.BaseTest;
import praktikum.model.UserRequest;

import static org.apache.http.HttpStatus.*;
import static org.hamcrest.Matchers.*;
import static praktikum.data.TestsData.ERROR_INVALID_CREDENTIALS;

public class UserLoginTest extends BaseTest {

    @Before
    public void setUpUserLoginTest() {
        response = userSteps.createUser(testUser);
    }

    @Test
    @DisplayName("Вход под существующим пользователем -> 200")
    @Description("Авторизация с корректными данными")
    public void loginExistingUserSuccessTest() {
        response.then()
                .statusCode(SC_OK)
                .body("success", is(true))
                .body("accessToken", notNullValue())
                .body("refreshToken", notNullValue())
                .body("user.email", equalTo(testUser.getEmail().toLowerCase()))
                .body("user.name", equalTo(testUser.getName()));
    }

    @Test
    @DisplayName("Вход с неверным email -> 401")
    @Description("Неверный email, корректный пароль")
    public void loginWithWrongEmailFailureTest() {
        UserRequest wrongEmailUser = new UserRequest(
                faker.internet().emailAddress(),
                testUser.getPassword(),
                testUser.getName()
        );
        Response wrongMailLoginResponse = userSteps.login(wrongEmailUser);
        wrongMailLoginResponse.then()
                .statusCode(SC_UNAUTHORIZED)
                .body("success", is(false))
                .body("message", equalTo(ERROR_INVALID_CREDENTIALS));
    }

    @Test
    @DisplayName("Вход с неверным паролем -> 401")
    @Description("Неверный пароль, корректный email")
    public void loginWithWrongPasswordFailureTest() {
        UserRequest wrongPasswordUser = new UserRequest(
                testUser.getEmail(),
                faker.internet().password(),
                testUser.getName()
        );
        Response wrongPasswordLoginResponse = userSteps.login(wrongPasswordUser);
        wrongPasswordLoginResponse.then()
                .statusCode(SC_UNAUTHORIZED)
                .body("success", is(false))
                .body("message", equalTo(ERROR_INVALID_CREDENTIALS));
    }
}