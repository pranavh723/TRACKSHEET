package com.google.firebase;

import android.support.v4.media.session.b;
import com.google.android.gms.internal.ads.Im;
import com.google.firebase.components.ComponentRegistrar;
import f3.C2276i;
import java.util.List;
import java.util.concurrent.Executor;
import l3.C2389a;
import l3.C2390b;
import l3.C2391c;
import l3.C2392d;
import o3.C2505b;
import o3.h;
import o3.p;
import x5.C2927q;

public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    public List<C2505b> getComponents() {
        Class<C2389a> cls = C2389a.class;
        Class<C2927q> cls2 = C2927q.class;
        Im b6 = C2505b.b(new p(cls, cls2));
        Class<Executor> cls3 = Executor.class;
        b6.a(new h(new p(cls, cls3), 1, 0));
        b6.f10354f = C2276i.f19472s;
        C2505b b7 = b6.b();
        Class<C2391c> cls4 = C2391c.class;
        Im b8 = C2505b.b(new p(cls4, cls2));
        b8.a(new h(new p(cls4, cls3), 1, 0));
        b8.f10354f = C2276i.f19473t;
        C2505b b9 = b8.b();
        Class<C2390b> cls5 = C2390b.class;
        Im b10 = C2505b.b(new p(cls5, cls2));
        b10.a(new h(new p(cls5, cls3), 1, 0));
        b10.f10354f = C2276i.f19474u;
        C2505b b11 = b10.b();
        Class<C2392d> cls6 = C2392d.class;
        Im b12 = C2505b.b(new p(cls6, cls2));
        b12.a(new h(new p(cls6, cls3), 1, 0));
        b12.f10354f = C2276i.f19475v;
        return b.z(b7, b9, b11, b12.b());
    }
}
