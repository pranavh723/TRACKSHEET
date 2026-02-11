package com.google.android.gms.internal.ads;

import M1.C0153n;
import N2.c;
import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.firebase.messaging.u;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public final class Pn implements Om {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11410a;

    /* renamed from: b  reason: collision with root package name */
    public final C1838vw f11411b;

    /* renamed from: c  reason: collision with root package name */
    public final C1438mr f11412c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f11413d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f11414e;

    public /* synthetic */ Pn(C1438mr mrVar, C1838vw vwVar, Object obj, Object obj2, int i6) {
        this.f11410a = i6;
        this.f11412c = mrVar;
        this.f11411b = vwVar;
        this.f11414e = obj2;
        this.f11413d = obj;
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [java.lang.Object, com.google.android.gms.internal.measurement.L1] */
    /* JADX WARNING: type inference failed for: r2v2, types: [com.google.android.gms.internal.ads.E5, com.google.android.gms.internal.ads.Jh] */
    /* JADX WARNING: type inference failed for: r5v7, types: [L1.d, java.lang.Object, com.google.android.gms.internal.ads.Un] */
    public final c a(C1964yq yqVar, C1700sq sqVar) {
        Rm rm;
        switch (this.f11410a) {
            case 0:
                C1700sq sqVar2 = sqVar;
                Iterator it = sqVar2.f16630t.iterator();
                while (true) {
                    if (it.hasNext()) {
                        try {
                            rm = ((Qm) this.f11413d).a((String) it.next(), sqVar2.f16634v);
                        } catch (Fq unused) {
                        }
                    } else {
                        rm = null;
                    }
                }
                Rm rm2 = rm;
                if (rm2 == null) {
                    return C7.o0(new Ll(3, "Unable to instantiate mediation adapter class."));
                }
                C0731Fd fd = new C0731Fd();
                ? obj = new Object();
                obj.f18173s = rm2;
                obj.f18174t = fd;
                obj.f18172r = false;
                rm2.f11662c.U2(obj);
                C1964yq yqVar2 = yqVar;
                if (sqVar2.f16582M) {
                    Bundle bundle = ((Dq) yqVar2.f17900a.f14604s).f9374d.f2934D;
                    Class<AdMobAdapter> cls = AdMobAdapter.class;
                    Bundle bundle2 = bundle.getBundle(cls.getName());
                    if (bundle2 == null) {
                        bundle2 = new Bundle();
                        bundle.putBundle(cls.getName(), bundle2);
                    }
                    bundle2.putBoolean("render_test_ad_label", true);
                }
                C1350kr krVar = C1350kr.ADAPTER_LOAD_AD_SYN;
                Ep ep = new Ep(2, new u((Object) this, (Object) yqVar2, (Object) sqVar2, (Object) rm2, 21));
                C1662rw rwVar = C1438mr.f15306d;
                List list = Collections.EMPTY_LIST;
                c b6 = ((C0710Cd) this.f11411b).b(ep);
                C1438mr mrVar = this.f11412c;
                C1498o6 o6Var = new C1498o6(mrVar, krVar, (String) null, rwVar, list, b6);
                C1498o6 a6 = mrVar.a(o6Var.a(), C1350kr.ADAPTER_LOAD_AD_ACK);
                Wv E02 = C7.E0((c) a6.f15510v, new C0714Da(1, fd), C0724Ed.f9487g);
                C1438mr mrVar2 = (C1438mr) a6.f15511w;
                C1498o6 o6Var2 = new C1498o6(mrVar2, a6.f15508t, (String) a6.f15506r, (c) a6.f15507s, (List) a6.f15509u, E02);
                return mrVar2.a(o6Var2.a(), C1350kr.ADAPTER_WRAP_ADAPTER).m(new C0986cd(this, yqVar, sqVar, rm2, 21)).a();
            default:
                C0731Fd fd2 = new C0731Fd();
                ? obj2 = new Object();
                C1700sq sqVar3 = sqVar;
                C0153n nVar = new C0153n(this, fd2, yqVar, sqVar3, obj2, 12, false);
                C1700sq sqVar4 = sqVar3;
                synchronized (obj2) {
                    obj2.f12297r = nVar;
                }
                C1876wq wqVar = sqVar4.f16628s;
                O7 o7 = new O7(obj2, wqVar.f17435b, wqVar.f17434a);
                C1350kr krVar2 = C1350kr.CUSTOM_RENDER_SYN;
                C0841Vb vb = new C0841Vb(27, this, o7);
                C1438mr mrVar3 = this.f11412c;
                C1838vw vwVar = this.f11411b;
                C1498o6 o6Var3 = new C1498o6(mrVar3, krVar2, (String) null, C1438mr.f15306d, Collections.EMPTY_LIST, ((C0710Cd) vwVar).b(new Ep(2, vb)));
                C1498o6 a7 = mrVar3.a(o6Var3.a(), C1350kr.CUSTOM_RENDER_ACK);
                Wv E03 = C7.E0((c) a7.f15510v, new C0714Da(1, fd2), C0724Ed.f9487g);
                return new C1498o6((C1438mr) a7.f15511w, a7.f15508t, (String) a7.f15506r, (c) a7.f15507s, (List) a7.f15509u, E03).a();
        }
    }

    public final boolean b(C1964yq yqVar, C1700sq sqVar) {
        C1876wq wqVar;
        switch (this.f11410a) {
            case 0:
                return !sqVar.f16630t.isEmpty();
            default:
                if (((P7) this.f11413d) == null || (wqVar = sqVar.f16628s) == null || wqVar.f17434a == null) {
                    return false;
                }
                return true;
        }
    }
}
