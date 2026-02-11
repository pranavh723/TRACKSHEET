package v0;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: v0.c  reason: case insensitive filesystem */
public final class C2733c implements C2734d {

    /* renamed from: r  reason: collision with root package name */
    public IBinder f22013r;

    public final IBinder asBinder() {
        return this.f22013r;
    }

    public final void w1(String[] strArr) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(C2734d.f22014o);
            obtain.writeStringArray(strArr);
            this.f22013r.transact(1, obtain, (Parcel) null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
