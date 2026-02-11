package com.google.android.gms.internal.ads;

import M1.C0163s0;
import M1.C0165t0;
import M1.g1;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.rh  reason: case insensitive filesystem */
public final class C1647rh extends E5 implements C0165t0 {

    /* renamed from: A  reason: collision with root package name */
    public final double f16263A;

    /* renamed from: r  reason: collision with root package name */
    public final String f16264r;

    /* renamed from: s  reason: collision with root package name */
    public final String f16265s;

    /* renamed from: t  reason: collision with root package name */
    public final String f16266t;

    /* renamed from: u  reason: collision with root package name */
    public final String f16267u;

    /* renamed from: v  reason: collision with root package name */
    public final List f16268v;

    /* renamed from: w  reason: collision with root package name */
    public final long f16269w;

    /* renamed from: x  reason: collision with root package name */
    public final String f16270x;

    /* renamed from: y  reason: collision with root package name */
    public final Tm f16271y;

    /* renamed from: z  reason: collision with root package name */
    public final Bundle f16272z;

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x008e, code lost:
        if (android.text.TextUtils.isEmpty(r3) != false) goto L_0x0090;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C1647rh(com.google.android.gms.internal.ads.C1700sq r3, java.lang.String r4, com.google.android.gms.internal.ads.Tm r5, com.google.android.gms.internal.ads.C1788uq r6, java.lang.String r7) {
        /*
            r2 = this;
            java.lang.String r0 = "com.google.android.gms.ads.internal.client.IResponseInfo"
            r2.<init>(r0)
            r0 = 0
            if (r3 != 0) goto L_0x000a
            r1 = r0
            goto L_0x000c
        L_0x000a:
            java.lang.String r1 = r3.f16598b0
        L_0x000c:
            r2.f16265s = r1
            r2.f16266t = r7
            if (r6 != 0) goto L_0x0014
            r7 = r0
            goto L_0x0016
        L_0x0014:
            java.lang.String r7 = r6.f17077b
        L_0x0016:
            r2.f16267u = r7
            java.lang.String r7 = "com.google.android.gms.ads.mediation.customevent.CustomEventAdapter"
            boolean r7 = r7.equals(r4)
            if (r7 != 0) goto L_0x0028
            java.lang.String r7 = "com.google.ads.mediation.customevent.CustomEventAdapter"
            boolean r7 = r7.equals(r4)
            if (r7 == 0) goto L_0x0032
        L_0x0028:
            if (r3 == 0) goto L_0x0032
            org.json.JSONObject r7 = r3.f16634v     // Catch:{ JSONException -> 0x0032 }
            java.lang.String r1 = "class_name"
            java.lang.String r0 = r7.getString(r1)     // Catch:{ JSONException -> 0x0032 }
        L_0x0032:
            if (r0 == 0) goto L_0x0035
            r4 = r0
        L_0x0035:
            r2.f16264r = r4
            java.util.List r4 = r5.f12011a
            r2.f16268v = r4
            r2.f16271y = r5
            if (r3 != 0) goto L_0x0042
            r3 = 0
            goto L_0x0044
        L_0x0042:
            double r3 = r3.f16643z0
        L_0x0044:
            r2.f16263A = r3
            L1.m r3 = L1.m.f2706B
            m2.a r3 = r3.j
            r3.getClass()
            long r3 = java.lang.System.currentTimeMillis()
            r0 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 / r0
            r2.f16269w = r3
            com.google.android.gms.internal.ads.D7 r3 = com.google.android.gms.internal.ads.H7.x6
            M1.r r4 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r5 = r4.f3038c
            java.lang.Object r3 = r5.a(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L_0x006f
            if (r6 == 0) goto L_0x006f
            android.os.Bundle r3 = r6.f17085k
            r2.f16272z = r3
            goto L_0x0076
        L_0x006f:
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            r2.f16272z = r3
        L_0x0076:
            com.google.android.gms.internal.ads.D7 r3 = com.google.android.gms.internal.ads.H7.X8
            com.google.android.gms.internal.ads.F7 r4 = r4.f3038c
            java.lang.Object r3 = r4.a(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L_0x0090
            if (r6 == 0) goto L_0x0090
            java.lang.String r3 = r6.f17084i
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 == 0) goto L_0x0092
        L_0x0090:
            java.lang.String r3 = ""
        L_0x0092:
            r2.f16270x = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1647rh.<init>(com.google.android.gms.internal.ads.sq, java.lang.String, com.google.android.gms.internal.ads.Tm, com.google.android.gms.internal.ads.uq, java.lang.String):void");
    }

    public static C0165t0 c4(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
        if (queryLocalInterface instanceof C0165t0) {
            return (C0165t0) queryLocalInterface;
        }
        return new C0163s0(iBinder);
    }

    public final Bundle b() {
        return this.f16272z;
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        switch (i6) {
            case 1:
                parcel2.writeNoException();
                parcel2.writeString(this.f16264r);
                return true;
            case 2:
                parcel2.writeNoException();
                parcel2.writeString(this.f16265s);
                return true;
            case 3:
                parcel2.writeNoException();
                parcel2.writeTypedList(this.f16268v);
                return true;
            case 4:
                g1 c2 = c();
                parcel2.writeNoException();
                F5.d(parcel2, c2);
                return true;
            case 5:
                parcel2.writeNoException();
                F5.d(parcel2, this.f16272z);
                return true;
            case 6:
                parcel2.writeNoException();
                parcel2.writeString(this.f16266t);
                return true;
            default:
                return false;
        }
    }

    public final g1 c() {
        Tm tm = this.f16271y;
        if (tm != null) {
            return tm.f12016f;
        }
        return null;
    }

    public final String d() {
        return this.f16265s;
    }

    public final String f() {
        return this.f16264r;
    }

    public final String g() {
        return this.f16266t;
    }

    public final List i() {
        return this.f16268v;
    }
}
