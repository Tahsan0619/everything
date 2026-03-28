package pl.mkrstudio.truefootballnm.dialogs;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import java.util.Locale;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.activities.CallUpsActivity;
import pl.mkrstudio.truefootballnm.activities.SelectionsActivity;
import pl.mkrstudio.truefootballnm.activities.SquadActivity;
import pl.mkrstudio.truefootballnm.activities.U21Activity;
import pl.mkrstudio.truefootballnm.enums.SuspensionType;
import pl.mkrstudio.truefootballnm.helpers.AchievementHelper;
import pl.mkrstudio.truefootballnm.helpers.ColorHelper;
import pl.mkrstudio.truefootballnm.helpers.MoneyHelper;
import pl.mkrstudio.truefootballnm.objects.CompletePlayer;
import pl.mkrstudio.truefootballnm.objects.Interview;
import pl.mkrstudio.truefootballnm.objects.InterviewQuestion;
import pl.mkrstudio.truefootballnm.objects.Player;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class PlayerInfoDialog extends Dialog {
    boolean selectionsMade;

    public PlayerInfoDialog(final Context context, final Player player, boolean selectionsMade) {
        super(context);
        CompletePlayer completePlayer;
        ImageView imageView;
        CustomFontTextView customFontTextView;
        int i;
        requestWindowFeature(1);
        setContentView(R.layout.dialog_player_info);
        getWindow().setFlags(1024, 1024);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        this.selectionsMade = selectionsMade;
        SharedPreferences sharedPreferences = context.getSharedPreferences("settings", 0);
        float f = sharedPreferences.getFloat("currencyModifier", 1.0f);
        String string = sharedPreferences.getString("currencyName", "EUR");
        ((ImageView) findViewById(R.id.nation)).setImageResource(context.getResources().getIdentifier("pl.mkrstudio.truefootballnm:drawable/" + player.getNationality().getCode().toLowerCase(new Locale("en")), null, null));
        CustomFontTextView customFontTextView2 = (CustomFontTextView) findViewById(R.id.name);
        CustomFontTextView customFontTextView3 = (CustomFontTextView) findViewById(R.id.club);
        CustomFontTextView customFontTextView4 = (CustomFontTextView) findViewById(R.id.statusInClub);
        CustomFontTextView customFontTextView5 = (CustomFontTextView) findViewById(R.id.age);
        CustomFontTextView customFontTextView6 = (CustomFontTextView) findViewById(R.id.value);
        CustomFontTextView customFontTextView7 = (CustomFontTextView) findViewById(R.id.skill);
        CustomFontTextView customFontTextView8 = (CustomFontTextView) findViewById(R.id.preferredPosition);
        CustomFontTextView customFontTextView9 = (CustomFontTextView) findViewById(R.id.otherPositions);
        CustomFontTextView customFontTextView10 = (CustomFontTextView) findViewById(R.id.capsGoals);
        CustomFontTextView customFontTextView11 = (CustomFontTextView) findViewById(R.id.charisma);
        ImageView imageView2 = (ImageView) findViewById(R.id.shapeImage);
        CustomFontTextView customFontTextView12 = (CustomFontTextView) findViewById(R.id.condition);
        CustomFontTextView customFontTextView13 = (CustomFontTextView) findViewById(R.id.morale);
        CustomFontTextView customFontTextView14 = (CustomFontTextView) findViewById(R.id.goalkeeping);
        CustomFontTextView customFontTextView15 = (CustomFontTextView) findViewById(R.id.tackling);
        CustomFontTextView customFontTextView16 = (CustomFontTextView) findViewById(R.id.strength);
        CustomFontTextView customFontTextView17 = (CustomFontTextView) findViewById(R.id.heading);
        CustomFontTextView customFontTextView18 = (CustomFontTextView) findViewById(R.id.passing);
        CustomFontTextView customFontTextView19 = (CustomFontTextView) findViewById(R.id.crossing);
        CustomFontTextView customFontTextView20 = (CustomFontTextView) findViewById(R.id.technique);
        CustomFontTextView customFontTextView21 = (CustomFontTextView) findViewById(R.id.agility);
        CustomFontTextView customFontTextView22 = (CustomFontTextView) findViewById(R.id.shooting);
        customFontTextView2.setText(player.getName());
        CompletePlayer completePlayer2 = (CompletePlayer) player;
        if (completePlayer2.getClub() != null) {
            customFontTextView3.setText(completePlayer2.getClub().getName());
            int clubStatus = completePlayer2.getClubStatus();
            Context context2 = getContext();
            completePlayer = completePlayer2;
            Resources resources = getContext().getResources();
            imageView = imageView2;
            StringBuilder sb = new StringBuilder();
            customFontTextView = customFontTextView11;
            sb.append(NotificationCompat.CATEGORY_STATUS);
            sb.append(clubStatus);
            customFontTextView4.setText(context2.getString(resources.getIdentifier(sb.toString(), "string", getContext().getPackageName())));
        } else {
            completePlayer = completePlayer2;
            imageView = imageView2;
            customFontTextView = customFontTextView11;
            customFontTextView3.setText("-");
            customFontTextView4.setText("-");
        }
        customFontTextView5.setText(((int) player.getAge()) + "");
        customFontTextView6.setText(MoneyHelper.format(player.getValue((double) f), string));
        customFontTextView7.setText(((int) player.getSkill()) + "");
        customFontTextView8.setText(player.getFirstPosition().name());
        if (player.getSecondPosition() != null) {
            customFontTextView9.setText(player.getSecondPosition().name());
        } else {
            customFontTextView9.setText("-");
        }
        customFontTextView10.setText(player.getCaps() + "A/" + player.getGoals());
        CustomFontTextView customFontTextView23 = customFontTextView;
        customFontTextView23.setText(((int) player.getCharisma()) + "");
        imageView.setImageResource(player.getDrawableForShape(player.getShape(), context.getResources(), context.getPackageName()));
        customFontTextView12.setText(((int) player.getCondition()) + "%");
        customFontTextView13.setText(((int) player.getMorale()) + "");
        customFontTextView14.setText(((int) player.getGoalkeeping()) + "");
        customFontTextView15.setText(((int) player.getTackling()) + "");
        customFontTextView16.setText(((int) player.getStrength()) + "");
        customFontTextView17.setText(((int) player.getHeading()) + "");
        customFontTextView18.setText(((int) player.getPassing()) + "");
        customFontTextView19.setText(((int) player.getCrossing()) + "");
        customFontTextView20.setText(((int) player.getTechnique()) + "");
        customFontTextView21.setText(((int) player.getAgility()) + "");
        customFontTextView22.setText(((int) player.getShooting()) + "");
        customFontTextView7.setTextColor(ColorHelper.getColor(player.getSkill()));
        customFontTextView23.setTextColor(ColorHelper.getColor(player.getCharisma()));
        customFontTextView12.setTextColor(ColorHelper.getConditionColor(player.getCondition()));
        customFontTextView13.setTextColor(ColorHelper.getColor(player.getMorale()));
        customFontTextView14.setTextColor(ColorHelper.getColor(player.getGoalkeeping()));
        customFontTextView15.setTextColor(ColorHelper.getColor(player.getTackling()));
        customFontTextView16.setTextColor(ColorHelper.getColor(player.getStrength()));
        customFontTextView17.setTextColor(ColorHelper.getColor(player.getHeading()));
        customFontTextView18.setTextColor(ColorHelper.getColor(player.getPassing()));
        customFontTextView19.setTextColor(ColorHelper.getColor(player.getCrossing()));
        customFontTextView20.setTextColor(ColorHelper.getColor(player.getTechnique()));
        customFontTextView21.setTextColor(ColorHelper.getColor(player.getAgility()));
        customFontTextView22.setTextColor(ColorHelper.getColor(player.getShooting()));
        final Button button = (Button) findViewById(R.id.call);
        if (completePlayer.getDaysToNextCall() != 0) {
            button.setEnabled(false);
        } else {
            button.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.dialogs.PlayerInfoDialog.1
                @Override // android.view.View.OnClickListener
                public void onClick(View arg0) {
                    button.setEnabled(false);
                    ((CompletePlayer) player).setDaysToNextCall((byte) 7);
                    Interview interview = new Interview((String) null, player, new ArrayList(), new ArrayList());
                    interview.getQuestions().add(new InterviewQuestion("playerCallGreeting", null));
                    InterviewDialog interviewDialog = new InterviewDialog(this.getContext(), interview, null);
                    interviewDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: pl.mkrstudio.truefootballnm.dialogs.PlayerInfoDialog.1.1
                        @Override // android.content.DialogInterface.OnDismissListener
                        public void onDismiss(DialogInterface arg02) {
                            this.show();
                            ((CustomFontTextView) PlayerInfoDialog.this.findViewById(R.id.morale)).setText(((int) player.getMorale()) + "");
                            byte b = 0;
                            for (Player player2 : player.getNationality().getPlayers()) {
                                if (b < player2.getMorale()) {
                                    b = player2.getMorale();
                                }
                            }
                            for (Player player3 : player.getNationality().getNationalTeam().getPlayers()) {
                                if (b < player3.getMorale()) {
                                    b = player3.getMorale();
                                }
                            }
                            AchievementHelper.setAchievementResult(9, b, PlayerInfoDialog.this.getContext());
                            AchievementHelper.setAchievementResult(2, 1, PlayerInfoDialog.this.getContext());
                        }
                    });
                    this.dismiss();
                    interviewDialog.show();
                }
            });
        }
        final UserData userData = (UserData) getContext().getApplicationContext();
        final Button button2 = (Button) findViewById(R.id.addToFirstTeam);
        if (player.getNationality().getNationalTeam().getPlayers().contains(player)) {
            button2.setVisibility(8);
        } else if (userData.isSelectionsMade()) {
            button2.setEnabled(false);
        } else {
            button2.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.dialogs.PlayerInfoDialog.2
                @Override // android.view.View.OnClickListener
                public void onClick(View arg0) {
                    player.setSelection((byte) -1);
                    player.getNationality().getNationalTeam().getPlayers().add(player);
                    player.getNationality().getPlayers().remove(player);
                    userData.getU21Team().remove(player);
                    button2.setEnabled(false);
                    Context context3 = context;
                    if (context3 instanceof SelectionsActivity) {
                        ((SelectionsActivity) context3).refreshList();
                    } else if (context3 instanceof U21Activity) {
                        ((U21Activity) context3).refreshList();
                    }
                    PlayerInfoDialog.this.dismiss();
                }
            });
        }
        final Button button3 = (Button) findViewById(R.id.addToU21);
        if (player.getAge() > 21) {
            button3.setEnabled(false);
        } else if (userData.isSelectionsMade()) {
            button3.setEnabled(false);
        } else if (!userData.getU21Team().contains(player)) {
            button3.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.dialogs.PlayerInfoDialog.3
                @Override // android.view.View.OnClickListener
                public void onClick(View arg0) {
                    player.setSelection((byte) -1);
                    player.getNationality().getNationalTeam().getPlayers().remove(player);
                    player.getNationality().getPlayers().remove(player);
                    userData.getU21Team().add(player);
                    button3.setEnabled(false);
                    Context context3 = context;
                    if (context3 instanceof SquadActivity) {
                        ((SquadActivity) context3).updatePositionsAfterRemoving(player);
                        ((SquadActivity) context).showSquad();
                    } else if (context3 instanceof CallUpsActivity) {
                        ((CallUpsActivity) context3).showPlayers();
                        ((CallUpsActivity) context).enableOrDisableButton();
                    } else if (context3 instanceof SelectionsActivity) {
                        ((SelectionsActivity) context3).refreshList();
                    } else if (context3 instanceof U21Activity) {
                        ((U21Activity) context3).refreshList();
                    }
                    PlayerInfoDialog.this.dismiss();
                }
            });
        } else {
            button3.setText(R.string.removeFromU21);
            button3.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.dialogs.PlayerInfoDialog.4
                @Override // android.view.View.OnClickListener
                public void onClick(View arg0) {
                    player.setSelection((byte) -1);
                    player.getNationality().getPlayers().add(player);
                    userData.getU21Team().remove(player);
                    button3.setEnabled(false);
                    Context context3 = context;
                    if (context3 instanceof SquadActivity) {
                        ((SquadActivity) context3).updatePositionsAfterRemoving(player);
                        ((SquadActivity) context).showSquad();
                    } else if (context3 instanceof CallUpsActivity) {
                        ((CallUpsActivity) context3).showPlayers();
                        ((CallUpsActivity) context).enableOrDisableButton();
                    } else if (context3 instanceof SelectionsActivity) {
                        ((SelectionsActivity) context3).refreshList();
                    } else if (context3 instanceof U21Activity) {
                        ((U21Activity) context3).refreshList();
                    }
                    PlayerInfoDialog.this.dismiss();
                }
            });
        }
        final Button button4 = (Button) findViewById(R.id.removeFromFirstTeam);
        if (selectionsMade) {
            button4.setEnabled(false);
        }
        if (!player.getNationality().getNationalTeam().getPlayers().contains(player)) {
            button4.setVisibility(8);
        } else {
            button4.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.dialogs.PlayerInfoDialog.5
                @Override // android.view.View.OnClickListener
                public void onClick(View arg0) {
                    player.getNationality().getNationalTeam().getPlayers().remove(player);
                    player.getNationality().getPlayers().add(player);
                    button4.setEnabled(false);
                    Context context3 = context;
                    if (context3 instanceof SquadActivity) {
                        ((SquadActivity) context3).updatePositionsAfterRemoving(player);
                        ((SquadActivity) context).showSquad();
                    } else if (context3 instanceof CallUpsActivity) {
                        ((CallUpsActivity) context3).showPlayers();
                        ((CallUpsActivity) context).enableOrDisableButton();
                    } else if (context3 instanceof SelectionsActivity) {
                        ((SelectionsActivity) context3).refreshList();
                    } else if (context3 instanceof U21Activity) {
                        ((U21Activity) context3).refreshList();
                    }
                    PlayerInfoDialog.this.dismiss();
                }
            });
        }
        View findViewById = findViewById(R.id.injuryOrSuspensionLine);
        CustomFontTextView customFontTextView24 = (CustomFontTextView) findViewById(R.id.injury);
        CustomFontTextView customFontTextView25 = (CustomFontTextView) findViewById(R.id.suspension);
        if (player.isInjured() || player.isSuspended()) {
            findViewById.setVisibility(0);
            if (player.isInjured()) {
                customFontTextView24.setVisibility(0);
                i = 0;
                customFontTextView24.setText(String.format(context.getResources().getString(R.string.injuredFor), "" + ((player.getInjury().getDaysLeft() / 7) + 1)));
            } else {
                i = 0;
                customFontTextView24.setVisibility(8);
            }
            if (player.isSuspended()) {
                customFontTextView25.setVisibility(i);
                customFontTextView25.setText(R.string.suspendedFor);
                if (player.getSuspension().getType() == SuspensionType.CONTINENTAL_CHAMPIONSHIP) {
                    if (player.getNationality().getContinent().getId() == 1) {
                        customFontTextView25.append(" (" + context.getResources().getString(R.string.europa_cup) + ")");
                        return;
                    }
                    if (player.getNationality().getContinent().getId() == 2) {
                        customFontTextView25.append(" (" + context.getResources().getString(R.string.south_america_cup) + ")");
                        return;
                    }
                    if (player.getNationality().getContinent().getId() == 3) {
                        customFontTextView25.append(" (" + context.getResources().getString(R.string.north_america_cup) + ")");
                        return;
                    }
                    if (player.getNationality().getContinent().getId() == 4) {
                        customFontTextView25.append(" (" + context.getResources().getString(R.string.africa_cup) + ")");
                        return;
                    }
                    if (player.getNationality().getContinent().getId() == 5) {
                        customFontTextView25.append(" (" + context.getResources().getString(R.string.asian_cup) + ")");
                        return;
                    }
                    if (player.getNationality().getContinent().getId() == 6) {
                        customFontTextView25.append(" (" + context.getResources().getString(R.string.oceania_cup) + ")");
                        return;
                    }
                    return;
                }
                if (player.getSuspension().getType() == SuspensionType.CONTINENTAL_CHAMPIONSHIP_QUALIFICATION) {
                    if (player.getNationality().getContinent().getId() == 1) {
                        customFontTextView25.append(" (" + context.getResources().getString(R.string.ec_qualification) + ")");
                        return;
                    }
                    if (player.getNationality().getContinent().getId() == 2 || player.getNationality().getContinent().getId() == 3) {
                        return;
                    }
                    if (player.getNationality().getContinent().getId() == 4) {
                        customFontTextView25.append(" (" + context.getResources().getString(R.string.ac_qualification) + ")");
                        return;
                    }
                    if (player.getNationality().getContinent().getId() == 5) {
                        customFontTextView25.append(" (" + context.getResources().getString(R.string.asian_cup_qualification) + ")");
                        return;
                    }
                    player.getNationality().getContinent().getId();
                    return;
                }
                if (player.getSuspension().getType() == SuspensionType.WORLD_CUP) {
                    customFontTextView25.append(" (" + context.getResources().getString(R.string.world_cup) + ")");
                    return;
                }
                if (player.getSuspension().getType() == SuspensionType.WORLD_CUP_QUALIFICATION) {
                    if (player.getNationality().getContinent().getId() == 1) {
                        customFontTextView25.append(" (" + context.getResources().getString(R.string.wc_qualification_europe) + ")");
                        return;
                    }
                    if (player.getNationality().getContinent().getId() == 2) {
                        customFontTextView25.append(" (" + context.getResources().getString(R.string.wc_qualification_south_america) + ")");
                        return;
                    }
                    if (player.getNationality().getContinent().getId() == 3) {
                        customFontTextView25.append(" (" + context.getResources().getString(R.string.wc_qualification_north_america) + ")");
                        return;
                    }
                    if (player.getNationality().getContinent().getId() == 4) {
                        customFontTextView25.append(" (" + context.getResources().getString(R.string.wc_qualification_africa) + ")");
                        return;
                    }
                    if (player.getNationality().getContinent().getId() == 5) {
                        customFontTextView25.append(" (" + context.getResources().getString(R.string.wc_qualification_asia) + ")");
                        return;
                    }
                    if (player.getNationality().getContinent().getId() == 6) {
                        customFontTextView25.append(" (" + context.getResources().getString(R.string.wc_qualification_oceania) + ")");
                        return;
                    }
                    return;
                }
                return;
            }
            customFontTextView25.setVisibility(8);
            return;
        }
        findViewById.setVisibility(8);
        customFontTextView24.setVisibility(8);
        customFontTextView25.setVisibility(8);
    }
}
