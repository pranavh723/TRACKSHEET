package com.google.android.gms.internal.measurement;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.measurement.x  reason: case insensitive filesystem */
public abstract class C2132x extends Binder implements IInterface {
    public C2132x(String str) {
        attachInterface(this, str);
    }

    public abstract boolean N(int i6, Parcel parcel, Parcel parcel2);

    public IBinder asBinder() {
        return this;
    }

    public boolean onTransact(int i6, Parcel parcel, Parcel parcel2, int i7) {
        if (i6 <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i6, parcel, parcel2, i7)) {
            return true;
        }
        return N(i6, parcel, parcel2);
    }
}
