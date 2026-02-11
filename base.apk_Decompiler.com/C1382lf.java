package com.google.android.gms.internal.ads;

import L1.m;
import M1.C0153n;
import Q1.a;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import java.util.concurrent.ScheduledExecutorService;
import o2.C2503b;

/* renamed from: com.google.android.gms.internal.ads.lf  reason: case insensitive filesystem */
public final class C1382lf implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15067a;

    /* renamed from: b  reason: collision with root package name */
    public final C1338kf f15068b;

    /* renamed from: c  reason: collision with root package name */
    public final C1417mD f15069c;

    public /* synthetic */ C1382lf(C1338kf kfVar, C1417mD mDVar, int i6) {
        this.f15067a = i6;
        this.f15068b = kfVar;
        this.f15069c = mDVar;
    }

    public C0153n a() {
        Context b6 = this.f15068b.b();
        C1789ur urVar = (C1789ur) this.f15069c.e();
        m mVar = m.f2706B;
        C1904xa H3 = mVar.f2723q.H(b6, a.b(), urVar);
        C1509oa oaVar = C1860wa.f17355b;
        H3.getClass();
        return new C0153n(b6, mVar.f2723q.H(b6, a.b(), urVar).a("google.afma.sdkConstants.getSdkConstants", oaVar, oaVar), a.b());
    }

    public C1786uo b() {
        return new C1786uo(4, this.f15068b.b(), (Intent) this.f15069c.e());
    }

    public final Object e() {
        switch (this.f15067a) {
            case 0:
                try {
                    return C2503b.a(this.f15068b.b()).d(0, ((ApplicationInfo) this.f15069c.e()).packageName);
                } catch (PackageManager.NameNotFoundException unused) {
                    return null;
                }
            case 1:
                return a();
            case 2:
                return new C1165gg(this.f15068b.b(), (J5) this.f15069c.e());
            case 3:
                return new Ml(this.f15068b.b(), (Yk) this.f15069c.e());
            case 4:
                return new C0951bm(this.f15068b.b(), (C1118fd) this.f15069c.e());
            case 5:
                return b();
            case 6:
                C0710Cd cd = C0724Ed.f9481a;
                I7.A(cd);
                return new C1962yo((C1118fd) this.f15069c.e(), cd, this.f15068b.b(), 3);
            case 7:
                this.f15068b.b();
                return new C1611qo(6, (ScheduledExecutorService) this.f15069c.e());
            case 8:
                return new C1526or(this.f15068b.b(), (C1745tr) this.f15069c.e());
            default:
                return new Xr(this.f15068b.b(), (Yk) this.f15069c.e());
        }
    }

    public /* synthetic */ C1382lf(C1417mD mDVar, C1338kf kfVar, int i6) {
        this.f15067a = i6;
        this.f15069c = mDVar;
        this.f15068b = kfVar;
    }
}
