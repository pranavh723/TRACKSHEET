package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import P1.K;
import Q1.a;
import android.content.Context;
import android.os.Binder;
import java.util.AbstractCollection;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.ur  reason: case insensitive filesystem */
public final class C1789ur implements Runnable {

    /* renamed from: A  reason: collision with root package name */
    public static final Object f17095A = new Object();

    /* renamed from: B  reason: collision with root package name */
    public static final Object f17096B = new Object();

    /* renamed from: C  reason: collision with root package name */
    public static Boolean f17097C;

    /* renamed from: z  reason: collision with root package name */
    public static final Object f17098z = new Object();

    /* renamed from: r  reason: collision with root package name */
    public final Context f17099r;

    /* renamed from: s  reason: collision with root package name */
    public final a f17100s;

    /* renamed from: t  reason: collision with root package name */
    public final C1921xr f17101t = Ar.x();

    /* renamed from: u  reason: collision with root package name */
    public String f17102u = "";

    /* renamed from: v  reason: collision with root package name */
    public int f17103v;

    /* renamed from: w  reason: collision with root package name */
    public final Jk f17104w;

    /* renamed from: x  reason: collision with root package name */
    public final AbstractCollection f17105x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f17106y = false;

    public C1789ur(Context context, a aVar, Jk jk, C1509oa oaVar) {
        this.f17099r = context;
        this.f17100s = aVar;
        this.f17104w = jk;
        if (((Boolean) r.f3035d.f3038c.a(H7.C8)).booleanValue()) {
            this.f17105x = K.y();
            return;
        }
        Ku ku = Mu.f10874s;
        this.f17105x = C0960bv.f13573v;
    }

    public static boolean a() {
        boolean booleanValue;
        boolean z3;
        synchronized (f17098z) {
            try {
                if (f17097C == null) {
                    if (!((Boolean) C1062e8.f13993b.p()).booleanValue()) {
                        f17097C = Boolean.FALSE;
                    } else {
                        if (Math.random() < ((Double) C1062e8.f13992a.p()).doubleValue()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        f17097C = Boolean.valueOf(z3);
                    }
                }
                booleanValue = f17097C.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return booleanValue;
    }

    public final void b(C1657rr rrVar) {
        C0724Ed.f9481a.a(new Km(9, this, rrVar));
    }

    public final void run() {
        byte[] d6;
        if (a()) {
            Object obj = f17095A;
            synchronized (obj) {
                try {
                    if (((Ar) this.f17101t.f17338s).w() != 0) {
                        try {
                            synchronized (obj) {
                                d6 = ((Ar) this.f17101t.b()).d();
                                C1921xr xrVar = this.f17101t;
                                xrVar.d();
                                Ar.z((Ar) xrVar.f17338s);
                            }
                            C1477nm nmVar = new C1477nm((String) r.f3035d.f3038c.a(H7.w8), 60000, new HashMap(), d6, "application/x-protobuf");
                            Context context = this.f17099r;
                            String str = this.f17100s.f5011r;
                            Binder.getCallingUid();
                            new Xi(24, (Object) context, (Object) str).r(nmVar);
                        } catch (Exception e4) {
                            if (!(e4 instanceof Ll) || ((Ll) e4).f10715r != 3) {
                                m.f2706B.f2714g.g("CuiMonitor.sendCuiPing", e4);
                            }
                        }
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
        }
    }
}
