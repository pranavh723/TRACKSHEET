package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Objects;

public final class HF implements C0937bG, C1201hF {

    /* renamed from: a  reason: collision with root package name */
    public final Integer f10173a;

    /* renamed from: b  reason: collision with root package name */
    public C1157gF f10174b;

    /* renamed from: c  reason: collision with root package name */
    public C1157gF f10175c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ JF f10176d;

    public HF(JF jf, Integer num) {
        this.f10176d = jf;
        this.f10174b = new C1157gF(jf.f9327c.f14275b, (WF) null);
        this.f10175c = new C1157gF(jf.f9328d.f14275b, (WF) null);
        this.f10173a = num;
    }

    public final void a(int i6, WF wf, OF of, TF tf) {
        if (g(wf)) {
            C1157gF gFVar = this.f10174b;
            TF f6 = f(tf, wf);
            gFVar.getClass();
            gFVar.a(new YF(gFVar, of, f6, 1));
        }
    }

    public final void b(int i6, WF wf, OF of, TF tf, int i7) {
        if (g(wf)) {
            C1157gF gFVar = this.f10174b;
            TF f6 = f(tf, wf);
            gFVar.getClass();
            gFVar.a(new Xs(gFVar, of, f6, i7));
        }
    }

    public final void c(int i6, WF wf, TF tf) {
        if (g(wf)) {
            C1157gF gFVar = this.f10174b;
            TF f6 = f(tf, wf);
            gFVar.getClass();
            gFVar.a(new Xr((Object) gFVar, (Object) f6));
        }
    }

    public final void d(int i6, WF wf, OF of, TF tf, IOException iOException, boolean z3) {
        if (g(wf)) {
            C1157gF gFVar = this.f10174b;
            TF f6 = f(tf, wf);
            gFVar.getClass();
            gFVar.a(new C0913at(gFVar, of, f6, iOException, z3));
        }
    }

    public final void e(int i6, WF wf, OF of, TF tf) {
        if (g(wf)) {
            C1157gF gFVar = this.f10174b;
            TF f6 = f(tf, wf);
            gFVar.getClass();
            gFVar.a(new YF(gFVar, of, f6, 0));
        }
    }

    public final TF f(TF tf, WF wf) {
        JF jf = this.f10176d;
        Integer num = this.f10173a;
        long j = tf.f11961c;
        jf.v(num, j);
        long j5 = tf.f11962d;
        jf.v(num, j5);
        if (j == tf.f11961c && j5 == tf.f11962d) {
            return tf;
        }
        return new TF(tf.f11959a, tf.f11960b, j, j5);
    }

    public final boolean g(WF wf) {
        WF wf2;
        Integer num = this.f10173a;
        JF jf = this.f10176d;
        if (wf != null) {
            wf2 = jf.w(num, wf);
            if (wf2 == null) {
                return false;
            }
        } else {
            wf2 = null;
        }
        jf.u(num);
        C1157gF gFVar = this.f10174b;
        gFVar.getClass();
        int i6 = So.f11890a;
        if (!Objects.equals(gFVar.f14274a, wf2)) {
            this.f10174b = new C1157gF(jf.f9327c.f14275b, wf2);
        }
        C1157gF gFVar2 = this.f10175c;
        gFVar2.getClass();
        if (Objects.equals(gFVar2.f14274a, wf2)) {
            return true;
        }
        this.f10175c = new C1157gF(jf.f9328d.f14275b, wf2);
        return true;
    }
}
