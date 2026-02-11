package com.google.firebase.abt.component;

import Y0.P;
import Z2.c;
import android.content.Context;
import com.google.android.gms.internal.ads.Im;
import com.google.firebase.components.ComponentRegistrar;
import h3.a;
import j3.b;
import java.util.Arrays;
import java.util.List;
import o3.C2505b;
import o3.C2506c;
import o3.h;

public class AbtRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-abt";

    /* access modifiers changed from: private */
    public static /* synthetic */ a lambda$getComponents$0(C2506c cVar) {
        return new a((Context) cVar.get(Context.class), cVar.c(b.class));
    }

    public List<C2505b> getComponents() {
        Im a6 = C2505b.a(a.class);
        a6.f10349a = LIBRARY_NAME;
        a6.a(h.b(Context.class));
        a6.a(h.a(b.class));
        a6.f10354f = new c(19);
        return Arrays.asList(new C2505b[]{a6.b(), P.h(LIBRARY_NAME, "21.1.1")});
    }
}
