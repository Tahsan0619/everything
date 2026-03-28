package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;

/* loaded from: classes.dex */
public class InterviewQuestion implements Serializable {
    Object param;
    String questionId;

    public InterviewQuestion(String questionId, Object param) {
        this.questionId = questionId;
        this.param = param;
    }

    public String getQuestionId() {
        return this.questionId;
    }

    public void setQuestionId(String questionId) {
        this.questionId = questionId;
    }

    public Object getParam() {
        return this.param;
    }

    public void setParam(Object param) {
        this.param = param;
    }
}
