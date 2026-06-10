package tests;

import models.CreateCase.CaseCreateRq;
import models.CreateCase.CaseCreateRs;
import org.testng.annotations.Test;

import static adapters.CaseAdapter.createCase;
import static org.testng.Assert.assertTrue;

public class CaseTest {

    CaseCreateRq rq = CaseCreateRq.builder()
            .description("test1")
            .preconditions("pretest")
            .postconditions("posttest")
            .title("testpflb1")
            .severity(1)
            .automation(0)
            .isManual(1)
            .isToBeAutomated(0)
            .stepsType("classic")
            .build();

    @Test
    public void checkCreateCase() {
        CaseCreateRs rs = createCase(rq, "ITM001");
        assertTrue(rs.status);
    }
}
