package com.google.android.gms.internal.ads;

import M1.r;
import P1.H;
import P1.u;
import Q2.m;
import W1.x;
import android.content.Context;
import android.view.View;
import io.flutter.Build;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import m2.C2399a;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.Yc  reason: case insensitive filesystem */
public final class C0863Yc implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12881a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f12882b;

    /* renamed from: c  reason: collision with root package name */
    public final C1636rD f12883c;

    public /* synthetic */ C0863Yc(Object obj, C1636rD rDVar, int i6) {
        this.f12881a = i6;
        this.f12882b = obj;
        this.f12883c = rDVar;
    }

    public C0841Vb a() {
        return new C0841Vb(24, new C1652rm(((C1294jf) this.f12882b).f14687b.b()), (C1838vw) ((C1417mD) this.f12883c).e());
    }

    /* JADX WARNING: type inference failed for: r2v16, types: [com.google.android.gms.internal.ads.mC, com.google.android.gms.internal.ads.wh] */
    /* JADX WARNING: type inference failed for: r2v21, types: [com.google.android.gms.internal.ads.dk, com.google.android.gms.internal.ads.E5, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v24, types: [com.google.android.gms.internal.ads.mC, com.google.android.gms.internal.ads.Xh] */
    /* JADX WARNING: type inference failed for: r3v26, types: [com.google.android.gms.internal.ads.um, Q2.m] */
    public final Object e() {
        View view;
        switch (this.f12881a) {
            case 0:
                return new C0856Xc((Context) ((C1505oD) this.f12882b).f15523a, (H) ((C1505oD) this.f12883c).f15523a);
            case 1:
                C0942bd bdVar = (C0942bd) this.f12883c;
                return new C1250id((Context) ((C1505oD) this.f12882b).f15523a, new C0841Vb(10, (C2399a) bdVar.f13505c.f15523a, (C0870Zc) bdVar.f13504b.e()));
            case 2:
                return new C0841Vb(13, ((C1549pD) this.f12882b).e(), ((C1549pD) this.f12883c).e());
            case 3:
                return new C0866Yf(((C0825Sg) this.f12882b).a(), ((Cif) this.f12883c).b());
            case 4:
                return ((C0986cd) this.f12882b).A(((C1680sD) this.f12883c).e());
            case 5:
                return new C1042dp(((C0897ad) this.f12882b).b(), (long) ((Integer) r.f3035d.f3038c.a(H7.ec)).intValue(), (ScheduledExecutorService) ((C1417mD) this.f12883c).e());
            case 6:
                return new C1042dp(new C1611qo(2, ((C1958yk) this.f12882b).f17874b.a()), (long) ((Integer) r.f3035d.f3038c.a(H7.jc)).intValue(), (ScheduledExecutorService) ((C1417mD) this.f12883c).e());
            case 7:
                return new C1042dp(((C0897ad) this.f12882b).d(), (long) ((Integer) r.f3035d.f3038c.a(H7.fc)).intValue(), (ScheduledExecutorService) ((C1417mD) this.f12883c).e());
            case 8:
                Boolean bool = (Boolean) r.f3035d.f3038c.a(H7.f10112s5);
                bool.booleanValue();
                boolean booleanValue = bool.booleanValue();
                C2005zn b6 = ((C1734tg) this.f12882b).b();
                Pn a6 = ((C1559pg) this.f12883c).a();
                if (true == booleanValue) {
                    return b6;
                }
                return a6;
            case 9:
                return new C0720Dg((C0767Ke) ((C1866wg) this.f12882b).f17385b.f13674v, (Executor) ((C1417mD) this.f12883c).e());
            case 10:
                String str = (String) ((C1417mD) this.f12883c).e();
                Tm tm = ((C1516oh) this.f12882b).f15694f;
                if (tm != null) {
                    return tm;
                }
                return new Tm(str);
            case 11:
                ((C1338kf) this.f12883c).b();
                Context context = ((C1516oh) this.f12882b).f15689a;
                I7.A(context);
                return context;
            case 12:
                return new Sh(((C1680sD) this.f12882b).e(), ((C0825Sg) this.f12883c).a());
            case 13:
                Set b7 = ((C1680sD) this.f12883c).e();
                C1473ni niVar = (C1473ni) this.f12882b;
                if (niVar.f15419p == null) {
                    niVar.f15419p = new C1416mC(b7);
                }
                C1867wh whVar = niVar.f15419p;
                I7.A(whVar);
                return whVar;
            case 14:
                C1700sq a7 = ((C0825Sg) this.f12882b).a();
                JSONObject jSONObject = (JSONObject) ((C1037dj) this.f12883c).f13911b.f12733s;
                I7.A(jSONObject);
                return new C1606qj(a7, jSONObject);
            case 15:
                return new C2000zi(new C1738tk(((C1168gj) this.f12882b).f14291b.a()), (Executor) ((C1417mD) this.f12883c).e());
            case 16:
                C0710Cd cd = C0724Ed.f9481a;
                I7.A(cd);
                return new Nj((u) ((C1636rD) this.f12882b).e(), (C2399a) ((C1417mD) this.f12883c).e(), cd);
            case 17:
                C0710Cd cd2 = C0724Ed.f9481a;
                I7.A(cd2);
                return new Kq(14, cd2, ((Uj) this.f12882b).e(), new C0841Vb(19, cd2, ((Uj) ((C0712Cf) this.f12883c).f9169b).e()), false);
            case 18:
                C1386lj ljVar = (C1386lj) ((Bo) this.f12882b).e();
                C1562pj a8 = ((C0712Cf) this.f12883c).a();
                ? e52 = new E5("com.google.android.gms.ads.internal.instream.client.IInstreamAd");
                synchronized (a8) {
                    view = a8.f15944o;
                }
                e52.f13912r = view;
                e52.f13913s = a8.i();
                e52.f13914t = ljVar;
                e52.f13915u = false;
                e52.f13916v = false;
                if (a8.m() != null) {
                    a8.m().q0(e52);
                }
                return e52;
            case 19:
                return new Kk(Kq.u(((C1294jf) this.f12882b).f14687b.b()), (Jk) ((C1417mD) this.f12883c).e());
            case 20:
                return new Qk((C1937y6) ((C1417mD) this.f12882b).e(), ((C1549pD) this.f12883c).e());
            case 21:
                return new C1257il((C1865wf) ((C1505oD) this.f12882b).f15523a, new C1528ot(19, (Object) (G9) ((C1426mf) this.f12883c).f15226b.f15523a));
            case Build.API_LEVELS.API_22 /*22*/:
                return new Dl(((C1338kf) this.f12882b).b(), ((C1338kf) this.f12883c).a());
            case Build.API_LEVELS.API_23 /*23*/:
                C0710Cd cd3 = C0724Ed.f9482b;
                I7.A(cd3);
                C0710Cd cd4 = C0724Ed.f9481a;
                I7.A(cd4);
                return new C0986cd(cd3, cd4, new Vl((Context) ((C1126fl) this.f12882b).f14185b.e(), cd4, 0), C1417mD.a((x) this.f12883c), 19);
            case 24:
                C0710Cd cd5 = C0724Ed.f9481a;
                I7.A(cd5);
                return new C0995cm(((C1593qD) this.f12882b).f14988a, cd5, new C1416mC(((C1735th) this.f12883c).f16760b.e()));
            case Build.API_LEVELS.API_25 /*25*/:
                C0710Cd cd6 = C0724Ed.f9481a;
                I7.A(cd6);
                return new Kq(16, cd6, ((C1294jf) this.f12882b).a(), C1417mD.a((x) this.f12883c), false);
            case Build.API_LEVELS.API_26 /*26*/:
                return a();
            case Build.API_LEVELS.API_27 /*27*/:
                return new C1696sm(((x) this.f12882b).b(), ((Cif) this.f12883c).a());
            case Build.API_LEVELS.API_28 /*28*/:
                return new m(((C0863Yc) this.f12882b).a(), ((Cif) this.f12883c).a());
            default:
                C0863Yc yc = (C0863Yc) this.f12883c;
                return new Qk((C1740tm) ((C1417mD) this.f12882b).e(), (C1784um) new m(((C0863Yc) yc.f12882b).a(), ((Cif) yc.f12883c).a()));
        }
    }
}
