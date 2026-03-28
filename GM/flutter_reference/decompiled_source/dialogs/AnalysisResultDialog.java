package pl.mkrstudio.truefootballnm.dialogs;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import com.shaded.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.activities.TacticsActivity;
import pl.mkrstudio.truefootballnm.objects.TeamAnalysis;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class AnalysisResultDialog extends Dialog {
    CustomFontTextView notRecommendedTacticsTV;
    CustomFontTextView recommendedTacticsTV;
    CustomFontTextView resultsTV;
    Button tacticsButton;
    TeamAnalysis teamAnalysis;

    public AnalysisResultDialog(final Context context, UserData ud, TeamAnalysis teamAnalysis) {
        super(context);
        requestWindowFeature(1);
        setContentView(R.layout.dialog_analysis_results);
        ((ImageView) findViewById(R.id.face)).setBackgroundResource(ud.getAssistantFaceResource());
        this.teamAnalysis = teamAnalysis;
        initViews();
    }

    void initViews() {
        this.resultsTV = (CustomFontTextView) findViewById(R.id.analysisResultsTV);
        this.recommendedTacticsTV = (CustomFontTextView) findViewById(R.id.recommendedTV);
        this.notRecommendedTacticsTV = (CustomFontTextView) findViewById(R.id.notRecommendedTV);
        String[] stringArray = getContext().getResources().getStringArray(R.array.gameplays);
        String[] stringArray2 = getContext().getResources().getStringArray(R.array.pressings);
        String[] stringArray3 = getContext().getResources().getStringArray(R.array.offsideTraps);
        String[] stringArray4 = getContext().getResources().getStringArray(R.array.timeWastings);
        this.resultsTV.setText(String.format(getContext().getString(R.string.analysis_results), getContext().getString(getContext().getResources().getIdentifier(this.teamAnalysis.getAnalyzedTeam().getCountry().getCode(), "string", getContext().getPackageName())), this.teamAnalysis.getAnalyzedTeam().getTactics().getFormation().getName(), stringArray[this.teamAnalysis.getAnalyzedTeam().getTactics().getGameplay().ordinal()]));
        this.recommendedTacticsTV.setText(getContext().getString(R.string.formation) + ": " + this.teamAnalysis.getAnalysisResults().get(0).getFormation().getName() + "\n" + getContext().getString(R.string.gameplay) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + stringArray[this.teamAnalysis.getAnalysisResults().get(0).getGameplay().ordinal()] + "\n" + getContext().getString(R.string.pressing) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + stringArray2[this.teamAnalysis.getAnalysisResults().get(0).getPressing().ordinal()] + "\n" + getContext().getString(R.string.timeWasting) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + stringArray4[this.teamAnalysis.getAnalysisResults().get(0).getTimeWasting().ordinal()] + "\n" + getContext().getString(R.string.offsideTraps) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + stringArray3[this.teamAnalysis.getAnalysisResults().get(0).getOffsideTraps().ordinal()]);
        this.notRecommendedTacticsTV.setText(getContext().getString(R.string.formation) + ": " + this.teamAnalysis.getAnalysisResults().get(1).getFormation().getName() + "\n" + getContext().getString(R.string.gameplay) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + stringArray[this.teamAnalysis.getAnalysisResults().get(1).getGameplay().ordinal()] + "\n" + getContext().getString(R.string.pressing) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + stringArray2[this.teamAnalysis.getAnalysisResults().get(1).getPressing().ordinal()] + "\n" + getContext().getString(R.string.timeWasting) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + stringArray4[this.teamAnalysis.getAnalysisResults().get(1).getTimeWasting().ordinal()] + "\n" + getContext().getString(R.string.offsideTraps) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + stringArray3[this.teamAnalysis.getAnalysisResults().get(1).getOffsideTraps().ordinal()]);
        Button button = (Button) findViewById(R.id.tactics);
        this.tacticsButton = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.dialogs.AnalysisResultDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                AnalysisResultDialog.this.getContext().startActivity(new Intent(AnalysisResultDialog.this.getContext(), (Class<?>) TacticsActivity.class));
            }
        });
    }
}
