package com.google.android.gms.internal.ads;

import M1.r;
import N2.c;
import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.internal.ads.qo  reason: case insensitive filesystem */
public final class C1611qo implements C1655rp {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f16154a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f16155b;

    public /* synthetic */ C1611qo(int i6, Object obj) {
        this.f16154a = i6;
        this.f16155b = obj;
    }

    public final int a() {
        switch (this.f16154a) {
            case 0:
                return 2;
            case 1:
                return 8;
            case 2:
                return 58;
            case 3:
                return 15;
            case 4:
                return 25;
            case 5:
                return 30;
            default:
                return 49;
        }
    }

    public final c e() {
        boolean z3;
        switch (this.f16154a) {
            case 0:
                if (D.c.a((Context) this.f16155b, "com.google.android.gms.permission.AD_ID") == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                return C7.t0(new C1654ro(0, z3));
            case 1:
                ArrayList arrayList = new ArrayList();
                for (String add : (Set) this.f16155b) {
                    arrayList.add(add);
                }
                return C7.t0(new Ao(0, arrayList));
            case 2:
                return C7.t0(new C1654ro(1, ((Dq) this.f16155b).f9385p));
            case 3:
                Sp sp = (Sp) this.f16155b;
                if (sp == null) {
                    return C7.t0(new C1918xo((String) null, 2));
                }
                String str = sp.f11899a;
                if (m2.c.a(str)) {
                    return C7.t0(new C1918xo((String) null, 2));
                }
                return C7.t0(new C1918xo(str, 2));
            case 4:
                return C7.t0(new C0998cp(0, (C1656rq) this.f16155b));
            case 5:
                return C7.t0(new Co(2, (Bundle) this.f16155b));
            default:
                return C7.C0(C7.F0(C7.t0(new Bundle()), ((Long) r.f3035d.f3038c.a(H7.f10035g4)).longValue(), TimeUnit.MILLISECONDS, (ScheduledExecutorService) this.f16155b), new C1537p1(13), C0724Ed.f9481a);
        }
    }
}
