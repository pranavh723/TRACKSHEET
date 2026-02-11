package com.google.android.gms.internal.ads;

import L1.b;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import i2.C2338b;
import i2.C2339c;

public final class Ts extends b {

    /* renamed from: P  reason: collision with root package name */
    public final int f12049P;

    public Ts(int i6, Context context, Looper looper, C2338b bVar, C2339c cVar) {
        super(116, context, looper, bVar, cVar);
        this.f12049P = i6;
    }

    public final int f() {
        return this.f12049P;
    }

    public final IInterface o(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.gass.internal.IGassService");
        if (queryLocalInterface instanceof Ws) {
            return (Ws) queryLocalInterface;
        }
        return new D5(iBinder, "com.google.android.gms.gass.internal.IGassService", 0);
    }

    public final String u() {
        return "com.google.android.gms.gass.internal.IGassService";
    }

    public final String v() {
        return "com.google.android.gms.gass.START";
    }
}
