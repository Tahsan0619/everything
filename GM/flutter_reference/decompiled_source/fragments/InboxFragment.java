package pl.mkrstudio.truefootballnm.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Locale;
import pl.mkrstudio.truefootballnm.BuildConfig;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.activities.MainMenuActivity;
import pl.mkrstudio.truefootballnm.adapters.MailAdapter;
import pl.mkrstudio.truefootballnm.dialogs.MessageDialog;
import pl.mkrstudio.truefootballnm.objects.Message;
import pl.mkrstudio.truefootballnm.objects.UserData;

/* loaded from: classes2.dex */
public class InboxFragment extends Fragment {
    MailAdapter mailAdapter;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (container == null) {
            return null;
        }
        LinearLayout linearLayout = (LinearLayout) inflater.inflate(R.layout.fragment_inbox, container, false);
        UserData userData = (UserData) getActivity().getApplication();
        sortMessages(userData);
        showMessageList(userData, linearLayout);
        attachListener(userData, linearLayout);
        return linearLayout;
    }

    public void showMessageList(UserData ud, View view) {
        String str;
        String str2 = "author";
        ArrayList arrayList = new ArrayList();
        for (Message message : ud.getMessages()) {
            HashMap hashMap = new HashMap();
            try {
                hashMap.put(str2, getString(getResources().getIdentifier(message.getAuthorId(), "string", getActivity().getPackageName())));
            } catch (Exception unused) {
                hashMap.put(str2, message.getAuthorId());
            }
            String str3 = "";
            int i = 0;
            while (i < message.getTitleIds().size()) {
                String str4 = message.getTitleIds().get(i);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(message.getTitleParams().get(i));
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    String str5 = (String) arrayList2.get(i2);
                    String str6 = str2;
                    int identifier = getResources().getIdentifier(str5.toLowerCase(new Locale("en")), "string", BuildConfig.APPLICATION_ID);
                    if (identifier != 0) {
                        try {
                            arrayList2.set(i2, getString(identifier));
                        } catch (Exception unused2) {
                        }
                    } else {
                        int identifier2 = getResources().getIdentifier(str5.toUpperCase(new Locale("en")), "string", BuildConfig.APPLICATION_ID);
                        if (identifier2 != 0) {
                            arrayList2.set(i2, getString(identifier2));
                        }
                    }
                    i2++;
                    str2 = str6;
                }
                String str7 = str2;
                if (arrayList2.size() < 1) {
                    str = str3 + getString(getResources().getIdentifier(str4, "string", getActivity().getPackageName()));
                } else if (arrayList2.size() < 2) {
                    str = str3 + String.format(getString(getResources().getIdentifier(str4, "string", getActivity().getPackageName())), arrayList2.get(0));
                } else if (arrayList2.size() < 3) {
                    str = str3 + String.format(getString(getResources().getIdentifier(str4, "string", getActivity().getPackageName())), arrayList2.get(0), arrayList2.get(1));
                } else if (arrayList2.size() < 4) {
                    str = str3 + String.format(getString(getResources().getIdentifier(str4, "string", getActivity().getPackageName())), arrayList2.get(0), arrayList2.get(1), arrayList2.get(2));
                } else {
                    i++;
                    str2 = str7;
                }
                str3 = str;
                i++;
                str2 = str7;
            }
            String str8 = str2;
            hashMap.put("date", message.getDate());
            hashMap.put("title", str3);
            if (message.isRead()) {
                hashMap.put("read", "true");
            } else {
                hashMap.put("read", "false");
            }
            if (message.isPressArticle()) {
                hashMap.put("press", "true");
            } else {
                hashMap.put("press", "false");
            }
            arrayList.add(hashMap);
            str2 = str8;
        }
        ListView listView = (ListView) view.findViewById(R.id.mailList);
        MailAdapter mailAdapter = new MailAdapter(getActivity(), 0, arrayList);
        this.mailAdapter = mailAdapter;
        mailAdapter.setNotifyOnChange(true);
        listView.setAdapter((ListAdapter) this.mailAdapter);
    }

    public void sortMessages(final UserData ud) {
        Collections.sort(ud.getMessages(), new Comparator() { // from class: pl.mkrstudio.truefootballnm.fragments.InboxFragment.1
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                Message message = (Message) o1;
                Message message2 = (Message) o2;
                if (message.getDate().compareTo(message2.getDate()) < 0) {
                    return 1;
                }
                if (message.getDate().compareTo(message2.getDate()) > 0) {
                    return -1;
                }
                if (message.getAuthorId() != null && message2.getAuthorId() == null) {
                    return 1;
                }
                if (message.getAuthorId() == null && message2.getAuthorId() != null) {
                    return -1;
                }
                if (message.getAuthorId() == null && message2.getAuthorId() == null) {
                    return 0;
                }
                if (message.getAuthorId().equals("chairman")) {
                    return 1;
                }
                return message2.getAuthorId().equals("chairman") ? -1 : 0;
            }
        });
    }

    public void attachListener(final UserData ud, View mainView) {
        ((ListView) mainView.findViewById(R.id.mailList)).setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: pl.mkrstudio.truefootballnm.fragments.InboxFragment.2
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                InboxFragment.this.mailAdapter.setSelectedPosition(position);
                Message message = ud.getMessages().get(position);
                message.setRead(true);
                InboxFragment.this.mailAdapter.setRead(position);
                ((MainMenuActivity) InboxFragment.this.getActivity()).updateNumberOfUnreadMessages(false);
                new MessageDialog(InboxFragment.this.getActivity(), message, ud.getMessages(), InboxFragment.this.mailAdapter, ud).show();
                InboxFragment.this.mailAdapter.setRead(position);
            }
        });
    }
}
