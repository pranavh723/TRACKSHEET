package com.google.android.gms.internal.ads;

import java.util.Locale;
import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.ads.ii  reason: case insensitive filesystem */
public abstract class C1254ii {

    /* renamed from: a  reason: collision with root package name */
    public static final byte[] f14577a = {0, 0, 0, 1};

    /* renamed from: b  reason: collision with root package name */
    public static final String[] f14578b = {"", "A", "B", "C"};

    /* renamed from: c  reason: collision with root package name */
    public static final Pattern f14579c = Pattern.compile("^\\D?(\\d+)$");

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00fc  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0102  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.util.Pair a(com.google.android.gms.internal.ads.WG r21) {
        /*
            r0 = r21
            java.lang.String r1 = r0.j
            r2 = 0
            if (r1 != 0) goto L_0x0008
            return r2
        L_0x0008:
            java.lang.String r3 = "\\."
            java.lang.String[] r1 = r1.split(r3)
            java.lang.String r3 = r0.f12553m
            java.lang.String r4 = "video/dolby-vision"
            boolean r3 = r4.equals(r3)
            r7 = 256(0x100, float:3.59E-43)
            r8 = 512(0x200, float:7.175E-43)
            r9 = 32
            r10 = 64
            r11 = 4096(0x1000, float:5.74E-42)
            r12 = 8
            r13 = 16
            r14 = 3
            r15 = 4
            r16 = r2
            r2 = 2
            r17 = 2048(0x800, float:2.87E-42)
            r4 = 1
            r18 = 1024(0x400, float:1.435E-42)
            java.lang.String r5 = "CodecSpecificDataUtil"
            r19 = 128(0x80, float:1.794E-43)
            java.lang.String r6 = r0.j
            if (r3 == 0) goto L_0x01d0
            int r0 = r1.length
            if (r0 >= r14) goto L_0x003f
            java.lang.String r0 = "Ignoring malformed Dolby Vision codec string: "
            androidx.fragment.app.C0564w.t(r6, r0, r5)
            return r16
        L_0x003f:
            java.util.regex.Pattern r0 = f14579c
            r3 = r1[r4]
            java.util.regex.Matcher r0 = r0.matcher(r3)
            boolean r3 = r0.matches()
            if (r3 != 0) goto L_0x0053
            java.lang.String r0 = "Ignoring malformed Dolby Vision codec string: "
            androidx.fragment.app.C0564w.t(r6, r0, r5)
            return r16
        L_0x0053:
            java.lang.String r0 = r0.group(r4)
            if (r0 != 0) goto L_0x005d
        L_0x0059:
            r3 = r16
            goto L_0x00fa
        L_0x005d:
            int r3 = r0.hashCode()
            r6 = 1567(0x61f, float:2.196E-42)
            if (r3 == r6) goto L_0x00ee
            switch(r3) {
                case 1536: goto L_0x00e1;
                case 1537: goto L_0x00d4;
                case 1538: goto L_0x00c7;
                case 1539: goto L_0x00ba;
                case 1540: goto L_0x00ad;
                case 1541: goto L_0x00a0;
                case 1542: goto L_0x0093;
                case 1543: goto L_0x0085;
                case 1544: goto L_0x0077;
                case 1545: goto L_0x0069;
                default: goto L_0x0068;
            }
        L_0x0068:
            goto L_0x0059
        L_0x0069:
            java.lang.String r3 = "09"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L_0x0059
            java.lang.Integer r3 = java.lang.Integer.valueOf(r8)
            goto L_0x00fa
        L_0x0077:
            java.lang.String r3 = "08"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L_0x0059
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            goto L_0x00fa
        L_0x0085:
            java.lang.String r3 = "07"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L_0x0059
            java.lang.Integer r3 = java.lang.Integer.valueOf(r19)
            goto L_0x00fa
        L_0x0093:
            java.lang.String r3 = "06"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L_0x0059
            java.lang.Integer r3 = java.lang.Integer.valueOf(r10)
            goto L_0x00fa
        L_0x00a0:
            java.lang.String r3 = "05"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L_0x0059
            java.lang.Integer r3 = java.lang.Integer.valueOf(r9)
            goto L_0x00fa
        L_0x00ad:
            java.lang.String r3 = "04"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L_0x0059
            java.lang.Integer r3 = java.lang.Integer.valueOf(r13)
            goto L_0x00fa
        L_0x00ba:
            java.lang.String r3 = "03"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L_0x0059
            java.lang.Integer r3 = java.lang.Integer.valueOf(r12)
            goto L_0x00fa
        L_0x00c7:
            java.lang.String r3 = "02"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L_0x0059
            java.lang.Integer r3 = java.lang.Integer.valueOf(r15)
            goto L_0x00fa
        L_0x00d4:
            java.lang.String r3 = "01"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L_0x0059
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            goto L_0x00fa
        L_0x00e1:
            java.lang.String r3 = "00"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L_0x0059
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            goto L_0x00fa
        L_0x00ee:
            java.lang.String r3 = "10"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L_0x0059
            java.lang.Integer r3 = java.lang.Integer.valueOf(r18)
        L_0x00fa:
            if (r3 != 0) goto L_0x0102
            java.lang.String r1 = "Unknown Dolby Vision profile string: "
            androidx.fragment.app.C0564w.t(r0, r1, r5)
            return r16
        L_0x0102:
            r0 = r1[r2]
            if (r0 != 0) goto L_0x010a
        L_0x0106:
            r1 = r16
            goto L_0x01c2
        L_0x010a:
            int r1 = r0.hashCode()
            switch(r1) {
                case 1537: goto L_0x01b6;
                case 1538: goto L_0x01a9;
                case 1539: goto L_0x019c;
                case 1540: goto L_0x018f;
                case 1541: goto L_0x0182;
                case 1542: goto L_0x0175;
                case 1543: goto L_0x0168;
                case 1544: goto L_0x015b;
                case 1545: goto L_0x014d;
                default: goto L_0x0111;
            }
        L_0x0111:
            switch(r1) {
                case 1567: goto L_0x013f;
                case 1568: goto L_0x0131;
                case 1569: goto L_0x0123;
                case 1570: goto L_0x0115;
                default: goto L_0x0114;
            }
        L_0x0114:
            goto L_0x0106
        L_0x0115:
            java.lang.String r1 = "13"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0106
            java.lang.Integer r1 = java.lang.Integer.valueOf(r11)
            goto L_0x01c2
        L_0x0123:
            java.lang.String r1 = "12"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0106
            java.lang.Integer r1 = java.lang.Integer.valueOf(r17)
            goto L_0x01c2
        L_0x0131:
            java.lang.String r1 = "11"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0106
            java.lang.Integer r1 = java.lang.Integer.valueOf(r18)
            goto L_0x01c2
        L_0x013f:
            java.lang.String r1 = "10"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0106
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
            goto L_0x01c2
        L_0x014d:
            java.lang.String r1 = "09"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0106
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)
            goto L_0x01c2
        L_0x015b:
            java.lang.String r1 = "08"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0106
            java.lang.Integer r1 = java.lang.Integer.valueOf(r19)
            goto L_0x01c2
        L_0x0168:
            java.lang.String r1 = "07"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0106
            java.lang.Integer r1 = java.lang.Integer.valueOf(r10)
            goto L_0x01c2
        L_0x0175:
            java.lang.String r1 = "06"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0106
            java.lang.Integer r1 = java.lang.Integer.valueOf(r9)
            goto L_0x01c2
        L_0x0182:
            java.lang.String r1 = "05"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0106
            java.lang.Integer r1 = java.lang.Integer.valueOf(r13)
            goto L_0x01c2
        L_0x018f:
            java.lang.String r1 = "04"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0106
            java.lang.Integer r1 = java.lang.Integer.valueOf(r12)
            goto L_0x01c2
        L_0x019c:
            java.lang.String r1 = "03"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0106
            java.lang.Integer r1 = java.lang.Integer.valueOf(r15)
            goto L_0x01c2
        L_0x01a9:
            java.lang.String r1 = "02"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0106
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            goto L_0x01c2
        L_0x01b6:
            java.lang.String r1 = "01"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0106
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
        L_0x01c2:
            if (r1 != 0) goto L_0x01ca
            java.lang.String r1 = "Unknown Dolby Vision level string: "
            androidx.fragment.app.C0564w.t(r0, r1, r5)
            return r16
        L_0x01ca:
            android.util.Pair r0 = new android.util.Pair
            r0.<init>(r3, r1)
            return r0
        L_0x01d0:
            r3 = 0
            r7 = r1[r3]
            int r20 = r7.hashCode()
            r8 = 6
            r9 = -1
            switch(r20) {
                case 3004662: goto L_0x0223;
                case 3006243: goto L_0x0219;
                case 3006244: goto L_0x020f;
                case 3199032: goto L_0x0205;
                case 3214780: goto L_0x01fb;
                case 3356560: goto L_0x01f1;
                case 3475740: goto L_0x01e7;
                case 3624515: goto L_0x01dd;
                default: goto L_0x01dc;
            }
        L_0x01dc:
            goto L_0x022d
        L_0x01dd:
            java.lang.String r10 = "vp09"
            boolean r7 = r7.equals(r10)
            if (r7 == 0) goto L_0x022d
            r7 = r14
            goto L_0x022e
        L_0x01e7:
            java.lang.String r10 = "s263"
            boolean r7 = r7.equals(r10)
            if (r7 == 0) goto L_0x022d
            r7 = r3
            goto L_0x022e
        L_0x01f1:
            java.lang.String r10 = "mp4a"
            boolean r7 = r7.equals(r10)
            if (r7 == 0) goto L_0x022d
            r7 = 7
            goto L_0x022e
        L_0x01fb:
            java.lang.String r10 = "hvc1"
            boolean r7 = r7.equals(r10)
            if (r7 == 0) goto L_0x022d
            r7 = 5
            goto L_0x022e
        L_0x0205:
            java.lang.String r10 = "hev1"
            boolean r7 = r7.equals(r10)
            if (r7 == 0) goto L_0x022d
            r7 = r15
            goto L_0x022e
        L_0x020f:
            java.lang.String r10 = "avc2"
            boolean r7 = r7.equals(r10)
            if (r7 == 0) goto L_0x022d
            r7 = r2
            goto L_0x022e
        L_0x0219:
            java.lang.String r10 = "avc1"
            boolean r7 = r7.equals(r10)
            if (r7 == 0) goto L_0x022d
            r7 = r4
            goto L_0x022e
        L_0x0223:
            java.lang.String r10 = "av01"
            boolean r7 = r7.equals(r10)
            if (r7 == 0) goto L_0x022d
            r7 = r8
            goto L_0x022e
        L_0x022d:
            r7 = r9
        L_0x022e:
            r10 = 20
            switch(r7) {
                case 0: goto L_0x04b4;
                case 1: goto L_0x03e8;
                case 2: goto L_0x03e8;
                case 3: goto L_0x0354;
                case 4: goto L_0x034d;
                case 5: goto L_0x034d;
                case 6: goto L_0x02a4;
                case 7: goto L_0x0234;
                default: goto L_0x0233;
            }
        L_0x0233:
            return r16
        L_0x0234:
            int r0 = r1.length
            if (r0 == r14) goto L_0x023d
            java.lang.String r0 = "Ignoring malformed MP4A codec string: "
            androidx.fragment.app.C0564w.t(r6, r0, r5)
            return r16
        L_0x023d:
            r0 = r1[r4]     // Catch:{ NumberFormatException -> 0x029b }
            int r0 = java.lang.Integer.parseInt(r0, r13)     // Catch:{ NumberFormatException -> 0x029b }
            java.lang.String r0 = com.google.android.gms.internal.ads.O5.d(r0)     // Catch:{ NumberFormatException -> 0x029b }
            java.lang.String r7 = "audio/mp4a-latm"
            boolean r0 = r7.equals(r0)     // Catch:{ NumberFormatException -> 0x029b }
            if (r0 == 0) goto L_0x029a
            r0 = r1[r2]     // Catch:{ NumberFormatException -> 0x029b }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ NumberFormatException -> 0x029b }
            r1 = 17
            if (r0 == r1) goto L_0x0288
            if (r0 == r10) goto L_0x0286
            r1 = 23
            if (r0 == r1) goto L_0x0283
            r1 = 29
            if (r0 == r1) goto L_0x0280
            r1 = 39
            if (r0 == r1) goto L_0x027d
            r1 = 42
            if (r0 == r1) goto L_0x027a
            switch(r0) {
                case 1: goto L_0x0278;
                case 2: goto L_0x0276;
                case 3: goto L_0x028a;
                case 4: goto L_0x0274;
                case 5: goto L_0x0272;
                case 6: goto L_0x0270;
                default: goto L_0x026e;
            }     // Catch:{ NumberFormatException -> 0x029b }
        L_0x026e:
            r14 = r9
            goto L_0x028a
        L_0x0270:
            r14 = r8
            goto L_0x028a
        L_0x0272:
            r14 = 5
            goto L_0x028a
        L_0x0274:
            r14 = r15
            goto L_0x028a
        L_0x0276:
            r14 = r2
            goto L_0x028a
        L_0x0278:
            r14 = r4
            goto L_0x028a
        L_0x027a:
            r14 = 42
            goto L_0x028a
        L_0x027d:
            r14 = 39
            goto L_0x028a
        L_0x0280:
            r14 = 29
            goto L_0x028a
        L_0x0283:
            r14 = 23
            goto L_0x028a
        L_0x0286:
            r14 = r10
            goto L_0x028a
        L_0x0288:
            r14 = 17
        L_0x028a:
            if (r14 == r9) goto L_0x029a
            android.util.Pair r0 = new android.util.Pair     // Catch:{ NumberFormatException -> 0x029b }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r14)     // Catch:{ NumberFormatException -> 0x029b }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)     // Catch:{ NumberFormatException -> 0x029b }
            r0.<init>(r1, r2)     // Catch:{ NumberFormatException -> 0x029b }
            return r0
        L_0x029a:
            return r16
        L_0x029b:
            java.lang.String r0 = "Ignoring malformed MP4A codec string: "
            androidx.fragment.app.C0564w.t(r6, r0, r5)
        L_0x02a0:
            r2 = r16
            goto L_0x04e6
        L_0x02a4:
            int r7 = r1.length
            if (r7 >= r15) goto L_0x02ad
            java.lang.String r0 = "Ignoring malformed AV1 codec string: "
            androidx.fragment.app.C0564w.t(r6, r0, r5)
            return r16
        L_0x02ad:
            r7 = r1[r4]     // Catch:{ NumberFormatException -> 0x0346 }
            int r7 = java.lang.Integer.parseInt(r7)     // Catch:{ NumberFormatException -> 0x0346 }
            r10 = r1[r2]     // Catch:{ NumberFormatException -> 0x0346 }
            java.lang.String r3 = r10.substring(r3, r2)     // Catch:{ NumberFormatException -> 0x0346 }
            int r3 = java.lang.Integer.parseInt(r3)     // Catch:{ NumberFormatException -> 0x0346 }
            r1 = r1[r14]     // Catch:{ NumberFormatException -> 0x0346 }
            int r1 = java.lang.Integer.parseInt(r1)     // Catch:{ NumberFormatException -> 0x0346 }
            if (r7 == 0) goto L_0x02cb
            java.lang.String r0 = "Unknown AV1 profile: "
            androidx.fragment.app.C0564w.o(r7, r0, r5)
            return r16
        L_0x02cb:
            if (r1 == r12) goto L_0x02ea
            r6 = 10
            if (r1 == r6) goto L_0x02d7
            java.lang.String r0 = "Unknown AV1 bit depth: "
            androidx.fragment.app.C0564w.o(r1, r0, r5)
            return r16
        L_0x02d7:
            com.google.android.gms.internal.ads.SD r0 = r0.f12533A
            if (r0 == 0) goto L_0x02e8
            byte[] r1 = r0.f11787d
            if (r1 != 0) goto L_0x02e6
            r1 = 7
            int r0 = r0.f11786c
            if (r0 == r1) goto L_0x02e6
            if (r0 != r8) goto L_0x02e8
        L_0x02e6:
            r0 = r11
            goto L_0x02eb
        L_0x02e8:
            r0 = r2
            goto L_0x02eb
        L_0x02ea:
            r0 = r4
        L_0x02eb:
            switch(r3) {
                case 0: goto L_0x0330;
                case 1: goto L_0x032f;
                case 2: goto L_0x032d;
                case 3: goto L_0x032b;
                case 4: goto L_0x0329;
                case 5: goto L_0x0326;
                case 6: goto L_0x0323;
                case 7: goto L_0x0320;
                case 8: goto L_0x031d;
                case 9: goto L_0x031a;
                case 10: goto L_0x0317;
                case 11: goto L_0x0314;
                case 12: goto L_0x0312;
                case 13: goto L_0x030f;
                case 14: goto L_0x030c;
                case 15: goto L_0x0308;
                case 16: goto L_0x0305;
                case 17: goto L_0x0302;
                case 18: goto L_0x02ff;
                case 19: goto L_0x02fc;
                case 20: goto L_0x02f9;
                case 21: goto L_0x02f6;
                case 22: goto L_0x02f3;
                case 23: goto L_0x02f0;
                default: goto L_0x02ee;
            }
        L_0x02ee:
            r4 = r9
            goto L_0x0330
        L_0x02f0:
            r4 = 8388608(0x800000, float:1.17549435E-38)
            goto L_0x0330
        L_0x02f3:
            r4 = 4194304(0x400000, float:5.877472E-39)
            goto L_0x0330
        L_0x02f6:
            r4 = 2097152(0x200000, float:2.938736E-39)
            goto L_0x0330
        L_0x02f9:
            r4 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x0330
        L_0x02fc:
            r4 = 524288(0x80000, float:7.34684E-40)
            goto L_0x0330
        L_0x02ff:
            r4 = 262144(0x40000, float:3.67342E-40)
            goto L_0x0330
        L_0x0302:
            r4 = 131072(0x20000, float:1.83671E-40)
            goto L_0x0330
        L_0x0305:
            r4 = 65536(0x10000, float:9.18355E-41)
            goto L_0x0330
        L_0x0308:
            r4 = 32768(0x8000, float:4.5918E-41)
            goto L_0x0330
        L_0x030c:
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L_0x0330
        L_0x030f:
            r4 = 8192(0x2000, float:1.14794E-41)
            goto L_0x0330
        L_0x0312:
            r4 = r11
            goto L_0x0330
        L_0x0314:
            r4 = r17
            goto L_0x0330
        L_0x0317:
            r4 = r18
            goto L_0x0330
        L_0x031a:
            r4 = 512(0x200, float:7.175E-43)
            goto L_0x0330
        L_0x031d:
            r4 = 256(0x100, float:3.59E-43)
            goto L_0x0330
        L_0x0320:
            r4 = r19
            goto L_0x0330
        L_0x0323:
            r4 = 64
            goto L_0x0330
        L_0x0326:
            r4 = 32
            goto L_0x0330
        L_0x0329:
            r4 = r13
            goto L_0x0330
        L_0x032b:
            r4 = r12
            goto L_0x0330
        L_0x032d:
            r4 = r15
            goto L_0x0330
        L_0x032f:
            r4 = r2
        L_0x0330:
            if (r4 != r9) goto L_0x0338
            java.lang.String r0 = "Unknown AV1 level: "
            androidx.fragment.app.C0564w.o(r3, r0, r5)
            return r16
        L_0x0338:
            android.util.Pair r1 = new android.util.Pair
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            r1.<init>(r0, r2)
            return r1
        L_0x0346:
            java.lang.String r0 = "Ignoring malformed AV1 codec string: "
            androidx.fragment.app.C0564w.t(r6, r0, r5)
            goto L_0x02a0
        L_0x034d:
            com.google.android.gms.internal.ads.SD r0 = r0.f12533A
            android.util.Pair r0 = b(r6, r1, r0)
            return r0
        L_0x0354:
            int r0 = r1.length
            if (r0 >= r14) goto L_0x035d
            java.lang.String r0 = "Ignoring malformed VP9 codec string: "
            androidx.fragment.app.C0564w.t(r6, r0, r5)
            return r16
        L_0x035d:
            r0 = r1[r4]     // Catch:{ NumberFormatException -> 0x03e1 }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ NumberFormatException -> 0x03e1 }
            r1 = r1[r2]     // Catch:{ NumberFormatException -> 0x03e1 }
            int r1 = java.lang.Integer.parseInt(r1)     // Catch:{ NumberFormatException -> 0x03e1 }
            if (r0 == 0) goto L_0x0379
            if (r0 == r4) goto L_0x0377
            if (r0 == r2) goto L_0x0375
            if (r0 == r14) goto L_0x0373
            r3 = r9
            goto L_0x037a
        L_0x0373:
            r3 = r12
            goto L_0x037a
        L_0x0375:
            r3 = r15
            goto L_0x037a
        L_0x0377:
            r3 = r2
            goto L_0x037a
        L_0x0379:
            r3 = r4
        L_0x037a:
            if (r3 != r9) goto L_0x0382
            java.lang.String r1 = "Unknown VP9 profile: "
            androidx.fragment.app.C0564w.o(r0, r1, r5)
            return r16
        L_0x0382:
            r0 = 10
            if (r1 == r0) goto L_0x03cb
            r0 = 11
            if (r1 == r0) goto L_0x03ca
            if (r1 == r10) goto L_0x03c8
            r0 = 21
            if (r1 == r0) goto L_0x03c6
            r0 = 30
            if (r1 == r0) goto L_0x03c4
            r0 = 31
            if (r1 == r0) goto L_0x03c1
            r0 = 40
            if (r1 == r0) goto L_0x03be
            r0 = 41
            if (r1 == r0) goto L_0x03bb
            r0 = 50
            if (r1 == r0) goto L_0x03b8
            r0 = 51
            if (r1 == r0) goto L_0x03b5
            switch(r1) {
                case 60: goto L_0x03b2;
                case 61: goto L_0x03b0;
                case 62: goto L_0x03ad;
                default: goto L_0x03ab;
            }
        L_0x03ab:
            r4 = r9
            goto L_0x03cb
        L_0x03ad:
            r4 = 8192(0x2000, float:1.14794E-41)
            goto L_0x03cb
        L_0x03b0:
            r4 = r11
            goto L_0x03cb
        L_0x03b2:
            r4 = r17
            goto L_0x03cb
        L_0x03b5:
            r4 = 512(0x200, float:7.175E-43)
            goto L_0x03cb
        L_0x03b8:
            r4 = 256(0x100, float:3.59E-43)
            goto L_0x03cb
        L_0x03bb:
            r4 = r19
            goto L_0x03cb
        L_0x03be:
            r4 = 64
            goto L_0x03cb
        L_0x03c1:
            r4 = 32
            goto L_0x03cb
        L_0x03c4:
            r4 = r13
            goto L_0x03cb
        L_0x03c6:
            r4 = r12
            goto L_0x03cb
        L_0x03c8:
            r4 = r15
            goto L_0x03cb
        L_0x03ca:
            r4 = r2
        L_0x03cb:
            if (r4 != r9) goto L_0x03d3
            java.lang.String r0 = "Unknown VP9 level: "
            androidx.fragment.app.C0564w.o(r1, r0, r5)
            return r16
        L_0x03d3:
            android.util.Pair r0 = new android.util.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            r0.<init>(r1, r2)
            return r0
        L_0x03e1:
            java.lang.String r0 = "Ignoring malformed VP9 codec string: "
            androidx.fragment.app.C0564w.t(r6, r0, r5)
            goto L_0x02a0
        L_0x03e8:
            int r0 = r1.length
            java.lang.String r7 = "Ignoring malformed AVC codec string: "
            if (r0 >= r2) goto L_0x03f1
            androidx.fragment.app.C0564w.t(r6, r7, r5)
            return r16
        L_0x03f1:
            r10 = r1[r4]     // Catch:{ NumberFormatException -> 0x04af }
            int r10 = r10.length()     // Catch:{ NumberFormatException -> 0x04af }
            if (r10 != r8) goto L_0x040e
            r0 = r1[r4]     // Catch:{ NumberFormatException -> 0x04af }
            java.lang.String r0 = r0.substring(r3, r2)     // Catch:{ NumberFormatException -> 0x04af }
            int r0 = java.lang.Integer.parseInt(r0, r13)     // Catch:{ NumberFormatException -> 0x04af }
            r1 = r1[r4]     // Catch:{ NumberFormatException -> 0x04af }
            java.lang.String r1 = r1.substring(r15)     // Catch:{ NumberFormatException -> 0x04af }
            int r1 = java.lang.Integer.parseInt(r1, r13)     // Catch:{ NumberFormatException -> 0x04af }
            goto L_0x041c
        L_0x040e:
            if (r0 < r14) goto L_0x049f
            r0 = r1[r4]     // Catch:{ NumberFormatException -> 0x04af }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ NumberFormatException -> 0x04af }
            r1 = r1[r2]     // Catch:{ NumberFormatException -> 0x04af }
            int r1 = java.lang.Integer.parseInt(r1)     // Catch:{ NumberFormatException -> 0x04af }
        L_0x041c:
            r3 = 66
            if (r0 == r3) goto L_0x0446
            r3 = 77
            if (r0 == r3) goto L_0x0447
            r2 = 88
            if (r0 == r2) goto L_0x0444
            r2 = 100
            if (r0 == r2) goto L_0x0442
            r2 = 110(0x6e, float:1.54E-43)
            if (r0 == r2) goto L_0x0440
            r2 = 122(0x7a, float:1.71E-43)
            if (r0 == r2) goto L_0x043d
            r2 = 244(0xf4, float:3.42E-43)
            if (r0 == r2) goto L_0x043a
            r2 = r9
            goto L_0x0447
        L_0x043a:
            r2 = 64
            goto L_0x0447
        L_0x043d:
            r2 = 32
            goto L_0x0447
        L_0x0440:
            r2 = r13
            goto L_0x0447
        L_0x0442:
            r2 = r12
            goto L_0x0447
        L_0x0444:
            r2 = r15
            goto L_0x0447
        L_0x0446:
            r2 = r4
        L_0x0447:
            if (r2 != r9) goto L_0x044f
            java.lang.String r1 = "Unknown AVC profile: "
            androidx.fragment.app.C0564w.o(r0, r1, r5)
            return r16
        L_0x044f:
            switch(r1) {
                case 10: goto L_0x0489;
                case 11: goto L_0x0488;
                case 12: goto L_0x0486;
                case 13: goto L_0x0484;
                default: goto L_0x0452;
            }
        L_0x0452:
            switch(r1) {
                case 20: goto L_0x0481;
                case 21: goto L_0x047e;
                case 22: goto L_0x047b;
                default: goto L_0x0455;
            }
        L_0x0455:
            switch(r1) {
                case 30: goto L_0x0478;
                case 31: goto L_0x0475;
                case 32: goto L_0x0472;
                default: goto L_0x0458;
            }
        L_0x0458:
            switch(r1) {
                case 40: goto L_0x046f;
                case 41: goto L_0x046d;
                case 42: goto L_0x046a;
                default: goto L_0x045b;
            }
        L_0x045b:
            switch(r1) {
                case 50: goto L_0x0467;
                case 51: goto L_0x0463;
                case 52: goto L_0x0460;
                default: goto L_0x045e;
            }
        L_0x045e:
            r4 = r9
            goto L_0x0489
        L_0x0460:
            r4 = 65536(0x10000, float:9.18355E-41)
            goto L_0x0489
        L_0x0463:
            r4 = 32768(0x8000, float:4.5918E-41)
            goto L_0x0489
        L_0x0467:
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L_0x0489
        L_0x046a:
            r4 = 8192(0x2000, float:1.14794E-41)
            goto L_0x0489
        L_0x046d:
            r4 = r11
            goto L_0x0489
        L_0x046f:
            r4 = r17
            goto L_0x0489
        L_0x0472:
            r4 = r18
            goto L_0x0489
        L_0x0475:
            r4 = 512(0x200, float:7.175E-43)
            goto L_0x0489
        L_0x0478:
            r4 = 256(0x100, float:3.59E-43)
            goto L_0x0489
        L_0x047b:
            r4 = r19
            goto L_0x0489
        L_0x047e:
            r4 = 64
            goto L_0x0489
        L_0x0481:
            r4 = 32
            goto L_0x0489
        L_0x0484:
            r4 = r13
            goto L_0x0489
        L_0x0486:
            r4 = r12
            goto L_0x0489
        L_0x0488:
            r4 = r15
        L_0x0489:
            if (r4 != r9) goto L_0x0491
            java.lang.String r0 = "Unknown AVC level: "
            androidx.fragment.app.C0564w.o(r1, r0, r5)
            return r16
        L_0x0491:
            android.util.Pair r0 = new android.util.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            r0.<init>(r1, r2)
            return r0
        L_0x049f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x04af }
            r0.<init>(r7)     // Catch:{ NumberFormatException -> 0x04af }
            r0.append(r6)     // Catch:{ NumberFormatException -> 0x04af }
            java.lang.String r0 = r0.toString()     // Catch:{ NumberFormatException -> 0x04af }
            com.google.android.gms.internal.ads.Ih.M(r5, r0)     // Catch:{ NumberFormatException -> 0x04af }
            return r16
        L_0x04af:
            androidx.fragment.app.C0564w.t(r6, r7, r5)
            goto L_0x02a0
        L_0x04b4:
            android.util.Pair r0 = new android.util.Pair
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            r0.<init>(r3, r3)
            int r3 = r1.length
            if (r3 >= r14) goto L_0x04c6
            java.lang.String r1 = "Ignoring malformed H263 codec string: "
            androidx.fragment.app.C0564w.t(r6, r1, r5)
            goto L_0x04e5
        L_0x04c6:
            r3 = r1[r4]     // Catch:{ NumberFormatException -> 0x04e0 }
            int r3 = java.lang.Integer.parseInt(r3)     // Catch:{ NumberFormatException -> 0x04e0 }
            r1 = r1[r2]     // Catch:{ NumberFormatException -> 0x04e0 }
            int r1 = java.lang.Integer.parseInt(r1)     // Catch:{ NumberFormatException -> 0x04e0 }
            android.util.Pair r2 = new android.util.Pair     // Catch:{ NumberFormatException -> 0x04e0 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ NumberFormatException -> 0x04e0 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ NumberFormatException -> 0x04e0 }
            r2.<init>(r3, r1)     // Catch:{ NumberFormatException -> 0x04e0 }
            return r2
        L_0x04e0:
            java.lang.String r1 = "Ignoring malformed H263 codec string: "
            androidx.fragment.app.C0564w.t(r6, r1, r5)
        L_0x04e5:
            r2 = r0
        L_0x04e6:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1254ii.a(com.google.android.gms.internal.ads.WG):android.util.Pair");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00ae, code lost:
        if (r11.equals("L123") != false) goto L_0x0187;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.util.Pair b(java.lang.String r10, java.lang.String[] r11, com.google.android.gms.internal.ads.SD r12) {
        /*
            int r0 = r11.length
            java.lang.String r1 = "Ignoring malformed HEVC codec string: "
            java.lang.String r2 = "CodecSpecificDataUtil"
            r3 = 0
            r4 = 4
            if (r0 >= r4) goto L_0x000d
            androidx.fragment.app.C0564w.t(r10, r1, r2)
            return r3
        L_0x000d:
            java.util.regex.Pattern r0 = f14579c
            r5 = 1
            r6 = r11[r5]
            java.util.regex.Matcher r0 = r0.matcher(r6)
            boolean r6 = r0.matches()
            if (r6 != 0) goto L_0x0020
            androidx.fragment.app.C0564w.t(r10, r1, r2)
            return r3
        L_0x0020:
            java.lang.String r10 = r0.group(r5)
            java.lang.String r0 = "1"
            boolean r0 = r0.equals(r10)
            r1 = 4096(0x1000, float:5.74E-42)
            r6 = 6
            r7 = 2
            if (r0 == 0) goto L_0x0032
            r10 = r5
            goto L_0x004d
        L_0x0032:
            java.lang.String r0 = "2"
            boolean r0 = r0.equals(r10)
            if (r0 == 0) goto L_0x0044
            if (r12 == 0) goto L_0x0042
            int r10 = r12.f11786c
            if (r10 != r6) goto L_0x0042
            r10 = r1
            goto L_0x004d
        L_0x0042:
            r10 = r7
            goto L_0x004d
        L_0x0044:
            java.lang.String r12 = "6"
            boolean r12 = r12.equals(r10)
            if (r12 == 0) goto L_0x0252
            r10 = r6
        L_0x004d:
            r12 = 3
            r11 = r11[r12]
            if (r11 != 0) goto L_0x0055
        L_0x0052:
            r12 = r3
            goto L_0x0240
        L_0x0055:
            int r0 = r11.hashCode()
            r8 = 16
            r9 = 8
            switch(r0) {
                case 70821: goto L_0x017b;
                case 70914: goto L_0x0170;
                case 70917: goto L_0x0165;
                case 71007: goto L_0x015b;
                case 71010: goto L_0x0150;
                case 74665: goto L_0x0146;
                case 74758: goto L_0x013c;
                case 74761: goto L_0x0132;
                case 74851: goto L_0x0128;
                case 74854: goto L_0x011d;
                case 2193639: goto L_0x0111;
                case 2193642: goto L_0x0105;
                case 2193732: goto L_0x00f9;
                case 2193735: goto L_0x00ed;
                case 2193738: goto L_0x00e1;
                case 2193825: goto L_0x00d5;
                case 2193828: goto L_0x00c9;
                case 2193831: goto L_0x00bd;
                case 2312803: goto L_0x00b2;
                case 2312806: goto L_0x00a8;
                case 2312896: goto L_0x009d;
                case 2312899: goto L_0x0092;
                case 2312902: goto L_0x0086;
                case 2312989: goto L_0x007a;
                case 2312992: goto L_0x006e;
                case 2312995: goto L_0x0062;
                default: goto L_0x0060;
            }
        L_0x0060:
            goto L_0x0186
        L_0x0062:
            java.lang.String r12 = "L186"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 12
            goto L_0x0187
        L_0x006e:
            java.lang.String r12 = "L183"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 11
            goto L_0x0187
        L_0x007a:
            java.lang.String r12 = "L180"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 10
            goto L_0x0187
        L_0x0086:
            java.lang.String r12 = "L156"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 9
            goto L_0x0187
        L_0x0092:
            java.lang.String r12 = "L153"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = r9
            goto L_0x0187
        L_0x009d:
            java.lang.String r12 = "L150"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 7
            goto L_0x0187
        L_0x00a8:
            java.lang.String r12 = "L123"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            goto L_0x0187
        L_0x00b2:
            java.lang.String r12 = "L120"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 5
            goto L_0x0187
        L_0x00bd:
            java.lang.String r12 = "H186"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 25
            goto L_0x0187
        L_0x00c9:
            java.lang.String r12 = "H183"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 24
            goto L_0x0187
        L_0x00d5:
            java.lang.String r12 = "H180"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 23
            goto L_0x0187
        L_0x00e1:
            java.lang.String r12 = "H156"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 22
            goto L_0x0187
        L_0x00ed:
            java.lang.String r12 = "H153"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 21
            goto L_0x0187
        L_0x00f9:
            java.lang.String r12 = "H150"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 20
            goto L_0x0187
        L_0x0105:
            java.lang.String r12 = "H123"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 19
            goto L_0x0187
        L_0x0111:
            java.lang.String r12 = "H120"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 18
            goto L_0x0187
        L_0x011d:
            java.lang.String r12 = "L93"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = r4
            goto L_0x0187
        L_0x0128:
            java.lang.String r0 = "L90"
            boolean r0 = r11.equals(r0)
            if (r0 == 0) goto L_0x0186
            r6 = r12
            goto L_0x0187
        L_0x0132:
            java.lang.String r12 = "L63"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = r7
            goto L_0x0187
        L_0x013c:
            java.lang.String r12 = "L60"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = r5
            goto L_0x0187
        L_0x0146:
            java.lang.String r12 = "L30"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 0
            goto L_0x0187
        L_0x0150:
            java.lang.String r12 = "H93"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 17
            goto L_0x0187
        L_0x015b:
            java.lang.String r12 = "H90"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = r8
            goto L_0x0187
        L_0x0165:
            java.lang.String r12 = "H63"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 15
            goto L_0x0187
        L_0x0170:
            java.lang.String r12 = "H60"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 14
            goto L_0x0187
        L_0x017b:
            java.lang.String r12 = "H30"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0186
            r6 = 13
            goto L_0x0187
        L_0x0186:
            r6 = -1
        L_0x0187:
            switch(r6) {
                case 0: goto L_0x023c;
                case 1: goto L_0x0237;
                case 2: goto L_0x0232;
                case 3: goto L_0x022b;
                case 4: goto L_0x0224;
                case 5: goto L_0x021d;
                case 6: goto L_0x0218;
                case 7: goto L_0x0211;
                case 8: goto L_0x020a;
                case 9: goto L_0x0203;
                case 10: goto L_0x01fc;
                case 11: goto L_0x01f5;
                case 12: goto L_0x01ee;
                case 13: goto L_0x01e9;
                case 14: goto L_0x01e4;
                case 15: goto L_0x01dd;
                case 16: goto L_0x01d5;
                case 17: goto L_0x01cd;
                case 18: goto L_0x01c5;
                case 19: goto L_0x01bd;
                case 20: goto L_0x01b4;
                case 21: goto L_0x01ac;
                case 22: goto L_0x01a4;
                case 23: goto L_0x019c;
                case 24: goto L_0x0194;
                case 25: goto L_0x018c;
                default: goto L_0x018a;
            }
        L_0x018a:
            goto L_0x0052
        L_0x018c:
            r12 = 33554432(0x2000000, float:9.403955E-38)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x0194:
            r12 = 8388608(0x800000, float:1.17549435E-38)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x019c:
            r12 = 2097152(0x200000, float:2.938736E-39)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x01a4:
            r12 = 524288(0x80000, float:7.34684E-40)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x01ac:
            r12 = 131072(0x20000, float:1.83671E-40)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x01b4:
            r12 = 32768(0x8000, float:4.5918E-41)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x01bd:
            r12 = 8192(0x2000, float:1.14794E-41)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x01c5:
            r12 = 2048(0x800, float:2.87E-42)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x01cd:
            r12 = 512(0x200, float:7.175E-43)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x01d5:
            r12 = 128(0x80, float:1.794E-43)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x01dd:
            r12 = 32
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x01e4:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r9)
            goto L_0x0240
        L_0x01e9:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r7)
            goto L_0x0240
        L_0x01ee:
            r12 = 16777216(0x1000000, float:2.3509887E-38)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x01f5:
            r12 = 4194304(0x400000, float:5.877472E-39)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x01fc:
            r12 = 1048576(0x100000, float:1.469368E-39)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x0203:
            r12 = 262144(0x40000, float:3.67342E-40)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x020a:
            r12 = 65536(0x10000, float:9.18355E-41)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x0211:
            r12 = 16384(0x4000, float:2.2959E-41)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x0218:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r1)
            goto L_0x0240
        L_0x021d:
            r12 = 1024(0x400, float:1.435E-42)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x0224:
            r12 = 256(0x100, float:3.59E-43)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x022b:
            r12 = 64
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x0240
        L_0x0232:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r8)
            goto L_0x0240
        L_0x0237:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r4)
            goto L_0x0240
        L_0x023c:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r5)
        L_0x0240:
            if (r12 != 0) goto L_0x0248
            java.lang.String r10 = "Unknown HEVC level string: "
            androidx.fragment.app.C0564w.t(r11, r10, r2)
            return r3
        L_0x0248:
            android.util.Pair r11 = new android.util.Pair
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r11.<init>(r10, r12)
            return r11
        L_0x0252:
            java.lang.String r11 = "Unknown HEVC profile string: "
            androidx.fragment.app.C0564w.t(r10, r11, r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1254ii.b(java.lang.String, java.lang.String[], com.google.android.gms.internal.ads.SD):android.util.Pair");
    }

    public static String c(int i6, boolean z3, int i7, int i8, int[] iArr, int i9) {
        char c2;
        int i10;
        String str = f14578b[i6];
        Integer valueOf = Integer.valueOf(i7);
        Integer valueOf2 = Integer.valueOf(i8);
        if (true != z3) {
            c2 = 'L';
        } else {
            c2 = 'H';
        }
        Object[] objArr = {str, valueOf, valueOf2, Character.valueOf(c2), Integer.valueOf(i9)};
        int i11 = So.f11890a;
        StringBuilder sb = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", objArr));
        int i12 = 6;
        while (true) {
            if (i12 <= 0) {
                break;
            }
            int i13 = i12 - 1;
            if (iArr[i13] != 0) {
                break;
            }
            i12 = i13;
        }
        for (i10 = 0; i10 < i12; i10++) {
            sb.append(String.format(".%02X", new Object[]{Integer.valueOf(iArr[i10])}));
        }
        return sb.toString();
    }
}
