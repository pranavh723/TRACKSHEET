package com.google.android.gms.internal.ads;

import M1.b1;
import M1.r;
import Q1.a;
import W1.q;
import W1.x;
import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.internal.measurement.C2051g2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import org.json.JSONObject;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.hn  reason: case insensitive filesystem */
public final class C1216hn implements Um {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f14435a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final Context f14436b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f14437c;

    /* renamed from: d  reason: collision with root package name */
    public Object f14438d;

    /* renamed from: e  reason: collision with root package name */
    public Object f14439e;

    public C1216hn(Context context, a aVar, C1953yf yfVar, C1838vw vwVar) {
        this.f14436b = context;
        this.f14438d = aVar;
        this.f14437c = yfVar;
        this.f14439e = vwVar;
    }

    public final void a(C1964yq yqVar, C1700sq sqVar, Rm rm) {
        C1964yq yqVar2 = yqVar;
        C1700sq sqVar2 = sqVar;
        Rm rm2 = rm;
        switch (this.f14435a) {
            case 0:
                Object obj = rm2.f11661b;
                try {
                    ((C1422mb) obj).w3(sqVar2.f16594Z);
                    boolean booleanValue = ((Boolean) r.f3035d.f3038c.a(H7.E7)).booleanValue();
                    E5 e52 = rm2.f11662c;
                    Context context = this.f14436b;
                    JSONObject jSONObject = sqVar2.f16634v;
                    if (booleanValue) {
                        if (sqVar2.f16608g0) {
                            ((C1422mb) obj).S3(sqVar2.U, jSONObject.toString(), ((Dq) yqVar2.f17900a.f14604s).f9374d, new C2574b(context), new C1172gn(this, rm2), (C0791Oa) e52, ((Dq) yqVar2.f17900a.f14604s).f9375e);
                            return;
                        }
                    }
                    String str = sqVar2.U;
                    String jSONObject2 = jSONObject.toString();
                    b1 b1Var = ((Dq) yqVar2.f17900a.f14604s).f9374d;
                    E5 e53 = e52;
                    C2574b bVar = new C2574b(context);
                    C1172gn gnVar = new C1172gn(this, rm2);
                    String str2 = str;
                    ((C1422mb) obj).Q2(str2, jSONObject2, b1Var, bVar, gnVar, (C0791Oa) e53, ((Dq) yqVar2.f17900a.f14604s).f9375e);
                    return;
                } catch (RemoteException e4) {
                    throw new Exception(e4);
                }
            case 1:
                Lq lq = (Lq) rm2.f11661b;
                String jSONObject3 = sqVar2.f16634v.toString();
                String F6 = C2051g2.F(sqVar2.f16628s);
                Context context2 = this.f14436b;
                C0791Oa oa = (C0791Oa) rm2.f11662c;
                try {
                    lq.f10740a.o0(new C2574b(context2), ((Dq) yqVar2.f17900a.f14604s).f9374d, jSONObject3, F6, oa);
                    return;
                } catch (Throwable th) {
                    throw new Exception(th);
                }
            default:
                Object obj2 = rm2.f11661b;
                try {
                    ((C1422mb) obj2).w3(sqVar2.f16594Z);
                    int i6 = ((a) this.f14439e).f5013t;
                    int intValue = ((Integer) r.f3035d.f3038c.a(H7.f9882J1)).intValue();
                    E5 e54 = rm2.f11662c;
                    Context context3 = this.f14436b;
                    JSONObject jSONObject4 = sqVar2.f16634v;
                    if (i6 < intValue) {
                        ((C1422mb) obj2).g2(sqVar2.U, jSONObject4.toString(), ((Dq) yqVar2.f17900a.f14604s).f9374d, new C2574b(context3), new C1741tn(this, rm2), (C0791Oa) e54);
                        return;
                    }
                    String str3 = sqVar2.U;
                    String jSONObject5 = jSONObject4.toString();
                    String str4 = str3;
                    String str5 = str4;
                    ((C1422mb) obj2).r1(str5, jSONObject5, ((Dq) yqVar2.f17900a.f14604s).f9374d, new C2574b(context3), new C1741tn(this, rm2), (C0791Oa) e54, ((Dq) yqVar2.f17900a.f14604s).f9379i);
                    return;
                } catch (RemoteException e6) {
                    throw new Exception(e6);
                }
        }
    }

