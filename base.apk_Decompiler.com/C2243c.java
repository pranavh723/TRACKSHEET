package e2;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.b;

/* renamed from: e2.c  reason: case insensitive filesystem */
public final class C2243c implements Parcelable.Creator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f19344a;

    public /* synthetic */ C2243c(int i6) {
        this.f19344a = i6;
    }

    public final Object createFromParcel(Parcel parcel) {
        switch (this.f19344a) {
            case 0:
                int O6 = b.O(parcel);
                Intent intent = null;
                while (parcel.dataPosition() < O6) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 1) {
                        b.J(parcel, readInt);
                    } else {
                        intent = (Intent) b.h(parcel, readInt, Intent.CREATOR);
                    }
                }
                b.q(parcel, O6);
                return new C2241a(intent);
            default:
                return new g(parcel.readStrongBinder());
        }
    }

    public final /* synthetic */ Object[] newArray(int i6) {
        switch (this.f19344a) {
            case 0:
                return new C2241a[i6];
            default:
                return new g[i6];
        }
    }
}
