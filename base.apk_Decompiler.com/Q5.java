package com.google.android.gms.internal.ads;

import G1.f;
import M1.Q;
import android.os.Parcel;

public final class Q5 extends E5 implements Q {

    /* renamed from: s  reason: collision with root package name */
    public static final /* synthetic */ int f11483s = 0;

    /* renamed from: r  reason: collision with root package name */
    public final f f11484r;

    public Q5(f fVar) {
        super("com.google.android.gms.ads.internal.client.IAppEventListener");
        this.f11484r = fVar;
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            return false;
        }
        String readString = parcel.readString();
        String readString2 = parcel.readString();
        F5.b(parcel);
        r2(readString, readString2);
        parcel2.writeNoException();
        return true;
    }

    public final void r2(String str, String str2) {
        this.f11484r.onAppEvent(str, str2);
    }
}
