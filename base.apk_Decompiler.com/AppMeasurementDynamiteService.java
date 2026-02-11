package com.google.android.gms.measurement.internal;

import B2.A;
import B2.C0015a1;
import B2.C0018b1;
import B2.C0020c0;
import B2.C0024d1;
import B2.C0033g1;
import B2.C0039i1;
import B2.C0045k1;
import B2.C0051m1;
import B2.C0057o1;
import B2.C0058p;
import B2.C0068s1;
import B2.C0076v0;
import B2.C0078w;
import B2.C0079w0;
import B2.C0081x;
import B2.C0088z0;
import B2.H0;
import B2.P;
import B2.Q0;
import B2.R0;
import B2.R1;
import B2.T1;
import B2.W0;
import B2.X;
import B2.X0;
import B2.Y0;
import B2.Z;
import B2.f2;
import B2.g2;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.I;
import com.google.android.gms.internal.measurement.L;
import com.google.android.gms.internal.measurement.N;
import com.google.android.gms.internal.measurement.Q;
import com.google.android.gms.internal.measurement.T;
import com.google.android.gms.internal.measurement.U;
import com.google.android.gms.internal.measurement.W;
import i2.y;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import p2.C2573a;
import p2.C2574b;
import s.e;
import s.j;

public class AppMeasurementDynamiteService extends I {

    /* renamed from: r  reason: collision with root package name */
    public C0088z0 f18647r = null;

    /* renamed from: s  reason: collision with root package name */
    public final e f18648s = new j(0);

