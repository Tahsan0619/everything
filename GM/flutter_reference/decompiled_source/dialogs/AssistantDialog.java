package pl.mkrstudio.truefootballnm.dialogs;

import android.app.Dialog;
import android.content.Context;
import android.widget.ImageView;
import java.util.List;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.helpers.ColorHelper;
import pl.mkrstudio.truefootballnm.objects.Country;
import pl.mkrstudio.truefootballnm.objects.Match;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class AssistantDialog extends Dialog {
    CustomFontTextView fewThings;

    public AssistantDialog(final Context context, byte type, UserData ud) {
        super(context);
        requestWindowFeature(1);
        setContentView(R.layout.dialog_assistant);
        ((ImageView) findViewById(R.id.face)).setBackgroundResource(ud.getAssistantFaceResource());
        if (type == 0) {
            initAssistantTacticsHelp(ud);
            return;
        }
        if (type == 1) {
            initAssistantFederation();
        } else if (type == 2) {
            initAssistantTraining();
        } else if (type == 3) {
            initAssistantOpponents();
        }
    }

    void initAssistantTraining() {
        ((CustomFontTextView) findViewById(R.id.assistantTraining)).setVisibility(0);
    }

    void initAssistantFederation() {
        ((CustomFontTextView) findViewById(R.id.assistantFederation)).setVisibility(0);
    }

    void initAssistantOpponents() {
        ((CustomFontTextView) findViewById(R.id.assistantOpponents)).setVisibility(0);
    }

    void initAssistantTacticsHelp(UserData ud) {
        ((CustomFontTextView) findViewById(R.id.assistantHelpTactics)).setVisibility(0);
        this.fewThings = (CustomFontTextView) findViewById(R.id.fewThings);
        setAssistantHelp1(ud);
        setAssistantHelp2(ud);
    }

    void setAssistantHelp1(UserData ud) {
        CustomFontTextView customFontTextView = (CustomFontTextView) findViewById(R.id.assistantTactics1);
        int calculateKnowLevel = ud.calculateKnowLevel();
        if (calculateKnowLevel < 0) {
            return;
        }
        customFontTextView.setVisibility(0);
        this.fewThings.setVisibility(0);
        if (calculateKnowLevel <= 3) {
            customFontTextView.setText(R.string.assistantTactics1a);
        } else if (calculateKnowLevel <= 6) {
            customFontTextView.setText(R.string.assistantTactics1b);
        } else {
            customFontTextView.setText(R.string.assistantTactics1c);
        }
        customFontTextView.setTextColor(ColorHelper.getColor((byte) (calculateKnowLevel * 10)));
    }

    void setAssistantHelp2(UserData ud) {
        CustomFontTextView customFontTextView = (CustomFontTextView) findViewById(R.id.assistantTactics2);
        int calculateFormationKnowLevel = ud.calculateFormationKnowLevel();
        if (calculateFormationKnowLevel < 0) {
            return;
        }
        customFontTextView.setVisibility(0);
        this.fewThings.setVisibility(0);
        if (calculateFormationKnowLevel <= 3) {
            customFontTextView.setText(String.format(getContext().getString(R.string.assistantTactics2a), ud.getChosenCountry().getNationalTeam().getTactics().getFormation().getName()));
        } else if (calculateFormationKnowLevel <= 6) {
            customFontTextView.setText(String.format(getContext().getString(R.string.assistantTactics2b), ud.getChosenCountry().getNationalTeam().getTactics().getFormation().getName()));
        } else {
            customFontTextView.setText(String.format(getContext().getString(R.string.assistantTactics2c), ud.getChosenCountry().getNationalTeam().getTactics().getFormation().getName()));
        }
        customFontTextView.setTextColor(ColorHelper.getColor((byte) (calculateFormationKnowLevel * 10)));
    }

    void setAssistantHelp3(UserData ud) {
        CustomFontTextView customFontTextView = (CustomFontTextView) findViewById(R.id.assistantTactics3);
        List<Match> nextMatches = ud.getNextMatches(ud.getChosenCountry().getNationalTeam(), 1);
        if (nextMatches.isEmpty()) {
            return;
        }
        customFontTextView.setVisibility(0);
        this.fewThings.setVisibility(0);
        Country country = (nextMatches.get(0).getHomeTeam().getCountry() == ud.getChosenCountry() ? nextMatches.get(0).getAwayTeam() : nextMatches.get(0).getHomeTeam()).getCountry();
        if (ud.getChosenCountry().getSkill() - country.getSkill() >= 1.5d) {
            customFontTextView.setText(String.format(getContext().getString(R.string.assistantTactics3a), country.getNationalTeam().getName(getContext())));
        } else if (ud.getChosenCountry().getSkill() - country.getSkill() >= -1.5d) {
            customFontTextView.setText(String.format(getContext().getString(R.string.assistantTactics3b), country.getNationalTeam().getName(getContext())));
        } else {
            customFontTextView.setText(String.format(getContext().getString(R.string.assistantTactics3c), country.getNationalTeam().getName(getContext())));
        }
    }
}
