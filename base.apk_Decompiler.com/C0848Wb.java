package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;
import java.util.Map;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.Wb  reason: case insensitive filesystem */
public final class C0848Wb extends C2371a {
    public static final Parcelable.Creator<C0848Wb> CREATOR = new C1586q6(9);

    /* renamed from: r  reason: collision with root package name */
    public final View f12570r;

    /* renamed from: s  reason: collision with root package name */
    public final Map f12571s;

    public C0848Wb(IBinder iBinder, IBinder iBinder2) {
        this.f12570r = (View) C2574b.j2(C2574b.L1(iBinder));
        this.f12571s = (Map) C2574b.j2(C2574b.L1(iBinder2));
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.I(parcel, 1, new C2574b(this.f12570r));
        E1.I(parcel, 2, new C2574b(this.f12571s));
        E1.T(parcel, R6);
    }
}