    public final Object b(C1964yq yqVar, C1700sq sqVar, Rm rm) {
        View view;
        boolean z3;
        C1964yq yqVar2 = yqVar;
        C1700sq sqVar2 = sqVar;
        Rm rm2 = rm;
        Object obj = this.f14437c;
        switch (this.f14435a) {
            case 0:
                Rm rm3 = rm2;
                if (!((Boolean) r.f3035d.f3038c.a(H7.E7)).booleanValue() || !sqVar2.f16608g0) {
                    view = (View) this.f14438d;
                } else {
                    try {
                        view = (View) C2574b.j2(((C0798Pa) this.f14439e).F3());
                        C0798Pa pa = (C0798Pa) this.f14439e;
                        Parcel L12 = pa.L1(pa.R(), 2);
                        ClassLoader classLoader = F5.f9578a;
                        if (L12.readInt() != 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        L12.recycle();
                        if (view == null) {
                            throw new Exception(new Exception("BannerRtbAdapterWrapper interscrollerView should not be null"));
                        } else if (z3) {
                            try {
                                view = (View) C7.E0(C1662rw.f16339s, new C0818Rg(this, view, sqVar2, 5), C0724Ed.f9486f).get();
                            } catch (InterruptedException | ExecutionException e4) {
                                throw new Exception(e4);
                            }
                        }
                    } catch (RemoteException e6) {
                        throw new Exception(e6);
                    }
                }
                Kq kq = new Kq(yqVar2, sqVar2, rm3.f11660a);
                C0986cd cdVar = new C0986cd(view, (C0767Ke) null, (C0769Kg) new Sn(23, rm3), (C1744tq) sqVar2.f16632u.get(0));
                C1777uf ufVar = (C1777uf) obj;
                C1558pf pfVar = ufVar.f17007d;
                C1777uf ufVar2 = ufVar.f17010e;
                C1733tf tfVar = new C1733tf(pfVar, ufVar2, kq, cdVar);
                ((Ai) tfVar.f16748z.e()).m1(view);
                ((C1346kn) rm3.f11662c).d4(new On((C1691sh) tfVar.f16734l.e(), (Bi) tfVar.f16740r.e(), (Ch) tfVar.f16737o.e(), (Hh) tfVar.f16733k.e(), tfVar.V(), (C1079ei) ufVar2.f16981Q0.e(), (Rh) tfVar.f16743u.e(), (Ki) tfVar.f16744v.e(), (C0991ci) tfVar.f16745w.e(), (Ah) tfVar.f16746x.e()));
                return tfVar.U();
            case 1:
                Rm rm4 = rm2;
                Kq kq2 = new Kq(yqVar2, sqVar2, rm4.f11660a);
                C0841Vb vb = new C0841Vb(16, new Xi(26, (Object) this, (Object) rm4), (Object) null);
                C1953yf yfVar = (C1953yf) obj;
                C1558pf pfVar2 = yfVar.f17812b;
                C1953yf yfVar2 = yfVar.f17814c;
                C1909xf xfVar = new C1909xf(pfVar2, yfVar2, kq2, vb);
                ((Fh) xfVar.f17611g.e()).k1(new C0831Tf(0, (Lq) rm4.f11661b), (C1838vw) this.f14439e);
                ((C1346kn) rm4.f11662c).d4(new Qn((C1691sh) xfVar.f17617n.e(), (Bi) xfVar.f17620q.e(), (Ch) xfVar.j.e(), (Hh) xfVar.f17616m.e(), (Kh) xfVar.f17621r.e(), (C1079ei) yfVar2.f17785F0.e(), (Rh) xfVar.f17623t.e(), (Ki) xfVar.f17624u.e(), (C0991ci) xfVar.f17625v.e(), (Ah) xfVar.f17627x.e()));
                return xfVar.U();
            default:
                if (((Dq) yqVar2.f17900a.f14604s).f9377g.contains(Integer.toString(6))) {
                    C1562pj n6 = C1562pj.n((C0826Ta) this.f14438d);
                    if (((Dq) yqVar2.f17900a.f14604s).f9377g.contains(Integer.toString(n6.g()))) {
                        Kq kq3 = new Kq(yqVar2, sqVar2, rm2.f11660a);
                        C1747tt ttVar = new C1747tt(20, n6);
                        Kq kq4 = new Kq((C0812Ra) null, (C0805Qa) null, (C0826Ta) this.f14438d);
                        C1514of ofVar = (C1514of) obj;
                        C1558pf pfVar3 = ofVar.f15611b;
                        C0825Sg sg = new C0825Sg(kq3, 0);
                        C1514of ofVar2 = ofVar.f15613c;
                        C1417mD mDVar = ofVar2.f15648v;
                        P5 p52 = pfVar3.f15840B0;
                        C1417mD b6 = C1417mD.b(new C1296jh(mDVar, sg, 0));
                        C1417mD b7 = C1417mD.b(new C0860Xg(b6, 13));
                        int i6 = C1680sD.f16435c;
                        ArrayList arrayList = new ArrayList(1);
                        ArrayList arrayList2 = new ArrayList(2);
                        arrayList2.add(ofVar2.f15641r0);
                        arrayList2.add(ofVar2.f15643s0);
                        arrayList.add(b7);
                        C1417mD b8 = C1417mD.b(new C1735th(new C1680sD(arrayList, arrayList2), 3));
                        C1417mD b9 = C1417mD.b(C1766uB.f16888i);
                        C1417mD mDVar2 = pfVar3.f15875c;
                        C1417mD b10 = C1417mD.b(new C1339kg(b9, mDVar2, 9));
                        C0825Sg sg2 = new C0825Sg(kq3, 3);
                        C0825Sg sg3 = new C0825Sg(kq3, 2);
                        C1417mD mDVar3 = b8;
                        C1338kf kfVar = pfVar3.f15883g;
                        C0825Sg sg4 = sg2;
                        C1417mD b11 = C1417mD.b(new C1294jf(kfVar, 14));
                        C1417mD b12 = C1417mD.b(C1766uB.f16890l);
                        Cif ifVar = pfVar3.f15863R;
                        C1417mD mDVar4 = pfVar3.f15913w0;
                        C1417mD mDVar5 = pfVar3.f15877d;
                        C1338kf kfVar2 = kfVar;
                        C1417mD mDVar6 = mDVar5;
                        C1417mD b13 = C1417mD.b(new C0859Xf(kfVar2, ifVar, b11, b12, mDVar4, mDVar5));
                        C1417mD mDVar7 = ofVar2.f15617e;
                        C0825Sg sg5 = sg3;
                        C0825Sg sg6 = sg;
                        C0859Xf xf = new C0859Xf(pfVar3.f15848G, pfVar3.f15846F, sg6, sg5, b13, mDVar7);
                        C0825Sg sg7 = sg6;
                        C1417mD b14 = C1417mD.b(xf);
                        C1781uj ujVar = new C1781uj(1);
                        C0825Sg sg8 = sg5;
                        P5 p53 = new P5(29);
                        C1417mD mDVar8 = ofVar2.f15635o0;
                        C1604qh qhVar = ofVar2.f15651w0;
                        C0825Sg sg9 = sg4;
                        C1417mD mDVar9 = mDVar7;
                        C1338kf kfVar3 = kfVar2;
                        C0825Sg sg10 = sg7;
                        C1417mD b15 = C1417mD.b(new C1034dg(kfVar3, mDVar2, mDVar6, sg9, sg7, ofVar2.n0, b14, ujVar, p53, pfVar3.f15841C, mDVar8, mDVar9, qhVar));
                        C0860Xg xg = new C0860Xg(b15, 2);
                        C0860Xg xg2 = new C0860Xg(C1417mD.b(new C0863Yc(sg10, pfVar3.f15861P, 3)), 19);
                        ArrayList arrayList3 = new ArrayList(4);
                        C0825Sg sg11 = sg10;
                        ArrayList arrayList4 = new ArrayList(2);
                        arrayList3.add(ofVar2.f15645t0);
                        arrayList4.add(ofVar2.f15647u0);
                        arrayList4.add(ofVar2.f15649v0);
                        arrayList3.add(b10);
                        arrayList3.add(xg);
                        arrayList3.add(xg2);
                        C1417mD b16 = C1417mD.b(new C1735th(new C1680sD(arrayList3, arrayList4), 4));
                        P5 p54 = C1766uB.f16889k;
                        C1417mD mDVar10 = pfVar3.f15914x;
                        C0825Sg sg12 = sg11;
                        C1417mD mDVar11 = mDVar10;
                        C0825Sg sg13 = sg12;
                        C1417mD b17 = C1417mD.b(new Sk(pfVar3.f15883g, pfVar3.f15911v0, mDVar11, sg9, sg12, pfVar3.E, (C1461nD) p54));
                        C1417mD b18 = C1417mD.b(new C0860Xg(b17, 11));
                        C1417mD mDVar12 = pfVar3.f15875c;
                        C1417mD b19 = C1417mD.b(new C1339kg(b9, mDVar12, 8));
                        Kq kq5 = kq4;
                        Kq kq6 = kq3;
                        C1417mD b20 = C1417mD.b(new C0860Xg(C1417mD.b(new C0874Zg(pfVar3.f15903r0, ofVar2.f15615d, 0)), 9));
                        C0860Xg xg3 = new C0860Xg(b15, 1);
                        ArrayList arrayList5 = new ArrayList(5);
                        C1747tt ttVar2 = ttVar;
                        ArrayList arrayList6 = new ArrayList(3);
                        arrayList5.add(ofVar2.f15653x0);
                        arrayList5.add(ofVar2.f15655y0);
                        arrayList6.add(ofVar2.f15657z0);
                        arrayList6.add(ofVar2.f15562A0);
                        arrayList5.add(b18);
                        arrayList5.add(b19);
                        arrayList6.add(b20);
                        arrayList5.add(xg3);
                        C1417mD b21 = C1417mD.b(new C1735th(new C1680sD(arrayList5, arrayList6), 0));
                        C1417mD b22 = C1417mD.b(new C0860Xg(b17, 12));
                        C1417mD b23 = C1417mD.b(new C1339kg(b9, mDVar12, 11));
                        C1417mD b24 = C1417mD.b(new C1339kg(b9, mDVar12, 14));
                        C1417mD b25 = C1417mD.b(C1554pb.f15811t);
                        Oi oi = new Oi(b25, 7);
                        C1417mD mDVar13 = b21;
                        ArrayList arrayList7 = new ArrayList(2);
                        C1417mD mDVar14 = b25;
                        ArrayList arrayList8 = new ArrayList(1);
                        arrayList8.add(ofVar2.f15571F0);
                        arrayList7.add(b24);
                        arrayList7.add(oi);
                        Cif ifVar2 = new Cif(C1417mD.b(new C0863Yc(new C1680sD(arrayList7, arrayList8), sg13, 12)), 20);
                        C0860Xg xg4 = new C0860Xg(b15, 4);
                        ArrayList arrayList9 = new ArrayList(6);
                        ArrayList arrayList10 = new ArrayList(2);
                        arrayList9.add(ofVar2.f15564B0);
                        arrayList9.add(ofVar2.f15566C0);
                        arrayList10.add(ofVar2.f15568D0);
                        arrayList10.add(ofVar2.f15569E0);
                        arrayList9.add(b22);
                        arrayList9.add(b23);
                        arrayList9.add(ifVar2);
                        arrayList9.add(xg4);
                        C1417mD b26 = C1417mD.b(new C1735th(new C1680sD(arrayList9, arrayList10), 2));
                        C0860Xg xg5 = new C0860Xg(b15, 6);
                        ArrayList arrayList11 = new ArrayList(1);
                        ArrayList arrayList12 = new ArrayList(1);
                        arrayList12.add(ofVar2.f15573G0);
                        arrayList11.add(xg5);
                        C1417mD b27 = C1417mD.b(new C1735th(new C1680sD(arrayList11, arrayList12), 18));
                        C0860Xg xg6 = new C0860Xg(C1417mD.b(new C1296jh(sg13, pfVar3.f15848G)), 0);
                        ArrayList arrayList13 = new ArrayList(1);
                        new ArrayList(1).add(ofVar2.f15575H0);
                        arrayList13.add(xg6);
                        C1417mD b28 = C1417mD.b(new C1339kg(b9, mDVar12, 15));
                        ArrayList arrayList14 = new ArrayList(1);
                        ArrayList arrayList15 = new ArrayList(1);
                        arrayList15.add(ofVar2.f15576I0);
                        arrayList14.add(b28);
                        C1417mD b29 = C1417mD.b(new C1735th(new C1680sD(arrayList14, arrayList15), 19));
                        C1417mD b30 = C1417mD.b(new C0860Xg(b6, 14));
                        C0860Xg xg7 = new C0860Xg(b15, 5);
                        ArrayList arrayList16 = new ArrayList(7);
                        ArrayList arrayList17 = new ArrayList(4);
                        arrayList16.add(ofVar2.f15578J0);
                        arrayList17.add(ofVar2.f15580K0);
                        arrayList16.add(ofVar2.f15582L0);
                        arrayList16.add(ofVar2.f15584M0);
                        arrayList17.add(ofVar2.f15586N0);
                        arrayList17.add(ofVar2.O0);
                        arrayList17.add(ofVar2.f15589P0);
                        arrayList16.add(ofVar2.f15591Q0);
                        arrayList16.add(ofVar2.f15593R0);
                        arrayList16.add(b30);
                        arrayList16.add(xg7);
                        C1417mD b31 = C1417mD.b(new C1735th(new C1680sD(arrayList16, arrayList17), 5));
                        C0860Xg xg8 = new C0860Xg(C1417mD.b(new Cif(b16, 19)), 8);
                        C1417mD b32 = C1417mD.b(new C1339kg(b9, mDVar12, 13));
                        ArrayList arrayList18 = new ArrayList(2);
                        ArrayList arrayList19 = new ArrayList(1);
                        arrayList19.add(ofVar2.f15597T0);
                        arrayList18.add(xg8);
                        arrayList18.add(b32);
                        C1417mD b33 = C1417mD.b(new C1735th(new C1680sD(arrayList18, arrayList19), 9));
                        C0712Cf cf = new C0712Cf(15, ttVar2);
                        C0863Yc yc = new C0863Yc(new C1168gj(cf, 1), mDVar12, 15);
                        ArrayList arrayList20 = new ArrayList(1);
                        C1417mD mDVar15 = b26;
                        ArrayList arrayList21 = new ArrayList(1);
                        arrayList21.add(ofVar2.f15598U0);
                        arrayList20.add(yc);
                        C1417mD b34 = C1417mD.b(new C1735th(new C1680sD(arrayList20, arrayList21), 23));
                        C1417mD b35 = C1417mD.b(new C0860Xg(b17, 10));
                        ArrayList arrayList22 = new ArrayList(1);
                        List list = Collections.EMPTY_LIST;
                        arrayList22.add(b35);
                        C1417mD b36 = C1417mD.b(new C1735th(new C1680sD(arrayList22, list), 12));
                        C1417mD b37 = C1417mD.b(new C1339kg(b9, mDVar12, 10));
                        C0860Xg xg9 = new C0860Xg(b15, 3);
                        ArrayList arrayList23 = new ArrayList(2);
                        C1417mD mDVar16 = b34;
                        ArrayList arrayList24 = new ArrayList(1);
                        arrayList24.add(ofVar2.f15600V0);
                        arrayList23.add(b37);
                        arrayList23.add(xg9);
                        C1735th thVar = new C1735th(new C1680sD(arrayList23, arrayList24), 1);
                        C1417mD b38 = C1417mD.b(new C0860Xg(b17, 7));
                        ArrayList arrayList25 = new ArrayList(1);
                        List list2 = Collections.EMPTY_LIST;
                        arrayList25.add(b38);
                        C1417mD b39 = C1417mD.b(new C0897ad(thVar, new C1680sD(arrayList25, list2), pfVar3.f15877d, 7));
                        C0825Sg sg14 = new C0825Sg(kq6, 1);
                        C0825Sg sg15 = sg13;
                        x xVar = new x(sg15, sg14, ofVar2.f15654y, sg8, ofVar2.f15619f);
                        ArrayList arrayList26 = new ArrayList(1);
                        ArrayList arrayList27 = new ArrayList(1);
                        arrayList27.add(ofVar2.X0);
                        arrayList26.add(ofVar2.f15605Y0);
                        C1735th thVar2 = new C1735th(new C1680sD(arrayList26, arrayList27), 6);
                        C0825Sg sg16 = sg15;
                        q qVar = new q(sg9, sg16, mDVar3, (C1636rD) b31, ofVar2.f15602W0, xVar, b9, thVar2, b27);
                        Kq kq7 = kq5;
                        Lj lj = new Lj(kq7, 0);
                        Lj lj2 = new Lj(kq7, 1);
                        Lj lj3 = new Lj(kq7, 2);
                        C1604qh qhVar2 = ofVar2.f15615d;
                        C1417mD mDVar17 = ofVar2.f15648v;
                        C1417mD mDVar18 = b39;
                        C1338kf kfVar4 = pfVar3.j;
                        C1417mD mDVar19 = b29;
                        C1604qh qhVar3 = qhVar2;
                        C0825Sg sg17 = sg16;
                        C1417mD mDVar20 = mDVar19;
                        C1604qh qhVar4 = qhVar3;
                        Oi oi2 = new Oi(C1417mD.b(new C1734tg(lj, lj2, lj3, mDVar15, mDVar13, mDVar19, mDVar17, sg17, kfVar4, qhVar3)), 9);
                        C1417mD b40 = C1417mD.b(new C1427mg(sg17, 1));
                        C1781uj ujVar2 = new C1781uj(2);
                        C1781uj ujVar3 = new C1781uj(3);
                        C1417mD b41 = C1417mD.b(new C0712Cf(14, new C1168gj(cf, 0)));
                        C0712Cf cf2 = cf;
                        C1417mD mDVar21 = pfVar3.f15875c;
                        C1957yj yjVar = new C1957yj(pfVar3.f15863R, qhVar4, (C1636rD) b40, cf2, (C1461nD) ujVar2, (C1461nD) ujVar3, mDVar21, b41);
                        C0712Cf cf3 = cf2;
                        Bo bo = new Bo();
                        C1417mD b42 = C1417mD.b(new C1125fk(sg14, bo, cf3, 1));
                        C1417mD b43 = C1417mD.b(new C1125fk(sg14, bo, cf3, 0));
                        C1417mD b44 = C1417mD.b(new C1559pg(sg14, bo, cf3, pfVar3.f15914x));
                        C1417mD b45 = C1417mD.b(new C0863Yc(bo, cf3, 18));
                        C1338kf kfVar5 = pfVar3.f15883g;
                        Bo bo2 = bo;
                        C1957yj yjVar2 = yjVar;
                        C1338kf kfVar6 = kfVar5;
                        Bo bo3 = bo2;
                        C1417mD b46 = C1417mD.b(new C1559pg((C1636rD) kfVar5, (C1636rD) cf3, (C1636rD) yjVar2, (C1636rD) bo2, 6));
                        C1998zg zgVar = new C1998zg(kfVar6, qhVar4, 2);
                        C1417mD mDVar22 = pfVar3.f15841C;
                        C1417mD mDVar23 = pfVar3.f15852I0;
                        Yi yi = ofVar2.f15624h0;
                        C1957yj yjVar3 = yjVar2;
                        C1417mD mDVar24 = b40;
                        C0712Cf cf4 = cf3;
                        Bo.a(bo3, C1417mD.b(new C1430mj(qVar, mDVar21, cf4, oi2, yjVar3, mDVar24, yi, b42, b43, b44, b45, b46, zgVar, mDVar22, kfVar4, kfVar6, b41, mDVar14, mDVar23)));
                        ((C1346kn) rm.f11662c).d4(new On((C1691sh) mDVar13.e(), (Bi) mDVar20.e(), (Ch) mDVar15.e(), (Hh) b16.e(), (Kh) b31.e(), (C1079ei) ofVar2.f15595S0.e(), (Rh) b33.e(), (Ki) mDVar16.e(), (C0991ci) b36.e(), (Ah) mDVar18.e()));
                        return (C1386lj) bo3.e();
                    }
                    throw new Ll(1, "No corresponding native ad listener");
                }
                throw new Ll(2, "Unified must be used for RTB.");
        }
    }

    public C1216hn(Context context, C1514of ofVar, a aVar) {
        this.f14436b = context;
        this.f14437c = ofVar;
        this.f14439e = aVar;
    }

    public C1216hn(Context context, C1777uf ufVar) {
        this.f14436b = context;
        this.f14437c = ufVar;
    }
}
