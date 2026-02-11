package B2;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.os.SystemClock;
import com.google.android.gms.internal.ads.C1308jt;
import com.google.android.gms.internal.measurement.C2087n3;
import com.google.android.gms.internal.measurement.C2092o3;
import com.google.android.gms.internal.measurement.O3;
import java.util.Objects;
import m2.C2399a;

/* renamed from: B2.n  reason: case insensitive filesystem */
public final class C0052n extends C1308jt {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f1239r = 1;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ J0 f1240s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0052n(C0055o oVar, Context context) {
        super(context, "google_app_measurement.db");
        Objects.requireNonNull(oVar);
        this.f1240s = oVar;
    }

    public final SQLiteDatabase getWritableDatabase() {
        switch (this.f1239r) {
            case 0:
                C0055o oVar = (C0055o) this.f1240s;
                ((C0088z0) oVar.f768s).getClass();
                V v6 = oVar.f1262w;
                if (v6.f865s != 0) {
                    ((C2399a) v6.f866t).getClass();
                    if (SystemClock.elapsedRealtime() - v6.f865s < 3600000) {
                        throw new SQLiteException("Database open failed");
                    }
                }
                try {
                    return super.getWritableDatabase();
                } catch (SQLiteException unused) {
                    ((C2399a) v6.f866t).getClass();
                    v6.f865s = SystemClock.elapsedRealtime();
                    C0088z0 z0Var = (C0088z0) oVar.f768s;
                    Z z3 = z0Var.f1414w;
                    C0088z0.l(z3);
                    z3.f910x.f("Opening the database failed, dropping and recreating it");
                    if (!z0Var.f1409r.getDatabasePath("google_app_measurement.db").delete()) {
                        Z z6 = z0Var.f1414w;
                        C0088z0.l(z6);
                        z6.f910x.g("Failed to delete corrupted db file", "google_app_measurement.db");
                    }
                    try {
                        SQLiteDatabase writableDatabase = super.getWritableDatabase();
                        v6.f865s = 0;
                        return writableDatabase;
                    } catch (SQLiteException e4) {
                        Z z7 = z0Var.f1414w;
                        C0088z0.l(z7);
                        z7.f910x.g("Failed to open freshly created database", e4);
                        throw e4;
                    }
                }
            default:
                try {
                    return super.getWritableDatabase();
                } catch (SQLiteDatabaseLockedException e6) {
                    throw e6;
                } catch (SQLiteException unused2) {
                    S s6 = (S) this.f1240s;
                    C0088z0 z0Var2 = (C0088z0) s6.f768s;
                    Z z8 = z0Var2.f1414w;
                    C0088z0.l(z8);
                    z8.f910x.f("Opening the local database failed, dropping and recreating it");
                    if (!z0Var2.f1409r.getDatabasePath("google_app_measurement_local.db").delete()) {
                        Z z9 = z0Var2.f1414w;
                        C0088z0.l(z9);
                        z9.f910x.g("Failed to delete corrupted local db file", "google_app_measurement_local.db");
                    }
                    try {
                        return super.getWritableDatabase();
                    } catch (SQLiteException e7) {
                        Z z10 = ((C0088z0) s6.f768s).f1414w;
                        C0088z0.l(z10);
                        z10.f910x.g("Failed to open local database. Events will bypass local storage", e7);
                        return null;
                    }
                }
        }
    }

    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        switch (this.f1239r) {
            case 0:
                Z z3 = ((C0088z0) ((C0055o) this.f1240s).f768s).f1414w;
                C0088z0.l(z3);
                Q0.f(z3, sQLiteDatabase);
                return;
            default:
                Z z6 = ((C0088z0) ((S) this.f1240s).f768s).f1414w;
                C0088z0.l(z6);
                Q0.f(z6, sQLiteDatabase);
                return;
        }
    }

    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i6, int i7) {
        int i8 = this.f1239r;
    }

    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        switch (this.f1239r) {
            case 0:
                SQLiteDatabase sQLiteDatabase2 = sQLiteDatabase;
                String[] strArr = C0055o.f1258x;
                C0088z0 z0Var = (C0088z0) ((C0055o) this.f1240s).f768s;
                Z z3 = z0Var.f1414w;
                C0088z0.l(z3);
                Q0.c(z3, sQLiteDatabase2, "events", "CREATE TABLE IF NOT EXISTS events ( app_id TEXT NOT NULL, name TEXT NOT NULL, lifetime_count INTEGER NOT NULL, current_bundle_count INTEGER NOT NULL, last_fire_timestamp INTEGER NOT NULL, PRIMARY KEY (app_id, name)) ;", "app_id,name,lifetime_count,current_bundle_count,last_fire_timestamp", strArr);
                Z z6 = z0Var.f1414w;
                C0088z0.l(z6);
                Q0.c(z6, sQLiteDatabase2, "events_snapshot", "CREATE TABLE IF NOT EXISTS events_snapshot ( app_id TEXT NOT NULL, name TEXT NOT NULL, lifetime_count INTEGER NOT NULL, current_bundle_count INTEGER NOT NULL, last_fire_timestamp INTEGER NOT NULL, last_bundled_timestamp INTEGER, last_bundled_day INTEGER, last_sampled_complex_event_id INTEGER, last_sampling_rate INTEGER, last_exempt_from_sampling INTEGER, current_session_count INTEGER, PRIMARY KEY (app_id, name)) ;", "app_id,name,lifetime_count,current_bundle_count,last_fire_timestamp,last_bundled_timestamp,last_bundled_day,last_sampled_complex_event_id,last_sampling_rate,last_exempt_from_sampling,current_session_count", (String[]) null);
                C0088z0.l(z6);
                Q0.c(z6, sQLiteDatabase2, "conditional_properties", "CREATE TABLE IF NOT EXISTS conditional_properties ( app_id TEXT NOT NULL, origin TEXT NOT NULL, name TEXT NOT NULL, value BLOB NOT NULL, creation_timestamp INTEGER NOT NULL, active INTEGER NOT NULL, trigger_event_name TEXT, trigger_timeout INTEGER NOT NULL, timed_out_event BLOB,triggered_event BLOB, triggered_timestamp INTEGER NOT NULL, time_to_live INTEGER NOT NULL, expired_event BLOB, PRIMARY KEY (app_id, name)) ;", "app_id,origin,name,value,active,trigger_event_name,trigger_timeout,creation_timestamp,timed_out_event,triggered_event,triggered_timestamp,time_to_live,expired_event", (String[]) null);
                String[] strArr2 = C0055o.f1260z;
                C0088z0.l(z6);
                Q0.c(z6, sQLiteDatabase2, "user_attributes", "CREATE TABLE IF NOT EXISTS user_attributes ( app_id TEXT NOT NULL, name TEXT NOT NULL, set_timestamp INTEGER NOT NULL, value BLOB NOT NULL, PRIMARY KEY (app_id, name)) ;", "app_id,name,set_timestamp,value", strArr2);
                String[] strArr3 = C0055o.f1251A;
                C0088z0.l(z6);
                Q0.c(z6, sQLiteDatabase2, "apps", "CREATE TABLE IF NOT EXISTS apps ( app_id TEXT NOT NULL, app_instance_id TEXT, gmp_app_id TEXT, resettable_device_id_hash TEXT, last_bundle_index INTEGER NOT NULL, last_bundle_end_timestamp INTEGER NOT NULL, PRIMARY KEY (app_id)) ;", "app_id,app_instance_id,gmp_app_id,resettable_device_id_hash,last_bundle_index,last_bundle_end_timestamp", strArr3);
                String[] strArr4 = C0055o.f1253C;
                C0088z0.l(z6);
                Q0.c(z6, sQLiteDatabase2, "queue", "CREATE TABLE IF NOT EXISTS queue ( app_id TEXT NOT NULL, bundle_end_timestamp INTEGER NOT NULL, data BLOB NOT NULL);", "app_id,bundle_end_timestamp,data", strArr4);
                C0088z0.l(z6);
                Q0.c(z6, sQLiteDatabase2, "raw_events_metadata", "CREATE TABLE IF NOT EXISTS raw_events_metadata ( app_id TEXT NOT NULL, metadata_fingerprint INTEGER NOT NULL, metadata BLOB NOT NULL, PRIMARY KEY (app_id, metadata_fingerprint));", "app_id,metadata_fingerprint,metadata", (String[]) null);
                String[] strArr5 = C0055o.f1252B;
                C0088z0.l(z6);
                Q0.c(z6, sQLiteDatabase2, "raw_events", "CREATE TABLE IF NOT EXISTS raw_events ( app_id TEXT NOT NULL, name TEXT NOT NULL, timestamp INTEGER NOT NULL, metadata_fingerprint INTEGER NOT NULL, data BLOB NOT NULL);", "app_id,name,timestamp,metadata_fingerprint,data", strArr5);
                String[] strArr6 = C0055o.f1254D;
                C0088z0.l(z6);
                Q0.c(z6, sQLiteDatabase2, "event_filters", "CREATE TABLE IF NOT EXISTS event_filters ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, filter_id INTEGER NOT NULL, event_name TEXT NOT NULL, data BLOB NOT NULL, PRIMARY KEY (app_id, event_name, audience_id, filter_id));", "app_id,audience_id,filter_id,event_name,data", strArr6);
                String[] strArr7 = C0055o.E;
                C0088z0.l(z6);
                Q0.c(z6, sQLiteDatabase2, "property_filters", "CREATE TABLE IF NOT EXISTS property_filters ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, filter_id INTEGER NOT NULL, property_name TEXT NOT NULL, data BLOB NOT NULL, PRIMARY KEY (app_id, property_name, audience_id, filter_id));", "app_id,audience_id,filter_id,property_name,data", strArr7);
                C0088z0.l(z6);
                Q0.c(z6, sQLiteDatabase2, "audience_filter_values", "CREATE TABLE IF NOT EXISTS audience_filter_values ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, current_results BLOB, PRIMARY KEY (app_id, audience_id));", "app_id,audience_id,current_results", (String[]) null);
                String[] strArr8 = C0055o.f1255F;
                C0088z0.l(z6);
                Q0.c(z6, sQLiteDatabase2, "app2", "CREATE TABLE IF NOT EXISTS app2 ( app_id TEXT NOT NULL, first_open_count INTEGER NOT NULL, PRIMARY KEY (app_id));", "app_id,first_open_count", strArr8);
                C0088z0.l(z6);
                Q0.c(z6, sQLiteDatabase2, "main_event_params", "CREATE TABLE IF NOT EXISTS main_event_params ( app_id TEXT NOT NULL, event_id TEXT NOT NULL, children_to_process INTEGER NOT NULL, main_event BLOB NOT NULL, PRIMARY KEY (app_id));", "app_id,event_id,children_to_process,main_event", (String[]) null);
                C0088z0.l(z6);
                Q0.c(z6, sQLiteDatabase2, "default_event_params", "CREATE TABLE IF NOT EXISTS default_event_params ( app_id TEXT NOT NULL, parameters BLOB NOT NULL, PRIMARY KEY (app_id));", "app_id,parameters", (String[]) null);
                String[] strArr9 = C0055o.f1256G;
                C0088z0.l(z6);
                Q0.c(z6, sQLiteDatabase2, "consent_settings", "CREATE TABLE IF NOT EXISTS consent_settings ( app_id TEXT NOT NULL, consent_state TEXT NOT NULL, PRIMARY KEY (app_id));", "app_id,consent_state", strArr9);
                O3.a();
                String[] strArr10 = C0055o.f1257H;
                C0088z0.l(z6);
                Q0.c(z6, sQLiteDatabase2, "trigger_uris", "CREATE TABLE IF NOT EXISTS trigger_uris ( app_id TEXT NOT NULL, trigger_uri TEXT NOT NULL, timestamp_millis INTEGER NOT NULL, source INTEGER NOT NULL);", "app_id,trigger_uri,source,timestamp_millis", strArr10);
                C0088z0.l(z6);
                Q0.c(z6, sQLiteDatabase2, "upload_queue", "CREATE TABLE IF NOT EXISTS upload_queue ( app_id TEXT NOT NULL, upload_uri TEXT NOT NULL, upload_headers TEXT NOT NULL, upload_type INTEGER NOT NULL, measurement_batch BLOB NOT NULL, retry_count INTEGER NOT NULL, creation_timestamp INTEGER NOT NULL );", "app_id,upload_uri,upload_headers,upload_type,measurement_batch,retry_count,creation_timestamp", C0055o.f1259y);
                C2092o3 o3Var = (C2092o3) C2087n3.f18497s.f18498r.f2518r;
                C0088z0.l(z6);
                Q0.c(z6, sQLiteDatabase2, "no_data_mode_events", "CREATE TABLE IF NOT EXISTS no_data_mode_events ( app_id TEXT NOT NULL, name TEXT NOT NULL, data BLOB NOT NULL, timestamp_millis INTEGER NOT NULL);", "app_id,name,data,timestamp_millis", (String[]) null);
                return;
            default:
                String[] strArr11 = S.f843w;
                Z z7 = ((C0088z0) ((S) this.f1240s).f768s).f1414w;
                C0088z0.l(z7);
                Q0.c(z7, sQLiteDatabase, "messages", "create table if not exists messages ( type INTEGER NOT NULL, entry BLOB NOT NULL)", "type,entry", strArr11);
                return;
        }
    }

    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i6, int i7) {
        int i8 = this.f1239r;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0052n(S s6, Context context) {
        super(context, "google_app_measurement_local.db");
        Objects.requireNonNull(s6);
        this.f1240s = s6;
    }

    private final void a(SQLiteDatabase sQLiteDatabase, int i6, int i7) {
    }

    private final void b(SQLiteDatabase sQLiteDatabase, int i6, int i7) {
    }

    private final void f(SQLiteDatabase sQLiteDatabase, int i6, int i7) {
    }

    private final void p(SQLiteDatabase sQLiteDatabase, int i6, int i7) {
    }
}
