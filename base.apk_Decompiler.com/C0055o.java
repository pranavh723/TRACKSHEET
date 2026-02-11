package B2;

import A.d;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C2050g1;
import com.google.android.gms.internal.measurement.C2075l1;
import com.google.android.gms.internal.measurement.C2080m1;
import com.google.android.gms.internal.measurement.C2085n1;
import com.google.android.gms.internal.measurement.C2090o1;
import com.google.android.gms.internal.measurement.C2102q3;
import com.google.android.gms.internal.measurement.C2106r3;
import com.google.android.gms.internal.measurement.O3;
import i2.y;
import io.flutter.plugins.firebase.analytics.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import m2.C2399a;
import n.C2477s;

/* renamed from: B2.o  reason: case insensitive filesystem */
public final class C0055o extends U1 {

    /* renamed from: A  reason: collision with root package name */
    public static final String[] f1251A = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;", "ad_services_version", "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;", "unmatched_first_open_without_ad_id", "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;", "npa_metadata_value", "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;", "attribution_eligibility_status", "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;", "sgtm_preview_key", "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;", "dma_consent_state", "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;", "daily_realtime_dcu_count", "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;", "bundle_delivery_index", "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;", "serialized_npa_metadata", "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;", "unmatched_pfo", "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;", "unmatched_uwa", "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;", "ad_campaign_info", "ALTER TABLE apps ADD COLUMN ad_campaign_info BLOB;", "daily_registered_triggers_count", "ALTER TABLE apps ADD COLUMN daily_registered_triggers_count INTEGER;", "client_upload_eligibility", "ALTER TABLE apps ADD COLUMN client_upload_eligibility INTEGER;", "gmp_version_for_remote_config", "ALTER TABLE apps ADD COLUMN gmp_version_for_remote_config INTEGER;"};

