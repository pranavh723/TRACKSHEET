package io.flutter.plugins.sharedpreferences;

import A.d;
import Z4.l;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import n5.e;
import n5.h;
import v5.m;

public final class SharedPreferencesBackend implements SharedPreferencesAsyncApi {
    private Context context;
    private SharedPreferencesListEncoder listEncoder;
    private BinaryMessenger messenger;

    public SharedPreferencesBackend(BinaryMessenger binaryMessenger, Context context2, SharedPreferencesListEncoder sharedPreferencesListEncoder) {
        h.e("messenger", binaryMessenger);
        h.e("context", context2);
        h.e("listEncoder", sharedPreferencesListEncoder);
        this.messenger = binaryMessenger;
        this.context = context2;
        this.listEncoder = sharedPreferencesListEncoder;
        try {
            SharedPreferencesAsyncApi.Companion.setUp(binaryMessenger, this, "shared_preferences");
        } catch (Exception e4) {
            Log.e(SharedPreferencesPluginKt.TAG, "Received exception while setting up SharedPreferencesBackend", e4);
        }
    }

    private final SharedPreferences createSharedPreferences(SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        if (sharedPreferencesPigeonOptions.getFileName() == null) {
            Context context2 = this.context;
            SharedPreferences sharedPreferences = context2.getSharedPreferences(context2.getPackageName() + "_preferences", 0);
            h.b(sharedPreferences);
            return sharedPreferences;
        }
        SharedPreferences sharedPreferences2 = this.context.getSharedPreferences(sharedPreferencesPigeonOptions.getFileName(), 0);
        h.b(sharedPreferences2);
        return sharedPreferences2;
    }

    public void clear(List<String> list, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        Set set;
        h.e("options", sharedPreferencesPigeonOptions);
        SharedPreferences createSharedPreferences = createSharedPreferences(sharedPreferencesPigeonOptions);
        SharedPreferences.Editor edit = createSharedPreferences.edit();
        h.d("edit(...)", edit);
        Map<String, ?> all = createSharedPreferences.getAll();
        h.d("getAll(...)", all);
        ArrayList arrayList = new ArrayList();
        for (String next : all.keySet()) {
            Object obj = all.get(next);
            if (list != null) {
                set = l.n0(list);
            } else {
                set = null;
            }
            if (SharedPreferencesPluginKt.preferencesFilter(next, obj, set)) {
                arrayList.add(next);
            }
        }
        Iterator it = arrayList.iterator();
        h.d("iterator(...)", it);
        while (it.hasNext()) {
            Object next2 = it.next();
            h.d("next(...)", next2);
            edit.remove((String) next2);
        }
        edit.apply();
    }

    public Map<String, Object> getAll(List<String> list, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        Set set;
        Object value;
        h.e("options", sharedPreferencesPigeonOptions);
        Map<String, ?> all = createSharedPreferences(sharedPreferencesPigeonOptions).getAll();
        h.d("getAll(...)", all);
        HashMap hashMap = new HashMap();
        for (Map.Entry next : all.entrySet()) {
            String str = (String) next.getKey();
            Object value2 = next.getValue();
            if (list != null) {
                set = l.n0(list);
            } else {
                set = null;
            }
            if (SharedPreferencesPluginKt.preferencesFilter(str, value2, set) && (value = next.getValue()) != null) {
                Object key = next.getKey();
                Object transformPref = SharedPreferencesPluginKt.transformPref(value, this.listEncoder);
                h.c("null cannot be cast to non-null type kotlin.Any", transformPref);
                hashMap.put(key, transformPref);
            }
        }
        return hashMap;
    }

    public Boolean getBool(String str, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        h.e(Constants.KEY, str);
        h.e("options", sharedPreferencesPigeonOptions);
        SharedPreferences createSharedPreferences = createSharedPreferences(sharedPreferencesPigeonOptions);
        if (createSharedPreferences.contains(str)) {
            return Boolean.valueOf(createSharedPreferences.getBoolean(str, true));
        }
        return null;
    }

    public Double getDouble(String str, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        h.e(Constants.KEY, str);
        h.e("options", sharedPreferencesPigeonOptions);
        SharedPreferences createSharedPreferences = createSharedPreferences(sharedPreferencesPigeonOptions);
        if (!createSharedPreferences.contains(str)) {
            return null;
        }
        Object transformPref = SharedPreferencesPluginKt.transformPref(createSharedPreferences.getString(str, ""), this.listEncoder);
        h.c("null cannot be cast to non-null type kotlin.Double", transformPref);
        return (Double) transformPref;
    }

    public Long getInt(String str, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        long j;
        h.e(Constants.KEY, str);
        h.e("options", sharedPreferencesPigeonOptions);
        SharedPreferences createSharedPreferences = createSharedPreferences(sharedPreferencesPigeonOptions);
        if (!createSharedPreferences.contains(str)) {
            return null;
        }
        try {
            j = createSharedPreferences.getLong(str, 0);
        } catch (ClassCastException unused) {
            j = (long) createSharedPreferences.getInt(str, 0);
        }
        return Long.valueOf(j);
    }

