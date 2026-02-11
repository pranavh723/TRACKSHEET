package com.google.android.gms.internal.ads;

import A.d;
import L1.m;
import M1.C0153n;
import M1.e1;
import M1.r;
import N2.c;
import O4.N;
import P1.C0341j;
import P1.K;
import Q1.a;
import W3.t;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.Rg  reason: case insensitive filesystem */
public final /* synthetic */ class C0818Rg implements C1093ew {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11641a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f11642b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f11643c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f11644d;

    public /* synthetic */ C0818Rg(Om om, C1700sq sqVar, C1964yq yqVar, Fi fi, int i6) {
        this.f11641a = i6;
        this.f11642b = om;
        this.f11643c = sqVar;
        this.f11644d = yqVar;
    }

    public final c k(Object obj) {
        View view;
        C1744tq tqVar;
        switch (this.f11641a) {
            case 0:
                C0776Lg lg = (C0776Lg) obj;
                if (lg != null) {
                    ((C0153n) this.f11643c).p(lg);
                }
                return C7.F0((c) this.f11644d, ((Long) C1763u8.f16876a.p()).longValue(), TimeUnit.MILLISECONDS, (ScheduledExecutorService) ((N) this.f11642b).f3800t);
            case 1:
                String str = (String) this.f11643c;
                JSONObject jSONObject = (JSONObject) this.f11644d;
                C0767Ke ke = (C0767Ke) obj;
                C1720t9 t9Var = ((C1563pk) this.f11642b).f15962h;
                t9Var.getClass();
                C0731Fd fd = new C0731Fd();
                K k5 = m.f2706B.f2710c;
                String uuid = UUID.randomUUID().toString();
                t9Var.a(uuid, new D9(fd, 0));
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("id", uuid);
                    jSONObject2.put("args", jSONObject);
                    ke.k(str, jSONObject2);
                } catch (Exception e4) {
                    fd.c(e4);
                }
                return fd;
            case 2:
                D7 d7 = H7.f10040h2;
                r rVar = r.f3035d;
                boolean booleanValue = ((Boolean) rVar.f3038c.a(d7)).booleanValue();
                Wm wm = (Wm) this.f11642b;
                if (booleanValue) {
                    d.p(m.f2706B.j, wm.f12644i.f12634d, "rendering-webview-creation-start");
                }
                Dk dk = wm.f12637b;
                C1964yq yqVar = (C1964yq) this.f11644d;
                C0986cd cdVar = yqVar.f17901b;
                Dq dq = wm.f12638c;
                C1700sq sqVar = (C1700sq) this.f11643c;
                C0767Ke a6 = dk.a(dq.f9375e, sqVar, (C1788uq) cdVar.f13672t);
                a6.V(sqVar.f16591W);
                F7 f7 = rVar.f3038c;
                boolean booleanValue2 = ((Boolean) f7.a(d7)).booleanValue();
                Wk wk = wm.f12644i;
                if (booleanValue2) {
                    d.p(m.f2706B.j, wk.f12634d, "rendering-webview-creation-end");
                }
                C0731Fd fd2 = new C0731Fd();
                Kq kq = new Kq(yqVar, sqVar, (String) null);
                a aVar = wm.f12640e;
                boolean z3 = wm.f12642g;
                C1940y9 y9Var = wm.f12641f;
                C1940y9 y9Var2 = y9Var;
                C0841Vb vb = new C0841Vb(16, new Ym(aVar, fd2, sqVar, a6, dq, z3, y9Var, wm.f12643h, wm.j), a6);
                C3.c cVar = new C3.c(sqVar.f16596a0, 4, (byte) 0);
                C1689sf sfVar = wm.f12636a;
                C1602qf qfVar = new C1602qf(sfVar.f16496c, sfVar.f16498d, kq, vb, cVar);
                if (((Boolean) f7.a(d7)).booleanValue()) {
                    d.p(m.f2706B.j, wk.f12634d, "rendering-ad-component-creation-end");
                }
                C1417mD mDVar = qfVar.f16118x;
                Ck ck = (Ck) mDVar.e();
                if (!wm.f12642g) {
                    y9Var2 = null;
                }
                ck.a(a6, false, y9Var2, wk.f12634d);
                fd2.b(qfVar);
                ((Ch) qfVar.f16105k.e()).k1(new Vm(a6, 0), C0724Ed.f9487g);
                C1876wq wqVar = sqVar.f16628s;
                String str2 = wqVar.f17434a;
                if (((Boolean) f7.a(H7.f10003b5)).booleanValue() && ((Lm) qfVar.j.e()).c()) {
                    str2 = C0872Ze.b(str2, C0872Ze.a(sqVar));
                }
                Ck ck2 = (Ck) mDVar.e();
                return C7.C0(Ck.b(a6, wqVar.f17435b, str2, wk.f12634d), new C1166gh(a6, sqVar, qfVar, 1), wm.f12639d);
            case 3:
                D7 d72 = H7.f10040h2;
                r rVar2 = r.f3035d;
                boolean booleanValue3 = ((Boolean) rVar2.f3038c.a(d72)).booleanValue();
                C1041dn dnVar = (C1041dn) this.f11642b;
                if (booleanValue3) {
                    d.p(m.f2706B.j, dnVar.f13932g.f12634d, "rendering-webview-creation-start");
                }
                Context context = dnVar.f13927b;
                C1700sq sqVar2 = (C1700sq) this.f11644d;
                e1 d6 = I7.d(context, sqVar2.f16632u);
                C1964yq yqVar2 = (C1964yq) this.f11643c;
                C0767Ke a7 = dnVar.f13928c.a(d6, sqVar2, (C1788uq) yqVar2.f17901b.f13672t);
                a7.V(sqVar2.f16591W);
                D7 d73 = H7.E7;
                F7 f72 = rVar2.f3038c;
                boolean booleanValue4 = ((Boolean) f72.a(d73)).booleanValue();
                Context context2 = dnVar.f13927b;
                if (!booleanValue4 || !sqVar2.f16608g0) {
                    view = new Fk(context2, a7.L(), (C0341j) dnVar.f13931f.apply(sqVar2));
                } else {
                    view = C0727Eg.a(context2, a7.L(), sqVar2);
                }
                boolean booleanValue5 = ((Boolean) f72.a(d72)).booleanValue();
                Wk wk2 = dnVar.f13932g;
                if (booleanValue5) {
                    d.p(m.f2706B.j, wk2.f12634d, "rendering-webview-creation-end");
                }
                Kq kq2 = new Kq(yqVar2, sqVar2, (String) null);
                C1747tt ttVar = new C1747tt(26, a7);
                if (d6.f2976z) {
                    tqVar = new C1744tq(-3, true, 0);
                } else {
                    tqVar = new C1744tq(d6.f2972v, false, d6.f2969s);
                }
                C0986cd cdVar2 = new C0986cd(view, a7, (C0769Kg) ttVar, tqVar);
                C1777uf ufVar = dnVar.f13926a;
                C1733tf tfVar = new C1733tf(ufVar.f17007d, ufVar.f17010e, kq2, cdVar2);
                if (((Boolean) f72.a(d72)).booleanValue()) {
                    d.p(m.f2706B.j, wk2.f12634d, "rendering-ad-component-creation-end");
                }
                C1417mD mDVar2 = tfVar.f16725A;
                ((Ck) mDVar2.e()).a(a7, false, (C1940y9) null, wk2.f12634d);
                Vm vm = new Vm(a7, 1);
                C0710Cd cd = C0724Ed.f9487g;
                ((Ch) tfVar.f16737o.e()).k1(vm, cd);
                C1876wq wqVar2 = sqVar2.f16628s;
                String str3 = wqVar2.f17434a;
                if (((Boolean) f72.a(H7.f10003b5)).booleanValue() && ((Lm) tfVar.f16735m.e()).c()) {
                    str3 = C0872Ze.b(str3, C0872Ze.a(sqVar2));
                }
                Ck ck3 = (Ck) mDVar2.e();
                C0731Fd b6 = Ck.b(a7, wqVar2.f17435b, str3, wk2.f12634d);
                Bw bw = b6.f9630r;
                boolean z6 = sqVar2.f16582M;
                Executor executor = dnVar.f13930e;
                if (z6) {
                    bw.a(new C0713Cg(a7, 5), executor);
                }
                bw.a(new Km(2, dnVar, a7), executor);
                return C7.C0(b6, new C1379lc(2, tfVar), cd);
            case 4:
                return C7.t0(C0727Eg.a(((C0907an) this.f11642b).f13300b, (View) this.f11643c, (C1700sq) this.f11644d));
            case 5:
                return C7.t0(C0727Eg.a(((C1216hn) this.f11642b).f14436b, (View) this.f11643c, (C1700sq) this.f11644d));
            case 6:
                D7 d74 = H7.f10040h2;
                r rVar3 = r.f3035d;
                boolean booleanValue6 = ((Boolean) rVar3.f3038c.a(d74)).booleanValue();
                C1434mn mnVar = (C1434mn) this.f11642b;
                if (booleanValue6) {
                    d.p(m.f2706B.j, mnVar.j.f12634d, "rendering-webview-creation-start");
                }
                Dk dk2 = mnVar.f15290c;
                C1964yq yqVar3 = (C1964yq) this.f11644d;
                C0986cd cdVar3 = yqVar3.f17901b;
                Dq dq2 = mnVar.f15291d;
                C1700sq sqVar3 = (C1700sq) this.f11643c;
                C0767Ke a8 = dk2.a(dq2.f9375e, sqVar3, (C1788uq) cdVar3.f13672t);
                a8.V(sqVar3.f16591W);
                F7 f73 = rVar3.f3038c;
                boolean booleanValue7 = ((Boolean) f73.a(d74)).booleanValue();
                Wk wk3 = mnVar.j;
                if (booleanValue7) {
                    d.p(m.f2706B.j, wk3.f12634d, "rendering-webview-creation-end");
                }
                C0731Fd fd3 = new C0731Fd();
                Kq kq3 = new Kq(yqVar3, sqVar3, (String) null);
                a aVar2 = mnVar.f15293f;
                boolean z7 = mnVar.f15295h;
                C1940y9 y9Var3 = mnVar.f15294g;
                C0841Vb vb2 = new C0841Vb(16, new C0862Yb(mnVar.f15289b, aVar2, fd3, sqVar3, a8, dq2, z7, y9Var3, mnVar.f15296i, mnVar.f15297k), a8);
                C1953yf yfVar = (C1953yf) mnVar.f15298l;
                C1909xf xfVar = new C1909xf(yfVar.f17812b, yfVar.f17814c, kq3, vb2);
                fd3.b(xfVar);
                if (((Boolean) f73.a(d74)).booleanValue()) {
                    d.p(m.f2706B.j, wk3.f12634d, "rendering-ad-component-creation-end");
                }
                ((Ch) xfVar.j.e()).k1(new Vm(a8, 2), C0724Ed.f9487g);
                C1876wq wqVar3 = sqVar3.f16628s;
                String str4 = wqVar3.f17434a;
                if (((Boolean) f73.a(H7.f10003b5)).booleanValue() && ((Lm) xfVar.f17613i.e()).c()) {
                    str4 = C0872Ze.b(str4, C0872Ze.a(sqVar3));
                }
                C1417mD mDVar3 = xfVar.f17629z;
                Ck ck4 = (Ck) mDVar3.e();
                if (!mnVar.f15295h) {
                    y9Var3 = null;
                }
                ck4.a(a8, true, y9Var3, wk3.f12634d);
                Ck ck5 = (Ck) mDVar3.e();
                return C7.C0(Ck.b(a8, wqVar3.f17435b, str4, wk3.f12634d), new C1166gh(a8, sqVar3, xfVar, 2), mnVar.f15292e);
            case 7:
                JSONArray jSONArray = (JSONArray) obj;
                if (jSONArray.length() == 0) {
                    return C7.o0(new Ll(3));
                }
                C1964yq yqVar4 = (C1964yq) this.f11643c;
                C1700sq sqVar4 = (C1700sq) this.f11644d;
                int i6 = ((Dq) yqVar4.f17900a.f14604s).f9380k;
                C1697sn snVar = (C1697sn) this.f11642b;
                if (i6 <= 1) {
                    return C7.C0(snVar.c(yqVar4, sqVar4, jSONArray.getJSONObject(0)), new C1537p1(9), snVar.f16557b);
                }
                int length = jSONArray.length();
                if (((Boolean) r.f3035d.f3038c.a(H7.f10047i2)).booleanValue()) {
                    snVar.f16561f.a("nsl", String.valueOf(length));
                }
                Mq mq = snVar.f16559d;
                Dq dq3 = (Dq) yqVar4.f17900a.f14604s;
                mq.b(Math.min(length, dq3.f9380k));
                int i7 = dq3.f9380k;
                ArrayList arrayList = new ArrayList(i7);
                for (int i8 = 0; i8 < i7; i8++) {
                    if (i8 < length) {
                        arrayList.add(snVar.c(yqVar4, sqVar4, jSONArray.getJSONObject(i8)));
                    } else {
                        arrayList.add(C7.o0(new Ll(3)));
                    }
                }
                return C7.t0(arrayList);
            default:
                D7 d75 = H7.f10040h2;
                r rVar4 = r.f3035d;
                boolean booleanValue8 = ((Boolean) rVar4.f3038c.a(d75)).booleanValue();
                C1434mn mnVar2 = (C1434mn) this.f11642b;
                if (booleanValue8) {
                    d.p(m.f2706B.j, mnVar2.j.f12634d, "rendering-webview-creation-start");
                }
                Dk dk3 = mnVar2.f15290c;
                C1964yq yqVar5 = (C1964yq) this.f11644d;
                C0986cd cdVar4 = yqVar5.f17901b;
                Dq dq4 = mnVar2.f15291d;
                C1700sq sqVar5 = (C1700sq) this.f11643c;
                C0767Ke a9 = dk3.a(dq4.f9375e, sqVar5, (C1788uq) cdVar4.f13672t);
                a9.V(sqVar5.f16591W);
                F7 f74 = rVar4.f3038c;
                boolean booleanValue9 = ((Boolean) f74.a(d75)).booleanValue();
                Wk wk4 = mnVar2.j;
                if (booleanValue9) {
                    d.p(m.f2706B.j, wk4.f12634d, "rendering-webview-creation-end");
                }
                C0731Fd fd4 = new C0731Fd();
                Kq kq4 = new Kq(yqVar5, sqVar5, (String) null);
                a aVar3 = mnVar2.f15293f;
                C1940y9 y9Var4 = mnVar2.f15294g;
                boolean z8 = mnVar2.f15295h;
                boolean z9 = z8;
                C1870wk wkVar = new C1870wk(new t(mnVar2.f15289b, mnVar2.f15290c, dq4, aVar3, sqVar5, fd4, a9, y9Var4, z9, mnVar2.f15296i, mnVar2.j, mnVar2.f15297k), a9, 0);
                C0698Af af = (C0698Af) mnVar2.f15298l;
                C1997zf zfVar = new C1997zf(af.f8828c, af.f8830d, kq4, wkVar);
                fd4.b(zfVar);
                if (((Boolean) f74.a(d75)).booleanValue()) {
                    d.p(m.f2706B.j, wk4.f12634d, "rendering-ad-component-creation-end");
                }
                a9.l0("/reward", new C1457n9(4, (Gi) zfVar.f18046y.e()));
                ((Ch) zfVar.j.e()).k1(new Vm(a9, 3), C0724Ed.f9487g);
                C1417mD mDVar4 = zfVar.f18047z;
                Ck ck6 = (Ck) mDVar4.e();
                if (!mnVar2.f15295h) {
                    y9Var4 = null;
                }
                ck6.a(a9, true, y9Var4, wk4.f12634d);
                C1876wq wqVar4 = sqVar5.f16628s;
                String str5 = wqVar4.f17434a;
                if (((Boolean) f74.a(H7.f10003b5)).booleanValue() && ((Lm) zfVar.f18031i.e()).c()) {
                    str5 = C0872Ze.b(str5, C0872Ze.a(sqVar5));
                }
                Ck ck7 = (Ck) mDVar4.e();
                return C7.C0(Ck.b(a9, wqVar4.f17435b, str5, wk4.f12634d), new C1166gh(a9, sqVar5, zfVar, 3), mnVar2.f15292e);
        }
    }

    public /* synthetic */ C0818Rg(Object obj, Object obj2, Object obj3, int i6) {
        this.f11641a = i6;
        this.f11642b = obj;
        this.f11643c = obj2;
        this.f11644d = obj3;
    }
}
