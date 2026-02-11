package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import N2.c;
import P1.K;
import android.content.Context;
import android.os.Binder;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;

public final class Sl implements C1083em {

    /* renamed from: h  reason: collision with root package name */
    public static final Pattern f11879h = Pattern.compile("Received error HTTP response code: (.*)");

    /* renamed from: a  reason: collision with root package name */
    public final C0986cd f11880a;

    /* renamed from: b  reason: collision with root package name */
    public final C0710Cd f11881b;

    /* renamed from: c  reason: collision with root package name */
    public final Dq f11882c;

    /* renamed from: d  reason: collision with root package name */
    public final ScheduledExecutorService f11883d;

    /* renamed from: e  reason: collision with root package name */
    public final C1740tm f11884e;

    /* renamed from: f  reason: collision with root package name */
    public final C1745tr f11885f;

    /* renamed from: g  reason: collision with root package name */
    public final Context f11886g;

    public Sl(Context context, Dq dq, C0986cd cdVar, C0710Cd cd, ScheduledExecutorService scheduledExecutorService, C1740tm tmVar, C1745tr trVar) {
        this.f11886g = context;
        this.f11882c = dq;
        this.f11880a = cdVar;
        this.f11881b = cd;
        this.f11883d = scheduledExecutorService;
        this.f11884e = tmVar;
        this.f11885f = trVar;
    }

    public final c a(C1423mc mcVar) {
        c cVar;
        C0986cd cdVar = this.f11880a;
        String str = mcVar.f15208u;
        K k5 = m.f2706B.f2710c;
        boolean d6 = K.d(str);
        C0710Cd cd = (C0710Cd) cdVar.f13672t;
        if (d6) {
            cVar = C7.o0(new Ll(1));
        } else {
            Class<ExecutionException> cls = ExecutionException.class;
            cVar = C7.j0(((C0710Cd) cdVar.f13671s).b(new E4(5, cdVar, mcVar)), cls, new C0789Nf(2), cd);
        }
        Ev j02 = C7.j0(cVar, C1127fm.class, new Ol(cdVar, mcVar, Binder.getCallingUid(), 0), cd);
        C1570pr e4 = J7.e(this.f11886g, 11);
        C7.T(j02, e4);
        Sv E02 = C7.E0(j02, new M9(7, (Object) this), this.f11881b);
        D7 d7 = H7.f10098q5;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            D7 d72 = H7.f10105r5;
            Class<TimeoutException> cls2 = TimeoutException.class;
            E02 = C7.j0(C7.F0(E02, (long) ((Integer) rVar.f3038c.a(d72)).intValue(), TimeUnit.SECONDS, this.f11883d), cls2, new C0789Nf(3), C0724Ed.f9487g);
        }
        C7.p0(E02, this.f11885f, e4, false);
        X4 x42 = new X4(22, (Object) this);
        E02.a(new C1575pw(0, E02, x42), C0724Ed.f9487g);
        return E02;
    }
}
