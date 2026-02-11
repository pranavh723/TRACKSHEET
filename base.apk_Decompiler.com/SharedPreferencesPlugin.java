package io.flutter.plugins.sharedpreferences;

import A.d;
import A5.H;
import W.f;
import Y4.l;
import a.C0491a;
import android.content.Context;
import android.support.v4.media.session.b;
import android.util.Log;
import c5.C0686c;
import c5.C0692i;
import d5.a;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import n5.h;
import v5.m;
import x5.C2931v;

public final class SharedPreferencesPlugin implements FlutterPlugin, SharedPreferencesAsyncApi {
    private SharedPreferencesBackend backend;
    /* access modifiers changed from: private */
    public Context context;
    /* access modifiers changed from: private */
    public SharedPreferencesListEncoder listEncoder;

    public SharedPreferencesPlugin() {
        this.listEncoder = new ListEncoder();
    }

    /* access modifiers changed from: private */
    public final Object dataStoreSetString(String str, String str2, C0686c cVar) {
        f v6 = C0491a.v(str);
        Context context2 = this.context;
        if (context2 != null) {
            Object p6 = b.p(SharedPreferencesPluginKt.getSharedPreferencesDataStore(context2), new SharedPreferencesPlugin$dataStoreSetString$2(v6, str2, (C0686c) null), cVar);
            if (p6 == a.f19221r) {
                return p6;
            }
            return l.f6971a;
        }
        h.i("context");
        throw null;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00a1, code lost:
        if (r10 == r1) goto L_0x00a3;
     */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00bb A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object getPrefs(java.util.List<java.lang.String> r9, c5.C0686c r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getPrefs$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getPrefs$1 r0 = (io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getPrefs$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getPrefs$1 r0 = new io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getPrefs$1
            r0.<init>(r8, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            d5.a r1 = d5.a.f19221r
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0057
            if (r2 == r4) goto L_0x0047
            if (r2 != r3) goto L_0x003f
            java.lang.Object r9 = r0.L$4
            W.f r9 = (W.f) r9
            java.lang.Object r2 = r0.L$3
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r4 = r0.L$2
            java.util.Map r4 = (java.util.Map) r4
            java.lang.Object r5 = r0.L$1
            java.util.Set r5 = (java.util.Set) r5
            java.lang.Object r6 = r0.L$0
            io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin r6 = (io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin) r6
            w4.C2801C.A(r10)
            goto L_0x00a4
        L_0x003f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x0047:
            java.lang.Object r9 = r0.L$2
            java.util.Map r9 = (java.util.Map) r9
            java.lang.Object r2 = r0.L$1
            java.util.Set r2 = (java.util.Set) r2
            java.lang.Object r4 = r0.L$0
            io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin r4 = (io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin) r4
            w4.C2801C.A(r10)
            goto L_0x0079
        L_0x0057:
            w4.C2801C.A(r10)
            if (r9 == 0) goto L_0x0062
            java.util.Set r9 = Z4.l.n0(r9)
        L_0x0060:
            r2 = r9
            goto L_0x0064
        L_0x0062:
            r9 = 0
            goto L_0x0060
        L_0x0064:
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            r0.L$0 = r8
            r0.L$1 = r2
            r0.L$2 = r9
            r0.label = r4
            java.lang.Object r10 = r8.readAllKeys(r0)
            if (r10 != r1) goto L_0x0078
            goto L_0x00a3
        L_0x0078:
            r4 = r8
        L_0x0079:
            java.util.Set r10 = (java.util.Set) r10
            if (r10 == 0) goto L_0x00bb
            java.util.Iterator r10 = r10.iterator()
            r5 = r2
            r6 = r4
            r4 = r9
            r2 = r10
        L_0x0085:
            boolean r9 = r2.hasNext()
            if (r9 == 0) goto L_0x00ba
            java.lang.Object r9 = r2.next()
            W.f r9 = (W.f) r9
            r0.L$0 = r6
            r0.L$1 = r5
            r0.L$2 = r4
            r0.L$3 = r2
            r0.L$4 = r9
            r0.label = r3
            java.lang.Object r10 = r6.getValueByKey(r9, r0)
            if (r10 != r1) goto L_0x00a4
        L_0x00a3:
            return r1
        L_0x00a4:
            java.lang.String r7 = r9.f6216a
            boolean r7 = io.flutter.plugins.sharedpreferences.SharedPreferencesPluginKt.preferencesFilter(r7, r10, r5)
            if (r7 == 0) goto L_0x0085
            io.flutter.plugins.sharedpreferences.SharedPreferencesListEncoder r7 = r6.listEncoder
            java.lang.Object r10 = io.flutter.plugins.sharedpreferences.SharedPreferencesPluginKt.transformPref(r10, r7)
            if (r10 == 0) goto L_0x0085
            java.lang.String r9 = r9.f6216a
            r4.put(r9, r10)
            goto L_0x0085
        L_0x00ba:
            return r4
        L_0x00bb:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin.getPrefs(java.util.List, c5.c):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final Object getValueByKey(f fVar, C0686c cVar) {
        Context context2 = this.context;
        if (context2 != null) {
            return H.h(new SharedPreferencesPlugin$getValueByKey$$inlined$map$1(SharedPreferencesPluginKt.getSharedPreferencesDataStore(context2).getData(), fVar), cVar);
        }
        h.i("context");
        throw null;
    }

    /* access modifiers changed from: private */
    public final Object readAllKeys(C0686c cVar) {
        Context context2 = this.context;
        if (context2 != null) {
            return H.h(new SharedPreferencesPlugin$readAllKeys$$inlined$map$1(SharedPreferencesPluginKt.getSharedPreferencesDataStore(context2).getData()), cVar);
        }
        h.i("context");
        throw null;
    }

    private final void setUp(BinaryMessenger binaryMessenger, Context context2) {
        this.context = context2;
        try {
            SharedPreferencesAsyncApi.Companion.setUp(binaryMessenger, this, "data_store");
            this.backend = new SharedPreferencesBackend(binaryMessenger, context2, this.listEncoder);
        } catch (Exception e4) {
            Log.e(SharedPreferencesPluginKt.TAG, "Received exception while setting up SharedPreferencesPlugin", e4);
        }
    }

    public void clear(List<String> list, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        h.e("options", sharedPreferencesPigeonOptions);
        Object unused = C2931v.t(C0692i.f8569r, new SharedPreferencesPlugin$clear$1(this, list, (C0686c) null));
    }

    public Map<String, Object> getAll(List<String> list, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        h.e("options", sharedPreferencesPigeonOptions);
        return (Map) C2931v.t(C0692i.f8569r, new SharedPreferencesPlugin$getAll$1(this, list, (C0686c) null));
    }

    /* JADX WARNING: type inference failed for: r4v1, types: [java.lang.Object, n5.p] */
    public Boolean getBool(String str, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        h.e(Constants.KEY, str);
        h.e("options", sharedPreferencesPigeonOptions);
        ? obj = new Object();
        Object unused = C2931v.t(C0692i.f8569r, new SharedPreferencesPlugin$getBool$1(str, this, obj, (C0686c) null));
        return (Boolean) obj.f20840r;
    }

    /* JADX WARNING: type inference failed for: r4v1, types: [java.lang.Object, n5.p] */
    public Double getDouble(String str, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        h.e(Constants.KEY, str);
        h.e("options", sharedPreferencesPigeonOptions);
        ? obj = new Object();
        Object unused = C2931v.t(C0692i.f8569r, new SharedPreferencesPlugin$getDouble$1(str, this, obj, (C0686c) null));
        return (Double) obj.f20840r;
    }

    /* JADX WARNING: type inference failed for: r4v1, types: [java.lang.Object, n5.p] */
    public Long getInt(String str, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        h.e(Constants.KEY, str);
        h.e("options", sharedPreferencesPigeonOptions);
        ? obj = new Object();
        Object unused = C2931v.t(C0692i.f8569r, new SharedPreferencesPlugin$getInt$1(str, this, obj, (C0686c) null));
        return (Long) obj.f20840r;
    }

    public List<String> getKeys(List<String> list, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        h.e("options", sharedPreferencesPigeonOptions);
        return Z4.l.k0(((Map) C2931v.t(C0692i.f8569r, new SharedPreferencesPlugin$getKeys$prefs$1(this, list, (C0686c) null))).keySet());
    }

    public List<String> getPlatformEncodedStringList(String str, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        List list;
        h.e(Constants.KEY, str);
        h.e("options", sharedPreferencesPigeonOptions);
        String string = getString(str, sharedPreferencesPigeonOptions);
        if (string == null || m.T(string, SharedPreferencesPluginKt.JSON_LIST_PREFIX, false) || !m.T(string, SharedPreferencesPluginKt.LIST_PREFIX, false) || (list = (List) SharedPreferencesPluginKt.transformPref(string, this.listEncoder)) == null) {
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

    /* JADX WARNING: type inference failed for: r4v1, types: [java.lang.Object, n5.p] */
    public String getString(String str, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        h.e(Constants.KEY, str);
        h.e("options", sharedPreferencesPigeonOptions);
        ? obj = new Object();
        Object unused = C2931v.t(C0692i.f8569r, new SharedPreferencesPlugin$getString$1(str, this, obj, (C0686c) null));
        return (String) obj.f20840r;
    }

    public StringListResult getStringList(String str, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        h.e(Constants.KEY, str);
        h.e("options", sharedPreferencesPigeonOptions);
        String string = getString(str, sharedPreferencesPigeonOptions);
        if (string == null) {
            return null;
        }
        if (m.T(string, SharedPreferencesPluginKt.JSON_LIST_PREFIX, false)) {
            return new StringListResult(string, StringListLookupResultType.JSON_ENCODED);
        }
        if (m.T(string, SharedPreferencesPluginKt.LIST_PREFIX, false)) {
            return new StringListResult((String) null, StringListLookupResultType.PLATFORM_ENCODED);
        }
        return new StringListResult((String) null, StringListLookupResultType.UNEXPECTED_STRING);
    }

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        h.e("binding", flutterPluginBinding);
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        h.d("getBinaryMessenger(...)", binaryMessenger);
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        h.d("getApplicationContext(...)", applicationContext);
        setUp(binaryMessenger, applicationContext);
        new LegacySharedPreferencesPlugin().onAttachedToEngine(flutterPluginBinding);
    }

    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        h.e("binding", flutterPluginBinding);
        SharedPreferencesAsyncApi.Companion companion = SharedPreferencesAsyncApi.Companion;
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        h.d("getBinaryMessenger(...)", binaryMessenger);
        companion.setUp(binaryMessenger, (SharedPreferencesAsyncApi) null, "data_store");
        SharedPreferencesBackend sharedPreferencesBackend = this.backend;
        if (sharedPreferencesBackend != null) {
            sharedPreferencesBackend.tearDown();
        }
        this.backend = null;
    }

    public void setBool(String str, boolean z3, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        h.e(Constants.KEY, str);
        h.e("options", sharedPreferencesPigeonOptions);
        Object unused = C2931v.t(C0692i.f8569r, new SharedPreferencesPlugin$setBool$1(str, this, z3, (C0686c) null));
    }

    public void setDeprecatedStringList(String str, List<String> list, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        h.e(Constants.KEY, str);
        h.e("value", list);
        h.e("options", sharedPreferencesPigeonOptions);
        Object unused = C2931v.t(C0692i.f8569r, new SharedPreferencesPlugin$setDeprecatedStringList$1(this, str, d.j(SharedPreferencesPluginKt.LIST_PREFIX, this.listEncoder.encode(list)), (C0686c) null));
    }

    public void setDouble(String str, double d6, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        h.e(Constants.KEY, str);
        h.e("options", sharedPreferencesPigeonOptions);
        Object unused = C2931v.t(C0692i.f8569r, new SharedPreferencesPlugin$setDouble$1(str, this, d6, (C0686c) null));
    }

    public void setEncodedStringList(String str, String str2, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        h.e(Constants.KEY, str);
        h.e("value", str2);
        h.e("options", sharedPreferencesPigeonOptions);
        Object unused = C2931v.t(C0692i.f8569r, new SharedPreferencesPlugin$setEncodedStringList$1(this, str, str2, (C0686c) null));
    }

    public void setInt(String str, long j, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        h.e(Constants.KEY, str);
        h.e("options", sharedPreferencesPigeonOptions);
        Object unused = C2931v.t(C0692i.f8569r, new SharedPreferencesPlugin$setInt$1(str, this, j, (C0686c) null));
    }

    public void setString(String str, String str2, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        h.e(Constants.KEY, str);
        h.e("value", str2);
        h.e("options", sharedPreferencesPigeonOptions);
        Object unused = C2931v.t(C0692i.f8569r, new SharedPreferencesPlugin$setString$1(this, str, str2, (C0686c) null));
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public SharedPreferencesPlugin(SharedPreferencesListEncoder sharedPreferencesListEncoder) {
        this();
        h.e("listEncoder", sharedPreferencesListEncoder);
        this.listEncoder = sharedPreferencesListEncoder;
    }
}
