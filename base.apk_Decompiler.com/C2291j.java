package g;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.a;
import n5.h;

/* renamed from: g.j  reason: case insensitive filesystem */
public final class C2291j implements Parcelable {
    public static final Parcelable.Creator<C2291j> CREATOR = new a(16);

    /* renamed from: r  reason: collision with root package name */
    public final IntentSender f19513r;

    /* renamed from: s  reason: collision with root package name */
    public final Intent f19514s;

    /* renamed from: t  reason: collision with root package name */
    public final int f19515t;

    /* renamed from: u  reason: collision with root package name */
    public final int f19516u;

    public C2291j(IntentSender intentSender, Intent intent, int i6, int i7) {
        this.f19513r = intentSender;
        this.f19514s = intent;
        this.f19515t = i6;
        this.f19516u = i7;
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        h.e("dest", parcel);
        parcel.writeParcelable(this.f19513r, i6);
        parcel.writeParcelable(this.f19514s, i6);
        parcel.writeInt(this.f19515t);
        parcel.writeInt(this.f19516u);
    }
}