    public List<String> getKeys(List<String> list, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        Set set;
        h.e("options", sharedPreferencesPigeonOptions);
        Map<String, ?> all = createSharedPreferences(sharedPreferencesPigeonOptions).getAll();
        h.d("getAll(...)", all);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry next : all.entrySet()) {
            Object key = next.getKey();
            h.d("<get-key>(...)", key);
            String str = (String) key;
            Object value = next.getValue();
            if (list != null) {
                set = l.n0(list);
            } else {
                set = null;
            }
            if (SharedPreferencesPluginKt.preferencesFilter(str, value, set)) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        return l.k0(linkedHashMap.keySet());
    }

    public List<String> getPlatformEncodedStringList(String str, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        List list;
        h.e(Constants.KEY, str);
        h.e("options", sharedPreferencesPigeonOptions);
        SharedPreferences createSharedPreferences = createSharedPreferences(sharedPreferencesPigeonOptions);
        if (!createSharedPreferences.contains(str)) {
            return null;
        }
        String string = createSharedPreferences.getString(str, "");
        h.b(string);
        if (!m.T(string, SharedPreferencesPluginKt.LIST_PREFIX, false) || m.T(string, SharedPreferencesPluginKt.JSON_LIST_PREFIX, false) || (list = (List) SharedPreferencesPluginKt.transformPref(createSharedPreferences.getString(str, ""), this.listEncoder)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object next : list) {
            if (next instanceof String) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public String getString(String str, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        h.e(Constants.KEY, str);
        h.e("options", sharedPreferencesPigeonOptions);
        SharedPreferences createSharedPreferences = createSharedPreferences(sharedPreferencesPigeonOptions);
        if (createSharedPreferences.contains(str)) {
            return createSharedPreferences.getString(str, "");
        }
        return null;
    }

    public StringListResult getStringList(String str, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        h.e(Constants.KEY, str);
        h.e("options", sharedPreferencesPigeonOptions);
        SharedPreferences createSharedPreferences = createSharedPreferences(sharedPreferencesPigeonOptions);
        if (!createSharedPreferences.contains(str)) {
            return null;
        }
        String string = createSharedPreferences.getString(str, "");
        h.b(string);
        if (m.T(string, SharedPreferencesPluginKt.JSON_LIST_PREFIX, false)) {
            return new StringListResult(string, StringListLookupResultType.JSON_ENCODED);
        }
        if (m.T(string, SharedPreferencesPluginKt.LIST_PREFIX, false)) {
            return new StringListResult((String) null, StringListLookupResultType.PLATFORM_ENCODED);
        }
        return new StringListResult((String) null, StringListLookupResultType.UNEXPECTED_STRING);
    }

    public void setBool(String str, boolean z3, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        h.e(Constants.KEY, str);
        h.e("options", sharedPreferencesPigeonOptions);
        createSharedPreferences(sharedPreferencesPigeonOptions).edit().putBoolean(str, z3).apply();
    }

    public void setDeprecatedStringList(String str, List<String> list, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        h.e(Constants.KEY, str);
        h.e("value", list);
        h.e("options", sharedPreferencesPigeonOptions);
        createSharedPreferences(sharedPreferencesPigeonOptions).edit().putString(str, d.j(SharedPreferencesPluginKt.LIST_PREFIX, this.listEncoder.encode(list))).apply();
    }

    public void setDouble(String str, double d6, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        h.e(Constants.KEY, str);
        h.e("options", sharedPreferencesPigeonOptions);
        SharedPreferences.Editor edit = createSharedPreferences(sharedPreferencesPigeonOptions).edit();
        edit.putString(str, SharedPreferencesPluginKt.DOUBLE_PREFIX + d6).apply();
    }

    public void setEncodedStringList(String str, String str2, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        h.e(Constants.KEY, str);
        h.e("value", str2);
        h.e("options", sharedPreferencesPigeonOptions);
        createSharedPreferences(sharedPreferencesPigeonOptions).edit().putString(str, str2).apply();
    }

    public void setInt(String str, long j, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        h.e(Constants.KEY, str);
        h.e("options", sharedPreferencesPigeonOptions);
        createSharedPreferences(sharedPreferencesPigeonOptions).edit().putLong(str, j).apply();
    }

    public void setString(String str, String str2, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        h.e(Constants.KEY, str);
        h.e("value", str2);
        h.e("options", sharedPreferencesPigeonOptions);
        createSharedPreferences(sharedPreferencesPigeonOptions).edit().putString(str, str2).apply();
    }

    public final void tearDown() {
        SharedPreferencesAsyncApi.Companion.setUp(this.messenger, (SharedPreferencesAsyncApi) null, "shared_preferences");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SharedPreferencesBackend(BinaryMessenger binaryMessenger, Context context2, SharedPreferencesListEncoder sharedPreferencesListEncoder, int i6, e eVar) {
        this(binaryMessenger, context2, (i6 & 4) != 0 ? new ListEncoder() : sharedPreferencesListEncoder);
    }
}
