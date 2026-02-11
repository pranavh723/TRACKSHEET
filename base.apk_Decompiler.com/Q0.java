package B2;

import N3.W;
import android.content.Context;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.text.TextUtils;
import com.stoopidideas.attendex.R;
import i2.y;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.File;
import n.C2477s;

public abstract class Q0 {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f825a = {"ad_activeview", "ad_click", "ad_exposure", "ad_query", "ad_reward", "adunit_exposure", "app_clear_data", "app_exception", "app_remove", "app_store_refund", "app_store_subscription_cancel", "app_store_subscription_convert", "app_store_subscription_renew", "app_upgrade", "app_update", "ga_campaign", "error", "first_open", "first_visit", "in_app_purchase", "notification_dismiss", "notification_foreground", "notification_open", "notification_receive", "os_update", "session_start", "session_start_with_rollout", "user_engagement", "ad_impression", "screen_view", "ga_extra_parameter", "app_background", "firebase_campaign"};

    /* renamed from: b  reason: collision with root package name */
    public static final String[] f826b = {"ad_impression"};

    /* renamed from: c  reason: collision with root package name */
    public static final String[] f827c = {"_aa", "_ac", "_xa", "_aq", "_ar", "_xu", "_cd", Constants.FIREBASE_APPLICATION_EXCEPTION, "_ui", "app_store_refund", "app_store_subscription_cancel", "app_store_subscription_convert", "app_store_subscription_renew", "_ug", "_au", "_cmp", "_err", "_f", "_v", "_iap", "_nd", "_nf", "_no", "_nr", "_ou", "_s", "_ssr", "_e", "_ai", "_vs", "_ep", "_ab", "_cmp"};

    /* renamed from: d  reason: collision with root package name */
    public static final String[] f828d = {"purchase", "refund", "add_payment_info", "add_shipping_info", "add_to_cart", "add_to_wishlist", "begin_checkout", "remove_from_cart", "select_item", "select_promotion", "view_cart", "view_item", "view_item_list", "view_promotion", "ecommerce_purchase", "purchase_refund", "set_checkout_option", "checkout_progress", "select_content", "view_search_results"};

    /* renamed from: e  reason: collision with root package name */
    public static final String[] f829e = {"ga_conversion", "engagement_time_msec", "exposure_time", "ad_event_id", "ad_unit_id", "ga_error", "ga_error_value", "ga_error_length", "ga_event_origin", "ga_screen", "ga_screen_class", "ga_screen_id", "ga_previous_screen", "ga_previous_class", "ga_previous_id", "manual_tracking", "message_device_time", "message_id", "message_name", "message_time", "message_tracking_id", "message_type", "previous_app_version", "previous_os_version", "topic", "update_with_analytics", "previous_first_open_count", "system_app", "system_app_update", "previous_install_count", "ga_event_id", "ga_extra_params_ct", "ga_group_name", "ga_list_length", "ga_index", "ga_event_name", "campaign_info_source", "cached_campaign", "deferred_analytics_collection", "ga_session_number", "ga_session_id", "campaign_extra_referrer", "app_in_background", "firebase_feature_rollouts", "customer_type", "firebase_conversion", "firebase_error", "firebase_error_value", "firebase_error_length", "firebase_event_origin", "firebase_screen", "firebase_screen_class", "firebase_screen_id", "firebase_previous_screen", "firebase_previous_class", "firebase_previous_id", "session_number", "session_id"};

    /* renamed from: f  reason: collision with root package name */
    public static final String[] f830f = {"_c", "_et", "_xt", "_aeid", "_ai", "_err", "_ev", "_el", "_o", "_sn", "_sc", "_si", "_pn", "_pc", "_pi", "_mst", "_ndt", "_nmid", "_nmn", "_nmt", "_nmtid", "_nmc", "_pv", "_po", "_nt", "_uwa", "_pfo", "_sys", "_sysu", "_pin", "_eid", "_epc", "_gn", "_ll", "_i", "_en", "_cis", "_cc", "_dac", "_sno", "_sid", "_cer", "_aib", "_ffr", "_ct", "_c", "_err", "_ev", "_el", "_o", "_sn", "_sc", "_si", "_pn", "_pc", "_pi", "_sno", "_sid"};

