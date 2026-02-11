package com.google.android.gms.internal.ads;

import java.util.Arrays;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.Ie  reason: case insensitive filesystem */
public final class C0753Ie {

    /* renamed from: e  reason: collision with root package name */
    public static final C0753Ie f10282e = new C0753Ie(-1, -1, -1);

    /* renamed from: a  reason: collision with root package name */
    public final int f10283a;

    /* renamed from: b  reason: collision with root package name */
    public final int f10284b;

    /* renamed from: c  reason: collision with root package name */
    public final int f10285c;

    /* renamed from: d  reason: collision with root package name */
    public final int f10286d;

    public C0753Ie(int i6, int i7, int i8) {
        int i9;
        this.f10283a = i6;
        this.f10284b = i7;
        this.f10285c = i8;
        if (So.c(i8)) {
            i9 = So.o(i8) * i7;
        } else {
            i9 = -1;
        }
        this.f10286d = i9;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (com.google.android.gms.internal.ads.C0753Ie) r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof com.google.android.gms.internal.ads.C0753Ie
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            com.google.android.gms.internal.ads.Ie r5 = (com.google.android.gms.internal.ads.C0753Ie) r5
            int r1 = r5.f10283a
            int r3 = r4.f10283a
            if (r3 != r1) goto L_0x001f
            int r1 = r4.f10284b
            int r3 = r5.f10284b
            if (r1 != r3) goto L_0x001f
            int r1 = r4.f10285c
            int r5 = r5.f10285c
            if (r1 != r5) goto L_0x001f
            return r0
        L_0x001f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0753Ie.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f10283a), Integer.valueOf(this.f10284b), Integer.valueOf(this.f10285c)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AudioFormat[sampleRate=");
        sb.append(this.f10283a);
        sb.append(", channelCount=");
        sb.append(this.f10284b);
        sb.append(", encoding=");
        return C2477s.g(sb, this.f10285c, "]");
    }
}
