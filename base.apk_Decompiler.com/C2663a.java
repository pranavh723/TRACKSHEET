package t2;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;
import n.C2477s;

/* renamed from: t2.a  reason: case insensitive filesystem */
public abstract class C2663a {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f21523a = 0;

    static {
        C2663a.class.getClassLoader();
    }

    public static Parcelable a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }

    public static void b(Parcel parcel) {
        int dataAvail = parcel.dataAvail();
        if (dataAvail > 0) {
            throw new BadParcelableException(C2477s.c(dataAvail, "Parcel data not fully consumed, unread size: "));
        }
    }
}
