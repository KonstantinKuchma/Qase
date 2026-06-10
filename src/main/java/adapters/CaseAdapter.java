package adapters;

import io.restassured.module.jsv.JsonSchemaValidator;
import models.CreateCase.CaseCreateRq;
import models.CreateCase.CaseCreateRs;

import static io.restassured.RestAssured.given;

public class CaseAdapter extends BaseAdapter {

    public static CaseCreateRs createCase(CaseCreateRq caseRq, String code) {//метод создания кейса
        return given()
                .spec(spec)//наследуем из baseadapter
                .pathParams("code", code)
                .body(gson.toJson(caseRq))
                .log().all()
                .when()
                .post("/case/{code}")
                .then()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schema/CreateCaseShemaRs.json"))
                .log().all()
                .spec(ok200)
                .extract()
                .as(CaseCreateRs.class);//валидция ответа, используем соданную модель ответа
    }
}
