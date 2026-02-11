package k2;

import L1.k;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.internal.ads.D5;
import f2.d;
import h2.C2331k;
import i2.C2344h;
import i2.n;
import t2.b;

/* renamed from: k2.c  reason: case insensitive filesystem */
public final class C2380c extends C2344h {

    /* renamed from: Q  reason: collision with root package name */
    public final n f20261Q;

    public C2380c(Context context, Looper looper, k kVar, n nVar, C2331k kVar2, C2331k kVar3) {
        super(context, looper, 270, kVar, kVar2, kVar3);
        this.f20261Q = nVar;
    }

    public final int f() {
        return 203400000;
    }

    public final IInterface o(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof C2378a) {
            return (C2378a) queryLocalInterface;
        }
        return new D5(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", 2);
    }

    public final d[] q() {
        return b.f21525b;
    }

    public final Bundle r() {
        n nVar = this.f20261Q;
        nVar.getClass();
        Bundle bundle = new Bundle();
        String str = nVar.f19903b;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final String u() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    public final String v() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    public final boolean w() {
        return true;
    }
}
