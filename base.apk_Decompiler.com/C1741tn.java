package com.google.android.gms.internal.ads;

import M1.C0171w0;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.tn  reason: case insensitive filesystem */
public final class C1741tn extends E5 implements C1248ib {

    /* renamed from: r  reason: collision with root package name */
    public final Rm f16784r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C1216hn f16785s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1741tn(C1216hn hnVar, Rm rm) {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
        this.f16785s = hnVar;
        this.f16784r = rm;
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        C0826Ta ta;
        Rm rm = this.f16784r;
        if (i6 == 1) {
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder == null) {
                ta = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
                if (queryLocalInterface instanceof C0826Ta) {
                    ta = (C0826Ta) queryLocalInterface;
                } else {
                    ta = new C0819Sa(readStrongBinder);
                }
            }
            F5.b(parcel);
            this.f16785s.f14438d = ta;
            ((C1346kn) rm.f11662c).a();
        } else if (i6 == 2) {
            String readString = parcel.readString();
            F5.b(parcel);
            ((C1346kn) rm.f11662c).Z0(0, readString);
        } else if (i6 != 3) {
            return false;
        } else {
            F5.b(parcel);
            q((C0171w0) F5.a(parcel, C0171w0.CREATOR));
        }
        parcel2.writeNoException();
        return true;
    }

    public final void q(C0171w0 w0Var) {
        ((C1346kn) this.f16784r.f11662c).J0(w0Var);
    }
}