    /* JADX WARNING: type inference failed for: r0v2, types: [s.e, s.j] */
    public AppMeasurementDynamiteService() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    public final void O() {
        if (this.f18647r == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    public final void R(String str, L l5) {
        O();
        f2 f2Var = this.f18647r.f1417z;
        C0088z0.j(f2Var);
        f2Var.Y(str, l5);
    }

    public void beginAdUnitExposure(String str, long j) {
        O();
        A a6 = this.f18647r.E;
        C0088z0.i(a6);
        a6.s(str, j);
    }

    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        O();
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        g1Var.F(str, str2, bundle);
    }

    public void clearMeasurementEnabled(long j) {
        O();
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        g1Var.s();
        C0076v0 v0Var = ((C0088z0) g1Var.f768s).f1415x;
        C0088z0.l(v0Var);
        v0Var.A(new C0058p(g1Var, (Boolean) null));
    }

    public void endAdUnitExposure(String str, long j) {
        O();
        A a6 = this.f18647r.E;
        C0088z0.i(a6);
        a6.t(str, j);
    }

    public void generateEventId(L l5) {
        O();
        f2 f2Var = this.f18647r.f1417z;
        C0088z0.j(f2Var);
        long m02 = f2Var.m0();
        O();
        f2 f2Var2 = this.f18647r.f1417z;
        C0088z0.j(f2Var2);
        f2Var2.Z(l5, m02);
    }

    public void getAppInstanceId(L l5) {
        O();
        C0076v0 v0Var = this.f18647r.f1415x;
        C0088z0.l(v0Var);
        v0Var.A(new C0079w0(this, l5, 0));
    }

    public void getCachedAppInstanceId(L l5) {
        O();
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        R((String) g1Var.f1110y.get(), l5);
    }

    public void getConditionalUserProperties(String str, String str2, L l5) {
        O();
        C0076v0 v0Var = this.f18647r.f1415x;
        C0088z0.l(v0Var);
        v0Var.A(new H0(this, l5, str, str2, 4, false));
    }

    public void getCurrentScreenClass(L l5) {
        String str;
        O();
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        C0068s1 s1Var = ((C0088z0) g1Var.f768s).f1393C;
        C0088z0.k(s1Var);
        C0057o1 o1Var = s1Var.f1317u;
        if (o1Var != null) {
            str = o1Var.f1265b;
        } else {
            str = null;
        }
        R(str, l5);
    }

    public void getCurrentScreenName(L l5) {
        String str;
        O();
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        C0068s1 s1Var = ((C0088z0) g1Var.f768s).f1393C;
        C0088z0.k(s1Var);
        C0057o1 o1Var = s1Var.f1317u;
        if (o1Var != null) {
            str = o1Var.f1264a;
        } else {
            str = null;
        }
        R(str, l5);
    }

    public void getGmpAppId(L l5) {
        String str;
        O();
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        C0088z0 z0Var = (C0088z0) g1Var.f768s;
        try {
            str = Q0.b(z0Var.f1409r, z0Var.f1396G);
        } catch (IllegalStateException e4) {
            Z z3 = z0Var.f1414w;
            C0088z0.l(z3);
            z3.f910x.g("getGoogleAppId failed with exception", e4);
            str = null;
        }
        R(str, l5);
    }

    public void getMaxUserProperties(String str, L l5) {
        O();
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        y.e(str);
        ((C0088z0) g1Var.f768s).getClass();
        O();
        f2 f2Var = this.f18647r.f1417z;
        C0088z0.j(f2Var);
        f2Var.a0(l5, 25);
    }

    public void getSessionId(L l5) {
        O();
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        C0076v0 v0Var = ((C0088z0) g1Var.f768s).f1415x;
        C0088z0.l(v0Var);
        v0Var.A(new C0058p(g1Var, l5));
    }

    public void getTestFlag(L l5, int i6) {
        O();
        if (i6 == 0) {
            f2 f2Var = this.f18647r.f1417z;
            C0088z0.j(f2Var);
            C0033g1 g1Var = this.f18647r.f1394D;
            C0088z0.k(g1Var);
            AtomicReference atomicReference = new AtomicReference();
            C0076v0 v0Var = ((C0088z0) g1Var.f768s).f1415x;
            C0088z0.l(v0Var);
            f2Var.Y((String) v0Var.B(atomicReference, 15000, "String test flag value", new C0015a1(g1Var, atomicReference, 1)), l5);
        } else if (i6 == 1) {
            f2 f2Var2 = this.f18647r.f1417z;
            C0088z0.j(f2Var2);
            C0033g1 g1Var2 = this.f18647r.f1394D;
            C0088z0.k(g1Var2);
            AtomicReference atomicReference2 = new AtomicReference();
            C0076v0 v0Var2 = ((C0088z0) g1Var2.f768s).f1415x;
            C0088z0.l(v0Var2);
            f2Var2.Z(l5, ((Long) v0Var2.B(atomicReference2, 15000, "long test flag value", new C0015a1(g1Var2, atomicReference2, 2))).longValue());
        } else if (i6 == 2) {
            f2 f2Var3 = this.f18647r.f1417z;
            C0088z0.j(f2Var3);
            C0033g1 g1Var3 = this.f18647r.f1394D;
            C0088z0.k(g1Var3);
            AtomicReference atomicReference3 = new AtomicReference();
            C0076v0 v0Var3 = ((C0088z0) g1Var3.f768s).f1415x;
            C0088z0.l(v0Var3);
            double doubleValue = ((Double) v0Var3.B(atomicReference3, 15000, "double test flag value", new C0015a1(g1Var3, atomicReference3, 4))).doubleValue();
            Bundle bundle = new Bundle();
            bundle.putDouble("r", doubleValue);
            try {
                l5.l1(bundle);
            } catch (RemoteException e4) {
                Z z3 = ((C0088z0) f2Var3.f768s).f1414w;
                C0088z0.l(z3);
                z3.f902A.g("Error returning double value to wrapper", e4);
            }
        } else if (i6 == 3) {
            f2 f2Var4 = this.f18647r.f1417z;
            C0088z0.j(f2Var4);
            C0033g1 g1Var4 = this.f18647r.f1394D;
            C0088z0.k(g1Var4);
            AtomicReference atomicReference4 = new AtomicReference();
            C0076v0 v0Var4 = ((C0088z0) g1Var4.f768s).f1415x;
            C0088z0.l(v0Var4);
            f2Var4.a0(l5, ((Integer) v0Var4.B(atomicReference4, 15000, "int test flag value", new C0015a1(g1Var4, atomicReference4, 3))).intValue());
        } else if (i6 == 4) {
            f2 f2Var5 = this.f18647r.f1417z;
            C0088z0.j(f2Var5);
            C0033g1 g1Var5 = this.f18647r.f1394D;
            C0088z0.k(g1Var5);
            AtomicReference atomicReference5 = new AtomicReference();
            C0076v0 v0Var5 = ((C0088z0) g1Var5.f768s).f1415x;
            C0088z0.l(v0Var5);
            f2Var5.c0(l5, ((Boolean) v0Var5.B(atomicReference5, 15000, "boolean test flag value", new C0015a1(g1Var5, atomicReference5, 0))).booleanValue());
        }
    }

    public void getUserProperties(String str, String str2, boolean z3, L l5) {
        O();
        C0076v0 v0Var = this.f18647r.f1415x;
        C0088z0.l(v0Var);
        v0Var.A(new Y0(this, l5, str, str2, z3));
    }

    public void initForTests(Map map) {
        O();
    }

    public void initialize(C2573a aVar, U u6, long j) {
        C0088z0 z0Var = this.f18647r;
        if (z0Var == null) {
            Context context = (Context) C2574b.j2(aVar);
            y.h(context);
            this.f18647r = C0088z0.r(context, u6, Long.valueOf(j));
            return;
        }
        Z z3 = z0Var.f1414w;
        C0088z0.l(z3);
        z3.f902A.f("Attempting to initialize multiple times");
    }

    public void isDataCollectionEnabled(L l5) {
        O();
        C0076v0 v0Var = this.f18647r.f1415x;
        C0088z0.l(v0Var);
        v0Var.A(new C0079w0(this, l5, 1));
    }

    public void logEvent(String str, String str2, Bundle bundle, boolean z3, boolean z6, long j) {
        O();
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        g1Var.w(str, str2, bundle, z3, z6, j);
    }

    public void logEventAndBundle(String str, String str2, Bundle bundle, L l5, long j) {
        Bundle bundle2;
        O();
        y.e(str2);
        if (bundle != null) {
            bundle2 = new Bundle(bundle);
        } else {
            bundle2 = new Bundle();
        }
        bundle2.putString("_o", "app");
        C0081x xVar = new C0081x(str2, new C0078w(bundle), "app", j);
        C0076v0 v0Var = this.f18647r.f1415x;
        C0088z0.l(v0Var);
        v0Var.A(new H0(this, l5, xVar, str));
    }

    public void logHealthData(int i6, String str, C2573a aVar, C2573a aVar2, C2573a aVar3) {
        Object obj;
        Object obj2;
        O();
        Object obj3 = null;
        if (aVar == null) {
            obj = null;
        } else {
            obj = C2574b.j2(aVar);
        }
        if (aVar2 == null) {
            obj2 = null;
        } else {
            obj2 = C2574b.j2(aVar2);
        }
        if (aVar3 != null) {
            obj3 = C2574b.j2(aVar3);
        }
        Object obj4 = obj3;
        Z z3 = this.f18647r.f1414w;
        C0088z0.l(z3);
        z3.A(i6, true, false, str, obj, obj2, obj4);
    }

    public void onActivityCreated(C2573a aVar, Bundle bundle, long j) {
        O();
        Activity activity = (Activity) C2574b.j2(aVar);
        y.h(activity);
        onActivityCreatedByScionActivityInfo(W.b(activity), bundle, j);
    }

    public void onActivityCreatedByScionActivityInfo(W w6, Bundle bundle, long j) {
        O();
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        C0024d1 d1Var = g1Var.f1106u;
        if (d1Var != null) {
            C0033g1 g1Var2 = this.f18647r.f1394D;
            C0088z0.k(g1Var2);
            g1Var2.J();
            d1Var.j(w6, bundle);
        }
    }

    public void onActivityDestroyed(C2573a aVar, long j) {
        O();
        Activity activity = (Activity) C2574b.j2(aVar);
        y.h(activity);
        onActivityDestroyedByScionActivityInfo(W.b(activity), j);
    }

    public void onActivityDestroyedByScionActivityInfo(W w6, long j) {
        O();
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        C0024d1 d1Var = g1Var.f1106u;
        if (d1Var != null) {
            C0033g1 g1Var2 = this.f18647r.f1394D;
            C0088z0.k(g1Var2);
            g1Var2.J();
            d1Var.k(w6);
        }
    }

    public void onActivityPaused(C2573a aVar, long j) {
        O();
        Activity activity = (Activity) C2574b.j2(aVar);
        y.h(activity);
        onActivityPausedByScionActivityInfo(W.b(activity), j);
    }

    public void onActivityPausedByScionActivityInfo(W w6, long j) {
        O();
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        C0024d1 d1Var = g1Var.f1106u;
        if (d1Var != null) {
            C0033g1 g1Var2 = this.f18647r.f1394D;
            C0088z0.k(g1Var2);
            g1Var2.J();
            d1Var.l(w6);
        }
    }

    public void onActivityResumed(C2573a aVar, long j) {
        O();
        Activity activity = (Activity) C2574b.j2(aVar);
        y.h(activity);
        onActivityResumedByScionActivityInfo(W.b(activity), j);
    }

    public void onActivityResumedByScionActivityInfo(W w6, long j) {
        O();
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        C0024d1 d1Var = g1Var.f1106u;
        if (d1Var != null) {
            C0033g1 g1Var2 = this.f18647r.f1394D;
            C0088z0.k(g1Var2);
            g1Var2.J();
            d1Var.m(w6);
        }
    }

    public void onActivitySaveInstanceState(C2573a aVar, L l5, long j) {
        O();
        Activity activity = (Activity) C2574b.j2(aVar);
        y.h(activity);
        onActivitySaveInstanceStateByScionActivityInfo(W.b(activity), l5, j);
    }

    public void onActivitySaveInstanceStateByScionActivityInfo(W w6, L l5, long j) {
        O();
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        C0024d1 d1Var = g1Var.f1106u;
        Bundle bundle = new Bundle();
        if (d1Var != null) {
            C0033g1 g1Var2 = this.f18647r.f1394D;
            C0088z0.k(g1Var2);
            g1Var2.J();
            d1Var.n(w6, bundle);
        }
        try {
            l5.l1(bundle);
        } catch (RemoteException e4) {
            Z z3 = this.f18647r.f1414w;
            C0088z0.l(z3);
            z3.f902A.g("Error returning bundle value to wrapper", e4);
        }
    }

    public void onActivityStarted(C2573a aVar, long j) {
        O();
        Activity activity = (Activity) C2574b.j2(aVar);
        y.h(activity);
        onActivityStartedByScionActivityInfo(W.b(activity), j);
    }

    public void onActivityStartedByScionActivityInfo(W w6, long j) {
        O();
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        if (g1Var.f1106u != null) {
            C0033g1 g1Var2 = this.f18647r.f1394D;
            C0088z0.k(g1Var2);
            g1Var2.J();
        }
    }

    public void onActivityStopped(C2573a aVar, long j) {
        O();
        Activity activity = (Activity) C2574b.j2(aVar);
        y.h(activity);
        onActivityStoppedByScionActivityInfo(W.b(activity), j);
    }

    public void onActivityStoppedByScionActivityInfo(W w6, long j) {
        O();
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        if (g1Var.f1106u != null) {
            C0033g1 g1Var2 = this.f18647r.f1394D;
            C0088z0.k(g1Var2);
            g1Var2.J();
        }
    }

    public void performAction(Bundle bundle, L l5, long j) {
        O();
        l5.l1((Bundle) null);
    }

    public void registerOnMeasurementEventListener(Q q6) {
        Object obj;
        O();
        e eVar = this.f18648s;
        synchronized (eVar) {
            try {
                obj = (R0) eVar.get(Integer.valueOf(q6.c()));
                if (obj == null) {
                    obj = new g2(this, q6);
                    eVar.put(Integer.valueOf(q6.c()), obj);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        g1Var.s();
        if (!g1Var.f1108w.add(obj)) {
            Z z3 = ((C0088z0) g1Var.f768s).f1414w;
            C0088z0.l(z3);
            z3.f902A.f("OnEventListener already registered");
        }
    }

    public void resetAnalyticsData(long j) {
        O();
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        g1Var.f1110y.set((Object) null);
        C0076v0 v0Var = ((C0088z0) g1Var.f768s).f1415x;
        C0088z0.l(v0Var);
        v0Var.A(new X0(g1Var, j, 1));
    }

    public void retrieveAndUploadBatches(N n6) {
        C0051m1 m1Var;
        O();
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        g1Var.s();
        C0088z0 z0Var = (C0088z0) g1Var.f768s;
        C0076v0 v0Var = z0Var.f1415x;
        C0088z0.l(v0Var);
        if (!v0Var.x()) {
            C0076v0 v0Var2 = z0Var.f1415x;
            C0088z0.l(v0Var2);
            if (Thread.currentThread() == v0Var2.f1361v) {
                Z z3 = z0Var.f1414w;
                C0088z0.l(z3);
                z3.f910x.f("Cannot retrieve and upload batches from analytics network thread");
            } else if (!N3.W.b()) {
                Z z6 = z0Var.f1414w;
                C0088z0.l(z6);
                z6.f906F.f("[sgtm] Started client-side batch upload work.");
                boolean z7 = false;
                int i6 = 0;
                int i7 = 0;
                while (!z7) {
                    Z z8 = z0Var.f1414w;
                    C0088z0.l(z8);
                    z8.f906F.f("[sgtm] Getting upload batches from service (FE)");
                    AtomicReference atomicReference = new AtomicReference();
                    C0076v0 v0Var3 = z0Var.f1415x;
                    C0088z0.l(v0Var3);
                    v0Var3.B(atomicReference, 10000, "[sgtm] Getting upload batches", new C0015a1(g1Var, atomicReference, 6, false));
                    T1 t12 = (T1) atomicReference.get();
                    if (t12 == null) {
                        break;
                    }
                    ArrayList arrayList = t12.f860r;
                    if (!arrayList.isEmpty()) {
                        Z z9 = z0Var.f1414w;
                        C0088z0.l(z9);
                        z9.f906F.g("[sgtm] Retrieved upload batches. count", Integer.valueOf(arrayList.size()));
                        i6 += arrayList.size();
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z7 = false;
                                break;
                            }
                            R1 r12 = (R1) it.next();
                            try {
                                URL url = new URI(r12.f838t).toURL();
                                AtomicReference atomicReference2 = new AtomicReference();
                                P q6 = ((C0088z0) g1Var.f768s).q();
                                q6.s();
                                y.h(q6.f814y);
                                String str = q6.f814y;
                                C0088z0 z0Var2 = (C0088z0) g1Var.f768s;
                                Z z10 = z0Var2.f1414w;
                                C0088z0.l(z10);
                                X x6 = z10.f906F;
                                Long valueOf = Long.valueOf(r12.f836r);
                                x6.i("[sgtm] Uploading data from app. row_id, url, uncompressed size", valueOf, r12.f838t, Integer.valueOf(r12.f837s.length));
                                if (!TextUtils.isEmpty(r12.f842x)) {
                                    Z z11 = z0Var2.f1414w;
                                    C0088z0.l(z11);
                                    z11.f906F.h(valueOf, r12.f842x, "[sgtm] Uploading data from app. row_id");
                                }
                                HashMap hashMap = new HashMap();
                                Bundle bundle = r12.f839u;
                                for (String next : bundle.keySet()) {
                                    String string = bundle.getString(next);
                                    if (!TextUtils.isEmpty(string)) {
                                        hashMap.put(next, string);
                                    }
                                }
                                C0045k1 k1Var = z0Var2.f1395F;
                                C0088z0.l(k1Var);
                                byte[] bArr = r12.f837s;
                                s2.e eVar = new s2.e((Object) g1Var, (Object) atomicReference2, (Object) r12, 4);
                                k1Var.t();
                                y.h(url);
                                y.h(bArr);
                                C0076v0 v0Var4 = ((C0088z0) k1Var.f768s).f1415x;
                                C0088z0.l(v0Var4);
                                v0Var4.D(new C0020c0(k1Var, str, url, bArr, hashMap, (C0039i1) eVar));
                                try {
                                    f2 f2Var = z0Var2.f1417z;
                                    C0088z0.j(f2Var);
                                    C0088z0 z0Var3 = (C0088z0) f2Var.f768s;
                                    z0Var3.f1392B.getClass();
                                    long j = 60000;
                                    long currentTimeMillis = System.currentTimeMillis() + 60000;
                                    synchronized (atomicReference2) {
                                        while (atomicReference2.get() == null && j > 0) {
                                            atomicReference2.wait(j);
                                            z0Var3.f1392B.getClass();
                                            j = currentTimeMillis - System.currentTimeMillis();
                                        }
                                    }
                                } catch (InterruptedException unused) {
                                    Z z12 = ((C0088z0) g1Var.f768s).f1414w;
                                    C0088z0.l(z12);
                                    z12.f902A.f("[sgtm] Interrupted waiting for uploading batch");
                                } catch (Throwable th) {
                                    throw th;
                                }
                                if (atomicReference2.get() == null) {
                                    m1Var = C0051m1.UNKNOWN;
                                } else {
                                    m1Var = (C0051m1) atomicReference2.get();
                                }
                            } catch (MalformedURLException | URISyntaxException e4) {
                                Z z13 = ((C0088z0) g1Var.f768s).f1414w;
                                C0088z0.l(z13);
                                z13.f910x.i("[sgtm] Bad upload url for row_id", r12.f838t, Long.valueOf(r12.f836r), e4);
                                m1Var = C0051m1.FAILURE;
                            }
                            if (m1Var == C0051m1.SUCCESS) {
                                i7++;
                            } else if (m1Var == C0051m1.BACKOFF) {
                                z7 = true;
                                break;
                            }
                        }
                    } else {
                        break;
                    }
                }
                Z z14 = z0Var.f1414w;
                C0088z0.l(z14);
                z14.f906F.h(Integer.valueOf(i6), Integer.valueOf(i7), "[sgtm] Completed client-side batch upload work. total, success");
                try {
                    n6.b();
                } catch (RemoteException e6) {
                    C0088z0 z0Var4 = this.f18647r;
                    y.h(z0Var4);
                    Z z15 = z0Var4.f1414w;
                    C0088z0.l(z15);
                    z15.f902A.g("Failed to call IDynamiteUploadBatchesCallback", e6);
                }
            } else {
                Z z16 = z0Var.f1414w;
                C0088z0.l(z16);
                z16.f910x.f("Cannot retrieve and upload batches from main thread");
            }
        } else {
            Z z17 = z0Var.f1414w;
            C0088z0.l(z17);
            z17.f910x.f("Cannot retrieve and upload batches from analytics worker thread");
        }
    }

    public void setConditionalUserProperty(Bundle bundle, long j) {
        O();
        if (bundle == null) {
            Z z3 = this.f18647r.f1414w;
            C0088z0.l(z3);
            z3.f910x.f("Conditional user property must not be null");
            return;
        }
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        g1Var.E(bundle, j);
    }

    public void setConsent(Bundle bundle, long j) {
    }

    public void setConsentThirdParty(Bundle bundle, long j) {
        O();
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        g1Var.K(bundle, -20, j);
    }

    public void setCurrentScreen(C2573a aVar, String str, String str2, long j) {
        O();
        Activity activity = (Activity) C2574b.j2(aVar);
        y.h(activity);
        setCurrentScreenByScionActivityInfo(W.b(activity), str, str2, j);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0088, code lost:
        if (r3 <= 500) goto L_0x00a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00b1, code lost:
        if (r3 <= 500) goto L_0x00c9;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setCurrentScreenByScionActivityInfo(com.google.android.gms.internal.measurement.W r6, java.lang.String r7, java.lang.String r8, long r9) {
        /*
            r5 = this;
            r5.O()
            B2.z0 r9 = r5.f18647r
            B2.s1 r9 = r9.f1393C
            B2.C0088z0.k(r9)
            java.lang.Object r10 = r9.f768s
            B2.z0 r10 = (B2.C0088z0) r10
            B2.h r0 = r10.f1412u
            boolean r0 = r0.F()
            if (r0 != 0) goto L_0x0023
            B2.Z r6 = r10.f1414w
            B2.C0088z0.l(r6)
            B2.X r6 = r6.f904C
            java.lang.String r7 = "setCurrentScreen cannot be called while screen reporting is disabled."
            r6.f(r7)
            return
        L_0x0023:
            B2.o1 r0 = r9.f1317u
            if (r0 != 0) goto L_0x0034
            B2.Z r6 = r10.f1414w
            B2.C0088z0.l(r6)
            B2.X r6 = r6.f904C
            java.lang.String r7 = "setCurrentScreen cannot be called while no activity active"
            r6.f(r7)
            return
        L_0x0034:
            java.util.concurrent.ConcurrentHashMap r1 = r9.f1320x
            int r2 = r6.f18266r
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r3 = r1.get(r2)
            if (r3 != 0) goto L_0x004f
            B2.Z r6 = r10.f1414w
            B2.C0088z0.l(r6)
            B2.X r6 = r6.f904C
            java.lang.String r7 = "setCurrentScreen must be called with an activity in the activity lifecycle"
            r6.f(r7)
            return
        L_0x004f:
            if (r8 != 0) goto L_0x0057
            java.lang.String r8 = r6.f18267s
            java.lang.String r8 = r9.y(r8)
        L_0x0057:
            java.lang.String r3 = r0.f1265b
            java.lang.String r0 = r0.f1264a
            boolean r3 = java.util.Objects.equals(r3, r8)
            boolean r0 = java.util.Objects.equals(r0, r7)
            if (r3 == 0) goto L_0x0075
            if (r0 != 0) goto L_0x0068
            goto L_0x0075
        L_0x0068:
            B2.Z r6 = r10.f1414w
            B2.C0088z0.l(r6)
            B2.X r6 = r6.f904C
            java.lang.String r7 = "setCurrentScreen cannot be called with the same class and name"
            r6.f(r7)
            return
        L_0x0075:
            r0 = 500(0x1f4, float:7.0E-43)
            if (r7 == 0) goto L_0x00a0
            int r3 = r7.length()
            if (r3 <= 0) goto L_0x008b
            int r3 = r7.length()
            B2.h r4 = r10.f1412u
            r4.getClass()
            if (r3 > r0) goto L_0x008b
            goto L_0x00a0
        L_0x008b:
            B2.Z r6 = r10.f1414w
            B2.C0088z0.l(r6)
            B2.X r6 = r6.f904C
            int r7 = r7.length()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.String r8 = "Invalid screen name length in setCurrentScreen. Length"
            r6.g(r8, r7)
            return
        L_0x00a0:
            if (r8 == 0) goto L_0x00c9
            int r3 = r8.length()
            if (r3 <= 0) goto L_0x00b4
            int r3 = r8.length()
            B2.h r4 = r10.f1412u
            r4.getClass()
            if (r3 > r0) goto L_0x00b4
            goto L_0x00c9
        L_0x00b4:
            B2.Z r6 = r10.f1414w
            B2.C0088z0.l(r6)
            B2.X r6 = r6.f904C
            int r7 = r8.length()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.String r8 = "Invalid class name length in setCurrentScreen. Length"
            r6.g(r8, r7)
            return
        L_0x00c9:
            B2.Z r0 = r10.f1414w
            B2.C0088z0.l(r0)
            B2.X r0 = r0.f906F
            if (r7 != 0) goto L_0x00d5
            java.lang.String r3 = "null"
            goto L_0x00d6
        L_0x00d5:
            r3 = r7
        L_0x00d6:
            java.lang.String r4 = "Setting current screen to name, class"
            r0.h(r3, r8, r4)
            B2.o1 r0 = new B2.o1
            B2.f2 r10 = r10.f1417z
            B2.C0088z0.j(r10)
            long r3 = r10.m0()
            r0.<init>(r3, r7, r8)
            r1.put(r2, r0)
            java.lang.String r6 = r6.f18267s
            r7 = 1
            r9.A(r6, r0, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.AppMeasurementDynamiteService.setCurrentScreenByScionActivityInfo(com.google.android.gms.internal.measurement.W, java.lang.String, java.lang.String, long):void");
    }

    public void setDataCollectionEnabled(boolean z3) {
        O();
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        g1Var.s();
        C0076v0 v0Var = ((C0088z0) g1Var.f768s).f1415x;
        C0088z0.l(v0Var);
        v0Var.A(new W0(g1Var, z3));
    }

    public void setDefaultEventParameters(Bundle bundle) {
        Bundle bundle2;
        O();
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        if (bundle == null) {
            bundle2 = new Bundle();
        } else {
            bundle2 = new Bundle(bundle);
        }
        C0076v0 v0Var = ((C0088z0) g1Var.f768s).f1415x;
        C0088z0.l(v0Var);
        v0Var.A(new C0018b1(g1Var, bundle2, 2));
    }

    public void setEventInterceptor(Q q6) {
        boolean z3;
        O();
        A.j jVar = new A.j(this, q6);
        C0076v0 v0Var = this.f18647r.f1415x;
        C0088z0.l(v0Var);
        if (v0Var.x()) {
            C0033g1 g1Var = this.f18647r.f1394D;
            C0088z0.k(g1Var);
            g1Var.r();
            g1Var.s();
            A.j jVar2 = g1Var.f1107v;
            if (jVar != jVar2) {
                if (jVar2 == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                y.j("EventInterceptor already set.", z3);
            }
            g1Var.f1107v = jVar;
            return;
        }
        C0076v0 v0Var2 = this.f18647r.f1415x;
        C0088z0.l(v0Var2);
        v0Var2.A(new C0058p(this, jVar));
    }

    public void setInstanceIdProvider(T t4) {
        O();
    }

    public void setMeasurementEnabled(boolean z3, long j) {
        O();
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        Boolean valueOf = Boolean.valueOf(z3);
        g1Var.s();
        C0076v0 v0Var = ((C0088z0) g1Var.f768s).f1415x;
        C0088z0.l(v0Var);
        v0Var.A(new C0058p(g1Var, valueOf));
    }

    public void setMinimumSessionDuration(long j) {
        O();
    }

    public void setSessionTimeoutDuration(long j) {
        O();
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        C0076v0 v0Var = ((C0088z0) g1Var.f768s).f1415x;
        C0088z0.l(v0Var);
        v0Var.A(new X0(g1Var, j, 0));
    }

    public void setSgtmDebugInfo(Intent intent) {
        O();
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        Uri data = intent.getData();
        C0088z0 z0Var = (C0088z0) g1Var.f768s;
        if (data == null) {
            Z z3 = z0Var.f1414w;
            C0088z0.l(z3);
            z3.f905D.f("Activity intent has no data. Preview Mode was not enabled.");
            return;
        }
        String queryParameter = data.getQueryParameter("sgtm_debug_enable");
        if (queryParameter == null || !queryParameter.equals("1")) {
            Z z6 = z0Var.f1414w;
            C0088z0.l(z6);
            z6.f905D.f("[sgtm] Preview Mode was not enabled.");
            z0Var.f1412u.f1115u = null;
            return;
        }
        String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
        if (!TextUtils.isEmpty(queryParameter2)) {
            Z z7 = z0Var.f1414w;
            C0088z0.l(z7);
            z7.f905D.g("[sgtm] Preview Mode was enabled. Using the sgtmPreviewKey: ", queryParameter2);
            z0Var.f1412u.f1115u = queryParameter2;
        }
    }

    public void setUserId(String str, long j) {
        O();
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        C0088z0 z0Var = (C0088z0) g1Var.f768s;
        if (str == null || !TextUtils.isEmpty(str)) {
            C0076v0 v0Var = z0Var.f1415x;
            C0088z0.l(v0Var);
            v0Var.A(new C0058p(9, (Object) g1Var, (Object) str));
            g1Var.B((String) null, "_id", str, true, j);
            return;
        }
        Z z3 = z0Var.f1414w;
        C0088z0.l(z3);
        z3.f902A.f("User ID must be non-empty or null");
    }

    public void setUserProperty(String str, String str2, C2573a aVar, boolean z3, long j) {
        O();
        Object j22 = C2574b.j2(aVar);
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        g1Var.B(str, str2, j22, z3, j);
    }

    public void unregisterOnMeasurementEventListener(Q q6) {
        Object obj;
        O();
        e eVar = this.f18648s;
        synchronized (eVar) {
            obj = (R0) eVar.remove(Integer.valueOf(q6.c()));
        }
        if (obj == null) {
            obj = new g2(this, q6);
        }
        C0033g1 g1Var = this.f18647r.f1394D;
        C0088z0.k(g1Var);
        g1Var.s();
        if (!g1Var.f1108w.remove(obj)) {
            Z z3 = ((C0088z0) g1Var.f768s).f1414w;
            C0088z0.l(z3);
            z3.f902A.f("OnEventListener had not been registered");
        }
    }
}
