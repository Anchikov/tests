package api;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.List;

import static io.restassured.RestAssured.given;

public class RegresTest {
    private final static String URL = "https://reqres.in";

    @Test
    public void checkAvatarAndIdTest() {
        Specifications.installSpeification(Specifications.requestSpec(URL), Specifications.responseSpecOk200());
        List<UserData> users = given()
        .when()

                .get("/api/users?page=2")
                .then().log().all()
                .extract().jsonPath().getList("data", UserData.class);

        users.stream().forEach(x-> Assertions.assertTrue(x.getAvatar().contains(x.getId().toString())));
        Assertions.assertTrue(users.stream().allMatch(x->x.getEmail().endsWith("@reqres.in")));

    }
}
