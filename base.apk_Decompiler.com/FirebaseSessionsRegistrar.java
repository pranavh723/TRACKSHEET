package com.google.firebase.sessions;

import M1.C0153n;
import Q3.A;
import X4.a;
import Y0.P;
import Z2.c;
import a4.C0501b;
import android.content.Context;
import android.support.v4.media.session.b;
import b4.e;
import c5.C0691h;
import com.google.android.gms.internal.ads.Im;
import com.google.firebase.components.ComponentRegistrar;
import f3.C2274g;
import java.util.List;
import l3.C2389a;
import l3.C2390b;
import n5.h;
import o3.C2505b;
import o3.C2506c;
import o3.p;
import o4.C2518L;
import o4.C2527V;
import o4.C2546i;
import o4.C2550m;
import o4.C2554q;
import o4.C2557t;
import o4.C2558u;
import o4.C2559v;
import o4.C2562y;
import r1.f;
import r4.C2625a;
import r4.C2627c;
import x5.C2927q;

public final class FirebaseSessionsRegistrar implements ComponentRegistrar {
    private static final C2562y Companion = new Object();
    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    @Deprecated
    public static final String TAG = "FirebaseSessions";
    /* access modifiers changed from: private */
    public static final p appContext = p.a(Context.class);
    /* access modifiers changed from: private */
    public static final p backgroundDispatcher;
    /* access modifiers changed from: private */
    public static final p blockingDispatcher;
    /* access modifiers changed from: private */
    public static final p firebaseApp = p.a(C2274g.class);
    /* access modifiers changed from: private */
    public static final p firebaseInstallationsApi = p.a(e.class);
    /* access modifiers changed from: private */
    public static final p firebaseSessionsComponent = p.a(C2557t.class);
    /* access modifiers changed from: private */
    public static final p transportFactory = p.a(f.class);

    /* JADX WARNING: type inference failed for: r0v0, types: [o4.y, java.lang.Object] */
    static {
        Class<C2927q> cls = C2927q.class;
        backgroundDispatcher = new p(C2389a.class, cls);
        blockingDispatcher = new p(C2390b.class, cls);
    }

    /* access modifiers changed from: private */
    public static final C2554q getComponents$lambda$0(C2506c cVar) {
        return (C2554q) ((C2546i) ((C2557t) cVar.f(firebaseSessionsComponent))).f21056i.get();
    }

    /* JADX WARNING: type inference failed for: r4v3, types: [o4.i, o4.t, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r5v2, types: [o4.z, r4.b, java.lang.Object] */
    /* access modifiers changed from: private */
    public static final C2557t getComponents$lambda$1(C2506c cVar) {
        Object f6 = cVar.f(appContext);
        h.d("container[appContext]", f6);
        Object f7 = cVar.f(backgroundDispatcher);
        h.d("container[backgroundDispatcher]", f7);
        Object f8 = cVar.f(blockingDispatcher);
        h.d("container[blockingDispatcher]", f8);
        C0691h hVar = (C0691h) f8;
        Object f9 = cVar.f(firebaseApp);
        h.d("container[firebaseApp]", f9);
        Object f10 = cVar.f(firebaseInstallationsApi);
        h.d("container[firebaseInstallationsApi]", f10);
        C0501b g6 = cVar.g(transportFactory);
        h.d("container.getProvider(transportFactory)", g6);
        ? obj = new Object();
        obj.f21048a = C2627c.a((C2274g) f9);
        C2627c a6 = C2627c.a((Context) f6);
        obj.f21049b = a6;
        obj.f21050c = C2625a.a(new C2558u(a6, 2));
        obj.f21051d = C2627c.a((C0691h) f7);
        obj.f21052e = C2627c.a((e) f10);
        a a7 = C2625a.a(new C2558u(obj.f21048a, 0));
        obj.f21053f = a7;
        obj.f21054g = C2625a.a(new C2518L(a7, obj.f21051d));
        obj.f21055h = C2625a.a(new C2527V(obj.f21050c, C2625a.a(new C0153n(obj.f21051d, obj.f21052e, obj.f21053f, obj.f21054g, C2625a.a(new A(21, (Object) C2625a.a(new C2550m(obj.f21049b, 1)))), 26)), 1));
        a a8 = C2625a.a(new C2550m(obj.f21049b, 2));
        C2627c cVar2 = obj.f21048a;
        a aVar = obj.f21055h;
        C2627c cVar3 = obj.f21051d;
        ? obj2 = new Object();
        obj2.f21091r = cVar2;
        obj2.f21093t = aVar;
        obj2.f21092s = cVar3;
        obj2.f21094u = a8;
        obj.f21056i = C2625a.a(obj2);
        obj.j = C2625a.a(new C2518L(obj.f21051d, C2625a.a(new C2558u(obj.f21049b, 1))));
        obj.f21057k = C2625a.a(new C0153n(obj.f21048a, obj.f21052e, obj.f21055h, C2625a.a(new C2550m(C2627c.a(g6), 0)), obj.f21051d, 25));
        obj.f21058l = C2625a.a(C2559v.f21087a);
        obj.f21059m = C2625a.a(new C2527V(obj.f21058l, C2625a.a(C2559v.f21088b), 0));
        return obj;
    }

    public List<C2505b> getComponents() {
        Im a6 = C2505b.a(C2554q.class);
        a6.f10349a = LIBRARY_NAME;
        a6.a(o3.h.c(firebaseSessionsComponent));
        a6.f10354f = new c(25);
        a6.c(2);
        C2505b b6 = a6.b();
        Im a7 = C2505b.a(C2557t.class);
        a7.f10349a = "fire-sessions-component";
        a7.a(o3.h.c(appContext));
        a7.a(o3.h.c(backgroundDispatcher));
        a7.a(o3.h.c(blockingDispatcher));
        a7.a(o3.h.c(firebaseApp));
        a7.a(o3.h.c(firebaseInstallationsApi));
        a7.a(new o3.h(transportFactory, 1, 1));
        a7.f10354f = new c(26);
        return b.z(b6, a7.b(), P.h(LIBRARY_NAME, "2.1.2"));
    }
}
