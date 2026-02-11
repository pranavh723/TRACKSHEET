package com.google.android.gms.internal.ads;

import M1.Y0;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

public final class D8 extends C2371a {
    public static final Parcelable.Creator<D8> CREATOR = new C1586q6(2);

    /* renamed from: A  reason: collision with root package name */
    public final boolean f9301A;

    /* renamed from: B  reason: collision with root package name */
    public final int f9302B;

    /* renamed from: r  reason: collision with root package name */
    public final int f9303r;

    /* renamed from: s  reason: collision with root package name */
    public final boolean f9304s;

    /* renamed from: t  reason: collision with root package name */
    public final int f9305t;

    /* renamed from: u  reason: collision with root package name */
    public final boolean f9306u;

    /* renamed from: v  reason: collision with root package name */
    public final int f9307v;

    /* renamed from: w  reason: collision with root package name */
    public final Y0 f9308w;

    /* renamed from: x  reason: collision with root package name */
    public final boolean f9309x;

    /* renamed from: y  reason: collision with root package name */
    public final int f9310y;

    /* renamed from: z  reason: collision with root package name */
    public final int f9311z;

    public D8(int i6, boolean z3, int i7, boolean z6, int i8, Y0 y02, boolean z7, int i9, int i10, boolean z8, int i11) {
        this.f9303r = i6;
        this.f9304s = z3;
        this.f9305t = i7;
        this.f9306u = z6;
        this.f9307v = i8;
        this.f9308w = y02;
        this.f9309x = z7;
        this.f9310y = i9;
        this.f9301A = z8;
        this.f9311z = i10;
        this.f9302B = i11;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.V(parcel, 1, 4);
        parcel.writeInt(this.f9303r);
        E1.V(parcel, 2, 4);
        parcel.writeInt(this.f9304s ? 1 : 0);
        E1.V(parcel, 3, 4);
        parcel.writeInt(this.f9305t);
        E1.V(parcel, 4, 4);
        parcel.writeInt(this.f9306u ? 1 : 0);
        E1.V(parcel, 5, 4);
        parcel.writeInt(this.f9307v);
        E1.K(parcel, 6, this.f9308w, i6);
        E1.V(parcel, 7, 4);
        parcel.writeInt(this.f9309x ? 1 : 0);
        E1.V(parcel, 8, 4);
        parcel.writeInt(this.f9310y);
        E1.V(parcel, 9, 4);
        parcel.writeInt(this.f9311z);
        E1.V(parcel, 10, 4);
        parcel.writeInt(this.f9301A ? 1 : 0);
        E1.V(parcel, 11, 4);
        parcel.writeInt(this.f9302B);
        E1.T(parcel, R6);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public D8(I1.c r15) {
        /*
            r14 = this;
            F1.z r0 = r15.f2360f
            if (r0 == 0) goto L_0x000b
            M1.Y0 r1 = new M1.Y0
            r1.<init>(r0)
        L_0x0009:
            r8 = r1
            goto L_0x000d
        L_0x000b:
            r1 = 0
            goto L_0x0009
        L_0x000d:
            int r10 = r15.f2357c
            r11 = 0
            r3 = 4
            boolean r4 = r15.f2355a
            int r5 = r15.f2356b
            boolean r6 = r15.f2358d
            int r7 = r15.f2359e
            boolean r9 = r15.f2361g
            r12 = 0
            r13 = 0
            r2 = r14
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.D8.<init>(I1.c):void");
    }
}