    /* renamed from: B  reason: collision with root package name */
    public static final String[] f1252B = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};

    /* renamed from: C  reason: collision with root package name */
    public static final String[] f1253C = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};

    /* renamed from: D  reason: collision with root package name */
    public static final String[] f1254D = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] E = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* renamed from: F  reason: collision with root package name */
    public static final String[] f1255F = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};

    /* renamed from: G  reason: collision with root package name */
    public static final String[] f1256G = {"consent_source", "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;", "dma_consent_settings", "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;", "storage_consent_at_bundling", "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"};

    /* renamed from: H  reason: collision with root package name */
    public static final String[] f1257H = {"idempotent", "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"};

    /* renamed from: x  reason: collision with root package name */
    public static final String[] f1258x = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};

    /* renamed from: y  reason: collision with root package name */
    public static final String[] f1259y = {"associated_row_id", "ALTER TABLE upload_queue ADD COLUMN associated_row_id INTEGER;", "last_upload_timestamp", "ALTER TABLE upload_queue ADD COLUMN last_upload_timestamp INTEGER;"};

    /* renamed from: z  reason: collision with root package name */
    public static final String[] f1260z = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};

    /* renamed from: v  reason: collision with root package name */
    public final C0052n f1261v;

    /* renamed from: w  reason: collision with root package name */
    public final V f1262w = new V(((C0088z0) this.f768s).f1392B);

    public C0055o(Z1 z12) {
        super(z12);
        ((C0088z0) this.f768s).getClass();
        this.f1261v = new C0052n(this, ((C0088z0) this.f768s).f1409r);
    }

    public static final String W(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return "";
        }
        return d.k(" AND (upload_type IN (", TextUtils.join(", ", arrayList), "))");
    }

    public static final void e0(ContentValues contentValues, Object obj) {
        y.e("value");
        y.h(obj);
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else if (obj instanceof Double) {
            contentValues.put("value", (Double) obj);
        } else {
            throw new IllegalArgumentException("Invalid value type");
        }
    }

    public final void A(long j) {
        r();
        s();
        try {
            if (i0().delete("queue", "rowid=?", new String[]{String.valueOf(j)}) != 1) {
                throw new SQLiteException("Deleted fewer rows from queue than expected");
            }
        } catch (SQLiteException e4) {
            Z z3 = ((C0088z0) this.f768s).f1414w;
            C0088z0.l(z3);
            z3.f910x.g("Failed to delete a bundle in a queue table", e4);
            throw e4;
        }
    }

    public final void A0(C2090o1 o1Var, boolean z3) {
        r();
        s();
        y.e(o1Var.p());
        y.k(o1Var.b2());
        B();
        C0088z0 z0Var = (C0088z0) this.f768s;
        z0Var.f1392B.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        long c2 = o1Var.c2();
        G g6 = H.f678R;
        int i6 = (c2 > (currentTimeMillis - ((Long) g6.a((Object) null)).longValue()) ? 1 : (c2 == (currentTimeMillis - ((Long) g6.a((Object) null)).longValue()) ? 0 : -1));
        Z z6 = z0Var.f1414w;
        if (i6 < 0 || o1Var.c2() > ((Long) g6.a((Object) null)).longValue() + currentTimeMillis) {
            C0088z0.l(z6);
            z6.f902A.i("Storing bundle outside of the max uploading time span. appId, now, timestamp", Z.z(o1Var.p()), Long.valueOf(currentTimeMillis), Long.valueOf(o1Var.c2()));
        }
        byte[] a6 = o1Var.a();
        try {
            C0023d0 d0Var = this.f835t.f952x;
            Z1.S(d0Var);
            byte[] d02 = d0Var.d0(a6);
            C0088z0.l(z6);
            z6.f906F.g("Saving bundle, size", Integer.valueOf(d02.length));
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", o1Var.p());
            contentValues.put("bundle_end_timestamp", Long.valueOf(o1Var.c2()));
            contentValues.put("data", d02);
            contentValues.put("has_realtime", Integer.valueOf(z3 ? 1 : 0));
            if (o1Var.p0()) {
                contentValues.put("retry_count", Integer.valueOf(o1Var.q0()));
            }
            try {
                if (i0().insert("queue", (String) null, contentValues) == -1) {
                    C0088z0.l(z6);
                    z6.f910x.g("Failed to insert bundle (got -1). appId", Z.z(o1Var.p()));
                }
            } catch (SQLiteException e4) {
                C0088z0.l(z6);
                z6.f910x.h(Z.z(o1Var.p()), e4, "Error storing bundle. appId");
            }
        } catch (IOException e6) {
            C0088z0.l(z6);
            z6.f910x.h(Z.z(o1Var.p()), e6, "Data loss. Failed to serialize bundle. appId");
        }
    }

    public final void B() {
        r();
        s();
        if (c0()) {
            Z1 z12 = this.f835t;
            long a6 = z12.f954z.f622w.a();
            C0088z0 z0Var = (C0088z0) this.f768s;
            z0Var.f1392B.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(elapsedRealtime - a6) > ((Long) H.f669M.a((Object) null)).longValue()) {
                z12.f954z.f622w.b(elapsedRealtime);
                r();
                s();
                if (c0()) {
                    SQLiteDatabase i02 = i0();
                    z0Var.f1392B.getClass();
                    int delete = i02.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(System.currentTimeMillis()), String.valueOf(((Long) H.f678R.a((Object) null)).longValue())});
                    if (delete > 0) {
                        Z z3 = z0Var.f1414w;
                        C0088z0.l(z3);
                        z3.f906F.g("Deleted stale rows. rowsDeleted", Integer.valueOf(delete));
                    }
                }
            }
        }
    }

    public final void C(ArrayList arrayList) {
        r();
        s();
        y.h(arrayList);
        if (arrayList.size() == 0) {
            throw new IllegalArgumentException("Given Integer is zero");
        } else if (c0()) {
            String join = TextUtils.join(",", arrayList);
            StringBuilder sb = new StringBuilder(String.valueOf(join).length() + 2);
            sb.append("(");
            sb.append(join);
            sb.append(")");
            String sb2 = sb.toString();
            StringBuilder sb3 = new StringBuilder(sb2.length() + 80);
            sb3.append("SELECT COUNT(1) FROM queue WHERE rowid IN ");
            sb3.append(sb2);
            sb3.append(" AND retry_count =  2147483647 LIMIT 1");
            int i6 = (N(sb3.toString(), (String[]) null) > 0 ? 1 : (N(sb3.toString(), (String[]) null) == 0 ? 0 : -1));
            C0088z0 z0Var = (C0088z0) this.f768s;
            if (i6 > 0) {
                Z z3 = z0Var.f1414w;
                C0088z0.l(z3);
                z3.f902A.f("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase i02 = i0();
                StringBuilder sb4 = new StringBuilder(sb2.length() + 127);
                sb4.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
                sb4.append(sb2);
                sb4.append(" AND (retry_count IS NULL OR retry_count < 2147483647)");
                i02.execSQL(sb4.toString());
            } catch (SQLiteException e4) {
                Z z6 = z0Var.f1414w;
                C0088z0.l(z6);
                z6.f910x.g("Error incrementing retry count. error", e4);
            }
        }
    }

    public final void D(Long l5) {
        r();
        s();
        if (c0()) {
            StringBuilder sb = new StringBuilder(l5.toString().length() + 86);
            sb.append("SELECT COUNT(1) FROM upload_queue WHERE rowid = ");
            sb.append(l5);
            sb.append(" AND retry_count =  2147483647 LIMIT 1");
            int i6 = (N(sb.toString(), (String[]) null) > 0 ? 1 : (N(sb.toString(), (String[]) null) == 0 ? 0 : -1));
            C0088z0 z0Var = (C0088z0) this.f768s;
            if (i6 > 0) {
                Z z3 = z0Var.f1414w;
                C0088z0.l(z3);
                z3.f902A.f("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase i02 = i0();
                z0Var.f1392B.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                StringBuilder sb2 = new StringBuilder(String.valueOf(currentTimeMillis).length() + 60);
                sb2.append(" SET retry_count = retry_count + 1, last_upload_timestamp = ");
                sb2.append(currentTimeMillis);
                String sb3 = sb2.toString();
                StringBuilder sb4 = new StringBuilder(sb3.length() + 34 + l5.toString().length() + 29);
                sb4.append("UPDATE upload_queue");
                sb4.append(sb3);
                sb4.append(" WHERE rowid = ");
                sb4.append(l5);
                sb4.append(" AND retry_count < 2147483647");
                i02.execSQL(sb4.toString());
            } catch (SQLiteException e4) {
                Z z6 = z0Var.f1414w;
                C0088z0.l(z6);
                z6.f910x.g("Error incrementing retry count. error", e4);
            }
        }
    }

    public final Object E(Cursor cursor, int i6) {
        int type = cursor.getType(i6);
        C0088z0 z0Var = (C0088z0) this.f768s;
        if (type == 0) {
            Z z3 = z0Var.f1414w;
            C0088z0.l(z3);
            z3.f910x.f("Loaded invalid null value from database");
            return null;
        } else if (type == 1) {
            return Long.valueOf(cursor.getLong(i6));
        } else {
            if (type == 2) {
                return Double.valueOf(cursor.getDouble(i6));
            }
            if (type == 3) {
                return cursor.getString(i6);
            }
            if (type != 4) {
                Z z6 = z0Var.f1414w;
                C0088z0.l(z6);
                z6.f910x.g("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
                return null;
            }
            Z z7 = z0Var.f1414w;
            C0088z0.l(z7);
            z7.f910x.f("Loaded invalid blob type value, ignoring it");
            return null;
        }
    }

    public final long F(String str) {
        long j;
        C0088z0 z0Var = (C0088z0) this.f768s;
        y.e(str);
        y.e("first_open_count");
        r();
        s();
        SQLiteDatabase i02 = i0();
        i02.beginTransaction();
        long j5 = 0;
        try {
            StringBuilder sb = new StringBuilder(48);
            sb.append("select first_open_count from app2 where app_id=?");
            j = -1;
            long O6 = O(sb.toString(), new String[]{str}, -1);
            if (O6 == -1) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("app_id", str);
                contentValues.put("first_open_count", 0);
                contentValues.put("previous_install_count", 0);
                if (i02.insertWithOnConflict("app2", (String) null, contentValues, 5) == -1) {
                    Z z3 = z0Var.f1414w;
                    C0088z0.l(z3);
                    z3.f910x.h(Z.z(str), "first_open_count", "Failed to insert column (got -1). appId");
                    i02.endTransaction();
                    return j;
                }
                O6 = 0;
            }
            try {
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("app_id", str);
                contentValues2.put("first_open_count", Long.valueOf(1 + O6));
                if (((long) i02.update("app2", contentValues2, "app_id = ?", new String[]{str})) == 0) {
                    Z z6 = z0Var.f1414w;
                    C0088z0.l(z6);
                    z6.f910x.h(Z.z(str), "first_open_count", "Failed to update column (got 0). appId");
                } else {
                    i02.setTransactionSuccessful();
                    j = O6;
                }
            } catch (SQLiteException e4) {
                e = e4;
                j5 = O6;
                try {
                    Z z7 = z0Var.f1414w;
                    C0088z0.l(z7);
                    z7.f910x.i("Error inserting column. appId", Z.z(str), "first_open_count", e);
                    j = j5;
                    i02.endTransaction();
                    return j;
                } catch (Throwable th) {
                    i02.endTransaction();
                    throw th;
                }
            }
        } catch (SQLiteException e6) {
            e = e6;
            Z z72 = z0Var.f1414w;
            C0088z0.l(z72);
            z72.f910x.i("Error inserting column. appId", Z.z(str), "first_open_count", e);
            j = j5;
            i02.endTransaction();
            return j;
        }
        i02.endTransaction();
        return j;
    }

    public final boolean G(String str, String str2) {
        if (N("select count(1) from raw_events where app_id = ? and name = ?", new String[]{str, str2}) > 0) {
            return true;
        }
        return false;
    }

    public final void H(ArrayList arrayList) {
        y.h(arrayList);
        r();
        s();
        StringBuilder sb = new StringBuilder("rowid in (");
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            if (i6 != 0) {
                sb.append(",");
            }
            sb.append(((Long) arrayList.get(i6)).longValue());
        }
        sb.append(")");
        int delete = i0().delete("raw_events", sb.toString(), (String[]) null);
        if (delete != arrayList.size()) {
            Z z3 = ((C0088z0) this.f768s).f1414w;
            C0088z0.l(z3);
            z3.f910x.h(Integer.valueOf(delete), Integer.valueOf(arrayList.size()), "Deleted fewer rows from raw events table than expected");
        }
    }

    public final void I(String str) {
        try {
            i0().execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", new String[]{str, str});
        } catch (SQLiteException e4) {
            Z z3 = ((C0088z0) this.f768s).f1414w;
            C0088z0.l(z3);
            z3.f910x.h(Z.z(str), e4, "Failed to remove unused event metadata. appId");
        }
    }

    public final long J(String str) {
        y.e(str);
        return O("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0);
    }

    public final void K(String str, Long l5, long j, C2050g1 g1Var) {
        r();
        s();
        y.h(g1Var);
        y.e(str);
        byte[] a6 = g1Var.a();
        C0088z0 z0Var = (C0088z0) this.f768s;
        Z z3 = z0Var.f1414w;
        Z z6 = z0Var.f1414w;
        C0088z0.l(z3);
        z3.f906F.h(z0Var.f1391A.a(str), Integer.valueOf(a6.length), "Saving complex main event, appId, data size");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l5);
        contentValues.put("children_to_process", Long.valueOf(j));
        contentValues.put("main_event", a6);
        try {
            if (i0().insertWithOnConflict("main_event_params", (String) null, contentValues, 5) == -1) {
                C0088z0.l(z6);
                z6.f910x.g("Failed to insert complex main event (got -1). appId", Z.z(str));
            }
        } catch (SQLiteException e4) {
            C0088z0.l(z6);
            z6.f910x.h(Z.z(str), e4, "Error storing complex main event. appId");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v11, resolved type: com.google.android.gms.internal.measurement.o1} */
    /* JADX WARNING: type inference failed for: r6v9 */
    /* JADX WARNING: type inference failed for: r6v12, types: [android.database.Cursor] */
    /* JADX WARNING: type inference failed for: r6v13 */
    /* JADX WARNING: type inference failed for: r6v14 */
    /* JADX WARNING: type inference failed for: r0v38, types: [com.google.android.gms.internal.measurement.j2] */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0085, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00b6, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00d4, code lost:
        r6 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x011b, code lost:
        r6.close();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0085 A[ExcHandler: all (th java.lang.Throwable), Splitter:B:16:0x006a] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00ee  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x011b  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x013b  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x01c6  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x01d7  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x01dd  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x028e A[Catch:{ SQLiteException -> 0x02a8 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void L(java.lang.String r25, java.lang.Long r26, java.lang.String r27, android.os.Bundle r28) {
        /*
            r24 = this;
            r1 = r24
            r5 = r25
            i2.y.h(r28)
            r1.r()
            r1.s()
            if (r26 == 0) goto L_0x001a
            B2.m r0 = new B2.m
            long r2 = r26.longValue()
            r0.<init>(r1, r5, r2)
        L_0x0018:
            r12 = r0
            goto L_0x0020
        L_0x001a:
            B2.m r0 = new B2.m
            r0.<init>(r1, r5)
            goto L_0x0018
        L_0x0020:
            java.util.List r0 = r12.a()
        L_0x0024:
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L_0x02c4
            java.util.Iterator r13 = r0.iterator()
        L_0x002e:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto L_0x02ba
            java.lang.Object r0 = r13.next()
            r14 = r0
            B2.l r14 = (B2.C0046l) r14
            boolean r0 = android.text.TextUtils.isEmpty(r27)
            java.lang.Object r2 = r1.f768s
            B2.z0 r2 = (B2.C0088z0) r2
            if (r0 != 0) goto L_0x0116
            long r3 = r14.f1202b
            r6 = 0
            android.database.sqlite.SQLiteDatabase r15 = r1.i0()     // Catch:{ SQLiteException -> 0x00da }
            java.lang.String r16 = "raw_events_metadata"
            java.lang.String r0 = "metadata"
            java.lang.String[] r17 = new java.lang.String[]{r0}     // Catch:{ SQLiteException -> 0x00da }
            java.lang.String r18 = "app_id = ? and metadata_fingerprint = ?"
            java.lang.String r0 = java.lang.Long.toString(r3)     // Catch:{ SQLiteException -> 0x00da }
            java.lang.String[] r19 = new java.lang.String[]{r5, r0}     // Catch:{ SQLiteException -> 0x00da }
            java.lang.String r22 = "rowid"
            java.lang.String r23 = "2"
            r20 = 0
            r21 = 0
            android.database.Cursor r3 = r15.query(r16, r17, r18, r19, r20, r21, r22, r23)     // Catch:{ SQLiteException -> 0x00da }
            boolean r0 = r3.moveToFirst()     // Catch:{ SQLiteException -> 0x0087, all -> 0x0085 }
            if (r0 != 0) goto L_0x0089
            B2.Z r0 = r2.f1414w     // Catch:{ SQLiteException -> 0x0087, all -> 0x0085 }
            B2.C0088z0.l(r0)     // Catch:{ SQLiteException -> 0x0087, all -> 0x0085 }
            B2.X r0 = r0.f910x     // Catch:{ SQLiteException -> 0x0087, all -> 0x0085 }
            java.lang.String r4 = "Raw event metadata record is missing. appId"
            B2.Y r7 = B2.Z.z(r5)     // Catch:{ SQLiteException -> 0x0087, all -> 0x0085 }
            r0.g(r4, r7)     // Catch:{ SQLiteException -> 0x0087, all -> 0x0085 }
        L_0x0080:
            r3.close()
            goto L_0x00f2
        L_0x0085:
            r0 = move-exception
            goto L_0x00d4
        L_0x0087:
            r0 = move-exception
            goto L_0x00d6
        L_0x0089:
            r0 = 0
            byte[] r0 = r3.getBlob(r0)     // Catch:{ SQLiteException -> 0x0087, all -> 0x0085 }
            com.google.android.gms.internal.measurement.n1 r4 = com.google.android.gms.internal.measurement.C2090o1.U()     // Catch:{ IOException -> 0x00c2 }
            com.google.android.gms.internal.measurement.i2 r0 = B2.C0023d0.e0(r4, r0)     // Catch:{ IOException -> 0x00c2 }
            com.google.android.gms.internal.measurement.n1 r0 = (com.google.android.gms.internal.measurement.C2085n1) r0     // Catch:{ IOException -> 0x00c2 }
            com.google.android.gms.internal.measurement.j2 r0 = r0.e()     // Catch:{ IOException -> 0x00c2 }
            r4 = r0
            com.google.android.gms.internal.measurement.o1 r4 = (com.google.android.gms.internal.measurement.C2090o1) r4     // Catch:{ IOException -> 0x00c2 }
            boolean r0 = r3.moveToNext()     // Catch:{ SQLiteException -> 0x00b6, all -> 0x0085 }
            if (r0 == 0) goto L_0x00b8
            B2.Z r0 = r2.f1414w     // Catch:{ SQLiteException -> 0x00b6, all -> 0x0085 }
            B2.C0088z0.l(r0)     // Catch:{ SQLiteException -> 0x00b6, all -> 0x0085 }
            B2.X r0 = r0.f902A     // Catch:{ SQLiteException -> 0x00b6, all -> 0x0085 }
            java.lang.String r6 = "Get multiple raw event metadata records, expected one. appId"
            B2.Y r7 = B2.Z.z(r5)     // Catch:{ SQLiteException -> 0x00b6, all -> 0x0085 }
            r0.g(r6, r7)     // Catch:{ SQLiteException -> 0x00b6, all -> 0x0085 }
            goto L_0x00b8
        L_0x00b6:
            r0 = move-exception
            goto L_0x00c0
        L_0x00b8:
            r3.close()     // Catch:{ SQLiteException -> 0x00b6, all -> 0x0085 }
            r3.close()
        L_0x00be:
            r6 = r4
            goto L_0x00f2
        L_0x00c0:
            r6 = r3
            goto L_0x00dc
        L_0x00c2:
            r0 = move-exception
            B2.Z r4 = r2.f1414w     // Catch:{ SQLiteException -> 0x0087, all -> 0x0085 }
            B2.C0088z0.l(r4)     // Catch:{ SQLiteException -> 0x0087, all -> 0x0085 }
            B2.X r4 = r4.f910x     // Catch:{ SQLiteException -> 0x0087, all -> 0x0085 }
            java.lang.String r7 = "Data loss. Failed to merge raw event metadata. appId"
            B2.Y r8 = B2.Z.z(r5)     // Catch:{ SQLiteException -> 0x0087, all -> 0x0085 }
            r4.h(r8, r0, r7)     // Catch:{ SQLiteException -> 0x0087, all -> 0x0085 }
            goto L_0x0080
        L_0x00d4:
            r6 = r3
            goto L_0x0119
        L_0x00d6:
            r4 = r6
            goto L_0x00c0
        L_0x00d8:
            r0 = move-exception
            goto L_0x0119
        L_0x00da:
            r0 = move-exception
            r4 = r6
        L_0x00dc:
            B2.Z r3 = r2.f1414w     // Catch:{ all -> 0x00d8 }
            B2.C0088z0.l(r3)     // Catch:{ all -> 0x00d8 }
            B2.X r3 = r3.f910x     // Catch:{ all -> 0x00d8 }
            java.lang.String r7 = "Data loss. Error selecting raw event. appId"
            B2.Y r8 = B2.Z.z(r5)     // Catch:{ all -> 0x00d8 }
            r3.h(r8, r0, r7)     // Catch:{ all -> 0x00d8 }
            if (r6 == 0) goto L_0x00be
            r6.close()
            goto L_0x00be
        L_0x00f2:
            if (r6 == 0) goto L_0x0116
            com.google.android.gms.internal.measurement.p2 r0 = r6.U1()
            java.util.Iterator r0 = r0.iterator()
        L_0x00fc:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0116
            java.lang.Object r3 = r0.next()
            com.google.android.gms.internal.measurement.x1 r3 = (com.google.android.gms.internal.measurement.C2134x1) r3
            java.lang.String r3 = r3.r()
            r15 = r27
            boolean r3 = r3.equals(r15)
            if (r3 == 0) goto L_0x00fc
            goto L_0x002e
        L_0x0116:
            r15 = r27
            goto L_0x011f
        L_0x0119:
            if (r6 == 0) goto L_0x011e
            r6.close()
        L_0x011e:
            throw r0
        L_0x011f:
            B2.Z1 r0 = r1.f835t
            B2.d0 r3 = r0.f952x
            B2.Z1.S(r3)
            com.google.android.gms.internal.measurement.g1 r4 = r14.f1204d
            android.os.Bundle r11 = new android.os.Bundle
            r11.<init>()
            java.util.List r6 = r4.p()
            java.util.Iterator r6 = r6.iterator()
        L_0x0135:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x01b7
            java.lang.Object r7 = r6.next()
            com.google.android.gms.internal.measurement.j1 r7 = (com.google.android.gms.internal.measurement.C2065j1) r7
            boolean r8 = r7.x()
            if (r8 == 0) goto L_0x0153
            java.lang.String r8 = r7.q()
            double r9 = r7.y()
            r11.putDouble(r8, r9)
            goto L_0x0135
        L_0x0153:
            boolean r8 = r7.v()
            if (r8 == 0) goto L_0x0165
            java.lang.String r8 = r7.q()
            float r7 = r7.w()
            r11.putFloat(r8, r7)
            goto L_0x0135
        L_0x0165:
            boolean r8 = r7.t()
            if (r8 == 0) goto L_0x0177
            java.lang.String r8 = r7.q()
            long r9 = r7.u()
            r11.putLong(r8, r9)
            goto L_0x0135
        L_0x0177:
            boolean r8 = r7.r()
            if (r8 == 0) goto L_0x0189
            java.lang.String r8 = r7.q()
            java.lang.String r7 = r7.s()
            r11.putString(r8, r7)
            goto L_0x0135
        L_0x0189:
            java.util.List r8 = r7.z()
            boolean r8 = r8.isEmpty()
            if (r8 != 0) goto L_0x01a5
            java.lang.String r8 = r7.q()
            java.util.List r7 = r7.z()
            com.google.android.gms.internal.measurement.p2 r7 = (com.google.android.gms.internal.measurement.C2096p2) r7
            android.os.Bundle[] r7 = B2.C0023d0.g0(r7)
            r11.putParcelableArray(r8, r7)
            goto L_0x0135
        L_0x01a5:
            java.lang.Object r8 = r3.f768s
            B2.z0 r8 = (B2.C0088z0) r8
            B2.Z r8 = r8.f1414w
            B2.C0088z0.l(r8)
            java.lang.String r9 = "Unexpected parameter type for parameter"
            B2.X r8 = r8.f910x
            r8.g(r9, r7)
            goto L_0x0135
        L_0x01b7:
            java.lang.String r3 = "_o"
            java.lang.String r6 = r11.getString(r3)
            r11.remove(r3)
            java.lang.String r3 = r4.s()
            if (r6 != 0) goto L_0x01c8
            java.lang.String r6 = ""
        L_0x01c8:
            B2.f2 r7 = r2.f1417z
            B2.Z r2 = r2.f1414w
            B2.C0088z0.j(r7)
            java.lang.String r8 = "_cmp"
            boolean r3 = r3.equals(r8)
            if (r3 != 0) goto L_0x01dd
            r3 = r28
            r8 = r3
        L_0x01da:
            r16 = r2
            goto L_0x0208
        L_0x01dd:
            android.os.Bundle r3 = new android.os.Bundle
            r8 = r28
            r3.<init>(r8)
            java.util.Set r9 = r8.keySet()
            java.util.Iterator r9 = r9.iterator()
        L_0x01ec:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L_0x01da
            java.lang.Object r10 = r9.next()
            java.lang.String r10 = (java.lang.String) r10
            r16 = r2
            java.lang.String r2 = "gad_"
            boolean r2 = r10.startsWith(r2)
            if (r2 == 0) goto L_0x0205
            r3.remove(r10)
        L_0x0205:
            r2 = r16
            goto L_0x01ec
        L_0x0208:
            r7.C(r11, r3)
            B2.t r2 = new B2.t
            r3 = r4
            r4 = r6
            java.lang.String r6 = r3.s()
            long r7 = r3.u()
            long r9 = r3.w()
            java.lang.Object r3 = r1.f768s
            B2.z0 r3 = (B2.C0088z0) r3
            r2.<init>((B2.C0088z0) r3, (java.lang.String) r4, (java.lang.String) r5, (java.lang.String) r6, (long) r7, (long) r9, (android.os.Bundle) r11)
            long r3 = r14.f1201a
            r1.r()
            r1.s()
            java.lang.String r5 = r2.f1323a
            i2.y.e(r5)
            B2.d0 r0 = r0.f952x
            B2.Z1.S(r0)
            com.google.android.gms.internal.measurement.g1 r0 = r0.T(r2)
            byte[] r0 = r0.a()
            android.content.ContentValues r6 = new android.content.ContentValues
            r6.<init>()
            java.lang.String r7 = "app_id"
            r6.put(r7, r5)
            java.lang.String r7 = r2.f1324b
            java.lang.String r8 = "name"
            r6.put(r8, r7)
            long r7 = r2.f1326d
            java.lang.Long r2 = java.lang.Long.valueOf(r7)
            java.lang.String r7 = "timestamp"
            r6.put(r7, r2)
            long r7 = r14.f1202b
            java.lang.Long r2 = java.lang.Long.valueOf(r7)
            java.lang.String r7 = "metadata_fingerprint"
            r6.put(r7, r2)
            java.lang.String r2 = "data"
            r6.put(r2, r0)
            boolean r0 = r14.f1203c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r2 = "realtime"
            r6.put(r2, r0)
            android.database.sqlite.SQLiteDatabase r0 = r1.i0()     // Catch:{ SQLiteException -> 0x02a8 }
            java.lang.String r2 = "raw_events"
            java.lang.String r7 = "rowid = ?"
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch:{ SQLiteException -> 0x02a8 }
            java.lang.String[] r3 = new java.lang.String[]{r3}     // Catch:{ SQLiteException -> 0x02a8 }
            int r0 = r0.update(r2, r6, r7, r3)     // Catch:{ SQLiteException -> 0x02a8 }
            long r2 = (long) r0     // Catch:{ SQLiteException -> 0x02a8 }
            r6 = 1
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 == 0) goto L_0x02a2
            B2.C0088z0.l(r16)     // Catch:{ SQLiteException -> 0x02a8 }
            r4 = r16
            B2.X r0 = r4.f910x     // Catch:{ SQLiteException -> 0x02a6 }
            java.lang.String r6 = "Failed to update raw event. appId, updatedRows"
            B2.Y r7 = B2.Z.z(r5)     // Catch:{ SQLiteException -> 0x02a6 }
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch:{ SQLiteException -> 0x02a6 }
            r0.h(r7, r2, r6)     // Catch:{ SQLiteException -> 0x02a6 }
        L_0x02a2:
            r5 = r25
            goto L_0x002e
        L_0x02a6:
            r0 = move-exception
            goto L_0x02ab
        L_0x02a8:
            r0 = move-exception
            r4 = r16
        L_0x02ab:
            B2.C0088z0.l(r4)
            B2.Y r2 = B2.Z.z(r5)
            B2.X r3 = r4.f910x
            java.lang.String r4 = "Error updating raw event. appId"
            r3.h(r2, r0, r4)
            goto L_0x02a2
        L_0x02ba:
            r15 = r27
            java.util.List r0 = r12.a()
            r5 = r25
            goto L_0x0024
        L_0x02c4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0055o.L(java.lang.String, java.lang.Long, java.lang.String, android.os.Bundle):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: B2.P0} */
    /* JADX WARNING: type inference failed for: r2v0 */
    /* JADX WARNING: type inference failed for: r2v1, types: [android.database.Cursor] */
    /* JADX WARNING: type inference failed for: r2v3 */
    /* JADX WARNING: type inference failed for: r2v4 */
    /* JADX WARNING: type inference failed for: r2v6 */
    /* JADX WARNING: type inference failed for: r2v7 */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0059, code lost:
        if (r5 != null) goto L_0x002e;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0064  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final B2.P0 M(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.Object r0 = r4.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            i2.y.h(r5)
            r4.r()
            r4.s()
            java.lang.String[] r5 = new java.lang.String[]{r5}
            java.lang.String r1 = "select consent_state, consent_source from consent_settings where app_id=? limit 1;"
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r4.i0()     // Catch:{ SQLiteException -> 0x004a, all -> 0x0047 }
            android.database.Cursor r5 = r3.rawQuery(r1, r5)     // Catch:{ SQLiteException -> 0x004a, all -> 0x0047 }
            boolean r1 = r5.moveToFirst()     // Catch:{ SQLiteException -> 0x0034 }
            if (r1 != 0) goto L_0x0036
            B2.Z r1 = r0.f1414w     // Catch:{ SQLiteException -> 0x0034 }
            B2.C0088z0.l(r1)     // Catch:{ SQLiteException -> 0x0034 }
            B2.X r1 = r1.f906F     // Catch:{ SQLiteException -> 0x0034 }
            java.lang.String r3 = "No data found"
            r1.f(r3)     // Catch:{ SQLiteException -> 0x0034 }
        L_0x002e:
            r5.close()
            goto L_0x005c
        L_0x0032:
            r0 = move-exception
            goto L_0x0045
        L_0x0034:
            r1 = move-exception
            goto L_0x004d
        L_0x0036:
            r1 = 0
            java.lang.String r1 = r5.getString(r1)     // Catch:{ SQLiteException -> 0x0034 }
            r3 = 1
            int r3 = r5.getInt(r3)     // Catch:{ SQLiteException -> 0x0034 }
            B2.P0 r2 = B2.P0.c(r3, r1)     // Catch:{ SQLiteException -> 0x0034 }
            goto L_0x002e
        L_0x0045:
            r2 = r5
            goto L_0x0062
        L_0x0047:
            r5 = move-exception
            r0 = r5
            goto L_0x0062
        L_0x004a:
            r5 = move-exception
            r1 = r5
            r5 = r2
        L_0x004d:
            B2.Z r0 = r0.f1414w     // Catch:{ all -> 0x0032 }
            B2.C0088z0.l(r0)     // Catch:{ all -> 0x0032 }
            B2.X r0 = r0.f910x     // Catch:{ all -> 0x0032 }
            java.lang.String r3 = "Error querying database."
            r0.g(r3, r1)     // Catch:{ all -> 0x0032 }
            if (r5 == 0) goto L_0x005c
            goto L_0x002e
        L_0x005c:
            if (r2 != 0) goto L_0x0061
            B2.P0 r5 = B2.P0.f816c
            return r5
        L_0x0061:
            return r2
        L_0x0062:
            if (r2 == 0) goto L_0x0067
            r2.close()
        L_0x0067:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0055o.M(java.lang.String):B2.P0");
    }

    public final long N(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            cursor = i0().rawQuery(str, strArr);
            if (cursor.moveToFirst()) {
                long j = cursor.getLong(0);
                cursor.close();
                return j;
            }
            throw new SQLiteException("Database returned empty set");
        } catch (SQLiteException e4) {
            Z z3 = ((C0088z0) this.f768s).f1414w;
            C0088z0.l(z3);
            z3.f910x.h(str, e4, "Database error");
            throw e4;
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public final long O(String str, String[] strArr, long j) {
        Cursor cursor = null;
        try {
            Cursor rawQuery = i0().rawQuery(str, strArr);
            if (rawQuery.moveToFirst()) {
                j = rawQuery.getLong(0);
            }
            rawQuery.close();
            return j;
        } catch (SQLiteException e4) {
            Z z3 = ((C0088z0) this.f768s).f1414w;
            C0088z0.l(z3);
            z3.f910x.h(str, e4, "Database error");
            throw e4;
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public final String P(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            Cursor rawQuery = i0().rawQuery(str, strArr);
            if (rawQuery.moveToFirst()) {
                String string = rawQuery.getString(0);
                rawQuery.close();
                return string;
            }
            rawQuery.close();
            return "";
        } catch (SQLiteException e4) {
            Z z3 = ((C0088z0) this.f768s).f1414w;
            C0088z0.l(z3);
            z3.f910x.h(str, e4, "Database error");
            throw e4;
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public final void Q(ContentValues contentValues) {
        C0088z0 z0Var = (C0088z0) this.f768s;
        try {
            SQLiteDatabase i02 = i0();
            String asString = contentValues.getAsString("app_id");
            if (asString == null) {
                Z z3 = z0Var.f1414w;
                C0088z0.l(z3);
                z3.f912z.g("Value of the primary key is not set.", Z.z("app_id"));
                return;
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append("app_id = ?");
            if (((long) i02.update("consent_settings", contentValues, sb.toString(), new String[]{asString})) == 0 && i02.insertWithOnConflict("consent_settings", (String) null, contentValues, 5) == -1) {
                Z z6 = z0Var.f1414w;
                C0088z0.l(z6);
                z6.f910x.h(Z.z("consent_settings"), Z.z("app_id"), "Failed to insert/update table (got -1). key");
            }
        } catch (SQLiteException e4) {
            Z z7 = z0Var.f1414w;
            C0088z0.l(z7);
            z7.f910x.i("Error storing into table. key", Z.z("consent_settings"), Z.z("app_id"), e4);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:49:0x0127  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x012d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final B2.C0072u R(java.lang.String r31, java.lang.String r32, java.lang.String r33) {
        /*
            r30 = this;
            r1 = r30
            java.lang.Object r0 = r1.f768s
            r2 = r0
            B2.z0 r2 = (B2.C0088z0) r2
            i2.y.e(r32)
            i2.y.e(r33)
            r1.r()
            r1.s()
            java.util.ArrayList r0 = new java.util.ArrayList
            java.lang.String r8 = "last_sampled_complex_event_id"
            java.lang.String r9 = "last_sampling_rate"
            java.lang.String r3 = "lifetime_count"
            java.lang.String r4 = "current_bundle_count"
            java.lang.String r5 = "last_fire_timestamp"
            java.lang.String r6 = "last_bundled_timestamp"
            java.lang.String r7 = "last_bundled_day"
            java.lang.String r10 = "last_exempt_from_sampling"
            java.lang.String r11 = "current_session_count"
            java.lang.String[] r3 = new java.lang.String[]{r3, r4, r5, r6, r7, r8, r9, r10, r11}
            java.util.List r3 = java.util.Arrays.asList(r3)
            r0.<init>(r3)
            r3 = 0
            android.database.sqlite.SQLiteDatabase r4 = r1.i0()     // Catch:{ SQLiteException -> 0x010b, all -> 0x0109 }
            r12 = 0
            java.lang.String[] r5 = new java.lang.String[r12]     // Catch:{ SQLiteException -> 0x010b, all -> 0x0109 }
            java.lang.Object[] r0 = r0.toArray(r5)     // Catch:{ SQLiteException -> 0x010b, all -> 0x0109 }
            r6 = r0
            java.lang.String[] r6 = (java.lang.String[]) r6     // Catch:{ SQLiteException -> 0x010b, all -> 0x0109 }
            java.lang.String r7 = "app_id=? and name=?"
            java.lang.String[] r8 = new java.lang.String[]{r32, r33}     // Catch:{ SQLiteException -> 0x010b, all -> 0x0109 }
            r11 = 0
            r9 = 0
            r10 = 0
            r5 = r31
            android.database.Cursor r4 = r4.query(r5, r6, r7, r8, r9, r10, r11)     // Catch:{ SQLiteException -> 0x010b, all -> 0x0109 }
            boolean r0 = r4.moveToFirst()     // Catch:{ SQLiteException -> 0x0101 }
            if (r0 != 0) goto L_0x0058
            goto L_0x0125
        L_0x0058:
            long r16 = r4.getLong(r12)     // Catch:{ SQLiteException -> 0x0101 }
            r0 = 1
            long r18 = r4.getLong(r0)     // Catch:{ SQLiteException -> 0x0101 }
            r5 = 2
            long r22 = r4.getLong(r5)     // Catch:{ SQLiteException -> 0x0101 }
            r5 = 3
            boolean r6 = r4.isNull(r5)     // Catch:{ SQLiteException -> 0x0101 }
            r7 = 0
            if (r6 == 0) goto L_0x0072
            r24 = r7
            goto L_0x0078
        L_0x0072:
            long r5 = r4.getLong(r5)     // Catch:{ SQLiteException -> 0x0101 }
            r24 = r5
        L_0x0078:
            r5 = 4
            boolean r6 = r4.isNull(r5)     // Catch:{ SQLiteException -> 0x0101 }
            if (r6 == 0) goto L_0x0082
            r26 = r3
            goto L_0x008c
        L_0x0082:
            long r5 = r4.getLong(r5)     // Catch:{ SQLiteException -> 0x0101 }
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch:{ SQLiteException -> 0x0101 }
            r26 = r5
        L_0x008c:
            r5 = 5
            boolean r6 = r4.isNull(r5)     // Catch:{ SQLiteException -> 0x0101 }
            if (r6 == 0) goto L_0x0096
            r27 = r3
            goto L_0x00a0
        L_0x0096:
            long r5 = r4.getLong(r5)     // Catch:{ SQLiteException -> 0x0101 }
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch:{ SQLiteException -> 0x0101 }
            r27 = r5
        L_0x00a0:
            r5 = 6
            boolean r6 = r4.isNull(r5)     // Catch:{ SQLiteException -> 0x0101 }
            if (r6 == 0) goto L_0x00aa
            r28 = r3
            goto L_0x00b4
        L_0x00aa:
            long r5 = r4.getLong(r5)     // Catch:{ SQLiteException -> 0x0101 }
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch:{ SQLiteException -> 0x0101 }
            r28 = r5
        L_0x00b4:
            r5 = 7
            boolean r6 = r4.isNull(r5)     // Catch:{ SQLiteException -> 0x0101 }
            if (r6 != 0) goto L_0x00cf
            long r5 = r4.getLong(r5)     // Catch:{ SQLiteException -> 0x0101 }
            r9 = 1
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r5 != 0) goto L_0x00c6
            r12 = r0
        L_0x00c6:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r12)     // Catch:{ SQLiteException -> 0x0101 }
            r29 = r0
            goto L_0x00d1
        L_0x00cd:
            r0 = move-exception
            goto L_0x0107
        L_0x00cf:
            r29 = r3
        L_0x00d1:
            r0 = 8
            boolean r5 = r4.isNull(r0)     // Catch:{ SQLiteException -> 0x0101 }
            if (r5 == 0) goto L_0x00dc
        L_0x00d9:
            r20 = r7
            goto L_0x00e1
        L_0x00dc:
            long r7 = r4.getLong(r0)     // Catch:{ SQLiteException -> 0x0101 }
            goto L_0x00d9
        L_0x00e1:
            B2.u r13 = new B2.u     // Catch:{ SQLiteException -> 0x0101 }
            r14 = r32
            r15 = r33
            r13.<init>(r14, r15, r16, r18, r20, r22, r24, r26, r27, r28, r29)     // Catch:{ SQLiteException -> 0x0101 }
            boolean r0 = r4.moveToNext()     // Catch:{ SQLiteException -> 0x0101 }
            if (r0 == 0) goto L_0x0103
            B2.Z r0 = r2.f1414w     // Catch:{ SQLiteException -> 0x0101 }
            B2.C0088z0.l(r0)     // Catch:{ SQLiteException -> 0x0101 }
            B2.X r0 = r0.f910x     // Catch:{ SQLiteException -> 0x0101 }
            java.lang.String r5 = "Got multiple records for event aggregates, expected one. appId"
            B2.Y r6 = B2.Z.z(r32)     // Catch:{ SQLiteException -> 0x0101 }
            r0.g(r5, r6)     // Catch:{ SQLiteException -> 0x0101 }
            goto L_0x0103
        L_0x0101:
            r0 = move-exception
            goto L_0x010d
        L_0x0103:
            r4.close()
            return r13
        L_0x0107:
            r3 = r4
            goto L_0x012b
        L_0x0109:
            r0 = move-exception
            goto L_0x012b
        L_0x010b:
            r0 = move-exception
            r4 = r3
        L_0x010d:
            B2.Z r5 = r2.f1414w     // Catch:{ all -> 0x00cd }
            B2.C0088z0.l(r5)     // Catch:{ all -> 0x00cd }
            B2.X r5 = r5.f910x     // Catch:{ all -> 0x00cd }
            java.lang.String r6 = "Error querying events. appId"
            B2.Y r7 = B2.Z.z(r32)     // Catch:{ all -> 0x00cd }
            B2.T r2 = r2.f1391A     // Catch:{ all -> 0x00cd }
            r15 = r33
            java.lang.String r2 = r2.a(r15)     // Catch:{ all -> 0x00cd }
            r5.i(r6, r7, r2, r0)     // Catch:{ all -> 0x00cd }
        L_0x0125:
            if (r4 == 0) goto L_0x012a
            r4.close()
        L_0x012a:
            return r3
        L_0x012b:
            if (r3 == 0) goto L_0x0130
            r3.close()
        L_0x0130:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0055o.R(java.lang.String, java.lang.String, java.lang.String):B2.u");
    }

    public final void S(String str, C0072u uVar) {
        long j;
        C0088z0 z0Var = (C0088z0) this.f768s;
        y.h(uVar);
        r();
        s();
        ContentValues contentValues = new ContentValues();
        String str2 = uVar.f1340a;
        contentValues.put("app_id", str2);
        contentValues.put(Constants.NAME, uVar.f1341b);
        contentValues.put("lifetime_count", Long.valueOf(uVar.f1342c));
        contentValues.put("current_bundle_count", Long.valueOf(uVar.f1343d));
        contentValues.put("last_fire_timestamp", Long.valueOf(uVar.f1345f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(uVar.f1346g));
        contentValues.put("last_bundled_day", uVar.f1347h);
        contentValues.put("last_sampled_complex_event_id", uVar.f1348i);
        contentValues.put("last_sampling_rate", uVar.j);
        contentValues.put("current_session_count", Long.valueOf(uVar.f1344e));
        Boolean bool = uVar.f1349k;
        if (bool == null || !bool.booleanValue()) {
            j = null;
        } else {
            j = 1L;
        }
        contentValues.put("last_exempt_from_sampling", j);
        try {
            if (i0().insertWithOnConflict(str, (String) null, contentValues, 5) == -1) {
                Z z3 = z0Var.f1414w;
                C0088z0.l(z3);
                z3.f910x.g("Failed to insert/update event aggregates (got -1). appId", Z.z(str2));
            }
        } catch (SQLiteException e4) {
            Z z6 = z0Var.f1414w;
            C0088z0.l(z6);
            z6.f910x.h(Z.z(str2), e4, "Error storing event aggregates. appId");
        }
    }

    public final void T(String str, String str2) {
        y.e(str2);
        r();
        s();
        try {
            i0().delete(str, "app_id=?", new String[]{str2});
        } catch (SQLiteException e4) {
            Z z3 = ((C0088z0) this.f768s).f1414w;
            C0088z0.l(z3);
            z3.f910x.h(Z.z(str2), e4, "Error deleting snapshot. appId");
        }
    }

    public final b2 U(String str, long j, byte[] bArr, String str2, String str3, int i6, int i7, long j5, long j6, long j7) {
        b2 b2Var;
        C0088z0 z0Var;
        C0054n1 n1Var;
        String str4 = str3;
        int i8 = i7;
        boolean isEmpty = TextUtils.isEmpty(str2);
        C0088z0 z0Var2 = (C0088z0) this.f768s;
        if (isEmpty) {
            Z z3 = z0Var2.f1414w;
            C0088z0.l(z3);
            z3.E.f("Upload uri is null or empty. Destination is unknown. Dropping batch. ");
            return null;
        }
        try {
            C2075l1 l1Var = (C2075l1) C0023d0.e0(C2080m1.w(), bArr);
            C0054n1[] values = C0054n1.values();
            int length = values.length;
            int i9 = 0;
            while (true) {
                if (i9 >= length) {
                    n1Var = C0054n1.UNKNOWN;
                    break;
                }
                n1Var = values[i9];
                if (n1Var.f1250r == i6) {
                    break;
                }
                i9++;
            }
            C0054n1 n1Var2 = n1Var;
            if (!(n1Var2 == C0054n1.GOOGLE_SIGNAL || n1Var2 == C0054n1.GOOGLE_SIGNAL_PENDING || i8 <= 0)) {
                ArrayList arrayList = new ArrayList();
                for (C2090o1 i10 : Collections.unmodifiableList(((C2080m1) l1Var.f18457s).p())) {
                    C2085n1 n1Var3 = (C2085n1) i10.i();
                    n1Var3.b();
                    ((C2090o1) n1Var3.f18457s).T0(i8);
                    arrayList.add((C2090o1) n1Var3.e());
                }
                l1Var.b();
                ((C2080m1) l1Var.f18457s).B();
                l1Var.b();
                ((C2080m1) l1Var.f18457s).A(arrayList);
            }
            HashMap hashMap = new HashMap();
            if (str4 != null) {
                String[] split = str4.split("\r\n");
                int length2 = split.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length2) {
                        break;
                    }
                    String str5 = split[i11];
                    if (str5.isEmpty()) {
                        break;
                    }
                    String[] split2 = str5.split("=", 2);
                    if (split2.length != 2) {
                        Z z6 = z0Var2.f1414w;
                        C0088z0.l(z6);
                        z6.f910x.g("Invalid upload header: ", str5);
                        break;
                    }
                    hashMap.put(split2[0], split2[1]);
                    i11++;
                }
            }
            b2Var = null;
            z0Var = z0Var2;
            try {
                return new b2(j, (C2080m1) l1Var.e(), str2, hashMap, n1Var2, j5, j6, j7, i8);
            } catch (IOException e4) {
                e = e4;
                Z z7 = z0Var.f1414w;
                C0088z0.l(z7);
                z7.f910x.h(str, e, "Failed to queued MeasurementBatch from upload_queue. appId");
                return b2Var;
            }
        } catch (IOException e6) {
            e = e6;
            b2Var = null;
            z0Var = z0Var2;
            Z z72 = z0Var.f1414w;
            C0088z0.l(z72);
            z72.f910x.h(str, e, "Failed to queued MeasurementBatch from upload_queue. appId");
            return b2Var;
        }
    }

    public final String V() {
        ((C0088z0) this.f768s).f1392B.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        Locale locale = Locale.US;
        Long l5 = (Long) H.f680S.a((Object) null);
        l5.getClass();
        String str = "(upload_type = 1 AND ABS(creation_timestamp - " + currentTimeMillis + ") > " + l5 + ")";
        String m6 = d.m(C2477s.j(currentTimeMillis, "(upload_type != 1 AND ABS(creation_timestamp - ", ") > "), ((Long) H.f678R.a((Object) null)).longValue(), ")");
        StringBuilder sb = new StringBuilder(str.length() + 5 + m6.length() + 1);
        sb.append("(");
        sb.append(str);
        sb.append(" OR ");
        sb.append(m6);
        sb.append(")");
        return sb.toString();
    }

    public final void X(String str, O1 o1) {
        r();
        s();
        y.e(str);
        C0088z0 z0Var = (C0088z0) this.f768s;
        z0Var.f1392B.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        G g6 = H.f744v0;
        long j = o1.f801s;
        int i6 = (j > (currentTimeMillis - ((Long) g6.a((Object) null)).longValue()) ? 1 : (j == (currentTimeMillis - ((Long) g6.a((Object) null)).longValue()) ? 0 : -1));
        Z z3 = z0Var.f1414w;
        if (i6 < 0 || j > ((Long) g6.a((Object) null)).longValue() + currentTimeMillis) {
            C0088z0.l(z3);
            z3.f902A.i("Storing trigger URI outside of the max retention time span. appId, now, timestamp", Z.z(str), Long.valueOf(currentTimeMillis), Long.valueOf(j));
        }
        C0088z0.l(z3);
        z3.f906F.f("Saving trigger URI");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("trigger_uri", o1.f800r);
        contentValues.put("source", Integer.valueOf(o1.f802t));
        contentValues.put("timestamp_millis", Long.valueOf(j));
        try {
            if (i0().insert("trigger_uris", (String) null, contentValues) == -1) {
                C0088z0.l(z3);
                z3.f910x.g("Failed to insert trigger URI (got -1). appId", Z.z(str));
            }
        } catch (SQLiteException e4) {
            C0088z0.l(z3);
            z3.f910x.h(Z.z(str), e4, "Error storing trigger URI. appId");
        }
    }

    public final void Y(String str, P0 p02) {
        y.h(str);
        y.h(p02);
        r();
        s();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", p02.g());
        contentValues.put("consent_source", Integer.valueOf(p02.f818b));
        Q(contentValues);
    }

    public final void Z(String str, P0 p02) {
        y.h(str);
        r();
        s();
        Y(str, M(str));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("storage_consent_at_bundling", p02.g());
        Q(contentValues);
    }

    public final P0 a0(String str) {
        y.h(str);
        r();
        s();
        return P0.c(100, P("select storage_consent_at_bundling from consent_settings where app_id=? limit 1;", new String[]{str}));
    }

    public final C0072u b0(String str, C2050g1 g1Var, String str2) {
        String str3 = str;
        C0072u R6 = R("events", str3, g1Var.s());
        if (R6 == null) {
            C0088z0 z0Var = (C0088z0) this.f768s;
            Z z3 = z0Var.f1414w;
            C0088z0.l(z3);
            z3.f902A.h(Z.z(str3), z0Var.f1391A.a(str2), "Event aggregate wasn't created during raw event logging. appId, event");
            return new C0072u(str3, g1Var.s(), 1, 1, 1, g1Var.u(), 0, (Long) null, (Long) null, (Long) null, (Boolean) null);
        }
        long j = R6.f1344e + 1;
        long j5 = R6.f1343d + 1;
        long j6 = R6.f1342c + 1;
        Long l5 = R6.f1347h;
        Long l6 = R6.f1348i;
        String str4 = R6.f1340a;
        String str5 = R6.f1341b;
        long j7 = R6.f1345f;
        long j8 = R6.f1346g;
        return new C0072u(str4, str5, j6, j5, j, j7, j8, l5, l6, R6.j, R6.f1349k);
    }

    public final boolean c0() {
        return ((C0088z0) this.f768s).f1409r.getDatabasePath("google_app_measurement.db").exists();
    }

    /* JADX WARNING: Removed duplicated region for block: B:80:0x01f1  */
    /* JADX WARNING: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d0(java.lang.String r21, long r22, long r24, B2.C0041j0 r26) {
        /*
            r20 = this;
            r1 = r20
            r2 = r26
            java.lang.Object r0 = r1.f768s
            r3 = r0
            B2.z0 r3 = (B2.C0088z0) r3
            r1.r()
            r1.s()
            java.lang.String r0 = " order by rowid limit 1;"
            java.lang.String r4 = "select metadata_fingerprint from raw_events where app_id = ?"
            java.lang.String r5 = "app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;"
            java.lang.String r6 = "select app_id, metadata_fingerprint from raw_events where "
            r7 = 0
            android.database.sqlite.SQLiteDatabase r8 = r1.i0()     // Catch:{ SQLiteException -> 0x0039 }
            boolean r9 = android.text.TextUtils.isEmpty(r21)     // Catch:{ SQLiteException -> 0x0039 }
            r10 = 1
            java.lang.String r11 = ""
            r17 = -1
            r12 = 0
            if (r9 == 0) goto L_0x0085
            int r0 = (r24 > r17 ? 1 : (r24 == r17 ? 0 : -1))
            if (r0 == 0) goto L_0x003e
            java.lang.String r4 = java.lang.String.valueOf(r24)     // Catch:{ SQLiteException -> 0x0039 }
            java.lang.String r9 = java.lang.String.valueOf(r22)     // Catch:{ SQLiteException -> 0x0039 }
            java.lang.String[] r4 = new java.lang.String[]{r4, r9}     // Catch:{ SQLiteException -> 0x0039 }
            goto L_0x0046
        L_0x0039:
            r0 = move-exception
            r9 = r21
            goto L_0x01de
        L_0x003e:
            java.lang.String r4 = java.lang.String.valueOf(r22)     // Catch:{ SQLiteException -> 0x0039 }
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch:{ SQLiteException -> 0x0039 }
        L_0x0046:
            if (r0 == 0) goto L_0x004a
            java.lang.String r11 = "rowid <= ? and "
        L_0x004a:
            int r0 = r11.length()     // Catch:{ SQLiteException -> 0x0039 }
            int r0 = r0 + 148
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x0039 }
            r9.<init>(r0)     // Catch:{ SQLiteException -> 0x0039 }
            r9.append(r6)     // Catch:{ SQLiteException -> 0x0039 }
            r9.append(r11)     // Catch:{ SQLiteException -> 0x0039 }
            r9.append(r5)     // Catch:{ SQLiteException -> 0x0039 }
            java.lang.String r0 = r9.toString()     // Catch:{ SQLiteException -> 0x0039 }
            android.database.Cursor r7 = r8.rawQuery(r0, r4)     // Catch:{ SQLiteException -> 0x0039 }
            boolean r0 = r7.moveToFirst()     // Catch:{ SQLiteException -> 0x0080 }
            if (r0 != 0) goto L_0x006e
            goto L_0x01ef
        L_0x006e:
            java.lang.String r4 = r7.getString(r12)     // Catch:{ SQLiteException -> 0x0080 }
            java.lang.String r0 = r7.getString(r10)     // Catch:{ SQLiteException -> 0x007d }
            r7.close()     // Catch:{ SQLiteException -> 0x007d }
            goto L_0x00ca
        L_0x007a:
            r0 = move-exception
            goto L_0x01f5
        L_0x007d:
            r0 = move-exception
            goto L_0x01df
        L_0x0080:
            r0 = move-exception
            r4 = r21
            goto L_0x01df
        L_0x0085:
            int r5 = (r24 > r17 ? 1 : (r24 == r17 ? 0 : -1))
            if (r5 == 0) goto L_0x0094
            java.lang.String r6 = java.lang.String.valueOf(r24)     // Catch:{ SQLiteException -> 0x0039 }
            r9 = r21
            java.lang.String[] r6 = new java.lang.String[]{r9, r6}     // Catch:{ SQLiteException -> 0x01dd }
            goto L_0x009a
        L_0x0094:
            r9 = r21
            java.lang.String[] r6 = new java.lang.String[]{r9}     // Catch:{ SQLiteException -> 0x01dd }
        L_0x009a:
            if (r5 == 0) goto L_0x009e
            java.lang.String r11 = " and rowid <= ?"
        L_0x009e:
            int r5 = r11.length()     // Catch:{ SQLiteException -> 0x01dd }
            int r5 = r5 + 84
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x01dd }
            r13.<init>(r5)     // Catch:{ SQLiteException -> 0x01dd }
            r13.append(r4)     // Catch:{ SQLiteException -> 0x01dd }
            r13.append(r11)     // Catch:{ SQLiteException -> 0x01dd }
            r13.append(r0)     // Catch:{ SQLiteException -> 0x01dd }
            java.lang.String r0 = r13.toString()     // Catch:{ SQLiteException -> 0x01dd }
            android.database.Cursor r7 = r8.rawQuery(r0, r6)     // Catch:{ SQLiteException -> 0x01dd }
            boolean r0 = r7.moveToFirst()     // Catch:{ SQLiteException -> 0x01dd }
            if (r0 != 0) goto L_0x00c2
            goto L_0x01ef
        L_0x00c2:
            java.lang.String r0 = r7.getString(r12)     // Catch:{ SQLiteException -> 0x01dd }
            r7.close()     // Catch:{ SQLiteException -> 0x01dd }
            r4 = r9
        L_0x00ca:
            java.lang.String r9 = "raw_events_metadata"
            java.lang.String r5 = "metadata"
            java.lang.String[] r5 = new java.lang.String[]{r5}     // Catch:{ SQLiteException -> 0x007d }
            java.lang.String r11 = "app_id = ? and metadata_fingerprint = ?"
            r6 = r12
            java.lang.String[] r12 = new java.lang.String[]{r4, r0}     // Catch:{ SQLiteException -> 0x007d }
            java.lang.String r15 = "rowid"
            java.lang.String r16 = "2"
            r13 = 0
            r14 = 0
            r19 = r10
            r10 = r5
            r5 = r19
            android.database.Cursor r7 = r8.query(r9, r10, r11, r12, r13, r14, r15, r16)     // Catch:{ SQLiteException -> 0x007d }
            boolean r9 = r7.moveToFirst()     // Catch:{ SQLiteException -> 0x007d }
            if (r9 != 0) goto L_0x0100
            B2.Z r0 = r3.f1414w     // Catch:{ SQLiteException -> 0x007d }
            B2.C0088z0.l(r0)     // Catch:{ SQLiteException -> 0x007d }
            B2.X r0 = r0.f910x     // Catch:{ SQLiteException -> 0x007d }
            java.lang.String r2 = "Raw event metadata record is missing. appId"
            B2.Y r5 = B2.Z.z(r4)     // Catch:{ SQLiteException -> 0x007d }
            r0.g(r2, r5)     // Catch:{ SQLiteException -> 0x007d }
            goto L_0x01ef
        L_0x0100:
            byte[] r9 = r7.getBlob(r6)     // Catch:{ SQLiteException -> 0x007d }
            com.google.android.gms.internal.measurement.n1 r10 = com.google.android.gms.internal.measurement.C2090o1.U()     // Catch:{ IOException -> 0x01cb }
            com.google.android.gms.internal.measurement.i2 r9 = B2.C0023d0.e0(r10, r9)     // Catch:{ IOException -> 0x01cb }
            com.google.android.gms.internal.measurement.n1 r9 = (com.google.android.gms.internal.measurement.C2085n1) r9     // Catch:{ IOException -> 0x01cb }
            com.google.android.gms.internal.measurement.j2 r9 = r9.e()     // Catch:{ IOException -> 0x01cb }
            com.google.android.gms.internal.measurement.o1 r9 = (com.google.android.gms.internal.measurement.C2090o1) r9     // Catch:{ IOException -> 0x01cb }
            boolean r10 = r7.moveToNext()     // Catch:{ SQLiteException -> 0x007d }
            if (r10 == 0) goto L_0x012a
            B2.Z r10 = r3.f1414w     // Catch:{ SQLiteException -> 0x007d }
            B2.C0088z0.l(r10)     // Catch:{ SQLiteException -> 0x007d }
            B2.X r10 = r10.f902A     // Catch:{ SQLiteException -> 0x007d }
            java.lang.String r11 = "Get multiple raw event metadata records, expected one. appId"
            B2.Y r12 = B2.Z.z(r4)     // Catch:{ SQLiteException -> 0x007d }
            r10.g(r11, r12)     // Catch:{ SQLiteException -> 0x007d }
        L_0x012a:
            r7.close()     // Catch:{ SQLiteException -> 0x007d }
            r2.f1171s = r9     // Catch:{ SQLiteException -> 0x007d }
            int r9 = (r24 > r17 ? 1 : (r24 == r17 ? 0 : -1))
            if (r9 == 0) goto L_0x0140
            java.lang.String r9 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?"
            java.lang.String r10 = java.lang.String.valueOf(r24)     // Catch:{ SQLiteException -> 0x007d }
            java.lang.String[] r0 = new java.lang.String[]{r4, r0, r10}     // Catch:{ SQLiteException -> 0x007d }
        L_0x013d:
            r12 = r0
            r11 = r9
            goto L_0x0147
        L_0x0140:
            java.lang.String r9 = "app_id = ? and metadata_fingerprint = ?"
            java.lang.String[] r0 = new java.lang.String[]{r4, r0}     // Catch:{ SQLiteException -> 0x007d }
            goto L_0x013d
        L_0x0147:
            java.lang.String r9 = "raw_events"
            java.lang.String r0 = "rowid"
            java.lang.String r10 = "name"
            java.lang.String r13 = "timestamp"
            java.lang.String r14 = "data"
            java.lang.String[] r10 = new java.lang.String[]{r0, r10, r13, r14}     // Catch:{ SQLiteException -> 0x007d }
            java.lang.String r15 = "rowid"
            r13 = 0
            r14 = 0
            r16 = 0
            android.database.Cursor r7 = r8.query(r9, r10, r11, r12, r13, r14, r15, r16)     // Catch:{ SQLiteException -> 0x007d }
            boolean r0 = r7.moveToFirst()     // Catch:{ SQLiteException -> 0x007d }
            if (r0 == 0) goto L_0x01ba
        L_0x0165:
            long r8 = r7.getLong(r6)     // Catch:{ SQLiteException -> 0x007d }
            r0 = 3
            byte[] r0 = r7.getBlob(r0)     // Catch:{ SQLiteException -> 0x007d }
            com.google.android.gms.internal.measurement.f1 r10 = com.google.android.gms.internal.measurement.C2050g1.z()     // Catch:{ IOException -> 0x01a2 }
            com.google.android.gms.internal.measurement.i2 r0 = B2.C0023d0.e0(r10, r0)     // Catch:{ IOException -> 0x01a2 }
            com.google.android.gms.internal.measurement.f1 r0 = (com.google.android.gms.internal.measurement.C2045f1) r0     // Catch:{ IOException -> 0x01a2 }
            java.lang.String r10 = r7.getString(r5)     // Catch:{ SQLiteException -> 0x007d }
            r0.b()     // Catch:{ SQLiteException -> 0x007d }
            com.google.android.gms.internal.measurement.j2 r11 = r0.f18457s     // Catch:{ SQLiteException -> 0x007d }
            com.google.android.gms.internal.measurement.g1 r11 = (com.google.android.gms.internal.measurement.C2050g1) r11     // Catch:{ SQLiteException -> 0x007d }
            r11.F(r10)     // Catch:{ SQLiteException -> 0x007d }
            r10 = 2
            long r10 = r7.getLong(r10)     // Catch:{ SQLiteException -> 0x007d }
            r0.b()     // Catch:{ SQLiteException -> 0x007d }
            com.google.android.gms.internal.measurement.j2 r12 = r0.f18457s     // Catch:{ SQLiteException -> 0x007d }
            com.google.android.gms.internal.measurement.g1 r12 = (com.google.android.gms.internal.measurement.C2050g1) r12     // Catch:{ SQLiteException -> 0x007d }
            r12.G(r10)     // Catch:{ SQLiteException -> 0x007d }
            com.google.android.gms.internal.measurement.j2 r0 = r0.e()     // Catch:{ SQLiteException -> 0x007d }
            com.google.android.gms.internal.measurement.g1 r0 = (com.google.android.gms.internal.measurement.C2050g1) r0     // Catch:{ SQLiteException -> 0x007d }
            boolean r0 = r2.d(r8, r0)     // Catch:{ SQLiteException -> 0x007d }
            if (r0 != 0) goto L_0x01b3
            goto L_0x01ef
        L_0x01a2:
            r0 = move-exception
            B2.Z r8 = r3.f1414w     // Catch:{ SQLiteException -> 0x007d }
            B2.C0088z0.l(r8)     // Catch:{ SQLiteException -> 0x007d }
            B2.X r8 = r8.f910x     // Catch:{ SQLiteException -> 0x007d }
            java.lang.String r9 = "Data loss. Failed to merge raw event. appId"
            B2.Y r10 = B2.Z.z(r4)     // Catch:{ SQLiteException -> 0x007d }
            r8.h(r10, r0, r9)     // Catch:{ SQLiteException -> 0x007d }
        L_0x01b3:
            boolean r0 = r7.moveToNext()     // Catch:{ SQLiteException -> 0x007d }
            if (r0 != 0) goto L_0x0165
            goto L_0x01ef
        L_0x01ba:
            B2.Z r0 = r3.f1414w     // Catch:{ SQLiteException -> 0x007d }
            B2.C0088z0.l(r0)     // Catch:{ SQLiteException -> 0x007d }
            B2.X r0 = r0.f902A     // Catch:{ SQLiteException -> 0x007d }
            java.lang.String r2 = "Raw event data disappeared while in transaction. appId"
            B2.Y r5 = B2.Z.z(r4)     // Catch:{ SQLiteException -> 0x007d }
            r0.g(r2, r5)     // Catch:{ SQLiteException -> 0x007d }
            goto L_0x01ef
        L_0x01cb:
            r0 = move-exception
            B2.Z r2 = r3.f1414w     // Catch:{ SQLiteException -> 0x007d }
            B2.C0088z0.l(r2)     // Catch:{ SQLiteException -> 0x007d }
            B2.X r2 = r2.f910x     // Catch:{ SQLiteException -> 0x007d }
            java.lang.String r5 = "Data loss. Failed to merge raw event metadata. appId"
            B2.Y r6 = B2.Z.z(r4)     // Catch:{ SQLiteException -> 0x007d }
            r2.h(r6, r0, r5)     // Catch:{ SQLiteException -> 0x007d }
            goto L_0x01ef
        L_0x01dd:
            r0 = move-exception
        L_0x01de:
            r4 = r9
        L_0x01df:
            B2.Z r2 = r3.f1414w     // Catch:{ all -> 0x007a }
            B2.C0088z0.l(r2)     // Catch:{ all -> 0x007a }
            B2.X r2 = r2.f910x     // Catch:{ all -> 0x007a }
            java.lang.String r3 = "Data loss. Error selecting raw event. appId"
            B2.Y r4 = B2.Z.z(r4)     // Catch:{ all -> 0x007a }
            r2.h(r4, r0, r3)     // Catch:{ all -> 0x007a }
        L_0x01ef:
            if (r7 == 0) goto L_0x01f4
            r7.close()
        L_0x01f4:
            return
        L_0x01f5:
            if (r7 == 0) goto L_0x01fa
            r7.close()
        L_0x01fa:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0055o.d0(java.lang.String, long, long, B2.j0):void");
    }

    public final void f0() {
        s();
        i0().beginTransaction();
    }

    public final void g0() {
        s();
        i0().setTransactionSuccessful();
    }

    public final void h0() {
        s();
        i0().endTransaction();
    }

    public final SQLiteDatabase i0() {
        r();
        try {
            return this.f1261v.getWritableDatabase();
        } catch (SQLiteException e4) {
            Z z3 = ((C0088z0) this.f768s).f1414w;
            C0088z0.l(z3);
            z3.f902A.g("Error opening database", e4);
            throw e4;
        }
    }

    public final void j0(String str) {
        C0072u R6;
        T("events_snapshot", str);
        Cursor cursor = null;
        try {
            cursor = i0().query("events", (String[]) Collections.singletonList(Constants.NAME).toArray(new String[0]), "app_id=?", new String[]{str}, (String) null, (String) null, (String) null);
            if (cursor.moveToFirst()) {
                do {
                    String string = cursor.getString(0);
                    if (!(string == null || (R6 = R("events", str, string)) == null)) {
                        S("events_snapshot", R6);
                    }
                } while (cursor.moveToNext());
            }
        } catch (SQLiteException e4) {
            Z z3 = ((C0088z0) this.f768s).f1414w;
            C0088z0.l(z3);
            z3.f910x.h(Z.z(str), e4, "Error creating snapshot. appId");
        } catch (Throwable th) {
            Throwable th2 = th;
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
        if (cursor != null) {
            cursor.close();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00c1, code lost:
        if (r8 != null) goto L_0x005b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0059, code lost:
        if (r8 != null) goto L_0x005b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x005b, code lost:
        S("events", r8);
     */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00cb  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00d0 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k0(java.lang.String r20) {
        /*
            r19 = this;
            r1 = r19
            r2 = r20
            java.lang.String r3 = "events_snapshot"
            java.util.ArrayList r0 = new java.util.ArrayList
            java.lang.String r4 = "lifetime_count"
            java.lang.String r5 = "name"
            java.lang.String[] r4 = new java.lang.String[]{r5, r4}
            java.util.List r4 = java.util.Arrays.asList(r4)
            r0.<init>(r4)
            java.lang.String r4 = "events"
            java.lang.String r5 = "_f"
            B2.u r6 = r1.R(r4, r2, r5)
            java.lang.String r7 = "_v"
            B2.u r8 = r1.R(r4, r2, r7)
            r1.T(r4, r2)
            r9 = 0
            r10 = 0
            android.database.sqlite.SQLiteDatabase r11 = r1.i0()     // Catch:{ SQLiteException -> 0x009e, all -> 0x009b }
            java.lang.String r12 = "events_snapshot"
            java.lang.String[] r13 = new java.lang.String[r10]     // Catch:{ SQLiteException -> 0x009e, all -> 0x009b }
            java.lang.Object[] r0 = r0.toArray(r13)     // Catch:{ SQLiteException -> 0x009e, all -> 0x009b }
            r13 = r0
            java.lang.String[] r13 = (java.lang.String[]) r13     // Catch:{ SQLiteException -> 0x009e, all -> 0x009b }
            java.lang.String r14 = "app_id=?"
            java.lang.String[] r15 = new java.lang.String[]{r2}     // Catch:{ SQLiteException -> 0x009e, all -> 0x009b }
            r18 = 0
            r16 = 0
            r17 = 0
            android.database.Cursor r9 = r11.query(r12, r13, r14, r15, r16, r17, r18)     // Catch:{ SQLiteException -> 0x009e, all -> 0x009b }
            boolean r0 = r9.moveToFirst()     // Catch:{ SQLiteException -> 0x009e, all -> 0x009b }
            if (r0 != 0) goto L_0x0060
            r9.close()
            if (r6 == 0) goto L_0x0059
        L_0x0054:
            r1.S(r4, r6)
            goto L_0x00c4
        L_0x0059:
            if (r8 == 0) goto L_0x00c4
        L_0x005b:
            r1.S(r4, r8)
            goto L_0x00c4
        L_0x0060:
            r11 = r10
            r12 = r11
        L_0x0062:
            java.lang.String r0 = r9.getString(r10)     // Catch:{ SQLiteException -> 0x008e, all -> 0x008c }
            r13 = 1
            long r14 = r9.getLong(r13)     // Catch:{ SQLiteException -> 0x008e, all -> 0x008c }
            r16 = 1
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 < 0) goto L_0x0080
            boolean r14 = r5.equals(r0)     // Catch:{ SQLiteException -> 0x008e, all -> 0x008c }
            if (r14 == 0) goto L_0x0079
            r11 = r13
            goto L_0x0080
        L_0x0079:
            boolean r14 = r7.equals(r0)     // Catch:{ SQLiteException -> 0x008e, all -> 0x008c }
            if (r14 == 0) goto L_0x0080
            r12 = r13
        L_0x0080:
            if (r0 == 0) goto L_0x0090
            B2.u r0 = r1.R(r3, r2, r0)     // Catch:{ SQLiteException -> 0x008e, all -> 0x008c }
            if (r0 == 0) goto L_0x0090
            r1.S(r4, r0)     // Catch:{ SQLiteException -> 0x008e, all -> 0x008c }
            goto L_0x0090
        L_0x008c:
            r0 = move-exception
            goto L_0x0097
        L_0x008e:
            r0 = move-exception
            goto L_0x0099
        L_0x0090:
            boolean r0 = r9.moveToNext()     // Catch:{ SQLiteException -> 0x008e, all -> 0x008c }
            if (r0 != 0) goto L_0x0062
            goto L_0x00b5
        L_0x0097:
            r10 = r11
            goto L_0x00c9
        L_0x0099:
            r10 = r11
            goto L_0x00a0
        L_0x009b:
            r0 = move-exception
            r12 = r10
            goto L_0x00c9
        L_0x009e:
            r0 = move-exception
            r12 = r10
        L_0x00a0:
            java.lang.Object r5 = r1.f768s     // Catch:{ all -> 0x00c8 }
            B2.z0 r5 = (B2.C0088z0) r5     // Catch:{ all -> 0x00c8 }
            B2.Z r5 = r5.f1414w     // Catch:{ all -> 0x00c8 }
            B2.C0088z0.l(r5)     // Catch:{ all -> 0x00c8 }
            B2.X r5 = r5.f910x     // Catch:{ all -> 0x00c8 }
            java.lang.String r7 = "Error querying snapshot. appId"
            B2.Y r11 = B2.Z.z(r2)     // Catch:{ all -> 0x00c8 }
            r5.h(r11, r0, r7)     // Catch:{ all -> 0x00c8 }
            r11 = r10
        L_0x00b5:
            if (r9 == 0) goto L_0x00ba
            r9.close()
        L_0x00ba:
            if (r11 != 0) goto L_0x00bf
            if (r6 == 0) goto L_0x00bf
            goto L_0x0054
        L_0x00bf:
            if (r12 != 0) goto L_0x00c4
            if (r8 == 0) goto L_0x00c4
            goto L_0x005b
        L_0x00c4:
            r1.T(r3, r2)
            return
        L_0x00c8:
            r0 = move-exception
        L_0x00c9:
            if (r9 == 0) goto L_0x00ce
            r9.close()
        L_0x00ce:
            if (r10 != 0) goto L_0x00d7
            if (r6 != 0) goto L_0x00d3
            goto L_0x00d7
        L_0x00d3:
            r1.S(r4, r6)
            goto L_0x00de
        L_0x00d7:
            if (r12 != 0) goto L_0x00de
            if (r8 == 0) goto L_0x00de
            r1.S(r4, r8)
        L_0x00de:
            r1.T(r3, r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0055o.k0(java.lang.String):void");
    }

    public final void l0(String str, String str2) {
        y.e(str);
        y.e(str2);
        r();
        s();
        try {
            i0().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e4) {
            C0088z0 z0Var = (C0088z0) this.f768s;
            Z z3 = z0Var.f1414w;
            C0088z0.l(z3);
            z3.f910x.i("Error deleting user property. appId", Z.z(str), z0Var.f1391A.c(str2), e4);
        }
    }

    public final boolean m0(d2 d2Var) {
        r();
        s();
        String str = d2Var.f1019a;
        String str2 = d2Var.f1021c;
        d2 n0 = n0(str, str2);
        C0088z0 z0Var = (C0088z0) this.f768s;
        String str3 = d2Var.f1020b;
        if (n0 == null) {
            if (f2.o0(str2)) {
                if (N("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{str}) >= ((long) Math.max(Math.min(z0Var.f1412u.z(str, H.f685V), 100), 25))) {
                    return false;
                }
            } else if (!"_npa".equals(str2)) {
                long N6 = N("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{str, str3});
                z0Var.getClass();
                if (N6 >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", str3);
        contentValues.put(Constants.NAME, str2);
        contentValues.put("set_timestamp", Long.valueOf(d2Var.f1022d));
        e0(contentValues, d2Var.f1023e);
        try {
            if (i0().insertWithOnConflict("user_attributes", (String) null, contentValues, 5) != -1) {
                return true;
            }
            Z z3 = z0Var.f1414w;
            C0088z0.l(z3);
            z3.f910x.g("Failed to insert/update user property (got -1). appId", Z.z(str));
            return true;
        } catch (SQLiteException e4) {
            Z z6 = z0Var.f1414w;
            C0088z0.l(z6);
            z6.f910x.h(Z.z(str), e4, "Error storing user property. appId");
            return true;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x009d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final B2.d2 n0(java.lang.String r12, java.lang.String r13) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.f768s
            r1 = r0
            B2.z0 r1 = (B2.C0088z0) r1
            i2.y.e(r12)
            i2.y.e(r13)
            r11.r()
            r11.s()
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r11.i0()     // Catch:{ SQLiteException -> 0x007a, all -> 0x0077 }
            java.lang.String r4 = "user_attributes"
            java.lang.String r0 = "set_timestamp"
            java.lang.String r5 = "value"
            java.lang.String r6 = "origin"
            java.lang.String[] r5 = new java.lang.String[]{r0, r5, r6}     // Catch:{ SQLiteException -> 0x007a, all -> 0x0077 }
            java.lang.String r6 = "app_id=? and name=?"
            java.lang.String[] r7 = new java.lang.String[]{r12, r13}     // Catch:{ SQLiteException -> 0x007a, all -> 0x0077 }
            r10 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r3 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch:{ SQLiteException -> 0x007a, all -> 0x0077 }
            boolean r0 = r3.moveToFirst()     // Catch:{ SQLiteException -> 0x0071 }
            if (r0 != 0) goto L_0x0037
            goto L_0x0095
        L_0x0037:
            r0 = 0
            long r8 = r3.getLong(r0)     // Catch:{ SQLiteException -> 0x0071 }
            r0 = 1
            java.lang.Object r10 = r11.E(r3, r0)     // Catch:{ SQLiteException -> 0x0071 }
            if (r10 != 0) goto L_0x0044
            goto L_0x0095
        L_0x0044:
            r0 = 2
            java.lang.String r6 = r3.getString(r0)     // Catch:{ SQLiteException -> 0x0071 }
            B2.d2 r4 = new B2.d2     // Catch:{ SQLiteException -> 0x0071 }
            r5 = r12
            r7 = r13
            r4.<init>(r5, r6, r7, r8, r10)     // Catch:{ SQLiteException -> 0x006a }
            boolean r12 = r3.moveToNext()     // Catch:{ SQLiteException -> 0x006a }
            if (r12 == 0) goto L_0x006d
            B2.Z r12 = r1.f1414w     // Catch:{ SQLiteException -> 0x006a }
            B2.C0088z0.l(r12)     // Catch:{ SQLiteException -> 0x006a }
            B2.X r12 = r12.f910x     // Catch:{ SQLiteException -> 0x006a }
            java.lang.String r13 = "Got multiple records for user property, expected one. appId"
            B2.Y r0 = B2.Z.z(r5)     // Catch:{ SQLiteException -> 0x006a }
            r12.g(r13, r0)     // Catch:{ SQLiteException -> 0x006a }
            goto L_0x006d
        L_0x0067:
            r0 = move-exception
            r12 = r0
            goto L_0x0075
        L_0x006a:
            r0 = move-exception
        L_0x006b:
            r12 = r0
            goto L_0x007f
        L_0x006d:
            r3.close()
            return r4
        L_0x0071:
            r0 = move-exception
            r5 = r12
            r7 = r13
            goto L_0x006b
        L_0x0075:
            r2 = r3
            goto L_0x009b
        L_0x0077:
            r0 = move-exception
            r12 = r0
            goto L_0x009b
        L_0x007a:
            r0 = move-exception
            r5 = r12
            r7 = r13
            r12 = r0
            r3 = r2
        L_0x007f:
            B2.Z r13 = r1.f1414w     // Catch:{ all -> 0x0067 }
            B2.C0088z0.l(r13)     // Catch:{ all -> 0x0067 }
            B2.X r13 = r13.f910x     // Catch:{ all -> 0x0067 }
            java.lang.String r0 = "Error querying user property. appId"
            B2.Y r4 = B2.Z.z(r5)     // Catch:{ all -> 0x0067 }
            B2.T r1 = r1.f1391A     // Catch:{ all -> 0x0067 }
            java.lang.String r1 = r1.c(r7)     // Catch:{ all -> 0x0067 }
            r13.i(r0, r4, r1, r12)     // Catch:{ all -> 0x0067 }
        L_0x0095:
            if (r3 == 0) goto L_0x009a
            r3.close()
        L_0x009a:
            return r2
        L_0x009b:
            if (r2 == 0) goto L_0x00a0
            r2.close()
        L_0x00a0:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0055o.n0(java.lang.String, java.lang.String):B2.d2");
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x009e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List o0(java.lang.String r13) {
        /*
            r12 = this;
            java.lang.Object r0 = r12.f768s
            r1 = r0
            B2.z0 r1 = (B2.C0088z0) r1
            i2.y.e(r13)
            r12.r()
            r12.s()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r10 = "1000"
            r11 = 0
            android.database.sqlite.SQLiteDatabase r2 = r12.i0()     // Catch:{ SQLiteException -> 0x0087 }
            java.lang.String r3 = "user_attributes"
            java.lang.String r4 = "name"
            java.lang.String r5 = "origin"
            java.lang.String r6 = "set_timestamp"
            java.lang.String r7 = "value"
            java.lang.String[] r4 = new java.lang.String[]{r4, r5, r6, r7}     // Catch:{ SQLiteException -> 0x0087 }
            java.lang.String r5 = "app_id=?"
            java.lang.String[] r6 = new java.lang.String[]{r13}     // Catch:{ SQLiteException -> 0x0087 }
            java.lang.String r9 = "rowid"
            r1.getClass()     // Catch:{ SQLiteException -> 0x0087 }
            r7 = 0
            r8 = 0
            android.database.Cursor r11 = r2.query(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch:{ SQLiteException -> 0x0087 }
            boolean r2 = r11.moveToFirst()     // Catch:{ SQLiteException -> 0x004f }
            if (r2 == 0) goto L_0x009c
        L_0x003f:
            r2 = 0
            java.lang.String r6 = r11.getString(r2)     // Catch:{ SQLiteException -> 0x004f }
            r2 = 1
            java.lang.String r2 = r11.getString(r2)     // Catch:{ SQLiteException -> 0x004f }
            if (r2 != 0) goto L_0x004d
            java.lang.String r2 = ""
        L_0x004d:
            r5 = r2
            goto L_0x0052
        L_0x004f:
            r0 = move-exception
            r4 = r13
            goto L_0x008a
        L_0x0052:
            r2 = 2
            long r7 = r11.getLong(r2)     // Catch:{ SQLiteException -> 0x004f }
            r2 = 3
            java.lang.Object r9 = r12.E(r11, r2)     // Catch:{ SQLiteException -> 0x004f }
            if (r9 != 0) goto L_0x0073
            B2.Z r2 = r1.f1414w     // Catch:{ SQLiteException -> 0x004f }
            B2.C0088z0.l(r2)     // Catch:{ SQLiteException -> 0x004f }
            B2.X r2 = r2.f910x     // Catch:{ SQLiteException -> 0x004f }
            java.lang.String r3 = "Read invalid user property value, ignoring it. appId"
            B2.Y r4 = B2.Z.z(r13)     // Catch:{ SQLiteException -> 0x004f }
            r2.g(r3, r4)     // Catch:{ SQLiteException -> 0x004f }
            r4 = r13
            goto L_0x007c
        L_0x0070:
            r0 = move-exception
            r13 = r0
            goto L_0x00a2
        L_0x0073:
            B2.d2 r3 = new B2.d2     // Catch:{ SQLiteException -> 0x004f }
            r4 = r13
            r3.<init>(r4, r5, r6, r7, r9)     // Catch:{ SQLiteException -> 0x0085 }
            r0.add(r3)     // Catch:{ SQLiteException -> 0x0085 }
        L_0x007c:
            boolean r13 = r11.moveToNext()     // Catch:{ SQLiteException -> 0x0085 }
            if (r13 != 0) goto L_0x0083
            goto L_0x009c
        L_0x0083:
            r13 = r4
            goto L_0x003f
        L_0x0085:
            r0 = move-exception
            goto L_0x008a
        L_0x0087:
            r0 = move-exception
            r4 = r13
            r13 = r0
        L_0x008a:
            B2.Z r13 = r1.f1414w     // Catch:{ all -> 0x0070 }
            B2.C0088z0.l(r13)     // Catch:{ all -> 0x0070 }
            B2.X r13 = r13.f910x     // Catch:{ all -> 0x0070 }
            java.lang.String r1 = "Error querying user properties. appId"
            B2.Y r2 = B2.Z.z(r4)     // Catch:{ all -> 0x0070 }
            r13.h(r2, r0, r1)     // Catch:{ all -> 0x0070 }
            java.util.List r0 = java.util.Collections.EMPTY_LIST     // Catch:{ all -> 0x0070 }
        L_0x009c:
            if (r11 == 0) goto L_0x00a1
            r11.close()
        L_0x00a1:
            return r0
        L_0x00a2:
            if (r11 == 0) goto L_0x00a7
            r11.close()
        L_0x00a7:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0055o.o0(java.lang.String):java.util.List");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        B2.C0088z0.l(r8);
        r8.f910x.g("Read more than the max allowed user properties, ignoring excess", 1000);
        r3 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00c1, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00c3, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00ea, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00eb, code lost:
        r17 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0106, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0107, code lost:
        r13 = r4;
        r5 = r17;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x010d, code lost:
        r13 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0134, code lost:
        r13.close();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00c1 A[Catch:{ SQLiteException -> 0x00c3, all -> 0x00c1 }, ExcHandler: all (th java.lang.Throwable), Splitter:B:14:0x009d] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x012d  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0134  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List p0(java.lang.String r23, java.lang.String r24, java.lang.String r25) {
        /*
            r22 = this;
            r1 = r22
            r0 = r25
            java.lang.Object r2 = r1.f768s
            B2.z0 r2 = (B2.C0088z0) r2
            i2.y.e(r23)
            r1.r()
            r1.s()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.String r12 = "1001"
            java.lang.String r4 = "*"
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            r14 = 3
            r5.<init>(r14)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            r15 = r23
            r5.add(r15)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            java.lang.String r7 = "app_id=?"
            r6.<init>(r7)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            boolean r7 = android.text.TextUtils.isEmpty(r24)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            if (r7 != 0) goto L_0x0043
            r7 = r24
            r5.add(r7)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            java.lang.String r8 = " and origin=?"
            r6.append(r8)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            goto L_0x0045
        L_0x003d:
            r0 = move-exception
            goto L_0x0113
        L_0x0040:
            r0 = move-exception
            goto L_0x0115
        L_0x0043:
            r7 = r24
        L_0x0045:
            boolean r8 = android.text.TextUtils.isEmpty(r0)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            r9 = 1
            if (r8 != 0) goto L_0x006c
            java.lang.String r8 = java.lang.String.valueOf(r0)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            int r8 = r8.length()     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            int r8 = r8 + r9
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            r10.<init>(r8)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            r10.append(r0)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            r10.append(r4)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            java.lang.String r4 = r10.toString()     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            r5.add(r4)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            java.lang.String r4 = " and name glob ?"
            r6.append(r4)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
        L_0x006c:
            int r4 = r5.size()     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            java.lang.String[] r4 = new java.lang.String[r4]     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            java.lang.Object[] r4 = r5.toArray(r4)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            r8 = r4
            java.lang.String[] r8 = (java.lang.String[]) r8     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            android.database.sqlite.SQLiteDatabase r4 = r1.i0()     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            java.lang.String r5 = "user_attributes"
            java.lang.String r10 = "name"
            java.lang.String r11 = "set_timestamp"
            java.lang.String r9 = "value"
            java.lang.String r13 = "origin"
            java.lang.String[] r9 = new java.lang.String[]{r10, r11, r9, r13}     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            java.lang.String r6 = r6.toString()     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            java.lang.String r11 = "rowid"
            r2.getClass()     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            r7 = r6
            r6 = r9
            r9 = 0
            r10 = 0
            r13 = 1
            android.database.Cursor r4 = r4.query(r5, r6, r7, r8, r9, r10, r11, r12)     // Catch:{ SQLiteException -> 0x0040, all -> 0x003d }
            boolean r5 = r4.moveToFirst()     // Catch:{ SQLiteException -> 0x010f, all -> 0x00c1 }
            if (r5 != 0) goto L_0x00a5
            goto L_0x012b
        L_0x00a5:
            r5 = r24
        L_0x00a7:
            int r6 = r3.size()     // Catch:{ SQLiteException -> 0x00c3, all -> 0x00c1 }
            r7 = 1000(0x3e8, float:1.401E-42)
            B2.Z r8 = r2.f1414w
            if (r6 < r7) goto L_0x00c5
            B2.C0088z0.l(r8)     // Catch:{ SQLiteException -> 0x00c3, all -> 0x00c1 }
            B2.X r0 = r8.f910x     // Catch:{ SQLiteException -> 0x00c3, all -> 0x00c1 }
            java.lang.String r6 = "Read more than the max allowed user properties, ignoring excess"
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ SQLiteException -> 0x00c3, all -> 0x00c1 }
            r0.g(r6, r7)     // Catch:{ SQLiteException -> 0x00c3, all -> 0x00c1 }
            goto L_0x012b
        L_0x00c1:
            r0 = move-exception
            goto L_0x010d
        L_0x00c3:
            r0 = move-exception
            goto L_0x010b
        L_0x00c5:
            r6 = 0
            java.lang.String r18 = r4.getString(r6)     // Catch:{ SQLiteException -> 0x00c3, all -> 0x00c1 }
            long r19 = r4.getLong(r13)     // Catch:{ SQLiteException -> 0x00c3, all -> 0x00c1 }
            r6 = 2
            java.lang.Object r21 = r1.E(r4, r6)     // Catch:{ SQLiteException -> 0x00c3, all -> 0x00c1 }
            java.lang.String r5 = r4.getString(r14)     // Catch:{ SQLiteException -> 0x00c3, all -> 0x00c1 }
            if (r21 != 0) goto L_0x00ee
            B2.C0088z0.l(r8)     // Catch:{ SQLiteException -> 0x00ea, all -> 0x00c1 }
            B2.X r6 = r8.f910x     // Catch:{ SQLiteException -> 0x00ea, all -> 0x00c1 }
            java.lang.String r7 = "(2)Read invalid user property value, ignoring it"
            B2.Y r8 = B2.Z.z(r15)     // Catch:{ SQLiteException -> 0x00ea, all -> 0x00c1 }
            r6.i(r7, r8, r5, r0)     // Catch:{ SQLiteException -> 0x00ea, all -> 0x00c1 }
            r17 = r5
            goto L_0x00fa
        L_0x00ea:
            r0 = move-exception
            r17 = r5
            goto L_0x0107
        L_0x00ee:
            B2.d2 r15 = new B2.d2     // Catch:{ SQLiteException -> 0x00ea, all -> 0x00c1 }
            r16 = r23
            r17 = r5
            r15.<init>(r16, r17, r18, r19, r21)     // Catch:{ SQLiteException -> 0x0106, all -> 0x00c1 }
            r3.add(r15)     // Catch:{ SQLiteException -> 0x0106, all -> 0x00c1 }
        L_0x00fa:
            boolean r5 = r4.moveToNext()     // Catch:{ SQLiteException -> 0x0106, all -> 0x00c1 }
            if (r5 != 0) goto L_0x0101
            goto L_0x012b
        L_0x0101:
            r15 = r23
            r5 = r17
            goto L_0x00a7
        L_0x0106:
            r0 = move-exception
        L_0x0107:
            r13 = r4
            r5 = r17
            goto L_0x0118
        L_0x010b:
            r13 = r4
            goto L_0x0118
        L_0x010d:
            r13 = r4
            goto L_0x0132
        L_0x010f:
            r0 = move-exception
            r5 = r24
            goto L_0x010b
        L_0x0113:
            r13 = 0
            goto L_0x0132
        L_0x0115:
            r5 = r24
            r13 = 0
        L_0x0118:
            B2.Z r2 = r2.f1414w     // Catch:{ all -> 0x0131 }
            B2.C0088z0.l(r2)     // Catch:{ all -> 0x0131 }
            B2.X r2 = r2.f910x     // Catch:{ all -> 0x0131 }
            java.lang.String r3 = "(2)Error querying user properties"
            B2.Y r4 = B2.Z.z(r23)     // Catch:{ all -> 0x0131 }
            r2.i(r3, r4, r5, r0)     // Catch:{ all -> 0x0131 }
            java.util.List r3 = java.util.Collections.EMPTY_LIST     // Catch:{ all -> 0x0131 }
            r4 = r13
        L_0x012b:
            if (r4 == 0) goto L_0x0130
            r4.close()
        L_0x0130:
            return r3
        L_0x0131:
            r0 = move-exception
        L_0x0132:
            if (r13 == 0) goto L_0x0137
            r13.close()
        L_0x0137:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0055o.p0(java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }

    public final boolean q0(C0028f fVar) {
        r();
        s();
        String str = fVar.f1030r;
        y.h(str);
        d2 n0 = n0(str, fVar.f1032t.f1007s);
        C0088z0 z0Var = (C0088z0) this.f768s;
        if (n0 == null) {
            long N6 = N("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            z0Var.getClass();
            if (N6 >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", fVar.f1031s);
        contentValues.put(Constants.NAME, fVar.f1032t.f1007s);
        Object b6 = fVar.f1032t.b();
        y.h(b6);
        e0(contentValues, b6);
        contentValues.put("active", Boolean.valueOf(fVar.f1034v));
        contentValues.put("trigger_event_name", fVar.f1035w);
        contentValues.put("trigger_timeout", Long.valueOf(fVar.f1037y));
        f2 f2Var = z0Var.f1417z;
        Z z3 = z0Var.f1414w;
        C0088z0.j(f2Var);
        contentValues.put("timed_out_event", f2.U(fVar.f1036x));
        contentValues.put("creation_timestamp", Long.valueOf(fVar.f1033u));
        C0088z0.j(z0Var.f1417z);
        contentValues.put("triggered_event", f2.U(fVar.f1038z));
        contentValues.put("triggered_timestamp", Long.valueOf(fVar.f1032t.f1008t));
        contentValues.put("time_to_live", Long.valueOf(fVar.f1028A));
        contentValues.put("expired_event", f2.U(fVar.f1029B));
        try {
            if (i0().insertWithOnConflict("conditional_properties", (String) null, contentValues, 5) != -1) {
                return true;
            }
            C0088z0.l(z3);
            z3.f910x.g("Failed to insert/update conditional user property (got -1)", Z.z(str));
            return true;
        } catch (SQLiteException e4) {
            C0088z0.l(z3);
            z3.f910x.h(Z.z(str), e4, "Error storing conditional user property");
            return true;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x0116  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x011c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final B2.C0028f r0(java.lang.String r27, java.lang.String r28) {
        /*
            r26 = this;
            r1 = r26
            java.lang.Object r0 = r1.f768s
            r8 = r0
            B2.z0 r8 = (B2.C0088z0) r8
            i2.y.e(r27)
            i2.y.e(r28)
            r1.r()
            r1.s()
            r9 = 0
            android.database.sqlite.SQLiteDatabase r10 = r1.i0()     // Catch:{ SQLiteException -> 0x00fa, all -> 0x00f8 }
            java.lang.String r11 = "conditional_properties"
            java.lang.String r12 = "origin"
            java.lang.String r13 = "value"
            java.lang.String r14 = "active"
            java.lang.String r15 = "trigger_event_name"
            java.lang.String r16 = "trigger_timeout"
            java.lang.String r17 = "timed_out_event"
            java.lang.String r18 = "creation_timestamp"
            java.lang.String r19 = "triggered_event"
            java.lang.String r20 = "triggered_timestamp"
            java.lang.String r21 = "time_to_live"
            java.lang.String r22 = "expired_event"
            java.lang.String[] r12 = new java.lang.String[]{r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22}     // Catch:{ SQLiteException -> 0x00fa, all -> 0x00f8 }
            java.lang.String r13 = "app_id=? and name=?"
            java.lang.String[] r14 = new java.lang.String[]{r27, r28}     // Catch:{ SQLiteException -> 0x00fa, all -> 0x00f8 }
            r17 = 0
            r15 = 0
            r16 = 0
            android.database.Cursor r10 = r10.query(r11, r12, r13, r14, r15, r16, r17)     // Catch:{ SQLiteException -> 0x00fa, all -> 0x00f8 }
            boolean r0 = r10.moveToFirst()     // Catch:{ SQLiteException -> 0x00f2 }
            if (r0 != 0) goto L_0x004b
            goto L_0x0114
        L_0x004b:
            r0 = 0
            java.lang.String r2 = r10.getString(r0)     // Catch:{ SQLiteException -> 0x00f2 }
            if (r2 != 0) goto L_0x0054
            java.lang.String r2 = ""
        L_0x0054:
            r13 = r2
            goto L_0x0059
        L_0x0056:
            r0 = move-exception
            goto L_0x00f6
        L_0x0059:
            r2 = 1
            java.lang.Object r5 = r1.E(r10, r2)     // Catch:{ SQLiteException -> 0x00f2 }
            r3 = 2
            int r3 = r10.getInt(r3)     // Catch:{ SQLiteException -> 0x00f2 }
            if (r3 == 0) goto L_0x0068
            r17 = r2
            goto L_0x006a
        L_0x0068:
            r17 = r0
        L_0x006a:
            r0 = 3
            java.lang.String r18 = r10.getString(r0)     // Catch:{ SQLiteException -> 0x00f2 }
            r0 = 4
            long r20 = r10.getLong(r0)     // Catch:{ SQLiteException -> 0x00f2 }
            B2.Z1 r0 = r1.f835t     // Catch:{ SQLiteException -> 0x00f2 }
            B2.d0 r0 = r0.f952x     // Catch:{ SQLiteException -> 0x00f2 }
            B2.Z1.S(r0)     // Catch:{ SQLiteException -> 0x00f2 }
            r2 = 5
            byte[] r2 = r10.getBlob(r2)     // Catch:{ SQLiteException -> 0x00f2 }
            android.os.Parcelable$Creator<B2.x> r3 = B2.C0081x.CREATOR     // Catch:{ SQLiteException -> 0x00f2 }
            android.os.Parcelable r2 = r0.W(r2, r3)     // Catch:{ SQLiteException -> 0x00f2 }
            r19 = r2
            B2.x r19 = (B2.C0081x) r19     // Catch:{ SQLiteException -> 0x00f2 }
            r2 = 6
            long r15 = r10.getLong(r2)     // Catch:{ SQLiteException -> 0x00f2 }
            B2.Z1.S(r0)     // Catch:{ SQLiteException -> 0x00f2 }
            r2 = 7
            byte[] r2 = r10.getBlob(r2)     // Catch:{ SQLiteException -> 0x00f2 }
            android.os.Parcelable r2 = r0.W(r2, r3)     // Catch:{ SQLiteException -> 0x00f2 }
            r22 = r2
            B2.x r22 = (B2.C0081x) r22     // Catch:{ SQLiteException -> 0x00f2 }
            r2 = 8
            long r6 = r10.getLong(r2)     // Catch:{ SQLiteException -> 0x00f2 }
            r2 = 9
            long r23 = r10.getLong(r2)     // Catch:{ SQLiteException -> 0x00f2 }
            B2.Z1.S(r0)     // Catch:{ SQLiteException -> 0x00f2 }
            r2 = 10
            byte[] r2 = r10.getBlob(r2)     // Catch:{ SQLiteException -> 0x00f2 }
            android.os.Parcelable r0 = r0.W(r2, r3)     // Catch:{ SQLiteException -> 0x00f2 }
            r25 = r0
            B2.x r25 = (B2.C0081x) r25     // Catch:{ SQLiteException -> 0x00f2 }
            B2.c2 r14 = new B2.c2     // Catch:{ SQLiteException -> 0x00f2 }
            r3 = r6
            r7 = r13
            r2 = r14
            r6 = r28
            r2.<init>(r3, r5, r6, r7)     // Catch:{ SQLiteException -> 0x00ec }
            r14 = r2
            r13 = r7
            B2.f r11 = new B2.f     // Catch:{ SQLiteException -> 0x00ec }
            r12 = r27
            r11.<init>(r12, r13, r14, r15, r17, r18, r19, r20, r22, r23, r25)     // Catch:{ SQLiteException -> 0x00ec }
            boolean r0 = r10.moveToNext()     // Catch:{ SQLiteException -> 0x00ec }
            if (r0 == 0) goto L_0x00ee
            B2.Z r0 = r8.f1414w     // Catch:{ SQLiteException -> 0x00ec }
            B2.C0088z0.l(r0)     // Catch:{ SQLiteException -> 0x00ec }
            B2.X r0 = r0.f910x     // Catch:{ SQLiteException -> 0x00ec }
            java.lang.String r2 = "Got multiple records for conditional property, expected one"
            B2.Y r3 = B2.Z.z(r27)     // Catch:{ SQLiteException -> 0x00ec }
            B2.T r4 = r8.f1391A     // Catch:{ SQLiteException -> 0x00ec }
            java.lang.String r4 = r4.c(r6)     // Catch:{ SQLiteException -> 0x00ec }
            r0.h(r3, r4, r2)     // Catch:{ SQLiteException -> 0x00ec }
            goto L_0x00ee
        L_0x00ec:
            r0 = move-exception
            goto L_0x00fe
        L_0x00ee:
            r10.close()
            return r11
        L_0x00f2:
            r0 = move-exception
            r6 = r28
            goto L_0x00fe
        L_0x00f6:
            r9 = r10
            goto L_0x011a
        L_0x00f8:
            r0 = move-exception
            goto L_0x011a
        L_0x00fa:
            r0 = move-exception
            r6 = r28
            r10 = r9
        L_0x00fe:
            B2.Z r2 = r8.f1414w     // Catch:{ all -> 0x0056 }
            B2.C0088z0.l(r2)     // Catch:{ all -> 0x0056 }
            B2.X r2 = r2.f910x     // Catch:{ all -> 0x0056 }
            java.lang.String r3 = "Error querying conditional property"
            B2.Y r4 = B2.Z.z(r27)     // Catch:{ all -> 0x0056 }
            B2.T r5 = r8.f1391A     // Catch:{ all -> 0x0056 }
            java.lang.String r5 = r5.c(r6)     // Catch:{ all -> 0x0056 }
            r2.i(r3, r4, r5, r0)     // Catch:{ all -> 0x0056 }
        L_0x0114:
            if (r10 == 0) goto L_0x0119
            r10.close()
        L_0x0119:
            return r9
        L_0x011a:
            if (r9 == 0) goto L_0x011f
            r9.close()
        L_0x011f:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0055o.r0(java.lang.String, java.lang.String):B2.f");
    }

    public final void s0(String str, String str2) {
        y.e(str);
        y.e(str2);
        r();
        s();
        try {
            i0().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e4) {
            C0088z0 z0Var = (C0088z0) this.f768s;
            Z z3 = z0Var.f1414w;
            C0088z0.l(z3);
            z3.f910x.i("Error deleting conditional property", Z.z(str), z0Var.f1391A.c(str2), e4);
        }
    }

    public final List t0(String str, String str2, String str3) {
        y.e(str);
        r();
        s();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb.append(" and name glob ?");
        }
        return u0(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public final List u0(String str, String[] strArr) {
        List list;
        boolean z3;
        C0088z0 z0Var = (C0088z0) this.f768s;
        r();
        s();
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            SQLiteDatabase i02 = i0();
            String[] strArr2 = {"app_id", "origin", Constants.NAME, "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"};
            z0Var.getClass();
            cursor = i02.query("conditional_properties", strArr2, str, strArr, (String) null, (String) null, "rowid", "1001");
            list = arrayList;
            if (cursor.moveToFirst()) {
                while (true) {
                    if (arrayList.size() < 1000) {
                        String string = cursor.getString(0);
                        String string2 = cursor.getString(1);
                        String string3 = cursor.getString(2);
                        Object E6 = E(cursor, 3);
                        if (cursor.getInt(4) != 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        String string4 = cursor.getString(5);
                        long j = cursor.getLong(6);
                        C0023d0 d0Var = this.f835t.f952x;
                        Z1.S(d0Var);
                        byte[] blob = cursor.getBlob(7);
                        Parcelable.Creator<C0081x> creator = C0081x.CREATOR;
                        long j5 = cursor.getLong(8);
                        Z1.S(d0Var);
                        long j6 = cursor.getLong(10);
                        long j7 = cursor.getLong(11);
                        Z1.S(d0Var);
                        String str2 = string2;
                        arrayList.add(new C0028f(string, str2, new c2(j6, E6, string3, str2), j5, z3, string4, (C0081x) d0Var.W(blob, creator), j, (C0081x) d0Var.W(cursor.getBlob(9), creator), j7, (C0081x) d0Var.W(cursor.getBlob(12), creator)));
                        if (!cursor.moveToNext()) {
                            list = arrayList;
                            break;
                        }
                    } else {
                        Z z6 = z0Var.f1414w;
                        C0088z0.l(z6);
                        z6.f910x.g("Read more than the max allowed conditional properties, ignoring extra", 1000);
                        list = arrayList;
                        break;
                    }
                }
            }
        } catch (SQLiteException e4) {
            Z z7 = z0Var.f1414w;
            C0088z0.l(z7);
            z7.f910x.g("Error querying conditional user property value", e4);
            list = Collections.EMPTY_LIST;
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        if (cursor != null) {
            cursor.close();
        }
        return list;
    }

    public final long v(String str, C2080m1 m1Var, String str2, Map map, C0054n1 n1Var, Long l5) {
        int delete;
        Long l6 = l5;
        r();
        s();
        y.h(m1Var);
        y.e(str);
        r();
        s();
        boolean c02 = c0();
        C0088z0 z0Var = (C0088z0) this.f768s;
        if (c02) {
            Z1 z12 = this.f835t;
            long a6 = z12.f954z.f623x.a();
            z0Var.f1392B.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(elapsedRealtime - a6) > ((Long) H.f669M.a((Object) null)).longValue()) {
                z12.f954z.f623x.b(elapsedRealtime);
                r();
                s();
                boolean c03 = c0();
                Z z3 = z0Var.f1414w;
                if (c03 && (delete = i0().delete("upload_queue", V(), new String[0])) > 0) {
                    C0088z0.l(z3);
                    z3.f906F.g("Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted", Integer.valueOf(delete));
                }
                y.e(str);
                r();
                s();
                try {
                    int z6 = z0Var.f1412u.z(str, H.f647A);
                    if (z6 > 0) {
                        i0().delete("upload_queue", "rowid in (SELECT rowid FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?)", new String[]{str, String.valueOf(z6)});
                    }
                } catch (SQLiteException e4) {
                    C0088z0.l(z3);
                    z3.f910x.h(Z.z(str), e4, "Error deleting over the limit queued batches. appId");
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str4).length());
            sb.append(str3);
            sb.append("=");
            sb.append(str4);
            arrayList.add(sb.toString());
        }
        byte[] a7 = m1Var.a();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("measurement_batch", a7);
        contentValues.put("upload_uri", str2);
        StringBuilder sb2 = new StringBuilder();
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            while (true) {
                sb2.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb2.append("\r\n");
            }
        }
        contentValues.put("upload_headers", sb2.toString());
        contentValues.put("upload_type", Integer.valueOf(n1Var.f1250r));
        C2399a aVar = z0Var.f1392B;
        Z z7 = z0Var.f1414w;
        aVar.getClass();
        contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("retry_count", 0);
        if (l6 != null) {
            contentValues.put("associated_row_id", l6);
        }
        try {
            long insert = i0().insert("upload_queue", (String) null, contentValues);
            if (insert != -1) {
                return insert;
            }
            C0088z0.l(z7);
            z7.f910x.g("Failed to insert MeasurementBatch (got -1) to upload_queue. appId", str);
            return -1;
        } catch (SQLiteException e6) {
            SQLiteException sQLiteException = e6;
            C0088z0.l(z7);
            z7.f910x.h(str, sQLiteException, "Error storing MeasurementBatch to upload_queue. appId");
            return -1;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:123:0x03e7  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x03ed  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final B2.C0029f0 v0(java.lang.String r53) {
        /*
            r52 = this;
            r1 = r52
            r2 = r53
            java.lang.Object r0 = r1.f768s
            r3 = r0
            B2.z0 r3 = (B2.C0088z0) r3
            i2.y.e(r2)
            r1.r()
            r1.s()
            r4 = 0
            android.database.sqlite.SQLiteDatabase r5 = r1.i0()     // Catch:{ SQLiteException -> 0x03d3, all -> 0x03d1 }
            java.lang.String r6 = "apps"
            java.lang.String r7 = "app_instance_id"
            java.lang.String r8 = "gmp_app_id"
            java.lang.String r9 = "resettable_device_id_hash"
            java.lang.String r10 = "last_bundle_index"
            java.lang.String r11 = "last_bundle_start_timestamp"
            java.lang.String r12 = "last_bundle_end_timestamp"
            java.lang.String r13 = "app_version"
            java.lang.String r14 = "app_store"
            java.lang.String r15 = "gmp_version"
            java.lang.String r16 = "dev_cert_hash"
            java.lang.String r17 = "measurement_enabled"
            java.lang.String r18 = "day"
            java.lang.String r19 = "daily_public_events_count"
            java.lang.String r20 = "daily_events_count"
            java.lang.String r21 = "daily_conversions_count"
            java.lang.String r22 = "config_fetched_time"
            java.lang.String r23 = "failed_config_fetch_time"
            java.lang.String r24 = "app_version_int"
            java.lang.String r25 = "firebase_instance_id"
            java.lang.String r26 = "daily_error_events_count"
            java.lang.String r27 = "daily_realtime_events_count"
            java.lang.String r28 = "health_monitor_sample"
            java.lang.String r29 = "android_id"
            java.lang.String r30 = "adid_reporting_enabled"
            java.lang.String r31 = "admob_app_id"
            java.lang.String r32 = "dynamite_version"
            java.lang.String r33 = "safelisted_events"
            java.lang.String r34 = "ga_app_id"
            java.lang.String r35 = "session_stitching_token"
            java.lang.String r36 = "sgtm_upload_enabled"
            java.lang.String r37 = "target_os_version"
            java.lang.String r38 = "session_stitching_token_hash"
            java.lang.String r39 = "ad_services_version"
            java.lang.String r40 = "unmatched_first_open_without_ad_id"
            java.lang.String r41 = "npa_metadata_value"
            java.lang.String r42 = "attribution_eligibility_status"
            java.lang.String r43 = "sgtm_preview_key"
            java.lang.String r44 = "dma_consent_state"
            java.lang.String r45 = "daily_realtime_dcu_count"
            java.lang.String r46 = "bundle_delivery_index"
            java.lang.String r47 = "serialized_npa_metadata"
            java.lang.String r48 = "unmatched_pfo"
            java.lang.String r49 = "unmatched_uwa"
            java.lang.String r50 = "ad_campaign_info"
            java.lang.String r51 = "client_upload_eligibility"
            java.lang.String[] r7 = new java.lang.String[]{r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51}     // Catch:{ SQLiteException -> 0x03d3, all -> 0x03d1 }
            java.lang.String r8 = "app_id=?"
            java.lang.String[] r9 = new java.lang.String[]{r2}     // Catch:{ SQLiteException -> 0x03d3, all -> 0x03d1 }
            r12 = 0
            r10 = 0
            r11 = 0
            android.database.Cursor r5 = r5.query(r6, r7, r8, r9, r10, r11, r12)     // Catch:{ SQLiteException -> 0x03d3, all -> 0x03d1 }
            boolean r0 = r5.moveToFirst()     // Catch:{ SQLiteException -> 0x0201 }
            if (r0 != 0) goto L_0x008c
            goto L_0x03e5
        L_0x008c:
            B2.f0 r0 = new B2.f0     // Catch:{ SQLiteException -> 0x0201 }
            B2.Z1 r6 = r1.f835t     // Catch:{ SQLiteException -> 0x0201 }
            B2.z0 r7 = r6.f924C     // Catch:{ SQLiteException -> 0x0201 }
            r0.<init>(r7, r2)     // Catch:{ SQLiteException -> 0x0201 }
            B2.z0 r7 = r0.f1056a     // Catch:{ SQLiteException -> 0x0201 }
            B2.P0 r8 = r6.b(r2)     // Catch:{ SQLiteException -> 0x0201 }
            B2.O0 r9 = B2.O0.ANALYTICS_STORAGE     // Catch:{ SQLiteException -> 0x0201 }
            boolean r8 = r8.i(r9)     // Catch:{ SQLiteException -> 0x0201 }
            r10 = 0
            if (r8 == 0) goto L_0x00af
            java.lang.String r8 = r5.getString(r10)     // Catch:{ SQLiteException -> 0x0201 }
            r0.F(r8)     // Catch:{ SQLiteException -> 0x0201 }
            goto L_0x00af
        L_0x00ac:
            r0 = move-exception
            goto L_0x03cf
        L_0x00af:
            r8 = 1
            java.lang.String r11 = r5.getString(r8)     // Catch:{ SQLiteException -> 0x0201 }
            r0.H(r11)     // Catch:{ SQLiteException -> 0x0201 }
            B2.P0 r11 = r6.b(r2)     // Catch:{ SQLiteException -> 0x0201 }
            B2.O0 r12 = B2.O0.AD_STORAGE     // Catch:{ SQLiteException -> 0x0201 }
            boolean r11 = r11.i(r12)     // Catch:{ SQLiteException -> 0x0201 }
            if (r11 == 0) goto L_0x00cb
            r11 = 2
            java.lang.String r11 = r5.getString(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r0.I(r11)     // Catch:{ SQLiteException -> 0x0201 }
        L_0x00cb:
            r11 = 3
            long r11 = r5.getLong(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r0.e(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r11 = 4
            long r11 = r5.getLong(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r0.L(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r11 = 5
            long r11 = r5.getLong(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r0.M(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r11 = 6
            java.lang.String r11 = r5.getString(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r0.O(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r11 = 7
            java.lang.String r11 = r5.getString(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r0.R(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r11 = 8
            long r11 = r5.getLong(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r0.S(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r11 = 9
            long r11 = r5.getLong(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r0.a(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r11 = 10
            boolean r12 = r5.isNull(r11)     // Catch:{ SQLiteException -> 0x0201 }
            if (r12 != 0) goto L_0x0113
            int r11 = r5.getInt(r11)     // Catch:{ SQLiteException -> 0x0201 }
            if (r11 == 0) goto L_0x0115
        L_0x0113:
            r11 = r8
            goto L_0x0116
        L_0x0115:
            r11 = r10
        L_0x0116:
            r0.d(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r11 = 11
            long r11 = r5.getLong(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r0.i(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r11 = 12
            long r11 = r5.getLong(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r0.j(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r11 = 13
            long r11 = r5.getLong(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r0.k(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r11 = 14
            long r11 = r5.getLong(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r0.l(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r11 = 15
            long r11 = r5.getLong(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r0.f(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r11 = 16
            long r11 = r5.getLong(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r0.g(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r11 = 17
            boolean r12 = r5.isNull(r11)     // Catch:{ SQLiteException -> 0x0201 }
            if (r12 == 0) goto L_0x015b
            r11 = -2147483648(0xffffffff80000000, double:NaN)
            goto L_0x0160
        L_0x015b:
            int r11 = r5.getInt(r11)     // Catch:{ SQLiteException -> 0x0201 }
            long r11 = (long) r11     // Catch:{ SQLiteException -> 0x0201 }
        L_0x0160:
            r0.Q(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r11 = 18
            java.lang.String r11 = r5.getString(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r0.K(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r11 = 19
            long r11 = r5.getLong(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r0.n(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r11 = 20
            long r11 = r5.getLong(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r0.m(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r11 = 21
            java.lang.String r11 = r5.getString(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r0.v(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r11 = 23
            boolean r12 = r5.isNull(r11)     // Catch:{ SQLiteException -> 0x0201 }
            if (r12 != 0) goto L_0x0195
            int r11 = r5.getInt(r11)     // Catch:{ SQLiteException -> 0x0201 }
            if (r11 == 0) goto L_0x0197
        L_0x0195:
            r11 = r8
            goto L_0x0198
        L_0x0197:
            r11 = r10
        L_0x0198:
            B2.v0 r12 = r7.f1415x     // Catch:{ SQLiteException -> 0x0201 }
            B2.C0088z0.l(r12)     // Catch:{ SQLiteException -> 0x0201 }
            r12.r()     // Catch:{ SQLiteException -> 0x0201 }
            boolean r12 = r0.f1053Q     // Catch:{ SQLiteException -> 0x0201 }
            boolean r13 = r0.f1070p     // Catch:{ SQLiteException -> 0x0201 }
            if (r13 == r11) goto L_0x01a8
            r13 = r8
            goto L_0x01a9
        L_0x01a8:
            r13 = r10
        L_0x01a9:
            r12 = r12 | r13
            r0.f1053Q = r12     // Catch:{ SQLiteException -> 0x0201 }
            r0.f1070p = r11     // Catch:{ SQLiteException -> 0x0201 }
            r11 = 25
            boolean r12 = r5.isNull(r11)     // Catch:{ SQLiteException -> 0x0201 }
            if (r12 == 0) goto L_0x01b9
            r11 = 0
            goto L_0x01bd
        L_0x01b9:
            long r11 = r5.getLong(r11)     // Catch:{ SQLiteException -> 0x0201 }
        L_0x01bd:
            r0.c(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r11 = 26
            boolean r12 = r5.isNull(r11)     // Catch:{ SQLiteException -> 0x0201 }
            if (r12 != 0) goto L_0x01da
            java.lang.String r11 = r5.getString(r11)     // Catch:{ SQLiteException -> 0x0201 }
            java.lang.String r12 = ","
            r13 = -1
            java.lang.String[] r11 = r11.split(r12, r13)     // Catch:{ SQLiteException -> 0x0201 }
            java.util.List r11 = java.util.Arrays.asList(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r0.x(r11)     // Catch:{ SQLiteException -> 0x0201 }
        L_0x01da:
            B2.P0 r6 = r6.b(r2)     // Catch:{ SQLiteException -> 0x0201 }
            boolean r6 = r6.i(r9)     // Catch:{ SQLiteException -> 0x0201 }
            if (r6 == 0) goto L_0x0204
            r6 = 28
            java.lang.String r6 = r5.getString(r6)     // Catch:{ SQLiteException -> 0x0201 }
            B2.v0 r9 = r7.f1415x     // Catch:{ SQLiteException -> 0x0201 }
            B2.C0088z0.l(r9)     // Catch:{ SQLiteException -> 0x0201 }
            r9.r()     // Catch:{ SQLiteException -> 0x0201 }
            boolean r9 = r0.f1053Q     // Catch:{ SQLiteException -> 0x0201 }
            java.lang.String r11 = r0.f1074t     // Catch:{ SQLiteException -> 0x0201 }
            boolean r11 = java.util.Objects.equals(r11, r6)     // Catch:{ SQLiteException -> 0x0201 }
            r11 = r11 ^ r8
            r9 = r9 | r11
            r0.f1053Q = r9     // Catch:{ SQLiteException -> 0x0201 }
            r0.f1074t = r6     // Catch:{ SQLiteException -> 0x0201 }
            goto L_0x0204
        L_0x0201:
            r0 = move-exception
            goto L_0x03d5
        L_0x0204:
            r6 = 29
            boolean r9 = r5.isNull(r6)     // Catch:{ SQLiteException -> 0x0201 }
            if (r9 != 0) goto L_0x0214
            int r6 = r5.getInt(r6)     // Catch:{ SQLiteException -> 0x0201 }
            if (r6 == 0) goto L_0x0214
            r6 = r8
            goto L_0x0215
        L_0x0214:
            r6 = r10
        L_0x0215:
            B2.v0 r9 = r7.f1415x     // Catch:{ SQLiteException -> 0x0201 }
            B2.C0088z0.l(r9)     // Catch:{ SQLiteException -> 0x0201 }
            r9.r()     // Catch:{ SQLiteException -> 0x0201 }
            boolean r9 = r0.f1053Q     // Catch:{ SQLiteException -> 0x0201 }
            boolean r11 = r0.f1075u     // Catch:{ SQLiteException -> 0x0201 }
            if (r11 == r6) goto L_0x0225
            r11 = r8
            goto L_0x0226
        L_0x0225:
            r11 = r10
        L_0x0226:
            r9 = r9 | r11
            r0.f1053Q = r9     // Catch:{ SQLiteException -> 0x0201 }
            r0.f1075u = r6     // Catch:{ SQLiteException -> 0x0201 }
            r6 = 39
            long r11 = r5.getLong(r6)     // Catch:{ SQLiteException -> 0x0201 }
            r0.r(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r6 = 36
            java.lang.String r6 = r5.getString(r6)     // Catch:{ SQLiteException -> 0x0201 }
            B2.v0 r9 = r7.f1415x     // Catch:{ SQLiteException -> 0x0201 }
            B2.C0088z0.l(r9)     // Catch:{ SQLiteException -> 0x0201 }
            r9.r()     // Catch:{ SQLiteException -> 0x0201 }
            boolean r9 = r0.f1053Q     // Catch:{ SQLiteException -> 0x0201 }
            java.lang.String r11 = r0.f1041C     // Catch:{ SQLiteException -> 0x0201 }
            if (r11 == r6) goto L_0x024a
            r11 = r8
            goto L_0x024b
        L_0x024a:
            r11 = r10
        L_0x024b:
            r9 = r9 | r11
            r0.f1053Q = r9     // Catch:{ SQLiteException -> 0x0201 }
            r0.f1041C = r6     // Catch:{ SQLiteException -> 0x0201 }
            r6 = 30
            long r11 = r5.getLong(r6)     // Catch:{ SQLiteException -> 0x0201 }
            r0.z(r11)     // Catch:{ SQLiteException -> 0x0201 }
            r6 = 31
            long r11 = r5.getLong(r6)     // Catch:{ SQLiteException -> 0x0201 }
            r0.A(r11)     // Catch:{ SQLiteException -> 0x0201 }
            com.google.android.gms.internal.measurement.O3.a()     // Catch:{ SQLiteException -> 0x0201 }
            B2.h r6 = r3.f1412u     // Catch:{ SQLiteException -> 0x0201 }
            B2.G r9 = B2.H.f675P0     // Catch:{ SQLiteException -> 0x0201 }
            boolean r6 = r6.B(r2, r9)     // Catch:{ SQLiteException -> 0x0201 }
            if (r6 == 0) goto L_0x0294
            r6 = 32
            int r6 = r5.getInt(r6)     // Catch:{ SQLiteException -> 0x0201 }
            B2.v0 r9 = r7.f1415x     // Catch:{ SQLiteException -> 0x0201 }
            B2.C0088z0.l(r9)     // Catch:{ SQLiteException -> 0x0201 }
            r9.r()     // Catch:{ SQLiteException -> 0x0201 }
            boolean r9 = r0.f1053Q     // Catch:{ SQLiteException -> 0x0201 }
            int r11 = r0.f1078x     // Catch:{ SQLiteException -> 0x0201 }
            if (r11 == r6) goto L_0x0285
            r11 = r8
            goto L_0x0286
        L_0x0285:
            r11 = r10
        L_0x0286:
            r9 = r9 | r11
            r0.f1053Q = r9     // Catch:{ SQLiteException -> 0x0201 }
            r0.f1078x = r6     // Catch:{ SQLiteException -> 0x0201 }
            r6 = 35
            long r11 = r5.getLong(r6)     // Catch:{ SQLiteException -> 0x0201 }
            r0.B(r11)     // Catch:{ SQLiteException -> 0x0201 }
        L_0x0294:
            r6 = 33
            boolean r9 = r5.isNull(r6)     // Catch:{ SQLiteException -> 0x0201 }
            if (r9 != 0) goto L_0x02a4
            int r6 = r5.getInt(r6)     // Catch:{ SQLiteException -> 0x0201 }
            if (r6 == 0) goto L_0x02a4
            r6 = r8
            goto L_0x02a5
        L_0x02a4:
            r6 = r10
        L_0x02a5:
            B2.v0 r9 = r7.f1415x     // Catch:{ SQLiteException -> 0x0201 }
            B2.C0088z0.l(r9)     // Catch:{ SQLiteException -> 0x0201 }
            r9.r()     // Catch:{ SQLiteException -> 0x0201 }
            boolean r9 = r0.f1053Q     // Catch:{ SQLiteException -> 0x0201 }
            boolean r11 = r0.f1079y     // Catch:{ SQLiteException -> 0x0201 }
            if (r11 == r6) goto L_0x02b5
            r11 = r8
            goto L_0x02b6
        L_0x02b5:
            r11 = r10
        L_0x02b6:
            r9 = r9 | r11
            r0.f1053Q = r9     // Catch:{ SQLiteException -> 0x0201 }
            r0.f1079y = r6     // Catch:{ SQLiteException -> 0x0201 }
            r6 = 34
            boolean r9 = r5.isNull(r6)     // Catch:{ SQLiteException -> 0x0201 }
            if (r9 == 0) goto L_0x02c5
            r6 = r4
            goto L_0x02d2
        L_0x02c5:
            int r6 = r5.getInt(r6)     // Catch:{ SQLiteException -> 0x0201 }
            if (r6 == 0) goto L_0x02cd
            r6 = r8
            goto L_0x02ce
        L_0x02cd:
            r6 = r10
        L_0x02ce:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)     // Catch:{ SQLiteException -> 0x0201 }
        L_0x02d2:
            B2.v0 r9 = r7.f1415x     // Catch:{ SQLiteException -> 0x0201 }
            B2.C0088z0.l(r9)     // Catch:{ SQLiteException -> 0x0201 }
            r9.r()     // Catch:{ SQLiteException -> 0x0201 }
            boolean r9 = r0.f1053Q     // Catch:{ SQLiteException -> 0x0201 }
            java.lang.Boolean r11 = r0.f1071q     // Catch:{ SQLiteException -> 0x0201 }
            boolean r11 = java.util.Objects.equals(r11, r6)     // Catch:{ SQLiteException -> 0x0201 }
            r11 = r11 ^ r8
            r9 = r9 | r11
            r0.f1053Q = r9     // Catch:{ SQLiteException -> 0x0201 }
            r0.f1071q = r6     // Catch:{ SQLiteException -> 0x0201 }
            r6 = 37
            int r6 = r5.getInt(r6)     // Catch:{ SQLiteException -> 0x0201 }
            r0.p(r6)     // Catch:{ SQLiteException -> 0x0201 }
            r6 = 38
            int r6 = r5.getInt(r6)     // Catch:{ SQLiteException -> 0x0201 }
            r0.q(r6)     // Catch:{ SQLiteException -> 0x0201 }
            r6 = 40
            boolean r9 = r5.isNull(r6)     // Catch:{ SQLiteException -> 0x0201 }
            if (r9 == 0) goto L_0x0305
            java.lang.String r6 = ""
            goto L_0x030c
        L_0x0305:
            java.lang.String r6 = r5.getString(r6)     // Catch:{ SQLiteException -> 0x0201 }
            i2.y.h(r6)     // Catch:{ SQLiteException -> 0x0201 }
        L_0x030c:
            B2.v0 r9 = r7.f1415x     // Catch:{ SQLiteException -> 0x0201 }
            B2.C0088z0.l(r9)     // Catch:{ SQLiteException -> 0x0201 }
            r9.r()     // Catch:{ SQLiteException -> 0x0201 }
            boolean r9 = r0.f1053Q     // Catch:{ SQLiteException -> 0x0201 }
            java.lang.String r11 = r0.f1044G     // Catch:{ SQLiteException -> 0x0201 }
            if (r11 == r6) goto L_0x031c
            r11 = r8
            goto L_0x031d
        L_0x031c:
            r11 = r10
        L_0x031d:
            r9 = r9 | r11
            r0.f1053Q = r9     // Catch:{ SQLiteException -> 0x0201 }
            r0.f1044G = r6     // Catch:{ SQLiteException -> 0x0201 }
            r6 = 41
            boolean r9 = r5.isNull(r6)     // Catch:{ SQLiteException -> 0x0201 }
            if (r9 != 0) goto L_0x0348
            long r11 = r5.getLong(r6)     // Catch:{ SQLiteException -> 0x0201 }
            java.lang.Long r6 = java.lang.Long.valueOf(r11)     // Catch:{ SQLiteException -> 0x0201 }
            B2.v0 r9 = r7.f1415x     // Catch:{ SQLiteException -> 0x0201 }
            B2.C0088z0.l(r9)     // Catch:{ SQLiteException -> 0x0201 }
            r9.r()     // Catch:{ SQLiteException -> 0x0201 }
            boolean r9 = r0.f1053Q     // Catch:{ SQLiteException -> 0x0201 }
            java.lang.Long r11 = r0.f1080z     // Catch:{ SQLiteException -> 0x0201 }
            boolean r11 = java.util.Objects.equals(r11, r6)     // Catch:{ SQLiteException -> 0x0201 }
            r11 = r11 ^ r8
            r9 = r9 | r11
            r0.f1053Q = r9     // Catch:{ SQLiteException -> 0x0201 }
            r0.f1080z = r6     // Catch:{ SQLiteException -> 0x0201 }
        L_0x0348:
            r6 = 42
            boolean r9 = r5.isNull(r6)     // Catch:{ SQLiteException -> 0x0201 }
            if (r9 != 0) goto L_0x036e
            long r11 = r5.getLong(r6)     // Catch:{ SQLiteException -> 0x0201 }
            java.lang.Long r6 = java.lang.Long.valueOf(r11)     // Catch:{ SQLiteException -> 0x0201 }
            B2.v0 r9 = r7.f1415x     // Catch:{ SQLiteException -> 0x0201 }
            B2.C0088z0.l(r9)     // Catch:{ SQLiteException -> 0x0201 }
            r9.r()     // Catch:{ SQLiteException -> 0x0201 }
            boolean r9 = r0.f1053Q     // Catch:{ SQLiteException -> 0x0201 }
            java.lang.Long r11 = r0.f1039A     // Catch:{ SQLiteException -> 0x0201 }
            boolean r11 = java.util.Objects.equals(r11, r6)     // Catch:{ SQLiteException -> 0x0201 }
            r11 = r11 ^ r8
            r9 = r9 | r11
            r0.f1053Q = r9     // Catch:{ SQLiteException -> 0x0201 }
            r0.f1039A = r6     // Catch:{ SQLiteException -> 0x0201 }
        L_0x036e:
            r6 = 43
            byte[] r6 = r5.getBlob(r6)     // Catch:{ SQLiteException -> 0x0201 }
            B2.v0 r9 = r7.f1415x     // Catch:{ SQLiteException -> 0x0201 }
            B2.C0088z0.l(r9)     // Catch:{ SQLiteException -> 0x0201 }
            r9.r()     // Catch:{ SQLiteException -> 0x0201 }
            boolean r9 = r0.f1053Q     // Catch:{ SQLiteException -> 0x0201 }
            byte[] r11 = r0.f1045H     // Catch:{ SQLiteException -> 0x0201 }
            if (r11 == r6) goto L_0x0384
            r11 = r8
            goto L_0x0385
        L_0x0384:
            r11 = r10
        L_0x0385:
            r9 = r9 | r11
            r0.f1053Q = r9     // Catch:{ SQLiteException -> 0x0201 }
            r0.f1045H = r6     // Catch:{ SQLiteException -> 0x0201 }
            r6 = 44
            boolean r9 = r5.isNull(r6)     // Catch:{ SQLiteException -> 0x0201 }
            if (r9 != 0) goto L_0x03ab
            int r6 = r5.getInt(r6)     // Catch:{ SQLiteException -> 0x0201 }
            B2.v0 r9 = r7.f1415x     // Catch:{ SQLiteException -> 0x0201 }
            B2.C0088z0.l(r9)     // Catch:{ SQLiteException -> 0x0201 }
            r9.r()     // Catch:{ SQLiteException -> 0x0201 }
            boolean r9 = r0.f1053Q     // Catch:{ SQLiteException -> 0x0201 }
            int r11 = r0.I     // Catch:{ SQLiteException -> 0x0201 }
            if (r11 == r6) goto L_0x03a5
            goto L_0x03a6
        L_0x03a5:
            r8 = r10
        L_0x03a6:
            r8 = r8 | r9
            r0.f1053Q = r8     // Catch:{ SQLiteException -> 0x0201 }
            r0.I = r6     // Catch:{ SQLiteException -> 0x0201 }
        L_0x03ab:
            B2.v0 r6 = r7.f1415x     // Catch:{ SQLiteException -> 0x0201 }
            B2.C0088z0.l(r6)     // Catch:{ SQLiteException -> 0x0201 }
            r6.r()     // Catch:{ SQLiteException -> 0x0201 }
            r0.f1053Q = r10     // Catch:{ SQLiteException -> 0x0201 }
            boolean r6 = r5.moveToNext()     // Catch:{ SQLiteException -> 0x0201 }
            if (r6 == 0) goto L_0x03cb
            B2.Z r6 = r3.f1414w     // Catch:{ SQLiteException -> 0x0201 }
            B2.C0088z0.l(r6)     // Catch:{ SQLiteException -> 0x0201 }
            B2.X r6 = r6.f910x     // Catch:{ SQLiteException -> 0x0201 }
            java.lang.String r7 = "Got multiple records for app, expected one. appId"
            B2.Y r8 = B2.Z.z(r2)     // Catch:{ SQLiteException -> 0x0201 }
            r6.g(r7, r8)     // Catch:{ SQLiteException -> 0x0201 }
        L_0x03cb:
            r5.close()
            return r0
        L_0x03cf:
            r4 = r5
            goto L_0x03eb
        L_0x03d1:
            r0 = move-exception
            goto L_0x03eb
        L_0x03d3:
            r0 = move-exception
            r5 = r4
        L_0x03d5:
            B2.Z r3 = r3.f1414w     // Catch:{ all -> 0x00ac }
            B2.C0088z0.l(r3)     // Catch:{ all -> 0x00ac }
            B2.X r3 = r3.f910x     // Catch:{ all -> 0x00ac }
            java.lang.String r6 = "Error querying app. appId"
            B2.Y r2 = B2.Z.z(r2)     // Catch:{ all -> 0x00ac }
            r3.h(r2, r0, r6)     // Catch:{ all -> 0x00ac }
        L_0x03e5:
            if (r5 == 0) goto L_0x03ea
            r5.close()
        L_0x03ea:
            return r4
        L_0x03eb:
            if (r4 == 0) goto L_0x03f0
            r4.close()
        L_0x03f0:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0055o.v0(java.lang.String):B2.f0");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v3, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v4, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: java.util.ArrayList} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00de  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List w(java.lang.String r19, B2.S1 r20, int r21) {
        /*
            r18 = this;
            i2.y.e(r19)
            r18.r()
            r18.s()
            java.lang.String r0 = " AND NOT "
            java.lang.String r1 = "app_id=?"
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r18.i0()     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            java.lang.String r4 = "upload_queue"
            java.lang.String r5 = "rowId"
            java.lang.String r6 = "app_id"
            java.lang.String r7 = "measurement_batch"
            java.lang.String r8 = "upload_uri"
            java.lang.String r9 = "upload_headers"
            java.lang.String r10 = "upload_type"
            java.lang.String r11 = "retry_count"
            java.lang.String r12 = "creation_timestamp"
            java.lang.String r13 = "associated_row_id"
            java.lang.String r14 = "last_upload_timestamp"
            java.lang.String[] r5 = new java.lang.String[]{r5, r6, r7, r8, r9, r10, r11, r12, r13, r14}     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r6 = r20
            java.util.ArrayList r6 = r6.f853r     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            java.lang.String r6 = W(r6)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            java.lang.String r7 = r18.V()     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            int r8 = r6.length()     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            int r8 = r8 + 17
            int r9 = r7.length()     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            int r8 = r8 + r9
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r9.<init>(r8)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r9.append(r1)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r9.append(r6)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r9.append(r0)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r9.append(r7)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            java.lang.String r6 = r9.toString()     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            java.lang.String[] r7 = new java.lang.String[]{r19}     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            java.lang.String r10 = "creation_timestamp ASC"
            if (r21 <= 0) goto L_0x0066
            java.lang.String r0 = java.lang.String.valueOf(r21)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r11 = r0
            goto L_0x0067
        L_0x0066:
            r11 = r2
        L_0x0067:
            r8 = 0
            r9 = 0
            android.database.Cursor r2 = r3.query(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r0.<init>()     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
        L_0x0072:
            boolean r1 = r2.moveToNext()     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            if (r1 == 0) goto L_0x00b9
            r1 = 0
            long r5 = r2.getLong(r1)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r1 = 2
            byte[] r7 = r2.getBlob(r1)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r1 = 3
            java.lang.String r8 = r2.getString(r1)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r1 = 4
            java.lang.String r9 = r2.getString(r1)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r1 = 5
            int r10 = r2.getInt(r1)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r1 = 6
            int r11 = r2.getInt(r1)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r1 = 7
            long r12 = r2.getLong(r1)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r1 = 8
            long r14 = r2.getLong(r1)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r1 = 9
            long r16 = r2.getLong(r1)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            r3 = r18
            r4 = r19
            B2.b2 r1 = r3.U(r4, r5, r7, r8, r9, r10, r11, r12, r14, r16)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            if (r1 == 0) goto L_0x0072
            r0.add(r1)     // Catch:{ SQLiteException -> 0x00b7, all -> 0x00b5 }
            goto L_0x0072
        L_0x00b5:
            r0 = move-exception
            goto L_0x00bc
        L_0x00b7:
            r0 = move-exception
            goto L_0x00bf
        L_0x00b9:
            r3 = r18
            goto L_0x00d5
        L_0x00bc:
            r3 = r18
            goto L_0x00dc
        L_0x00bf:
            r3 = r18
            java.lang.Object r1 = r3.f768s     // Catch:{ all -> 0x00db }
            B2.z0 r1 = (B2.C0088z0) r1     // Catch:{ all -> 0x00db }
            B2.Z r1 = r1.f1414w     // Catch:{ all -> 0x00db }
            B2.C0088z0.l(r1)     // Catch:{ all -> 0x00db }
            B2.X r1 = r1.f910x     // Catch:{ all -> 0x00db }
            java.lang.String r4 = "Error to querying MeasurementBatch from upload_queue. appId"
            r5 = r19
            r1.h(r5, r0, r4)     // Catch:{ all -> 0x00db }
            java.util.List r0 = java.util.Collections.EMPTY_LIST     // Catch:{ all -> 0x00db }
        L_0x00d5:
            if (r2 == 0) goto L_0x00da
            r2.close()
        L_0x00da:
            return r0
        L_0x00db:
            r0 = move-exception
        L_0x00dc:
            if (r2 == 0) goto L_0x00e1
            r2.close()
        L_0x00e1:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0055o.w(java.lang.String, B2.S1, int):java.util.List");
    }

    public final void w0(C0029f0 f0Var, boolean z3) {
        r();
        s();
        String D5 = f0Var.D();
        y.h(D5);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", D5);
        O0 o02 = O0.ANALYTICS_STORAGE;
        Z1 z12 = this.f835t;
        if (z3) {
            contentValues.put("app_instance_id", (String) null);
        } else if (z12.b(D5).i(o02)) {
            contentValues.put("app_instance_id", f0Var.E());
        }
        contentValues.put("gmp_app_id", f0Var.G());
        boolean i6 = z12.b(D5).i(O0.AD_STORAGE);
        C0088z0 z0Var = f0Var.f1056a;
        if (i6) {
            C0076v0 v0Var = z0Var.f1415x;
            C0088z0.l(v0Var);
            v0Var.r();
            contentValues.put("resettable_device_id_hash", f0Var.f1060e);
        }
        C0076v0 v0Var2 = z0Var.f1415x;
        C0088z0.l(v0Var2);
        v0Var2.r();
        contentValues.put("last_bundle_index", Long.valueOf(f0Var.f1062g));
        C0076v0 v0Var3 = z0Var.f1415x;
        C0088z0.l(v0Var3);
        v0Var3.r();
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(f0Var.f1063h));
        C0076v0 v0Var4 = z0Var.f1415x;
        C0088z0.l(v0Var4);
        v0Var4.r();
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(f0Var.f1064i));
        contentValues.put("app_version", f0Var.N());
        C0076v0 v0Var5 = z0Var.f1415x;
        C0088z0.l(v0Var5);
        v0Var5.r();
        contentValues.put("app_store", f0Var.f1066l);
        C0076v0 v0Var6 = z0Var.f1415x;
        C0088z0.l(v0Var6);
        v0Var6.r();
        contentValues.put("gmp_version", Long.valueOf(f0Var.f1067m));
        C0076v0 v0Var7 = z0Var.f1415x;
        C0088z0.l(v0Var7);
        v0Var7.r();
        contentValues.put("dev_cert_hash", Long.valueOf(f0Var.f1068n));
        C0076v0 v0Var8 = z0Var.f1415x;
        C0088z0.l(v0Var8);
        v0Var8.r();
        contentValues.put("measurement_enabled", Boolean.valueOf(f0Var.f1069o));
        C0076v0 v0Var9 = z0Var.f1415x;
        C0088z0.l(v0Var9);
        v0Var9.r();
        contentValues.put("day", Long.valueOf(f0Var.f1046J));
        C0076v0 v0Var10 = z0Var.f1415x;
        C0088z0.l(v0Var10);
        v0Var10.r();
        contentValues.put("daily_public_events_count", Long.valueOf(f0Var.f1047K));
        C0088z0.l(v0Var10);
        v0Var10.r();
        contentValues.put("daily_events_count", Long.valueOf(f0Var.f1048L));
        C0088z0.l(v0Var10);
        v0Var10.r();
        contentValues.put("daily_conversions_count", Long.valueOf(f0Var.f1049M));
        C0076v0 v0Var11 = z0Var.f1415x;
        C0088z0.l(v0Var11);
        v0Var11.r();
        contentValues.put("config_fetched_time", Long.valueOf(f0Var.f1054R));
        C0076v0 v0Var12 = z0Var.f1415x;
        C0088z0.l(v0Var12);
        v0Var12.r();
        contentValues.put("failed_config_fetch_time", Long.valueOf(f0Var.f1055S));
        contentValues.put("app_version_int", Long.valueOf(f0Var.P()));
        contentValues.put("firebase_instance_id", f0Var.J());
        C0088z0.l(v0Var10);
        v0Var10.r();
        contentValues.put("daily_error_events_count", Long.valueOf(f0Var.f1050N));
        C0088z0.l(v0Var10);
        v0Var10.r();
        contentValues.put("daily_realtime_events_count", Long.valueOf(f0Var.f1051O));
        C0088z0.l(v0Var10);
        v0Var10.r();
        contentValues.put("health_monitor_sample", f0Var.f1052P);
        contentValues.put("android_id", 0L);
        C0076v0 v0Var13 = z0Var.f1415x;
        C0088z0.l(v0Var13);
        v0Var13.r();
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(f0Var.f1070p));
        contentValues.put("dynamite_version", Long.valueOf(f0Var.b()));
        if (z12.b(D5).i(o02)) {
            C0076v0 v0Var14 = z0Var.f1415x;
            C0088z0.l(v0Var14);
            v0Var14.r();
            contentValues.put("session_stitching_token", f0Var.f1074t);
        }
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(f0Var.y()));
        C0076v0 v0Var15 = z0Var.f1415x;
        C0088z0.l(v0Var15);
        v0Var15.r();
        contentValues.put("target_os_version", Long.valueOf(f0Var.f1076v));
        C0076v0 v0Var16 = z0Var.f1415x;
        C0088z0.l(v0Var16);
        v0Var16.r();
        contentValues.put("session_stitching_token_hash", Long.valueOf(f0Var.f1077w));
        O3.a();
        C0088z0 z0Var2 = (C0088z0) this.f768s;
        if (z0Var2.f1412u.B(D5, H.f675P0)) {
            C0076v0 v0Var17 = z0Var.f1415x;
            C0088z0.l(v0Var17);
            v0Var17.r();
            contentValues.put("ad_services_version", Integer.valueOf(f0Var.f1078x));
            C0076v0 v0Var18 = z0Var.f1415x;
            C0088z0.l(v0Var18);
            v0Var18.r();
            contentValues.put("attribution_eligibility_status", Long.valueOf(f0Var.f1040B));
        }
        C0076v0 v0Var19 = z0Var.f1415x;
        C0088z0.l(v0Var19);
        v0Var19.r();
        contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(f0Var.f1079y));
        contentValues.put("npa_metadata_value", f0Var.w());
        C0076v0 v0Var20 = z0Var.f1415x;
        C0088z0.l(v0Var20);
        v0Var20.r();
        contentValues.put("bundle_delivery_index", Long.valueOf(f0Var.f1043F));
        contentValues.put("sgtm_preview_key", f0Var.C());
        C0088z0.l(v0Var10);
        v0Var10.r();
        contentValues.put("dma_consent_state", Integer.valueOf(f0Var.f1042D));
        C0088z0.l(v0Var10);
        v0Var10.r();
        contentValues.put("daily_realtime_dcu_count", Integer.valueOf(f0Var.E));
        contentValues.put("serialized_npa_metadata", f0Var.s());
        contentValues.put("client_upload_eligibility", Integer.valueOf(f0Var.t()));
        C0076v0 v0Var21 = z0Var.f1415x;
        C0088z0.l(v0Var21);
        v0Var21.r();
        ArrayList arrayList = f0Var.f1073s;
        Z z6 = z0Var2.f1414w;
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                C0088z0.l(z6);
                z6.f902A.g("Safelisted events should not be an empty list. appId", D5);
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", arrayList));
            }
        }
        C2106r3 r3Var = (C2106r3) C2102q3.f18520s.f18521r.f2518r;
        if (z0Var2.f1412u.B((String) null, H.f666K0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        C0076v0 v0Var22 = z0Var.f1415x;
        C0088z0.l(v0Var22);
        v0Var22.r();
        contentValues.put("unmatched_pfo", f0Var.f1080z);
        C0076v0 v0Var23 = z0Var.f1415x;
        C0088z0.l(v0Var23);
        v0Var23.r();
        contentValues.put("unmatched_uwa", f0Var.f1039A);
        C0076v0 v0Var24 = z0Var.f1415x;
        C0088z0.l(v0Var24);
        v0Var24.r();
        contentValues.put("ad_campaign_info", f0Var.f1045H);
        try {
            SQLiteDatabase i02 = i0();
            if (((long) i02.update("apps", contentValues, "app_id = ?", new String[]{D5})) == 0 && i02.insertWithOnConflict("apps", (String) null, contentValues, 5) == -1) {
                C0088z0.l(z6);
                z6.f910x.g("Failed to insert/update app (got -1). appId", Z.z(D5));
            }
        } catch (SQLiteException e4) {
            C0088z0.l(z6);
            z6.f910x.h(Z.z(D5), e4, "Error storing app. appId");
        }
    }

    public final boolean x(String str) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(new C0054n1[]{C0054n1.GOOGLE_SIGNAL}[0].f1250r));
        String W6 = W(arrayList);
        String V6 = V();
        StringBuilder sb = new StringBuilder(W6.length() + 61 + V6.length());
        sb.append("SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=?");
        sb.append(W6);
        sb.append(" AND NOT ");
        sb.append(V6);
        if (N(sb.toString(), new String[]{str}) != 0) {
            return true;
        }
        return false;
    }

    public final C0043k x0(long j, String str, boolean z3, boolean z6, boolean z7, boolean z8) {
        return y0(j, str, 1, false, false, z3, false, z6, z7, z8);
    }

    public final void y(Long l5) {
        C0088z0 z0Var = (C0088z0) this.f768s;
        r();
        s();
        try {
            if (i0().delete("upload_queue", "rowid=?", new String[]{l5.toString()}) != 1) {
                Z z3 = z0Var.f1414w;
                C0088z0.l(z3);
                z3.f902A.f("Deleted fewer rows from upload_queue than expected");
            }
        } catch (SQLiteException e4) {
            Z z6 = z0Var.f1414w;
            C0088z0.l(z6);
            z6.f910x.g("Failed to delete a MeasurementBatch in a upload_queue table", e4);
            throw e4;
        }
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [B2.k, java.lang.Object] */
    public final C0043k y0(long j, String str, long j5, boolean z3, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        C0088z0 z0Var = (C0088z0) this.f768s;
        y.e(str);
        r();
        s();
        String[] strArr = {str};
        ? obj = new Object();
        Cursor cursor = null;
        try {
            SQLiteDatabase i02 = i0();
            cursor = i02.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count", "daily_realtime_dcu_count", "daily_registered_triggers_count"}, "app_id=?", new String[]{str}, (String) null, (String) null, (String) null);
            if (!cursor.moveToFirst()) {
                Z z12 = z0Var.f1414w;
                C0088z0.l(z12);
                z12.f902A.g("Not updating daily counts, app is not known. appId", Z.z(str));
            } else {
                if (cursor.getLong(0) == j) {
                    obj.f1189b = cursor.getLong(1);
                    obj.f1188a = cursor.getLong(2);
                    obj.f1190c = cursor.getLong(3);
                    obj.f1191d = cursor.getLong(4);
                    obj.f1192e = cursor.getLong(5);
                    obj.f1193f = cursor.getLong(6);
                    obj.f1194g = cursor.getLong(7);
                }
                if (z3) {
                    obj.f1189b += j5;
                }
                if (z6) {
                    obj.f1188a += j5;
                }
                if (z7) {
                    obj.f1190c += j5;
                }
                if (z8) {
                    obj.f1191d += j5;
                }
                if (z9) {
                    obj.f1192e += j5;
                }
                if (z10) {
                    obj.f1193f += j5;
                }
                if (z11) {
                    obj.f1194g += j5;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j));
                contentValues.put("daily_public_events_count", Long.valueOf(obj.f1188a));
                contentValues.put("daily_events_count", Long.valueOf(obj.f1189b));
                contentValues.put("daily_conversions_count", Long.valueOf(obj.f1190c));
                contentValues.put("daily_error_events_count", Long.valueOf(obj.f1191d));
                contentValues.put("daily_realtime_events_count", Long.valueOf(obj.f1192e));
                contentValues.put("daily_realtime_dcu_count", Long.valueOf(obj.f1193f));
                contentValues.put("daily_registered_triggers_count", Long.valueOf(obj.f1194g));
                i02.update("apps", contentValues, "app_id=?", strArr);
            }
        } catch (SQLiteException e4) {
            Z z13 = z0Var.f1414w;
            C0088z0.l(z13);
            z13.f910x.h(Z.z(str), e4, "Error updating daily counts. appId");
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        if (cursor != null) {
            cursor.close();
        }
        return obj;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x003f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String z() {
        /*
            r6 = this;
            android.database.sqlite.SQLiteDatabase r0 = r6.i0()
            r1 = 0
            java.lang.String r2 = "select app_id from queue order by has_realtime desc, rowid asc limit 1;"
            android.database.Cursor r0 = r0.rawQuery(r2, r1)     // Catch:{ SQLiteException -> 0x0024, all -> 0x0022 }
            boolean r2 = r0.moveToFirst()     // Catch:{ SQLiteException -> 0x001c }
            if (r2 == 0) goto L_0x0037
            r2 = 0
            java.lang.String r1 = r0.getString(r2)     // Catch:{ SQLiteException -> 0x001c }
            r0.close()
            return r1
        L_0x001a:
            r1 = move-exception
            goto L_0x001e
        L_0x001c:
            r2 = move-exception
            goto L_0x0027
        L_0x001e:
            r5 = r1
            r1 = r0
            r0 = r5
            goto L_0x003d
        L_0x0022:
            r0 = move-exception
            goto L_0x003d
        L_0x0024:
            r0 = move-exception
            r2 = r0
            r0 = r1
        L_0x0027:
            java.lang.Object r3 = r6.f768s     // Catch:{ all -> 0x001a }
            B2.z0 r3 = (B2.C0088z0) r3     // Catch:{ all -> 0x001a }
            B2.Z r3 = r3.f1414w     // Catch:{ all -> 0x001a }
            B2.C0088z0.l(r3)     // Catch:{ all -> 0x001a }
            B2.X r3 = r3.f910x     // Catch:{ all -> 0x001a }
            java.lang.String r4 = "Database error getting next bundle app id"
            r3.g(r4, r2)     // Catch:{ all -> 0x001a }
        L_0x0037:
            if (r0 == 0) goto L_0x003c
            r0.close()
        L_0x003c:
            return r1
        L_0x003d:
            if (r1 == 0) goto L_0x0042
            r1.close()
        L_0x0042:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0055o.z():java.lang.String");
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x008a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final s2.e z0(java.lang.String r12) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.f768s
            r1 = r0
            B2.z0 r1 = (B2.C0088z0) r1
            i2.y.e(r12)
            r11.r()
            r11.s()
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r11.i0()     // Catch:{ SQLiteException -> 0x0070, all -> 0x006d }
            java.lang.String r4 = "apps"
            java.lang.String r0 = "remote_config"
            java.lang.String r5 = "config_last_modified_time"
            java.lang.String r6 = "e_tag"
            java.lang.String[] r5 = new java.lang.String[]{r0, r5, r6}     // Catch:{ SQLiteException -> 0x0070, all -> 0x006d }
            java.lang.String r6 = "app_id=?"
            java.lang.String[] r7 = new java.lang.String[]{r12}     // Catch:{ SQLiteException -> 0x0070, all -> 0x006d }
            r10 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r3 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch:{ SQLiteException -> 0x0070, all -> 0x006d }
            boolean r0 = r3.moveToFirst()     // Catch:{ SQLiteException -> 0x005c }
            if (r0 != 0) goto L_0x0033
            goto L_0x0082
        L_0x0033:
            r0 = 0
            byte[] r0 = r3.getBlob(r0)     // Catch:{ SQLiteException -> 0x005c }
            r4 = 1
            java.lang.String r4 = r3.getString(r4)     // Catch:{ SQLiteException -> 0x005c }
            r5 = 2
            java.lang.String r5 = r3.getString(r5)     // Catch:{ SQLiteException -> 0x005c }
            boolean r6 = r3.moveToNext()     // Catch:{ SQLiteException -> 0x005c }
            if (r6 == 0) goto L_0x005e
            B2.Z r6 = r1.f1414w     // Catch:{ SQLiteException -> 0x005c }
            B2.C0088z0.l(r6)     // Catch:{ SQLiteException -> 0x005c }
            B2.X r6 = r6.f910x     // Catch:{ SQLiteException -> 0x005c }
            java.lang.String r7 = "Got multiple records for app config, expected one. appId"
            B2.Y r8 = B2.Z.z(r12)     // Catch:{ SQLiteException -> 0x005c }
            r6.g(r7, r8)     // Catch:{ SQLiteException -> 0x005c }
            goto L_0x005e
        L_0x0059:
            r0 = move-exception
            r12 = r0
            goto L_0x006b
        L_0x005c:
            r0 = move-exception
            goto L_0x0072
        L_0x005e:
            if (r0 != 0) goto L_0x0061
            goto L_0x0082
        L_0x0061:
            s2.e r6 = new s2.e     // Catch:{ SQLiteException -> 0x005c }
            r7 = 2
            r6.<init>((java.lang.Object) r0, (java.lang.Object) r4, (java.lang.Object) r5, (int) r7)     // Catch:{ SQLiteException -> 0x005c }
            r3.close()
            return r6
        L_0x006b:
            r2 = r3
            goto L_0x0088
        L_0x006d:
            r0 = move-exception
            r12 = r0
            goto L_0x0088
        L_0x0070:
            r0 = move-exception
            r3 = r2
        L_0x0072:
            B2.Z r1 = r1.f1414w     // Catch:{ all -> 0x0059 }
            B2.C0088z0.l(r1)     // Catch:{ all -> 0x0059 }
            B2.X r1 = r1.f910x     // Catch:{ all -> 0x0059 }
            java.lang.String r4 = "Error querying remote config. appId"
            B2.Y r12 = B2.Z.z(r12)     // Catch:{ all -> 0x0059 }
            r1.h(r12, r0, r4)     // Catch:{ all -> 0x0059 }
        L_0x0082:
            if (r3 == 0) goto L_0x0087
            r3.close()
        L_0x0087:
            return r2
        L_0x0088:
            if (r2 == 0) goto L_0x008d
            r2.close()
        L_0x008d:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0055o.z0(java.lang.String):s2.e");
    }

    public final void u() {
    }
}
