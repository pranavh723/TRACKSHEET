package com.google.android.gms.internal.ads;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import v.C2717e;

public final class Yo implements M4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f12949a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f12950b;

    /* renamed from: c  reason: collision with root package name */
    public final int f12951c;

    /* renamed from: d  reason: collision with root package name */
    public final int f12952d;

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public Yo(java.lang.String r7, byte[] r8, int r9, int r10) {
        /*
            r6 = this;
            r6.<init>()
            int r0 = r7.hashCode()
            r1 = 2
            r2 = 3
            r3 = 4
            r4 = 1
            r5 = 0
            switch(r0) {
                case -1949883051: goto L_0x0038;
                case -269399509: goto L_0x002e;
                case 1011693540: goto L_0x0024;
                case 1098277265: goto L_0x001a;
                case 2002123038: goto L_0x0010;
                default: goto L_0x000f;
            }
        L_0x000f:
            goto L_0x0042
        L_0x0010:
            java.lang.String r0 = "auxiliary.tracks.map"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L_0x0042
            r0 = r2
            goto L_0x0043
        L_0x001a:
            java.lang.String r0 = "auxiliary.tracks.offset"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L_0x0042
            r0 = r4
            goto L_0x0043
        L_0x0024:
            java.lang.String r0 = "auxiliary.tracks.length"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L_0x0042
            r0 = r1
            goto L_0x0043
        L_0x002e:
            java.lang.String r0 = "auxiliary.tracks.interleaved"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L_0x0042
            r0 = r3
            goto L_0x0043
        L_0x0038:
            java.lang.String r0 = "com.android.capture.fps"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L_0x0042
            r0 = r5
            goto L_0x0043
        L_0x0042:
            r0 = -1
        L_0x0043:
            if (r0 == 0) goto L_0x007c
            if (r0 == r4) goto L_0x006b
            if (r0 == r1) goto L_0x006b
            if (r0 == r2) goto L_0x0063
            if (r0 == r3) goto L_0x004e
            goto L_0x008a
        L_0x004e:
            r0 = 75
            if (r10 != r0) goto L_0x005e
            int r10 = r8.length
            if (r10 != r4) goto L_0x005d
            byte r10 = r8[r5]
            if (r10 == 0) goto L_0x005b
            if (r10 != r4) goto L_0x005d
        L_0x005b:
            r10 = r0
            goto L_0x005f
        L_0x005d:
            r10 = r0
        L_0x005e:
            r4 = r5
        L_0x005f:
            com.google.android.gms.internal.ads.C7.V(r4)
            goto L_0x008a
        L_0x0063:
            if (r10 != 0) goto L_0x0066
            goto L_0x0067
        L_0x0066:
            r4 = r5
        L_0x0067:
            com.google.android.gms.internal.ads.C7.V(r4)
            goto L_0x008a
        L_0x006b:
            r0 = 78
            if (r10 != r0) goto L_0x0077
            int r10 = r8.length
            r1 = 8
            if (r10 != r1) goto L_0x0076
            r10 = r0
            goto L_0x0078
        L_0x0076:
            r10 = r0
        L_0x0077:
            r4 = r5
        L_0x0078:
            com.google.android.gms.internal.ads.C7.V(r4)
            goto L_0x008a
        L_0x007c:
            r0 = 23
            if (r10 != r0) goto L_0x0086
            int r10 = r8.length
            if (r10 != r3) goto L_0x0085
            r10 = r0
            goto L_0x0087
        L_0x0085:
            r10 = r0
        L_0x0086:
            r4 = r5
        L_0x0087:
            com.google.android.gms.internal.ads.C7.V(r4)
        L_0x008a:
            r6.f12949a = r7
            r6.f12950b = r8
            r6.f12951c = r9
            r6.f12952d = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Yo.<init>(java.lang.String, byte[], int, int):void");
    }

    public final /* synthetic */ void a(C1014d4 d4Var) {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Yo.class == obj.getClass()) {
            Yo yo = (Yo) obj;
            if (!this.f12949a.equals(yo.f12949a) || !Arrays.equals(this.f12950b, yo.f12950b) || this.f12951c != yo.f12951c || this.f12952d != yo.f12952d) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f12950b) + ((this.f12949a.hashCode() + 527) * 31)) * 31) + this.f12951c) * 31) + this.f12952d;
    }

    public final String toString() {
        String str;
        String str2 = this.f12949a;
        int i6 = 0;
        byte[] bArr = this.f12950b;
        int i7 = this.f12952d;
        if (i7 != 0) {
            if (i7 == 1) {
                int i8 = So.f11890a;
                str = new String(bArr, StandardCharsets.UTF_8);
            } else if (i7 == 23) {
                str = String.valueOf(Float.intBitsToFloat(J7.N(bArr)));
            } else if (i7 == 67) {
                str = String.valueOf(J7.N(bArr));
            } else if (i7 == 75) {
                str = String.valueOf(bArr[0] & 255);
            } else if (i7 == 78) {
                str = String.valueOf(new C1128fn(bArr).E());
            }
            return "mdta: key=" + str2 + ", value=" + str;
        } else if (str2.equals("auxiliary.tracks.map")) {
            if (str2.equals("auxiliary.tracks.map")) {
                byte b6 = bArr[1];
                ArrayList arrayList = new ArrayList();
                while (i6 < b6) {
                    arrayList.add(Integer.valueOf(bArr[i6 + 2]));
                    i6++;
                }
                StringBuilder c2 = C2717e.c("track types = ");
                I7.I(c2, arrayList.iterator(), ",");
                str = c2.toString();
                return "mdta: key=" + str2 + ", value=" + str;
            }
            throw new IllegalStateException("Metadata is not an auxiliary tracks map");
        }
        int i9 = So.f11890a;
        int length = bArr.length;
        StringBuilder sb = new StringBuilder(length + length);
        while (i6 < bArr.length) {
            sb.append(Character.forDigit((bArr[i6] >> 4) & 15, 16));
            sb.append(Character.forDigit(bArr[i6] & 15, 16));
            i6++;
        }
        str = sb.toString();
        return "mdta: key=" + str2 + ", value=" + str;
    }
}
