package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.ArrayList;

public abstract class G8 extends E5 implements H8 {
    public static H8 c4(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
        if (queryLocalInterface instanceof H8) {
            return (H8) queryLocalInterface;
        }
        return new F8(iBinder);
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 == 2) {
            parcel2.writeNoException();
            parcel2.writeString(((C1983z8) this).f17979r);
            return true;
        } else if (i6 != 3) {
            return false;
        } else {
            ArrayList arrayList = ((C1983z8) this).f17981t;
            parcel2.writeNoException();
            parcel2.writeList(arrayList);
            return true;
        }
    }
}
