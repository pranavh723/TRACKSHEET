package com.google.android.gms.internal.ads;

import M1.r;
import N2.c;
import Q1.m;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import io.flutter.plugins.firebase.crashlytics.Constants;

/* renamed from: com.google.android.gms.internal.ads.zm  reason: case insensitive filesystem */
public final class C2004zm extends C1308jt {

    /* renamed from: r  reason: collision with root package name */
    public final Context f18060r;

    /* renamed from: s  reason: collision with root package name */
    public final C0710Cd f18061s;

    public C2004zm(Context context, C0710Cd cd) {
        super(((Integer) r.f3035d.f3038c.a(H7.d8)).intValue(), context, "AdMobOfflineBufferedPings.db");
        this.f18060r = context;
        this.f18061s = cd;
    }

    public static void f(SQLiteDatabase sQLiteDatabase, m mVar) {
        SQLiteDatabase sQLiteDatabase2;
        String str;
        sQLiteDatabase.beginTransaction();
        try {
            sQLiteDatabase2 = sQLiteDatabase;
            try {
                Cursor query = sQLiteDatabase2.query("offline_buffered_pings", new String[]{Constants.TIMESTAMP, "url"}, "event_state = 1", (String[]) null, (String) null, (String) null, "timestamp ASC", (String) null);
                int count = query.getCount();
                String[] strArr = new String[count];
                int i6 = 0;
                while (query.moveToNext()) {
                    int columnIndex = query.getColumnIndex(Constants.TIMESTAMP);
                    int columnIndex2 = query.getColumnIndex("url");
                    if (columnIndex2 != -1) {
                        long j = query.getLong(columnIndex);
                        String string = query.getString(columnIndex2);
                        if (string == null) {
                            str = "";
                        } else {
                            Uri parse = Uri.parse(string);
                            L1.m.f2706B.j.getClass();
                            String encodedQuery = parse.getEncodedQuery();
                            Uri.Builder clearQuery = parse.buildUpon().clearQuery();
                            clearQuery.appendQueryParameter("bd", Long.toString(System.currentTimeMillis() - j));
                            str = String.valueOf(clearQuery.build()) + "&" + encodedQuery;
                        }
                        strArr[i6] = str;
                    }
                    i6++;
                }
                query.close();
                sQLiteDatabase2.delete("offline_buffered_pings", "event_state = ?", new String[]{Integer.toString(1)});
                sQLiteDatabase2.setTransactionSuccessful();
                sQLiteDatabase2.endTransaction();
                for (int i7 = 0; i7 < count; i7++) {
                    mVar.e(strArr[i7]);
                }
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                sQLiteDatabase2.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabase2 = sQLiteDatabase;
            Throwable th22 = th;
            sQLiteDatabase2.endTransaction();
            throw th22;
        }
    }

    public final void a(String str) {
        b(new C1356kx(str, 4));
    }

    public final void b(C1220hr hrVar) {
        V4 v42 = new V4(6, this);
        C0710Cd cd = this.f18061s;
        c b6 = cd.b(v42);
        b6.a(new C1575pw(0, b6, new C1747tt(25, hrVar)), cd);
    }

    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE offline_buffered_pings (timestamp INTEGER PRIMARY_KEY, gws_query_id TEXT, url TEXT, event_state INTEGER)");
    }

    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i6, int i7) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS offline_buffered_pings");
    }

    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i6, int i7) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS offline_buffered_pings");
    }
}
