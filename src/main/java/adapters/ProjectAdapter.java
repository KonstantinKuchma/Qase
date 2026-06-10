package adapters;

import io.restassured.module.jsv.JsonSchemaValidator;
import models.CreateProject.ProjectCreateRq;
import models.CreateProject.ProjectCreateRs;
import models.DeleteProject.ProjectDeleteRs;
import models.GetProject.ProjectGetRs;

import static io.restassured.RestAssured.given;

public class ProjectAdapter extends BaseAdapter {

    public static ProjectCreateRs createProject(ProjectCreateRq projectRq) {//метод создания проекта
        return given()
                .spec(spec)//наследуем из baseadapter
                .body(gson.toJson(projectRq))
                .log().all()
                .when()
                .post("/project")
                .then()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schema/CreateProjectShemaRs.json"))
                .log().all()
                .spec(ok200)
                .extract()
                .as(ProjectCreateRs.class);//валидция ответа, используем соданную модель ответа
    }

    public static ProjectGetRs getProject(String code) {
        return given()
                .spec(spec)
                .pathParam("code", code)
                .log().all()
                .when()
                .get("/project/{code}")
                .then()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schema/GetProjectShemaRs.json"))
                .log().all()
                .spec(ok200)
                .extract()
                .as(ProjectGetRs.class);//валидция ответа, используем соданную модель ответа
    }

    public static ProjectDeleteRs deleteProject(String code) {//метод удаления проекта по коду
        return given()
                .spec(spec)//наследуем из baseadapter
                .pathParams("code", code)
                .log().all()
                .when()
                .delete("/project/{code}")
                .then()
                .log().all()
                .spec(ok200)
                .extract()
                .as(ProjectDeleteRs.class);//валидция ответа, используем соданную модель ответа
    }
}