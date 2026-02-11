package io.flutter.plugins.firebase.crashlytics;

import A1.a;
import A1.h;
import G2.i;
import G2.j;
import G2.r;
import Q3.C0364b;
import W5.b;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import f3.C2274g;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.analytics.e;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import q3.C2607b;
import u3.C2697l;
import u3.C2699n;
import u3.C2700o;
import u3.C2701p;

public class FlutterFirebaseCrashlyticsPlugin implements FlutterFirebasePlugin, FlutterPlugin, MethodChannel.MethodCallHandler {
    private static final String FIREBASE_CRASHLYTICS_COLLECTION_ENABLED = "firebase_crashlytics_collection_enabled";
    public static final String TAG = "FLTFirebaseCrashlytics";
    private MethodChannel channel;

    private i checkForUnsentReports() {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new c(this, jVar, 0));
        return jVar.f2110a;
    }

    private void crash() {
        new Handler(Looper.myLooper()).postDelayed(new a(1), 50);
    }

    private i deleteUnsentReports() {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new e(jVar, 3));
        return jVar.f2110a;
    }

    private i didCrashOnPreviousExecution() {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new c(this, jVar, 1));
        return jVar.f2110a;
    }

    private StackTraceElement generateStackTraceElement(Map<String, String> map) {
        try {
            String str = map.get(Constants.FILE);
            String str2 = map.get(Constants.LINE);
            String str3 = map.get(Constants.CLASS);
            String str4 = map.get(Constants.METHOD);
            if (str3 == null) {
                str3 = "";
            }
            Objects.requireNonNull(str2);
            return new StackTraceElement(str3, str4, str, Integer.parseInt(str2));
        } catch (Exception unused) {
            Log.e(TAG, "Unable to generate stack trace element from Dart error.");
            return null;
        }
    }

    private SharedPreferences getCrashlyticsSharedPrefs(Context context) {
        return context.getSharedPreferences("com.google.firebase.crashlytics", 0);
    }

    private void initInstance(BinaryMessenger binaryMessenger) {
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "plugins.flutter.io/firebase_crashlytics");
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(this);
        FlutterFirebasePluginRegistry.registerPlugin("plugins.flutter.io/firebase_crashlytics", this);
    }

    /* access modifiers changed from: private */
    public boolean isCrashlyticsCollectionEnabled(C2274g gVar) {
        gVar.a();
        Context context = gVar.f19463a;
        SharedPreferences crashlyticsSharedPrefs = getCrashlyticsSharedPrefs(context);
        if (crashlyticsSharedPrefs.contains(FIREBASE_CRASHLYTICS_COLLECTION_ENABLED)) {
            return crashlyticsSharedPrefs.getBoolean(FIREBASE_CRASHLYTICS_COLLECTION_ENABLED, true);
        }
        gVar.a();
        Boolean readCrashlyticsDataCollectionEnabledFromManifest = readCrashlyticsDataCollectionEnabledFromManifest(context);
        C2607b.a().b(readCrashlyticsDataCollectionEnabledFromManifest);
        return readCrashlyticsDataCollectionEnabledFromManifest.booleanValue();
    }

    /* access modifiers changed from: private */
    public void lambda$checkForUnsentReports$0(j jVar) {
        r rVar;
        try {
            C2697l lVar = C2607b.a().f21215a.f21796h;
            if (!lVar.f21773s.compareAndSet(false, true)) {
                Log.w("FirebaseCrashlytics", "checkForUnsentReports should only be called once per execution.", (Throwable) null);
                rVar = b.p(Boolean.FALSE);
            } else {
                rVar = lVar.f21770p.f2110a;
            }
            jVar.b(new HashMap<String, Object>(((Boolean) b.e(rVar)).booleanValue()) {
                final /* synthetic */ boolean val$unsentReports;

                {
                    this.val$unsentReports = r2;
                    put(Constants.UNSENT_REPORTS, Boolean.valueOf(r2));
                }
            });
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$crash$1() {
        throw new FirebaseCrashlyticsTestCrash();
    }

    /* access modifiers changed from: private */
    public static void lambda$deleteUnsentReports$2(j jVar) {
        try {
            C2697l lVar = C2607b.a().f21215a.f21796h;
            lVar.f21771q.d(Boolean.FALSE);
            r rVar = lVar.f21772r.f2110a;
            jVar.b((Object) null);
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    public void lambda$didCrashOnPreviousExecution$3(j jVar) {
        try {
            jVar.b(new HashMap<String, Object>(C2607b.a().f21215a.f21795g) {
                final /* synthetic */ boolean val$didCrashOnPreviousExecution;

                {
                    this.val$didCrashOnPreviousExecution = r2;
                    put(Constants.DID_CRASH_ON_PREVIOUS_EXECUTION, Boolean.valueOf(r2));
                }
            });
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$didReinitializeFirebaseCore$12(j jVar) {
        try {
            jVar.b((Object) null);
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$getPluginConstantsForFirebaseApp$11(j jVar, C2274g gVar) {
        try {
            jVar.b(new HashMap<String, Object>(gVar) {
                final /* synthetic */ C2274g val$firebaseApp;

                {
                    this.val$firebaseApp = r3;
                    r3.a();
                    if (r3.f19464b.equals("[DEFAULT]")) {
                        put(Constants.IS_CRASHLYTICS_COLLECTION_ENABLED, Boolean.valueOf(FlutterFirebaseCrashlyticsPlugin.this.isCrashlyticsCollectionEnabled(C2274g.e())));
                    }
                }
            });
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    public static void lambda$log$5(Map map, j jVar) {
        try {
            Object obj = map.get(Constants.MESSAGE);
            Objects.requireNonNull(obj);
            u3.r rVar = C2607b.a().f21215a;
            rVar.f21803p.f22114a.a(new C2699n(rVar, System.currentTimeMillis() - rVar.f21792d, (String) obj, 1));
            jVar.b((Object) null);
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$onMethodCall$10(MethodChannel.Result result, i iVar) {
        String str;
        if (iVar.m()) {
            result.success(iVar.i());
            return;
        }
        Exception h6 = iVar.h();
        if (h6 != null) {
            str = h6.getMessage();
        } else {
            str = "An unknown error occurred";
        }
        result.error("firebase_crashlytics", str, (Object) null);
    }

    /* access modifiers changed from: private */
    public void lambda$recordError$4(Map map, j jVar) {
        FlutterError flutterError;
        u3.r rVar;
        Map map2 = map;
        j jVar2 = jVar;
        try {
            C2607b a6 = C2607b.a();
            Object obj = map2.get(Constants.EXCEPTION);
            Objects.requireNonNull(obj);
            String str = (String) obj;
            String str2 = (String) map2.get(Constants.REASON);
            Object obj2 = map2.get(Constants.INFORMATION);
            Objects.requireNonNull(obj2);
            String str3 = (String) obj2;
            Object obj3 = map2.get(Constants.FATAL);
            Objects.requireNonNull(obj3);
            boolean booleanValue = ((Boolean) obj3).booleanValue();
            Object obj4 = map2.get(Constants.BUILD_ID);
            Objects.requireNonNull(obj4);
            String str4 = (String) obj4;
            Object obj5 = map2.get(Constants.LOADING_UNITS);
            Objects.requireNonNull(obj5);
            List<String> list = (List) obj5;
            if (str4.length() > 0) {
                u3.r rVar2 = C2607b.a().f21215a;
                rVar2.f21803p.f22114a.a(new C2701p(rVar2, "com.crashlytics.flutter.build-id.0", str4, 1));
            }
            int i6 = 0;
            for (String pVar : list) {
                i6++;
                u3.r rVar3 = C2607b.a().f21215a;
                rVar3.f21803p.f22114a.a(new C2701p(rVar3, "com.crashlytics.flutter.build-id." + i6, pVar, 1));
            }
            u3.r rVar4 = a6.f21215a;
            if (str2 != null) {
                rVar4.f21803p.f22114a.a(new C2701p(rVar4, Constants.FLUTTER_ERROR_REASON, "thrown " + str2, 0));
                flutterError = new FlutterError(str + ". Error thrown " + str2 + ".");
            } else {
                flutterError = new FlutterError(str);
            }
            FlutterError flutterError2 = flutterError;
            rVar4.f21803p.f22114a.a(new C2701p(rVar4, Constants.FLUTTER_ERROR_EXCEPTION, str, 0));
            ArrayList arrayList = new ArrayList();
            Object obj6 = map2.get(Constants.STACK_TRACE_ELEMENTS);
            Objects.requireNonNull(obj6);
            for (Map generateStackTraceElement : (List) obj6) {
                try {
                    StackTraceElement generateStackTraceElement2 = generateStackTraceElement(generateStackTraceElement);
                    if (generateStackTraceElement2 != null) {
                        arrayList.add(generateStackTraceElement2);
                    }
                } catch (Exception e4) {
                    e = e4;
                    jVar2.a(e);
                }
            }
            flutterError2.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
            if (!str3.isEmpty()) {
                rVar = rVar4;
                rVar4.f21803p.f22114a.a(new C2699n(rVar, System.currentTimeMillis() - rVar4.f21792d, str3, 1));
            } else {
                rVar = rVar4;
            }
            if (booleanValue) {
                b.v(flutterError2);
            } else {
                Map map3 = Collections.EMPTY_MAP;
                rVar.f21803p.f22114a.a(new C2700o(rVar, flutterError2, 1));
            }
            jVar2.b((Object) null);
        } catch (Exception e6) {
            e = e6;
            jVar2.a(e);
        }
    }

    /* access modifiers changed from: private */
    public static void lambda$sendUnsentReports$6(j jVar) {
        try {
            C2697l lVar = C2607b.a().f21215a.f21796h;
            lVar.f21771q.d(Boolean.TRUE);
            r rVar = lVar.f21772r.f2110a;
            jVar.b((Object) null);
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$setCrashlyticsCollectionEnabled$7(Map map, j jVar) {
        try {
            Object obj = map.get("enabled");
            Objects.requireNonNull(obj);
            C2607b.a().b((Boolean) obj);
            jVar.b(new HashMap<String, Object>() {
                {
                    put(Constants.IS_CRASHLYTICS_COLLECTION_ENABLED, Boolean.valueOf(FlutterFirebaseCrashlyticsPlugin.this.isCrashlyticsCollectionEnabled(C2274g.e())));
                }
            });
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    public static void lambda$setCustomKey$9(Map map, j jVar) {
        try {
            Object obj = map.get(Constants.KEY);
            Objects.requireNonNull(obj);
            Object obj2 = map.get("value");
            Objects.requireNonNull(obj2);
            u3.r rVar = C2607b.a().f21215a;
            rVar.f21803p.f22114a.a(new C2701p(rVar, (String) obj, (String) obj2, 0));
            jVar.b((Object) null);
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    public static void lambda$setUserIdentifier$8(Map map, j jVar) {
        try {
            Object obj = map.get(Constants.IDENTIFIER);
            Objects.requireNonNull(obj);
            u3.r rVar = C2607b.a().f21215a;
            rVar.f21803p.f22114a.a(new io.flutter.plugins.firebase.firebaseremoteconfig.b(11, rVar, (String) obj));
            jVar.b((Object) null);
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    private i log(Map<String, Object> map) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new b(map, jVar, 0));
        return jVar.f2110a;
    }

    private static Boolean readCrashlyticsDataCollectionEnabledFromManifest(Context context) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (!(packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey(FIREBASE_CRASHLYTICS_COLLECTION_ENABLED))) {
                return Boolean.valueOf(applicationInfo.metaData.getBoolean(FIREBASE_CRASHLYTICS_COLLECTION_ENABLED));
            }
        } catch (PackageManager.NameNotFoundException e4) {
            Log.e("FirebaseCrashlytics", "Could not read data collection permission from manifest", e4);
        }
        return Boolean.TRUE;
    }

    private i recordError(Map<String, Object> map) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new a(this, map, jVar, 0));
        return jVar.f2110a;
    }

    private i sendUnsentReports() {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new e(jVar, 4));
        return jVar.f2110a;
    }

    private i setCrashlyticsCollectionEnabled(Map<String, Object> map) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new a(this, map, jVar, 1));
        return jVar.f2110a;
    }

    private i setCustomKey(Map<String, Object> map) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new b(map, jVar, 2));
        return jVar.f2110a;
    }

    private i setUserIdentifier(Map<String, Object> map) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new b(map, jVar, 1));
        return jVar.f2110a;
    }

    public i didReinitializeFirebaseCore() {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new e(jVar, 5));
        return jVar.f2110a;
    }

    public i getPluginConstantsForFirebaseApp(C2274g gVar) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new C0364b(this, jVar, gVar, 14));
        return jVar.f2110a;
    }

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        initInstance(flutterPluginBinding.getBinaryMessenger());
    }

    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        MethodChannel methodChannel = this.channel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
            this.channel = null;
        }
    }

    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        i iVar;
        String str = methodCall.method;
        str.getClass();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -2094964816:
                if (str.equals("Crashlytics#didCrashOnPreviousExecution")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1437158995:
                if (str.equals("Crashlytics#recordError")) {
                    c2 = 1;
                    break;
                }
                break;
            case -1025128541:
                if (str.equals("Crashlytics#checkForUnsentReports")) {
                    c2 = 2;
                    break;
                }
                break;
            case -424770276:
                if (str.equals("Crashlytics#sendUnsentReports")) {
                    c2 = 3;
                    break;
                }
                break;
            case -108157790:
                if (str.equals("Crashlytics#setCrashlyticsCollectionEnabled")) {
                    c2 = 4;
                    break;
                }
                break;
            case 28093114:
                if (str.equals("Crashlytics#log")) {
                    c2 = 5;
                    break;
                }
                break;
            case 108415030:
                if (str.equals("Crashlytics#setCustomKey")) {
                    c2 = 6;
                    break;
                }
                break;
            case 213629529:
                if (str.equals("Crashlytics#deleteUnsentReports")) {
                    c2 = 7;
                    break;
                }
                break;
            case 679831756:
                if (str.equals("Crashlytics#setUserIdentifier")) {
                    c2 = 8;
                    break;
                }
                break;
            case 1219454365:
                if (str.equals("Crashlytics#crash")) {
                    c2 = 9;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                iVar = didCrashOnPreviousExecution();
                break;
            case 1:
                iVar = recordError((Map) methodCall.arguments());
                break;
            case 2:
                iVar = checkForUnsentReports();
                break;
            case 3:
                iVar = sendUnsentReports();
                break;
            case 4:
                iVar = setCrashlyticsCollectionEnabled((Map) methodCall.arguments());
                break;
            case 5:
                iVar = log((Map) methodCall.arguments());
                break;
            case 6:
                iVar = setCustomKey((Map) methodCall.arguments());
                break;
            case 7:
                iVar = deleteUnsentReports();
                break;
            case 8:
                iVar = setUserIdentifier((Map) methodCall.arguments());
                break;
            case 9:
                crash();
                return;
            default:
                result.notImplemented();
                return;
        }
        iVar.b(new h(25, result));
    }
}
