package io.flutter.plugins.sharedpreferences;

import T.C0410i;
import W5.b;
import android.content.Context;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.List;
import java.util.Set;
import n5.h;
import n5.k;
import n5.q;
import p5.C2591a;
import t5.C2668c;
import v5.m;

public final class SharedPreferencesPluginKt {
    static final /* synthetic */ C2668c[] $$delegatedProperties;
    public static final String DOUBLE_PREFIX = "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu";
    public static final String JSON_LIST_PREFIX = "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!";
    public static final String LIST_PREFIX = "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu";
    public static final String SHARED_PREFERENCES_NAME = "FlutterSharedPreferences";
    public static final String TAG = "SharedPreferencesPlugin";
    private static final C2591a sharedPreferencesDataStore$delegate = b.u(SHARED_PREFERENCES_NAME);

    static {
        k kVar = new k(SharedPreferencesPluginKt.class, "sharedPreferencesDataStore", "getSharedPreferencesDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1);
        q.f20841a.getClass();
        $$delegatedProperties = new C2668c[]{kVar};
    }

    public static final C0410i getSharedPreferencesDataStore(Context context) {
        h.e("<this>", context);
        return ((V.b) sharedPreferencesDataStore$delegate).a(context, $$delegatedProperties[0]);
    }

    public static final boolean preferencesFilter(String str, Object obj, Set<String> set) {
        h.e(Constants.KEY, str);
        if (set != null) {
            return set.contains(str);
        }
        if ((obj instanceof Boolean) || (obj instanceof Long) || (obj instanceof String) || (obj instanceof Double)) {
            return true;
        }
        return false;
    }

    public static final Object transformPref(Object obj, SharedPreferencesListEncoder sharedPreferencesListEncoder) {
        h.e("listEncoder", sharedPreferencesListEncoder);
        if (!(obj instanceof String)) {
            return obj;
        }
        String str = (String) obj;
        if (m.T(str, LIST_PREFIX, false)) {
            if (m.T(str, JSON_LIST_PREFIX, false)) {
                return obj;
            }
            String substring = str.substring(40);
            h.d("substring(...)", substring);
            List<String> decode = sharedPreferencesListEncoder.decode(substring);
            h.b(decode);
            return decode;
        } else if (!m.T(str, DOUBLE_PREFIX, false)) {
            return obj;
        } else {
            String substring2 = str.substring(40);
            h.d("substring(...)", substring2);
            return Double.valueOf(Double.parseDouble(substring2));
        }
    }
}
