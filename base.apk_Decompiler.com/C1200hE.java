package com.google.android.gms.internal.ads;

import B2.C0071t1;
import W3.t;
import android.util.Pair;
import java.io.IOException;

/* renamed from: com.google.android.gms.internal.ads.hE  reason: case insensitive filesystem */
public final class C1200hE implements C0937bG, C1201hF {

    /* renamed from: a  reason: collision with root package name */
    public final C1330kE f14402a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ t f14403b;

    public C1200hE(t tVar, C1330kE kEVar) {
        this.f14403b = tVar;
        this.f14402a = kEVar;
    }

    public final void a(int i6, WF wf, OF of, TF tf) {
        Pair f6 = f(wf);
        if (f6 != null) {
            ((Yn) this.f14403b.f6503A).b(new C1156gE(this, f6, of, tf, 0));
        }
    }

    public final void b(int i6, WF wf, OF of, TF tf, int i7) {
        Pair f6 = f(wf);
        if (f6 != null) {
            ((Yn) this.f14403b.f6503A).b(new C1112fE(this, f6, of, tf, i7));
        }
    }

    public final void c(int i6, WF wf, TF tf) {
        Pair f6 = f(wf);
        if (f6 != null) {
            ((Yn) this.f14403b.f6503A).b(new C1710t((Object) this, (Object) f6, (Object) tf, 9));
        }
    }

    public final void d(int i6, WF wf, OF of, TF tf, IOException iOException, boolean z3) {
        Pair f6 = f(wf);
        if (f6 != null) {
            ((Yn) this.f14403b.f6503A).b(new C0071t1(this, f6, of, tf, iOException, z3));
        }
    }

    public final void e(int i6, WF wf, OF of, TF tf) {
        Pair f6 = f(wf);
        if (f6 != null) {
            ((Yn) this.f14403b.f6503A).b(new C1156gE(this, f6, of, tf, 1));
        }
    }

    public final Pair f(WF wf) {
        WF wf2;
        C1330kE kEVar = this.f14402a;
        WF wf3 = null;
        if (wf != null) {
            int i6 = 0;
            while (true) {
                if (i6 >= kEVar.f14807c.size()) {
                    wf2 = null;
                    break;
                } else if (((WF) kEVar.f14807c.get(i6)).f12530d == wf.f12530d) {
                    Object obj = kEVar.f14806b;
                    int i7 = C1594qE.f16056k;
                    wf2 = wf.a(Pair.create(obj, wf.f12527a));
                    break;
                } else {
                    i6++;
                }
            }
            if (wf2 == null) {
                return null;
            }
            wf3 = wf2;
        }
        return Pair.create(Integer.valueOf(kEVar.f14808d), wf3);
    }
}
