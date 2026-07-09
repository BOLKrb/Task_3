package API.Service;

import API.GSON.User.UserData;
import API.GSON.User.UserCredentials;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserService {

    public UserService() {
    }

    // Создать пользователя
    public Response createUser(UserData userData) {
        return given()
                .header("Content-Type", "application/json")
                .and()
                .body(userData)
                .when()
                .post("/api/auth/register");
    }

    // Авторизоваться за пользователя
    public Response authUser(UserCredentials credentials) {
        return given()
                .header("Content-Type", "application/json")
                .and()
                .body(credentials)
                .when()
                .post("/api/auth/login");
    }

    // Получить access токен
    public String getUserAccessToken(UserCredentials credentials) {
        Response response = authUser(credentials);
        return response.jsonPath().getString("accessToken");
    }

    // Удалить пользователя
    public void deleteUser(String bearerToken) {
        given()
                .header("Authorization", bearerToken)
                .when()
                .delete("/api/auth/user");
    }
}