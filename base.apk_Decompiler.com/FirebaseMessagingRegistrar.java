package com.google.firebase.messaging;

import M3.d;
import Y0.P;
import Y3.h;
import Z3.a;
import b4.e;
import com.google.android.gms.internal.ads.Im;
import com.google.firebase.components.ComponentRegistrar;
import f3.C2274g;
import i4.b;
import java.util.Arrays;
import java.util.List;
import o3.C2505b;
import o3.C2506c;
import o3.p;
import r1.f;

public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(p pVar, C2506c cVar) {
        C2274g gVar = (C2274g) cVar.get(C2274g.class);
        if (cVar.get(a.class) == null) {
            return new FirebaseMessaging(gVar, cVar.c(b.class), cVar.c(h.class), (e) cVar.get(e.class), cVar.g(pVar), (d) cVar.get(d.class));
        }
        throw new ClassCastException();
    }

    public List<C2505b> getComponents() {
        p pVar = new p(G3.b.class, f.class);
        Im a6 = C2505b.a(FirebaseMessaging.class);
        a6.f10349a = LIBRARY_NAME;
        a6.a(o3.h.b(C2274g.class));
        a6.a(new o3.h(0, 0, a.class));
        a6.a(o3.h.a(b.class));
        a6.a(o3.h.a(h.class));
        a6.a(o3.h.b(e.class));
        a6.a(new o3.h(pVar, 0, 1));
        a6.a(o3.h.b(d.class));
        a6.f10354f = new Y3.b(pVar, 1);
        a6.c(1);
        return Arrays.asList(new C2505b[]{a6.b(), P.h(LIBRARY_NAME, "24.1.2")});
    }
}
