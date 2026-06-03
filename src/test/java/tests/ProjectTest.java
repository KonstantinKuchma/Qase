package tests;

import org.testng.annotations.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class ProjectTest extends BaseTest {

    @Test
    public void checkCreateProject() {
        //авторизация
        open("/login");
        $("[name=email]").setValue(user);
        $("[name=password]").setValue(password);
        $(byText("Sign in")).click();//клик по кнопке используя текст ее наименования
        //создаем проект
        $(byText("Create new project")).click();
        $("#project-name").setValue("ITMS007");
        $("#project-code").setValue("5588");
        $(byText("Create project")).click();
        //проверяем,что проект создался
        $("#application-content h1").shouldHave(text("5588 repository"));
        //удаляем проект
        open("/projects");
        deleteProject("ITMS007");
    }

    public void deleteProject(String projectName) {
        $(byText(projectName))//находим проект для удаления
                .ancestor("tr")
                .find("button[aria-label='Open action menu")
                .click();
        $("[data-testid=remove]").click();
        $x("//span[text()='Delete project']").click();
    }
}
