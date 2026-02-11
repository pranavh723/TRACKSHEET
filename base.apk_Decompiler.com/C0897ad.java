package com.google.android.gms.internal.ads;

import L1.m;
import M1.C0153n;
import M1.r;
import P1.H;
import P1.K;
import Q1.a;
import W1.A;
import W1.x;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.widget.FrameLayout;
import com.google.android.gms.internal.measurement.L1;
import io.flutter.Build;
import java.lang.ref.WeakReference;
import java.math.BigInteger;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import m2.C2399a;
import org.json.JSONObject;
import s2.e;

/* renamed from: com.google.android.gms.internal.ads.ad  reason: case insensitive filesystem */
public final class C0897ad implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13246a;

    /* renamed from: b  reason: collision with root package name */
    public final C1636rD f13247b;

    /* renamed from: c  reason: collision with root package name */
    public final C1636rD f13248c;

    /* renamed from: d  reason: collision with root package name */
    public final C1636rD f13249d;

    public /* synthetic */ C0897ad(C1636rD rDVar, C1636rD rDVar2, C1636rD rDVar3, int i6) {
        this.f13246a = i6;
        this.f13247b = rDVar;
        this.f13248c = rDVar2;
        this.f13249d = rDVar3;
    }

    public C0153n a() {
        C0710Cd cd = C0724Ed.f9481a;
        I7.A(cd);
        C0710Cd cd2 = C0724Ed.f9482b;
        I7.A(cd2);
        Context b6 = ((C1294jf) this.f13248c).f14687b.b();
        I7.A(cd);
        return new C0153n((ScheduledExecutorService) ((C1417mD) this.f13247b).e(), cd, cd2, new Vl(b6, cd, 1), C1417mD.a((x) this.f13249d), 11);
    }

    public C1698so b() {
        C0710Cd cd = C0724Ed.f9481a;
        I7.A(cd);
        return new C1698so(cd, (Object) ((C1338kf) this.f13247b).b(), (Object) ((C1604qh) this.f13248c).a(), (Object) (FrameLayout) ((C1747tt) ((C0712Cf) this.f13249d).f9169b).f16815s, 0);
    }

    public C1698so c() {
        C0710Cd cd = C0724Ed.f9481a;
        I7.A(cd);
        return new C1698so(cd, (Object) (Mk) ((C1417mD) this.f13247b).e(), (Object) ((C1604qh) this.f13248c).a(), (Object) (String) this.f13249d.e(), 3);
    }

    public C1698so d() {
        C0710Cd cd = C0724Ed.f9481a;
        I7.A(cd);
        return new C1698so((Object) cd, (Object) (FrameLayout) ((C1747tt) ((C0712Cf) this.f13247b).f9169b).f16815s, (Object) (Context) ((C1417mD) this.f13248c).e(), (Object) ((C1680sD) this.f13249d).e(), 4);
    }

    /* JADX WARNING: type inference failed for: r1v23, types: [com.google.android.gms.internal.ads.mC, com.google.android.gms.internal.ads.zh] */
    /* JADX WARNING: type inference failed for: r9v0, types: [java.lang.Object, J2.d] */
    public final Object e() {
        String bigInteger;
        Set set;
        switch (this.f13246a) {
            case 0:
                C2399a aVar = (C2399a) ((C1505oD) this.f13247b).f15523a;
                C1118fd fdVar = (C1118fd) ((C1505oD) this.f13249d).f15523a;
                return new C0870Zc((H) ((C1505oD) this.f13248c).f15523a);
            case 1:
                String str = (String) ((C1461nD) this.f13249d).e();
                boolean equals = "native".equals(str);
                K k5 = m.f2706B.f2710c;
                return new J5(UUID.randomUUID().toString(), ((C1338kf) this.f13247b).a(), str, (JSONObject) ((C1417mD) this.f13248c).e(), equals);
            case 2:
                C0986cd cdVar = ((C1866wg) this.f13247b).f17385b;
                C1700sq a6 = ((C0825Sg) this.f13249d).a();
                return new C0699Ag((C0767Ke) cdVar.f13674v, (Yk) ((C1417mD) this.f13248c).e(), a6);
            case 3:
                return new C0741Gg(((C0825Sg) this.f13247b).a(), (Ch) ((C1417mD) this.f13248c).e(), (Ph) ((C1417mD) this.f13249d).e());
            case 4:
                C2399a aVar2 = (C2399a) ((C1417mD) this.f13247b).e();
                C1995zd b6 = ((Cif) this.f13248c).b();
                String str2 = ((C1604qh) this.f13249d).a().f9376f;
                Xi xi = b6.f18015c;
                synchronized (xi) {
                    bigInteger = ((BigInteger) xi.f12733s).toString();
                    xi.f12733s = ((BigInteger) xi.f12733s).add(BigInteger.ONE);
                    xi.f12734t = bigInteger;
                }
                return new C1775ud(aVar2, b6, bigInteger, str2);
            case 5:
                return new C1166gh((Context) ((C1417mD) this.f13247b).e(), ((C1338kf) this.f13248c).a(), ((C1604qh) this.f13249d).a(), 0);
            case 6:
                Context context = (Context) ((C1417mD) this.f13247b).e();
                a a7 = ((C1338kf) this.f13248c).a();
                C1700sq a8 = ((C0825Sg) this.f13249d).a();
                String str3 = null;
                C0842Vc vc = a8.f16572A;
                if (vc == null) {
                    return null;
                }
                C1876wq wqVar = a8.f16628s;
                if (wqVar != null) {
                    str3 = wqVar.f17435b;
                }
                return new C0835Uc(context, a7, vc, str3);
            case 7:
                ? mCVar = new C1416mC(((C1735th) this.f13247b).f16760b.e());
                Set b7 = ((C1680sD) this.f13248c).e();
                C0710Cd cd = C0724Ed.f9481a;
                I7.A(cd);
                return new Ah(mCVar, b7, cd, (ScheduledExecutorService) ((C1417mD) this.f13249d).e());
            case 8:
                return new Ai((Context) ((C1417mD) this.f13247b).e(), ((C1680sD) this.f13248c).e(), ((C0825Sg) this.f13249d).a());
            case 9:
                C1562pj a9 = ((C0712Cf) this.f13247b).a();
                C1606qj qjVar = (C1606qj) ((Oi) this.f13248c).f11235b.e();
                I7.A(qjVar);
                C0710Cd cd2 = C0724Ed.f9481a;
                I7.A(cd2);
                return new Jj(a9, qjVar, (Executor) ((C1417mD) this.f13249d).e(), cd2);
            case 10:
                int i6 = ((C1604qh) this.f13249d).a().f9384o.f1671s;
                if (i6 == 0) {
                    throw null;
                } else if (i6 - 1 != 0) {
                    return ((C1559pg) this.f13248c).a();
                } else {
                    return ((C1559pg) this.f13247b).a();
                }
            case 11:
                String str4 = ((C1423mc) ((Gp) this.f13247b).f9792b.f2547t).f15212y;
                I7.A(str4);
                Context b8 = ((C1338kf) this.f13248c).b();
                C0710Cd cd3 = C0724Ed.f9481a;
                I7.A(cd3);
                Map a10 = ((C1549pD) this.f13249d).e();
                if (((Boolean) r.f3035d.f3038c.a(H7.f9946S4)).booleanValue()) {
                    C1937y6 y6Var = new C1937y6(new L1(b8, 9));
                    synchronized (y6Var) {
                        if (y6Var.f17710c) {
                            try {
                                C1806v7 v7Var = y6Var.f17709b;
                                v7Var.d();
                                C1850w7.D((C1850w7) v7Var.f17338s, str4);
                            } catch (NullPointerException e4) {
                                m.f2706B.f2714g.h("AdMobClearcutLogger.modify", e4);
                            }
                        }
                    }
                    set = Collections.singleton(new C2000zi(new Qk(y6Var, a10), cd3));
                } else {
                    set = Collections.EMPTY_SET;
                }
                I7.A(set);
                return set;
            case 12:
                return new C0905al((Wk) ((C1417mD) this.f13247b).e(), ((C1680sD) this.f13248c).e(), (C2399a) ((C1417mD) this.f13249d).e());
            case 13:
                C0710Cd cd4 = C0724Ed.f9481a;
                I7.A(cd4);
                A a11 = (A) this.f13248c;
                e eVar = new e((Context) a11.f6223b.e(), (a) ((C1338kf) a11.f6224c).e());
                ? obj = new Object();
                obj.f2505r = (String) C1554pb.f15805n.p();
                return new C0950bl(cd4, (Q1.m) this.f13247b.e(), eVar, obj, ((C1338kf) this.f13249d).b());
            case 14:
                Context b9 = ((C1338kf) this.f13247b).b();
                WeakReference weakReference = ((C1338kf) this.f13248c).f14830b.f14416d;
                I7.A(weakReference);
                C0710Cd cd5 = C0724Ed.f9481a;
                I7.A(cd5);
                return new Jl(b9, weakReference, (Dl) ((C1417mD) this.f13249d).e(), cd5);
            case 15:
                return a();
            case 16:
                return b();
            case 17:
                return c();
            case 18:
                C0710Cd cd6 = C0724Ed.f9481a;
                I7.A(cd6);
                I7.A(cd6);
                return new Ro(new Eo(cd6, ((C1294jf) this.f13247b).f14687b.b(), 2), ((Long) C0929b8.f13413c.p()).longValue(), (C2399a) ((C1417mD) this.f13248c).e(), cd6, (Yk) ((C1417mD) this.f13249d).e());
            case 19:
                Context b10 = ((C1294jf) this.f13247b).f14687b.b();
                C0710Cd cd7 = C0724Ed.f9481a;
                I7.A(cd7);
                I7.A(cd7);
                return new Ro(new Eo(b10, cd7, 7), 2147483647L, (C2399a) ((C1417mD) this.f13248c).e(), cd7, (Yk) ((C1417mD) this.f13249d).e());
            case 20:
                C0710Cd cd8 = C0724Ed.f9481a;
                I7.A(cd8);
                I7.A(cd8);
                return new Ro(new Eo(cd8, ((C1294jf) this.f13247b).f14687b.b(), 8), ((Long) C0929b8.f13414d.p()).longValue(), (C2399a) ((C1417mD) this.f13248c).e(), cd8, (Yk) ((C1417mD) this.f13249d).e());
            case 21:
                C0710Cd cd9 = C0724Ed.f9481a;
                I7.A(cd9);
                return new Ro(((C1126fl) this.f13247b).a(), ((Long) C0929b8.f13411a.p()).longValue(), (C2399a) ((C1417mD) this.f13248c).e(), cd9, (Yk) ((C1417mD) this.f13249d).e());
            case Build.API_LEVELS.API_22 /*22*/:
                C0710Cd cd10 = C0724Ed.f9481a;
                I7.A(cd10);
                return new Ro(((C1080ej) this.f13247b).a(), 2147483647L, (C2399a) ((C1417mD) this.f13248c).e(), cd10, (Yk) ((C1417mD) this.f13249d).e());
            case Build.API_LEVELS.API_23 /*23*/:
                C0710Cd cd11 = C0724Ed.f9481a;
                I7.A(cd11);
                return new Ro(((C1294jf) this.f13247b).b(), ((Long) C0929b8.f13412b.p()).longValue(), (C2399a) ((C1417mD) this.f13248c).e(), cd11, (Yk) ((C1417mD) this.f13249d).e());
            case 24:
                C0710Cd cd12 = C0724Ed.f9481a;
                I7.A(cd12);
                return new Ro(((C1382lf) this.f13247b).b(), ((Long) C0929b8.f13415e.p()).longValue(), (C2399a) ((C1417mD) this.f13248c).e(), cd12, (Yk) ((C1417mD) this.f13249d).e());
            case Build.API_LEVELS.API_25 /*25*/:
                C0710Cd cd13 = C0724Ed.f9481a;
                I7.A(cd13);
                return new Ro(((C1524op) this.f13247b).a(), ((Long) C0929b8.f13417g.p()).longValue(), (C2399a) ((C1417mD) this.f13248c).e(), cd13, (Yk) ((C1417mD) this.f13249d).e());
            case Build.API_LEVELS.API_26 /*26*/:
                C0710Cd cd14 = C0724Ed.f9481a;
                I7.A(cd14);
                return new Ro(((C1294jf) this.f13247b).d(), ((Long) C0929b8.f13418h.p()).longValue(), (C2399a) ((C1417mD) this.f13248c).e(), cd14, (Yk) ((C1417mD) this.f13249d).e());
            case Build.API_LEVELS.API_27 /*27*/:
                return d();
            case Build.API_LEVELS.API_28 /*28*/:
                C0710Cd cd15 = C0724Ed.f9481a;
                I7.A(cd15);
                return new C1698so((Object) cd15, (Object) ((C1604qh) this.f13247b).a(), (Object) (PackageInfo) ((C1417mD) this.f13248c).e(), (Object) ((Cif) this.f13249d).a(), 5);
            default:
                return f();
        }
    }

    public C1698so f() {
        Context b6 = ((C1338kf) this.f13247b).b();
        C0710Cd cd = C0724Ed.f9481a;
        I7.A(cd);
        return new C1698so(b6, cd, ((C1604qh) this.f13248c).a(), ((C1338kf) this.f13249d).a());
    }
}