    /* renamed from: g  reason: collision with root package name */
    public static final String[] f831g = {"items"};

    /* renamed from: h  reason: collision with root package name */
    public static final String[] f832h = {"affiliation", "coupon", "creative_name", "creative_slot", "currency", "_ct", "discount", "index", "item_id", "item_brand", "item_category", "item_category2", "item_category3", "item_category4", "item_category5", "item_list_name", "item_list_id", "item_name", "item_variant", "location_id", "payment_type", "price", "promotion_id", "promotion_name", "quantity", "shipping", "shipping_tier", "tax", "transaction_id", "value", "item_list", "checkout_step", "checkout_option", "item_location_id"};

    /* renamed from: i  reason: collision with root package name */
    public static final String[] f833i = {"firebase_last_notification", "first_open_time", "first_visit_time", "last_deep_link_referrer", "user_id", "last_advertising_id_reset", "first_open_after_install", "lifetime_user_engagement", "session_user_engagement", "non_personalized_ads", "ga_session_number", "ga_session_id", "last_gclid", "session_number", "session_id"};
    public static final String[] j = {"_ln", "_fot", "_fvt", "_ldl", "_id", "_lair", "_fi", "_lte", "_se", "_npa", "_sno", "_sid", "_lgclid", "_sno", "_sid"};

    /* renamed from: k  reason: collision with root package name */
    public static W f834k;

    public static String a(Context context) {
        try {
            return context.getResources().getResourcePackageName(R.string.common_google_play_services_unknown_issue);
        } catch (Resources.NotFoundException unused) {
            return context.getPackageName();
        }
    }

