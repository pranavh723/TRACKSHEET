package com.google.firebase.installations;

import Y0.P;
import Y3.f;
import Y3.g;
import Z2.c;
import b4.C0631d;
import b4.e;
import com.google.android.gms.internal.ads.Im;
import com.google.firebase.components.ComponentRegistrar;
import f3.C2274g;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import l3.C2389a;
import l3.C2390b;
import o3.C2504a;
import o3.C2505b;
import o3.C2506c;
import o3.h;
import o3.p;
import p3.j;

public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* access modifiers changed from: private */
    public static e lambda$getComponents$0(C2506c cVar) {
        return new C0631d((C2274g) cVar.get(C2274g.class), cVar.c(g.class), (ExecutorService) cVar.f(new p(C2389a.class, ExecutorService.class)), new j((Executor) cVar.f(new p(C2390b.class, Executor.class))));
    }

    public List<C2505b> getComponents() {
        Im a6 = C2505b.a(e.class);
        a6.f10349a = LIBRARY_NAME;
        a6.a(h.b(C2274g.class));
        a6.a(h.a(g.class));
        a6.a(new h(new p(C2389a.class, ExecutorService.class), 1, 0));
        a6.a(new h(new p(C2390b.class, Executor.class), 1, 0));
        a6.f10354f = new c(1);
        C2505b b6 = a6.b();
        f fVar = new f(0);
        Im a7 = C2505b.a(f.class);
        a7.f10351c = 1;
        a7.f10354f = new C2504a(0, fVar);
        return Arrays.asList(new C2505b[]{b6, a7.b(), P.h(LIBRARY_NAME, "18.0.0")});
    }
}
