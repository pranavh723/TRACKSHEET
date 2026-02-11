package com.google.android.gms.internal.ads;

import N2.c;
import P1.C0346o;
import android.content.Context;
import android.content.Intent;
import i2.y;
import p0.C2569b;
import r0.b;

public final class B7 implements C1385li, C1531ow, C0959bu {

    /* renamed from: r  reason: collision with root package name */
    public final Context f8948r;

    public /* synthetic */ B7(Context context, boolean z3) {
        this.f8948r = context;
    }

    public Object a() {
        new G();
        return new C1945yE(this.f8948r);
    }

    public c b(boolean z3) {
        try {
            b bVar = new b(z3);
            C2569b a6 = C2569b.a(this.f8948r);
            if (a6 != null) {
                return a6.b(bVar);
            }
            return C7.o0(new IllegalStateException());
        } catch (Exception e4) {
            return C7.o0(e4);
        }
    }

    public boolean c(Intent intent) {
        y.i("Intent can not be null", intent);
        if (!this.f8948r.getPackageManager().queryIntentActivities(intent, 0).isEmpty()) {
            return true;
        }
        return false;
    }

    public void k(Object obj) {
        ((Eh) obj).t(this.f8948r);
    }

    public /* bridge */ /* synthetic */ void p(Object obj) {
        C1171gm gmVar = (C1171gm) obj;
        if (((Boolean) C1018d8.j.p()).booleanValue()) {
            C7.b0(this.f8948r);
        }
    }

    public void t(Throwable th) {
        if (((Boolean) C1018d8.f13845h.p()).booleanValue() && (th instanceof C0346o)) {
            C7.b0(this.f8948r);
        }
    }

    public B7(Context context) {
        y.i("Context can not be null", context);
        this.f8948r = context;
    }
}
