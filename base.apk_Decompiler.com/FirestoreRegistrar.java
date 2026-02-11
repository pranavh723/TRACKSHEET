package com.google.firebase.firestore;

import N3.L;
import W3.j;
import Y0.P;
import Y3.h;
import android.content.Context;
import com.google.android.gms.internal.ads.Im;
import com.google.firebase.components.ComponentRegistrar;
import f3.C2274g;
import f3.C2277j;
import i4.b;
import java.util.Arrays;
import java.util.List;
import m3.C2400a;
import n3.C2489a;
import o3.C2505b;
import o3.C2506c;

public class FirestoreRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fst";

    /* access modifiers changed from: private */
    public static /* synthetic */ L lambda$getComponents$0(C2506c cVar) {
        return new L((Context) cVar.get(Context.class), (C2274g) cVar.get(C2274g.class), cVar.e(C2489a.class), cVar.e(C2400a.class), new j(cVar.c(b.class), cVar.c(h.class), (C2277j) cVar.get(C2277j.class)));
    }

    public List<C2505b> getComponents() {
        Im a6 = C2505b.a(L.class);
        a6.f10349a = LIBRARY_NAME;
        a6.a(o3.h.b(C2274g.class));
        a6.a(o3.h.b(Context.class));
        a6.a(o3.h.a(h.class));
        a6.a(o3.h.a(b.class));
        a6.a(new o3.h(0, 2, C2489a.class));
        a6.a(new o3.h(0, 2, C2400a.class));
        a6.a(new o3.h(0, 0, C2277j.class));
        a6.f10354f = new A4.b(16);
        return Arrays.asList(new C2505b[]{a6.b(), P.h(LIBRARY_NAME, "25.1.4")});
    }
}
