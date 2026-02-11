package com.google.android.gms.internal.ads;

import Q1.j;
import android.content.Context;
import p2.C2574b;

public final /* synthetic */ class Zm implements Ri {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f13097r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Rm f13098s;

    public /* synthetic */ Zm(Rm rm, int i6) {
        this.f13097r = i6;
        this.f13098s = rm;
    }

    public final void C(boolean z3, Context context, Ah ah) {
        switch (this.f13097r) {
            case 0:
                Object obj = this.f13098s.f11661b;
                try {
                    ((Lq) obj).b(z3);
                    ((Lq) obj).f10740a.V0(new C2574b(context));
                    return;
                } catch (Fq e4) {
                    throw new Exception(e4.getCause());
                } catch (Throwable th) {
                    throw new Exception(th);
                }
            default:
                Object obj2 = this.f13098s.f11661b;
                try {
                    ((Lq) obj2).b(z3);
                    ((Lq) obj2).f10740a.Y();
                    return;
                } catch (Fq e6) {
                    j.j("Cannot show rewarded video.", e6);
                    throw new Exception(e6.getCause());
                } catch (Throwable th2) {
                    throw new Exception(th2);
                }
        }
    }
}
