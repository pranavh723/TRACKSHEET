package com.google.android.gms.internal.ads;

import M1.r;
import N2.c;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.cm  reason: case insensitive filesystem */
public final class C0995cm implements C1083em {

    /* renamed from: a  reason: collision with root package name */
    public final Map f13719a;

    /* renamed from: b  reason: collision with root package name */
    public final C0710Cd f13720b;

    /* renamed from: c  reason: collision with root package name */
    public final Xh f13721c;

    public C0995cm(Map map, C0710Cd cd, Xh xh) {
        this.f13719a = map;
        this.f13720b = cd;
        this.f13721c = xh;
    }

    public final c a(C1423mc mcVar) {
        this.f13721c.E0(mcVar);
        Ov o02 = C7.o0(new Ll(3));
        for (String trim : ((String) r.f3035d.f3038c.a(H7.V7)).split(",")) {
            C1636rD rDVar = (C1636rD) this.f13719a.get(trim.trim());
            if (rDVar != null) {
                o02 = C7.j0(o02, Ll.class, new C0693Aa(7, rDVar, mcVar), this.f13720b);
            }
        }
        o02.a(new C1575pw(0, o02, new C1528ot(20, (Object) this)), C0724Ed.f9487g);
        return o02;
    }
}
