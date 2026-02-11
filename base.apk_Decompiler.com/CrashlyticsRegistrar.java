package com.google.firebase.crashlytics;

import F5.e;
import Y0.P;
import android.util.Log;
import com.google.android.gms.internal.ads.Im;
import com.google.firebase.components.ComponentRegistrar;
import f3.C2274g;
import j3.b;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import l3.C2389a;
import l3.C2390b;
import l3.C2391c;
import m4.C2401a;
import o3.C2504a;
import o3.C2505b;
import o3.h;
import o3.p;
import p4.C2586a;
import p4.C2588c;
import p4.C2589d;
import q3.C2607b;
import r3.C2622a;

public class CrashlyticsRegistrar implements ComponentRegistrar {

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ int f18778d = 0;

    /* renamed from: a  reason: collision with root package name */
    public final p f18779a;

    /* renamed from: b  reason: collision with root package name */
    public final p f18780b;

    /* renamed from: c  reason: collision with root package name */
    public final p f18781c;

    static {
        C2589d dVar = C2589d.f21173r;
        Map map = C2588c.f21172b;
        if (map.containsKey(dVar)) {
            Log.d("SessionsDependencies", "Dependency " + dVar + " already added.");
            return;
        }
        map.put(dVar, new C2586a(new e(true)));
        Log.d("SessionsDependencies", "Dependency to " + dVar + " added.");
    }

    public CrashlyticsRegistrar() {
        Class<ExecutorService> cls = ExecutorService.class;
        this.f18779a = new p(C2389a.class, cls);
        this.f18780b = new p(C2390b.class, cls);
        this.f18781c = new p(C2391c.class, cls);
    }

    public final List getComponents() {
        Im a6 = C2505b.a(C2607b.class);
        a6.f10349a = "fire-cls";
        a6.a(h.b(C2274g.class));
        a6.a(h.b(b4.e.class));
        a6.a(new h(this.f18779a, 1, 0));
        a6.a(new h(this.f18780b, 1, 0));
        a6.a(new h(this.f18781c, 1, 0));
        a6.a(new h(0, 2, C2622a.class));
        a6.a(new h(0, 2, b.class));
        a6.a(new h(0, 2, C2401a.class));
        a6.f10354f = new C2504a(2, this);
        a6.c(2);
        return Arrays.asList(new C2505b[]{a6.b(), P.h("fire-cls", "19.4.4")});
    }
}
