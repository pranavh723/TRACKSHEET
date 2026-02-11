package com.google.android.gms.internal.ads;

import M1.C0171w0;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.view.View;
import p2.C2573a;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.gn  reason: case insensitive filesystem */
public final class C1172gn extends E5 implements C1072eb {

    /* renamed from: r  reason: collision with root package name */
    public final Rm f14300r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C1216hn f14301s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1172gn(C1216hn hnVar, Rm rm) {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
        this.f14301s = hnVar;
        this.f14300r = rm;
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        C0798Pa pa;
        C1216hn hnVar = this.f14301s;
        Rm rm = this.f14300r;
        if (i6 == 1) {
            C2573a L12 = C2574b.L1(parcel.readStrongBinder());
            F5.b(parcel);
            hnVar.f14438d = (View) C2574b.j2(L12);
            ((C1346kn) rm.f11662c).a();
        } else if (i6 == 2) {
            String readString = parcel.readString();
            F5.b(parcel);
            ((C1346kn) rm.f11662c).Z0(0, readString);
        } else if (i6 == 3) {
            F5.b(parcel);
            q((C0171w0) F5.a(parcel, C0171w0.CREATOR));
        } else if (i6 != 4) {
            return false;
        } else {
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder == null) {
                pa = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd");
                if (queryLocalInterface instanceof C0798Pa) {
                    pa = (C0798Pa) queryLocalInterface;
                } else {
                    pa = new C0798Pa(readStrongBinder);
                }
            }
            F5.b(parcel);
            hnVar.f14439e = pa;
            ((C1346kn) rm.f11662c).a();
        }
        parcel2.writeNoException();
        return true;
    }

    public final void q(C0171w0 w0Var) {
        ((C1346kn) this.f14300r.f11662c).J0(w0Var);
    }
}
