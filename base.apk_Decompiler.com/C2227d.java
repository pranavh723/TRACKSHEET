package d;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.a;

/* renamed from: d.d  reason: case insensitive filesystem */
public class C2227d implements Parcelable {
    public static final Parcelable.Creator<C2227d> CREATOR = new a(11);

    /* renamed from: r  reason: collision with root package name */
    public C2225b f19149r;

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        synchronized (this) {
            try {
                if (this.f19149r == null) {
                    this.f19149r = new C2226c(this);
                }
                parcel.writeStrongBinder(this.f19149r.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(int i6, Bundle bundle) {
    }
}
