package com.google.firebase.datatransport;

import A4.b;
import G3.a;
import Y0.P;
import android.content.Context;
import com.google.android.gms.internal.ads.Im;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import o3.C2505b;
import o3.h;
import o3.p;
import r1.f;

public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    public List<C2505b> getComponents() {
        Class<f> cls = f.class;
        Im a6 = C2505b.a(cls);
        a6.f10349a = LIBRARY_NAME;
        Class<Context> cls2 = Context.class;
        a6.a(h.b(cls2));
        a6.f10354f = new b(7);
        C2505b b6 = a6.b();
        Im b7 = C2505b.b(new p(a.class, cls));
        b7.a(h.b(cls2));
        b7.f10354f = new b(8);
        C2505b b8 = b7.b();
        Im b9 = C2505b.b(new p(G3.b.class, cls));
        b9.a(h.b(cls2));
        b9.f10354f = new b(9);
        return Arrays.asList(new C2505b[]{b6, b8, b9.b(), P.h(LIBRARY_NAME, "19.0.0")});
    }
}
