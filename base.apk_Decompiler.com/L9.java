package com.google.android.gms.internal.ads;

import N0.h;

public final class L9 extends E5 {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f10651r = 1;

    /* renamed from: s  reason: collision with root package name */
    public final Object f10652s;

    public L9(h hVar) {
        super("com.google.android.gms.ads.measurement.IAppMeasurementProxy");
        this.f10652s = hVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v43, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: android.app.Activity} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b4(int r12, android.os.Parcel r13, android.os.Parcel r14) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.f10652s
            r1 = 0
            r2 = 1
            int r3 = r11.f10651r
            switch(r3) {
                case 0: goto L_0x027d;
                default: goto L_0x0009;
            }
        L_0x0009:
            r3 = 500(0x1f4, double:2.47E-321)
            r5 = 0
            N0.h r0 = (N0.h) r0
            switch(r12) {
                case 1: goto L_0x0258;
                case 2: goto L_0x022b;
                case 3: goto L_0x0201;
                case 4: goto L_0x01d0;
                case 5: goto L_0x01ac;
                case 6: goto L_0x0195;
                case 7: goto L_0x0176;
                case 8: goto L_0x014f;
                case 9: goto L_0x0134;
                case 10: goto L_0x0112;
                case 11: goto L_0x00f2;
                case 12: goto L_0x00e2;
                case 13: goto L_0x00c7;
                case 14: goto L_0x00ab;
                case 15: goto L_0x0074;
                case 16: goto L_0x0054;
                case 17: goto L_0x0034;
                case 18: goto L_0x0027;
                case 19: goto L_0x0013;
                default: goto L_0x0011;
            }
        L_0x0011:
            goto L_0x027c
        L_0x0013:
            android.os.Parcelable$Creator r12 = android.os.Bundle.CREATOR
            android.os.Parcelable r12 = com.google.android.gms.internal.ads.F5.a(r13, r12)
            android.os.Bundle r12 = (android.os.Bundle) r12
            com.google.android.gms.internal.ads.F5.b(r13)
            r0.getClass()
            r14.writeNoException()
        L_0x0024:
            r1 = r2
            goto L_0x027c
        L_0x0027:
            java.lang.Object r12 = r0.f3354r
            com.google.android.gms.internal.measurement.o0 r12 = (com.google.android.gms.internal.measurement.C2089o0) r12
            java.lang.String r12 = r12.f18507f
            r14.writeNoException()
            r14.writeString(r12)
            goto L_0x0024
        L_0x0034:
            java.lang.Object r12 = r0.f3354r
            com.google.android.gms.internal.measurement.o0 r12 = (com.google.android.gms.internal.measurement.C2089o0) r12
            r12.getClass()
            com.google.android.gms.internal.measurement.G r13 = new com.google.android.gms.internal.measurement.G
            r13.<init>()
            com.google.android.gms.internal.measurement.g0 r0 = new com.google.android.gms.internal.measurement.g0
            r1 = 4
            r0.<init>(r12, r13, r1)
            r12.c(r0)
            java.lang.String r12 = r13.O(r3)
            r14.writeNoException()
            r14.writeString(r12)
            goto L_0x0024
        L_0x0054:
            java.lang.Object r12 = r0.f3354r
            com.google.android.gms.internal.measurement.o0 r12 = (com.google.android.gms.internal.measurement.C2089o0) r12
            r12.getClass()
            com.google.android.gms.internal.measurement.G r13 = new com.google.android.gms.internal.measurement.G
            r13.<init>()
            com.google.android.gms.internal.measurement.g0 r0 = new com.google.android.gms.internal.measurement.g0
            r1 = 3
            r0.<init>(r12, r13, r1)
            r12.c(r0)
            java.lang.String r12 = r13.O(r3)
            r14.writeNoException()
            r14.writeString(r12)
            goto L_0x0024
        L_0x0074:
            android.os.IBinder r12 = r13.readStrongBinder()
            p2.a r12 = p2.C2574b.L1(r12)
            java.lang.String r1 = r13.readString()
            java.lang.String r3 = r13.readString()
            com.google.android.gms.internal.ads.F5.b(r13)
            if (r12 == 0) goto L_0x0090
            java.lang.Object r12 = p2.C2574b.j2(r12)
            r5 = r12
            android.app.Activity r5 = (android.app.Activity) r5
        L_0x0090:
            r0.getClass()
            com.google.android.gms.internal.measurement.W r12 = com.google.android.gms.internal.measurement.W.b(r5)
            java.lang.Object r13 = r0.f3354r
            com.google.android.gms.internal.measurement.o0 r13 = (com.google.android.gms.internal.measurement.C2089o0) r13
            r13.getClass()
            com.google.android.gms.internal.measurement.Z r0 = new com.google.android.gms.internal.measurement.Z
            r0.<init>((com.google.android.gms.internal.measurement.C2089o0) r13, (com.google.android.gms.internal.measurement.W) r12, (java.lang.String) r1, (java.lang.String) r3)
            r13.c(r0)
            r14.writeNoException()
            goto L_0x0024
        L_0x00ab:
            java.lang.String r12 = r13.readString()
            com.google.android.gms.internal.ads.F5.b(r13)
            java.lang.Object r13 = r0.f3354r
            com.google.android.gms.internal.measurement.o0 r13 = (com.google.android.gms.internal.measurement.C2089o0) r13
            r13.getClass()
            com.google.android.gms.internal.measurement.a0 r0 = new com.google.android.gms.internal.measurement.a0
            r1 = 2
            r0.<init>(r13, r12, r1)
            r13.c(r0)
            r14.writeNoException()
            goto L_0x0024
        L_0x00c7:
            java.lang.String r12 = r13.readString()
            com.google.android.gms.internal.ads.F5.b(r13)
            java.lang.Object r13 = r0.f3354r
            com.google.android.gms.internal.measurement.o0 r13 = (com.google.android.gms.internal.measurement.C2089o0) r13
            r13.getClass()
            com.google.android.gms.internal.measurement.a0 r0 = new com.google.android.gms.internal.measurement.a0
            r0.<init>(r13, r12, r2)
            r13.c(r0)
            r14.writeNoException()
            goto L_0x0024
        L_0x00e2:
            java.lang.Object r12 = r0.f3354r
            com.google.android.gms.internal.measurement.o0 r12 = (com.google.android.gms.internal.measurement.C2089o0) r12
            long r12 = r12.g()
            r14.writeNoException()
            r14.writeLong(r12)
            goto L_0x0024
        L_0x00f2:
            java.lang.Object r12 = r0.f3354r
            com.google.android.gms.internal.measurement.o0 r12 = (com.google.android.gms.internal.measurement.C2089o0) r12
            r12.getClass()
            com.google.android.gms.internal.measurement.G r13 = new com.google.android.gms.internal.measurement.G
            r13.<init>()
            com.google.android.gms.internal.measurement.g0 r0 = new com.google.android.gms.internal.measurement.g0
            r0.<init>(r12, r13, r1)
            r12.c(r0)
            java.lang.String r12 = r13.O(r3)
            r14.writeNoException()
            r14.writeString(r12)
            goto L_0x0024
        L_0x0112:
            java.lang.Object r12 = r0.f3354r
            com.google.android.gms.internal.measurement.o0 r12 = (com.google.android.gms.internal.measurement.C2089o0) r12
            r12.getClass()
            com.google.android.gms.internal.measurement.G r13 = new com.google.android.gms.internal.measurement.G
            r13.<init>()
            com.google.android.gms.internal.measurement.g0 r0 = new com.google.android.gms.internal.measurement.g0
            r0.<init>(r12, r13, r2)
            r12.c(r0)
            r0 = 50
            java.lang.String r12 = r13.O(r0)
            r14.writeNoException()
            r14.writeString(r12)
            goto L_0x0024
        L_0x0134:
            java.lang.String r12 = r13.readString()
            java.lang.String r1 = r13.readString()
            com.google.android.gms.internal.ads.F5.b(r13)
            java.lang.Object r13 = r0.f3354r
            com.google.android.gms.internal.measurement.o0 r13 = (com.google.android.gms.internal.measurement.C2089o0) r13
            java.util.List r12 = r13.f(r12, r1)
            r14.writeNoException()
            r14.writeList(r12)
            goto L_0x0024
        L_0x014f:
            java.lang.String r12 = r13.readString()
            java.lang.String r1 = r13.readString()
            android.os.Parcelable$Creator r3 = android.os.Bundle.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.ads.F5.a(r13, r3)
            android.os.Bundle r3 = (android.os.Bundle) r3
            com.google.android.gms.internal.ads.F5.b(r13)
            java.lang.Object r13 = r0.f3354r
            com.google.android.gms.internal.measurement.o0 r13 = (com.google.android.gms.internal.measurement.C2089o0) r13
            r13.getClass()
            com.google.android.gms.internal.measurement.Z r0 = new com.google.android.gms.internal.measurement.Z
            r0.<init>((com.google.android.gms.internal.measurement.C2089o0) r13, (java.lang.String) r12, (java.lang.String) r1, (android.os.Bundle) r3)
            r13.c(r0)
            r14.writeNoException()
            goto L_0x0024
        L_0x0176:
            android.os.Parcelable$Creator r12 = android.os.Bundle.CREATOR
            android.os.Parcelable r12 = com.google.android.gms.internal.ads.F5.a(r13, r12)
            android.os.Bundle r12 = (android.os.Bundle) r12
            com.google.android.gms.internal.ads.F5.b(r13)
            java.lang.Object r13 = r0.f3354r
            com.google.android.gms.internal.measurement.o0 r13 = (com.google.android.gms.internal.measurement.C2089o0) r13
            r13.getClass()
            com.google.android.gms.internal.measurement.Y r0 = new com.google.android.gms.internal.measurement.Y
            r0.<init>(r13, r12, r1)
            r13.c(r0)
            r14.writeNoException()
            goto L_0x0024
        L_0x0195:
            java.lang.String r12 = r13.readString()
            com.google.android.gms.internal.ads.F5.b(r13)
            java.lang.Object r13 = r0.f3354r
            com.google.android.gms.internal.measurement.o0 r13 = (com.google.android.gms.internal.measurement.C2089o0) r13
            int r12 = r13.b(r12)
            r14.writeNoException()
            r14.writeInt(r12)
            goto L_0x0024
        L_0x01ac:
            java.lang.String r12 = r13.readString()
            java.lang.String r3 = r13.readString()
            java.lang.ClassLoader r4 = com.google.android.gms.internal.ads.F5.f9578a
            int r4 = r13.readInt()
            if (r4 == 0) goto L_0x01bd
            r1 = r2
        L_0x01bd:
            com.google.android.gms.internal.ads.F5.b(r13)
            java.lang.Object r13 = r0.f3354r
            com.google.android.gms.internal.measurement.o0 r13 = (com.google.android.gms.internal.measurement.C2089o0) r13
            java.util.Map r12 = r13.a(r12, r3, r1)
            r14.writeNoException()
            r14.writeMap(r12)
            goto L_0x0024
        L_0x01d0:
            r12 = r5
            java.lang.String r5 = r13.readString()
            java.lang.String r6 = r13.readString()
            android.os.IBinder r1 = r13.readStrongBinder()
            p2.a r1 = p2.C2574b.L1(r1)
            com.google.android.gms.internal.ads.F5.b(r13)
            if (r1 == 0) goto L_0x01ea
            java.lang.Object r12 = p2.C2574b.j2(r1)
        L_0x01ea:
            r7 = r12
            java.lang.Object r12 = r0.f3354r
            r4 = r12
            com.google.android.gms.internal.measurement.o0 r4 = (com.google.android.gms.internal.measurement.C2089o0) r4
            r4.getClass()
            com.google.android.gms.internal.measurement.X r3 = new com.google.android.gms.internal.measurement.X
            r8 = 1
            r3.<init>((com.google.android.gms.internal.measurement.C2089o0) r4, (java.lang.String) r5, (java.lang.String) r6, (java.lang.Object) r7, (boolean) r8)
            r4.c(r3)
            r14.writeNoException()
            goto L_0x0024
        L_0x0201:
            java.lang.String r7 = r13.readString()
            java.lang.String r8 = r13.readString()
            android.os.Parcelable$Creator r12 = android.os.Bundle.CREATOR
            android.os.Parcelable r12 = com.google.android.gms.internal.ads.F5.a(r13, r12)
            r9 = r12
            android.os.Bundle r9 = (android.os.Bundle) r9
            com.google.android.gms.internal.ads.F5.b(r13)
            java.lang.Object r12 = r0.f3354r
            r6 = r12
            com.google.android.gms.internal.measurement.o0 r6 = (com.google.android.gms.internal.measurement.C2089o0) r6
            r6.getClass()
            com.google.android.gms.internal.measurement.X r5 = new com.google.android.gms.internal.measurement.X
            r10 = 1
            r5.<init>((com.google.android.gms.internal.measurement.C2089o0) r6, (java.lang.String) r7, (java.lang.String) r8, (android.os.Bundle) r9, (boolean) r10)
            r6.c(r5)
            r14.writeNoException()
            goto L_0x0024
        L_0x022b:
            android.os.Parcelable$Creator r12 = android.os.Bundle.CREATOR
            android.os.Parcelable r12 = com.google.android.gms.internal.ads.F5.a(r13, r12)
            android.os.Bundle r12 = (android.os.Bundle) r12
            com.google.android.gms.internal.ads.F5.b(r13)
            java.lang.Object r13 = r0.f3354r
            com.google.android.gms.internal.measurement.o0 r13 = (com.google.android.gms.internal.measurement.C2089o0) r13
            r13.getClass()
            com.google.android.gms.internal.measurement.G r0 = new com.google.android.gms.internal.measurement.G
            r0.<init>()
            com.google.android.gms.internal.measurement.e0 r1 = new com.google.android.gms.internal.measurement.e0
            r1.<init>((com.google.android.gms.internal.measurement.C2089o0) r13, (android.os.Bundle) r12, (com.google.android.gms.internal.measurement.G) r0)
            r13.c(r1)
            r12 = 5000(0x1388, double:2.4703E-320)
            android.os.Bundle r12 = r0.R(r12)
            r14.writeNoException()
            com.google.android.gms.internal.ads.F5.d(r14, r12)
            goto L_0x0024
        L_0x0258:
            android.os.Parcelable$Creator r12 = android.os.Bundle.CREATOR
            android.os.Parcelable r12 = com.google.android.gms.internal.ads.F5.a(r13, r12)
            android.os.Bundle r12 = (android.os.Bundle) r12
            com.google.android.gms.internal.ads.F5.b(r13)
            java.lang.Object r13 = r0.f3354r
            com.google.android.gms.internal.measurement.o0 r13 = (com.google.android.gms.internal.measurement.C2089o0) r13
            r13.getClass()
            com.google.android.gms.internal.measurement.G r0 = new com.google.android.gms.internal.measurement.G
            r0.<init>()
            com.google.android.gms.internal.measurement.e0 r1 = new com.google.android.gms.internal.measurement.e0
            r1.<init>((com.google.android.gms.internal.measurement.C2089o0) r13, (android.os.Bundle) r12, (com.google.android.gms.internal.measurement.G) r0)
            r13.c(r1)
            r14.writeNoException()
            goto L_0x0024
        L_0x027c:
            return r1
        L_0x027d:
            if (r12 != r2) goto L_0x0290
            android.os.Parcelable$Creator r12 = android.os.ParcelFileDescriptor.CREATOR
            android.os.Parcelable r12 = com.google.android.gms.internal.ads.F5.a(r13, r12)
            android.os.ParcelFileDescriptor r12 = (android.os.ParcelFileDescriptor) r12
            com.google.android.gms.internal.ads.F5.b(r13)
            com.google.android.gms.internal.ads.Fd r0 = (com.google.android.gms.internal.ads.C0731Fd) r0
            r0.b(r12)
            r1 = r2
        L_0x0290:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.L9.b4(int, android.os.Parcel, android.os.Parcel):boolean");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public L9(C0731Fd fd) {
        super("com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheCallback");
        this.f10652s = fd;
    }
}
