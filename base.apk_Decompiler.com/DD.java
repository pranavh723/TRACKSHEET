package com.google.android.gms.internal.ads;

import android.os.Bundle;

public final class DD extends Exception {

    /* renamed from: r  reason: collision with root package name */
    public final int f9316r;

    /* renamed from: s  reason: collision with root package name */
    public final long f9317s;

    /* renamed from: t  reason: collision with root package name */
    public final int f9318t;

    /* renamed from: u  reason: collision with root package name */
    public final String f9319u;

    /* renamed from: v  reason: collision with root package name */
    public final int f9320v;

    /* renamed from: w  reason: collision with root package name */
    public final WG f9321w;

    /* renamed from: x  reason: collision with root package name */
    public final int f9322x;

    /* renamed from: y  reason: collision with root package name */
    public final WF f9323y;

    /* renamed from: z  reason: collision with root package name */
    public final boolean f9324z;

    static {
        int i6 = So.f11890a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
    }

    public DD(int i6, Exception exc, int i7) {
        this(i6, exc, i7, (String) null, -1, (WG) null, 4, (WF) null, false);
    }

    public final DD a(WF wf) {
        String message = getMessage();
        int i6 = So.f11890a;
        return new DD(message, getCause(), this.f9316r, this.f9318t, this.f9319u, this.f9320v, this.f9321w, this.f9322x, wf, this.f9317s, this.f9324z);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public DD(int r14, java.lang.Exception r15, int r16, java.lang.String r17, int r18, com.google.android.gms.internal.ads.WG r19, int r20, com.google.android.gms.internal.ads.WF r21, boolean r22) {
        /*
            r13 = this;
            r8 = r20
            if (r14 == 0) goto L_0x0058
            r0 = 1
            if (r14 == r0) goto L_0x000e
            java.lang.String r0 = "Unexpected runtime error"
            r5 = r17
            r6 = r18
            goto L_0x005e
        L_0x000e:
            java.lang.String r1 = java.lang.String.valueOf(r19)
            int r2 = com.google.android.gms.internal.ads.So.f11890a
            if (r8 == 0) goto L_0x0033
            if (r8 == r0) goto L_0x0030
            r0 = 2
            if (r8 == r0) goto L_0x002d
            r0 = 3
            if (r8 == r0) goto L_0x002a
            r0 = 4
            if (r8 != r0) goto L_0x0024
            java.lang.String r0 = "YES"
            goto L_0x0035
        L_0x0024:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            r14.<init>()
            throw r14
        L_0x002a:
            java.lang.String r0 = "NO_EXCEEDS_CAPABILITIES"
            goto L_0x0035
        L_0x002d:
            java.lang.String r0 = "NO_UNSUPPORTED_DRM"
            goto L_0x0035
        L_0x0030:
            java.lang.String r0 = "NO_UNSUPPORTED_TYPE"
            goto L_0x0035
        L_0x0033:
            java.lang.String r0 = "NO"
        L_0x0035:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r5 = r17
            r2.append(r5)
            java.lang.String r3 = " error, index="
            r2.append(r3)
            r6 = r18
            r2.append(r6)
            java.lang.String r3 = ", format="
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = ", format_supported="
            java.lang.String r0 = n.C2477s.h(r2, r1, r0)
            goto L_0x005e
        L_0x0058:
            r5 = r17
            r6 = r18
            java.lang.String r0 = "Source error"
        L_0x005e:
            r1 = 0
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x006b
            java.lang.String r1 = ": null"
            java.lang.String r0 = r0.concat(r1)
        L_0x006b:
            r1 = r0
            long r10 = android.os.SystemClock.elapsedRealtime()
            r0 = r13
            r4 = r14
            r2 = r15
            r3 = r16
            r7 = r19
            r9 = r21
            r12 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.DD.<init>(int, java.lang.Exception, int, java.lang.String, int, com.google.android.gms.internal.ads.WG, int, com.google.android.gms.internal.ads.WF, boolean):void");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DD(String str, Throwable th, int i6, int i7, String str2, int i8, WG wg, int i9, WF wf, long j, boolean z3) {
        super(str, th);
        boolean z6;
        Bundle bundle = Bundle.EMPTY;
        this.f9316r = i6;
        this.f9317s = j;
        boolean z7 = false;
        if (!z3) {
            z6 = true;
        } else if (i7 == 1) {
            i7 = 1;
            z6 = true;
        } else {
            z6 = false;
        }
        C7.V(z6);
        C7.V(th != null ? true : z7);
        this.f9318t = i7;
        this.f9319u = str2;
        this.f9320v = i8;
        this.f9321w = wg;
        this.f9322x = i9;
        this.f9323y = wf;
        this.f9324z = z3;
    }
}
