package com.google.android.gms.internal.ads;

import L1.m;
import P1.u;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import io.flutter.Build;
import m2.C2399a;

/* renamed from: com.google.android.gms.internal.ads.jf  reason: case insensitive filesystem */
public final class C1294jf implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f14686a;

    /* renamed from: b  reason: collision with root package name */
    public final C1338kf f14687b;

    public /* synthetic */ C1294jf(C1338kf kfVar, int i6) {
        this.f14686a = i6;
        this.f14687b = kfVar;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [com.google.android.gms.internal.ads.Yl, com.google.android.gms.internal.ads.am] */
    public C0906am a() {
        Context b6 = this.f14687b.b();
        ? yl = new Yl();
        yl.f13298y = 1;
        yl.f12937w = new C1629r6(b6, m.f2706B.f2725s.f(), (Yl) yl, (Yl) yl);
        return yl;
    }

    public Eo b() {
        C0710Cd cd = C0724Ed.f9481a;
        I7.A(cd);
        return new Eo(cd, this.f14687b.b(), 1);
    }

    /* JADX WARNING: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x001c A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String c() {
        /*
            r2 = this;
            com.google.android.gms.internal.ads.kf r0 = r2.f14687b
            android.content.Context r0 = r0.b()
            com.google.android.gms.internal.ads.Kq r0 = com.google.android.gms.internal.ads.Kq.u(r0)
            r1 = 0
            java.lang.Object r0 = r0.f10599t
            M1.Z r0 = (M1.Z) r0
            if (r0 == 0) goto L_0x0016
            M1.L0 r0 = r0.getLiteSdkVersion()     // Catch:{ RemoteException -> 0x0016 }
            goto L_0x0017
        L_0x0016:
            r0 = r1
        L_0x0017:
            if (r0 == 0) goto L_0x001c
            java.lang.String r0 = r0.f2905t
            return r0
        L_0x001c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1294jf.c():java.lang.String");
    }

    public Eo d() {
        C0710Cd cd = C0724Ed.f9481a;
        I7.A(cd);
        return new Eo(cd, this.f14687b.b(), 9);
    }

    public final Object e() {
        switch (this.f14686a) {
            case 0:
                ApplicationInfo applicationInfo = this.f14687b.b().getApplicationInfo();
                I7.A(applicationInfo);
                return applicationInfo;
            case 1:
                return c();
            case 2:
                C0986cd w6 = C0986cd.w(this.f14687b.b());
                return new C0841Vb(10, (C2399a) w6.f13671s, (C0870Zc) ((C1417mD) w6.f13673u).e());
            case 3:
                return new Ks(this.f14687b.b(), m.f2706B.f2725s.f());
            case 4:
                return new u(this.f14687b.b());
            case 5:
                return Kq.u(this.f14687b.b());
            case 6:
                return new C0817Rf(this.f14687b.b());
            case 7:
                return new C1783ul(this.f14687b.b());
            case 8:
                return new Kl(this.f14687b.b());
            case 9:
                String packageName = this.f14687b.b().getPackageName();
                I7.A(packageName);
                return packageName;
            case 10:
                Context b6 = this.f14687b.b();
                C0710Cd cd = C0724Ed.f9481a;
                I7.A(cd);
                return new Vl(b6, cd, 1);
            case 11:
                return a();
            case 12:
                return new C1652rm(this.f14687b.b());
            case 13:
                Context b7 = this.f14687b.b();
                C0710Cd cd2 = C0724Ed.f9481a;
                I7.A(cd2);
                return new C2004zm(b7, cd2);
            case 14:
                return new Nm(this.f14687b.b());
            case 15:
                return new B7(this.f14687b.b(), false);
            case 16:
                return new C1611qo(0, this.f14687b.b());
            case 17:
                C0710Cd cd3 = C0724Ed.f9481a;
                I7.A(cd3);
                return new Eo(cd3, this.f14687b.b(), 0);
            case 18:
                return b();
            case 19:
                C0710Cd cd4 = C0724Ed.f9481a;
                I7.A(cd4);
                return new Eo(cd4, this.f14687b.b(), 2);
            case 20:
                Context b8 = this.f14687b.b();
                C0710Cd cd5 = C0724Ed.f9481a;
                I7.A(cd5);
                return new Eo(b8, cd5, 3);
            case 21:
                C0710Cd cd6 = C0724Ed.f9481a;
                I7.A(cd6);
                return new Eo(cd6, this.f14687b.b(), 4);
            case Build.API_LEVELS.API_22 /*22*/:
                C0710Cd cd7 = C0724Ed.f9481a;
                I7.A(cd7);
                return new Eo(cd7, this.f14687b.b(), 5);
            case Build.API_LEVELS.API_23 /*23*/:
                C0710Cd cd8 = C0724Ed.f9481a;
                I7.A(cd8);
                return new Eo(cd8, this.f14687b.b(), 6);
            case 24:
                Context b9 = this.f14687b.b();
                C0710Cd cd9 = C0724Ed.f9481a;
                I7.A(cd9);
                return new Eo(b9, cd9, 7);
            case Build.API_LEVELS.API_25 /*25*/:
                C0710Cd cd10 = C0724Ed.f9481a;
                I7.A(cd10);
                return new Eo(cd10, this.f14687b.b(), 8);
            case Build.API_LEVELS.API_26 /*26*/:
                return d();
            case Build.API_LEVELS.API_27 /*27*/:
                C0710Cd cd11 = C0724Ed.f9481a;
                I7.A(cd11);
                this.f14687b.b();
                return new To(cd11, 3);
            default:
                return new Dp(this.f14687b.b());
        }
    }
}
