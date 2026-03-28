package pl.mkrstudio.truefootballnm.matchEvents;

import android.content.Context;
import android.content.Intent;
import java.util.Random;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.activities.MatchActivity;
import pl.mkrstudio.truefootballnm.activities.SubsActivity;
import pl.mkrstudio.truefootballnm.objects.Team;

/* loaded from: classes2.dex */
public class Injury extends MatchEvent {
    boolean playerInjured;

    public Injury(Team fouledTeam, Context context, boolean playerInjured) {
        MatchActivity matchActivity = (MatchActivity) context;
        this.delay = matchActivity.getCommentarySpeed() * 2;
        this.team = fouledTeam;
        this.player = getPlayerForCard(fouledTeam);
        this.context = context;
        this.playerInjured = playerInjured;
        if (playerInjured) {
            matchActivity.getEvents().add(new ActionEnd(context));
        } else {
            matchActivity.getEvents().add(new Substitution(fouledTeam, this.player, context));
        }
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent
    public void simulate() {
        injurePlayer();
    }

    @Override // pl.mkrstudio.truefootballnm.matchEvents.MatchEvent, java.lang.Runnable
    public void run() {
        ((MatchActivity) this.context).getCommentaryTV().setTextColor(-1);
        if (this.playerInjured) {
            injurePlayer();
            ((MatchActivity) this.context).getTactics().setEnabled(true);
            ((MatchActivity) this.context).getSubs().setEnabled(true);
            ((MatchActivity) this.context).setPause(true);
        }
        ((MatchActivity) this.context).getCommentaryTV().setText(String.format(this.context.getResources().getString(R.string.playerInjured), this.player.getName(), this.team.getName(this.context)));
        ((MatchActivity) this.context).getHandler().postDelayed(new Runnable() { // from class: pl.mkrstudio.truefootballnm.matchEvents.Injury.1
            @Override // java.lang.Runnable
            public void run() {
                ((MatchActivity) Injury.this.context).getCommentaryTV().setText(new String[]{String.format(Injury.this.context.getResources().getString(R.string.playerInjuredAction1), Injury.this.player.getName()), String.format(Injury.this.context.getResources().getString(R.string.playerInjuredAction2), Injury.this.player.getName())}[new Random().nextInt(2)]);
            }
        }, ((MatchActivity) this.context).getCommentarySpeed());
        if (this.playerInjured) {
            ((MatchActivity) this.context).getHandler().postDelayed(new Runnable() { // from class: pl.mkrstudio.truefootballnm.matchEvents.Injury.2
                @Override // java.lang.Runnable
                public void run() {
                    Intent intent = new Intent(Injury.this.context, (Class<?>) SubsActivity.class);
                    intent.putExtra("injuryMode", false);
                    intent.putExtra("subLimit", (byte) (((MatchActivity) Injury.this.context).getSubLimit() - ((MatchActivity) Injury.this.context).getSubsMade()));
                    ((MatchActivity) Injury.this.context).pauseSounds();
                    ((MatchActivity) Injury.this.context).setLineupBeforeSubs(Injury.this.team.getStartingLineup());
                    intent.addFlags(268435456);
                    ((MatchActivity) Injury.this.context).startActivity(intent);
                }
            }, ((MatchActivity) this.context).getCommentarySpeed() * 2);
        }
    }

    void injurePlayer() {
        this.player.setInjury(new pl.mkrstudio.truefootballnm.objects.Injury((byte) 3));
    }
}
