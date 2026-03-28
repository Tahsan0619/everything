package pl.mkrstudio.truefootballnm.helpers;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import pl.mkrstudio.truefootballnm.enums.Position;
import pl.mkrstudio.truefootballnm.objects.Club;
import pl.mkrstudio.truefootballnm.objects.Country;
import pl.mkrstudio.truefootballnm.objects.Name;
import pl.mkrstudio.truefootballnm.objects.PlayerStub;
import pl.mkrstudio.truefootballnm.objects.Stadium;
import pl.mkrstudio.truefootballnm.objects.Zone;

/* loaded from: classes.dex */
public class DataBaseHelper extends SQLiteOpenHelper {
    private static String DATABASE_DIR = "/data/data/pl.mkrstudio.truefootballnm/databases/";
    private final Context context;
    private String database_name;
    private SQLiteDatabase db;

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase arg0) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase arg0, int arg1, int arg2) {
    }

    public DataBaseHelper(Context context, String database) {
        super(context, database == null ? "data49.png" : database, (SQLiteDatabase.CursorFactory) null, 1);
        this.database_name = "data49.png";
        if (database != null) {
            this.database_name = database;
        }
        this.context = context;
    }

    public boolean dataBaseExists() {
        File file = new File(DATABASE_DIR);
        if (!file.exists()) {
            file.mkdir();
        }
        SQLiteDatabase sQLiteDatabase = null;
        boolean z = true;
        try {
            sQLiteDatabase = SQLiteDatabase.openDatabase(DATABASE_DIR + this.database_name, null, 1);
        } catch (Exception unused) {
            z = false;
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.close();
        }
        return z;
    }

    public void copyDataBase() throws IOException {
        if (dataBaseExists()) {
            return;
        }
        InputStream open = this.context.getAssets().open(this.database_name);
        FileOutputStream fileOutputStream = new FileOutputStream(DATABASE_DIR + this.database_name);
        byte[] bArr = new byte[1024];
        while (true) {
            int read = open.read(bArr);
            if (read > 0) {
                fileOutputStream.write(bArr, 0, read);
            } else {
                fileOutputStream.flush();
                fileOutputStream.close();
                open.close();
                return;
            }
        }
    }

    public boolean open() {
        try {
            this.db = SQLiteDatabase.openDatabase(DATABASE_DIR + this.database_name, null, 0);
            return true;
        } catch (Exception e) {
            System.err.println(e);
            return false;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public synchronized void close() {
        SQLiteDatabase sQLiteDatabase = this.db;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.close();
        }
        super.close();
    }

    public String executeQuery(String query) {
        Cursor rawQuery = this.db.rawQuery(query, null);
        String str = "";
        if (rawQuery.moveToFirst()) {
            do {
                str = str + rawQuery.getString(0);
            } while (rawQuery.moveToNext());
        }
        rawQuery.close();
        return str;
    }

    public List<Name> getFirstNamesForCountry(String countryCode) {
        ArrayList arrayList = new ArrayList();
        Cursor rawQuery = this.db.rawQuery("SELECT name, chance FROM first_names WHERE nationality = '" + countryCode + "';", null);
        if (rawQuery.moveToFirst()) {
            do {
                arrayList.add(new Name(rawQuery.getString(0), rawQuery.getInt(1)));
            } while (rawQuery.moveToNext());
        }
        rawQuery.close();
        return arrayList;
    }

    public List<String> getLastNamesForCountry(String countryCode) {
        ArrayList arrayList = new ArrayList();
        Cursor rawQuery = this.db.rawQuery("SELECT name FROM last_names WHERE nationality = '" + countryCode + "';", null);
        if (rawQuery.moveToFirst()) {
            do {
                arrayList.add(rawQuery.getString(0));
            } while (rawQuery.moveToNext());
        }
        rawQuery.close();
        return arrayList;
    }

    public List<Zone> getAllZones() {
        ArrayList arrayList = new ArrayList();
        Cursor rawQuery = this.db.rawQuery("SELECT id, zone_name FROM zones;", null);
        if (rawQuery.moveToFirst()) {
            do {
                arrayList.add(new Zone(rawQuery.getInt(0), rawQuery.getString(1)));
            } while (rawQuery.moveToNext());
        }
        rawQuery.close();
        return arrayList;
    }

    public void addClubsToCountries(List<Country> countries) {
        for (Country country : countries) {
            Cursor rawQuery = this.db.rawQuery("SELECT name, skill FROM teams WHERE country = '" + country.getCode() + "';", null);
            if (rawQuery.moveToFirst()) {
                do {
                    country.addClub(new Club(rawQuery.getString(0), rawQuery.getFloat(1)));
                } while (rawQuery.moveToNext());
            }
            rawQuery.close();
            Collections.sort(country.getClubs(), new Comparator() { // from class: pl.mkrstudio.truefootballnm.helpers.DataBaseHelper.1
                @Override // java.util.Comparator
                public int compare(Object o1, Object o2) {
                    return ((Club) o1).getName().compareTo(((Club) o2).getName());
                }
            });
        }
    }

    public void addStadiumsToCountries(List<Country> countries) {
        for (Country country : countries) {
            Cursor rawQuery = this.db.rawQuery("SELECT city, capacity, importance FROM stadiums WHERE country = '" + country.getCode() + "';", null);
            if (rawQuery.moveToFirst()) {
                do {
                    country.addStadium(new Stadium(country, rawQuery.getString(0), rawQuery.getInt(1), (byte) rawQuery.getInt(2), -1));
                } while (rawQuery.moveToNext());
            }
            rawQuery.close();
            Cursor rawQuery2 = this.db.rawQuery("SELECT city, capacity, importance, year FROM future_stadiums WHERE country = '" + country.getCode() + "';", null);
            if (rawQuery2.moveToFirst()) {
                do {
                    country.addFutureStadium(new Stadium(country, rawQuery2.getString(0), rawQuery2.getInt(1), (byte) rawQuery2.getInt(2), rawQuery2.getInt(3)));
                } while (rawQuery2.moveToNext());
            }
            rawQuery2.close();
        }
    }

    public void addRegionalBelongingsToCountries(List<Country> countries, List<Zone> zones) {
        Zone zone;
        for (Country country : countries) {
            Cursor rawQuery = this.db.rawQuery("SELECT zone_id FROM regional_zones_belonging WHERE country_code = '" + country.getCode() + "';", null);
            if (rawQuery.moveToFirst()) {
                Zone zoneWithId = Zone.getZoneWithId(rawQuery.getInt(0), zones);
                zone = rawQuery.moveToNext() ? Zone.getZoneWithId(rawQuery.getInt(0), zones) : null;
                r3 = zoneWithId;
            } else {
                zone = null;
            }
            if (r3 != null) {
                r3.getCountries().add(country);
            }
            if (zone != null) {
                zone.getCountries().add(country);
            }
            rawQuery.close();
        }
    }

    public List<Country> getAllCountries(List<Zone> zones, final Context context) {
        ArrayList arrayList = new ArrayList();
        Cursor rawQuery = this.db.rawQuery("SELECT code, continent_id, skill, ranking, national_stadium_percentage, primary_color, secondary_color, faces FROM countries;", null);
        if (rawQuery.moveToFirst()) {
            do {
                arrayList.add(new Country(rawQuery.getString(0), Zone.getZoneWithId(rawQuery.getInt(1), zones), null, null, rawQuery.getFloat(2), rawQuery.getInt(3), (byte) rawQuery.getInt(4), rawQuery.getString(5), rawQuery.getString(6), rawQuery.getString(7)));
            } while (rawQuery.moveToNext());
        }
        rawQuery.close();
        Collections.sort(arrayList, new Comparator() { // from class: pl.mkrstudio.truefootballnm.helpers.DataBaseHelper.2
            @Override // java.util.Comparator
            public int compare(Object o1, Object o2) {
                return ((Country) o1).getNationalTeam().getName(context).compareTo(((Country) o2).getNationalTeam().getName(context));
            }
        });
        return arrayList;
    }

    public Map<String, List<PlayerStub>> getAllPlayers() {
        HashMap hashMap = new HashMap();
        Cursor rawQuery = this.db.rawQuery("SELECT name, club, age, country, position, skill, caps, goals FROM players;", null);
        Random random = new Random();
        if (rawQuery.moveToFirst()) {
            do {
                byte b = (byte) ((((byte) rawQuery.getInt(5)) - 2) + random.nextInt(5));
                if (b > 99) {
                    b = 99;
                }
                PlayerStub playerStub = new PlayerStub(rawQuery.getString(0), (byte) rawQuery.getInt(2), rawQuery.getString(3), rawQuery.getString(1), (rawQuery.getString(4) == null || rawQuery.getString(4).equals("")) ? null : Position.valueOf(rawQuery.getString(4)), b < 1 ? (byte) 1 : b, rawQuery.getInt(6), rawQuery.getInt(7));
                if (hashMap.get(rawQuery.getString(3)) == null) {
                    hashMap.put(rawQuery.getString(3), new ArrayList());
                }
                ((List) hashMap.get(rawQuery.getString(3))).add(playerStub);
            } while (rawQuery.moveToNext());
        }
        rawQuery.close();
        return hashMap;
    }
}
