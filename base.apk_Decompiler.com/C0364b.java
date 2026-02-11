package Q3;

import A1.l;
import G2.j;
import M1.C0153n;
import N3.G;
import N3.I;
import N3.J;
import N3.S;
import N3.T;
import P3.a;
import P3.c;
import P3.d;
import P3.e;
import P3.f;
import P3.i;
import S3.C;
import S3.C0385g;
import S3.C0391m;
import S3.C0395q;
import S3.X;
import T3.m;
import U3.h;
import X.p;
import X.q;
import Y0.A;
import Z0.C0480b;
import Z0.C0482d;
import a4.C0501b;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ClientCertRequest;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import androidx.fragment.app.C0544e;
import androidx.fragment.app.C0555m;
import androidx.fragment.app.E0;
import androidx.fragment.app.H;
import androidx.fragment.app.s0;
import androidx.fragment.app.x0;
import com.google.android.gms.internal.measurement.C2051g2;
import com.google.android.gms.internal.measurement.G1;
import com.google.firebase.messaging.C2178g;
import f3.C2274g;
import f3.n;
import io.flutter.Build;
import io.flutter.plugins.firebase.analytics.FlutterFirebaseAnalyticsPlugin;
import io.flutter.plugins.firebase.core.FlutterFirebaseCorePlugin;
import io.flutter.plugins.firebase.crashlytics.FlutterFirebaseCrashlyticsPlugin;
import io.flutter.plugins.firebase.firebaseremoteconfig.FirebaseRemoteConfigPlugin;
import io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestorePlugin;
import io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore;
import io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin;
import io.flutter.plugins.webviewflutter.WebViewClientProxyApi;
import j3.b;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import o2.C2502a;
import org.json.JSONObject;
import u.k;
import w4.C2801C;

