package praktikum.data;

import com.github.javafaker.Faker;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import org.junit.After;
import org.junit.Before;
import org.junit.BeforeClass;
import praktikum.model.UserRequest;
import praktikum.steps.UserSteps;

import static org.apache.http.HttpStatus.SC_OK;

public class BaseTest {

    protected Faker faker;
    protected UserSteps userSteps;
    protected UserRequest testUser;
    protected String accessToken;
    protected io.restassured.response.Response response;

    @BeforeClass
    public static void setUpBaseClass() {
        RestAssured.baseURI = TestsData.BASE_URL;
        RestAssured.filters(new AllureRestAssured());
    }

    @Before
    public void setUpBase() {
        faker = new Faker();
        userSteps = new UserSteps();
        testUser = new UserRequest(
                faker.internet().emailAddress(),
                faker.internet().password(6, 10),
                faker.name().username()
        );
    }

    @After
    public void tearDownBase() {
        if (response != null && response.statusCode() == SC_OK) {
            accessToken = response.path("accessToken");
            userSteps.deleteUser(accessToken);
        }
    }
}