package com.google.android.gms.internal.ads;

import B2.C;
import L1.a;
import L1.m;
import M1.r;
import N2.c;
import android.content.Context;
import android.webkit.CookieManager;
import io.flutter.Build;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import m2.C2399a;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.kg  reason: case insensitive filesystem */
public final class C1339kg implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f14831a;

    /* renamed from: b  reason: collision with root package name */
    public final C1417mD f14832b;

    /* renamed from: c  reason: collision with root package name */
    public final C1417mD f14833c;

    public /* synthetic */ C1339kg(C1417mD mDVar, C1417mD mDVar2, int i6) {
        this.f14831a = i6;
        this.f14832b = mDVar;
        this.f14833c = mDVar2;
    }

    public Wh a() {
        return new Wh((ScheduledExecutorService) this.f14832b.e(), (C2399a) this.f14833c.e());
    }

    public Ln b() {
        return new Ln((Vn) this.f14832b.e(), (Kk) this.f14833c.e());
    }

    public final Object e() {
        C0710Cd cd;
        Set set;
        Set set2;
        Set set3;
        Set set4;
        switch (this.f14831a) {
            case 0:
                J5 j5 = (J5) this.f14832b.e();
                C0700Ba ba = (C0700Ba) this.f14833c.e();
                D7 d7 = H7.f10151y5;
                r rVar = r.f3035d;
                if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
                    cd = C0724Ed.f9483c;
                } else {
                    if (((Boolean) rVar.f3038c.a(H7.f10146x5)).booleanValue()) {
                        cd = C0724Ed.f9481a;
                    } else {
                        cd = C0724Ed.f9486f;
                    }
                }
                I7.A(cd);
                return new C1121fg(j5.f10395c, ba, cd);
            case 1:
                C1295jg jgVar = (C1295jg) this.f14832b.e();
                C0710Cd cd2 = C0724Ed.f9481a;
                I7.A(cd2);
                if (((JSONObject) this.f14833c.e()) == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    set = Collections.singleton(new C2000zi(jgVar, cd2));
                }
                I7.A(set);
                return set;
            case 2:
                C1295jg jgVar2 = (C1295jg) this.f14832b.e();
                C0710Cd cd3 = C0724Ed.f9481a;
                I7.A(cd3);
                if (((JSONObject) this.f14833c.e()) == null) {
                    set2 = Collections.EMPTY_SET;
                } else {
                    set2 = Collections.singleton(new C2000zi(jgVar2, cd3));
                }
                I7.A(set2);
                return set2;
            case 3:
                C1295jg jgVar3 = (C1295jg) this.f14832b.e();
                C0710Cd cd4 = C0724Ed.f9481a;
                I7.A(cd4);
                if (((JSONObject) this.f14833c.e()) == null) {
                    set3 = Collections.EMPTY_SET;
                } else {
                    set3 = Collections.singleton(new C2000zi(jgVar3, cd4));
                }
                I7.A(set3);
                return set3;
            case 4:
                C1295jg jgVar4 = (C1295jg) this.f14832b.e();
                C0710Cd cd5 = C0724Ed.f9481a;
                I7.A(cd5);
                if (((JSONObject) this.f14833c.e()) == null) {
                    set4 = Collections.EMPTY_SET;
                } else {
                    set4 = Collections.singleton(new C2000zi(jgVar4, cd5));
                }
                I7.A(set4);
                return set4;
            case 5:
                return a();
            case 6:
                return new C0853Wg((C2399a) this.f14832b.e(), (C1775ud) this.f14833c.e());
            case 7:
                return new a((Context) this.f14832b.e(), (C0849Wc) this.f14833c.e());
            case 8:
                return new C2000zi((Zh) this.f14832b.e(), (Executor) this.f14833c.e());
            case 9:
                return new C2000zi((Zh) this.f14832b.e(), (Executor) this.f14833c.e());
            case 10:
                return new C2000zi((Zh) this.f14832b.e(), (Executor) this.f14833c.e());
            case 11:
                return new C2000zi((Zh) this.f14832b.e(), (Executor) this.f14833c.e());
            case 12:
                return new C2000zi((Zh) this.f14832b.e(), (Executor) this.f14833c.e());
            case 13:
                return new C2000zi((Zh) this.f14832b.e(), (Executor) this.f14833c.e());
            case 14:
                return new C2000zi((Zh) this.f14832b.e(), (Executor) this.f14833c.e());
            case 15:
                return new C2000zi((Zh) this.f14832b.e(), (Executor) this.f14833c.e());
            case 16:
                return new Pi((Rh) this.f14832b.e(), (C1868wi) this.f14833c.e());
            case 17:
                return new C1039dl((String) this.f14832b.e(), (C0950bl) this.f14833c.e());
            case 18:
                return new C2003zl((C1651rl) this.f14832b.e(), (Jk) this.f14833c.e());
            case 19:
                C1438mr mrVar = (C1438mr) this.f14832b.e();
                Context context = (Context) this.f14833c.e();
                m.f2706B.f2712e.getClass();
                CookieManager o6 = C.o();
                C1350kr krVar = C1350kr.WEBVIEW_COOKIE;
                V4 v42 = new V4(4, o6);
                C0710Cd cd6 = mrVar.f15307a;
                C1662rw rwVar = C1438mr.f15306d;
                List list = Collections.EMPTY_LIST;
                c b6 = cd6.b(v42);
                TimeUnit timeUnit = TimeUnit.SECONDS;
                C1498o6 o6Var = new C1498o6(mrVar, krVar, (String) null, rwVar, list, C7.F0(b6, 1, TimeUnit.SECONDS, mrVar.f15308b));
                Ev j02 = C7.j0((c) o6Var.f15510v, Exception.class, new C0789Nf(14), ((C1438mr) o6Var.f15511w).f15307a);
                return new C1498o6((C1438mr) o6Var.f15511w, o6Var.f15508t, (String) o6Var.f15506r, (c) o6Var.f15507s, (List) o6Var.f15509u, j02).a();
            case 20:
                return b();
            case 21:
                C0710Cd cd7 = C0724Ed.f9481a;
                I7.A(cd7);
                return new C1962yo((c) this.f14832b.e(), cd7, (ScheduledExecutorService) this.f14833c.e(), 0);
            case Build.API_LEVELS.API_22 /*22*/:
                C0710Cd cd8 = C0724Ed.f9481a;
                I7.A(cd8);
                I7.A(cd8);
                return new Ro(new To(cd8, 2), ((Long) C0929b8.f13416f.p()).longValue(), (C2399a) this.f14832b.e(), cd8, (Yk) this.f14833c.e());
            case Build.API_LEVELS.API_23 /*23*/:
                return new C1656rq((C2399a) this.f14832b.e(), (Yk) this.f14833c.e());
            case 24:
                return new C1042dp((Ro) this.f14832b.e(), (long) ((Integer) r.f3035d.f3038c.a(H7.Xb)).intValue(), (ScheduledExecutorService) this.f14833c.e());
            case Build.API_LEVELS.API_25 /*25*/:
                return new C1042dp((Ro) this.f14832b.e(), (long) ((Integer) r.f3035d.f3038c.a(H7.Lb)).intValue(), (ScheduledExecutorService) this.f14833c.e());
            default:
                return new C1261ip((String) this.f14832b.e(), ((Integer) this.f14833c.e()).intValue());
        }
    }
}
