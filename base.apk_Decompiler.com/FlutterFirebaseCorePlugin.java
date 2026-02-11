package io.flutter.plugins.firebase.core;

import A1.e;
import A1.h;
import G2.i;
import G2.j;
import Q3.C0364b;
import Q3.q;
import W5.b;
import android.content.Context;
import f3.C2274g;
import f3.C2277j;
import h2.C2323c;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class FlutterFirebaseCorePlugin implements FlutterPlugin, GeneratedAndroidFirebaseCore.FirebaseCoreHostApi, GeneratedAndroidFirebaseCore.FirebaseAppHostApi {
    public static Map<String, String> customAuthDomain = new HashMap();
    private Context applicationContext;
    private boolean coreInitialized = false;

    private i firebaseAppToMap(C2274g gVar) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new C0364b(this, gVar, jVar, 13));
        return jVar.f2110a;
    }

    private GeneratedAndroidFirebaseCore.CoreFirebaseOptions firebaseOptionsToMap(C2277j jVar) {
        GeneratedAndroidFirebaseCore.CoreFirebaseOptions.Builder builder = new GeneratedAndroidFirebaseCore.CoreFirebaseOptions.Builder();
        builder.setApiKey(jVar.f19477a);
        builder.setAppId(jVar.f19478b);
        String str = jVar.f19481e;
        if (str != null) {
            builder.setMessagingSenderId(str);
        }
        String str2 = jVar.f19483g;
        if (str2 != null) {
            builder.setProjectId(str2);
        }
        builder.setDatabaseURL(jVar.f19479c);
        builder.setStorageBucket(jVar.f19482f);
        builder.setTrackingId(jVar.f19480d);
        return builder.build();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$delete$8(String str, j jVar) {
        try {
            try {
                C2274g.f(str).b();
            } catch (IllegalStateException unused) {
            }
            jVar.b((Object) null);
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    public void lambda$firebaseAppToMap$0(C2274g gVar, j jVar) {
        try {
            GeneratedAndroidFirebaseCore.CoreInitializeResponse.Builder builder = new GeneratedAndroidFirebaseCore.CoreInitializeResponse.Builder();
            gVar.a();
            builder.setName(gVar.f19464b);
            gVar.a();
            builder.setOptions(firebaseOptionsToMap(gVar.f19465c));
            builder.setIsAutomaticDataCollectionEnabled(Boolean.valueOf(gVar.k()));
            builder.setPluginConstants((Map) b.e(FlutterFirebasePluginRegistry.getPluginConstantsForFirebaseApp(gVar)));
            jVar.b(builder.build());
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:4:0x002e */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x0034 A[Catch:{ Exception -> 0x003e }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void lambda$initializeApp$3(io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore.CoreFirebaseOptions r9, java.lang.String r10, G2.j r11) {
        /*
            r8 = this;
            java.lang.String r2 = r9.getApiKey()     // Catch:{ Exception -> 0x003e }
            java.lang.String r0 = "ApiKey must be set."
            i2.y.f(r2, r0)     // Catch:{ Exception -> 0x003e }
            java.lang.String r1 = r9.getAppId()     // Catch:{ Exception -> 0x003e }
            java.lang.String r0 = "ApplicationId must be set."
            i2.y.f(r1, r0)     // Catch:{ Exception -> 0x003e }
            java.lang.String r3 = r9.getDatabaseURL()     // Catch:{ Exception -> 0x003e }
            java.lang.String r5 = r9.getMessagingSenderId()     // Catch:{ Exception -> 0x003e }
            java.lang.String r7 = r9.getProjectId()     // Catch:{ Exception -> 0x003e }
            java.lang.String r6 = r9.getStorageBucket()     // Catch:{ Exception -> 0x003e }
            java.lang.String r4 = r9.getTrackingId()     // Catch:{ Exception -> 0x003e }
            f3.j r0 = new f3.j     // Catch:{ Exception -> 0x003e }
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)     // Catch:{ Exception -> 0x003e }
            android.os.Looper.prepare()     // Catch:{ Exception -> 0x002e }
        L_0x002e:
            java.lang.String r1 = r9.getAuthDomain()     // Catch:{ Exception -> 0x003e }
            if (r1 == 0) goto L_0x0041
            java.util.Map<java.lang.String, java.lang.String> r1 = customAuthDomain     // Catch:{ Exception -> 0x003e }
            java.lang.String r9 = r9.getAuthDomain()     // Catch:{ Exception -> 0x003e }
            r1.put(r10, r9)     // Catch:{ Exception -> 0x003e }
            goto L_0x0041
        L_0x003e:
            r0 = move-exception
            r9 = r0
            goto L_0x0055
        L_0x0041:
            android.content.Context r9 = r8.applicationContext     // Catch:{ Exception -> 0x003e }
            f3.g r9 = f3.C2274g.j(r9, r0, r10)     // Catch:{ Exception -> 0x003e }
            G2.i r9 = r8.firebaseAppToMap(r9)     // Catch:{ Exception -> 0x003e }
            java.lang.Object r9 = W5.b.e(r9)     // Catch:{ Exception -> 0x003e }
            io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore$CoreInitializeResponse r9 = (io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore.CoreInitializeResponse) r9     // Catch:{ Exception -> 0x003e }
            r11.b(r9)     // Catch:{ Exception -> 0x003e }
            goto L_0x0058
        L_0x0055:
            r11.a(r9)
        L_0x0058:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.firebase.core.FlutterFirebaseCorePlugin.lambda$initializeApp$3(io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore$CoreFirebaseOptions, java.lang.String, G2.j):void");
    }

    /* access modifiers changed from: private */
    public void lambda$initializeCore$4(j jVar) {
        ArrayList arrayList;
        try {
            if (!this.coreInitialized) {
                this.coreInitialized = true;
            } else {
                b.e(FlutterFirebasePluginRegistry.didReinitializeFirebaseCore());
            }
            synchronized (C2274g.f19461k) {
                arrayList = new ArrayList(C2274g.f19462l.values());
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add((GeneratedAndroidFirebaseCore.CoreInitializeResponse) b.e(firebaseAppToMap((C2274g) it.next())));
            }
            jVar.b(arrayList2);
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$listenToResponse$1(GeneratedAndroidFirebaseCore.Result result, i iVar) {
        if (iVar.m()) {
            result.success(iVar.i());
        } else {
            result.error(iVar.h());
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$listenToVoidResponse$2(GeneratedAndroidFirebaseCore.VoidResult voidResult, i iVar) {
        if (iVar.m()) {
            voidResult.success();
        } else {
            voidResult.error(iVar.h());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$optionsFromResource$5(j jVar) {
        try {
            C2277j a6 = C2277j.a(this.applicationContext);
            if (a6 == null) {
                jVar.a(new Exception("Failed to load FirebaseOptions from resource. Check that you have defined values.xml correctly."));
            } else {
                jVar.b(firebaseOptionsToMap(a6));
            }
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$setAutomaticDataCollectionEnabled$6(String str, Boolean bool, j jVar) {
        try {
            C2274g.f(str).m(bool);
            jVar.b((Object) null);
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    /* access modifiers changed from: private */
    public static void lambda$setAutomaticResourceManagementEnabled$7(String str, Boolean bool, j jVar) {
        try {
            C2274g f6 = C2274g.f(str);
            boolean booleanValue = bool.booleanValue();
            f6.a();
            if (f6.f19467e.compareAndSet(!booleanValue, booleanValue)) {
                boolean z3 = C2323c.f19693v.f19694r.get();
                if (booleanValue && z3) {
                    f6.l(true);
                } else if (!booleanValue && z3) {
                    f6.l(false);
                }
            }
            jVar.b((Object) null);
        } catch (Exception e4) {
            jVar.a(e4);
        }
    }

    private <T> void listenToResponse(j jVar, GeneratedAndroidFirebaseCore.Result<T> result) {
        jVar.f2110a.b(new h(24, result));
    }

    private void listenToVoidResponse(j jVar, GeneratedAndroidFirebaseCore.VoidResult voidResult) {
        jVar.f2110a.b(new h(23, voidResult));
    }

    public void delete(String str, GeneratedAndroidFirebaseCore.VoidResult voidResult) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new e(28, str, jVar));
        listenToVoidResponse(jVar, voidResult);
    }

    public void initializeApp(String str, GeneratedAndroidFirebaseCore.CoreFirebaseOptions coreFirebaseOptions, GeneratedAndroidFirebaseCore.Result<GeneratedAndroidFirebaseCore.CoreInitializeResponse> result) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new q(this, coreFirebaseOptions, str, jVar, 3));
        listenToResponse(jVar, result);
    }

    public void initializeCore(GeneratedAndroidFirebaseCore.Result<List<GeneratedAndroidFirebaseCore.CoreInitializeResponse>> result) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new b(this, jVar, 1));
        listenToResponse(jVar, result);
    }

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        GeneratedAndroidFirebaseCore.FirebaseCoreHostApi.setUp(flutterPluginBinding.getBinaryMessenger(), this);
        GeneratedAndroidFirebaseCore.FirebaseAppHostApi.setUp(flutterPluginBinding.getBinaryMessenger(), this);
        this.applicationContext = flutterPluginBinding.getApplicationContext();
    }

    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.applicationContext = null;
        GeneratedAndroidFirebaseCore.FirebaseCoreHostApi.setUp(flutterPluginBinding.getBinaryMessenger(), (GeneratedAndroidFirebaseCore.FirebaseCoreHostApi) null);
        GeneratedAndroidFirebaseCore.FirebaseAppHostApi.setUp(flutterPluginBinding.getBinaryMessenger(), (GeneratedAndroidFirebaseCore.FirebaseAppHostApi) null);
    }

    public void optionsFromResource(GeneratedAndroidFirebaseCore.Result<GeneratedAndroidFirebaseCore.CoreFirebaseOptions> result) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new b(this, jVar, 0));
        listenToResponse(jVar, result);
    }

    public void setAutomaticDataCollectionEnabled(String str, Boolean bool, GeneratedAndroidFirebaseCore.VoidResult voidResult) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new a(str, bool, jVar, 1));
        listenToVoidResponse(jVar, voidResult);
    }

    public void setAutomaticResourceManagementEnabled(String str, Boolean bool, GeneratedAndroidFirebaseCore.VoidResult voidResult) {
        j jVar = new j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new a(str, bool, jVar, 0));
        listenToVoidResponse(jVar, voidResult);
    }
}
