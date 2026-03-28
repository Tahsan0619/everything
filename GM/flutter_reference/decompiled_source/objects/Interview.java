package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class Interview implements Serializable {
    List<String> answers;
    String date;
    Journalist journalist;
    Player player;
    List<InterviewQuestion> questions;

    public Interview(String date, Player player, List<InterviewQuestion> questions, List<String> answers) {
        this.date = date;
        this.player = player;
        this.questions = questions;
        this.answers = answers;
    }

    public Interview(String date, Journalist journalist, List<InterviewQuestion> questions, List<String> answers) {
        this.date = date;
        this.journalist = journalist;
        this.questions = questions;
        this.answers = answers;
    }

    boolean existsQuestion(String id) {
        Iterator<InterviewQuestion> it = this.questions.iterator();
        while (it.hasNext()) {
            if (it.next().getQuestionId().equals(id)) {
                return true;
            }
        }
        return false;
    }

    public String getDate() {
        return this.date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public Journalist getJournalist() {
        return this.journalist;
    }

    public void setJournalist(Journalist journalist) {
        this.journalist = journalist;
    }

    public List<InterviewQuestion> getQuestions() {
        return this.questions;
    }

    public void setQuestions(List<InterviewQuestion> questions) {
        this.questions = questions;
    }

    public List<String> getAnswers() {
        return this.answers;
    }

    public void setAnswers(List<String> answers) {
        this.answers = answers;
    }

    public Player getPlayer() {
        return this.player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }
}
