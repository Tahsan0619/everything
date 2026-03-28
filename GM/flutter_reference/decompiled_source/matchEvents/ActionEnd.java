package pl.mkrstudio.truefootballnm.matchEvents;

import android.content.Context;
import pl.mkrstudio.truefootballnm.activities.MatchActivity;

/* loaded from: classes2.dex */
public class ActionEnd extends MatchEvent {
    public ActionEnd(Context context) {
        this.context = context;
        this.delay = ((MatchActivity) context).getCommentarySpeed();
    }
}
