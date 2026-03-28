package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class Message implements Serializable {
    String authorId;
    List<String> contentIds;
    List<List<String>> contentParams;
    String date;
    boolean pressArticle;
    boolean read;
    List<String> titleIds;
    List<List<String>> titleParams;

    public Message() {
        this.authorId = "";
        this.read = false;
        this.titleIds = new ArrayList();
        this.titleParams = new ArrayList();
        this.contentIds = new ArrayList();
        this.contentParams = new ArrayList();
        this.pressArticle = false;
    }

    public Message(String date, boolean pressArticle) {
        this.authorId = "";
        this.read = false;
        this.titleIds = new ArrayList();
        this.titleParams = new ArrayList();
        this.contentIds = new ArrayList();
        this.contentParams = new ArrayList();
        this.pressArticle = false;
        this.date = date;
        this.pressArticle = pressArticle;
    }

    public Message(String authorId, List<String> titleIds, List<List<String>> titleParams, List<String> contentIds, List<List<String>> contentParams, boolean pressArticle) {
        this.authorId = "";
        this.read = false;
        this.titleIds = new ArrayList();
        this.titleParams = new ArrayList();
        this.contentIds = new ArrayList();
        this.contentParams = new ArrayList();
        this.pressArticle = false;
        this.authorId = authorId;
        this.titleIds = titleIds;
        this.titleParams = titleParams;
        this.contentIds = contentIds;
        this.contentParams = contentParams;
        this.pressArticle = pressArticle;
    }

    public String getAuthorId() {
        return this.authorId;
    }

    public void setAuthorId(String authorId) {
        this.authorId = authorId;
    }

    public List<String> getTitleIds() {
        return this.titleIds;
    }

    public void setTitleIds(List<String> titleIds) {
        this.titleIds = titleIds;
    }

    public List<List<String>> getTitleParams() {
        return this.titleParams;
    }

    public void setTitleParams(List<List<String>> titleParams) {
        this.titleParams = titleParams;
    }

    public List<String> getContentIds() {
        return this.contentIds;
    }

    public void setContentIds(List<String> contentIds) {
        this.contentIds = contentIds;
    }

    public List<List<String>> getContentParams() {
        return this.contentParams;
    }

    public void setContentParams(List<List<String>> contentParams) {
        this.contentParams = contentParams;
    }

    public String getDate() {
        return this.date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public boolean isRead() {
        return this.read;
    }

    public void setRead(boolean read) {
        this.read = read;
    }

    public boolean isPressArticle() {
        return this.pressArticle;
    }

    public void setPressArticle(boolean pressArticle) {
        this.pressArticle = pressArticle;
    }
}
