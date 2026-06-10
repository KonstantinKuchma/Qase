package models.CreateCase;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class CaseCreateRs {
    @SerializedName("status")
    @Expose
    public Boolean status;
    @SerializedName("result")
    @Expose
    public Result result;
}
