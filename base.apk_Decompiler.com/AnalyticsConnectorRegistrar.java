package com.google.firebase.analytics.connector.internal;

import B2.D;
import G2.q;
import M3.d;
import Y0.P;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.ads.Im;
import com.google.android.gms.internal.measurement.C2089o0;
import com.google.firebase.components.ComponentRegistrar;
import f3.C2274g;
import i2.y;
import j3.b;
import j3.c;
import java.util.Arrays;
import java.util.List;
import o3.C2505b;
import o3.C2506c;
import o3.h;
import o3.j;

public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    /* access modifiers changed from: private */
    public static b lambda$getComponents$0(C2506c cVar) {
        C2274g gVar = (C2274g) cVar.get(C2274g.class);
        Context context = (Context) cVar.get(Context.class);
        d dVar = (d) cVar.get(d.class);
        y.h(gVar);
        y.h(context);
        y.h(dVar);
        y.h(context.getApplicationContext());
        if (c.f20228c == null) {
            synchronized (c.class) {
                try {
                    if (c.f20228c == null) {
                        Bundle bundle = new Bundle(1);
                        gVar.a();
                        if ("[DEFAULT]".equals(gVar.f19464b)) {
                            ((j) dVar).b(q.f2131s, j3.d.f20231a);
                            bundle.putBoolean("dataCollectionDefaultEnabled", gVar.k());
                        }
                        c.f20228c = new c(C2089o0.e(context, bundle).f18503b);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c.f20228c;
    }

    public List<C2505b> getComponents() {
        Im a6 = C2505b.a(b.class);
        a6.a(h.b(C2274g.class));
        a6.a(h.b(Context.class));
        a6.a(h.b(d.class));
        a6.f10354f = D.f597D;
        a6.c(2);
        return Arrays.asList(new C2505b[]{a6.b(), P.h("fire-analytics", "22.5.0")});
    }
}
