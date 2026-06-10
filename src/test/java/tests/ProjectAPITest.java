package tests;

import adapters.ProjectAdapter;
import models.CreateProject.ProjectCreateRq;
import models.CreateProject.ProjectCreateRs;
import models.GetProject.ProjectGetRs;
import org.testng.annotations.Test;

import static adapters.ProjectAdapter.createProject;
import static adapters.ProjectAdapter.getProject;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class ProjectAPITest {

    ProjectCreateRq rq = ProjectCreateRq.builder() //создаем запрос с определенными параметрами
            .title("ITM007")
            .code("ITM007")
            .description("test")
            .group("test")
            .access("all")
            .build();

    @Test
    public void checkCRUD() {
        //создание
        ProjectCreateRs rs = createProject(rq);
        assertTrue(rs.status);
        assertEquals(rs.result.code, "ITM007");//создали проект и проверили по его коду
        //получение
        ProjectGetRs rsGet = getProject("ITM007");
        assertTrue(rsGet.status);
        assertEquals(rsGet.result.title, "ITM007");
        assertEquals(rsGet.result.code, "ITM007");
        //удаление
        ProjectAdapter.deleteProject("ITM007");//удаляем созданный проект по коду
    }
}
