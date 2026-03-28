package pl.mkrstudio.truefootballnm.activities;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Toast;
import com.firebase.client.core.Constants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.ObjectOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.StringTokenizer;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.adapters.SavedGameAdapter;
import pl.mkrstudio.truefootballnm.helpers.LocaleHelper;
import pl.mkrstudio.truefootballnm.objects.SavedGame;
import pl.mkrstudio.truefootballnm.objects.UserData;
import pl.mkrstudio.truefootballnm.objects.UserDataSerializable;
import pl.mkrstudio.truefootballnm.views.CustomFontTextView;

/* loaded from: classes2.dex */
public class SaveGameActivity extends Activity {
    Button deleteButton;
    boolean isSDPresent;
    Button saveButton;
    UserData ud;
    List<SavedGame> savedGames = new ArrayList();
    SaveGameActivity act = this;
    private final Handler handler = new Handler() { // from class: pl.mkrstudio.truefootballnm.activities.SaveGameActivity.3
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.arg1 == 1) {
                Toast.makeText(SaveGameActivity.this.getApplicationContext(), msg.obj.toString(), 1).show();
            }
        }
    };

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(1);
        setContentView(R.layout.activity_save);
        this.isSDPresent = Environment.getExternalStorageState().equals("mounted");
        initViews();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LocaleHelper.getCustomConfig(newBase));
    }

    void disable(Button b) {
        b.setEnabled(false);
    }

    void enable(Button b) {
        b.setEnabled(true);
    }

    void deleteGame(int position) {
        File binFile = this.savedGames.get(position).getBinFile();
        if (binFile != null && binFile.exists()) {
            binFile.delete();
        }
        File infoFile = this.savedGames.get(position).getInfoFile();
        if (infoFile != null && infoFile.exists()) {
            infoFile.delete();
        }
        this.savedGames.remove(position);
    }

    void listSaves() {
        File file;
        File file2;
        boolean mkdir;
        boolean z;
        Throwable th;
        DataInputStream dataInputStream;
        FileInputStream fileInputStream;
        String str;
        FileInputStream fileInputStream2;
        DataInputStream dataInputStream2;
        String str2;
        String str3;
        String str4 = Constants.DOT_INFO;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        this.savedGames = new ArrayList();
        getFilesDir();
        int i = 0;
        int i2 = 0;
        while (i2 < 2) {
            if (i2 == 0) {
                file2 = getFilesDir();
                if (!file2.exists()) {
                    mkdir = file2.mkdir();
                    boolean z2 = mkdir;
                    file = file2;
                    z = z2;
                }
                file = file2;
                z = true;
            } else if (i2 == 1 && this.isSDPresent) {
                file2 = new File(getExternalFilesDir(null), "True Football National Manager");
                if (!file2.exists()) {
                    mkdir = file2.mkdir();
                    boolean z22 = mkdir;
                    file = file2;
                    z = z22;
                }
                file = file2;
                z = true;
            } else {
                file = null;
                z = true;
            }
            if (file != null && z) {
                for (File file3 : file.listFiles()) {
                    int lastIndexOf = file3.getName().lastIndexOf(46);
                    if (lastIndexOf > 0) {
                        str3 = file3.getName().substring(lastIndexOf + 1);
                        str2 = file3.getName().substring(i, lastIndexOf);
                    } else {
                        str2 = "";
                        str3 = str2;
                    }
                    Log.d("ext", str3);
                    Log.d(AppMeasurementSdk.ConditionalUserProperty.NAME, str2);
                    if (str3.equals("bin")) {
                        arrayList.add(str2);
                    } else if (str3.equals("info")) {
                        arrayList2.add(str2);
                    } else if (str3.equals("sav")) {
                        this.savedGames.add(new SavedGame(file3, null, new StringTokenizer(str2, "_").nextToken(), file3.lastModified(), false));
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str5 = (String) it.next();
                    if (arrayList2.contains(str5)) {
                        arrayList3.add(str5);
                    }
                }
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    String str6 = (String) it2.next();
                    try {
                        fileInputStream2 = new FileInputStream(new File(file, str6 + str4));
                    } catch (Exception e) {
                        e = e;
                        str = str4;
                        fileInputStream2 = null;
                    } catch (Throwable th2) {
                        th = th2;
                        dataInputStream = null;
                        fileInputStream = null;
                    }
                    try {
                        dataInputStream2 = new DataInputStream(fileInputStream2);
                        try {
                            try {
                                str = str4;
                            } catch (Exception e2) {
                                e = e2;
                                str = str4;
                            }
                            try {
                            } catch (Exception e3) {
                                e = e3;
                                System.err.println("Error: " + e.getMessage());
                                dataInputStream2.close();
                                fileInputStream2.close();
                                str4 = str;
                            }
                            try {
                                SavedGame savedGame = new SavedGame(new File(file, str6 + ".bin"), new File(file, str6 + str4), new BufferedReader(new InputStreamReader(dataInputStream2)).readLine(), new File(file, str6 + ".bin").lastModified(), i2 == 1);
                                dataInputStream2.close();
                                this.savedGames.add(savedGame);
                                try {
                                    dataInputStream2.close();
                                    fileInputStream2.close();
                                } catch (Exception e4) {
                                    e4.printStackTrace();
                                }
                            } catch (Exception e5) {
                                e = e5;
                                System.err.println("Error: " + e.getMessage());
                                dataInputStream2.close();
                                fileInputStream2.close();
                                str4 = str;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileInputStream = fileInputStream2;
                            dataInputStream = dataInputStream2;
                            try {
                                dataInputStream.close();
                                fileInputStream.close();
                                throw th;
                            } catch (Exception e6) {
                                e6.printStackTrace();
                                throw th;
                            }
                        }
                    } catch (Exception e7) {
                        e = e7;
                        str = str4;
                        dataInputStream2 = null;
                        System.err.println("Error: " + e.getMessage());
                        dataInputStream2.close();
                        fileInputStream2.close();
                        str4 = str;
                    } catch (Throwable th4) {
                        th = th4;
                        fileInputStream = fileInputStream2;
                        dataInputStream = null;
                    }
                    str4 = str;
                }
            }
            i2++;
            str4 = str4;
            i = 0;
        }
        ListView listView = (ListView) findViewById(R.id.savedGames);
        ArrayList arrayList4 = new ArrayList();
        for (SavedGame savedGame2 : this.savedGames) {
            HashMap hashMap = new HashMap();
            hashMap.put("team", savedGame2.getTeamName());
            hashMap.put("date", "" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(savedGame2.getDateTime())));
            arrayList4.add(hashMap);
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put("team", getResources().getString(R.string.newSave));
        hashMap2.put("date", "");
        arrayList4.add(hashMap2);
        SavedGameAdapter savedGameAdapter = new SavedGameAdapter(this, 0, arrayList4);
        listView.setAdapter((ListAdapter) savedGameAdapter);
        listView.setOnItemClickListener(new AnonymousClass1(savedGameAdapter, arrayList4));
        disable(this.deleteButton);
        disable(this.saveButton);
    }

    /* renamed from: pl.mkrstudio.truefootballnm.activities.SaveGameActivity$1, reason: invalid class name */
    class AnonymousClass1 implements AdapterView.OnItemClickListener {
        final /* synthetic */ ArrayList val$saveMaps;
        final /* synthetic */ SavedGameAdapter val$savedGameAdapter;

        AnonymousClass1(final SavedGameAdapter val$savedGameAdapter, final ArrayList val$saveMaps) {
            this.val$savedGameAdapter = val$savedGameAdapter;
            this.val$saveMaps = val$saveMaps;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> arg0, View arg1, final int arg2, long arg3) {
            this.val$savedGameAdapter.setSelectedPosition(arg2);
            if (arg2 > -1) {
                if (arg2 != this.val$saveMaps.size() - 1) {
                    SaveGameActivity saveGameActivity = SaveGameActivity.this;
                    saveGameActivity.enable(saveGameActivity.deleteButton);
                    SaveGameActivity.this.deleteButton.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.SaveGameActivity.1.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View v) {
                            final Dialog dialog = new Dialog(SaveGameActivity.this.act);
                            dialog.requestWindowFeature(1);
                            dialog.setContentView(R.layout.dialog_are_you_sure);
                            ((CustomFontTextView) dialog.findViewById(R.id.content)).setText(R.string.areYouSureToDelete);
                            ((Button) dialog.findViewById(R.id.yes)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.SaveGameActivity.1.1.1
                                @Override // android.view.View.OnClickListener
                                public void onClick(View arg02) {
                                    SaveGameActivity.this.deleteGame(arg2);
                                    SaveGameActivity.this.listSaves();
                                    dialog.dismiss();
                                }
                            });
                            ((Button) dialog.findViewById(R.id.no)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.SaveGameActivity.1.1.2
                                @Override // android.view.View.OnClickListener
                                public void onClick(View arg02) {
                                    dialog.cancel();
                                }
                            });
                            dialog.show();
                        }
                    });
                } else {
                    SaveGameActivity saveGameActivity2 = SaveGameActivity.this;
                    saveGameActivity2.disable(saveGameActivity2.deleteButton);
                }
                SaveGameActivity saveGameActivity3 = SaveGameActivity.this;
                saveGameActivity3.enable(saveGameActivity3.saveButton);
                SaveGameActivity.this.saveButton.setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.SaveGameActivity.1.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v) {
                        int i = arg2;
                        if (i == SaveGameActivity.this.savedGames.size()) {
                            i = -1;
                        }
                        SaveGameActivity.this.new SaveProgressTask(SaveGameActivity.this.act, i).execute(new String[0]);
                    }
                });
            }
        }
    }

    void initViews() {
        ((ImageView) findViewById(R.id.exit_icon)).setOnClickListener(new View.OnClickListener() { // from class: pl.mkrstudio.truefootballnm.activities.SaveGameActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                SaveGameActivity.this.finish();
            }
        });
        this.deleteButton = (Button) findViewById(R.id.delete);
        this.saveButton = (Button) findViewById(R.id.save);
        disable(this.deleteButton);
        disable(this.saveButton);
        listSaves();
    }

    boolean save() {
        File filesDir = getFilesDir();
        if (!filesDir.exists() ? filesDir.mkdir() : true) {
            UserData userData = (UserData) getApplication();
            UserDataSerializable userDataSerializable = new UserDataSerializable();
            userDataSerializable.copyData(userData);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(filesDir, (userData.getChosenCountry().getCode() + "_" + System.currentTimeMillis()) + ".sav"));
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
                objectOutputStream.writeObject(userDataSerializable);
                objectOutputStream.close();
                fileOutputStream.close();
                return true;
            } catch (Exception e) {
                Message obtainMessage = this.handler.obtainMessage();
                obtainMessage.arg1 = 1;
                obtainMessage.obj = e.toString() + "\n" + e.getStackTrace()[0] + "\n" + e.getStackTrace()[1] + "\n" + e.getStackTrace()[2];
                this.handler.sendMessage(obtainMessage);
                return false;
            }
        }
        Log.d("failure", "kurwa");
        return false;
    }

    public class SaveProgressTask extends AsyncTask<String, Void, Boolean> {
        Activity activity;
        private Dialog dialog;
        int position;
        private boolean saved;

        public SaveProgressTask(SaveGameActivity activity, int position) {
            this.position = position;
            this.activity = activity;
            this.dialog = new Dialog(activity);
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.dialog.requestWindowFeature(1);
            this.dialog.setContentView(R.layout.dialog_loading);
            this.dialog.setCancelable(false);
            this.dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            ((CustomFontTextView) this.dialog.findViewById(R.id.loadingTV)).setText(R.string.saving);
            this.dialog.show();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(final Boolean success) {
            try {
                this.dialog.dismiss();
                this.dialog = null;
            } catch (Exception unused) {
            }
            SaveGameActivity.this.finish();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Boolean doInBackground(final String... args) {
            int i;
            try {
                SaveGameActivity.this.setResult(2);
                boolean save = SaveGameActivity.this.save();
                this.saved = save;
                if (save && (i = this.position) > -1) {
                    SaveGameActivity.this.deleteGame(i);
                }
                Thread.sleep(3000L);
                return true;
            } catch (Exception e) {
                Log.e("tag", "error", e);
                return false;
            }
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (StartActivity.backgrounds) {
            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.mainLayout);
            int nextInt = new Random().nextInt(3);
            if (nextInt == 0) {
                linearLayout.setBackgroundResource(R.drawable.bg);
            } else if (nextInt == 1) {
                linearLayout.setBackgroundResource(R.drawable.bg2);
            } else {
                if (nextInt != 2) {
                    return;
                }
                linearLayout.setBackgroundResource(R.drawable.bg3);
            }
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.mainLayout);
        if (linearLayout.getBackground() != null) {
            linearLayout.getBackground().setCallback(null);
        }
        super.onPause();
    }
}
