package com.google.android.gms.internal.ads;

import M1.r;
import N2.c;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.gms.internal.ads.jn  reason: case insensitive filesystem */
public final class C1302jn implements Om {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f14713a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final Context f14714b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f14715c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f14716d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f14717e;

    /* renamed from: f  reason: collision with root package name */
    public final Object f14718f;

    public C1302jn(Context context, C1777uf ufVar, C1438mr mrVar, C1838vw vwVar, P7 p7) {
        this.f14714b = context;
        this.f14715c = ufVar;
        this.f14718f = mrVar;
        this.f14717e = vwVar;
        this.f14716d = p7;
    }

    /* JADX WARNING: type inference failed for: r9v0, types: [com.google.android.gms.internal.ads.o6, L1.d, java.lang.Object] */
    public final c a(C1964yq yqVar, C1700sq sqVar) {
        String str;
        C1964yq yqVar2 = yqVar;
        C1700sq sqVar2 = sqVar;
        switch (this.f14713a) {
            case 0:
                if (((Boolean) r.f3035d.f3038c.a(H7.Jc)).booleanValue()) {
                    C0841Vb a6 = ((Yk) this.f14718f).a();
                    a6.l("action", "cstm_tbs_rndr");
                    a6.s();
                }
                Uri uri = null;
                try {
                    str = sqVar2.f16634v.getString("tab_url");
                } catch (Exception unused) {
                    str = null;
                }
                if (str != null) {
                    uri = Uri.parse(str);
                }
                return C7.E0(C1662rw.f16339s, new C1259in(this, uri, yqVar2, sqVar2, (C1788uq) yqVar2.f17901b.f13672t, 0), (Executor) this.f14716d);
            default:
                C0986cd cdVar = new C0986cd(new View(this.f14714b), (C0767Ke) null, (C0769Kg) new Fi(14, (byte) 0), (C1744tq) sqVar2.f16632u.get(0));
                Kq kq = new Kq(yqVar2, sqVar2, (String) null);
                C1777uf ufVar = (C1777uf) this.f14715c;
                C1733tf tfVar = new C1733tf(ufVar.f17007d, ufVar.f17010e, kq, cdVar);
                ? obj = new Object();
                obj.f15511w = new AtomicBoolean(false);
                obj.f15506r = (C1691sh) tfVar.f16734l.e();
                obj.f15507s = (Ch) tfVar.f16737o.e();
                obj.f15508t = (Di) tfVar.f16739q.e();
                obj.f15509u = (Ai) tfVar.f16748z.e();
                obj.f15510v = (C1295jg) tfVar.f16730g.e();
                C1876wq wqVar = sqVar2.f16628s;
                O7 o7 = new O7(obj, wqVar.f17435b, wqVar.f17434a);
                C1350kr krVar = C1350kr.CUSTOM_RENDER_SYN;
                Ep ep = new Ep(2, new Xi(27, (Object) this, (Object) o7));
                C1662rw rwVar = C1438mr.f15306d;
                List list = Collections.EMPTY_LIST;
                c b6 = ((C0710Cd) ((C1838vw) this.f14717e)).b(ep);
                C1438mr mrVar = (C1438mr) this.f14718f;
                C1498o6 a7 = mrVar.a(new C1498o6(mrVar, krVar, (String) null, rwVar, list, b6).a(), C1350kr.CUSTOM_RENDER_ACK);
                return new C1498o6((C1438mr) a7.f15511w, a7.f15508t, (String) a7.f15506r, (c) a7.f15507s, (List) a7.f15509u, C7.E0((c) a7.f15510v, new C0714Da(1, C7.t0(tfVar.U())), C0724Ed.f9487g)).a();
        }
    }

    public final boolean b(C1964yq yqVar, C1700sq sqVar) {
        String str;
        C1876wq wqVar;
        switch (this.f14713a) {
            case 0:
                Context context = this.f14714b;
                if ((context instanceof Activity) && S7.a(context)) {
                    try {
                        str = sqVar.f16634v.getString("tab_url");
                    } catch (Exception unused) {
                        str = null;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        return true;
                    }
                }
                return false;
            default:
                if (((P7) this.f14716d) == null || (wqVar = sqVar.f16628s) == null || wqVar.f17434a == null) {
                    return false;
                }
                return true;
        }
    }

    public C1302jn(Context context, Executor executor, C1953yf yfVar, C1656rq rqVar, Yk yk) {
        this.f14714b = context;
        this.f14715c = yfVar;
        this.f14716d = executor;
        this.f14717e = rqVar;
        this.f14718f = yk;
    }
}
