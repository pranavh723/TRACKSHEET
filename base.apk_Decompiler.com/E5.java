package com.google.android.gms.internal.ads;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

public abstract class E5 extends Binder implements IInterface {
    public E5(String str) {
        attachInterface(this, str);
    }

    public IBinder asBinder() {
        return this;
    }

    public abstract boolean b4(int i6, Parcel parcel, Parcel parcel2);

    public boolean onTransact(int i6, Parcel parcel, Parcel parcel2, int i7) {
        if (i6 <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i6, parcel, parcel2, i7)) {
            return true;
        }
        return b4(i6, parcel, parcel2);
    }
}
