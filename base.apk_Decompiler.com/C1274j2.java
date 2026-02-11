package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.ads.j2  reason: case insensitive filesystem */
public final class C1274j2 implements R1 {

    /* renamed from: u  reason: collision with root package name */
    public static final Pattern f14648u = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*");

    /* renamed from: v  reason: collision with root package name */
    public static final Pattern f14649v = Pattern.compile("\\{\\\\.*?\\}");

    /* renamed from: r  reason: collision with root package name */
    public final StringBuilder f14650r = new StringBuilder();

    /* renamed from: s  reason: collision with root package name */
    public final ArrayList f14651s = new ArrayList();

    /* renamed from: t  reason: collision with root package name */
    public final C1128fn f14652t = new C1128fn();

    public static long a(Matcher matcher, int i6) {
        long j;
        String group = matcher.group(i6 + 1);
        if (group != null) {
            j = Long.parseLong(group) * 3600000;
        } else {
            j = 0;
        }
        String group2 = matcher.group(i6 + 2);
        group2.getClass();
        long parseLong = (Long.parseLong(group2) * 60000) + j;
        String group3 = matcher.group(i6 + 3);
        group3.getClass();
        long parseLong2 = (Long.parseLong(group3) * 1000) + parseLong;
        String group4 = matcher.group(i6 + 4);
        if (group4 != null) {
            parseLong2 += Long.parseLong(group4);
        }
        return parseLong2 * 1000;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(byte[] r29, int r30, int r31, com.google.android.gms.internal.ads.S1 r32) {
        /*
            r28 = this;
            r0 = r28
            r1 = r30
            java.lang.String r2 = "SubripParser"
            int r3 = r1 + r31
            com.google.android.gms.internal.ads.fn r4 = r0.f14652t
            r5 = r29
            r4.h(r3, r5)
            r4.j(r1)
            java.nio.charset.Charset r1 = r4.c()
            if (r1 != 0) goto L_0x001a
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8
        L_0x001a:
            java.lang.String r3 = r4.H(r1)
            if (r3 == 0) goto L_0x021d
            int r5 = r3.length()
            if (r5 == 0) goto L_0x0217
            java.lang.Integer.parseInt(r3)     // Catch:{ NumberFormatException -> 0x020b }
            java.lang.String r3 = r4.H(r1)
            if (r3 != 0) goto L_0x0035
            java.lang.String r1 = "Unexpected end"
            com.google.android.gms.internal.ads.Ih.M(r2, r1)
            return
        L_0x0035:
            java.util.regex.Pattern r5 = f14648u
            java.util.regex.Matcher r5 = r5.matcher(r3)
            boolean r6 = r5.matches()
            if (r6 == 0) goto L_0x01ff
            r3 = 1
            long r8 = a(r5, r3)
            r6 = 6
            long r5 = a(r5, r6)
            java.lang.StringBuilder r7 = r0.f14650r
            r10 = 0
            r7.setLength(r10)
            java.util.ArrayList r11 = r0.f14651s
            r11.clear()
            java.lang.String r12 = r4.H(r1)
        L_0x005a:
            boolean r13 = android.text.TextUtils.isEmpty(r12)
            if (r13 != 0) goto L_0x00af
            int r13 = r7.length()
            if (r13 <= 0) goto L_0x006b
            java.lang.String r13 = "<br>"
            r7.append(r13)
        L_0x006b:
            java.lang.String r12 = r12.trim()
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>(r12)
            java.util.regex.Pattern r14 = f14649v
            java.util.regex.Matcher r12 = r14.matcher(r12)
            r14 = r10
        L_0x007b:
            boolean r15 = r12.find()
            if (r15 == 0) goto L_0x009f
            java.lang.String r15 = r12.group()
            r11.add(r15)
            int r16 = r12.start()
            int r10 = r16 - r14
            int r15 = r15.length()
            int r3 = r10 + r15
            java.lang.String r0 = ""
            r13.replace(r10, r3, r0)
            int r14 = r14 + r15
            r0 = r28
            r3 = 1
            r10 = 0
            goto L_0x007b
        L_0x009f:
            java.lang.String r0 = r13.toString()
            r7.append(r0)
            java.lang.String r12 = r4.H(r1)
            r0 = r28
            r3 = 1
            r10 = 0
            goto L_0x005a
        L_0x00af:
            java.lang.String r0 = r7.toString()
            android.text.Spanned r13 = android.text.Html.fromHtml(r0)
            r0 = 0
        L_0x00b8:
            int r3 = r11.size()
            if (r0 >= r3) goto L_0x00d1
            java.lang.Object r3 = r11.get(r0)
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r7 = "\\{\\\\an[1-9]\\}"
            boolean r7 = r3.matches(r7)
            if (r7 == 0) goto L_0x00ce
        L_0x00cc:
            r10 = r5
            goto L_0x00d3
        L_0x00ce:
            int r0 = r0 + 1
            goto L_0x00b8
        L_0x00d1:
            r3 = 0
            goto L_0x00cc
        L_0x00d3:
            com.google.android.gms.internal.ads.N1 r6 = new com.google.android.gms.internal.ads.N1
            r27 = 0
            r14 = 0
            r17 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            r18 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r3 != 0) goto L_0x00f9
            com.google.android.gms.internal.ads.og r12 = new com.google.android.gms.internal.ads.og
            r15 = r14
            r16 = r14
            r19 = r18
            r20 = r17
            r21 = r18
            r22 = r18
            r23 = r17
            r24 = r17
            r25 = r17
            r26 = r18
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            goto L_0x01f1
        L_0x00f9:
            int r0 = r3.hashCode()
            java.lang.String r12 = "{\\an1}"
            java.lang.String r15 = "{\\an3}"
            java.lang.String r7 = "{\\an7}"
            r16 = r14
            java.lang.String r14 = "{\\an9}"
            switch(r0) {
                case -685620710: goto L_0x0137;
                case -685620648: goto L_0x012f;
                case -685620617: goto L_0x0125;
                case -685620555: goto L_0x011b;
                case -685620524: goto L_0x0113;
                case -685620462: goto L_0x010b;
                default: goto L_0x010a;
            }
        L_0x010a:
            goto L_0x013f
        L_0x010b:
            boolean r0 = r3.equals(r14)
            if (r0 == 0) goto L_0x013f
            r0 = 5
            goto L_0x0140
        L_0x0113:
            boolean r0 = r3.equals(r7)
            if (r0 == 0) goto L_0x013f
            r0 = 2
            goto L_0x0140
        L_0x011b:
            java.lang.String r0 = "{\\an6}"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x013f
            r0 = 4
            goto L_0x0140
        L_0x0125:
            java.lang.String r0 = "{\\an4}"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x013f
            r0 = 1
            goto L_0x0140
        L_0x012f:
            boolean r0 = r3.equals(r15)
            if (r0 == 0) goto L_0x013f
            r0 = 3
            goto L_0x0140
        L_0x0137:
            boolean r0 = r3.equals(r12)
            if (r0 == 0) goto L_0x013f
            r0 = 0
            goto L_0x0140
        L_0x013f:
            r0 = -1
        L_0x0140:
            if (r0 == 0) goto L_0x0155
            r5 = 1
            if (r0 == r5) goto L_0x0155
            r5 = 2
            if (r0 == r5) goto L_0x0155
            r5 = 3
            if (r0 == r5) goto L_0x0153
            r5 = 4
            if (r0 == r5) goto L_0x0153
            r5 = 5
            if (r0 == r5) goto L_0x0153
            r5 = 1
            goto L_0x0156
        L_0x0153:
            r5 = 2
            goto L_0x0156
        L_0x0155:
            r5 = 0
        L_0x0156:
            int r0 = r3.hashCode()
            switch(r0) {
                case -685620710: goto L_0x018a;
                case -685620679: goto L_0x0180;
                case -685620648: goto L_0x0178;
                case -685620524: goto L_0x0170;
                case -685620493: goto L_0x0166;
                case -685620462: goto L_0x015e;
                default: goto L_0x015d;
            }
        L_0x015d:
            goto L_0x0192
        L_0x015e:
            boolean r0 = r3.equals(r14)
            if (r0 == 0) goto L_0x0192
            r7 = 5
            goto L_0x0193
        L_0x0166:
            java.lang.String r0 = "{\\an8}"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x0192
            r7 = 4
            goto L_0x0193
        L_0x0170:
            boolean r0 = r3.equals(r7)
            if (r0 == 0) goto L_0x0192
            r7 = 3
            goto L_0x0193
        L_0x0178:
            boolean r0 = r3.equals(r15)
            if (r0 == 0) goto L_0x0192
            r7 = 2
            goto L_0x0193
        L_0x0180:
            java.lang.String r0 = "{\\an2}"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x0192
            r7 = 1
            goto L_0x0193
        L_0x018a:
            boolean r0 = r3.equals(r12)
            if (r0 == 0) goto L_0x0192
            r7 = 0
            goto L_0x0193
        L_0x0192:
            r7 = -1
        L_0x0193:
            if (r7 == 0) goto L_0x01a8
            r0 = 1
            if (r7 == r0) goto L_0x01a8
            r0 = 2
            if (r7 == r0) goto L_0x01a8
            r0 = 3
            if (r7 == r0) goto L_0x01a6
            r0 = 4
            if (r7 == r0) goto L_0x01a6
            r0 = 5
            if (r7 == r0) goto L_0x01a6
            r0 = 1
            goto L_0x01a9
        L_0x01a6:
            r0 = 0
            goto L_0x01a9
        L_0x01a8:
            r0 = 2
        L_0x01a9:
            r3 = 1034147594(0x3da3d70a, float:0.08)
            r7 = 1056964608(0x3f000000, float:0.5)
            r12 = 1064011039(0x3f6b851f, float:0.92)
            r14 = 1
            r15 = 2
            if (r5 == 0) goto L_0x01c5
            if (r5 == r14) goto L_0x01c2
            if (r5 != r15) goto L_0x01bc
            r20 = r12
            goto L_0x01c7
        L_0x01bc:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L_0x01c2:
            r20 = r7
            goto L_0x01c7
        L_0x01c5:
            r20 = r3
        L_0x01c7:
            if (r0 == 0) goto L_0x01d6
            if (r0 == r14) goto L_0x01d5
            if (r0 != r15) goto L_0x01cf
            r3 = r12
            goto L_0x01d6
        L_0x01cf:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L_0x01d5:
            r3 = r7
        L_0x01d6:
            com.google.android.gms.internal.ads.og r12 = new com.google.android.gms.internal.ads.og
            r22 = r18
            r18 = 0
            r15 = r16
            r14 = r16
            r24 = r17
            r25 = r17
            r26 = r22
            r19 = r0
            r21 = r5
            r23 = r17
            r17 = r3
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
        L_0x01f1:
            long r10 = r10 - r8
            com.google.android.gms.internal.ads.bv r7 = com.google.android.gms.internal.ads.Mu.r(r12)
            r6.<init>(r7, r8, r10)
            r0 = r32
            r0.k(r6)
            goto L_0x0219
        L_0x01ff:
            r0 = r32
            java.lang.String r5 = "Skipping invalid timing: "
            java.lang.String r3 = r5.concat(r3)
            com.google.android.gms.internal.ads.Ih.M(r2, r3)
            goto L_0x0219
        L_0x020b:
            r0 = r32
            java.lang.String r5 = "Skipping invalid index: "
            java.lang.String r3 = r5.concat(r3)
            com.google.android.gms.internal.ads.Ih.M(r2, r3)
            goto L_0x0219
        L_0x0217:
            r0 = r32
        L_0x0219:
            r0 = r28
            goto L_0x001a
        L_0x021d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1274j2.i(byte[], int, int, com.google.android.gms.internal.ads.S1):void");
    }
}
