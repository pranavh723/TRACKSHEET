package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.md  reason: case insensitive filesystem */
public abstract class C1424md extends E5 implements C1468nd {

    /* renamed from: r  reason: collision with root package name */
    public static final /* synthetic */ int f15214r = 0;

    /* JADX WARNING: type inference failed for: r2v0 */
    /* JADX WARNING: type inference failed for: r2v1, types: [com.google.android.gms.internal.ads.kd] */
    /* JADX WARNING: type inference failed for: r2v3 */
    /* JADX WARNING: type inference failed for: r2v6, types: [android.view.View] */
    /* JADX WARNING: type inference failed for: r2v25 */
    /* JADX WARNING: type inference failed for: r2v26 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b4(int r9, android.os.Parcel r10, android.os.Parcel r11) {
        /*
            r8 = this;
            r0 = 0
            r1 = 1
            r2 = 0
            switch(r9) {
                case 1: goto L_0x023c;
                case 2: goto L_0x01c8;
                case 3: goto L_0x01b0;
                case 4: goto L_0x019f;
                case 5: goto L_0x017c;
                case 6: goto L_0x0159;
                case 7: goto L_0x0140;
                case 8: goto L_0x012b;
                case 9: goto L_0x0108;
                case 10: goto L_0x00e5;
                case 11: goto L_0x0007;
                default: goto L_0x0006;
            }
        L_0x0006:
            return r0
        L_0x0007:
            android.os.IBinder r9 = r10.readStrongBinder()
            p2.a r9 = p2.C2574b.L1(r9)
            android.os.IBinder r3 = r10.readStrongBinder()
            p2.a r3 = p2.C2574b.L1(r3)
            java.lang.String r4 = r10.readString()
            android.os.IBinder r5 = r10.readStrongBinder()
            p2.a r5 = p2.C2574b.L1(r5)
            com.google.android.gms.internal.ads.F5.b(r10)
            r10 = r8
            W1.j r10 = (W1.C0436j) r10
            com.google.android.gms.internal.ads.D7 r6 = com.google.android.gms.internal.ads.H7.A9
            M1.r r7 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r7 = r7.f3038c
            java.lang.Object r6 = r7.a(r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 != 0) goto L_0x0042
            p2.b r9 = new p2.b
            r9.<init>(r2)
            goto L_0x00c6
        L_0x0042:
            java.lang.Object r9 = p2.C2574b.j2(r9)
            android.content.Context r9 = (android.content.Context) r9
            java.lang.Object r2 = p2.C2574b.j2(r3)
            r.g r2 = (r.g) r2
            java.lang.Object r3 = p2.C2574b.j2(r5)
            r.a r3 = (r.C2614a) r3
            com.google.android.gms.internal.ads.V7 r5 = r10.f6319V
            r5.getClass()
            if (r9 == 0) goto L_0x00dd
            boolean r6 = android.text.TextUtils.isEmpty(r4)
            if (r6 != 0) goto L_0x00d5
            if (r2 == 0) goto L_0x00cd
            r5.f12366l = r9
            r5.f12363h = r4
            com.google.android.gms.internal.ads.U7 r9 = new com.google.android.gms.internal.ads.U7
            com.google.android.gms.internal.ads.bl r4 = r5.f12359d
            r9.<init>(r5, r3, r4)
            r5.f12361f = r9
            com.google.android.gms.internal.measurement.D0 r9 = r2.c(r9)
            r5.f12362g = r9
            if (r9 != 0) goto L_0x007d
            java.lang.String r9 = "CustomTabsClient failed to create new session."
            Q1.j.f(r9)
        L_0x007d:
            android.util.Pair r9 = new android.util.Pair
            java.lang.String r2 = "pe"
            java.lang.String r3 = "pact_init"
            r9.<init>(r2, r3)
            android.util.Pair[] r9 = new android.util.Pair[]{r9}
            java.lang.String r2 = "pact_action"
            com.google.android.gms.internal.measurement.E1.W(r4, r2, r9)
            com.google.android.gms.internal.ads.J3 r9 = com.google.android.gms.internal.ads.C1500o8.f15515d
            java.lang.Object r9 = r9.p()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L_0x00ab
            W1.D r9 = r10.f6320W
            monitor-enter(r9)
            r9.c(r1)     // Catch:{ all -> 0x00a8 }
            r9.c(r0)     // Catch:{ all -> 0x00a8 }
            monitor-exit(r9)
            goto L_0x00ab
        L_0x00a8:
            r10 = move-exception
            monitor-exit(r9)     // Catch:{ all -> 0x00a8 }
            throw r10
        L_0x00ab:
            com.google.android.gms.internal.ads.J3 r9 = com.google.android.gms.internal.ads.C1500o8.f15513b
            java.lang.Object r9 = r9.p()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L_0x00be
            W1.z r9 = r10.f6321X
            r9.b()
        L_0x00be:
            com.google.android.gms.internal.measurement.D0 r9 = r5.f12362g
            p2.b r10 = new p2.b
            r10.<init>(r9)
            r9 = r10
        L_0x00c6:
            r11.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r11, r9)
            return r1
        L_0x00cd:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "CustomTabsClient parameter is null"
            r9.<init>(r10)
            throw r9
        L_0x00d5:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "Origin parameter is empty or null"
            r9.<init>(r10)
            throw r9
        L_0x00dd:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "App Context parameter is null"
            r9.<init>(r10)
            throw r9
        L_0x00e5:
            android.os.Parcelable$Creator r9 = android.net.Uri.CREATOR
            java.util.ArrayList r9 = r10.createTypedArrayList(r9)
            android.os.IBinder r0 = r10.readStrongBinder()
            p2.a r0 = p2.C2574b.L1(r0)
            android.os.IBinder r2 = r10.readStrongBinder()
            com.google.android.gms.internal.ads.Tb r2 = com.google.android.gms.internal.ads.C0820Sb.c4(r2)
            com.google.android.gms.internal.ads.F5.b(r10)
            r10 = r8
            W1.j r10 = (W1.C0436j) r10
            r10.g4(r9, r0, r2, r1)
            r11.writeNoException()
            return r1
        L_0x0108:
            android.os.Parcelable$Creator r9 = android.net.Uri.CREATOR
            java.util.ArrayList r9 = r10.createTypedArrayList(r9)
            android.os.IBinder r0 = r10.readStrongBinder()
            p2.a r0 = p2.C2574b.L1(r0)
            android.os.IBinder r2 = r10.readStrongBinder()
            com.google.android.gms.internal.ads.Tb r2 = com.google.android.gms.internal.ads.C0820Sb.c4(r2)
            com.google.android.gms.internal.ads.F5.b(r10)
            r10 = r8
            W1.j r10 = (W1.C0436j) r10
            r10.h4(r9, r0, r2, r1)
            r11.writeNoException()
            return r1
        L_0x012b:
            android.os.IBinder r9 = r10.readStrongBinder()
            p2.a r9 = p2.C2574b.L1(r9)
            com.google.android.gms.internal.ads.F5.b(r10)
            r10 = r8
            W1.j r10 = (W1.C0436j) r10
            r10.c0(r9)
            r11.writeNoException()
            return r1
        L_0x0140:
            android.os.Parcelable$Creator<com.google.android.gms.internal.ads.Wb> r9 = com.google.android.gms.internal.ads.C0848Wb.CREATOR
            android.os.Parcelable r9 = com.google.android.gms.internal.ads.F5.a(r10, r9)
            com.google.android.gms.internal.ads.Wb r9 = (com.google.android.gms.internal.ads.C0848Wb) r9
            com.google.android.gms.internal.ads.F5.b(r10)
            r10 = r8
            W1.j r10 = (W1.C0436j) r10
            r10.f6329z = r9
            com.google.android.gms.internal.ads.Mq r9 = r10.f6326w
            r9.b(r1)
            r11.writeNoException()
            return r1
        L_0x0159:
            android.os.Parcelable$Creator r9 = android.net.Uri.CREATOR
            java.util.ArrayList r9 = r10.createTypedArrayList(r9)
            android.os.IBinder r2 = r10.readStrongBinder()
            p2.a r2 = p2.C2574b.L1(r2)
            android.os.IBinder r3 = r10.readStrongBinder()
            com.google.android.gms.internal.ads.Tb r3 = com.google.android.gms.internal.ads.C0820Sb.c4(r3)
            com.google.android.gms.internal.ads.F5.b(r10)
            r10 = r8
            W1.j r10 = (W1.C0436j) r10
            r10.g4(r9, r2, r3, r0)
            r11.writeNoException()
            return r1
        L_0x017c:
            android.os.Parcelable$Creator r9 = android.net.Uri.CREATOR
            java.util.ArrayList r9 = r10.createTypedArrayList(r9)
            android.os.IBinder r2 = r10.readStrongBinder()
            p2.a r2 = p2.C2574b.L1(r2)
            android.os.IBinder r3 = r10.readStrongBinder()
            com.google.android.gms.internal.ads.Tb r3 = com.google.android.gms.internal.ads.C0820Sb.c4(r3)
            com.google.android.gms.internal.ads.F5.b(r10)
            r10 = r8
            W1.j r10 = (W1.C0436j) r10
            r10.h4(r9, r2, r3, r0)
            r11.writeNoException()
            return r1
        L_0x019f:
            android.os.IBinder r9 = r10.readStrongBinder()
            p2.C2574b.L1(r9)
            com.google.android.gms.internal.ads.F5.b(r10)
            r11.writeNoException()
            r11.writeStrongBinder(r2)
            return r1
        L_0x01b0:
            android.os.IBinder r9 = r10.readStrongBinder()
            p2.C2574b.L1(r9)
            android.os.IBinder r9 = r10.readStrongBinder()
            p2.C2574b.L1(r9)
            com.google.android.gms.internal.ads.F5.b(r10)
            r11.writeNoException()
            r11.writeStrongBinder(r2)
            return r1
        L_0x01c8:
            android.os.IBinder r9 = r10.readStrongBinder()
            p2.a r9 = p2.C2574b.L1(r9)
            com.google.android.gms.internal.ads.F5.b(r10)
            r10 = r8
            W1.j r10 = (W1.C0436j) r10
            com.google.android.gms.internal.ads.D7 r3 = com.google.android.gms.internal.ads.H7.s7
            M1.r r4 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r4 = r4.f3038c
            java.lang.Object r3 = r4.a(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L_0x01e9
            goto L_0x0238
        L_0x01e9:
            java.lang.Object r9 = p2.C2574b.j2(r9)
            android.view.MotionEvent r9 = (android.view.MotionEvent) r9
            com.google.android.gms.internal.ads.Wb r3 = r10.f6329z
            if (r3 != 0) goto L_0x01f4
            goto L_0x01f6
        L_0x01f4:
            android.view.View r2 = r3.f12570r
        L_0x01f6:
            r3 = 2
            int[] r3 = new int[r3]
            if (r2 == 0) goto L_0x01fe
            r2.getLocationOnScreen(r3)
        L_0x01fe:
            float r2 = r9.getRawX()
            int r2 = (int) r2
            r0 = r3[r0]
            int r2 = r2 - r0
            float r0 = r9.getRawY()
            int r0 = (int) r0
            r3 = r3[r1]
            int r0 = r0 - r3
            android.graphics.Point r3 = new android.graphics.Point
            r3.<init>(r2, r0)
            r10.f6301A = r3
            int r0 = r9.getAction()
            if (r0 != 0) goto L_0x021f
            android.graphics.Point r0 = r10.f6301A
            r10.f6302B = r0
        L_0x021f:
            android.view.MotionEvent r9 = android.view.MotionEvent.obtain(r9)
            android.graphics.Point r0 = r10.f6301A
            int r2 = r0.x
            float r2 = (float) r2
            int r0 = r0.y
            float r0 = (float) r0
            r9.setLocation(r2, r0)
            com.google.android.gms.internal.ads.T4 r10 = r10.f6324u
            com.google.android.gms.internal.ads.R4 r10 = r10.f11951b
            r10.a(r9)
            r9.recycle()
        L_0x0238:
            r11.writeNoException()
            return r1
        L_0x023c:
            android.os.IBinder r9 = r10.readStrongBinder()
            p2.a r9 = p2.C2574b.L1(r9)
            android.os.Parcelable$Creator<com.google.android.gms.internal.ads.sd> r0 = com.google.android.gms.internal.ads.C1687sd.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.F5.a(r10, r0)
            com.google.android.gms.internal.ads.sd r0 = (com.google.android.gms.internal.ads.C1687sd) r0
            android.os.IBinder r3 = r10.readStrongBinder()
            if (r3 != 0) goto L_0x0253
            goto L_0x0268
        L_0x0253:
            java.lang.String r2 = "com.google.android.gms.ads.internal.signals.ISignalCallback"
            android.os.IInterface r4 = r3.queryLocalInterface(r2)
            boolean r5 = r4 instanceof com.google.android.gms.internal.ads.C1336kd
            if (r5 == 0) goto L_0x0261
            r2 = r4
            com.google.android.gms.internal.ads.kd r2 = (com.google.android.gms.internal.ads.C1336kd) r2
            goto L_0x0268
        L_0x0261:
            com.google.android.gms.internal.ads.jd r4 = new com.google.android.gms.internal.ads.jd
            r5 = 0
            r4.<init>(r3, r2, r5)
            r2 = r4
        L_0x0268:
            com.google.android.gms.internal.ads.F5.b(r10)
            r10 = r8
            W1.j r10 = (W1.C0436j) r10
            r10.H0(r9, r0, r2)
            r11.writeNoException()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1424md.b4(int, android.os.Parcel, android.os.Parcel):boolean");
    }
}
