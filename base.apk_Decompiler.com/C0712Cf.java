package com.google.android.gms.internal.ads;

import A.j;
import M1.r;
import Q2.m;
import android.widget.FrameLayout;
import io.flutter.Build;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import m2.C2399a;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.Cf  reason: case insensitive filesystem */
public final class C0712Cf implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9168a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f9169b;

    public /* synthetic */ C0712Cf(int i6, Object obj) {
        this.f9168a = i6;
        this.f9169b = obj;
    }

    public static j b() {
        return new j(new C1509oa(18), new C1509oa(17), 10, false);
    }

    public C1562pj a() {
        C1562pj pjVar = (C1562pj) ((C1747tt) this.f9169b).f16815s;
        I7.A(pjVar);
        return pjVar;
    }

    /* JADX WARNING: type inference failed for: r0v50, types: [java.lang.Object, com.google.android.gms.internal.ads.nj] */
    /* JADX WARNING: type inference failed for: r3v9, types: [com.google.android.gms.internal.ads.um, Q2.m] */
    public final Object e() {
        Object obj;
        Set set;
        Set set2;
        Object obj2 = this.f9169b;
        switch (this.f9168a) {
            case 0:
                return b();
            case 1:
                return new C0796Of(0, new B7(((C1294jf) obj2).f14687b.b(), false));
            case 2:
                C0986cd w6 = C0986cd.w(((C1294jf) obj2).f14687b.b());
                return new C0803Pf(1, new C0841Vb(10, (C2399a) w6.f13671s, (C0870Zc) ((C1417mD) w6.f13673u).e()));
            case 3:
                return (FrameLayout) ((C1747tt) obj2).f16815s;
            case 4:
                return ((C1734tg) obj2).a();
            case 5:
                C0897ad adVar = (C0897ad) obj2;
                C0986cd cdVar = ((C1866wg) adVar.f13247b).f17385b;
                C1700sq a6 = ((C0825Sg) adVar.f13249d).a();
                return new C2000zi(new C0699Ag((C0767Ke) cdVar.f13674v, (Yk) ((C1417mD) adVar.f13248c).e(), a6), C0724Ed.f9481a);
            case 6:
                C0863Yc yc = (C0863Yc) obj2;
                C0720Dg dg = new C0720Dg((C0767Ke) ((C1866wg) yc.f12882b).f17385b.f13674v, (Executor) ((C1417mD) yc.f12883c).e());
                if (((Boolean) r.f3035d.f3038c.a(H7.mc)).booleanValue()) {
                    C2000zi ziVar = new C2000zi(dg, C0724Ed.f9481a);
                    int i6 = Pu.f11444t;
                    obj = new C1530ov(ziVar);
                } else {
                    int i7 = Pu.f11444t;
                    obj = C1224hv.f14462A;
                }
                I7.A(obj);
                return obj;
            case 7:
                return new C2000zi(new C1822vg(0, (Wh) ((C0755Ig) obj2).f10288b.f12733s), C0724Ed.f9487g);
            case 8:
                return ((Sk) obj2).a();
            case 9:
                C1998zg zgVar = (C1998zg) obj2;
                return new C0762Jg(new C1031dd(zgVar.f18049b.b(), zgVar.f18050c.a().f9376f));
            case 10:
                return new C0783Mg(((C1549pD) obj2).e());
            case 11:
                return ((C1339kg) obj2).a();
            case 12:
                C1737tj tjVar = (C1737tj) ((Yi) obj2).f12926b.f12733s;
                I7.A(tjVar);
                if (tjVar.f16765d != null) {
                    set = Collections.singleton("banner");
                } else {
                    set = Collections.EMPTY_SET;
                }
                I7.A(set);
                return set;
            case 13:
                C1606qj qjVar = (C1606qj) ((Oi) obj2).f11235b.e();
                I7.A(qjVar);
                JSONObject jSONObject = qjVar.f16133b;
                if (jSONObject != null) {
                    return jSONObject;
                }
                try {
                    return new JSONObject(qjVar.f16273a.f16642z);
                } catch (JSONException unused) {
                    return null;
                }
            case 14:
                C1124fj fjVar = new C1124fj(((C1168gj) obj2).f14291b.a());
                ? obj3 = new Object();
                obj3.f15420a = fjVar;
                return obj3;
            case 15:
                C1562pj pjVar = (C1562pj) ((C1747tt) obj2).f16815s;
                I7.A(pjVar);
                return pjVar;
            case 16:
                C0710Cd cd = C0724Ed.f9481a;
                I7.A(cd);
                return new C0841Vb(19, cd, ((Uj) obj2).e());
            case 17:
                return new C0831Tf(1, (C0767Ke) ((C1461nD) obj2).e());
            case 18:
                return new C2000zi(new C0831Tf(1, (C0767Ke) ((C1461nD) ((C0712Cf) obj2).f9169b).e()), C0724Ed.f9486f);
            case 19:
                C0710Cd cd2 = C0724Ed.f9481a;
                I7.A(cd2);
                C0863Yc yc2 = (C0863Yc) obj2;
                Qk qk = new Qk((C1937y6) ((C1417mD) yc2.f12882b).e(), ((C1549pD) yc2.f12883c).e());
                if (((Boolean) r.f3035d.f3038c.a(H7.f9946S4)).booleanValue()) {
                    set2 = Collections.singleton(new C2000zi(qk, cd2));
                } else {
                    set2 = Collections.EMPTY_SET;
                }
                I7.A(set2);
                return set2;
            case 20:
                C1382lf lfVar = (C1382lf) obj2;
                C0951bm bmVar = new C0951bm(lfVar.f15068b.b(), (C1118fd) lfVar.f15069c.e());
                C0710Cd cd3 = C0724Ed.f9481a;
                I7.A(cd3);
                return new C2000zi(bmVar, cd3);
            case 21:
                return new C1747tt(24, ((C1382lf) obj2).a());
            case Build.API_LEVELS.API_22 /*22*/:
                C0863Yc yc3 = (C0863Yc) obj2;
                C0863Yc yc4 = (C0863Yc) yc3.f12883c;
                Qk qk2 = new Qk((C1740tm) ((C1417mD) yc3.f12882b).e(), (C1784um) new m(((C0863Yc) yc4.f12882b).a(), ((Cif) yc4.f12883c).a()));
                C0710Cd cd4 = C0724Ed.f9481a;
                I7.A(cd4);
                return new C2000zi(qk2, cd4);
            case Build.API_LEVELS.API_23 /*23*/:
                return new C1611qo(5, ((C1604qh) obj2).f16130b.f15691c);
            default:
                I7.A(C0724Ed.f9481a);
                I7.A(((C1423mc) ((Gp) obj2).f9792b.f2547t).f15208u);
                return new Object();
        }
    }
}
