package com.google.android.gms.internal.ads;

import C3.a;
import F1.w;
import M1.C0142h0;
import M1.C0165t0;
import M1.K0;
import M1.U0;
import Q1.j;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.ads.nativead.NativeAd;
import io.flutter.plugins.googlemobileads.FlutterPaidEventListener;
import java.util.ArrayList;
import java.util.List;
import p2.C2573a;

/* renamed from: com.google.android.gms.internal.ads.Bb  reason: case insensitive filesystem */
public final class C0701Bb extends NativeAd {

    /* renamed from: a  reason: collision with root package name */
    public final C1281j9 f8978a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f8979b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final Xi f8980c;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f8981d = new ArrayList();

    public C0701Bb(C1281j9 j9Var) {
        C0142h0 h0Var;
        L8 l8;
        this.f8978a = j9Var;
        Xi xi = null;
        try {
            List u6 = j9Var.u();
            if (u6 != null) {
                for (Object next : u6) {
                    if (next instanceof IBinder) {
                        l8 = B8.c4((IBinder) next);
                    } else {
                        l8 = null;
                    }
                    if (l8 != null) {
                        this.f8979b.add(new Xi(l8));
                    }
                }
            }
        } catch (RemoteException e4) {
            j.g("", e4);
        }
        try {
            List z3 = this.f8978a.z();
            if (z3 != null) {
                for (Object next2 : z3) {
                    if (next2 instanceof IBinder) {
                        h0Var = K0.c4((IBinder) next2);
                    } else {
                        h0Var = null;
                    }
                    if (h0Var != null) {
                        this.f8981d.add(new a(h0Var));
                    }
                }
            }
        } catch (RemoteException e6) {
            j.g("", e6);
        }
        try {
            L8 k5 = this.f8978a.k();
            if (k5 != null) {
                xi = new Xi(k5);
            }
        } catch (RemoteException e7) {
            j.g("", e7);
        }
        this.f8980c = xi;
        try {
            if (this.f8978a.d() != null) {
                new Sn(this.f8978a.d());
            }
        } catch (RemoteException e8) {
            j.g("", e8);
        }
    }

    public final void a() {
        try {
            this.f8978a.x();
        } catch (RemoteException e4) {
            j.g("", e4);
        }
    }

    public final String b() {
        try {
            return this.f8978a.n();
        } catch (RemoteException e4) {
            j.g("", e4);
            return null;
        }
    }

    public final String c() {
        try {
            return this.f8978a.a();
        } catch (RemoteException e4) {
            j.g("", e4);
            return null;
        }
    }

    public final String d() {
        try {
            return this.f8978a.s();
        } catch (RemoteException e4) {
            j.g("", e4);
            return null;
        }
    }

    public final String e() {
        try {
            return this.f8978a.o();
        } catch (RemoteException e4) {
            j.g("", e4);
            return null;
        }
    }

    public final Xi f() {
        return this.f8980c;
    }

    public final w g() {
        C0165t0 t0Var;
        try {
            t0Var = this.f8978a.f();
        } catch (RemoteException e4) {
            j.g("", e4);
            t0Var = null;
        }
        if (t0Var != null) {
            return new w(t0Var);
        }
        return null;
    }

    public final Double h() {
        try {
            double b6 = this.f8978a.b();
            if (b6 == -1.0d) {
                return null;
            }
            return Double.valueOf(b6);
        } catch (RemoteException e4) {
            j.g("", e4);
            return null;
        }
    }

    public final String i() {
        try {
            return this.f8978a.t();
        } catch (RemoteException e4) {
            j.g("", e4);
            return null;
        }
    }

    public final void j(FlutterPaidEventListener flutterPaidEventListener) {
        try {
            this.f8978a.R2(new U0(flutterPaidEventListener));
        } catch (RemoteException e4) {
            j.g("Failed to setOnPaidEventListener", e4);
        }
    }

    public final /* bridge */ /* synthetic */ C2573a k() {
        try {
            return this.f8978a.m();
        } catch (RemoteException e4) {
            j.g("", e4);
            return null;
        }
    }

    public final void recordEvent(Bundle bundle) {
        try {
            this.f8978a.l3(bundle);
        } catch (RemoteException e4) {
            j.g("Failed to record native event", e4);
        }
    }
}
