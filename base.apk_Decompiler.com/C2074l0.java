package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import k3.C2382b;

/* renamed from: com.google.android.gms.internal.measurement.l0  reason: case insensitive filesystem */
public final class C2074l0 extends C2132x implements Q {

    /* renamed from: r  reason: collision with root package name */
    public final C2382b f18477r;

    public C2074l0(C2382b bVar) {
        super("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
        this.f18477r = bVar;
    }

    public final void E1(long j, Bundle bundle, String str, String str2) {
        this.f18477r.a(j, bundle, str, str2);
    }

    public final boolean N(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 == 1) {
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            long readLong = parcel.readLong();
            C2137y.d(parcel);
            E1(readLong, (Bundle) C2137y.a(parcel, Bundle.CREATOR), readString, readString2);
            parcel2.writeNoException();
            return true;
        } else if (i6 != 2) {
            return false;
        } else {
            int identityHashCode = System.identityHashCode(this.f18477r);
            parcel2.writeNoException();
            parcel2.writeInt(identityHashCode);
            return true;
        }
    }

    public final int c() {
        return System.identityHashCode(this.f18477r);
    }
}
