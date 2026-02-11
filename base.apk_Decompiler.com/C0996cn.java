package com.google.android.gms.internal.ads;

import F1.c;
import M1.b1;
import P1.F;
import android.content.Context;
import android.os.RemoteException;
import com.google.firebase.messaging.u;
import org.json.JSONObject;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.cn  reason: case insensitive filesystem */
public final class C0996cn implements Um {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13722a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f13723b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f13724c;

    public /* synthetic */ C0996cn(Context context, int i6, Object obj) {
        this.f13722a = i6;
        this.f13723b = context;
        this.f13724c = obj;
    }

    public final void a(C1964yq yqVar, C1700sq sqVar, Rm rm) {
        C1964yq yqVar2 = yqVar;
        C1700sq sqVar2 = sqVar;
        Rm rm2 = rm;
        switch (this.f13722a) {
            case 0:
                Object obj = rm2.f11661b;
                try {
                    ((C1422mb) obj).w3(sqVar2.f16594Z);
                    ((C1422mb) obj).W2(sqVar2.U, sqVar2.f16634v.toString(), ((Dq) yqVar2.f17900a.f14604s).f9374d, new C2574b(this.f13723b), new C0952bn(rm2), (C0791Oa) rm2.f11662c);
                    return;
                } catch (RemoteException e4) {
                    F.n("Remote exception loading an app open RTB ad", e4);
                    throw new Exception(e4);
                }
            case 1:
                Object obj2 = rm2.f11661b;
                try {
                    ((C1422mb) obj2).w3(sqVar2.f16594Z);
                    ((C1422mb) obj2).Z3(sqVar2.U, sqVar2.f16634v.toString(), ((Dq) yqVar2.f17900a.f14604s).f9374d, new C2574b(this.f13723b), new C1522on(rm2), (C0791Oa) rm2.f11662c);
                    return;
                } catch (RemoteException e6) {
                    F.n("Remote exception loading a interstitial RTB ad", e6);
                    throw new Exception(e6);
                }
            default:
                Object obj3 = rm2.f11661b;
                try {
                    ((C1422mb) obj3).w3(sqVar2.f16594Z);
                    C1262iq iqVar = yqVar2.f17900a;
                    int i6 = ((Dq) iqVar.f14604s).f9384o.f1671s;
                    E5 e52 = rm2.f11662c;
                    Context context = this.f13723b;
                    JSONObject jSONObject = sqVar2.f16634v;
                    Dq dq = (Dq) iqVar.f14604s;
                    if (i6 == 3) {
                        ((C1422mb) obj3).I2(sqVar2.U, jSONObject.toString(), dq.f9374d, new C2574b(context), new Hn(rm2), (C0791Oa) e52);
                        return;
                    }
                    String str = sqVar2.U;
                    String jSONObject2 = jSONObject.toString();
                    b1 b1Var = dq.f9374d;
                    E5 e53 = e52;
                    String str2 = str;
                    C1422mb mbVar = (C1422mb) obj3;
                    String str3 = jSONObject2;
                    b1 b1Var2 = b1Var;
                    mbVar.I1(str2, str3, b1Var2, new C2574b(context), new Hn(rm2), (C0791Oa) e53);
                    return;
                } catch (RemoteException e7) {
                    F.n("Remote exception loading a rewarded RTB ad", e7);
                    return;
                }
        }
    }

    public final Object b(C1964yq yqVar, C1700sq sqVar, Rm rm) {
        C1964yq yqVar2 = yqVar;
        C1700sq sqVar2 = sqVar;
        Rm rm2 = rm;
        switch (this.f13722a) {
            case 0:
                u uVar = new u(sqVar2, (C1422mb) rm2.f11661b, c.APP_OPEN_AD);
                Kq kq = new Kq(yqVar2, sqVar2, rm2.f11660a);
                C0841Vb vb = new C0841Vb(16, uVar, (Object) null);
                C3.c cVar = new C3.c(sqVar2.f16596a0, 4, (byte) 0);
                C1689sf sfVar = (C1689sf) this.f13724c;
                C1558pf pfVar = sfVar.f16496c;
                C1689sf sfVar2 = sfVar.f16498d;
                C1602qf qfVar = new C1602qf(pfVar, sfVar2, kq, vb, cVar);
                C1417mD mDVar = qfVar.f16105k;
                uVar.f18911v = (Ch) mDVar.e();
                ((C1346kn) rm2.f11662c).d4(new On((C1691sh) qfVar.f16109o.e(), (Bi) qfVar.f16111q.e(), (Ch) mDVar.e(), (Hh) qfVar.f16108n.e(), (Kh) qfVar.f16112r.e(), (C1079ei) sfVar2.f16466E0.e(), (Rh) qfVar.f16113s.e(), (Ki) qfVar.f16114t.e(), (C0991ci) qfVar.f16115u.e(), (Ah) qfVar.f16117w.e()));
                return qfVar.U();
            case 1:
                u uVar2 = new u(sqVar2, (C1422mb) rm2.f11661b, c.INTERSTITIAL);
                Kq kq2 = new Kq(yqVar2, sqVar2, rm2.f11660a);
                C0841Vb vb2 = new C0841Vb(16, uVar2, (Object) null);
                C1953yf yfVar = (C1953yf) this.f13724c;
                C1558pf pfVar2 = yfVar.f17812b;
                C1953yf yfVar2 = yfVar.f17814c;
                C1909xf xfVar = new C1909xf(pfVar2, yfVar2, kq2, vb2);
                C1417mD mDVar2 = xfVar.j;
                uVar2.f18911v = (Ch) mDVar2.e();
                ((C1346kn) rm2.f11662c).d4(new On((C1691sh) xfVar.f17617n.e(), (Bi) xfVar.f17620q.e(), (Ch) mDVar2.e(), (Hh) xfVar.f17616m.e(), (Kh) xfVar.f17621r.e(), (C1079ei) yfVar2.f17785F0.e(), (Rh) xfVar.f17623t.e(), (Ki) xfVar.f17624u.e(), (C0991ci) xfVar.f17625v.e(), (Ah) xfVar.f17627x.e()));
                return xfVar.U();
            default:
                u uVar3 = new u(sqVar2, (C1422mb) rm2.f11661b, c.REWARDED);
                Kq kq3 = new Kq(yqVar2, sqVar2, rm2.f11660a);
                C1870wk wkVar = new C1870wk(uVar3, (C0767Ke) null, 0);
                C0698Af af = (C0698Af) this.f13724c;
                C1558pf pfVar3 = af.f8828c;
                C0698Af af2 = af.f8830d;
                C1997zf zfVar = new C1997zf(pfVar3, af2, kq3, wkVar);
                C1417mD mDVar3 = zfVar.j;
                uVar3.f18911v = (Ch) mDVar3.e();
                ((C1346kn) rm2.f11662c).d4(new Nn((C1691sh) zfVar.f18035n.e(), (Bi) zfVar.f18037p.e(), (Ch) mDVar3.e(), (Hh) zfVar.f18034m.e(), (Kh) zfVar.f18038q.e(), (Ah) zfVar.f18044w.e(), (C1079ei) af2.f8801H0.e(), (Ki) zfVar.f18041t.e(), (Rh) zfVar.f18040s.e(), (Gi) zfVar.f18046y.e(), (C0991ci) zfVar.f18042u.e()));
                return zfVar.U();
        }
    }
}
