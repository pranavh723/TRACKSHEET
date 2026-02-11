package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.HashMap;

public abstract class JF extends DF {

    /* renamed from: h  reason: collision with root package name */
    public final HashMap f10429h = new HashMap();

    /* renamed from: i  reason: collision with root package name */
    public Handler f10430i;
    public VG j;

    public final void f() {
        for (IF ifR : this.f10429h.values()) {
            ifR.f10269a.e(ifR.f10270b);
        }
    }

    public final void h() {
        for (IF ifR : this.f10429h.values()) {
            ifR.f10269a.g(ifR.f10270b);
        }
    }

    public void m() {
        HashMap hashMap = this.f10429h;
        for (IF ifR : hashMap.values()) {
            ifR.f10269a.l(ifR.f10270b);
            HF hf = ifR.f10271c;
            DF df = ifR.f10269a;
            df.o(hf);
            df.n(hf);
        }
        hashMap.clear();
    }

    public abstract void s(Integer num, DF df, C1597qa qaVar);

    public final void t(Integer num, DF df) {
        HashMap hashMap = this.f10429h;
        C7.V(!hashMap.containsKey(num));
        GF gf = new GF(this, num);
        HF hf = new HF(this, num);
        hashMap.put(num, new IF(df, gf, hf));
        Handler handler = this.f10430i;
        handler.getClass();
        C1157gF gFVar = df.f9327c;
        gFVar.getClass();
        gFVar.f14275b.add(new ZF(handler, hf));
        this.f10430i.getClass();
        C1157gF gFVar2 = df.f9328d;
        gFVar2.getClass();
        gFVar2.f14275b.add(new C1113fF(hf));
        VG vg = this.j;
        GE ge = this.f9331g;
        C7.I(ge);
        df.i(gf, vg, ge);
        if (this.f9326b.isEmpty()) {
            df.e(gf);
        }
    }

    public abstract WF w(Integer num, WF wf);

    public void u(Integer num) {
    }

    public void v(Integer num, long j5) {
    }
}
