package io.flutter.plugins.firebase.firebaseremoteconfig;

import G2.i;
import G2.r;
import Q3.A;
import Q3.C0364b;
import Q3.C0375m;
import S3.C0398u;
import W5.b;
import Y0.V;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.fragment.app.C0564w;
import b4.C0631d;
import com.google.android.gms.internal.ads.C1315k;
import com.google.android.gms.internal.ads.C1508oG;
import f3.C2274g;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugins.firebase.analytics.Constants;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import io.flutter.plugins.firebase.firebaseremoteconfig.FirebaseRemoteConfigHostApi;
import j4.d;
import j4.j;
import j4.m;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import k4.c;
import k4.f;
import k4.g;
import k4.n;
import m5.l;
import n5.e;
import n5.h;
import org.json.JSONException;
import org.json.JSONObject;
import p3.C2585i;
import w4.C2801C;

public final class FirebaseRemoteConfigPlugin implements FlutterFirebasePlugin, FlutterPlugin, EventChannel.StreamHandler, FirebaseRemoteConfigHostApi {
    public static final Companion Companion = new Companion((e) null);
    public static final String EVENT_CHANNEL = "plugins.flutter.io/firebase_remote_config_updated";
    public static final String METHOD_CHANNEL = "plugins.flutter.io/firebase_remote_config";
    public static final String TAG = "FRCPlugin";
    private EventChannel eventChannel;
    private final Map<String, g> listenersMap = new HashMap();
    /* access modifiers changed from: private */
    public final Handler mainThreadHandler = new Handler(Looper.getMainLooper());
    private BinaryMessenger messenger;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        private Companion() {
        }
    }

    /* access modifiers changed from: private */
    public static final void activate$lambda$5(l lVar, FirebaseRemoteConfigPlugin firebaseRemoteConfigPlugin, i iVar) {
        h.e("task", iVar);
        if (iVar.m()) {
            lVar.d(new Y4.i(iVar.i()));
        } else {
            firebaseRemoteConfigPlugin.handleFailure(lVar, iVar.h());
        }
    }

    private final Map<String, Object> createRemoteConfigValueMap(j jVar) {
        byte[] bArr;
        HashMap hashMap = new HashMap();
        n nVar = (n) jVar;
        if (nVar.f20343b == 0) {
            bArr = j4.e.f20234l;
        } else {
            bArr = nVar.f20342a.getBytes(f.f20300e);
        }
        hashMap.put("value", bArr);
        hashMap.put("source", mapValueSource(nVar.f20343b));
        return hashMap;
    }

    /* access modifiers changed from: private */
    public static final void didReinitializeFirebaseCore$lambda$1(FirebaseRemoteConfigPlugin firebaseRemoteConfigPlugin, G2.j jVar) {
        try {
            firebaseRemoteConfigPlugin.removeEventListeners();
            jVar.b((Object) null);
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    public static final void ensureInitialized$lambda$8(l lVar, FirebaseRemoteConfigPlugin firebaseRemoteConfigPlugin, i iVar) {
        h.e("task", iVar);
        if (iVar.m()) {
            C0564w.r(Y4.l.f6971a, lVar);
        } else {
            firebaseRemoteConfigPlugin.handleFailure(lVar, iVar.h());
        }
    }

    /* access modifiers changed from: private */
    public static final void fetch$lambda$3(l lVar, FirebaseRemoteConfigPlugin firebaseRemoteConfigPlugin, i iVar) {
        h.e("task", iVar);
        if (iVar.m()) {
            C0564w.r(Y4.l.f6971a, lVar);
        } else {
            firebaseRemoteConfigPlugin.handleFailure(lVar, iVar.h());
        }
    }

    /* access modifiers changed from: private */
    public static final void fetchAndActivate$lambda$4(l lVar, FirebaseRemoteConfigPlugin firebaseRemoteConfigPlugin, i iVar) {
        h.e("task", iVar);
        if (iVar.m()) {
            lVar.d(new Y4.i(iVar.i()));
        } else {
            firebaseRemoteConfigPlugin.handleFailure(lVar, iVar.h());
        }
    }

    private final Map<String, Object> getConfigProperties(j4.e eVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("fetchTimeout", Long.valueOf(eVar.c().f20341c.f14764a));
        hashMap.put("minimumFetchInterval", Long.valueOf(eVar.c().f20341c.f14765b));
        hashMap.put("lastFetchTime", Long.valueOf(eVar.c().f20339a));
        hashMap.put("lastFetchStatus", mapLastFetchStatus(eVar.c().f20340b));
        return hashMap;
    }

    /* access modifiers changed from: private */
    public static final void getPluginConstantsForFirebaseApp$lambda$0(C2274g gVar, FirebaseRemoteConfigPlugin firebaseRemoteConfigPlugin, G2.j jVar) {
        try {
            j4.e a6 = ((m) gVar.c(m.class)).a();
            h.d("getInstance(...)", a6);
            HashMap hashMap = new HashMap(firebaseRemoteConfigPlugin.getConfigProperties(a6));
            hashMap.put(Constants.PARAMETERS, firebaseRemoteConfigPlugin.parseParameters(a6.b()));
            jVar.b(hashMap);
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    private final j4.e getRemoteConfig(String str) {
        j4.e a6 = ((m) C2274g.f(str).c(m.class)).a();
        h.d("getInstance(...)", a6);
        return a6;
    }

    private final <T> void handleFailure(l lVar, Exception exc) {
        String str;
        String message;
        HashMap hashMap = new HashMap();
        if (exc instanceof j4.h) {
            hashMap.put("code", "throttled");
            hashMap.put(io.flutter.plugins.firebase.crashlytics.Constants.MESSAGE, "frequency of requests exceeds throttled limits");
        } else if (exc instanceof j4.f) {
            hashMap.put("code", "internal");
            hashMap.put(io.flutter.plugins.firebase.crashlytics.Constants.MESSAGE, "internal remote config fetch error");
        } else if (exc instanceof j4.i) {
            hashMap.put("code", "remote-config-server-error");
            j4.i iVar = (j4.i) exc;
            hashMap.put(io.flutter.plugins.firebase.crashlytics.Constants.MESSAGE, iVar.getMessage());
            Throwable cause = iVar.getCause();
            if (!(cause == null || (message = cause.getMessage()) == null || !v5.e.V(message, "Forbidden"))) {
                hashMap.put("code", "forbidden");
            }
        } else {
            hashMap.put("code", "unknown");
            hashMap.put(io.flutter.plugins.firebase.crashlytics.Constants.MESSAGE, "unknown remote config error");
        }
        if (exc != null) {
            str = exc.getMessage();
        } else {
            str = null;
        }
        C0564w.q(C2801C.o(new FlutterError("firebase_remote_config", str, hashMap)), lVar);
    }

    private final String mapLastFetchStatus(int i6) {
        if (i6 == -1) {
            return "success";
        }
        if (i6 == 0) {
            return "noFetchYet";
        }
        if (i6 == 1 || i6 != 2) {
            return "failure";
        }
        return "throttled";
    }

    private final String mapValueSource(int i6) {
        if (i6 == 0) {
            return "static";
        }
        if (i6 == 1) {
            return "default";
        }
        if (i6 != 2) {
            return "static";
        }
        return "remote";
    }

    private final Map<String, Object> parseParameters(Map<String, ? extends j> map) {
        HashMap hashMap = new HashMap();
        for (String next : map.keySet()) {
            Object obj = map.get(next);
            h.b(obj);
            hashMap.put(next, createRemoteConfigValueMap((j) obj));
        }
        return hashMap;
    }

    private final void removeEventListeners() {
        for (g next : this.listenersMap.values()) {
            V v6 = next.f20306b;
            FirebaseRemoteConfigPlugin$onListen$1 firebaseRemoteConfigPlugin$onListen$1 = next.f20305a;
            synchronized (v6) {
                ((LinkedHashSet) v6.f6797s).remove(firebaseRemoteConfigPlugin$onListen$1);
            }
        }
        this.listenersMap.clear();
    }

    /* access modifiers changed from: private */
    public static final void setConfigSettings$lambda$6(l lVar, FirebaseRemoteConfigPlugin firebaseRemoteConfigPlugin, i iVar) {
        h.e("task", iVar);
        if (iVar.m()) {
            C0564w.r(Y4.l.f6971a, lVar);
        } else {
            firebaseRemoteConfigPlugin.handleFailure(lVar, iVar.h());
        }
    }

    private final i setCustomSignals(j4.e eVar, Map<String, ? extends Object> map) {
        G2.j jVar = new G2.j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new C0364b(map, eVar, jVar, 15));
        r rVar = jVar.f2110a;
        h.d("getTask(...)", rVar);
        return rVar;
    }

    /* access modifiers changed from: private */
    public static final void setCustomSignals$lambda$2(Map map, j4.e eVar, G2.j jVar) {
        try {
            A a6 = new A(13, false);
            a6.f5106s = new HashMap();
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    ((HashMap) a6.f5106s).put(str, (String) value);
                } else if (value instanceof Long) {
                    ((HashMap) a6.f5106s).put(str, Long.toString(((Number) value).longValue()));
                } else if (value instanceof Integer) {
                    ((HashMap) a6.f5106s).put(str, Long.toString((long) ((Number) value).intValue()));
                } else if (value instanceof Double) {
                    ((HashMap) a6.f5106s).put(str, Double.toString(((Number) value).doubleValue()));
                } else if (value == null) {
                    ((HashMap) a6.f5106s).put(str, (Object) null);
                }
            }
            C0398u uVar = new C0398u(a6);
            eVar.getClass();
            b.e(b.g(eVar.f20236b, new C0375m(4, eVar, uVar)));
            jVar.b((Object) null);
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    public static final void setCustomSignals$lambda$9(l lVar, FirebaseRemoteConfigPlugin firebaseRemoteConfigPlugin, i iVar) {
        h.e("task", iVar);
        if (iVar.m()) {
            C0564w.r(Y4.l.f6971a, lVar);
        } else {
            firebaseRemoteConfigPlugin.handleFailure(lVar, iVar.h());
        }
    }

    /* access modifiers changed from: private */
    public static final void setDefaults$lambda$7(l lVar, FirebaseRemoteConfigPlugin firebaseRemoteConfigPlugin, i iVar) {
        h.e("task", iVar);
        if (iVar.m()) {
            C0564w.r(Y4.l.f6971a, lVar);
        } else {
            firebaseRemoteConfigPlugin.handleFailure(lVar, iVar.h());
        }
    }

    private final void setupChannel(BinaryMessenger binaryMessenger) {
        BinaryMessenger binaryMessenger2 = binaryMessenger;
        FirebaseRemoteConfigHostApi.Companion.setUp$default(FirebaseRemoteConfigHostApi.Companion, binaryMessenger2, this, (String) null, 4, (Object) null);
        FlutterFirebasePluginRegistry.registerPlugin(METHOD_CHANNEL, this);
        EventChannel eventChannel2 = new EventChannel(binaryMessenger2, EVENT_CHANNEL);
        this.eventChannel = eventChannel2;
        eventChannel2.setStreamHandler(this);
        this.messenger = binaryMessenger2;
    }

    private final void tearDownChannel() {
        BinaryMessenger binaryMessenger = this.messenger;
        if (binaryMessenger != null) {
            FirebaseRemoteConfigHostApi.Companion companion = FirebaseRemoteConfigHostApi.Companion;
            h.b(binaryMessenger);
            FirebaseRemoteConfigHostApi.Companion.setUp$default(companion, binaryMessenger, (FirebaseRemoteConfigHostApi) null, (String) null, 4, (Object) null);
            this.messenger = null;
            EventChannel eventChannel2 = this.eventChannel;
            h.b(eventChannel2);
            eventChannel2.setStreamHandler((EventChannel.StreamHandler) null);
            this.eventChannel = null;
            removeEventListeners();
            return;
        }
        throw new IllegalStateException("Required value was null.");
    }

    public void activate(String str, l lVar) {
        h.e("appName", str);
        h.e("callback", lVar);
        j4.e remoteConfig = getRemoteConfig(str);
        i b6 = remoteConfig.f20237c.b();
        i b7 = remoteConfig.f20238d.b();
        b.D(b6, b7).g(remoteConfig.f20236b, new B1.f(remoteConfig, b6, b7, 13)).b(new c(lVar, this, 6));
    }

    public i didReinitializeFirebaseCore() {
        G2.j jVar = new G2.j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new b(0, this, jVar));
        r rVar = jVar.f2110a;
        h.d("getTask(...)", rVar);
        return rVar;
    }

    public void ensureInitialized(String str, l lVar) {
        h.e("appName", str);
        h.e("callback", lVar);
        j4.e remoteConfig = getRemoteConfig(str);
        i b6 = remoteConfig.f20238d.b();
        i b7 = remoteConfig.f20239e.b();
        i b8 = remoteConfig.f20237c.b();
        C3.e eVar = new C3.e(5, remoteConfig);
        Executor executor = remoteConfig.f20236b;
        r g6 = b.g(executor, eVar);
        C0631d dVar = (C0631d) remoteConfig.f20243i;
        b.D(b6, b7, b8, g6, dVar.c(), dVar.d()).f(executor, new A1.h(27, g6)).b(new c(lVar, this, 4));
    }

    public void fetch(String str, l lVar) {
        h.e("appName", str);
        h.e("callback", lVar);
        getRemoteConfig(str).a().b(new c(lVar, this, 0));
    }

    public void fetchAndActivate(String str, l lVar) {
        h.e("appName", str);
        h.e("callback", lVar);
        j4.e remoteConfig = getRemoteConfig(str);
        remoteConfig.a().n(remoteConfig.f20236b, new d(remoteConfig)).b(new c(lVar, this, 3));
    }

    public void getAll(String str, l lVar) {
        h.e("appName", str);
        h.e("callback", lVar);
        lVar.d(new Y4.i(parseParameters(getRemoteConfig(str).b())));
    }

    public i getPluginConstantsForFirebaseApp(C2274g gVar) {
        h.e("firebaseApp", gVar);
        G2.j jVar = new G2.j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new C0364b(gVar, this, jVar, 16));
        r rVar = jVar.f2110a;
        h.d("getTask(...)", rVar);
        return rVar;
    }

    public void getProperties(String str, l lVar) {
        h.e("appName", str);
        h.e("callback", lVar);
        lVar.d(new Y4.i(getConfigProperties(getRemoteConfig(str))));
    }

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        h.e("binding", flutterPluginBinding);
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        h.d("getBinaryMessenger(...)", binaryMessenger);
        setupChannel(binaryMessenger);
    }

    public void onCancel(Object obj) {
        h.e("arguments", obj);
        Object obj2 = ((Map) obj).get("appName");
        Objects.requireNonNull(obj2);
        String str = (String) obj2;
        g gVar = this.listenersMap.get(str);
        if (gVar != null) {
            V v6 = gVar.f20306b;
            FirebaseRemoteConfigPlugin$onListen$1 firebaseRemoteConfigPlugin$onListen$1 = gVar.f20305a;
            synchronized (v6) {
                ((LinkedHashSet) v6.f6797s).remove(firebaseRemoteConfigPlugin$onListen$1);
            }
            this.listenersMap.remove(str);
        }
    }

    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        h.e("binding", flutterPluginBinding);
        tearDownChannel();
    }

    public void onListen(Object obj, EventChannel.EventSink eventSink) {
        g gVar;
        h.e("arguments", obj);
        h.e("events", eventSink);
        Object obj2 = ((Map) obj).get("appName");
        Objects.requireNonNull(obj2);
        String str = (String) obj2;
        j4.e remoteConfig = getRemoteConfig(str);
        Map<String, g> map = this.listenersMap;
        FirebaseRemoteConfigPlugin$onListen$1 firebaseRemoteConfigPlugin$onListen$1 = new FirebaseRemoteConfigPlugin$onListen$1(this, eventSink);
        V v6 = remoteConfig.j;
        synchronized (v6) {
            ((LinkedHashSet) v6.f6797s).add(firebaseRemoteConfigPlugin$onListen$1);
            v6.b();
            gVar = new g(v6, firebaseRemoteConfigPlugin$onListen$1);
        }
        map.put(str, gVar);
    }

    public void setConfigSettings(String str, RemoteConfigPigeonSettings remoteConfigPigeonSettings, l lVar) {
        h.e("appName", str);
        h.e("settings", remoteConfigPigeonSettings);
        h.e("callback", lVar);
        C1315k kVar = new C1315k(1);
        long fetchTimeoutSeconds = remoteConfigPigeonSettings.getFetchTimeoutSeconds();
        if (fetchTimeoutSeconds >= 0) {
            kVar.f14764a = fetchTimeoutSeconds;
            kVar.a(remoteConfigPigeonSettings.getMinimumFetchIntervalSeconds());
            C1315k kVar2 = new C1315k(kVar);
            j4.e remoteConfig = getRemoteConfig(str);
            remoteConfig.getClass();
            b.g(remoteConfig.f20236b, new C0375m(5, remoteConfig, kVar2)).b(new c(lVar, this, 1));
            return;
        }
        throw new IllegalArgumentException(String.format("Fetch connection timeout has to be a non-negative number. %d is an invalid argument", new Object[]{Long.valueOf(fetchTimeoutSeconds)}));
    }

    public void setDefaults(String str, Map<String, ? extends Object> map, l lVar) {
        i iVar;
        h.e("appName", str);
        h.e("defaultParameters", map);
        h.e("callback", lVar);
        j4.e remoteConfig = getRemoteConfig(str);
        remoteConfig.getClass();
        HashMap hashMap = new HashMap();
        for (Map.Entry next : map.entrySet()) {
            Object value = next.getValue();
            if (value instanceof byte[]) {
                hashMap.put((String) next.getKey(), new String((byte[]) value));
            } else {
                hashMap.put((String) next.getKey(), value.toString());
            }
        }
        try {
            C1508oG c2 = c.c();
            c2.f15539b = new JSONObject(hashMap);
            iVar = remoteConfig.f20239e.d(c2.a()).n(C2585i.f21149r, new Z2.c(22));
        } catch (JSONException e4) {
            Log.e("FirebaseRemoteConfig", "The provided defaults map could not be processed.", e4);
            iVar = b.p((Object) null);
        }
        iVar.b(new c(lVar, this, 5));
    }

    public void setCustomSignals(String str, Map<String, ? extends Object> map, l lVar) {
        h.e("appName", str);
        h.e("customSignals", map);
        h.e("callback", lVar);
        setCustomSignals(getRemoteConfig(str), map).b(new c(lVar, this, 2));
    }
}