/* renamed from: Q3.b  reason: case insensitive filesystem */
public final /* synthetic */ class C0364b implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f5196r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Object f5197s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Object f5198t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ Object f5199u;

    public /* synthetic */ C0364b(Object obj, Object obj2, Object obj3, int i6) {
        this.f5196r = i6;
        this.f5197s = obj;
        this.f5198t = obj2;
        this.f5199u = obj3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x009c, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void a() {
        /*
            r14 = this;
            java.lang.Object r0 = r14.f5197s
            V4.i r0 = (V4.i) r0
            java.lang.Object r1 = r14.f5198t
            Z0.i r1 = (Z0.C0487i) r1
            java.lang.Object r2 = r14.f5199u
            Y0.V r2 = (Y0.V) r2
            java.lang.Object r0 = r0.f6147s
            r7 = r0
            Z0.d r7 = (Z0.C0482d) r7
            r7.getClass()
            java.lang.String r0 = "Work "
            g1.k r11 = r1.f7059a
            java.lang.String r12 = r11.f19539a
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            androidx.work.impl.WorkDatabase r3 = r7.f7046e
            N3.G r4 = new N3.G
            r5 = 2
            r4.<init>(r7, r10, r12, r5)
            java.lang.Object r3 = r3.n(r4)
            r9 = r3
            g1.r r9 = (g1.r) r9
            if (r9 != 0) goto L_0x004b
            Y0.A r0 = Y0.A.e()
            java.lang.String r1 = Z0.C0482d.f7041l
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Didn't find WorkSpec for id "
            r2.<init>(r3)
            r2.append(r11)
            java.lang.String r2 = r2.toString()
            r0.h(r1, r2)
            r7.e(r11)
            return
        L_0x004b:
            java.lang.Object r13 = r7.f7051k
            monitor-enter(r13)
            java.lang.Object r3 = r7.f7051k     // Catch:{ all -> 0x0095 }
            monitor-enter(r3)     // Catch:{ all -> 0x0095 }
            Z0.J r4 = r7.c(r12)     // Catch:{ all -> 0x0121 }
            if (r4 == 0) goto L_0x0059
            r4 = 1
            goto L_0x005a
        L_0x0059:
            r4 = 0
        L_0x005a:
            monitor-exit(r3)     // Catch:{ all -> 0x0121 }
            if (r4 == 0) goto L_0x009d
            java.util.HashMap r2 = r7.f7049h     // Catch:{ all -> 0x0095 }
            java.lang.Object r2 = r2.get(r12)     // Catch:{ all -> 0x0095 }
            java.util.Set r2 = (java.util.Set) r2     // Catch:{ all -> 0x0095 }
            java.util.Iterator r3 = r2.iterator()     // Catch:{ all -> 0x0095 }
            java.lang.Object r3 = r3.next()     // Catch:{ all -> 0x0095 }
            Z0.i r3 = (Z0.C0487i) r3     // Catch:{ all -> 0x0095 }
            g1.k r3 = r3.f7059a     // Catch:{ all -> 0x0095 }
            int r3 = r3.f19540b     // Catch:{ all -> 0x0095 }
            int r4 = r11.f19540b     // Catch:{ all -> 0x0095 }
            if (r3 != r4) goto L_0x0098
            r2.add(r1)     // Catch:{ all -> 0x0095 }
            Y0.A r1 = Y0.A.e()     // Catch:{ all -> 0x0095 }
            java.lang.String r2 = Z0.C0482d.f7041l     // Catch:{ all -> 0x0095 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0095 }
            r3.<init>(r0)     // Catch:{ all -> 0x0095 }
            r3.append(r11)     // Catch:{ all -> 0x0095 }
            java.lang.String r0 = " is already enqueued for processing"
            r3.append(r0)     // Catch:{ all -> 0x0095 }
            java.lang.String r0 = r3.toString()     // Catch:{ all -> 0x0095 }
            r1.a(r2, r0)     // Catch:{ all -> 0x0095 }
            goto L_0x009b
        L_0x0095:
            r0 = move-exception
            goto L_0x0124
        L_0x0098:
            r7.e(r11)     // Catch:{ all -> 0x0095 }
        L_0x009b:
            monitor-exit(r13)     // Catch:{ all -> 0x0095 }
            return
        L_0x009d:
            int r0 = r9.f19587t     // Catch:{ all -> 0x0095 }
            int r3 = r11.f19540b     // Catch:{ all -> 0x0095 }
            if (r0 == r3) goto L_0x00a8
            r7.e(r11)     // Catch:{ all -> 0x0095 }
            monitor-exit(r13)     // Catch:{ all -> 0x0095 }
            return
        L_0x00a8:
            w2.b r3 = new w2.b     // Catch:{ all -> 0x0095 }
            android.content.Context r4 = r7.f7043b     // Catch:{ all -> 0x0095 }
            Y0.b r5 = r7.f7044c     // Catch:{ all -> 0x0095 }
            com.google.android.gms.internal.ads.cd r6 = r7.f7045d     // Catch:{ all -> 0x0095 }
            androidx.work.impl.WorkDatabase r8 = r7.f7046e     // Catch:{ all -> 0x0095 }
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x0095 }
            if (r2 == 0) goto L_0x00b9
            r3.f22188y = r2     // Catch:{ all -> 0x0095 }
        L_0x00b9:
            Z0.J r0 = new Z0.J     // Catch:{ all -> 0x0095 }
            r0.<init>(r3)     // Catch:{ all -> 0x0095 }
            com.google.android.gms.internal.ads.cd r2 = r0.f7017e     // Catch:{ all -> 0x0095 }
            java.lang.Object r2 = r2.f13672t     // Catch:{ all -> 0x0095 }
            x5.q r2 = (x5.C2927q) r2     // Catch:{ all -> 0x0095 }
            x5.Y r3 = x5.C2931v.c()     // Catch:{ all -> 0x0095 }
            r2.getClass()     // Catch:{ all -> 0x0095 }
            c5.h r2 = o2.C2502a.n(r2, r3)     // Catch:{ all -> 0x0095 }
            Z0.G r3 = new Z0.G     // Catch:{ all -> 0x0095 }
            r4 = 0
            r3.<init>(r0, r4)     // Catch:{ all -> 0x0095 }
            u.k r2 = com.google.android.gms.internal.measurement.E1.x(r2, r3)     // Catch:{ all -> 0x0095 }
            Q3.b r3 = new Q3.b     // Catch:{ all -> 0x0095 }
            r4 = 7
            r3.<init>(r7, r2, r0, r4)     // Catch:{ all -> 0x0095 }
            com.google.android.gms.internal.ads.cd r4 = r7.f7045d     // Catch:{ all -> 0x0095 }
            java.lang.Object r4 = r4.f13674v     // Catch:{ all -> 0x0095 }
            B2.V0 r4 = (B2.V0) r4     // Catch:{ all -> 0x0095 }
            u.j r2 = r2.f21557s     // Catch:{ all -> 0x0095 }
            r2.a(r3, r4)     // Catch:{ all -> 0x0095 }
            java.util.HashMap r2 = r7.f7048g     // Catch:{ all -> 0x0095 }
            r2.put(r12, r0)     // Catch:{ all -> 0x0095 }
            java.util.HashSet r0 = new java.util.HashSet     // Catch:{ all -> 0x0095 }
            r0.<init>()     // Catch:{ all -> 0x0095 }
            r0.add(r1)     // Catch:{ all -> 0x0095 }
            java.util.HashMap r1 = r7.f7049h     // Catch:{ all -> 0x0095 }
            r1.put(r12, r0)     // Catch:{ all -> 0x0095 }
            monitor-exit(r13)     // Catch:{ all -> 0x0095 }
            Y0.A r0 = Y0.A.e()
            java.lang.String r1 = Z0.C0482d.f7041l
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.Class<Z0.d> r3 = Z0.C0482d.class
            java.lang.String r3 = r3.getSimpleName()
            r2.append(r3)
            java.lang.String r3 = ": processing "
            r2.append(r3)
            r2.append(r11)
            java.lang.String r2 = r2.toString()
            r0.a(r1, r2)
            return
        L_0x0121:
            r0 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x0121 }
            throw r0     // Catch:{ all -> 0x0095 }
        L_0x0124:
            monitor-exit(r13)     // Catch:{ all -> 0x0095 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Q3.C0364b.a():void");
    }

    public final void run() {
        JSONObject optJSONObject;
        boolean z3 = true;
        switch (this.f5196r) {
            case 0:
                C0365c cVar = (C0365c) this.f5197s;
                Object obj = this.f5198t;
                J j = (J) this.f5199u;
                if (!cVar.f5202c) {
                    cVar.f5201b.a(obj, j);
                    return;
                }
                return;
            case 1:
                I i6 = ((u) this.f5197s).f5270i;
                i6.a("writeMutations");
                C0391m mVar = i6.f5141a;
                n nVar = new n(new Date());
                HashSet hashSet = new HashSet();
                List<h> list = (List) this.f5198t;
                for (h hVar : list) {
                    hashSet.add(hVar.f5988a);
                }
                C0385g gVar = (C0385g) mVar.f5600a.v("Locally write mutations", new C0378p(mVar, hashSet, list, nVar));
                int i7 = gVar.f5583a;
                HashMap hashMap = i6.f5149i;
                Map map = (Map) hashMap.get(i6.f5151l);
                if (map == null) {
                    map = new HashMap();
                    hashMap.put(i6.f5151l, map);
                }
                map.put(Integer.valueOf(i7), (j) this.f5199u);
                i6.b(gVar.f5584b, (C0153n) null);
                i6.f5142b.c();
                return;
            case 2:
                C0391m mVar2 = ((u) this.f5197s).f5268g;
                mVar2.getClass();
                i iVar = (i) mVar2.f5600a.v("Get named query", new l(9, mVar2, (String) this.f5198t));
                j jVar = (j) this.f5199u;
                if (iVar != null) {
                    P3.h hVar2 = iVar.f4785b;
                    J j5 = hVar2.f4782a;
                    m mVar3 = j5.f5156d;
                    m mVar4 = mVar3;
                    jVar.b(new D(mVar4, j5.f5157e, j5.f5155c, j5.f5154b, j5.f5158f, hVar2.f4783b, j5.f5159g, j5.f5160h));
                    return;
                }
                jVar.b((Object) null);
                return;
            case 3:
                f fVar = (f) this.f5198t;
                ByteArrayInputStream byteArrayInputStream = fVar.f4774b;
                S s6 = (S) this.f5199u;
                I i8 = ((u) this.f5197s).f5270i;
                C0391m mVar5 = i8.f5141a;
                G1 g12 = mVar5.f5600a;
                try {
                    e eVar = fVar.f4775c;
                    long j6 = 0;
                    if (eVar == null) {
                        c c2 = fVar.c();
                        if (c2 instanceof e) {
                            eVar = (e) c2;
                            fVar.f4775c = eVar;
                            fVar.f4777e = 0;
                        } else {
                            fVar.a("Expected first element in bundle to be a metadata object");
                            throw null;
                        }
                    }
                    if (((Boolean) g12.v("Has newer bundle", new l(8, mVar5, eVar))).booleanValue()) {
                        int i9 = eVar.f4770d;
                        long j7 = eVar.f4771e;
                        s6.p(new T(i9, i9, j7, j7, (J) null, 3));
                        try {
                            byteArrayInputStream.close();
                            return;
                        } catch (IOException e4) {
                            P5.m.t(2, "SyncEngine", "Exception while closing bundle", e4);
                            return;
                        }
                    } else {
                        s6.q(new T(0, eVar.f4770d, 0, eVar.f4771e, (J) null, 2));
                        d dVar = new d((a) mVar5, eVar);
                        long j8 = 0;
                        while (true) {
                            if (fVar.f4775c == null) {
                                c c6 = fVar.c();
                                if (c6 instanceof e) {
                                    fVar.f4775c = (e) c6;
                                    fVar.f4777e = j6;
                                } else {
                                    fVar.a("Expected first element in bundle to be a metadata object");
                                    throw null;
                                }
                            }
                            c c7 = fVar.c();
                            if (c7 != null) {
                                long j9 = fVar.f4777e;
                                T a6 = dVar.a(c7, j9 - j8);
                                if (a6 != null) {
                                    s6.q(a6);
                                }
                                j8 = j9;
                                j6 = 0;
                            } else {
                                i8.b(dVar.b(), (C0153n) null);
                                g12.w("Save bundle", new A1.e(10, mVar5, eVar));
                                int i10 = eVar.f4770d;
                                long j10 = eVar.f4771e;
                                s6.p(new T(i10, i10, j10, j10, (J) null, 3));
                                try {
                                    byteArrayInputStream.close();
                                    return;
                                } catch (IOException e6) {
                                    P5.m.t(2, "SyncEngine", "Exception while closing bundle", e6);
                                    return;
                                }
                            }
                        }
                    }
                } catch (Exception e7) {
                    P5.m.t(2, "Firestore", "Loading bundle failed : %s", e7);
                    s6.o(new J("Bundle failed to load", I.INVALID_ARGUMENT, e7));
                    try {
                        byteArrayInputStream.close();
                        return;
                    } catch (IOException e8) {
                        P5.m.t(2, "SyncEngine", "Exception while closing bundle", e8);
                        return;
                    }
                } catch (Throwable th) {
                    Throwable th2 = th;
                    try {
                        byteArrayInputStream.close();
                    } catch (IOException e9) {
                        P5.m.t(2, "SyncEngine", "Exception while closing bundle", e9);
                    }
                    throw th2;
                }
            case 4:
                C0391m mVar6 = (C0391m) this.f5197s;
                C3.c cVar2 = mVar6.f5611m;
                int i11 = cVar2.f1671s;
                cVar2.f1671s = 2 + i11;
                C0395q qVar = (C0395q) this.f5198t;
                qVar.f5619a = i11;
                X x6 = new X((J) this.f5199u, i11, mVar6.f5600a.m().B(), C.f5495r);
                qVar.f5620b = x6;
                mVar6.f5608i.d(x6);
                return;
            case 5:
                X.m mVar7 = (X.m) this.f5197s;
                C2502a aVar = (C2502a) this.f5198t;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f5199u;
                mVar7.getClass();
                try {
                    q h6 = C2051g2.h(mVar7.f6591a);
                    if (h6 != null) {
                        p pVar = (p) ((X.i) h6.f6577b);
                        synchronized (pVar.f6605d) {
                            pVar.f6607f = threadPoolExecutor;
                        }
                        ((X.i) h6.f6577b).a(new X.l(aVar, threadPoolExecutor));
                        return;
                    }
                    throw new RuntimeException("EmojiCompat font provider not available on this device.");
                } catch (Throwable th3) {
                    aVar.k(th3);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 6:
                G g6 = (G) this.f5197s;
                Executor executor = (Executor) this.f5198t;
                j jVar2 = (j) this.f5199u;
                try {
                    ((G2.i) g6.call()).f(executor, new s(jVar2));
                    return;
                } catch (Exception e10) {
                    jVar2.a(e10);
                    return;
                } catch (Throwable th4) {
                    jVar2.a(new IllegalStateException("Unhandled throwable in callTask.", th4));
                    return;
                }
            case 7:
                C0482d dVar2 = (C0482d) this.f5197s;
                k kVar = (k) this.f5198t;
                Z0.J j11 = (Z0.J) this.f5199u;
                dVar2.getClass();
                try {
                    z3 = ((Boolean) kVar.f21557s.get()).booleanValue();
                } catch (InterruptedException | ExecutionException unused) {
                }
                synchronized (dVar2.f7051k) {
                    try {
                        g1.k u6 = C2801C.u(j11.f7013a);
                        String str = u6.f19539a;
                        if (dVar2.c(str) == j11) {
                            dVar2.b(str);
                        }
                        A.e().a(C0482d.f7041l, C0482d.class.getSimpleName() + " " + str + " executed; reschedule = " + z3);
                        Iterator it = dVar2.j.iterator();
                        while (it.hasNext()) {
                            ((C0480b) it.next()).c(u6, z3);
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
                return;
            case 8:
                a();
                return;
            case 9:
                ViewGroup viewGroup = (ViewGroup) this.f5197s;
                n5.h.e("$container", viewGroup);
                C0544e eVar2 = (C0544e) this.f5199u;
                n5.h.e("this$0", eVar2);
                viewGroup.endViewTransition((View) this.f5198t);
                eVar2.f7902c.f7964a.c(eVar2);
                return;
            case 10:
                C0555m mVar8 = (C0555m) this.f5199u;
                n5.h.e("this$0", mVar8);
                H h7 = ((E0) this.f5197s).f7818c;
                H h8 = ((E0) this.f5198t).f7818c;
                x0 x0Var = s0.f8033a;
                n5.h.e("inFragment", h7);
                n5.h.e("outFragment", h8);
                if (mVar8.f7986o) {
                    h8.getEnterTransitionCallback();
                    return;
                } else {
                    h7.getEnterTransitionCallback();
                    return;
                }
            case 11:
                Intent intent = (Intent) this.f5198t;
                j jVar3 = (j) this.f5199u;
                C2178g gVar2 = (C2178g) this.f5197s;
                gVar2.getClass();
                try {
                    gVar2.handleIntent(intent);
                    return;
                } finally {
                    jVar3.b((Object) null);
                }
            case 12:
                FlutterFirebaseAnalyticsPlugin.handleSetUserId$lambda$4((FlutterFirebaseAnalyticsPlugin) this.f5197s, (String) this.f5198t, (j) this.f5199u);
                return;
            case 13:
                ((FlutterFirebaseCorePlugin) this.f5197s).lambda$firebaseAppToMap$0((C2274g) this.f5198t, (j) this.f5199u);
                return;
            case 14:
                ((FlutterFirebaseCrashlyticsPlugin) this.f5197s).lambda$getPluginConstantsForFirebaseApp$11((j) this.f5198t, (C2274g) this.f5199u);
                return;
            case 15:
                FirebaseRemoteConfigPlugin.setCustomSignals$lambda$2((Map) this.f5197s, (j4.e) this.f5198t, (j) this.f5199u);
                return;
            case 16:
                FirebaseRemoteConfigPlugin.getPluginConstantsForFirebaseApp$lambda$0((C2274g) this.f5197s, (FirebaseRemoteConfigPlugin) this.f5198t, (j) this.f5199u);
                return;
            case 17:
                FlutterFirebaseFirestorePlugin.lambda$writeBatchCommit$19((GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp) this.f5197s, (List) this.f5198t, (GeneratedAndroidFirebaseFirestore.Result) this.f5199u);
                return;
            case 18:
                FlutterFirebaseFirestorePlugin.lambda$persistenceCacheIndexManagerRequest$9((GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp) this.f5197s, (GeneratedAndroidFirebaseFirestore.PersistenceCacheIndexManagerRequest) this.f5198t, (GeneratedAndroidFirebaseFirestore.Result) this.f5199u);
                return;
            case 19:
                FlutterFirebaseFirestorePlugin.lambda$setIndexConfiguration$8((GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp) this.f5197s, (String) this.f5198t, (GeneratedAndroidFirebaseFirestore.Result) this.f5199u);
                return;
            case 20:
                ((FlutterFirebaseMessagingPlugin) this.f5197s).lambda$setAutoInitEnabled$7((Map) this.f5198t, (j) this.f5199u);
                return;
            case 21:
                ((WebViewClientProxyApi.WebViewClientImpl) this.f5197s).lambda$shouldOverrideUrlLoading$9((WebView) this.f5198t, (WebResourceRequest) this.f5199u);
                return;
            case Build.API_LEVELS.API_22 /*22*/:
                ((WebViewClientProxyApi.WebViewClientImpl) this.f5197s).lambda$onReceivedClientCertRequest$21((WebView) this.f5198t, (ClientCertRequest) this.f5199u);
                return;
            default:
                String str2 = (String) this.f5198t;
                k4.c cVar3 = (k4.c) this.f5199u;
                V4.i iVar2 = ((j4.k) this.f5197s).f20246a;
                b bVar = (b) ((C0501b) iVar2.f6147s).get();
                if (bVar != null) {
                    JSONObject jSONObject = cVar3.f20285e;
                    if (jSONObject.length() >= 1) {
                        JSONObject jSONObject2 = cVar3.f20282b;
                        if (jSONObject2.length() >= 1 && (optJSONObject = jSONObject.optJSONObject(str2)) != null) {
                            String optString = optJSONObject.optString("choiceId");
                            if (!optString.isEmpty()) {
                                synchronized (((Map) iVar2.f6148t)) {
                                    try {
                                        if (!optString.equals(((Map) iVar2.f6148t).get(str2))) {
                                            ((Map) iVar2.f6148t).put(str2, optString);
                                            Bundle bundle = new Bundle();
                                            bundle.putString("arm_key", str2);
                                            bundle.putString("arm_value", jSONObject2.optString(str2));
                                            bundle.putString("personalization_id", optJSONObject.optString("personalizationId"));
                                            bundle.putInt("arm_index", optJSONObject.optInt("armIndex", -1));
                                            bundle.putString("group", optJSONObject.optString("group"));
                                            j3.c cVar4 = (j3.c) bVar;
                                            cVar4.a("fp", "personalization_assignment", bundle);
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putString("_fpid", optString);
                                            cVar4.a("fp", "_fpc", bundle2);
                                            return;
                                        }
                                        return;
                                    } catch (Throwable th6) {
                                        while (true) {
                                            throw th6;
                                            break;
                                        }
                                    }
                                }
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
