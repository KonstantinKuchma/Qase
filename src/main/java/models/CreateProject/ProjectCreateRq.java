package models.CreateProject;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProjectCreateRq {// создаем модель ответа, объявляем все атрибуты, содержащиеся в джсон отвте

    @SerializedName("title")//название как в джсоне, нужно для того, что бы указать значения типа "тест_тест"
    @Expose//аннотация, для выбора конкретных полей при сериализации
    private String title;//название по джава конвенции(камел кейз)
    @SerializedName("code")
    @Expose
    private String code;
    @SerializedName("description")
    @Expose
    private String description;
    @SerializedName("access")
    @Expose
    private String access;
    @SerializedName("group")
    @Expose
    private String group;
}
