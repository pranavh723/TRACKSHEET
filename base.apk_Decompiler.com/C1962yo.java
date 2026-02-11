package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import N2.c;
import P1.F;
import P1.G;
import P1.K;
import W5.b;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import o2.C2503b;

/* renamed from: com.google.android.gms.internal.ads.yo  reason: case insensitive filesystem */
public final class C1962yo implements C1655rp {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f17889a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f17890b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f17891c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f17892d;

    public C1962yo(C1907xd xdVar, ScheduledExecutorService scheduledExecutorService, C0710Cd cd) {
        this.f17889a = 4;
        this.f17890b = xdVar;
        this.f17892d = scheduledExecutorService;
        this.f17891c = cd;
    }

    public final int a() {
        switch (this.f17889a) {
            case 0:
                return 6;
            case 1:
                return 9;
            case 2:
                return 29;
            case 3:
                return 34;
            default:
                return 43;
        }
    }

    public final c e() {
        Integer num;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String n6;
        String str6 = null;
        Object obj = this.f17890b;
        Object obj2 = this.f17892d;
        Object obj3 = this.f17891c;
        switch (this.f17889a) {
            case 0:
                C1838vw vwVar = (C1838vw) obj3;
                c E02 = C7.E0((c) obj, new C0789Nf(8), vwVar);
                D7 d7 = H7.gc;
                r rVar = r.f3035d;
                if (((Integer) rVar.f3038c.a(d7)).intValue() > 0) {
                    E02 = C7.F0(E02, (long) ((Integer) rVar.f3038c.a(d7)).intValue(), TimeUnit.MILLISECONDS, (ScheduledExecutorService) obj2);
                }
                return C7.j0(E02, Throwable.class, new C0789Nf(9), vwVar);
            case 1:
                return ((C0710Cd) obj).b(new V4(11, this));
            case 2:
                Context context = (Context) obj2;
                String str7 = ((ApplicationInfo) obj).packageName;
                PackageInfo packageInfo = (PackageInfo) obj3;
                if (packageInfo == null) {
                    num = null;
                } else {
                    num = Integer.valueOf(packageInfo.versionCode);
                }
                if (packageInfo == null) {
                    str = null;
                } else {
                    str = packageInfo.versionName;
                }
                try {
                    G g6 = K.f4520l;
                    str2 = String.valueOf(C2503b.a(context).c(str7));
                } catch (PackageManager.NameNotFoundException unused) {
                    str2 = null;
                }
                if (Build.VERSION.SDK_INT >= 30) {
                    if (((Boolean) r.f3035d.f3038c.a(H7.uc)).booleanValue()) {
                        try {
                            InstallSourceInfo c2 = context.getPackageManager().getInstallSourceInfo(str7);
                            if (c2 != null) {
                                str5 = c2.getInstallingPackageName();
                                try {
                                    if (TextUtils.isEmpty(str5)) {
                                        F.m("No installing package name found");
                                        str5 = null;
                                    }
                                    n6 = c2.getInitiatingPackageName();
                                } catch (PackageManager.NameNotFoundException e4) {
                                    e = e4;
                                    m.f2706B.f2714g.h("PackageInfoSignalSource.getInstallSourceInfo", e);
                                    str3 = str6;
                                    str4 = str5;
                                    return C7.t0(new C1130fp(str7, num, str, str2, str4, str3));
                                }
                                try {
                                    if (TextUtils.isEmpty(n6)) {
                                        F.m("No initiating package name found");
                                        str3 = str6;
                                        str4 = str5;
                                        return C7.t0(new C1130fp(str7, num, str, str2, str4, str3));
                                    }
                                    str4 = str5;
                                    str3 = n6;
                                    return C7.t0(new C1130fp(str7, num, str, str2, str4, str3));
                                } catch (PackageManager.NameNotFoundException e6) {
                                    e = e6;
                                    str6 = n6;
                                    m.f2706B.f2714g.h("PackageInfoSignalSource.getInstallSourceInfo", e);
                                    str3 = str6;
                                    str4 = str5;
                                    return C7.t0(new C1130fp(str7, num, str, str2, str4, str3));
                                }
                            }
                        } catch (PackageManager.NameNotFoundException e7) {
                            e = e7;
                            str5 = null;
                            m.f2706B.f2714g.h("PackageInfoSignalSource.getInstallSourceInfo", e);
                            str3 = str6;
                            str4 = str5;
                            return C7.t0(new C1130fp(str7, num, str, str2, str4, str3));
                        }
                    }
                }
                str4 = null;
                str3 = null;
                return C7.t0(new C1130fp(str7, num, str, str2, str4, str3));
            case 3:
                return ((C0710Cd) obj3).b(new V4(24, this));
            default:
                D7 d72 = H7.f9950T2;
                r rVar2 = r.f3035d;
                if (((Boolean) rVar2.f3038c.a(d72)).booleanValue()) {
                    if (((Boolean) rVar2.f3038c.a(H7.f9981Y2)).booleanValue()) {
                        C0710Cd cd = (C0710Cd) obj3;
                        c E03 = C7.E0(I7.f(b.p((Object) null)), new C0789Nf(12), cd);
                        if (((Boolean) Z7.f13045a.p()).booleanValue()) {
                            E03 = C7.F0(E03, ((Long) Z7.f13046b.p()).longValue(), TimeUnit.MILLISECONDS, (ScheduledExecutorService) obj2);
                        }
                        return C7.a0(E03, Exception.class, new C1379lc(5, this), cd);
                    }
                }
                return C7.t0(new Io((String) null, -1, 3));
        }
    }

    public /* synthetic */ C1962yo(Object obj, Object obj2, Object obj3, int i6) {
        this.f17889a = i6;
        this.f17890b = obj;
        this.f17891c = obj2;
        this.f17892d = obj3;
    }
}
