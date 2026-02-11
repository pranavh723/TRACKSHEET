package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.e2  reason: case insensitive filesystem */
public final class C1056e2 {

    /* renamed from: a  reason: collision with root package name */
    public int f13982a;

    /* renamed from: b  reason: collision with root package name */
    public int f13983b;

    /* renamed from: c  reason: collision with root package name */
    public int f13984c;

    /* renamed from: d  reason: collision with root package name */
    public int f13985d;

    /* renamed from: e  reason: collision with root package name */
    public int f13986e;

    /* JADX WARNING: type inference failed for: r12v6, types: [java.lang.Object, com.google.android.gms.internal.ads.e2] */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.C1056e2 b(java.lang.String r12) {
        /*
            java.lang.String r0 = "Format:"
            boolean r0 = r12.startsWith(r0)
            com.google.android.gms.internal.ads.C7.V(r0)
            r0 = 7
            java.lang.String r12 = r12.substring(r0)
            java.lang.String r0 = ","
            java.lang.String[] r12 = android.text.TextUtils.split(r12, r0)
            r0 = 0
            r1 = -1
            r2 = r0
            r3 = r1
            r4 = r3
            r5 = r4
            r6 = r5
        L_0x001b:
            int r7 = r12.length
            if (r2 >= r7) goto L_0x006f
            r7 = r12[r2]
            java.lang.String r7 = r7.trim()
            java.lang.String r7 = com.google.android.gms.internal.ads.J7.l(r7)
            int r8 = r7.hashCode()
            r9 = 1
            r10 = 3
            r11 = 2
            switch(r8) {
                case 100571: goto L_0x0051;
                case 3556653: goto L_0x0047;
                case 109757538: goto L_0x003d;
                case 109780401: goto L_0x0033;
                default: goto L_0x0032;
            }
        L_0x0032:
            goto L_0x005b
        L_0x0033:
            java.lang.String r8 = "style"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L_0x005b
            r7 = r11
            goto L_0x005c
        L_0x003d:
            java.lang.String r8 = "start"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L_0x005b
            r7 = r0
            goto L_0x005c
        L_0x0047:
            java.lang.String r8 = "text"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L_0x005b
            r7 = r10
            goto L_0x005c
        L_0x0051:
            java.lang.String r8 = "end"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L_0x005b
            r7 = r9
            goto L_0x005c
        L_0x005b:
            r7 = r1
        L_0x005c:
            if (r7 == 0) goto L_0x006b
            if (r7 == r9) goto L_0x0069
            if (r7 == r11) goto L_0x0067
            if (r7 == r10) goto L_0x0065
            goto L_0x006c
        L_0x0065:
            r5 = r2
            goto L_0x006c
        L_0x0067:
            r6 = r2
            goto L_0x006c
        L_0x0069:
            r4 = r2
            goto L_0x006c
        L_0x006b:
            r3 = r2
        L_0x006c:
            int r2 = r2 + 1
            goto L_0x001b
        L_0x006f:
            if (r3 == r1) goto L_0x0085
            if (r4 == r1) goto L_0x0085
            if (r5 == r1) goto L_0x0085
            com.google.android.gms.internal.ads.e2 r12 = new com.google.android.gms.internal.ads.e2
            r12.<init>()
            r12.f13982a = r3
            r12.f13983b = r4
            r12.f13984c = r6
            r12.f13985d = r5
            r12.f13986e = r7
            return r12
        L_0x0085:
            r12 = 0
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1056e2.b(java.lang.String):com.google.android.gms.internal.ads.e2");
    }

    public boolean a() {
        int i6;
        int i7;
        int i8;
        int i9 = this.f13982a;
        int i10 = 2;
        if ((i9 & 7) != 0) {
            int i11 = this.f13985d;
            int i12 = this.f13983b;
            if (i11 > i12) {
                i8 = 1;
            } else if (i11 == i12) {
                i8 = 2;
            } else {
                i8 = 4;
            }
            if ((i8 & i9) == 0) {
                return false;
            }
        }
        if ((i9 & 112) != 0) {
            int i13 = this.f13985d;
            int i14 = this.f13984c;
            if (i13 > i14) {
                i7 = 1;
            } else if (i13 == i14) {
                i7 = 2;
            } else {
                i7 = 4;
            }
            if (((i7 << 4) & i9) == 0) {
                return false;
            }
        }
        if ((i9 & 1792) != 0) {
            int i15 = this.f13986e;
            int i16 = this.f13983b;
            if (i15 > i16) {
                i6 = 1;
            } else if (i15 == i16) {
                i6 = 2;
            } else {
                i6 = 4;
            }
            if (((i6 << 8) & i9) == 0) {
                return false;
            }
        }
        if ((i9 & 28672) != 0) {
            int i17 = this.f13986e;
            int i18 = this.f13984c;
            if (i17 > i18) {
                i10 = 1;
            } else if (i17 != i18) {
                i10 = 4;
            }
            if ((i9 & (i10 << 12)) == 0) {
                return false;
            }
        }
        return true;
    }
}
