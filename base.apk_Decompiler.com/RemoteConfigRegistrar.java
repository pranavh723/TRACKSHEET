package com.google.firebase.remoteconfig;

import Y0.P;
import android.content.Context;
import b4.e;
import com.google.android.gms.internal.ads.Im;
import com.google.firebase.components.ComponentRegistrar;
import f3.C2274g;
import g3.c;
import h3.a;
import j3.b;
import j4.m;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import l3.C2390b;
import m4.C2401a;
import o3.C2505b;
import o3.C2506c;
import o3.h;
import o3.p;

public class RemoteConfigRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-rc";

    /* access modifiers changed from: private */
    public static m lambda$getComponents$0(p pVar, C2506c cVar) {
        c cVar2;
        Context context = (Context) cVar.get(Context.class);
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) cVar.f(pVar);
        C2274g gVar = (C2274g) cVar.get(C2274g.class);
        e eVar = (e) cVar.get(e.class);
        a aVar = (a) cVar.get(a.class);
        synchronized (aVar) {
            try {
                if (!aVar.f19755a.containsKey("frc")) {
                    aVar.f19755a.put("frc", new c(aVar.f19756b));
                }
                cVar2 = (c) aVar.f19755a.get("frc");
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return new m(context, scheduledExecutorService, gVar, eVar, cVar2, cVar.c(b.class));
    }

    public List<C2505b> getComponents() {
        p pVar = new p(C2390b.class, ScheduledExecutorService.class);
        Im im = new Im(m.class, new Class[]{C2401a.class});
        im.f10349a = LIBRARY_NAME;
        im.a(h.b(Context.class));
        im.a(new h(pVar, 1, 0));
        im.a(h.b(C2274g.class));
        im.a(h.b(e.class));
        im.a(h.b(a.class));
        im.a(h.a(b.class));
        im.f10354f = new Y3.b(pVar, 2);
        im.c(2);
        return Arrays.asList(new C2505b[]{im.b(), P.h(LIBRARY_NAME, "22.1.2")});
    }
}
