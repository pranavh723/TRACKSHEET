package g;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.a;
import n5.h;

/* renamed from: g.a  reason: case insensitive filesystem */
public final class C2282a implements Parcelable {
    public static final Parcelable.Creator<C2282a> CREATOR = new a(15);

    /* renamed from: r  reason: collision with root package name */
    public final int f19493r;

    /* renamed from: s  reason: collision with root package name */
    public final Intent f19494s;

    public C2282a(int i6, Intent intent) {
        this.f19493r = i6;
        this.f19494s = intent;
    }

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ActivityResult{resultCode=");
        int i6 = this.f19493r;
        if (i6 == -1) {
            str = "RESULT_OK";
        } else if (i6 != 0) {
            str = String.valueOf(i6);
        } else {
            str = "RESULT_CANCELED";
        }
        sb.append(str);
        sb.append(", data=");
        sb.append(this.f19494s);
        sb.append('}');
        return sb.toString();
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int i7;
        h.e("dest", parcel);
        parcel.writeInt(this.f19493r);
        Intent intent = this.f19494s;
        if (intent == null) {
            i7 = 0;
        } else {
            i7 = 1;
        }
        parcel.writeInt(i7);
        if (intent != null) {
            intent.writeToParcel(parcel, i6);
        }
    }
}
