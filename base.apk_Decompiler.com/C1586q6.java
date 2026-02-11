package com.google.android.gms.internal.ads;

import android.os.Parcelable;
import io.flutter.Build;

/* renamed from: com.google.android.gms.internal.ads.q6  reason: case insensitive filesystem */
public final class C1586q6 implements Parcelable.Creator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f16049a;

    public /* synthetic */ C1586q6(int i6) {
        this.f16049a = i6;
    }

    /* JADX WARNING: type inference failed for: r3v25, types: [android.os.Parcelable] */
    /* JADX WARNING: type inference failed for: r3v141, types: [android.os.Parcelable] */
    /* JADX WARNING: type inference failed for: r3v142, types: [android.os.Parcelable] */
    /* JADX WARNING: type inference failed for: r3v143, types: [android.os.Parcelable] */
    /* JADX WARNING: type inference failed for: r3v144, types: [android.os.Parcelable] */
    /* JADX WARNING: type inference failed for: r3v165, types: [android.os.Parcelable] */
    /* JADX WARNING: type inference failed for: r3v166, types: [android.os.Parcelable] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object createFromParcel(android.os.Parcel r70) {
        /*
            r69 = this;
            r0 = r69
            r1 = r70
            int r2 = r0.f16049a
            switch(r2) {
                case 0: goto L_0x0877;
                case 1: goto L_0x0808;
                case 2: goto L_0x079f;
                case 3: goto L_0x0768;
                case 4: goto L_0x070d;
                case 5: goto L_0x06cc;
                case 6: goto L_0x069e;
                case 7: goto L_0x065c;
                case 8: goto L_0x0625;
                case 9: goto L_0x05f7;
                case 10: goto L_0x0385;
                case 11: goto L_0x0357;
                case 12: goto L_0x0332;
                case 13: goto L_0x02a5;
                case 14: goto L_0x0273;
                case 15: goto L_0x0245;
                case 16: goto L_0x0217;
                case 17: goto L_0x01c6;
                case 18: goto L_0x0177;
                case 19: goto L_0x012c;
                case 20: goto L_0x00fe;
                case 21: goto L_0x00c6;
                case 22: goto L_0x0098;
                case 23: goto L_0x004d;
                case 24: goto L_0x0015;
                case 25: goto L_0x000f;
                default: goto L_0x0009;
            }
        L_0x0009:
            com.google.android.gms.internal.ads.ZE r2 = new com.google.android.gms.internal.ads.ZE
            r2.<init>(r1)
            return r2
        L_0x000f:
            com.google.android.gms.internal.ads.lF r2 = new com.google.android.gms.internal.ads.lF
            r2.<init>(r1)
            return r2
        L_0x0015:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            r5 = r4
            r4 = r3
        L_0x001d:
            int r6 = r1.dataPosition()
            if (r6 >= r2) goto L_0x0044
            int r6 = r1.readInt()
            char r7 = (char) r6
            r8 = 1
            if (r7 == r8) goto L_0x003f
            r8 = 2
            if (r7 == r8) goto L_0x003a
            r8 = 3
            if (r7 == r8) goto L_0x0035
            android.support.v4.media.session.b.J(r1, r6)
            goto L_0x001d
        L_0x0035:
            int r4 = android.support.v4.media.session.b.F(r1, r6)
            goto L_0x001d
        L_0x003a:
            byte[] r5 = android.support.v4.media.session.b.f(r1, r6)
            goto L_0x001d
        L_0x003f:
            int r3 = android.support.v4.media.session.b.F(r1, r6)
            goto L_0x001d
        L_0x0044:
            android.support.v4.media.session.b.q(r1, r2)
            com.google.android.gms.internal.ads.Zs r1 = new com.google.android.gms.internal.ads.Zs
            r1.<init>(r5, r3, r4)
            return r1
        L_0x004d:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            r9 = r3
            r10 = r9
            r6 = r4
            r7 = r6
            r8 = r7
        L_0x0058:
            int r3 = r1.dataPosition()
            if (r3 >= r2) goto L_0x008f
            int r3 = r1.readInt()
            char r4 = (char) r3
            r5 = 1
            if (r4 == r5) goto L_0x008a
            r5 = 2
            if (r4 == r5) goto L_0x0085
            r5 = 3
            if (r4 == r5) goto L_0x0080
            r5 = 4
            if (r4 == r5) goto L_0x007b
            r5 = 5
            if (r4 == r5) goto L_0x0076
            android.support.v4.media.session.b.J(r1, r3)
            goto L_0x0058
        L_0x0076:
            int r8 = android.support.v4.media.session.b.F(r1, r3)
            goto L_0x0058
        L_0x007b:
            java.lang.String r10 = android.support.v4.media.session.b.i(r1, r3)
            goto L_0x0058
        L_0x0080:
            java.lang.String r9 = android.support.v4.media.session.b.i(r1, r3)
            goto L_0x0058
        L_0x0085:
            int r7 = android.support.v4.media.session.b.F(r1, r3)
            goto L_0x0058
        L_0x008a:
            int r6 = android.support.v4.media.session.b.F(r1, r3)
            goto L_0x0058
        L_0x008f:
            android.support.v4.media.session.b.q(r1, r2)
            com.google.android.gms.internal.ads.Ys r5 = new com.google.android.gms.internal.ads.Ys
            r5.<init>(r6, r7, r8, r9, r10)
            return r5
        L_0x0098:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
        L_0x009e:
            int r5 = r1.dataPosition()
            if (r5 >= r2) goto L_0x00bd
            int r5 = r1.readInt()
            char r6 = (char) r5
            r7 = 1
            if (r6 == r7) goto L_0x00b8
            r7 = 2
            if (r6 == r7) goto L_0x00b3
            android.support.v4.media.session.b.J(r1, r5)
            goto L_0x009e
        L_0x00b3:
            byte[] r3 = android.support.v4.media.session.b.f(r1, r5)
            goto L_0x009e
        L_0x00b8:
            int r4 = android.support.v4.media.session.b.F(r1, r5)
            goto L_0x009e
        L_0x00bd:
            android.support.v4.media.session.b.q(r1, r2)
            com.google.android.gms.internal.ads.Vs r1 = new com.google.android.gms.internal.ads.Vs
            r1.<init>(r4, r3)
            return r1
        L_0x00c6:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            r5 = r4
            r4 = r3
        L_0x00ce:
            int r6 = r1.dataPosition()
            if (r6 >= r2) goto L_0x00f5
            int r6 = r1.readInt()
            char r7 = (char) r6
            r8 = 1
            if (r7 == r8) goto L_0x00f0
            r8 = 2
            if (r7 == r8) goto L_0x00eb
            r8 = 3
            if (r7 == r8) goto L_0x00e6
            android.support.v4.media.session.b.J(r1, r6)
            goto L_0x00ce
        L_0x00e6:
            java.lang.String r4 = android.support.v4.media.session.b.i(r1, r6)
            goto L_0x00ce
        L_0x00eb:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r6)
            goto L_0x00ce
        L_0x00f0:
            int r5 = android.support.v4.media.session.b.F(r1, r6)
            goto L_0x00ce
        L_0x00f5:
            android.support.v4.media.session.b.q(r1, r2)
            com.google.android.gms.internal.ads.Us r1 = new com.google.android.gms.internal.ads.Us
            r1.<init>(r5, r3, r4)
            return r1
        L_0x00fe:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
        L_0x0104:
            int r5 = r1.dataPosition()
            if (r5 >= r2) goto L_0x0123
            int r5 = r1.readInt()
            char r6 = (char) r5
            r7 = 1
            if (r6 == r7) goto L_0x011e
            r7 = 2
            if (r6 == r7) goto L_0x0119
            android.support.v4.media.session.b.J(r1, r5)
            goto L_0x0104
        L_0x0119:
            byte[] r3 = android.support.v4.media.session.b.f(r1, r5)
            goto L_0x0104
        L_0x011e:
            int r4 = android.support.v4.media.session.b.F(r1, r5)
            goto L_0x0104
        L_0x0123:
            android.support.v4.media.session.b.q(r1, r2)
            com.google.android.gms.internal.ads.Ss r1 = new com.google.android.gms.internal.ads.Ss
            r1.<init>(r4, r3)
            return r1
        L_0x012c:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            r6 = r3
            r7 = r6
            r8 = r7
            r9 = r8
            r11 = r9
            r12 = r11
            r10 = r4
        L_0x0139:
            int r3 = r1.dataPosition()
            if (r3 >= r2) goto L_0x016e
            int r3 = r1.readInt()
            char r4 = (char) r3
            switch(r4) {
                case 1: goto L_0x0169;
                case 2: goto L_0x0164;
                case 3: goto L_0x015f;
                case 4: goto L_0x015a;
                case 5: goto L_0x0155;
                case 6: goto L_0x0150;
                case 7: goto L_0x014b;
                default: goto L_0x0147;
            }
        L_0x0147:
            android.support.v4.media.session.b.J(r1, r3)
            goto L_0x0139
        L_0x014b:
            int r12 = android.support.v4.media.session.b.F(r1, r3)
            goto L_0x0139
        L_0x0150:
            int r11 = android.support.v4.media.session.b.F(r1, r3)
            goto L_0x0139
        L_0x0155:
            java.lang.String r10 = android.support.v4.media.session.b.i(r1, r3)
            goto L_0x0139
        L_0x015a:
            int r9 = android.support.v4.media.session.b.F(r1, r3)
            goto L_0x0139
        L_0x015f:
            int r8 = android.support.v4.media.session.b.F(r1, r3)
            goto L_0x0139
        L_0x0164:
            int r7 = android.support.v4.media.session.b.F(r1, r3)
            goto L_0x0139
        L_0x0169:
            int r6 = android.support.v4.media.session.b.F(r1, r3)
            goto L_0x0139
        L_0x016e:
            android.support.v4.media.session.b.q(r1, r2)
            com.google.android.gms.internal.ads.Tq r5 = new com.google.android.gms.internal.ads.Tq
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            return r5
        L_0x0177:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            r6 = r3
            r7 = r6
            r8 = r7
            r9 = r8
            r11 = r9
            r10 = r4
        L_0x0183:
            int r3 = r1.dataPosition()
            if (r3 >= r2) goto L_0x01bd
            int r3 = r1.readInt()
            char r4 = (char) r3
            switch(r4) {
                case 1: goto L_0x01b8;
                case 2: goto L_0x01b3;
                case 3: goto L_0x01a9;
                case 4: goto L_0x019f;
                case 5: goto L_0x019a;
                case 6: goto L_0x0195;
                default: goto L_0x0191;
            }
        L_0x0191:
            android.support.v4.media.session.b.J(r1, r3)
            goto L_0x0183
        L_0x0195:
            java.lang.String r11 = android.support.v4.media.session.b.i(r1, r3)
            goto L_0x0183
        L_0x019a:
            int r10 = android.support.v4.media.session.b.F(r1, r3)
            goto L_0x0183
        L_0x019f:
            android.os.Parcelable$Creator<M1.b1> r4 = M1.b1.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            r9 = r3
            M1.b1 r9 = (M1.b1) r9
            goto L_0x0183
        L_0x01a9:
            android.os.Parcelable$Creator<M1.e1> r4 = M1.e1.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            r8 = r3
            M1.e1 r8 = (M1.e1) r8
            goto L_0x0183
        L_0x01b3:
            java.lang.String r7 = android.support.v4.media.session.b.i(r1, r3)
            goto L_0x0183
        L_0x01b8:
            java.lang.String r6 = android.support.v4.media.session.b.i(r1, r3)
            goto L_0x0183
        L_0x01bd:
            android.support.v4.media.session.b.q(r1, r2)
            com.google.android.gms.internal.ads.sd r5 = new com.google.android.gms.internal.ads.sd
            r5.<init>(r6, r7, r8, r9, r10, r11)
            return r5
        L_0x01c6:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            r6 = r3
            r7 = r6
            r10 = r7
            r13 = r10
            r8 = r4
            r9 = r8
            r11 = r9
            r12 = r11
        L_0x01d4:
            int r3 = r1.dataPosition()
            if (r3 >= r2) goto L_0x020e
            int r3 = r1.readInt()
            char r4 = (char) r3
            switch(r4) {
                case 2: goto L_0x0209;
                case 3: goto L_0x0204;
                case 4: goto L_0x01ff;
                case 5: goto L_0x01fa;
                case 6: goto L_0x01f5;
                case 7: goto L_0x01f0;
                case 8: goto L_0x01eb;
                case 9: goto L_0x01e6;
                default: goto L_0x01e2;
            }
        L_0x01e2:
            android.support.v4.media.session.b.J(r1, r3)
            goto L_0x01d4
        L_0x01e6:
            java.util.ArrayList r13 = android.support.v4.media.session.b.k(r1, r3)
            goto L_0x01d4
        L_0x01eb:
            boolean r12 = android.support.v4.media.session.b.B(r1, r3)
            goto L_0x01d4
        L_0x01f0:
            boolean r11 = android.support.v4.media.session.b.B(r1, r3)
            goto L_0x01d4
        L_0x01f5:
            java.util.ArrayList r10 = android.support.v4.media.session.b.k(r1, r3)
            goto L_0x01d4
        L_0x01fa:
            boolean r9 = android.support.v4.media.session.b.B(r1, r3)
            goto L_0x01d4
        L_0x01ff:
            boolean r8 = android.support.v4.media.session.b.B(r1, r3)
            goto L_0x01d4
        L_0x0204:
            java.lang.String r7 = android.support.v4.media.session.b.i(r1, r3)
            goto L_0x01d4
        L_0x0209:
            java.lang.String r6 = android.support.v4.media.session.b.i(r1, r3)
            goto L_0x01d4
        L_0x020e:
            android.support.v4.media.session.b.q(r1, r2)
            com.google.android.gms.internal.ads.Vc r5 = new com.google.android.gms.internal.ads.Vc
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)
            return r5
        L_0x0217:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = r3
        L_0x021d:
            int r5 = r1.dataPosition()
            if (r5 >= r2) goto L_0x023c
            int r5 = r1.readInt()
            char r6 = (char) r5
            r7 = 1
            if (r6 == r7) goto L_0x0237
            r7 = 2
            if (r6 == r7) goto L_0x0232
            android.support.v4.media.session.b.J(r1, r5)
            goto L_0x021d
        L_0x0232:
            java.lang.String r4 = android.support.v4.media.session.b.i(r1, r5)
            goto L_0x021d
        L_0x0237:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r5)
            goto L_0x021d
        L_0x023c:
            android.support.v4.media.session.b.q(r1, r2)
            com.google.android.gms.internal.ads.Qc r1 = new com.google.android.gms.internal.ads.Qc
            r1.<init>(r3, r4)
            return r1
        L_0x0245:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
        L_0x024b:
            int r5 = r1.dataPosition()
            if (r5 >= r2) goto L_0x026a
            int r5 = r1.readInt()
            char r6 = (char) r5
            r7 = 2
            if (r6 == r7) goto L_0x0265
            r7 = 3
            if (r6 == r7) goto L_0x0260
            android.support.v4.media.session.b.J(r1, r5)
            goto L_0x024b
        L_0x0260:
            int r3 = android.support.v4.media.session.b.F(r1, r5)
            goto L_0x024b
        L_0x0265:
            java.lang.String r4 = android.support.v4.media.session.b.i(r1, r5)
            goto L_0x024b
        L_0x026a:
            android.support.v4.media.session.b.q(r1, r2)
            com.google.android.gms.internal.ads.Ac r1 = new com.google.android.gms.internal.ads.Ac
            r1.<init>(r4, r3)
            return r1
        L_0x0273:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = r3
        L_0x0279:
            int r5 = r1.dataPosition()
            if (r5 >= r2) goto L_0x029c
            int r5 = r1.readInt()
            char r6 = (char) r5
            r7 = 2
            if (r6 == r7) goto L_0x0293
            r7 = 3
            if (r6 == r7) goto L_0x028e
            android.support.v4.media.session.b.J(r1, r5)
            goto L_0x0279
        L_0x028e:
            java.lang.String r4 = android.support.v4.media.session.b.i(r1, r5)
            goto L_0x0279
        L_0x0293:
            android.os.Parcelable$Creator<M1.b1> r3 = M1.b1.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r5, r3)
            M1.b1 r3 = (M1.b1) r3
            goto L_0x0279
        L_0x029c:
            android.support.v4.media.session.b.q(r1, r2)
            com.google.android.gms.internal.ads.wc r1 = new com.google.android.gms.internal.ads.wc
            r1.<init>(r3, r4)
            return r1
        L_0x02a5:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            r6 = r3
            r7 = r6
            r8 = r7
            r9 = r8
            r10 = r9
            r11 = r10
            r12 = r11
            r13 = r12
            r14 = r13
            r15 = r14
            r18 = r15
            r19 = r18
            r16 = r4
            r17 = r16
        L_0x02bd:
            int r3 = r1.dataPosition()
            if (r3 >= r2) goto L_0x0329
            int r3 = r1.readInt()
            char r4 = (char) r3
            switch(r4) {
                case 1: goto L_0x0324;
                case 2: goto L_0x031a;
                case 3: goto L_0x0310;
                case 4: goto L_0x030b;
                case 5: goto L_0x0306;
                case 6: goto L_0x02fc;
                case 7: goto L_0x02f7;
                case 8: goto L_0x02cb;
                case 9: goto L_0x02f2;
                case 10: goto L_0x02e8;
                case 11: goto L_0x02e3;
                case 12: goto L_0x02de;
                case 13: goto L_0x02d9;
                case 14: goto L_0x02d4;
                case 15: goto L_0x02cf;
                default: goto L_0x02cb;
            }
        L_0x02cb:
            android.support.v4.media.session.b.J(r1, r3)
            goto L_0x02bd
        L_0x02cf:
            android.os.Bundle r19 = android.support.v4.media.session.b.e(r1, r3)
            goto L_0x02bd
        L_0x02d4:
            android.os.Bundle r18 = android.support.v4.media.session.b.e(r1, r3)
            goto L_0x02bd
        L_0x02d9:
            boolean r17 = android.support.v4.media.session.b.B(r1, r3)
            goto L_0x02bd
        L_0x02de:
            boolean r16 = android.support.v4.media.session.b.B(r1, r3)
            goto L_0x02bd
        L_0x02e3:
            java.lang.String r15 = android.support.v4.media.session.b.i(r1, r3)
            goto L_0x02bd
        L_0x02e8:
            android.os.Parcelable$Creator<com.google.android.gms.internal.ads.Tq> r4 = com.google.android.gms.internal.ads.Tq.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            r14 = r3
            com.google.android.gms.internal.ads.Tq r14 = (com.google.android.gms.internal.ads.Tq) r14
            goto L_0x02bd
        L_0x02f2:
            java.lang.String r13 = android.support.v4.media.session.b.i(r1, r3)
            goto L_0x02bd
        L_0x02f7:
            java.lang.String r12 = android.support.v4.media.session.b.i(r1, r3)
            goto L_0x02bd
        L_0x02fc:
            android.os.Parcelable$Creator r4 = android.content.pm.PackageInfo.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            r11 = r3
            android.content.pm.PackageInfo r11 = (android.content.pm.PackageInfo) r11
            goto L_0x02bd
        L_0x0306:
            java.util.ArrayList r10 = android.support.v4.media.session.b.k(r1, r3)
            goto L_0x02bd
        L_0x030b:
            java.lang.String r9 = android.support.v4.media.session.b.i(r1, r3)
            goto L_0x02bd
        L_0x0310:
            android.os.Parcelable$Creator r4 = android.content.pm.ApplicationInfo.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            r8 = r3
            android.content.pm.ApplicationInfo r8 = (android.content.pm.ApplicationInfo) r8
            goto L_0x02bd
        L_0x031a:
            android.os.Parcelable$Creator<Q1.a> r4 = Q1.a.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            r7 = r3
            Q1.a r7 = (Q1.a) r7
            goto L_0x02bd
        L_0x0324:
            android.os.Bundle r6 = android.support.v4.media.session.b.e(r1, r3)
            goto L_0x02bd
        L_0x0329:
            android.support.v4.media.session.b.q(r1, r2)
            com.google.android.gms.internal.ads.mc r5 = new com.google.android.gms.internal.ads.mc
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return r5
        L_0x0332:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
        L_0x0337:
            int r4 = r1.dataPosition()
            if (r4 >= r2) goto L_0x034e
            int r4 = r1.readInt()
            char r5 = (char) r4
            r6 = 1
            if (r5 == r6) goto L_0x0349
            android.support.v4.media.session.b.J(r1, r4)
            goto L_0x0337
        L_0x0349:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r4)
            goto L_0x0337
        L_0x034e:
            android.support.v4.media.session.b.q(r1, r2)
            com.google.android.gms.internal.ads.dc r1 = new com.google.android.gms.internal.ads.dc
            r1.<init>(r3)
            return r1
        L_0x0357:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
        L_0x035d:
            int r5 = r1.dataPosition()
            if (r5 >= r2) goto L_0x037c
            int r5 = r1.readInt()
            char r6 = (char) r5
            r7 = 2
            if (r6 == r7) goto L_0x0377
            r7 = 3
            if (r6 == r7) goto L_0x0372
            android.support.v4.media.session.b.J(r1, r5)
            goto L_0x035d
        L_0x0372:
            java.util.ArrayList r3 = android.support.v4.media.session.b.k(r1, r5)
            goto L_0x035d
        L_0x0377:
            boolean r4 = android.support.v4.media.session.b.B(r1, r5)
            goto L_0x035d
        L_0x037c:
            android.support.v4.media.session.b.q(r1, r2)
            com.google.android.gms.internal.ads.cc r1 = new com.google.android.gms.internal.ads.cc
            r1.<init>(r3, r4)
            return r1
        L_0x0385:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r10 = r3
            r11 = r10
            r12 = r11
            r13 = r12
            r14 = r13
            r15 = r14
            r16 = r15
            r17 = r16
            r18 = r17
            r19 = r18
            r20 = r19
            r22 = r20
            r23 = r22
            r28 = r23
            r31 = r28
            r32 = r31
            r33 = r32
            r34 = r33
            r35 = r34
            r38 = r35
            r44 = r38
            r45 = r44
            r48 = r45
            r49 = r48
            r50 = r49
            r52 = r50
            r53 = r52
            r54 = r53
            r55 = r54
            r57 = r55
            r58 = r57
            r59 = r58
            r64 = r59
            r65 = r64
            r66 = r65
            r67 = r66
            r68 = r67
            r9 = r4
            r21 = r9
            r24 = r21
            r25 = r24
            r26 = r25
            r40 = r26
            r41 = r40
            r42 = r41
            r43 = r42
            r46 = r43
            r47 = r46
            r51 = r47
            r56 = r51
            r60 = r56
            r61 = r60
            r62 = r61
            r63 = r62
            r27 = r5
            r39 = r27
            r29 = r6
            r36 = r29
        L_0x03fb:
            int r3 = r1.dataPosition()
            if (r3 >= r2) goto L_0x05ee
            int r3 = r1.readInt()
            char r4 = (char) r3
            r5 = 4
            switch(r4) {
                case 1: goto L_0x05e7;
                case 2: goto L_0x05e0;
                case 3: goto L_0x05d5;
                case 4: goto L_0x05ca;
                case 5: goto L_0x05c3;
                case 6: goto L_0x05b8;
                case 7: goto L_0x05ad;
                case 8: goto L_0x05a5;
                case 9: goto L_0x059d;
                case 10: goto L_0x0595;
                case 11: goto L_0x0589;
                case 12: goto L_0x0581;
                case 13: goto L_0x0579;
                case 14: goto L_0x0571;
                case 15: goto L_0x0569;
                case 16: goto L_0x0561;
                case 17: goto L_0x040a;
                case 18: goto L_0x0559;
                case 19: goto L_0x0551;
                case 20: goto L_0x0546;
                case 21: goto L_0x053e;
                case 22: goto L_0x040a;
                case 23: goto L_0x040a;
                case 24: goto L_0x040a;
                case 25: goto L_0x0536;
                case 26: goto L_0x052e;
                case 27: goto L_0x0526;
                case 28: goto L_0x051e;
                case 29: goto L_0x0512;
                case 30: goto L_0x050a;
                case 31: goto L_0x0502;
                case 32: goto L_0x040a;
                case 33: goto L_0x04fa;
                case 34: goto L_0x04ef;
                case 35: goto L_0x04e7;
                case 36: goto L_0x04df;
                case 37: goto L_0x04d7;
                case 38: goto L_0x040a;
                case 39: goto L_0x04cf;
                case 40: goto L_0x04c7;
                case 41: goto L_0x04bf;
                case 42: goto L_0x04b7;
                case 43: goto L_0x04af;
                case 44: goto L_0x04a7;
                case 45: goto L_0x049f;
                case 46: goto L_0x0493;
                case 47: goto L_0x048b;
                case 48: goto L_0x0483;
                case 49: goto L_0x047b;
                case 50: goto L_0x0474;
                case 51: goto L_0x046d;
                case 52: goto L_0x0466;
                case 53: goto L_0x045f;
                case 54: goto L_0x0458;
                case 55: goto L_0x0451;
                case 56: goto L_0x044a;
                case 57: goto L_0x0443;
                case 58: goto L_0x043c;
                case 59: goto L_0x0435;
                case 60: goto L_0x042e;
                case 61: goto L_0x0427;
                case 62: goto L_0x040a;
                case 63: goto L_0x041c;
                case 64: goto L_0x0415;
                case 65: goto L_0x040e;
                default: goto L_0x040a;
            }
        L_0x040a:
            android.support.v4.media.session.b.J(r1, r3)
            goto L_0x03fb
        L_0x040e:
            android.os.Bundle r3 = android.support.v4.media.session.b.e(r1, r3)
            r68 = r3
            goto L_0x03fb
        L_0x0415:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r67 = r3
            goto L_0x03fb
        L_0x041c:
            android.os.Parcelable$Creator<com.google.android.gms.internal.ads.W9> r4 = com.google.android.gms.internal.ads.W9.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            com.google.android.gms.internal.ads.W9 r3 = (com.google.android.gms.internal.ads.W9) r3
            r66 = r3
            goto L_0x03fb
        L_0x0427:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r65 = r3
            goto L_0x03fb
        L_0x042e:
            java.util.ArrayList r3 = android.support.v4.media.session.b.k(r1, r3)
            r64 = r3
            goto L_0x03fb
        L_0x0435:
            boolean r3 = android.support.v4.media.session.b.B(r1, r3)
            r63 = r3
            goto L_0x03fb
        L_0x043c:
            boolean r3 = android.support.v4.media.session.b.B(r1, r3)
            r62 = r3
            goto L_0x03fb
        L_0x0443:
            boolean r3 = android.support.v4.media.session.b.B(r1, r3)
            r61 = r3
            goto L_0x03fb
        L_0x044a:
            int r3 = android.support.v4.media.session.b.F(r1, r3)
            r60 = r3
            goto L_0x03fb
        L_0x0451:
            java.util.ArrayList r3 = android.support.v4.media.session.b.k(r1, r3)
            r59 = r3
            goto L_0x03fb
        L_0x0458:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r58 = r3
            goto L_0x03fb
        L_0x045f:
            java.util.ArrayList r3 = android.support.v4.media.session.b.g(r1, r3)
            r57 = r3
            goto L_0x03fb
        L_0x0466:
            boolean r3 = android.support.v4.media.session.b.B(r1, r3)
            r56 = r3
            goto L_0x03fb
        L_0x046d:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r55 = r3
            goto L_0x03fb
        L_0x0474:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r54 = r3
            goto L_0x03fb
        L_0x047b:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r53 = r3
            goto L_0x03fb
        L_0x0483:
            android.os.Bundle r3 = android.support.v4.media.session.b.e(r1, r3)
            r52 = r3
            goto L_0x03fb
        L_0x048b:
            boolean r3 = android.support.v4.media.session.b.B(r1, r3)
            r51 = r3
            goto L_0x03fb
        L_0x0493:
            android.os.Parcelable$Creator<M1.z0> r4 = M1.C0177z0.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            M1.z0 r3 = (M1.C0177z0) r3
            r50 = r3
            goto L_0x03fb
        L_0x049f:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r49 = r3
            goto L_0x03fb
        L_0x04a7:
            android.os.Bundle r3 = android.support.v4.media.session.b.e(r1, r3)
            r48 = r3
            goto L_0x03fb
        L_0x04af:
            int r3 = android.support.v4.media.session.b.F(r1, r3)
            r47 = r3
            goto L_0x03fb
        L_0x04b7:
            boolean r3 = android.support.v4.media.session.b.B(r1, r3)
            r46 = r3
            goto L_0x03fb
        L_0x04bf:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r45 = r3
            goto L_0x03fb
        L_0x04c7:
            boolean r3 = android.support.v4.media.session.b.B(r1, r3)
            r40 = r3
            goto L_0x03fb
        L_0x04cf:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r44 = r3
            goto L_0x03fb
        L_0x04d7:
            boolean r3 = android.support.v4.media.session.b.B(r1, r3)
            r43 = r3
            goto L_0x03fb
        L_0x04df:
            int r3 = android.support.v4.media.session.b.F(r1, r3)
            r42 = r3
            goto L_0x03fb
        L_0x04e7:
            int r3 = android.support.v4.media.session.b.F(r1, r3)
            r41 = r3
            goto L_0x03fb
        L_0x04ef:
            android.support.v4.media.session.b.R(r1, r3, r5)
            float r3 = r1.readFloat()
            r39 = r3
            goto L_0x03fb
        L_0x04fa:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r38 = r3
            goto L_0x03fb
        L_0x0502:
            long r3 = android.support.v4.media.session.b.G(r1, r3)
            r36 = r3
            goto L_0x03fb
        L_0x050a:
            java.util.ArrayList r3 = android.support.v4.media.session.b.k(r1, r3)
            r35 = r3
            goto L_0x03fb
        L_0x0512:
            android.os.Parcelable$Creator<com.google.android.gms.internal.ads.D8> r4 = com.google.android.gms.internal.ads.D8.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            com.google.android.gms.internal.ads.D8 r3 = (com.google.android.gms.internal.ads.D8) r3
            r34 = r3
            goto L_0x03fb
        L_0x051e:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r33 = r3
            goto L_0x03fb
        L_0x0526:
            java.util.ArrayList r3 = android.support.v4.media.session.b.k(r1, r3)
            r32 = r3
            goto L_0x03fb
        L_0x052e:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r31 = r3
            goto L_0x03fb
        L_0x0536:
            long r3 = android.support.v4.media.session.b.G(r1, r3)
            r29 = r3
            goto L_0x03fb
        L_0x053e:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r28 = r3
            goto L_0x03fb
        L_0x0546:
            android.support.v4.media.session.b.R(r1, r3, r5)
            float r3 = r1.readFloat()
            r27 = r3
            goto L_0x03fb
        L_0x0551:
            int r3 = android.support.v4.media.session.b.F(r1, r3)
            r26 = r3
            goto L_0x03fb
        L_0x0559:
            int r3 = android.support.v4.media.session.b.F(r1, r3)
            r25 = r3
            goto L_0x03fb
        L_0x0561:
            boolean r3 = android.support.v4.media.session.b.B(r1, r3)
            r24 = r3
            goto L_0x03fb
        L_0x0569:
            android.os.Bundle r3 = android.support.v4.media.session.b.e(r1, r3)
            r23 = r3
            goto L_0x03fb
        L_0x0571:
            java.util.ArrayList r3 = android.support.v4.media.session.b.k(r1, r3)
            r22 = r3
            goto L_0x03fb
        L_0x0579:
            int r3 = android.support.v4.media.session.b.F(r1, r3)
            r21 = r3
            goto L_0x03fb
        L_0x0581:
            android.os.Bundle r3 = android.support.v4.media.session.b.e(r1, r3)
            r20 = r3
            goto L_0x03fb
        L_0x0589:
            android.os.Parcelable$Creator<Q1.a> r4 = Q1.a.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            Q1.a r3 = (Q1.a) r3
            r19 = r3
            goto L_0x03fb
        L_0x0595:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r18 = r3
            goto L_0x03fb
        L_0x059d:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r17 = r3
            goto L_0x03fb
        L_0x05a5:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r16 = r3
            goto L_0x03fb
        L_0x05ad:
            android.os.Parcelable$Creator r4 = android.content.pm.PackageInfo.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            android.content.pm.PackageInfo r3 = (android.content.pm.PackageInfo) r3
            r15 = r3
            goto L_0x03fb
        L_0x05b8:
            android.os.Parcelable$Creator r4 = android.content.pm.ApplicationInfo.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            android.content.pm.ApplicationInfo r3 = (android.content.pm.ApplicationInfo) r3
            r14 = r3
            goto L_0x03fb
        L_0x05c3:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r13 = r3
            goto L_0x03fb
        L_0x05ca:
            android.os.Parcelable$Creator<M1.e1> r4 = M1.e1.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            M1.e1 r3 = (M1.e1) r3
            r12 = r3
            goto L_0x03fb
        L_0x05d5:
            android.os.Parcelable$Creator<M1.b1> r4 = M1.b1.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            M1.b1 r3 = (M1.b1) r3
            r11 = r3
            goto L_0x03fb
        L_0x05e0:
            android.os.Bundle r3 = android.support.v4.media.session.b.e(r1, r3)
            r10 = r3
            goto L_0x03fb
        L_0x05e7:
            int r3 = android.support.v4.media.session.b.F(r1, r3)
            r9 = r3
            goto L_0x03fb
        L_0x05ee:
            android.support.v4.media.session.b.q(r1, r2)
            com.google.android.gms.internal.ads.bc r8 = new com.google.android.gms.internal.ads.bc
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r31, r32, r33, r34, r35, r36, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68)
            return r8
        L_0x05f7:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = r3
        L_0x05fd:
            int r5 = r1.dataPosition()
            if (r5 >= r2) goto L_0x061c
            int r5 = r1.readInt()
            char r6 = (char) r5
            r7 = 1
            if (r6 == r7) goto L_0x0617
            r7 = 2
            if (r6 == r7) goto L_0x0612
            android.support.v4.media.session.b.J(r1, r5)
            goto L_0x05fd
        L_0x0612:
            android.os.IBinder r4 = android.support.v4.media.session.b.D(r1, r5)
            goto L_0x05fd
        L_0x0617:
            android.os.IBinder r3 = android.support.v4.media.session.b.D(r1, r5)
            goto L_0x05fd
        L_0x061c:
            android.support.v4.media.session.b.q(r1, r2)
            com.google.android.gms.internal.ads.Wb r1 = new com.google.android.gms.internal.ads.Wb
            r1.<init>(r3, r4)
            return r1
        L_0x0625:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = r3
            r5 = r4
        L_0x062c:
            int r6 = r1.dataPosition()
            if (r6 >= r2) goto L_0x0653
            int r6 = r1.readInt()
            char r7 = (char) r6
            r8 = 1
            if (r7 == r8) goto L_0x064e
            r8 = 2
            if (r7 == r8) goto L_0x0649
            r8 = 3
            if (r7 == r8) goto L_0x0644
            android.support.v4.media.session.b.J(r1, r6)
            goto L_0x062c
        L_0x0644:
            int r5 = android.support.v4.media.session.b.F(r1, r6)
            goto L_0x062c
        L_0x0649:
            int r4 = android.support.v4.media.session.b.F(r1, r6)
            goto L_0x062c
        L_0x064e:
            int r3 = android.support.v4.media.session.b.F(r1, r6)
            goto L_0x062c
        L_0x0653:
            android.support.v4.media.session.b.q(r1, r2)
            com.google.android.gms.internal.ads.sb r1 = new com.google.android.gms.internal.ads.sb
            r1.<init>(r3, r4, r5)
            return r1
        L_0x065c:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            r5 = r3
            r6 = r4
            r4 = r5
        L_0x0665:
            int r7 = r1.dataPosition()
            if (r7 >= r2) goto L_0x0695
            int r7 = r1.readInt()
            char r8 = (char) r7
            r9 = 1
            if (r8 == r9) goto L_0x0690
            r9 = 2
            if (r8 == r9) goto L_0x068b
            r9 = 3
            if (r8 == r9) goto L_0x0686
            r9 = 1000(0x3e8, float:1.401E-42)
            if (r8 == r9) goto L_0x0681
            android.support.v4.media.session.b.J(r1, r7)
            goto L_0x0665
        L_0x0681:
            int r3 = android.support.v4.media.session.b.F(r1, r7)
            goto L_0x0665
        L_0x0686:
            int r5 = android.support.v4.media.session.b.F(r1, r7)
            goto L_0x0665
        L_0x068b:
            java.lang.String r6 = android.support.v4.media.session.b.i(r1, r7)
            goto L_0x0665
        L_0x0690:
            int r4 = android.support.v4.media.session.b.F(r1, r7)
            goto L_0x0665
        L_0x0695:
            android.support.v4.media.session.b.q(r1, r2)
            com.google.android.gms.internal.ads.W9 r1 = new com.google.android.gms.internal.ads.W9
            r1.<init>(r3, r4, r5, r6)
            return r1
        L_0x069e:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = r3
        L_0x06a4:
            int r5 = r1.dataPosition()
            if (r5 >= r2) goto L_0x06c3
            int r5 = r1.readInt()
            char r6 = (char) r5
            r7 = 1
            if (r6 == r7) goto L_0x06be
            r7 = 2
            if (r6 == r7) goto L_0x06b9
            android.support.v4.media.session.b.J(r1, r5)
            goto L_0x06a4
        L_0x06b9:
            android.os.Bundle r4 = android.support.v4.media.session.b.e(r1, r5)
            goto L_0x06a4
        L_0x06be:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r5)
            goto L_0x06a4
        L_0x06c3:
            android.support.v4.media.session.b.q(r1, r2)
            com.google.android.gms.internal.ads.V9 r1 = new com.google.android.gms.internal.ads.V9
            r1.<init>(r4, r3)
            return r1
        L_0x06cc:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            r5 = r4
            r6 = r5
            r4 = r3
        L_0x06d5:
            int r7 = r1.dataPosition()
            if (r7 >= r2) goto L_0x0704
            int r7 = r1.readInt()
            char r8 = (char) r7
            r9 = 1
            if (r8 == r9) goto L_0x06ff
            r9 = 2
            if (r8 == r9) goto L_0x06fa
            r9 = 3
            if (r8 == r9) goto L_0x06f5
            r9 = 4
            if (r8 == r9) goto L_0x06f0
            android.support.v4.media.session.b.J(r1, r7)
            goto L_0x06d5
        L_0x06f0:
            java.lang.String r4 = android.support.v4.media.session.b.i(r1, r7)
            goto L_0x06d5
        L_0x06f5:
            int r6 = android.support.v4.media.session.b.F(r1, r7)
            goto L_0x06d5
        L_0x06fa:
            boolean r5 = android.support.v4.media.session.b.B(r1, r7)
            goto L_0x06d5
        L_0x06ff:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r7)
            goto L_0x06d5
        L_0x0704:
            android.support.v4.media.session.b.q(r1, r2)
            com.google.android.gms.internal.ads.O9 r1 = new com.google.android.gms.internal.ads.O9
            r1.<init>(r3, r6, r4, r5)
            return r1
        L_0x070d:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r5 = 0
            r6 = 0
            r15 = r3
            r8 = r5
            r10 = r8
            r14 = r10
            r9 = r6
            r11 = r9
            r12 = r11
            r13 = r12
        L_0x071d:
            int r3 = r1.dataPosition()
            if (r3 >= r2) goto L_0x075f
            int r3 = r1.readInt()
            char r4 = (char) r3
            switch(r4) {
                case 1: goto L_0x0759;
                case 2: goto L_0x0753;
                case 3: goto L_0x074d;
                case 4: goto L_0x0747;
                case 5: goto L_0x0741;
                case 6: goto L_0x073b;
                case 7: goto L_0x0735;
                case 8: goto L_0x072f;
                default: goto L_0x072b;
            }
        L_0x072b:
            android.support.v4.media.session.b.J(r1, r3)
            goto L_0x071d
        L_0x072f:
            long r3 = android.support.v4.media.session.b.G(r1, r3)
            r15 = r3
            goto L_0x071d
        L_0x0735:
            boolean r3 = android.support.v4.media.session.b.B(r1, r3)
            r14 = r3
            goto L_0x071d
        L_0x073b:
            java.lang.String[] r3 = android.support.v4.media.session.b.j(r1, r3)
            r13 = r3
            goto L_0x071d
        L_0x0741:
            java.lang.String[] r3 = android.support.v4.media.session.b.j(r1, r3)
            r12 = r3
            goto L_0x071d
        L_0x0747:
            byte[] r3 = android.support.v4.media.session.b.f(r1, r3)
            r11 = r3
            goto L_0x071d
        L_0x074d:
            int r3 = android.support.v4.media.session.b.F(r1, r3)
            r10 = r3
            goto L_0x071d
        L_0x0753:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r9 = r3
            goto L_0x071d
        L_0x0759:
            boolean r3 = android.support.v4.media.session.b.B(r1, r3)
            r8 = r3
            goto L_0x071d
        L_0x075f:
            android.support.v4.media.session.b.q(r1, r2)
            com.google.android.gms.internal.ads.J9 r7 = new com.google.android.gms.internal.ads.J9
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15)
            return r7
        L_0x0768:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = r3
            r5 = r4
        L_0x076f:
            int r6 = r1.dataPosition()
            if (r6 >= r2) goto L_0x0796
            int r6 = r1.readInt()
            char r7 = (char) r6
            r8 = 1
            if (r7 == r8) goto L_0x0791
            r8 = 2
            if (r7 == r8) goto L_0x078c
            r8 = 3
            if (r7 == r8) goto L_0x0787
            android.support.v4.media.session.b.J(r1, r6)
            goto L_0x076f
        L_0x0787:
            java.lang.String[] r5 = android.support.v4.media.session.b.j(r1, r6)
            goto L_0x076f
        L_0x078c:
            java.lang.String[] r4 = android.support.v4.media.session.b.j(r1, r6)
            goto L_0x076f
        L_0x0791:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r6)
            goto L_0x076f
        L_0x0796:
            android.support.v4.media.session.b.q(r1, r2)
            com.google.android.gms.internal.ads.I9 r1 = new com.google.android.gms.internal.ads.I9
            r1.<init>(r3, r4, r5)
            return r1
        L_0x079f:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            r6 = r3
            r7 = r6
            r8 = r7
            r9 = r8
            r10 = r9
            r12 = r10
            r13 = r12
            r14 = r13
            r15 = r14
            r16 = r15
            r11 = r4
        L_0x07b1:
            int r3 = r1.dataPosition()
            if (r3 >= r2) goto L_0x07ff
            int r3 = r1.readInt()
            char r4 = (char) r3
            switch(r4) {
                case 1: goto L_0x07fa;
                case 2: goto L_0x07f5;
                case 3: goto L_0x07f0;
                case 4: goto L_0x07eb;
                case 5: goto L_0x07e6;
                case 6: goto L_0x07dc;
                case 7: goto L_0x07d7;
                case 8: goto L_0x07d2;
                case 9: goto L_0x07cd;
                case 10: goto L_0x07c8;
                case 11: goto L_0x07c3;
                default: goto L_0x07bf;
            }
        L_0x07bf:
            android.support.v4.media.session.b.J(r1, r3)
            goto L_0x07b1
        L_0x07c3:
            int r16 = android.support.v4.media.session.b.F(r1, r3)
            goto L_0x07b1
        L_0x07c8:
            boolean r15 = android.support.v4.media.session.b.B(r1, r3)
            goto L_0x07b1
        L_0x07cd:
            int r14 = android.support.v4.media.session.b.F(r1, r3)
            goto L_0x07b1
        L_0x07d2:
            int r13 = android.support.v4.media.session.b.F(r1, r3)
            goto L_0x07b1
        L_0x07d7:
            boolean r12 = android.support.v4.media.session.b.B(r1, r3)
            goto L_0x07b1
        L_0x07dc:
            android.os.Parcelable$Creator<M1.Y0> r4 = M1.Y0.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            r11 = r3
            M1.Y0 r11 = (M1.Y0) r11
            goto L_0x07b1
        L_0x07e6:
            int r10 = android.support.v4.media.session.b.F(r1, r3)
            goto L_0x07b1
        L_0x07eb:
            boolean r9 = android.support.v4.media.session.b.B(r1, r3)
            goto L_0x07b1
        L_0x07f0:
            int r8 = android.support.v4.media.session.b.F(r1, r3)
            goto L_0x07b1
        L_0x07f5:
            boolean r7 = android.support.v4.media.session.b.B(r1, r3)
            goto L_0x07b1
        L_0x07fa:
            int r6 = android.support.v4.media.session.b.F(r1, r3)
            goto L_0x07b1
        L_0x07ff:
            android.support.v4.media.session.b.q(r1, r2)
            com.google.android.gms.internal.ads.D8 r5 = new com.google.android.gms.internal.ads.D8
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return r5
        L_0x0808:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            r5 = 0
            r15 = r3
            r19 = r15
            r8 = r4
            r11 = r8
            r12 = r11
            r13 = r12
            r14 = r13
            r18 = r14
            r9 = r5
            r16 = r9
        L_0x081d:
            int r3 = r1.dataPosition()
            if (r3 >= r2) goto L_0x086e
            int r3 = r1.readInt()
            char r4 = (char) r3
            switch(r4) {
                case 2: goto L_0x0868;
                case 3: goto L_0x0862;
                case 4: goto L_0x085c;
                case 5: goto L_0x0856;
                case 6: goto L_0x0850;
                case 7: goto L_0x084a;
                case 8: goto L_0x0844;
                case 9: goto L_0x083d;
                case 10: goto L_0x0836;
                case 11: goto L_0x082f;
                default: goto L_0x082b;
            }
        L_0x082b:
            android.support.v4.media.session.b.J(r1, r3)
            goto L_0x081d
        L_0x082f:
            int r3 = android.support.v4.media.session.b.F(r1, r3)
            r19 = r3
            goto L_0x081d
        L_0x0836:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r18 = r3
            goto L_0x081d
        L_0x083d:
            long r3 = android.support.v4.media.session.b.G(r1, r3)
            r16 = r3
            goto L_0x081d
        L_0x0844:
            boolean r3 = android.support.v4.media.session.b.B(r1, r3)
            r15 = r3
            goto L_0x081d
        L_0x084a:
            android.os.Bundle r3 = android.support.v4.media.session.b.e(r1, r3)
            r14 = r3
            goto L_0x081d
        L_0x0850:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r13 = r3
            goto L_0x081d
        L_0x0856:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r12 = r3
            goto L_0x081d
        L_0x085c:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r11 = r3
            goto L_0x081d
        L_0x0862:
            long r3 = android.support.v4.media.session.b.G(r1, r3)
            r9 = r3
            goto L_0x081d
        L_0x0868:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r8 = r3
            goto L_0x081d
        L_0x086e:
            android.support.v4.media.session.b.q(r1, r2)
            com.google.android.gms.internal.ads.s6 r7 = new com.google.android.gms.internal.ads.s6
            r7.<init>(r8, r9, r11, r12, r13, r14, r15, r16, r18, r19)
            return r7
        L_0x0877:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            r6 = 0
            r9 = r3
            r10 = r9
            r13 = r10
            r11 = r4
            r8 = r6
        L_0x0884:
            int r3 = r1.dataPosition()
            if (r3 >= r2) goto L_0x08c4
            int r3 = r1.readInt()
            char r4 = (char) r3
            r5 = 2
            if (r4 == r5) goto L_0x08ba
            r5 = 3
            if (r4 == r5) goto L_0x08b4
            r5 = 4
            if (r4 == r5) goto L_0x08ae
            r5 = 5
            if (r4 == r5) goto L_0x08a8
            r5 = 6
            if (r4 == r5) goto L_0x08a2
            android.support.v4.media.session.b.J(r1, r3)
            goto L_0x0884
        L_0x08a2:
            boolean r3 = android.support.v4.media.session.b.B(r1, r3)
            r13 = r3
            goto L_0x0884
        L_0x08a8:
            long r3 = android.support.v4.media.session.b.G(r1, r3)
            r11 = r3
            goto L_0x0884
        L_0x08ae:
            boolean r3 = android.support.v4.media.session.b.B(r1, r3)
            r10 = r3
            goto L_0x0884
        L_0x08b4:
            boolean r3 = android.support.v4.media.session.b.B(r1, r3)
            r9 = r3
            goto L_0x0884
        L_0x08ba:
            android.os.Parcelable$Creator r4 = android.os.ParcelFileDescriptor.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            android.os.ParcelFileDescriptor r3 = (android.os.ParcelFileDescriptor) r3
            r8 = r3
            goto L_0x0884
        L_0x08c4:
            android.support.v4.media.session.b.q(r1, r2)
            com.google.android.gms.internal.ads.p6 r7 = new com.google.android.gms.internal.ads.p6
            r7.<init>(r8, r9, r10, r11, r13)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1586q6.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    public final /* synthetic */ Object[] newArray(int i6) {
        switch (this.f16049a) {
            case 0:
                return new C1542p6[i6];
            case 1:
                return new C1673s6[i6];
            case 2:
                return new D8[i6];
            case 3:
                return new I9[i6];
            case 4:
                return new J9[i6];
            case 5:
                return new O9[i6];
            case 6:
                return new V9[i6];
            case 7:
                return new W9[i6];
            case 8:
                return new C1685sb[i6];
            case 9:
                return new C0848Wb[i6];
            case 10:
                return new C0941bc[i6];
            case 11:
                return new C0985cc[i6];
            case 12:
                return new C1030dc[i6];
            case 13:
                return new C1423mc[i6];
            case 14:
                return new C1862wc[i6];
            case 15:
                return new C0695Ac[i6];
            case 16:
                return new C0807Qc[i6];
            case 17:
                return new C0842Vc[i6];
            case 18:
                return new C1687sd[i6];
            case 19:
                return new Tq[i6];
            case 20:
                return new Ss[i6];
            case 21:
                return new Us[i6];
            case Build.API_LEVELS.API_22 /*22*/:
                return new Vs[i6];
            case Build.API_LEVELS.API_23 /*23*/:
                return new Ys[i6];
            case 24:
                return new Zs[i6];
            case Build.API_LEVELS.API_25 /*25*/:
                return new C1375lF[i6];
            default:
                return new ZE[i6];
        }
    }
}