    public static String b(Context context, String str) {
        y.h(context);
        Resources resources = context.getResources();
        if (TextUtils.isEmpty(str)) {
            str = a(context);
        }
        int identifier = resources.getIdentifier("google_app_id", "string", str);
        if (identifier == 0) {
            return null;
        }
        try {
            return resources.getString(identifier);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0020, code lost:
        if (r0 == false) goto L_0x0041;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002a, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002b, code lost:
        r10 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002e, code lost:
        r0 = e;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x002a A[ExcHandler: all (r0v15 'th' java.lang.Throwable A[CUSTOM_DECLARE]), Splitter:B:2:0x0007] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0082 A[Catch:{ all -> 0x00e5, SQLiteException -> 0x00b7 }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00bc A[Catch:{ all -> 0x00e5, SQLiteException -> 0x00b7 }, LOOP:1: B:42:0x00bc->B:47:0x00ce, LOOP_START, PHI: r1 
      PHI: (r1v4 int) = (r1v3 int), (r1v5 int) binds: [B:41:0x00ba, B:47:0x00ce] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00d7 A[Catch:{ all -> 0x00e5, SQLiteException -> 0x00b7 }] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00f5  */
    /* JADX WARNING: Removed duplicated region for block: B:67:? A[Catch:{  }, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void c(B2.Z r10, android.database.sqlite.SQLiteDatabase r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String[] r15) {
        /*
            if (r10 == 0) goto L_0x00f9
            r1 = 0
            java.lang.String r3 = "SQLITE_MASTER"
            java.lang.String r0 = "name"
            java.lang.String[] r4 = new java.lang.String[]{r0}     // Catch:{ SQLiteException -> 0x0031, all -> 0x002a }
            java.lang.String r5 = "name=?"
            java.lang.String[] r6 = new java.lang.String[]{r12}     // Catch:{ SQLiteException -> 0x0031, all -> 0x002a }
            r9 = 0
            r7 = 0
            r8 = 0
            r2 = r11
            android.database.Cursor r11 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch:{ SQLiteException -> 0x002e, all -> 0x002a }
            boolean r0 = r11.moveToFirst()     // Catch:{ SQLiteException -> 0x0028 }
            r11.close()
            if (r0 != 0) goto L_0x0044
            goto L_0x0041
        L_0x0023:
            r0 = move-exception
            r10 = r0
            r1 = r11
            goto L_0x00f3
        L_0x0028:
            r0 = move-exception
            goto L_0x0035
        L_0x002a:
            r0 = move-exception
            r10 = r0
            goto L_0x00f3
        L_0x002e:
            r0 = move-exception
        L_0x002f:
            r11 = r0
            goto L_0x0034
        L_0x0031:
            r0 = move-exception
            r2 = r11
            goto L_0x002f
        L_0x0034:
            r11 = r1
        L_0x0035:
            B2.X r3 = r10.f902A     // Catch:{ all -> 0x0023 }
            java.lang.String r4 = "Error querying for table"
            r3.h(r12, r0, r4)     // Catch:{ all -> 0x0023 }
            if (r11 == 0) goto L_0x0041
            r11.close()
        L_0x0041:
            r2.execSQL(r13)
        L_0x0044:
            java.lang.String r11 = "Table "
            java.lang.String r13 = " is missing required column: "
            java.lang.String r0 = "SELECT * FROM "
            java.lang.String r3 = " LIMIT 0"
            java.util.HashSet r4 = new java.util.HashSet     // Catch:{ SQLiteException -> 0x00b7 }
            r4.<init>()     // Catch:{ SQLiteException -> 0x00b7 }
            int r5 = r12.length()     // Catch:{ SQLiteException -> 0x00b7 }
            int r5 = r5 + 22
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x00b7 }
            r6.<init>(r5)     // Catch:{ SQLiteException -> 0x00b7 }
            r6.append(r0)     // Catch:{ SQLiteException -> 0x00b7 }
            r6.append(r12)     // Catch:{ SQLiteException -> 0x00b7 }
            r6.append(r3)     // Catch:{ SQLiteException -> 0x00b7 }
            java.lang.String r0 = r6.toString()     // Catch:{ SQLiteException -> 0x00b7 }
            android.database.Cursor r1 = r2.rawQuery(r0, r1)     // Catch:{ SQLiteException -> 0x00b7 }
            java.lang.String[] r0 = r1.getColumnNames()     // Catch:{ all -> 0x00e5 }
            java.util.Collections.addAll(r4, r0)     // Catch:{ all -> 0x00e5 }
            r1.close()     // Catch:{ SQLiteException -> 0x00b7 }
            java.lang.String r0 = ","
            java.lang.String[] r14 = r14.split(r0)     // Catch:{ SQLiteException -> 0x00b7 }
            int r0 = r14.length     // Catch:{ SQLiteException -> 0x00b7 }
            r1 = 0
            r3 = r1
        L_0x0080:
            if (r3 >= r0) goto L_0x00ba
            r5 = r14[r3]     // Catch:{ SQLiteException -> 0x00b7 }
            boolean r6 = r4.remove(r5)     // Catch:{ SQLiteException -> 0x00b7 }
            if (r6 == 0) goto L_0x008d
            int r3 = r3 + 1
            goto L_0x0080
        L_0x008d:
            android.database.sqlite.SQLiteException r14 = new android.database.sqlite.SQLiteException     // Catch:{ SQLiteException -> 0x00b7 }
            int r15 = r12.length()     // Catch:{ SQLiteException -> 0x00b7 }
            int r15 = r15 + 35
            java.lang.String r0 = java.lang.String.valueOf(r5)     // Catch:{ SQLiteException -> 0x00b7 }
            int r0 = r0.length()     // Catch:{ SQLiteException -> 0x00b7 }
            int r15 = r15 + r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x00b7 }
            r0.<init>(r15)     // Catch:{ SQLiteException -> 0x00b7 }
            r0.append(r11)     // Catch:{ SQLiteException -> 0x00b7 }
            r0.append(r12)     // Catch:{ SQLiteException -> 0x00b7 }
            r0.append(r13)     // Catch:{ SQLiteException -> 0x00b7 }
            r0.append(r5)     // Catch:{ SQLiteException -> 0x00b7 }
            java.lang.String r11 = r0.toString()     // Catch:{ SQLiteException -> 0x00b7 }
            r14.<init>(r11)     // Catch:{ SQLiteException -> 0x00b7 }
            throw r14     // Catch:{ SQLiteException -> 0x00b7 }
        L_0x00b7:
            r0 = move-exception
            r11 = r0
            goto L_0x00eb
        L_0x00ba:
            if (r15 == 0) goto L_0x00d1
        L_0x00bc:
            int r11 = r15.length     // Catch:{ SQLiteException -> 0x00b7 }
            if (r1 >= r11) goto L_0x00d1
            r11 = r15[r1]     // Catch:{ SQLiteException -> 0x00b7 }
            boolean r11 = r4.remove(r11)     // Catch:{ SQLiteException -> 0x00b7 }
            if (r11 != 0) goto L_0x00ce
            int r11 = r1 + 1
            r11 = r15[r11]     // Catch:{ SQLiteException -> 0x00b7 }
            r2.execSQL(r11)     // Catch:{ SQLiteException -> 0x00b7 }
        L_0x00ce:
            int r1 = r1 + 2
            goto L_0x00bc
        L_0x00d1:
            boolean r11 = r4.isEmpty()     // Catch:{ SQLiteException -> 0x00b7 }
            if (r11 != 0) goto L_0x00e4
            B2.X r11 = r10.f902A     // Catch:{ SQLiteException -> 0x00b7 }
            java.lang.String r13 = "Table has extra columns. table, columns"
            java.lang.String r14 = ", "
            java.lang.String r14 = android.text.TextUtils.join(r14, r4)     // Catch:{ SQLiteException -> 0x00b7 }
            r11.h(r12, r14, r13)     // Catch:{ SQLiteException -> 0x00b7 }
        L_0x00e4:
            return
        L_0x00e5:
            r0 = move-exception
            r11 = r0
            r1.close()     // Catch:{ SQLiteException -> 0x00b7 }
            throw r11     // Catch:{ SQLiteException -> 0x00b7 }
        L_0x00eb:
            B2.X r10 = r10.f910x
            java.lang.String r13 = "Failed to verify columns on table that was just created"
            r10.g(r13, r12)
            throw r11
        L_0x00f3:
            if (r1 == 0) goto L_0x00f8
            r1.close()
        L_0x00f8:
            throw r10
        L_0x00f9:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "Monitor must not be null"
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.Q0.c(B2.Z, android.database.sqlite.SQLiteDatabase, java.lang.String, java.lang.String, java.lang.String, java.lang.String[]):void");
    }

    public static void d(Bundle bundle, Object obj) {
        if (obj instanceof Double) {
            bundle.putDouble("value", ((Double) obj).doubleValue());
        } else if (obj instanceof Long) {
            bundle.putLong("value", ((Long) obj).longValue());
        } else {
            bundle.putString("value", obj.toString());
        }
    }

    public static Object e(Bundle bundle, String str, Class cls, Object obj) {
        Object obj2 = bundle.get(str);
        if (obj2 == null) {
            return obj;
        }
        if (cls.isAssignableFrom(obj2.getClass())) {
            return obj2;
        }
        String canonicalName = cls.getCanonicalName();
        String canonicalName2 = obj2.getClass().getCanonicalName();
        StringBuilder sb = new StringBuilder("Invalid conditional user property field type. '");
        sb.append(str);
        sb.append("' expected [");
        sb.append(canonicalName);
        sb.append("] but was [");
        throw new IllegalStateException(C2477s.h(sb, canonicalName2, "]"));
    }

    public static void f(Z z3, SQLiteDatabase sQLiteDatabase) {
        if (z3 != null) {
            File file = new File(sQLiteDatabase.getPath());
            boolean readable = file.setReadable(false, false);
            X x6 = z3.f902A;
            if (!readable) {
                x6.f("Failed to turn off database read permission");
            }
            if (!file.setWritable(false, false)) {
                x6.f("Failed to turn off database write permission");
            }
            if (!file.setReadable(true, true)) {
                x6.f("Failed to turn on database read permission for owner");
            }
            if (!file.setWritable(true, true)) {
                x6.f("Failed to turn on database write permission for owner");
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Monitor must not be null");
    }

    public static String g(String str, String[] strArr, String[] strArr2) {
        int min = Math.min(strArr.length, strArr2.length);
        for (int i6 = 0; i6 < min; i6++) {
            String str2 = strArr[i6];
            if ((str == null && str2 == null) || (str != null && str.equals(str2))) {
                return strArr2[i6];
            }
        }
        return null;
    }
}
