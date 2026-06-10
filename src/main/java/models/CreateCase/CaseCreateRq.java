package models.CreateCase;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CaseCreateRq {
    @SerializedName("description")//название как в джсоне, нужно для того, что бы указать значения типа "тест_тест"
    @Expose//аннотация, для выбора конкретных полей при сериализации
    private String description;//название по джава конвенции(камел кейз)
    @SerializedName("preconditions")
    @Expose
    private String preconditions;
    @SerializedName("postconditions")
    @Expose
    private String postconditions;
    @SerializedName("title")
    @Expose
    private String title;
    @SerializedName("severity")
    @Expose
    private Integer severity;
    @SerializedName("automation")
    @Expose
    private Integer automation;
    @SerializedName("isManual")
    @Expose
    private Integer isManual;
    @SerializedName("isToBeAutomated")
    @Expose
    private Integer isToBeAutomated;
    @SerializedName("steps_type")
    @Expose
    private String stepsType;
}
