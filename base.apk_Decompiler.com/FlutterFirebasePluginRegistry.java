package io.flutter.plugins.firebase.core;

import G2.i;
import G2.j;
import W5.b;
import f3.C2274g;
import io.flutter.plugins.firebase.analytics.e;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

public class FlutterFirebasePluginRegistry {
    private static final Map<String, FlutterFirebasePlugin> registeredPlugins = new WeakHashMap();

    public static i didReinitializeFirebaseCore() {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new e(jVar, 2));
        return jVar.f2110a;
    }

    public static i getPluginConstantsForFirebaseApp(C2274g gVar) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new A1.e(29, gVar, jVar));
        return jVar.f2110a;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$didReinitializeFirebaseCore$1(j jVar) {
        try {
            for (Map.Entry<String, FlutterFirebasePlugin> value : registeredPlugins.entrySet()) {
                b.e(((FlutterFirebasePlugin) value.getValue()).didReinitializeFirebaseCore());
            }
            jVar.b((Object) null);
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$getPluginConstantsForFirebaseApp$0(C2274g gVar, j jVar) {
        try {
            Map<String, FlutterFirebasePlugin> map = registeredPlugins;
            HashMap hashMap = new HashMap(map.size());
            for (Map.Entry next : map.entrySet()) {
                hashMap.put((String) next.getKey(), b.e(((FlutterFirebasePlugin) next.getValue()).getPluginConstantsForFirebaseApp(gVar)));
            }
            jVar.b(hashMap);
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    public static void registerPlugin(String str, FlutterFirebasePlugin flutterFirebasePlugin) {
        registeredPlugins.put(str, flutterFirebasePlugin);
    }
}
