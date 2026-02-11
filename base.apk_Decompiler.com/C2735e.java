package v0;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: v0.e  reason: case insensitive filesystem */
public final class C2735e implements C2736f {

    /* renamed from: r  reason: collision with root package name */
    public IBinder f22015r;

    public final void G3(C2734d dVar, int i6) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(C2736f.f22016p);
            obtain.writeStrongInterface(dVar);
            obtain.writeInt(i6);
            this.f22015r.transact(2, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final int X3(C2734d dVar, String str) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(C2736f.f22016p);
            obtain.writeStrongInterface(dVar);
            obtain.writeString(str);
            this.f22015r.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final IBinder asBinder() {
        return this.f22015r;
    }

    public final void s3(int i6, String[] strArr) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(C2736f.f22016p);
            obtain.writeInt(i6);
            obtain.writeStringArray(strArr);
            this.f22015r.transact(3, obtain, (Parcel) null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
