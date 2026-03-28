package pl.mkrstudio.truefootballnm.dialogs;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.activities.MainMenuActivity;
import pl.mkrstudio.truefootballnm.adapters.MailAdapter;
import pl.mkrstudio.truefootballnm.objects.Message;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class MessageDialog extends Dialog {
    Message m;
    List<Message> msgs;
    UserData ud;

    public MessageDialog(final Context context, Message message, List<Message> messages, final MailAdapter mailAdapter, UserData ud) {
        super(context);
        requestWindowFeature(1);
        setContentView(R.layout.dialog_message);
        this.ud = ud;
        this.m = message;
        this.msgs = messages;
        showMessage();
        ((Button) findViewById(R.id.leftButton)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.dialogs.MessageDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                int indexOf = MessageDialog.this.msgs.indexOf(MessageDialog.this.m);
                if (indexOf < MessageDialog.this.msgs.size() - 1) {
                    int i = indexOf + 1;
                    mailAdapter.setSelectedPosition(i);
                    MessageDialog messageDialog = MessageDialog.this;
                    messageDialog.m = messageDialog.msgs.get(i);
                    MessageDialog.this.m.setRead(true);
                    mailAdapter.setRead(i);
                    ((MainMenuActivity) context).updateNumberOfUnreadMessages(false);
                    MessageDialog.this.showMessage();
                }
            }
        });
        ((Button) findViewById(R.id.rightButton)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.dialogs.MessageDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                int indexOf = MessageDialog.this.msgs.indexOf(MessageDialog.this.m);
                if (indexOf > 0) {
                    int i = indexOf - 1;
                    mailAdapter.setSelectedPosition(i);
                    MessageDialog messageDialog = MessageDialog.this;
                    messageDialog.m = messageDialog.msgs.get(i);
                    MessageDialog.this.m.setRead(true);
                    mailAdapter.setRead(i);
                    ((MainMenuActivity) context).updateNumberOfUnreadMessages(false);
                    MessageDialog.this.showMessage();
                }
            }
        });
    }

    void showMessage() {
        CustomFontTextView customFontTextView = (CustomFontTextView) findViewById(R.id.date);
        CustomFontTextView customFontTextView2 = (CustomFontTextView) findViewById(R.id.from);
        CustomFontTextView customFontTextView3 = (CustomFontTextView) findViewById(R.id.from2);
        CustomFontTextView customFontTextView4 = (CustomFontTextView) findViewById(R.id.content);
        ImageView imageView = (ImageView) findViewById(R.id.face);
        customFontTextView.setText(this.m.getDate());
        if (this.m.isPressArticle()) {
            customFontTextView2.setVisibility(8);
            customFontTextView3.setVisibility(8);
            imageView.setBackgroundResource(R.drawable.press_article_big);
        } else {
            customFontTextView2.setVisibility(0);
            customFontTextView3.setVisibility(0);
            customFontTextView2.setText(getContext().getString(getContext().getResources().getIdentifier(this.m.getAuthorId(), "string", getContext().getPackageName())));
            if (this.m.getAuthorId().equals("chairman")) {
                imageView.setBackgroundResource(this.ud.getChairmanFaceResource());
            }
            if (this.m.getAuthorId().equals("assistant")) {
                imageView.setBackgroundResource(this.ud.getAssistantFaceResource());
            }
        }
        String str = "";
        for (int i = 0; i < this.m.getContentIds().size(); i++) {
            String str2 = this.m.getContentIds().get(i);
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.m.getContentParams().get(i));
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                String str3 = (String) arrayList.get(i2);
                int identifier = getContext().getResources().getIdentifier(str3.toLowerCase(new Locale("en")), "string", getContext().getPackageName());
                if (identifier != 0) {
                    try {
                        arrayList.set(i2, getContext().getString(identifier));
                    } catch (Exception unused) {
                    }
                } else {
                    int identifier2 = getContext().getResources().getIdentifier(str3.toUpperCase(new Locale("en")), "string", getContext().getPackageName());
                    if (identifier2 != 0) {
                        arrayList.set(i2, getContext().getString(identifier2));
                    }
                }
            }
            if (arrayList.size() < 1) {
                str = str + getContext().getString(getContext().getResources().getIdentifier(str2, "string", getContext().getPackageName()));
            } else if (arrayList.size() < 2) {
                str = str + String.format(getContext().getString(getContext().getResources().getIdentifier(str2, "string", getContext().getPackageName())), arrayList.get(0));
            } else if (arrayList.size() < 3) {
                str = str + String.format(getContext().getString(getContext().getResources().getIdentifier(str2, "string", getContext().getPackageName())), arrayList.get(0), arrayList.get(1));
            } else if (arrayList.size() < 4) {
                str = str + String.format(getContext().getString(getContext().getResources().getIdentifier(str2, "string", getContext().getPackageName())), arrayList.get(0), arrayList.get(1), arrayList.get(2));
            } else if (arrayList.size() < 5) {
                str = str + String.format(getContext().getString(getContext().getResources().getIdentifier(str2, "string", getContext().getPackageName())), arrayList.get(0), arrayList.get(1), arrayList.get(2), arrayList.get(3));
            }
        }
        customFontTextView4.setText(str);
        Button button = (Button) findViewById(R.id.leftButton);
        Button button2 = (Button) findViewById(R.id.rightButton);
        int indexOf = this.msgs.indexOf(this.m);
        if (indexOf == this.msgs.size() - 1) {
            button.setVisibility(4);
        } else {
            button.setVisibility(0);
        }
        if (indexOf == 0) {
            button2.setVisibility(4);
        } else {
            button2.setVisibility(0);
        }
        if (this.msgs.size() == 1) {
            ((LinearLayout) findViewById(R.id.buttons)).setVisibility(8);
        }
    }
}
