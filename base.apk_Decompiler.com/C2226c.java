package d;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: d.c  reason: case insensitive filesystem */
public final class C2226c extends Binder implements C2225b {

    /* renamed from: s  reason: collision with root package name */
    public static final /* synthetic */ int f19147s = 0;

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ C2227d f19148r;

    public C2226c(C2227d dVar) {
        this.f19148r = dVar;
        attachInterface(this, C2225b.f19146n);
    }

    public final boolean onTransact(int i6, Parcel parcel, Parcel parcel2, int i7) {
        Object obj;
        String str = C2225b.f19146n;
        if (i6 >= 1 && i6 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i6 == 1598968902) {
            parcel2.writeString(str);
            return true;
        } else if (i6 != 1) {
            return super.onTransact(i6, parcel, parcel2, i7);
        } else {
            int readInt = parcel.readInt();
            Parcelable.Creator creator = Bundle.CREATOR;
            if (parcel.readInt() != 0) {
                obj = creator.createFromParcel(parcel);
            } else {
                obj = null;
            }
            this.f19148r.a(readInt, (Bundle) obj);
            return true;
        }
    }

    public final IBinder asBinder() {
        return this;
    }
}
