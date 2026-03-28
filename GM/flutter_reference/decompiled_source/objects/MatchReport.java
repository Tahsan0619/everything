package pl.mkrstudio.truefootballnm.objects;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import pl.mkrstudio.truefootballnm.enums.MatchEventType;

/* loaded from: classes.dex */
public class MatchReport implements Serializable {
    private ArrayList<MatchReportEvent> events = new ArrayList<>(30);

    public int getStatsForPlayer(Player p, MatchEventType met) {
        Iterator<MatchReportEvent> it = this.events.iterator();
        int i = 0;
        while (it.hasNext()) {
            MatchReportEvent next = it.next();
            if (met == MatchEventType.GOAL) {
                if (next.getPlayer() == p) {
                    if (next.getType() != MatchEventType.PENALTY_GOAL && next.getType() != MatchEventType.GOAL) {
                    }
                    i++;
                }
            } else if (next.getPlayer() == p && next.getType() == met) {
                i++;
            }
        }
        return i;
    }

    void deleteEventsAfterRedCard(Match match, MatchReportEvent mre) {
        ArrayList arrayList = new ArrayList();
        Iterator<MatchReportEvent> it = this.events.iterator();
        while (it.hasNext()) {
            MatchReportEvent next = it.next();
            if (next.getTime() >= mre.getTime() && next.getPlayer() == mre.getPlayer() && next.getType() != mre.getType()) {
                arrayList.add(next);
                if (next.getType() == MatchEventType.GOAL || next.getType() == MatchEventType.PENALTY_GOAL || next.getType() == MatchEventType.OWN_GOAL) {
                    if (next.getTeam() == match.getHomeTeam()) {
                        match.setHomeResult((byte) (match.getHomeResult() - 1));
                    }
                    if (next.getTeam() == match.getAwayTeam()) {
                        match.setAwayResult((byte) (match.getAwayResult() - 1));
                    }
                }
            }
        }
    }

    void sort() {
        Collections.sort(this.events, new Comparator() { // from class: pl.mkrstudio.truefootballnm.objects.MatchReport.1
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                MatchReportEvent matchReportEvent = (MatchReportEvent) o1;
                MatchReportEvent matchReportEvent2 = (MatchReportEvent) o2;
                if (matchReportEvent.getTime() < matchReportEvent2.getTime()) {
                    return -1;
                }
                if (matchReportEvent.getTime() != matchReportEvent2.getTime()) {
                    return 1;
                }
                if (matchReportEvent.getType() == MatchEventType.YELLOW_CARD && matchReportEvent2.getType() == MatchEventType.RED_CARD) {
                    return -1;
                }
                return (matchReportEvent.getType() == MatchEventType.RED_CARD && matchReportEvent2.getType() == MatchEventType.YELLOW_CARD) ? 1 : 0;
            }
        });
    }

    byte getSecondYellowCardTime(Player player) {
        sort();
        Iterator<MatchReportEvent> it = this.events.iterator();
        byte b = -1;
        while (it.hasNext()) {
            MatchReportEvent next = it.next();
            if (next.getPlayer() == player && next.getType() == MatchEventType.YELLOW_CARD) {
                if (b == -1) {
                    b = next.getTime();
                } else {
                    return next.getTime();
                }
            }
        }
        return (byte) -1;
    }

    public ArrayList<MatchReportEvent> getEvents() {
        return this.events;
    }

    public void setEvents(ArrayList<MatchReportEvent> events) {
        this.events = events;
    }
}
