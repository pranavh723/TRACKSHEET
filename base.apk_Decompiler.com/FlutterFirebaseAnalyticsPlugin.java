package io.flutter.plugins.firebase.analytics;

import A.d;
import G2.i;
import G2.j;
import G2.r;
import Q3.C0364b;
import W5.b;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.C0564w;
import com.google.android.gms.internal.measurement.C2019a0;
import com.google.android.gms.internal.measurement.C2024b0;
import com.google.android.gms.internal.measurement.C2029c0;
import com.google.android.gms.internal.measurement.C2034d0;
import com.google.android.gms.internal.measurement.C2039e0;
import com.google.android.gms.internal.measurement.C2089o0;
import com.google.android.gms.internal.measurement.X;
import com.google.android.gms.internal.measurement.Y;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.q;
import f3.C2274g;
import i3.C2350a;
import i3.C2351b;
import i3.C2353d;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import m5.l;
import n5.h;
import u3.C2699n;
import w4.C2801C;

public final class FlutterFirebaseAnalyticsPlugin implements FlutterFirebasePlugin, FlutterPlugin, FirebaseAnalyticsHostApi {
    private FirebaseAnalytics analytics;
    private MethodChannel channel;
    private BinaryMessenger messenger;

    private final Bundle createBundleFromMap(Map<String, ? extends Object> map) {
        if (map == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        for (Map.Entry next : map.entrySet()) {
            String str = (String) next.getKey();
            Object value = next.getValue();
            if (value instanceof String) {
                bundle.putString(str, (String) value);
            } else if (value instanceof Integer) {
                bundle.putLong(str, (long) ((Number) value).intValue());
            } else if (value instanceof Long) {
                bundle.putLong(str, ((Number) value).longValue());
            } else if (value instanceof Double) {
                bundle.putDouble(str, ((Number) value).doubleValue());
            } else if (value instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) value).booleanValue());
            } else if (value == null) {
                bundle.putString(str, (String) null);
            } else if (value instanceof Iterable) {
                ArrayList arrayList = new ArrayList();
                for (Object next2 : (Iterable) value) {
                    if (next2 instanceof Map) {
                        arrayList.add(createBundleFromMap((Map) next2));
                    } else if (next2 != null) {
                        String canonicalName = next2.getClass().getCanonicalName();
                        throw new IllegalArgumentException("Unsupported value type: " + canonicalName + " in list at key " + str);
                    }
                }
                bundle.putParcelableArrayList(str, arrayList);
            } else if (value instanceof Map) {
                bundle.putParcelable(str, createBundleFromMap((Map) value));
            } else {
                throw new IllegalArgumentException(d.j("Unsupported value type: ", value.getClass().getCanonicalName()));
            }
        }
        return bundle;
    }

    /* access modifiers changed from: private */
    public static final void didReinitializeFirebaseCore$lambda$1(j jVar) {
        try {
            jVar.b((Object) null);
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    public static final void getAppInstanceId$lambda$20(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, l lVar, i iVar) {
        h.e("task", iVar);
        flutterFirebaseAnalyticsPlugin.handleTypedTaskResult(iVar, lVar);
    }

    /* access modifiers changed from: private */
    public static final void getPluginConstantsForFirebaseApp$lambda$0(j jVar) {
        try {
            jVar.b(new HashMap());
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    public static final void getSessionId$lambda$21(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, l lVar, i iVar) {
        h.e("task", iVar);
        flutterFirebaseAnalyticsPlugin.handleTypedTaskResult(iVar, lVar);
    }

    private final i handleGetAppInstanceId() {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new f(jVar, this, 0));
        r rVar = jVar.f2110a;
        h.d("getTask(...)", rVar);
        return rVar;
    }

    /* access modifiers changed from: private */
    public static final void handleGetAppInstanceId$lambda$11(j jVar, FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin) {
        r rVar;
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics != null) {
                try {
                    rVar = b.g(firebaseAnalytics.b(), new C2353d(firebaseAnalytics, 0));
                } catch (RuntimeException e4) {
                    C2089o0 o0Var = firebaseAnalytics.f18772a;
                    o0Var.getClass();
                    o0Var.c(new C2039e0(o0Var, "Failed to schedule task for getAppInstanceId", (Exception) null));
                    rVar = b.o(e4);
                }
                jVar.b(b.e(rVar));
                return;
            }
            h.i("analytics");
            throw null;
        } catch (Exception e6) {
            jVar.a(e6);
        }
    }

    private final i handleGetSessionId() {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new f(jVar, this, 2));
        r rVar = jVar.f2110a;
        h.d("getTask(...)", rVar);
        return rVar;
    }

    /* access modifiers changed from: private */
    public static final void handleGetSessionId$lambda$2(j jVar, FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin) {
        r rVar;
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics != null) {
                try {
                    rVar = b.g(firebaseAnalytics.b(), new C2353d(firebaseAnalytics, 1));
                } catch (RuntimeException e4) {
                    C2089o0 o0Var = firebaseAnalytics.f18772a;
                    o0Var.getClass();
                    o0Var.c(new C2039e0(o0Var, "Failed to schedule task for getSessionId", (Exception) null));
                    rVar = b.o(e4);
                }
                jVar.b(b.e(rVar));
                return;
            }
            h.i("analytics");
            throw null;
        } catch (Exception e6) {
            jVar.a(e6);
        }
    }

    private final i handleLogEvent(Map<String, ? extends Object> map) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new c(map, this, jVar, 1));
        r rVar = jVar.f2110a;
        h.d("getTask(...)", rVar);
        return rVar;
    }

    /* access modifiers changed from: private */
    public static final void handleLogEvent$lambda$3(Map map, FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, j jVar) {
        try {
            Object obj = map.get(Constants.EVENT_NAME);
            Objects.requireNonNull(obj);
            String str = (String) obj;
            Bundle createBundleFromMap = flutterFirebaseAnalyticsPlugin.createBundleFromMap((Map) map.get(Constants.PARAMETERS));
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics != null) {
                C2089o0 o0Var = firebaseAnalytics.f18772a;
                o0Var.getClass();
                o0Var.c(new X(o0Var, (String) null, str, createBundleFromMap, false));
                jVar.b((Object) null);
                return;
            }
            h.i("analytics");
            throw null;
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    private final i handleResetAnalyticsData() {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new f(jVar, this));
        r rVar = jVar.f2110a;
        h.d("getTask(...)", rVar);
        return rVar;
    }

    /* access modifiers changed from: private */
    public static final void handleResetAnalyticsData$lambda$8(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, j jVar) {
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics != null) {
                C2089o0 o0Var = firebaseAnalytics.f18772a;
                o0Var.getClass();
                o0Var.c(new C2029c0(o0Var));
                jVar.b((Object) null);
                return;
            }
            h.i("analytics");
            throw null;
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    private final i handleSetAnalyticsCollectionEnabled(boolean z3) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new q(this, z3, jVar, 1));
        r rVar = jVar.f2110a;
        h.d("getTask(...)", rVar);
        return rVar;
    }

    /* access modifiers changed from: private */
    public static final void handleSetAnalyticsCollectionEnabled$lambda$5(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, boolean z3, j jVar) {
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics != null) {
                Boolean valueOf = Boolean.valueOf(z3);
                C2089o0 o0Var = firebaseAnalytics.f18772a;
                o0Var.getClass();
                o0Var.c(new C2024b0(o0Var, valueOf));
                jVar.b((Object) null);
                return;
            }
            h.i("analytics");
            throw null;
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    private final i handleSetConsent(Map<String, Boolean> map) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new c(map, this, jVar, 0));
        r rVar = jVar.f2110a;
        h.d("getTask(...)", rVar);
        return rVar;
    }

    /* access modifiers changed from: private */
    public static final void handleSetConsent$lambda$9(Map map, FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, j jVar) {
        C2350a aVar;
        C2350a aVar2;
        C2350a aVar3;
        try {
            Boolean bool = (Boolean) map.get(Constants.AD_STORAGE_CONSENT_GRANTED);
            Boolean bool2 = (Boolean) map.get(Constants.ANALYTICS_STORAGE_CONSENT_GRANTED);
            Boolean bool3 = (Boolean) map.get(Constants.AD_PERSONALIZATION_SIGNALS_CONSENT_GRANTED);
            Boolean bool4 = (Boolean) map.get(Constants.AD_USER_DATA_CONSENT_GRANTED);
            HashMap hashMap = new HashMap();
            C2350a aVar4 = C2350a.f19931s;
            C2350a aVar5 = C2350a.f19930r;
            if (bool != null) {
                C2351b bVar = C2351b.f19933r;
                if (bool.booleanValue()) {
                    aVar3 = aVar5;
                } else {
                    aVar3 = aVar4;
                }
                hashMap.put(bVar, aVar3);
            }
            if (bool2 != null) {
                C2351b bVar2 = C2351b.f19934s;
                if (bool2.booleanValue()) {
                    aVar2 = aVar5;
                } else {
                    aVar2 = aVar4;
                }
                hashMap.put(bVar2, aVar2);
            }
            if (bool3 != null) {
                C2351b bVar3 = C2351b.f19936u;
                if (bool3.booleanValue()) {
                    aVar = aVar5;
                } else {
                    aVar = aVar4;
                }
                hashMap.put(bVar3, aVar);
            }
            if (bool4 != null) {
                C2351b bVar4 = C2351b.f19935t;
                if (bool4.booleanValue()) {
                    aVar4 = aVar5;
                }
                hashMap.put(bVar4, aVar4);
            }
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics != null) {
                firebaseAnalytics.a(hashMap);
                jVar.b((Object) null);
                return;
            }
            h.i("analytics");
            throw null;
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    private final i handleSetDefaultEventParameters(Map<String, ? extends Object> map) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new c(this, map, jVar));
        r rVar = jVar.f2110a;
        h.d("getTask(...)", rVar);
        return rVar;
    }

    /* access modifiers changed from: private */
    public static final void handleSetDefaultEventParameters$lambda$10(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, Map map, j jVar) {
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics != null) {
                Bundle createBundleFromMap = flutterFirebaseAnalyticsPlugin.createBundleFromMap(map);
                if (createBundleFromMap != null) {
                    createBundleFromMap = new Bundle(createBundleFromMap);
                }
                C2089o0 o0Var = firebaseAnalytics.f18772a;
                o0Var.getClass();
                o0Var.c(new Y(o0Var, createBundleFromMap, 2));
                jVar.b((Object) null);
                return;
            }
            h.i("analytics");
            throw null;
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    private final i handleSetSessionTimeoutDuration(long j) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new C2699n(this, j, jVar, 2));
        r rVar = jVar.f2110a;
        h.d("getTask(...)", rVar);
        return rVar;
    }

    /* access modifiers changed from: private */
    public static final void handleSetSessionTimeoutDuration$lambda$6(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, long j, j jVar) {
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics != null) {
                C2089o0 o0Var = firebaseAnalytics.f18772a;
                o0Var.getClass();
                o0Var.c(new C2034d0(o0Var, j));
                jVar.b((Object) null);
                return;
            }
            h.i("analytics");
            throw null;
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    private final i handleSetUserId(String str) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new C0364b(this, str, jVar, 12));
        r rVar = jVar.f2110a;
        h.d("getTask(...)", rVar);
        return rVar;
    }

    /* access modifiers changed from: private */
    public static final void handleSetUserId$lambda$4(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, String str, j jVar) {
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics != null) {
                C2089o0 o0Var = firebaseAnalytics.f18772a;
                o0Var.getClass();
                o0Var.c(new C2019a0(o0Var, str, 0));
                jVar.b((Object) null);
                return;
            }
            h.i("analytics");
            throw null;
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    private final i handleSetUserProperty(String str, String str2) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new Q3.q(this, str, str2, jVar, 2));
        r rVar = jVar.f2110a;
        h.d("getTask(...)", rVar);
        return rVar;
    }

    /* access modifiers changed from: private */
    public static final void handleSetUserProperty$lambda$7(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, String str, String str2, j jVar) {
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics != null) {
                C2089o0 o0Var = firebaseAnalytics.f18772a;
                o0Var.getClass();
                o0Var.c(new X(o0Var, (String) null, str, (Object) str2, false));
                jVar.b((Object) null);
                return;
            }
            h.i("analytics");
            throw null;
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    private final <T> void handleTypedTaskResult(i iVar, l lVar) {
        String str;
        if (iVar.m()) {
            lVar.d(new Y4.i(iVar.i()));
            return;
        }
        Exception h6 = iVar.h();
        if (h6 == null || (str = h6.getMessage()) == null) {
            str = "An unknown error occurred";
        }
        C0564w.q(C2801C.o(new FlutterError("firebase_analytics", str, (Object) null)), lVar);
    }

    private final void handleVoidTaskResult(i iVar, l lVar) {
        String str;
        if (iVar.m()) {
            C0564w.r(Y4.l.f6971a, lVar);
            return;
        }
        Exception h6 = iVar.h();
        if (h6 == null || (str = h6.getMessage()) == null) {
            str = "An unknown error occurred";
        }
        C0564w.q(C2801C.o(new FlutterError("firebase_analytics", str, (Object) null)), lVar);
    }

    private final void initInstance(BinaryMessenger binaryMessenger, Context context) {
        this.analytics = FirebaseAnalytics.getInstance(context);
        this.channel = new MethodChannel(binaryMessenger, "plugins.flutter.io/firebase_analytics");
        BinaryMessenger binaryMessenger2 = binaryMessenger;
        FirebaseAnalyticsHostApi.Companion.setUp$default(FirebaseAnalyticsHostApi.Companion, binaryMessenger2, this, (String) null, 4, (Object) null);
        FlutterFirebasePluginRegistry.registerPlugin("plugins.flutter.io/firebase_analytics", this);
        this.messenger = binaryMessenger2;
    }

    /* access modifiers changed from: private */
    public static final void logEvent$lambda$12(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, l lVar, i iVar) {
        h.e("task", iVar);
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(iVar, lVar);
    }

    /* access modifiers changed from: private */
    public static final void resetAnalyticsData$lambda$16(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, l lVar, i iVar) {
        h.e("task", iVar);
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(iVar, lVar);
    }

    /* access modifiers changed from: private */
    public static final void setAnalyticsCollectionEnabled$lambda$15(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, l lVar, i iVar) {
        h.e("task", iVar);
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(iVar, lVar);
    }

    /* access modifiers changed from: private */
    public static final void setConsent$lambda$18(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, l lVar, i iVar) {
        h.e("task", iVar);
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(iVar, lVar);
    }

    /* access modifiers changed from: private */
    public static final void setDefaultEventParameters$lambda$19(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, l lVar, i iVar) {
        h.e("task", iVar);
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(iVar, lVar);
    }

    /* access modifiers changed from: private */
    public static final void setSessionTimeoutDuration$lambda$17(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, l lVar, i iVar) {
        h.e("task", iVar);
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(iVar, lVar);
    }

    /* access modifiers changed from: private */
    public static final void setUserId$lambda$13(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, l lVar, i iVar) {
        h.e("task", iVar);
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(iVar, lVar);
    }

    /* access modifiers changed from: private */
    public static final void setUserProperty$lambda$14(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, l lVar, i iVar) {
        h.e("task", iVar);
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(iVar, lVar);
    }

    public i didReinitializeFirebaseCore() {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new e(jVar, 1));
        r rVar = jVar.f2110a;
        h.d("getTask(...)", rVar);
        return rVar;
    }

    public void getAppInstanceId(l lVar) {
        h.e("callback", lVar);
        handleGetAppInstanceId().b(new d(this, lVar, 9));
    }

    public i getPluginConstantsForFirebaseApp(C2274g gVar) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new e(jVar, 0));
        r rVar = jVar.f2110a;
        h.d("getTask(...)", rVar);
        return rVar;
    }

    public void getSessionId(l lVar) {
        h.e("callback", lVar);
        handleGetSessionId().b(new d(this, lVar, 6));
    }

    public void initiateOnDeviceConversionMeasurement(Map<String, String> map, l lVar) {
        h.e("arguments", map);
        h.e("callback", lVar);
        C0564w.q(C2801C.o(new FlutterError("unimplemented", "initiateOnDeviceConversionMeasurement is only available on iOS.", (Object) null)), lVar);
    }

    public void logEvent(Map<String, ? extends Object> map, l lVar) {
        h.e("event", map);
        h.e("callback", lVar);
        handleLogEvent(map).b(new d(this, lVar, 3));
    }

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        h.e("binding", flutterPluginBinding);
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        h.d("getBinaryMessenger(...)", binaryMessenger);
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        h.d("getApplicationContext(...)", applicationContext);
        initInstance(binaryMessenger, applicationContext);
    }

    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        h.e("binding", flutterPluginBinding);
        MethodChannel methodChannel = this.channel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
        }
        BinaryMessenger binaryMessenger = this.messenger;
        if (binaryMessenger != null) {
            FirebaseAnalyticsHostApi.Companion companion = FirebaseAnalyticsHostApi.Companion;
            h.b(binaryMessenger);
            FirebaseAnalyticsHostApi.Companion.setUp$default(companion, binaryMessenger, (FirebaseAnalyticsHostApi) null, (String) null, 4, (Object) null);
            this.channel = null;
            this.messenger = null;
            return;
        }
        throw new IllegalStateException("Required value was null.");
    }

    public void resetAnalyticsData(l lVar) {
        h.e("callback", lVar);
        handleResetAnalyticsData().b(new d(this, lVar, 2));
    }

    public void setAnalyticsCollectionEnabled(boolean z3, l lVar) {
        h.e("callback", lVar);
        handleSetAnalyticsCollectionEnabled(z3).b(new d(this, lVar, 5));
    }

    public void setConsent(Map<String, Boolean> map, l lVar) {
        h.e("consent", map);
        h.e("callback", lVar);
        handleSetConsent(map).b(new d(this, lVar, 0));
    }

    public void setDefaultEventParameters(Map<String, ? extends Object> map, l lVar) {
        h.e("callback", lVar);
        handleSetDefaultEventParameters(map).b(new d(this, lVar, 1));
    }

    public void setSessionTimeoutDuration(long j, l lVar) {
        h.e("callback", lVar);
        handleSetSessionTimeoutDuration(j).b(new d(this, lVar, 8));
    }

    public void setUserId(String str, l lVar) {
        h.e("callback", lVar);
        handleSetUserId(str).b(new d(this, lVar, 7));
    }

    public void setUserProperty(String str, String str2, l lVar) {
        h.e(Constants.NAME, str);
        h.e("callback", lVar);
        handleSetUserProperty(str, str2).b(new d(this, lVar, 4));
    }
}
