package pl.mkrstudio.truefootballnm.matchEvents;

import android.content.Context;
import java.util.Random;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.activities.MatchActivity;

/* loaded from: classes2.dex */
public class ShotMissed extends MatchEvent {
    public ShotMissed(Context context) {
        MatchActivity matchActivity = (MatchActivity) context;
        this.delay = matchActivity.getCommentarySpeed();
        this.context = context;
        matchActivity.getEvents().add(new ActionEnd(context));
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent, java.lang.Runnable
    public void run() {
        ((MatchActivity) this.context).getCommentaryTV().setTextColor(-1);
        ((MatchActivity) this.context).getCommentaryTV().setText(new String[]{this.context.getResources().getString(R.string.shotMissedAction1), this.context.getResources().getString(R.string.shotMissedAction2), this.context.getResources().getString(R.string.shotMissedAction3), this.context.getResources().getString(R.string.shotMissedAction4)}[new Random().nextInt(4)]);
    }
}
