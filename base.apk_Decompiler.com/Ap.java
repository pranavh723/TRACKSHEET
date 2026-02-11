package com.google.android.gms.internal.ads;

import M1.C0159q;
import M1.r;
import N2.c;
import Q1.e;
import android.content.Context;
import f2.f;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class Ap implements C1655rp {

    /* renamed from: a  reason: collision with root package name */
    public final Context f8896a;

    /* renamed from: b  reason: collision with root package name */
    public final ScheduledExecutorService f8897b;

    /* renamed from: c  reason: collision with root package name */
    public final C1838vw f8898c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f8899d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f8900e;

    public Ap(C1509oa oaVar, Context context, ScheduledExecutorService scheduledExecutorService, C1838vw vwVar, int i6, boolean z3, boolean z6) {
        this.f8896a = context;
        this.f8897b = scheduledExecutorService;
        this.f8898c = vwVar;
        this.f8899d = z3;
        this.f8900e = z6;
    }

    public final int a() {
        return 40;
    }

    public final c e() {
        C0731Fd fd = new C0731Fd();
        e eVar = C0159q.f3029f.f3030a;
        f fVar = f.f19415b;
        Context context = this.f8896a;
        int c2 = fVar.c(context, 12451000);
        if (c2 == 0 || c2 == 2) {
            C0724Ed.f9481a.execute(new C1575pw(11, context, fd));
        }
        C1443mw r6 = C1443mw.r(fd);
        C2007zp zpVar = new C2007zp(this, 0);
        C1838vw vwVar = this.f8898c;
        return C7.a0((C1443mw) C7.F0(C7.C0(r6, zpVar, vwVar), ((Long) r.f3035d.f3038c.a(H7.f9979Y0)).longValue(), TimeUnit.MILLISECONDS, this.f8897b), Throwable.class, new C2007zp(this, 1), vwVar);
    }
}
