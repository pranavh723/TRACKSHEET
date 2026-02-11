package com.google.android.gms.internal.ads;

import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* renamed from: com.google.android.gms.internal.ads.o2  reason: case insensitive filesystem */
public final class C1494o2 implements R1 {

    /* renamed from: s  reason: collision with root package name */
    public static final Pattern f15495s = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* renamed from: t  reason: collision with root package name */
    public static final Pattern f15496t = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* renamed from: u  reason: collision with root package name */
    public static final Pattern f15497u = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* renamed from: v  reason: collision with root package name */
    public static final Pattern f15498v = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* renamed from: w  reason: collision with root package name */
    public static final Pattern f15499w = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");

    /* renamed from: x  reason: collision with root package name */
    public static final Pattern f15500x = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");

    /* renamed from: y  reason: collision with root package name */
    public static final Pattern f15501y = Pattern.compile("^(\\d+) (\\d+)$");

    /* renamed from: z  reason: collision with root package name */
    public static final C1450n2 f15502z = new C1450n2(30.0f, 1, 1);

    /* renamed from: r  reason: collision with root package name */
    public final XmlPullParserFactory f15503r;

    public C1494o2() {
        try {
            XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
            this.f15503r = newInstance;
            newInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e4) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e4);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00c7, code lost:
        if (r13.equals("s") != false) goto L_0x00f3;
     */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00f5  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0111  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static long b(java.lang.String r13, com.google.android.gms.internal.ads.C1450n2 r14) {
        /*
            java.util.regex.Pattern r0 = f15495s
            java.util.regex.Matcher r0 = r0.matcher(r13)
            boolean r1 = r0.matches()
            r2 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            r4 = 5
            r5 = 4
            r6 = 3
            r7 = 2
            r8 = 1
            if (r1 == 0) goto L_0x007c
            java.lang.String r13 = r0.group(r8)
            r13.getClass()
            long r8 = java.lang.Long.parseLong(r13)
            r10 = 3600(0xe10, double:1.7786E-320)
            long r8 = r8 * r10
            java.lang.String r13 = r0.group(r7)
            r13.getClass()
            double r7 = (double) r8
            long r9 = java.lang.Long.parseLong(r13)
            r11 = 60
            long r9 = r9 * r11
            java.lang.String r13 = r0.group(r6)
            r13.getClass()
            double r9 = (double) r9
            double r7 = r7 + r9
            long r9 = java.lang.Long.parseLong(r13)
            double r9 = (double) r9
            java.lang.String r13 = r0.group(r5)
            r5 = 0
            if (r13 == 0) goto L_0x004e
            double r11 = java.lang.Double.parseDouble(r13)
            goto L_0x004f
        L_0x004e:
            r11 = r5
        L_0x004f:
            double r7 = r7 + r9
            java.lang.String r13 = r0.group(r4)
            if (r13 == 0) goto L_0x0060
            long r9 = java.lang.Long.parseLong(r13)
            float r13 = (float) r9
            float r1 = r14.f15326a
            float r13 = r13 / r1
            double r9 = (double) r13
            goto L_0x0061
        L_0x0060:
            r9 = r5
        L_0x0061:
            double r7 = r7 + r11
            r13 = 6
            java.lang.String r13 = r0.group(r13)
            if (r13 == 0) goto L_0x0077
            long r0 = java.lang.Long.parseLong(r13)
            double r0 = (double) r0
            int r13 = r14.f15327b
            double r4 = (double) r13
            float r13 = r14.f15326a
            double r13 = (double) r13
            double r0 = r0 / r4
            double r5 = r0 / r13
        L_0x0077:
            double r7 = r7 + r9
            double r7 = r7 + r5
            double r7 = r7 * r2
            long r13 = (long) r7
            return r13
        L_0x007c:
            java.util.regex.Pattern r0 = f15496t
            java.util.regex.Matcher r0 = r0.matcher(r13)
            boolean r1 = r0.matches()
            if (r1 == 0) goto L_0x011a
            java.lang.String r13 = r0.group(r8)
            r13.getClass()
            double r9 = java.lang.Double.parseDouble(r13)
            java.lang.String r13 = r0.group(r7)
            r13.getClass()
            int r0 = r13.hashCode()
            r1 = 102(0x66, float:1.43E-43)
            if (r0 == r1) goto L_0x00e8
            r1 = 104(0x68, float:1.46E-43)
            if (r0 == r1) goto L_0x00de
            r1 = 109(0x6d, float:1.53E-43)
            if (r0 == r1) goto L_0x00d4
            r1 = 3494(0xda6, float:4.896E-42)
            if (r0 == r1) goto L_0x00ca
            r1 = 115(0x73, float:1.61E-43)
            if (r0 == r1) goto L_0x00c1
            r1 = 116(0x74, float:1.63E-43)
            if (r0 == r1) goto L_0x00b7
            goto L_0x00f2
        L_0x00b7:
            java.lang.String r0 = "t"
            boolean r13 = r13.equals(r0)
            if (r13 == 0) goto L_0x00f2
            r7 = r4
            goto L_0x00f3
        L_0x00c1:
            java.lang.String r0 = "s"
            boolean r13 = r13.equals(r0)
            if (r13 == 0) goto L_0x00f2
            goto L_0x00f3
        L_0x00ca:
            java.lang.String r0 = "ms"
            boolean r13 = r13.equals(r0)
            if (r13 == 0) goto L_0x00f2
            r7 = r6
            goto L_0x00f3
        L_0x00d4:
            java.lang.String r0 = "m"
            boolean r13 = r13.equals(r0)
            if (r13 == 0) goto L_0x00f2
            r7 = r8
            goto L_0x00f3
        L_0x00de:
            java.lang.String r0 = "h"
            boolean r13 = r13.equals(r0)
            if (r13 == 0) goto L_0x00f2
            r7 = 0
            goto L_0x00f3
        L_0x00e8:
            java.lang.String r0 = "f"
            boolean r13 = r13.equals(r0)
            if (r13 == 0) goto L_0x00f2
            r7 = r5
            goto L_0x00f3
        L_0x00f2:
            r7 = -1
        L_0x00f3:
            if (r7 == 0) goto L_0x0111
            if (r7 == r8) goto L_0x010d
            if (r7 == r6) goto L_0x0107
            if (r7 == r5) goto L_0x0103
            if (r7 == r4) goto L_0x00fe
            goto L_0x0117
        L_0x00fe:
            int r13 = r14.f15328c
            double r13 = (double) r13
        L_0x0101:
            double r9 = r9 / r13
            goto L_0x0117
        L_0x0103:
            float r13 = r14.f15326a
            double r13 = (double) r13
            goto L_0x0101
        L_0x0107:
            r13 = 4652007308841189376(0x408f400000000000, double:1000.0)
            goto L_0x0101
        L_0x010d:
            r13 = 4633641066610819072(0x404e000000000000, double:60.0)
        L_0x010f:
            double r9 = r9 * r13
            goto L_0x0117
        L_0x0111:
            r13 = 4660134898793709568(0x40ac200000000000, double:3600.0)
            goto L_0x010f
        L_0x0117:
            double r9 = r9 * r2
            long r13 = (long) r9
            return r13
        L_0x011a:
            java.lang.String r13 = java.lang.String.valueOf(r13)
            com.google.android.gms.internal.ads.P1 r14 = new com.google.android.gms.internal.ads.P1
            java.lang.String r0 = "Malformed time expression: "
            java.lang.String r13 = r0.concat(r13)
            r14.<init>(r13)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1494o2.b(java.lang.String, com.google.android.gms.internal.ads.n2):long");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.text.Layout.Alignment c(java.lang.String r5) {
        /*
            java.lang.String r5 = com.google.android.gms.internal.ads.J7.l(r5)
            int r0 = r5.hashCode()
            r1 = 4
            r2 = 3
            r3 = 2
            r4 = 1
            switch(r0) {
                case -1364013995: goto L_0x0038;
                case 100571: goto L_0x002e;
                case 3317767: goto L_0x0024;
                case 108511772: goto L_0x001a;
                case 109757538: goto L_0x0010;
                default: goto L_0x000f;
            }
        L_0x000f:
            goto L_0x0042
        L_0x0010:
            java.lang.String r0 = "start"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x0042
            r5 = r4
            goto L_0x0043
        L_0x001a:
            java.lang.String r0 = "right"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x0042
            r5 = r3
            goto L_0x0043
        L_0x0024:
            java.lang.String r0 = "left"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x0042
            r5 = 0
            goto L_0x0043
        L_0x002e:
            java.lang.String r0 = "end"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x0042
            r5 = r2
            goto L_0x0043
        L_0x0038:
            java.lang.String r0 = "center"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x0042
            r5 = r1
            goto L_0x0043
        L_0x0042:
            r5 = -1
        L_0x0043:
            if (r5 == 0) goto L_0x0055
            if (r5 == r4) goto L_0x0055
            if (r5 == r3) goto L_0x0052
            if (r5 == r2) goto L_0x0052
            if (r5 == r1) goto L_0x004f
            r5 = 0
            return r5
        L_0x004f:
            android.text.Layout$Alignment r5 = android.text.Layout.Alignment.ALIGN_CENTER
            return r5
        L_0x0052:
            android.text.Layout$Alignment r5 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            return r5
        L_0x0055:
            android.text.Layout$Alignment r5 = android.text.Layout.Alignment.ALIGN_NORMAL
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1494o2.c(java.lang.String):android.text.Layout$Alignment");
    }

    public static C1582q2 d(C1582q2 q2Var) {
        return q2Var == null ? new C1582q2() : q2Var;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x01e2  */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x0246  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x024c  */
    /* JADX WARNING: Removed duplicated region for block: B:169:0x02de  */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x02ea  */
    /* JADX WARNING: Removed duplicated region for block: B:215:0x038f  */
    /* JADX WARNING: Removed duplicated region for block: B:217:0x039b  */
    /* JADX WARNING: Removed duplicated region for block: B:254:0x043c  */
    /* JADX WARNING: Removed duplicated region for block: B:261:0x0460 A[Catch:{ P1 -> 0x04a8 }] */
    /* JADX WARNING: Removed duplicated region for block: B:264:0x0468 A[Catch:{ P1 -> 0x04a8 }] */
    /* JADX WARNING: Removed duplicated region for block: B:293:0x0470 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x01ab  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x01b1  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x01be  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.C1582q2 e(org.xmlpull.v1.XmlPullParser r17, com.google.android.gms.internal.ads.C1582q2 r18) {
        /*
            r1 = r17
            r2 = 1
            int r3 = r1.getAttributeCount()
            r4 = 0
            r0 = r18
            r5 = r4
        L_0x000b:
            if (r5 >= r3) goto L_0x04f6
            java.lang.String r6 = r1.getAttributeValue(r5)
            java.lang.String r7 = r1.getAttributeName(r5)
            int r8 = r7.hashCode()
            r10 = 4
            r12 = 3
            r13 = 2
            switch(r8) {
                case -1550943582: goto L_0x00d2;
                case -1289044182: goto L_0x00c7;
                case -1224696685: goto L_0x00bd;
                case -1065511464: goto L_0x00b3;
                case -1008619738: goto L_0x00a8;
                case -879295043: goto L_0x009d;
                case -734428249: goto L_0x0093;
                case 3355: goto L_0x0089;
                case 3511770: goto L_0x007e;
                case 94842723: goto L_0x0073;
                case 109403361: goto L_0x0067;
                case 110138194: goto L_0x005b;
                case 365601008: goto L_0x0050;
                case 921125321: goto L_0x0044;
                case 1115953443: goto L_0x0038;
                case 1287124693: goto L_0x002d;
                case 1754920356: goto L_0x0021;
                default: goto L_0x001f;
            }
        L_0x001f:
            goto L_0x00dc
        L_0x0021:
            java.lang.String r8 = "multiRowAlign"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L_0x00dc
            r7 = 8
            goto L_0x00dd
        L_0x002d:
            java.lang.String r8 = "backgroundColor"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L_0x00dc
            r7 = r2
            goto L_0x00dd
        L_0x0038:
            java.lang.String r8 = "rubyPosition"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L_0x00dc
            r7 = 11
            goto L_0x00dd
        L_0x0044:
            java.lang.String r8 = "textEmphasis"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L_0x00dc
            r7 = 13
            goto L_0x00dd
        L_0x0050:
            java.lang.String r8 = "fontSize"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L_0x00dc
            r7 = r10
            goto L_0x00dd
        L_0x005b:
            java.lang.String r8 = "textCombine"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L_0x00dc
            r7 = 9
            goto L_0x00dd
        L_0x0067:
            java.lang.String r8 = "shear"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L_0x00dc
            r7 = 14
            goto L_0x00dd
        L_0x0073:
            java.lang.String r8 = "color"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L_0x00dc
            r7 = r13
            goto L_0x00dd
        L_0x007e:
            java.lang.String r8 = "ruby"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L_0x00dc
            r7 = 10
            goto L_0x00dd
        L_0x0089:
            java.lang.String r8 = "id"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L_0x00dc
            r7 = r4
            goto L_0x00dd
        L_0x0093:
            java.lang.String r8 = "fontWeight"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L_0x00dc
            r7 = 5
            goto L_0x00dd
        L_0x009d:
            java.lang.String r8 = "textDecoration"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L_0x00dc
            r7 = 12
            goto L_0x00dd
        L_0x00a8:
            java.lang.String r8 = "origin"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L_0x00dc
            r7 = 15
            goto L_0x00dd
        L_0x00b3:
            java.lang.String r8 = "textAlign"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L_0x00dc
            r7 = 7
            goto L_0x00dd
        L_0x00bd:
            java.lang.String r8 = "fontFamily"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L_0x00dc
            r7 = r12
            goto L_0x00dd
        L_0x00c7:
            java.lang.String r8 = "extent"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L_0x00dc
            r7 = 16
            goto L_0x00dd
        L_0x00d2:
            java.lang.String r8 = "fontStyle"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L_0x00dc
            r7 = 6
            goto L_0x00dd
        L_0x00dc:
            r7 = -1
        L_0x00dd:
            java.lang.String r8 = "none"
            r14 = 3387192(0x33af38, float:4.746467E-39)
            java.lang.String r15 = "after"
            r11 = 92734940(0x58705dc, float:1.2697491E-35)
            r16 = 0
            java.lang.String r9 = "TtmlParser"
            switch(r7) {
                case 0: goto L_0x04e1;
                case 1: goto L_0x04cd;
                case 2: goto L_0x04b7;
                case 3: goto L_0x04af;
                case 4: goto L_0x03d8;
                case 5: goto L_0x03ca;
                case 6: goto L_0x03bc;
                case 7: goto L_0x03b0;
                case 8: goto L_0x03a4;
                case 9: goto L_0x036a;
                case 10: goto L_0x02f2;
                case 11: goto L_0x02b9;
                case 12: goto L_0x025a;
                case 13: goto L_0x0145;
                case 14: goto L_0x0100;
                case 15: goto L_0x00f8;
                case 16: goto L_0x00f0;
                default: goto L_0x00ee;
            }
        L_0x00ee:
            goto L_0x04f3
        L_0x00f0:
            com.google.android.gms.internal.ads.q2 r0 = d(r0)
            r0.f16045u = r6
            goto L_0x04f3
        L_0x00f8:
            com.google.android.gms.internal.ads.q2 r0 = d(r0)
            r0.f16044t = r6
            goto L_0x04f3
        L_0x0100:
            com.google.android.gms.internal.ads.q2 r7 = d(r0)
            java.util.regex.Pattern r0 = f15498v
            java.util.regex.Matcher r0 = r0.matcher(r6)
            boolean r8 = r0.matches()
            r10 = 2139095039(0x7f7fffff, float:3.4028235E38)
            if (r8 != 0) goto L_0x0119
            java.lang.String r0 = "Invalid value for shear: "
            androidx.fragment.app.C0564w.t(r6, r0, r9)
            goto L_0x0140
        L_0x0119:
            java.lang.String r0 = r0.group(r2)     // Catch:{ NumberFormatException -> 0x0130 }
            if (r0 == 0) goto L_0x0132
            float r0 = java.lang.Float.parseFloat(r0)     // Catch:{ NumberFormatException -> 0x0130 }
            r8 = -1027080192(0xffffffffc2c80000, float:-100.0)
            float r0 = java.lang.Math.max(r8, r0)     // Catch:{ NumberFormatException -> 0x0130 }
            r8 = 1120403456(0x42c80000, float:100.0)
            float r10 = java.lang.Math.min(r8, r0)     // Catch:{ NumberFormatException -> 0x0130 }
            goto L_0x0140
        L_0x0130:
            r0 = move-exception
            goto L_0x0133
        L_0x0132:
            throw r16     // Catch:{ NumberFormatException -> 0x0130 }
        L_0x0133:
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r8 = "Failed to parse shear: "
            java.lang.String r6 = r8.concat(r6)
            com.google.android.gms.internal.ads.Ih.P(r9, r6, r0)
        L_0x0140:
            r7.f16043s = r10
            r0 = r7
            goto L_0x04f3
        L_0x0145:
            com.google.android.gms.internal.ads.q2 r0 = d(r0)
            java.util.regex.Pattern r7 = com.google.android.gms.internal.ads.C1362l2.f14945d
            if (r6 != 0) goto L_0x014f
            goto L_0x0253
        L_0x014f:
            java.lang.String r6 = r6.trim()
            java.lang.String r6 = com.google.android.gms.internal.ads.J7.l(r6)
            boolean r7 = r6.isEmpty()
            if (r7 != 0) goto L_0x0253
            java.util.regex.Pattern r7 = com.google.android.gms.internal.ads.C1362l2.f14945d
            java.lang.String[] r6 = android.text.TextUtils.split(r6, r7)
            int r7 = r6.length
            if (r7 == 0) goto L_0x017c
            if (r7 == r2) goto L_0x0173
            java.lang.Object r6 = r6.clone()
            java.lang.Object[] r6 = (java.lang.Object[]) r6
            com.google.android.gms.internal.ads.Pu r6 = com.google.android.gms.internal.ads.Pu.q(r7, r6)
            goto L_0x017e
        L_0x0173:
            r6 = r6[r4]
            com.google.android.gms.internal.ads.ov r7 = new com.google.android.gms.internal.ads.ov
            r7.<init>(r6)
            r6 = r7
            goto L_0x017e
        L_0x017c:
            com.google.android.gms.internal.ads.hv r6 = com.google.android.gms.internal.ads.C1224hv.f14462A
        L_0x017e:
            com.google.android.gms.internal.ads.Pu r7 = com.google.android.gms.internal.ads.C1362l2.f14949h
            com.google.android.gms.internal.ads.kv r7 = com.google.android.gms.internal.ads.C7.B(r7, r6)
            java.lang.String r9 = "outside"
            java.lang.Object r7 = com.google.android.gms.internal.ads.J7.g(r7, r9)
            java.lang.String r7 = (java.lang.String) r7
            int r10 = r7.hashCode()
            r4 = -1106037339(0xffffffffbe1335a5, float:-0.14375933)
            if (r10 == r4) goto L_0x01a0
            if (r10 == r11) goto L_0x0198
            goto L_0x01a8
        L_0x0198:
            boolean r4 = r7.equals(r15)
            if (r4 == 0) goto L_0x01a8
            r4 = 0
            goto L_0x01a9
        L_0x01a0:
            boolean r4 = r7.equals(r9)
            if (r4 == 0) goto L_0x01a8
            r4 = r2
            goto L_0x01a9
        L_0x01a8:
            r4 = -1
        L_0x01a9:
            if (r4 == 0) goto L_0x01b1
            if (r4 == r2) goto L_0x01af
            r4 = r2
            goto L_0x01b2
        L_0x01af:
            r4 = -2
            goto L_0x01b2
        L_0x01b1:
            r4 = r13
        L_0x01b2:
            com.google.android.gms.internal.ads.Pu r7 = com.google.android.gms.internal.ads.C1362l2.f14946e
            com.google.android.gms.internal.ads.kv r7 = com.google.android.gms.internal.ads.C7.B(r7, r6)
            boolean r9 = r7.isEmpty()
            if (r9 != 0) goto L_0x01e2
            com.google.android.gms.internal.ads.Qu r6 = new com.google.android.gms.internal.ads.Qu
            com.google.android.gms.internal.ads.Pu r9 = r7.f14910r
            com.google.android.gms.internal.ads.Pu r7 = r7.f14911s
            r6.<init>((com.google.android.gms.internal.ads.Pu) r9, (com.google.android.gms.internal.ads.Pu) r7)
            java.lang.Object r6 = r6.next()
            java.lang.String r6 = (java.lang.String) r6
            int r7 = r6.hashCode()
            if (r7 == r14) goto L_0x01d4
            goto L_0x01de
        L_0x01d4:
            boolean r6 = r6.equals(r8)
            if (r6 == 0) goto L_0x01de
            r7 = 0
            r11 = 0
            goto L_0x024d
        L_0x01de:
            r7 = 0
            r11 = -1
            goto L_0x024d
        L_0x01e2:
            com.google.android.gms.internal.ads.Pu r7 = com.google.android.gms.internal.ads.C1362l2.f14948g
            com.google.android.gms.internal.ads.kv r7 = com.google.android.gms.internal.ads.C7.B(r7, r6)
            com.google.android.gms.internal.ads.Pu r8 = com.google.android.gms.internal.ads.C1362l2.f14947f
            com.google.android.gms.internal.ads.kv r6 = com.google.android.gms.internal.ads.C7.B(r8, r6)
            boolean r8 = r7.isEmpty()
            if (r8 == 0) goto L_0x01fb
            boolean r8 = r6.isEmpty()
            if (r8 == 0) goto L_0x01fb
            goto L_0x01de
        L_0x01fb:
            java.lang.String r8 = "filled"
            java.lang.Object r7 = com.google.android.gms.internal.ads.J7.g(r7, r8)
            java.lang.String r7 = (java.lang.String) r7
            int r8 = r7.hashCode()
            r9 = 3417674(0x34264a, float:4.789181E-39)
            if (r8 == r9) goto L_0x020d
            goto L_0x0217
        L_0x020d:
            java.lang.String r8 = "open"
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L_0x0217
            r7 = r13
            goto L_0x0218
        L_0x0217:
            r7 = r2
        L_0x0218:
            java.lang.String r8 = "circle"
            java.lang.Object r6 = com.google.android.gms.internal.ads.J7.g(r6, r8)
            java.lang.String r6 = (java.lang.String) r6
            int r8 = r6.hashCode()
            r9 = -905816648(0xffffffffca0255b8, float:-2135406.0)
            if (r8 == r9) goto L_0x0239
            r9 = 99657(0x18549, float:1.39649E-40)
            if (r8 == r9) goto L_0x022f
            goto L_0x0243
        L_0x022f:
            java.lang.String r8 = "dot"
            boolean r6 = r6.equals(r8)
            if (r6 == 0) goto L_0x0243
            r11 = 0
            goto L_0x0244
        L_0x0239:
            java.lang.String r8 = "sesame"
            boolean r6 = r6.equals(r8)
            if (r6 == 0) goto L_0x0243
            r11 = r2
            goto L_0x0244
        L_0x0243:
            r11 = -1
        L_0x0244:
            if (r11 == 0) goto L_0x024c
            if (r11 == r2) goto L_0x024a
            r11 = r2
            goto L_0x024d
        L_0x024a:
            r11 = r12
            goto L_0x024d
        L_0x024c:
            r11 = r13
        L_0x024d:
            com.google.android.gms.internal.ads.l2 r6 = new com.google.android.gms.internal.ads.l2
            r6.<init>(r11, r7, r4)
            goto L_0x0255
        L_0x0253:
            r6 = r16
        L_0x0255:
            r0.f16042r = r6
        L_0x0257:
            r4 = 0
            goto L_0x04f3
        L_0x025a:
            java.lang.String r4 = com.google.android.gms.internal.ads.J7.l(r6)
            int r6 = r4.hashCode()
            switch(r6) {
                case -1461280213: goto L_0x0284;
                case -1026963764: goto L_0x027a;
                case 913457136: goto L_0x0270;
                case 1679736913: goto L_0x0266;
                default: goto L_0x0265;
            }
        L_0x0265:
            goto L_0x028e
        L_0x0266:
            java.lang.String r6 = "linethrough"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L_0x028e
            r11 = 0
            goto L_0x028f
        L_0x0270:
            java.lang.String r6 = "nolinethrough"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L_0x028e
            r11 = r2
            goto L_0x028f
        L_0x027a:
            java.lang.String r6 = "underline"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L_0x028e
            r11 = r13
            goto L_0x028f
        L_0x0284:
            java.lang.String r6 = "nounderline"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L_0x028e
            r11 = r12
            goto L_0x028f
        L_0x028e:
            r11 = -1
        L_0x028f:
            if (r11 == 0) goto L_0x02b2
            if (r11 == r2) goto L_0x02aa
            if (r11 == r13) goto L_0x02a1
            if (r11 == r12) goto L_0x0298
            goto L_0x0257
        L_0x0298:
            com.google.android.gms.internal.ads.q2 r0 = d(r0)
            r4 = 0
            r0.f16032g = r4
            goto L_0x04f3
        L_0x02a1:
            r4 = 0
            com.google.android.gms.internal.ads.q2 r0 = d(r0)
            r0.f16032g = r2
            goto L_0x04f3
        L_0x02aa:
            r4 = 0
            com.google.android.gms.internal.ads.q2 r0 = d(r0)
            r0.f16031f = r4
            goto L_0x0257
        L_0x02b2:
            com.google.android.gms.internal.ads.q2 r0 = d(r0)
            r0.f16031f = r2
            goto L_0x0257
        L_0x02b9:
            java.lang.String r4 = com.google.android.gms.internal.ads.J7.l(r6)
            int r6 = r4.hashCode()
            r7 = -1392885889(0xffffffffacfa3f7f, float:-7.112477E-12)
            if (r6 == r7) goto L_0x02d1
            if (r6 == r11) goto L_0x02c9
            goto L_0x02db
        L_0x02c9:
            boolean r4 = r4.equals(r15)
            if (r4 == 0) goto L_0x02db
            r11 = r2
            goto L_0x02dc
        L_0x02d1:
            java.lang.String r6 = "before"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L_0x02db
            r11 = 0
            goto L_0x02dc
        L_0x02db:
            r11 = -1
        L_0x02dc:
            if (r11 == 0) goto L_0x02ea
            if (r11 == r2) goto L_0x02e2
            goto L_0x0257
        L_0x02e2:
            com.google.android.gms.internal.ads.q2 r0 = d(r0)
            r0.f16038n = r13
            goto L_0x0257
        L_0x02ea:
            com.google.android.gms.internal.ads.q2 r0 = d(r0)
            r0.f16038n = r2
            goto L_0x0257
        L_0x02f2:
            java.lang.String r4 = com.google.android.gms.internal.ads.J7.l(r6)
            int r6 = r4.hashCode()
            switch(r6) {
                case -618561360: goto L_0x0330;
                case -410956671: goto L_0x0326;
                case -250518009: goto L_0x031c;
                case -136074796: goto L_0x0312;
                case 3016401: goto L_0x0308;
                case 3556653: goto L_0x02fe;
                default: goto L_0x02fd;
            }
        L_0x02fd:
            goto L_0x033a
        L_0x02fe:
            java.lang.String r6 = "text"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L_0x033a
            r11 = r12
            goto L_0x033b
        L_0x0308:
            java.lang.String r6 = "base"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L_0x033a
            r11 = r2
            goto L_0x033b
        L_0x0312:
            java.lang.String r6 = "textContainer"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L_0x033a
            r11 = r10
            goto L_0x033b
        L_0x031c:
            java.lang.String r6 = "delimiter"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L_0x033a
            r11 = 5
            goto L_0x033b
        L_0x0326:
            java.lang.String r6 = "container"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L_0x033a
            r11 = 0
            goto L_0x033b
        L_0x0330:
            java.lang.String r6 = "baseContainer"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L_0x033a
            r11 = r13
            goto L_0x033b
        L_0x033a:
            r11 = -1
        L_0x033b:
            if (r11 == 0) goto L_0x0362
            if (r11 == r2) goto L_0x035a
            if (r11 == r13) goto L_0x035a
            if (r11 == r12) goto L_0x0352
            if (r11 == r10) goto L_0x0352
            r4 = 5
            if (r11 == r4) goto L_0x034a
            goto L_0x0257
        L_0x034a:
            com.google.android.gms.internal.ads.q2 r0 = d(r0)
            r0.f16037m = r10
            goto L_0x0257
        L_0x0352:
            com.google.android.gms.internal.ads.q2 r0 = d(r0)
            r0.f16037m = r12
            goto L_0x0257
        L_0x035a:
            com.google.android.gms.internal.ads.q2 r0 = d(r0)
            r0.f16037m = r13
            goto L_0x0257
        L_0x0362:
            com.google.android.gms.internal.ads.q2 r0 = d(r0)
            r0.f16037m = r2
            goto L_0x0257
        L_0x036a:
            java.lang.String r4 = com.google.android.gms.internal.ads.J7.l(r6)
            int r6 = r4.hashCode()
            r7 = 96673(0x179a1, float:1.35468E-40)
            if (r6 == r7) goto L_0x0382
            if (r6 == r14) goto L_0x037a
            goto L_0x038c
        L_0x037a:
            boolean r4 = r4.equals(r8)
            if (r4 == 0) goto L_0x038c
            r11 = 0
            goto L_0x038d
        L_0x0382:
            java.lang.String r6 = "all"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L_0x038c
            r11 = r2
            goto L_0x038d
        L_0x038c:
            r11 = -1
        L_0x038d:
            if (r11 == 0) goto L_0x039b
            if (r11 == r2) goto L_0x0393
            goto L_0x0257
        L_0x0393:
            com.google.android.gms.internal.ads.q2 r0 = d(r0)
            r0.f16041q = r2
            goto L_0x0257
        L_0x039b:
            com.google.android.gms.internal.ads.q2 r0 = d(r0)
            r4 = 0
            r0.f16041q = r4
            goto L_0x0257
        L_0x03a4:
            com.google.android.gms.internal.ads.q2 r0 = d(r0)
            android.text.Layout$Alignment r4 = c(r6)
            r0.f16040p = r4
            goto L_0x0257
        L_0x03b0:
            com.google.android.gms.internal.ads.q2 r0 = d(r0)
            android.text.Layout$Alignment r4 = c(r6)
            r0.f16039o = r4
            goto L_0x0257
        L_0x03bc:
            com.google.android.gms.internal.ads.q2 r0 = d(r0)
            java.lang.String r4 = "italic"
            boolean r4 = r4.equalsIgnoreCase(r6)
            r0.f16034i = r4
            goto L_0x0257
        L_0x03ca:
            com.google.android.gms.internal.ads.q2 r0 = d(r0)
            java.lang.String r4 = "bold"
            boolean r4 = r4.equalsIgnoreCase(r6)
            r0.f16033h = r4
            goto L_0x0257
        L_0x03d8:
            com.google.android.gms.internal.ads.q2 r0 = d(r0)     // Catch:{ P1 -> 0x04a8 }
            java.lang.String r4 = "\\s+"
            int r7 = com.google.android.gms.internal.ads.So.f11890a     // Catch:{ P1 -> 0x04a8 }
            r7 = -1
            java.lang.String[] r4 = r6.split(r4, r7)     // Catch:{ P1 -> 0x04a8 }
            int r8 = r4.length     // Catch:{ P1 -> 0x04a8 }
            java.util.regex.Pattern r10 = f15497u
            if (r8 != r2) goto L_0x03ef
            java.util.regex.Matcher r4 = r10.matcher(r6)     // Catch:{ P1 -> 0x04a8 }
            goto L_0x03fc
        L_0x03ef:
            if (r8 != r13) goto L_0x048c
            r4 = r4[r2]     // Catch:{ P1 -> 0x04a8 }
            java.util.regex.Matcher r4 = r10.matcher(r4)     // Catch:{ P1 -> 0x04a8 }
            java.lang.String r8 = "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first."
            com.google.android.gms.internal.ads.Ih.M(r9, r8)     // Catch:{ P1 -> 0x04a8 }
        L_0x03fc:
            boolean r8 = r4.matches()     // Catch:{ P1 -> 0x04a8 }
            java.lang.String r10 = "'."
            if (r8 == 0) goto L_0x0472
            java.lang.String r8 = r4.group(r12)     // Catch:{ P1 -> 0x04a8 }
            if (r8 == 0) goto L_0x0471
            int r11 = r8.hashCode()     // Catch:{ P1 -> 0x04a8 }
            r14 = 37
            if (r11 == r14) goto L_0x042f
            r14 = 3240(0xca8, float:4.54E-42)
            if (r11 == r14) goto L_0x0425
            r14 = 3592(0xe08, float:5.033E-42)
            if (r11 == r14) goto L_0x041b
            goto L_0x0439
        L_0x041b:
            java.lang.String r11 = "px"
            boolean r11 = r8.equals(r11)
            if (r11 == 0) goto L_0x0439
            r11 = 0
            goto L_0x043a
        L_0x0425:
            java.lang.String r11 = "em"
            boolean r11 = r8.equals(r11)
            if (r11 == 0) goto L_0x0439
            r11 = r2
            goto L_0x043a
        L_0x042f:
            java.lang.String r11 = "%"
            boolean r11 = r8.equals(r11)
            if (r11 == 0) goto L_0x0439
            r11 = r13
            goto L_0x043a
        L_0x0439:
            r11 = r7
        L_0x043a:
            if (r11 == 0) goto L_0x0460
            if (r11 == r2) goto L_0x045d
            if (r11 != r13) goto L_0x0443
            r0.j = r12     // Catch:{ P1 -> 0x04a8 }
            goto L_0x0462
        L_0x0443:
            com.google.android.gms.internal.ads.P1 r4 = new com.google.android.gms.internal.ads.P1     // Catch:{ P1 -> 0x04a8 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ P1 -> 0x04a8 }
            r7.<init>()     // Catch:{ P1 -> 0x04a8 }
            java.lang.String r11 = "Invalid unit for fontSize: '"
            r7.append(r11)     // Catch:{ P1 -> 0x04a8 }
            r7.append(r8)     // Catch:{ P1 -> 0x04a8 }
            r7.append(r10)     // Catch:{ P1 -> 0x04a8 }
            java.lang.String r7 = r7.toString()     // Catch:{ P1 -> 0x04a8 }
            r4.<init>(r7)     // Catch:{ P1 -> 0x04a8 }
            throw r4     // Catch:{ P1 -> 0x04a8 }
        L_0x045d:
            r0.j = r13     // Catch:{ P1 -> 0x04a8 }
            goto L_0x0462
        L_0x0460:
            r0.j = r2     // Catch:{ P1 -> 0x04a8 }
        L_0x0462:
            java.lang.String r4 = r4.group(r2)     // Catch:{ P1 -> 0x04a8 }
            if (r4 == 0) goto L_0x0470
            float r4 = java.lang.Float.parseFloat(r4)     // Catch:{ P1 -> 0x04a8 }
            r0.f16035k = r4     // Catch:{ P1 -> 0x04a8 }
            goto L_0x0257
        L_0x0470:
            throw r16     // Catch:{ P1 -> 0x04a8 }
        L_0x0471:
            throw r16     // Catch:{ P1 -> 0x04a8 }
        L_0x0472:
            com.google.android.gms.internal.ads.P1 r4 = new com.google.android.gms.internal.ads.P1     // Catch:{ P1 -> 0x04a8 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ P1 -> 0x04a8 }
            r7.<init>()     // Catch:{ P1 -> 0x04a8 }
            java.lang.String r8 = "Invalid expression for fontSize: '"
            r7.append(r8)     // Catch:{ P1 -> 0x04a8 }
            r7.append(r6)     // Catch:{ P1 -> 0x04a8 }
            r7.append(r10)     // Catch:{ P1 -> 0x04a8 }
            java.lang.String r7 = r7.toString()     // Catch:{ P1 -> 0x04a8 }
            r4.<init>(r7)     // Catch:{ P1 -> 0x04a8 }
            throw r4     // Catch:{ P1 -> 0x04a8 }
        L_0x048c:
            com.google.android.gms.internal.ads.P1 r4 = new com.google.android.gms.internal.ads.P1     // Catch:{ P1 -> 0x04a8 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ P1 -> 0x04a8 }
            r7.<init>()     // Catch:{ P1 -> 0x04a8 }
            java.lang.String r10 = "Invalid number of entries for fontSize: "
            r7.append(r10)     // Catch:{ P1 -> 0x04a8 }
            r7.append(r8)     // Catch:{ P1 -> 0x04a8 }
            java.lang.String r8 = "."
            r7.append(r8)     // Catch:{ P1 -> 0x04a8 }
            java.lang.String r7 = r7.toString()     // Catch:{ P1 -> 0x04a8 }
            r4.<init>(r7)     // Catch:{ P1 -> 0x04a8 }
            throw r4     // Catch:{ P1 -> 0x04a8 }
        L_0x04a8:
            java.lang.String r4 = "Failed parsing fontSize value: "
            androidx.fragment.app.C0564w.t(r6, r4, r9)
            goto L_0x0257
        L_0x04af:
            com.google.android.gms.internal.ads.q2 r0 = d(r0)
            r0.f16026a = r6
            goto L_0x0257
        L_0x04b7:
            com.google.android.gms.internal.ads.q2 r0 = d(r0)
            r4 = 0
            int r7 = com.google.android.gms.internal.ads.C1561pi.a(r6, r4)     // Catch:{ IllegalArgumentException -> 0x04c6 }
            r0.f16027b = r7     // Catch:{ IllegalArgumentException -> 0x04c6 }
            r0.f16028c = r2     // Catch:{ IllegalArgumentException -> 0x04c6 }
            goto L_0x0257
        L_0x04c6:
            java.lang.String r4 = "Failed parsing color value: "
            androidx.fragment.app.C0564w.t(r6, r4, r9)
            goto L_0x0257
        L_0x04cd:
            com.google.android.gms.internal.ads.q2 r0 = d(r0)
            r4 = 0
            int r7 = com.google.android.gms.internal.ads.C1561pi.a(r6, r4)     // Catch:{ IllegalArgumentException -> 0x04db }
            r0.f16029d = r7     // Catch:{ IllegalArgumentException -> 0x04db }
            r0.f16030e = r2     // Catch:{ IllegalArgumentException -> 0x04db }
            goto L_0x04f3
        L_0x04db:
            java.lang.String r7 = "Failed parsing background value: "
            androidx.fragment.app.C0564w.t(r6, r7, r9)
            goto L_0x04f3
        L_0x04e1:
            java.lang.String r7 = r1.getName()
            java.lang.String r8 = "style"
            boolean r7 = r8.equals(r7)
            if (r7 == 0) goto L_0x04f3
            com.google.android.gms.internal.ads.q2 r0 = d(r0)
            r0.f16036l = r6
        L_0x04f3:
            int r5 = r5 + r2
            goto L_0x000b
        L_0x04f6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1494o2.e(org.xmlpull.v1.XmlPullParser, com.google.android.gms.internal.ads.q2):com.google.android.gms.internal.ads.q2");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r48v1, resolved type: java.lang.Throwable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: N.o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v9, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v22, resolved type: com.google.android.gms.internal.ads.q2} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v23, resolved type: com.google.android.gms.internal.ads.n2} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v36, resolved type: com.google.android.gms.internal.ads.p2} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v46, resolved type: com.google.android.gms.internal.ads.p2} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v79, resolved type: com.google.android.gms.internal.ads.p2} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v85, resolved type: com.google.android.gms.internal.ads.p2} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v20, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v21, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v22, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v23, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v81, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v86, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v87, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v48, resolved type: com.google.android.gms.internal.ads.n2} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v51, resolved type: com.google.android.gms.internal.ads.n2} */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Can't wrap try/catch for region: R(2:261|262) */
    /* JADX WARNING: Code restructure failed: missing block: B:206:?, code lost:
        com.google.android.gms.internal.ads.Ih.M("TtmlParser", "Ignoring region with malformed origin: ".concat(r0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:222:?, code lost:
        com.google.android.gms.internal.ads.Ih.M("TtmlParser", "Ignoring region with malformed origin: ".concat(r0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:247:?, code lost:
        com.google.android.gms.internal.ads.Ih.M("TtmlParser", "Ignoring region with malformed extent: ".concat(java.lang.String.valueOf(r0)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:262:?, code lost:
        com.google.android.gms.internal.ads.Ih.M("TtmlParser", "Ignoring region with malformed extent: ".concat(java.lang.String.valueOf(r0)));
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:205:0x03a1 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:221:0x03e4 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:246:0x044d */
    /* JADX WARNING: Missing exception handler attribute for start block: B:261:0x0493 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:85:0x0193 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x0207 A[SYNTHETIC, Splitter:B:111:0x0207] */
    /* JADX WARNING: Removed duplicated region for block: B:148:0x02a4 A[LOOP:1: B:148:0x02a4->B:323:0x0577, LOOP_START, PHI: r4 r9 r10 r11 r12 r14 r21 r31 
      PHI: (r4v29 com.google.android.gms.internal.ads.n2) = (r4v6 com.google.android.gms.internal.ads.n2), (r4v31 com.google.android.gms.internal.ads.n2) binds: [B:147:0x02a2, B:323:0x0577] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r9v10 java.lang.String) = (r9v7 java.lang.String), (r9v12 java.lang.String) binds: [B:147:0x02a2, B:323:0x0577] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r10v27 java.util.HashMap) = (r10v1 java.util.HashMap), (r10v29 java.util.HashMap) binds: [B:147:0x02a2, B:323:0x0577] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r11v9 java.lang.String) = (r11v6 java.lang.String), (r11v10 java.lang.String) binds: [B:147:0x02a2, B:323:0x0577] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r12v12 java.lang.String) = (r12v5 java.lang.String), (r12v13 java.lang.String) binds: [B:147:0x02a2, B:323:0x0577] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r14v13 java.lang.String) = (r14v9 java.lang.String), (r14v14 java.lang.String) binds: [B:147:0x02a2, B:323:0x0577] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r21v3 int) = (r21v2 int), (r21v4 int) binds: [B:147:0x02a2, B:323:0x0577] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r31v12 java.util.HashMap) = (r31v1 java.util.HashMap), (r31v13 java.util.HashMap) binds: [B:147:0x02a2, B:323:0x0577] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:233:0x041c A[Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }] */
    /* JADX WARNING: Removed duplicated region for block: B:264:0x04af A[Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }] */
    /* JADX WARNING: Removed duplicated region for block: B:267:0x04bb A[Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }] */
    /* JADX WARNING: Removed duplicated region for block: B:280:0x04e5  */
    /* JADX WARNING: Removed duplicated region for block: B:284:0x04f4  */
    /* JADX WARNING: Removed duplicated region for block: B:289:0x050a A[Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }] */
    /* JADX WARNING: Removed duplicated region for block: B:309:0x0545  */
    /* JADX WARNING: Removed duplicated region for block: B:313:0x054e  */
    /* JADX WARNING: Removed duplicated region for block: B:323:0x0577 A[LOOP:1: B:148:0x02a4->B:323:0x0577, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:324:0x0588  */
    /* JADX WARNING: Removed duplicated region for block: B:431:0x06ed A[Catch:{ P1 -> 0x0708 }] */
    /* JADX WARNING: Removed duplicated region for block: B:495:0x0570 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x01a5 A[Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final M1.C0153n a(byte[] r47, int r48, int r49) {
        /*
            r46 = this;
            r2 = 2
            r3 = 1
            java.lang.String r4 = ""
            java.lang.String r5 = "http://www.w3.org/ns/ttml#parameter"
            r6 = r46
            org.xmlpull.v1.XmlPullParserFactory r0 = r6.f15503r     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            org.xmlpull.v1.XmlPullParser r7 = r0.newPullParser()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            java.util.HashMap r8 = new java.util.HashMap     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r8.<init>()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            java.util.HashMap r9 = new java.util.HashMap     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r9.<init>()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            java.util.HashMap r10 = new java.util.HashMap     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r10.<init>()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            com.google.android.gms.internal.ads.p2 r11 = new com.google.android.gms.internal.ads.p2     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            java.lang.String r12 = ""
            r13 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            r15 = -2147483648(0xffffffff80000000, float:-0.0)
            r14 = r13
            r16 = r15
            r17 = r13
            r18 = r13
            r19 = r15
            r20 = r13
            r21 = r15
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r9.put(r4, r11)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r11 = r47
            r12 = r48
            r13 = r49
            r0.<init>(r11, r12, r13)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r11 = 0
            r7.setInput(r0, r11)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            java.util.ArrayDeque r12 = new java.util.ArrayDeque     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r12.<init>()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            int r0 = r7.getEventType()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            com.google.android.gms.internal.ads.n2 r14 = f15502z
            r16 = r11
            r20 = r16
            r18 = r14
            r17 = 0
            r19 = 15
        L_0x005d:
            if (r0 == r3) goto L_0x079d
            java.lang.Object r21 = r12.peek()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r15 = r21
            com.google.android.gms.internal.ads.m2 r15 = (com.google.android.gms.internal.ads.C1406m2) r15     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r48 = r11
            if (r17 != 0) goto L_0x076b
            java.lang.String r11 = r7.getName()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r21 = 0
            java.lang.String r13 = "tt"
            if (r0 != r2) goto L_0x0718
            boolean r0 = r13.equals(r11)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r23 = r3
            java.lang.String r3 = "extent"
            java.util.regex.Pattern r2 = f15500x
            r24 = 1065353216(0x3f800000, float:1.0)
            java.lang.String r1 = "TtmlParser"
            if (r0 == 0) goto L_0x01ea
            java.lang.String r0 = "frameRate"
            java.lang.String r0 = r7.getAttributeValue(r5, r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r0 == 0) goto L_0x009a
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
        L_0x0091:
            r26 = r4
            goto L_0x009d
        L_0x0094:
            r0 = move-exception
            goto L_0x07a2
        L_0x0097:
            r0 = move-exception
            goto L_0x07aa
        L_0x009a:
            r0 = 30
            goto L_0x0091
        L_0x009d:
            java.lang.String r4 = "frameRateMultiplier"
            java.lang.String r4 = r7.getAttributeValue(r5, r4)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            java.lang.String r6 = " "
            if (r4 == 0) goto L_0x00d0
            int r18 = com.google.android.gms.internal.ads.So.f11890a     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r27 = r12
            r12 = -1
            java.lang.String[] r4 = r4.split(r6, r12)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            int r12 = r4.length     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r18 = r4
            r4 = 2
            if (r12 != r4) goto L_0x00b9
            r4 = r23
            goto L_0x00bb
        L_0x00b9:
            r4 = r21
        L_0x00bb:
            java.lang.String r12 = "frameRateMultiplier doesn't have 2 parts"
            com.google.android.gms.internal.ads.C7.c0(r12, r4)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r4 = r18[r21]     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            int r4 = java.lang.Integer.parseInt(r4)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            float r4 = (float) r4     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r12 = r18[r23]     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            int r12 = java.lang.Integer.parseInt(r12)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            float r12 = (float) r12     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            float r4 = r4 / r12
            goto L_0x00d4
        L_0x00d0:
            r27 = r12
            r4 = r24
        L_0x00d4:
            int r12 = r14.f15327b     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r18 = r4
            java.lang.String r4 = "subFrameRate"
            java.lang.String r4 = r7.getAttributeValue(r5, r4)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r4 == 0) goto L_0x00e4
            int r12 = java.lang.Integer.parseInt(r4)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
        L_0x00e4:
            int r4 = r14.f15328c     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r19 = r4
            java.lang.String r4 = "tickRate"
            java.lang.String r4 = r7.getAttributeValue(r5, r4)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r4 == 0) goto L_0x00f7
            int r4 = java.lang.Integer.parseInt(r4)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
        L_0x00f4:
            r28 = r14
            goto L_0x00fa
        L_0x00f7:
            r4 = r19
            goto L_0x00f4
        L_0x00fa:
            com.google.android.gms.internal.ads.n2 r14 = new com.google.android.gms.internal.ads.n2     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            float r0 = (float) r0     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            float r0 = r0 * r18
            r14.<init>(r0, r12, r4)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            java.lang.String r0 = "cellResolution"
            java.lang.String r0 = r7.getAttributeValue(r5, r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r0 != 0) goto L_0x0116
            r29 = r5
        L_0x010c:
            r31 = r9
            r18 = r14
            r30 = r15
        L_0x0112:
            r19 = 15
            goto L_0x019c
        L_0x0116:
            java.util.regex.Pattern r4 = f15501y     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            java.util.regex.Matcher r4 = r4.matcher(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            boolean r12 = r4.matches()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r29 = r5
            java.lang.String r5 = "Ignoring malformed cell resolution: "
            if (r12 != 0) goto L_0x012e
            java.lang.String r0 = r5.concat(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            com.google.android.gms.internal.ads.Ih.M(r1, r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            goto L_0x010c
        L_0x012e:
            r12 = r23
            java.lang.String r18 = r4.group(r12)     // Catch:{ NumberFormatException -> 0x0187 }
            if (r18 == 0) goto L_0x018c
            int r12 = java.lang.Integer.parseInt(r18)     // Catch:{ NumberFormatException -> 0x0187 }
            r18 = r14
            r14 = 2
            java.lang.String r4 = r4.group(r14)     // Catch:{ NumberFormatException -> 0x017d }
            if (r4 == 0) goto L_0x0182
            int r4 = java.lang.Integer.parseInt(r4)     // Catch:{ NumberFormatException -> 0x017d }
            if (r12 == 0) goto L_0x0156
            if (r4 == 0) goto L_0x0150
            r14 = r4
            r30 = r15
            r4 = 1
            goto L_0x015b
        L_0x0150:
            r30 = r15
            r4 = r21
            r14 = r4
            goto L_0x015b
        L_0x0156:
            r14 = r4
            r30 = r15
            r4 = r21
        L_0x015b:
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x017a }
            r15.<init>()     // Catch:{ NumberFormatException -> 0x017a }
            r31 = r9
            java.lang.String r9 = "Invalid cell resolution "
            r15.append(r9)     // Catch:{ NumberFormatException -> 0x0193 }
            r15.append(r12)     // Catch:{ NumberFormatException -> 0x0193 }
            r15.append(r6)     // Catch:{ NumberFormatException -> 0x0193 }
            r15.append(r14)     // Catch:{ NumberFormatException -> 0x0193 }
            java.lang.String r6 = r15.toString()     // Catch:{ NumberFormatException -> 0x0193 }
            com.google.android.gms.internal.ads.C7.c0(r6, r4)     // Catch:{ NumberFormatException -> 0x0193 }
            r19 = r14
            goto L_0x019c
        L_0x017a:
            r31 = r9
            goto L_0x0193
        L_0x017d:
            r31 = r9
        L_0x017f:
            r30 = r15
            goto L_0x0193
        L_0x0182:
            r31 = r9
            r30 = r15
            throw r48     // Catch:{ NumberFormatException -> 0x0193 }
        L_0x0187:
            r31 = r9
            r18 = r14
            goto L_0x017f
        L_0x018c:
            r31 = r9
            r18 = r14
            r30 = r15
            throw r48     // Catch:{ NumberFormatException -> 0x0193 }
        L_0x0193:
            java.lang.String r0 = r5.concat(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            com.google.android.gms.internal.ads.Ih.M(r1, r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            goto L_0x0112
        L_0x019c:
            java.lang.String r0 = com.google.android.gms.internal.ads.J7.n(r7, r3)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r0 != 0) goto L_0x01a5
        L_0x01a2:
            r20 = r48
            goto L_0x01e3
        L_0x01a5:
            java.util.regex.Matcher r4 = r2.matcher(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            boolean r5 = r4.matches()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r5 != 0) goto L_0x01b9
            java.lang.String r4 = "Ignoring non-pixel tts extent: "
            java.lang.String r0 = r4.concat(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            com.google.android.gms.internal.ads.Ih.M(r1, r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            goto L_0x01a2
        L_0x01b9:
            r12 = 1
            java.lang.String r5 = r4.group(r12)     // Catch:{ NumberFormatException -> 0x01d9 }
            if (r5 == 0) goto L_0x01d8
            int r5 = java.lang.Integer.parseInt(r5)     // Catch:{ NumberFormatException -> 0x01d9 }
            r14 = 2
            java.lang.String r4 = r4.group(r14)     // Catch:{ NumberFormatException -> 0x01d9 }
            if (r4 == 0) goto L_0x01d7
            int r4 = java.lang.Integer.parseInt(r4)     // Catch:{ NumberFormatException -> 0x01d9 }
            N.o r6 = new N.o     // Catch:{ NumberFormatException -> 0x01d9 }
            r6.<init>(r5, r4, r14)     // Catch:{ NumberFormatException -> 0x01d9 }
            r20 = r6
            goto L_0x01e3
        L_0x01d7:
            throw r48     // Catch:{ NumberFormatException -> 0x01d9 }
        L_0x01d8:
            throw r48     // Catch:{ NumberFormatException -> 0x01d9 }
        L_0x01d9:
            java.lang.String r4 = "Ignoring malformed tts extent: "
            java.lang.String r0 = r4.concat(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            com.google.android.gms.internal.ads.Ih.M(r1, r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            goto L_0x01a2
        L_0x01e3:
            r4 = r18
            r5 = r19
            r6 = r20
            goto L_0x01f7
        L_0x01ea:
            r26 = r4
            r29 = r5
            r31 = r9
            r27 = r12
            r28 = r14
            r30 = r15
            goto L_0x01e3
        L_0x01f7:
            boolean r0 = r11.equals(r13)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            java.lang.String r9 = "image"
            java.lang.String r12 = "metadata"
            java.lang.String r13 = "region"
            java.lang.String r14 = "head"
            java.lang.String r15 = "style"
            if (r0 != 0) goto L_0x029c
            boolean r0 = r11.equals(r14)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r0 != 0) goto L_0x029c
            java.lang.String r0 = "body"
            boolean r0 = r11.equals(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r0 != 0) goto L_0x029c
            java.lang.String r0 = "div"
            boolean r0 = r11.equals(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r0 != 0) goto L_0x029c
            java.lang.String r0 = "p"
            boolean r0 = r11.equals(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r0 != 0) goto L_0x029c
            java.lang.String r0 = "span"
            boolean r0 = r11.equals(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r0 != 0) goto L_0x029c
            java.lang.String r0 = "br"
            boolean r0 = r11.equals(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r0 != 0) goto L_0x029c
            boolean r0 = r11.equals(r15)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r0 != 0) goto L_0x029c
            java.lang.String r0 = "styling"
            boolean r0 = r11.equals(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r0 != 0) goto L_0x029c
            java.lang.String r0 = "layout"
            boolean r0 = r11.equals(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r0 != 0) goto L_0x029c
            boolean r0 = r11.equals(r13)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r0 != 0) goto L_0x029c
            boolean r0 = r11.equals(r12)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r0 != 0) goto L_0x029c
            boolean r0 = r11.equals(r9)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r0 != 0) goto L_0x029c
            java.lang.String r0 = "data"
            boolean r0 = r11.equals(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r0 != 0) goto L_0x029c
            java.lang.String r0 = "information"
            boolean r0 = r11.equals(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r0 == 0) goto L_0x026e
            goto L_0x029c
        L_0x026e:
            java.lang.String r0 = r7.getName()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r2.<init>()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            java.lang.String r3 = "Ignoring unsupported tag: "
            r2.append(r3)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r2.append(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            java.lang.String r0 = r2.toString()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            com.google.android.gms.internal.ads.Ih.I(r1, r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r18 = r4
            r19 = r5
            r20 = r6
            r2 = r10
            r3 = r21
            r10 = r27
            r9 = r31
        L_0x0293:
            r14 = 2
            r17 = 1
        L_0x0296:
            r23 = 1
        L_0x0298:
            r25 = -1
            goto L_0x0786
        L_0x029c:
            boolean r0 = r14.equals(r11)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            java.lang.String r11 = "\\s+"
            if (r0 == 0) goto L_0x0588
        L_0x02a4:
            r7.next()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            boolean r0 = com.google.android.gms.internal.ads.J7.M(r7, r15)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r0 == 0) goto L_0x0309
            java.lang.String r0 = com.google.android.gms.internal.ads.J7.n(r7, r15)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r18 = r4
            com.google.android.gms.internal.ads.q2 r4 = new com.google.android.gms.internal.ads.q2     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r4.<init>()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            com.google.android.gms.internal.ads.q2 r4 = e(r7, r4)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r0 == 0) goto L_0x02f0
            java.lang.String r0 = r0.trim()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            boolean r19 = r0.isEmpty()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r19 == 0) goto L_0x02cf
            r19 = r14
            r14 = r21
            java.lang.String[] r0 = new java.lang.String[r14]     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            goto L_0x02d8
        L_0x02cf:
            r19 = r14
            int r14 = com.google.android.gms.internal.ads.So.f11890a     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r14 = -1
            java.lang.String[] r0 = r0.split(r11, r14)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
        L_0x02d8:
            int r14 = r0.length     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r20 = r11
            r11 = 0
        L_0x02dc:
            if (r11 >= r14) goto L_0x02f4
            r22 = r11
            r11 = r0[r22]     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            java.lang.Object r11 = r8.get(r11)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            com.google.android.gms.internal.ads.q2 r11 = (com.google.android.gms.internal.ads.C1582q2) r11     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r4.d(r11)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r23 = 1
            int r11 = r22 + 1
            goto L_0x02dc
        L_0x02f0:
            r20 = r11
            r19 = r14
        L_0x02f4:
            java.lang.String r0 = r4.b()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r0 == 0) goto L_0x02fd
            r8.put(r0, r4)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
        L_0x02fd:
            r43 = r9
            r45 = r10
            r44 = r12
            r0 = r19
            r9 = r31
            goto L_0x056a
        L_0x0309:
            r18 = r4
            r20 = r11
            r19 = r14
            boolean r0 = com.google.android.gms.internal.ads.J7.M(r7, r13)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            java.lang.String r4 = "id"
            if (r0 != 0) goto L_0x033a
            boolean r0 = com.google.android.gms.internal.ads.J7.M(r7, r12)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r0 == 0) goto L_0x02fd
        L_0x031d:
            r7.next()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            boolean r0 = com.google.android.gms.internal.ads.J7.M(r7, r9)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r0 == 0) goto L_0x0333
            java.lang.String r0 = com.google.android.gms.internal.ads.J7.n(r7, r4)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r0 == 0) goto L_0x0333
            java.lang.String r11 = r7.nextText()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r10.put(r0, r11)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
        L_0x0333:
            boolean r0 = com.google.android.gms.internal.ads.J7.G(r7, r12)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r0 == 0) goto L_0x031d
            goto L_0x02fd
        L_0x033a:
            java.lang.String r33 = com.google.android.gms.internal.ads.J7.n(r7, r4)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r33 != 0) goto L_0x034a
            r0 = r48
            r43 = r9
            r45 = r10
            r44 = r12
            goto L_0x055b
        L_0x034a:
            java.lang.String r0 = "origin"
            java.lang.String r0 = com.google.android.gms.internal.ads.J7.n(r7, r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r0 != 0) goto L_0x0364
            java.lang.String r4 = com.google.android.gms.internal.ads.J7.n(r7, r15)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r4 == 0) goto L_0x0364
            java.lang.Object r4 = r8.get(r4)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            com.google.android.gms.internal.ads.q2 r4 = (com.google.android.gms.internal.ads.C1582q2) r4     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r4 == 0) goto L_0x0364
            java.lang.String r0 = r4.c()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
        L_0x0364:
            java.lang.String r4 = "Ignoring region with missing tts:extent: "
            java.util.regex.Pattern r11 = f15499w
            if (r0 == 0) goto L_0x03f6
            r49 = 1120403456(0x42c80000, float:100.0)
            java.util.regex.Matcher r14 = r11.matcher(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r43 = r9
            java.util.regex.Matcher r9 = r2.matcher(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            boolean r22 = r14.matches()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r44 = r12
            java.lang.String r12 = "Ignoring region with malformed origin: "
            if (r22 == 0) goto L_0x03ac
            r45 = r10
            r10 = 1
            java.lang.String r9 = r14.group(r10)     // Catch:{ NumberFormatException -> 0x03a1 }
            if (r9 == 0) goto L_0x03a0
            float r9 = java.lang.Float.parseFloat(r9)     // Catch:{ NumberFormatException -> 0x03a1 }
            float r9 = r9 / r49
            r10 = 2
            java.lang.String r14 = r14.group(r10)     // Catch:{ NumberFormatException -> 0x03a1 }
            if (r14 == 0) goto L_0x039f
            float r10 = java.lang.Float.parseFloat(r14)     // Catch:{ NumberFormatException -> 0x03a1 }
            float r10 = r10 / r49
            r34 = r9
            goto L_0x0402
        L_0x039f:
            throw r48     // Catch:{ NumberFormatException -> 0x03a1 }
        L_0x03a0:
            throw r48     // Catch:{ NumberFormatException -> 0x03a1 }
        L_0x03a1:
            java.lang.String r0 = r12.concat(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            com.google.android.gms.internal.ads.Ih.M(r1, r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
        L_0x03a8:
            r0 = r48
            goto L_0x055b
        L_0x03ac:
            r45 = r10
            boolean r10 = r9.matches()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r10 == 0) goto L_0x03ec
            if (r6 != 0) goto L_0x03be
            java.lang.String r0 = r4.concat(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            com.google.android.gms.internal.ads.Ih.M(r1, r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            goto L_0x03a8
        L_0x03be:
            r10 = 1
            java.lang.String r14 = r9.group(r10)     // Catch:{ NumberFormatException -> 0x03e4 }
            if (r14 == 0) goto L_0x03e3
            int r10 = java.lang.Integer.parseInt(r14)     // Catch:{ NumberFormatException -> 0x03e4 }
            r14 = 2
            java.lang.String r9 = r9.group(r14)     // Catch:{ NumberFormatException -> 0x03e4 }
            if (r9 == 0) goto L_0x03e2
            int r9 = java.lang.Integer.parseInt(r9)     // Catch:{ NumberFormatException -> 0x03e4 }
            float r10 = (float) r10     // Catch:{ NumberFormatException -> 0x03e4 }
            int r14 = r6.f3327b     // Catch:{ NumberFormatException -> 0x03e4 }
            float r14 = (float) r14     // Catch:{ NumberFormatException -> 0x03e4 }
            float r10 = r10 / r14
            float r9 = (float) r9     // Catch:{ NumberFormatException -> 0x03e4 }
            int r12 = r6.f3328c     // Catch:{ NumberFormatException -> 0x03e4 }
            float r12 = (float) r12     // Catch:{ NumberFormatException -> 0x03e4 }
            float r9 = r9 / r12
            r34 = r10
            r10 = r9
            goto L_0x0402
        L_0x03e2:
            throw r48     // Catch:{ NumberFormatException -> 0x03e4 }
        L_0x03e3:
            throw r48     // Catch:{ NumberFormatException -> 0x03e4 }
        L_0x03e4:
            java.lang.String r0 = r12.concat(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            com.google.android.gms.internal.ads.Ih.M(r1, r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            goto L_0x03a8
        L_0x03ec:
            java.lang.String r4 = "Ignoring region with unsupported origin: "
            java.lang.String r0 = r4.concat(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            com.google.android.gms.internal.ads.Ih.M(r1, r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            goto L_0x03a8
        L_0x03f6:
            r43 = r9
            r45 = r10
            r44 = r12
            r49 = 1120403456(0x42c80000, float:100.0)
            r9 = 0
            r10 = r9
            r34 = r10
        L_0x0402:
            java.lang.String r9 = com.google.android.gms.internal.ads.J7.n(r7, r3)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r9 != 0) goto L_0x041a
            java.lang.String r12 = com.google.android.gms.internal.ads.J7.n(r7, r15)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r12 == 0) goto L_0x041a
            java.lang.Object r12 = r8.get(r12)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            com.google.android.gms.internal.ads.q2 r12 = (com.google.android.gms.internal.ads.C1582q2) r12     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r12 == 0) goto L_0x041a
            java.lang.String r9 = r12.a()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
        L_0x041a:
            if (r9 == 0) goto L_0x04af
            java.util.regex.Matcher r11 = r11.matcher(r9)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            java.util.regex.Matcher r9 = r2.matcher(r9)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            boolean r12 = r11.matches()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            java.lang.String r14 = "Ignoring region with malformed extent: "
            if (r12 == 0) goto L_0x045a
            r12 = 1
            java.lang.String r4 = r11.group(r12)     // Catch:{ NumberFormatException -> 0x044d }
            if (r4 == 0) goto L_0x044c
            float r4 = java.lang.Float.parseFloat(r4)     // Catch:{ NumberFormatException -> 0x044d }
            float r4 = r4 / r49
            r9 = 2
            java.lang.String r11 = r11.group(r9)     // Catch:{ NumberFormatException -> 0x044d }
            if (r11 == 0) goto L_0x044b
            float r0 = java.lang.Float.parseFloat(r11)     // Catch:{ NumberFormatException -> 0x044d }
            float r0 = r0 / r49
        L_0x0446:
            r39 = r0
            r38 = r4
            goto L_0x04b3
        L_0x044b:
            throw r48     // Catch:{ NumberFormatException -> 0x044d }
        L_0x044c:
            throw r48     // Catch:{ NumberFormatException -> 0x044d }
        L_0x044d:
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            java.lang.String r0 = r14.concat(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            com.google.android.gms.internal.ads.Ih.M(r1, r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            goto L_0x03a8
        L_0x045a:
            boolean r11 = r9.matches()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r11 == 0) goto L_0x04a0
            if (r6 != 0) goto L_0x046f
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            java.lang.String r0 = r4.concat(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            com.google.android.gms.internal.ads.Ih.M(r1, r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            goto L_0x03a8
        L_0x046f:
            r12 = 1
            java.lang.String r4 = r9.group(r12)     // Catch:{ NumberFormatException -> 0x0493 }
            if (r4 == 0) goto L_0x0492
            int r4 = java.lang.Integer.parseInt(r4)     // Catch:{ NumberFormatException -> 0x0493 }
            r11 = 2
            java.lang.String r9 = r9.group(r11)     // Catch:{ NumberFormatException -> 0x0493 }
            if (r9 == 0) goto L_0x0491
            int r9 = java.lang.Integer.parseInt(r9)     // Catch:{ NumberFormatException -> 0x0493 }
            float r4 = (float) r4     // Catch:{ NumberFormatException -> 0x0493 }
            int r11 = r6.f3327b     // Catch:{ NumberFormatException -> 0x0493 }
            float r11 = (float) r11     // Catch:{ NumberFormatException -> 0x0493 }
            float r4 = r4 / r11
            float r9 = (float) r9     // Catch:{ NumberFormatException -> 0x0493 }
            int r0 = r6.f3328c     // Catch:{ NumberFormatException -> 0x0493 }
            float r0 = (float) r0     // Catch:{ NumberFormatException -> 0x0493 }
            float r0 = r9 / r0
            goto L_0x0446
        L_0x0491:
            throw r48     // Catch:{ NumberFormatException -> 0x0493 }
        L_0x0492:
            throw r48     // Catch:{ NumberFormatException -> 0x0493 }
        L_0x0493:
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            java.lang.String r0 = r14.concat(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            com.google.android.gms.internal.ads.Ih.M(r1, r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            goto L_0x03a8
        L_0x04a0:
            java.lang.String r4 = "Ignoring region with unsupported extent: "
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            java.lang.String r0 = r4.concat(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            com.google.android.gms.internal.ads.Ih.M(r1, r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            goto L_0x03a8
        L_0x04af:
            r38 = r24
            r39 = r38
        L_0x04b3:
            java.lang.String r0 = "displayAlign"
            java.lang.String r0 = com.google.android.gms.internal.ads.J7.n(r7, r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r0 == 0) goto L_0x04e8
            java.lang.String r0 = com.google.android.gms.internal.ads.J7.l(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            int r4 = r0.hashCode()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r9 = -1364013995(0xffffffffaeb2cc55, float:-8.1307995E-11)
            if (r4 == r9) goto L_0x04d8
            r9 = 92734940(0x58705dc, float:1.2697491E-35)
            if (r4 == r9) goto L_0x04ce
            goto L_0x04e2
        L_0x04ce:
            java.lang.String r4 = "after"
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L_0x04e2
            r0 = 1
            goto L_0x04e3
        L_0x04d8:
            java.lang.String r4 = "center"
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L_0x04e2
            r0 = 0
            goto L_0x04e3
        L_0x04e2:
            r0 = -1
        L_0x04e3:
            if (r0 == 0) goto L_0x04f4
            r12 = 1
            if (r0 == r12) goto L_0x04ed
        L_0x04e8:
            r35 = r10
            r37 = 0
            goto L_0x04fd
        L_0x04ed:
            float r10 = r10 + r39
            r35 = r10
            r37 = 2
            goto L_0x04fd
        L_0x04f4:
            r0 = 1073741824(0x40000000, float:2.0)
            float r0 = r39 / r0
            float r10 = r10 + r0
            r35 = r10
            r37 = 1
        L_0x04fd:
            float r0 = (float) r5
            float r41 = r24 / r0
            java.lang.String r0 = "writingMode"
            java.lang.String r0 = com.google.android.gms.internal.ads.J7.n(r7, r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == 0) goto L_0x0548
            java.lang.String r0 = com.google.android.gms.internal.ads.J7.l(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            int r9 = r0.hashCode()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r10 = 3694(0xe6e, float:5.176E-42)
            if (r9 == r10) goto L_0x0535
            r10 = 3553396(0x363874, float:4.979368E-39)
            if (r9 == r10) goto L_0x052b
            r10 = 3553576(0x363928, float:4.97962E-39)
            if (r9 == r10) goto L_0x0521
            goto L_0x053f
        L_0x0521:
            java.lang.String r9 = "tbrl"
            boolean r0 = r0.equals(r9)
            if (r0 == 0) goto L_0x053f
            r0 = 2
            goto L_0x0540
        L_0x052b:
            java.lang.String r9 = "tblr"
            boolean r0 = r0.equals(r9)
            if (r0 == 0) goto L_0x053f
            r0 = 1
            goto L_0x0540
        L_0x0535:
            java.lang.String r9 = "tb"
            boolean r0 = r0.equals(r9)
            if (r0 == 0) goto L_0x053f
            r0 = 0
            goto L_0x0540
        L_0x053f:
            r0 = -1
        L_0x0540:
            if (r0 == 0) goto L_0x054e
            r12 = 1
            if (r0 == r12) goto L_0x054e
            r14 = 2
            if (r0 == r14) goto L_0x054b
        L_0x0548:
            r42 = r4
            goto L_0x0550
        L_0x054b:
            r42 = 1
            goto L_0x0550
        L_0x054e:
            r42 = 2
        L_0x0550:
            com.google.android.gms.internal.ads.p2 r32 = new com.google.android.gms.internal.ads.p2     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r36 = 0
            r40 = 1
            r32.<init>(r33, r34, r35, r36, r37, r38, r39, r40, r41, r42)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r0 = r32
        L_0x055b:
            if (r0 == 0) goto L_0x0567
            java.lang.String r4 = r0.f15741a     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r9 = r31
            r9.put(r4, r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
        L_0x0564:
            r0 = r19
            goto L_0x056a
        L_0x0567:
            r9 = r31
            goto L_0x0564
        L_0x056a:
            boolean r4 = com.google.android.gms.internal.ads.J7.G(r7, r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r4 == 0) goto L_0x0577
            r2 = r18
            r10 = r27
            r3 = 0
            goto L_0x06fd
        L_0x0577:
            r14 = r0
            r31 = r9
            r4 = r18
            r11 = r20
            r9 = r43
            r12 = r44
            r10 = r45
            r21 = 0
            goto L_0x02a4
        L_0x0588:
            r18 = r4
            r45 = r10
            r20 = r11
            r9 = r31
            int r0 = r7.getAttributeCount()     // Catch:{ P1 -> 0x062d }
            r2 = r48
            com.google.android.gms.internal.ads.q2 r36 = e(r7, r2)     // Catch:{ P1 -> 0x062d }
            r38 = r26
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r14 = 0
            r31 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r33 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r37 = 0
            r39 = 0
        L_0x05b0:
            if (r14 >= r0) goto L_0x0697
            java.lang.String r4 = r7.getAttributeName(r14)     // Catch:{ P1 -> 0x0692 }
            java.lang.String r12 = r7.getAttributeValue(r14)     // Catch:{ P1 -> 0x0692 }
            int r19 = r4.hashCode()     // Catch:{ P1 -> 0x0692 }
            r40 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2 = 5
            switch(r19) {
                case -934795532: goto L_0x05f8;
                case 99841: goto L_0x05ee;
                case 100571: goto L_0x05e4;
                case 93616297: goto L_0x05da;
                case 109780401: goto L_0x05d2;
                case 1292595405: goto L_0x05c8;
                default: goto L_0x05c7;
            }
        L_0x05c7:
            goto L_0x0600
        L_0x05c8:
            java.lang.String r3 = "backgroundImage"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L_0x0600
            r3 = r2
            goto L_0x0601
        L_0x05d2:
            boolean r3 = r4.equals(r15)
            if (r3 == 0) goto L_0x0600
            r3 = 3
            goto L_0x0601
        L_0x05da:
            java.lang.String r3 = "begin"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L_0x0600
            r3 = 0
            goto L_0x0601
        L_0x05e4:
            java.lang.String r3 = "end"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L_0x0600
            r3 = 1
            goto L_0x0601
        L_0x05ee:
            java.lang.String r3 = "dur"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L_0x0600
            r3 = 2
            goto L_0x0601
        L_0x05f8:
            boolean r3 = r4.equals(r13)
            if (r3 == 0) goto L_0x0600
            r3 = 4
            goto L_0x0601
        L_0x0600:
            r3 = -1
        L_0x0601:
            if (r3 == 0) goto L_0x0680
            r4 = 1
            if (r3 == r4) goto L_0x0676
            r4 = 2
            if (r3 == r4) goto L_0x066a
            r4 = 3
            if (r3 == r4) goto L_0x063e
            r4 = 4
            if (r3 == r4) goto L_0x0635
            if (r3 == r2) goto L_0x0615
        L_0x0611:
            r4 = r20
            r3 = 0
            goto L_0x065d
        L_0x0615:
            java.lang.String r2 = "#"
            boolean r2 = r12.startsWith(r2)     // Catch:{ P1 -> 0x062d }
            if (r2 == 0) goto L_0x0611
            r4 = 1
            java.lang.String r2 = r12.substring(r4)     // Catch:{ P1 -> 0x062d }
            r39 = r2
        L_0x0624:
            r2 = r18
            r4 = r20
            r3 = 0
        L_0x0629:
            r23 = 1
            goto L_0x068a
        L_0x062d:
            r0 = move-exception
            r2 = r18
            r10 = r27
            r3 = 0
            goto L_0x0709
        L_0x0635:
            boolean r2 = r9.containsKey(r12)     // Catch:{ P1 -> 0x062d }
            if (r2 == 0) goto L_0x0611
            r38 = r12
            goto L_0x0624
        L_0x063e:
            java.lang.String r2 = r12.trim()     // Catch:{ P1 -> 0x0667 }
            boolean r3 = r2.isEmpty()     // Catch:{ P1 -> 0x0667 }
            if (r3 == 0) goto L_0x064e
            r3 = 0
            java.lang.String[] r2 = new java.lang.String[r3]     // Catch:{ P1 -> 0x0660 }
            r4 = r20
            goto L_0x0658
        L_0x064e:
            r3 = 0
            int r4 = com.google.android.gms.internal.ads.So.f11890a     // Catch:{ P1 -> 0x0660 }
            r4 = r20
            r12 = -1
            java.lang.String[] r2 = r2.split(r4, r12)     // Catch:{ P1 -> 0x0660 }
        L_0x0658:
            int r12 = r2.length     // Catch:{ P1 -> 0x0660 }
            if (r12 <= 0) goto L_0x065d
            r37 = r2
        L_0x065d:
            r2 = r18
            goto L_0x0629
        L_0x0660:
            r0 = move-exception
        L_0x0661:
            r2 = r18
        L_0x0663:
            r10 = r27
            goto L_0x0709
        L_0x0667:
            r0 = move-exception
            r3 = 0
            goto L_0x0661
        L_0x066a:
            r2 = r18
            r4 = r20
            r3 = 0
            long r33 = b(r12, r2)     // Catch:{ P1 -> 0x0674 }
            goto L_0x0629
        L_0x0674:
            r0 = move-exception
            goto L_0x0663
        L_0x0676:
            r2 = r18
            r4 = r20
            r3 = 0
            long r10 = b(r12, r2)     // Catch:{ P1 -> 0x0674 }
            goto L_0x0629
        L_0x0680:
            r2 = r18
            r4 = r20
            r3 = 0
            long r31 = b(r12, r2)     // Catch:{ P1 -> 0x0674 }
            goto L_0x0629
        L_0x068a:
            int r14 = r14 + 1
            r18 = r2
            r20 = r4
            goto L_0x05b0
        L_0x0692:
            r0 = move-exception
            r2 = r18
            r3 = 0
            goto L_0x0663
        L_0x0697:
            r2 = r18
            r3 = 0
            r40 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r30 == 0) goto L_0x06bd
            r4 = r30
            long r12 = r4.f15164d     // Catch:{ P1 -> 0x0674 }
            int r0 = (r12 > r40 ? 1 : (r12 == r40 ? 0 : -1))
            if (r0 == 0) goto L_0x06b7
            int r0 = (r31 > r40 ? 1 : (r31 == r40 ? 0 : -1))
            if (r0 == 0) goto L_0x06b0
            long r31 = r31 + r12
            goto L_0x06b2
        L_0x06b0:
            r31 = r40
        L_0x06b2:
            int r0 = (r10 > r40 ? 1 : (r10 == r40 ? 0 : -1))
            if (r0 == 0) goto L_0x06b9
            long r10 = r10 + r12
        L_0x06b7:
            r0 = r4
            goto L_0x06c0
        L_0x06b9:
            r0 = r4
            r10 = r40
            goto L_0x06c0
        L_0x06bd:
            r4 = r30
            r0 = 0
        L_0x06c0:
            int r12 = (r10 > r40 ? 1 : (r10 == r40 ? 0 : -1))
            if (r12 != 0) goto L_0x06ca
            int r10 = (r33 > r40 ? 1 : (r33 == r40 ? 0 : -1))
            if (r10 == 0) goto L_0x06cf
            long r10 = r31 + r33
        L_0x06ca:
            r34 = r10
            r32 = r31
            goto L_0x06dc
        L_0x06cf:
            if (r0 == 0) goto L_0x06d8
            long r10 = r0.f15165e     // Catch:{ P1 -> 0x0674 }
            int r12 = (r10 > r40 ? 1 : (r10 == r40 ? 0 : -1))
            if (r12 == 0) goto L_0x06d8
            goto L_0x06ca
        L_0x06d8:
            r32 = r31
            r34 = r40
        L_0x06dc:
            java.lang.String r31 = r7.getName()     // Catch:{ P1 -> 0x0674 }
            r40 = r0
            com.google.android.gms.internal.ads.m2 r0 = com.google.android.gms.internal.ads.C1406m2.b(r31, r32, r34, r36, r37, r38, r39, r40)     // Catch:{ P1 -> 0x0674 }
            r10 = r27
            r10.push(r0)     // Catch:{ P1 -> 0x0708 }
            if (r4 == 0) goto L_0x06fd
            java.util.ArrayList r11 = r4.f15172m     // Catch:{ P1 -> 0x0708 }
            if (r11 != 0) goto L_0x06f8
            java.util.ArrayList r11 = new java.util.ArrayList     // Catch:{ P1 -> 0x0708 }
            r11.<init>()     // Catch:{ P1 -> 0x0708 }
            r4.f15172m = r11     // Catch:{ P1 -> 0x0708 }
        L_0x06f8:
            java.util.ArrayList r4 = r4.f15172m     // Catch:{ P1 -> 0x0708 }
            r4.add(r0)     // Catch:{ P1 -> 0x0708 }
        L_0x06fd:
            r18 = r2
            r19 = r5
            r20 = r6
        L_0x0703:
            r2 = r45
        L_0x0705:
            r14 = 2
            goto L_0x0296
        L_0x0708:
            r0 = move-exception
        L_0x0709:
            java.lang.String r4 = "Suppressing parser error"
            com.google.android.gms.internal.ads.Ih.P(r1, r4, r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r18 = r2
            r19 = r5
            r20 = r6
            r2 = r45
            goto L_0x0293
        L_0x0718:
            r26 = r4
            r29 = r5
            r45 = r10
            r10 = r12
            r28 = r14
            r4 = r15
            r3 = r21
            r1 = 4
            if (r0 != r1) goto L_0x0744
            if (r4 == 0) goto L_0x0742
            java.lang.String r0 = r7.getText()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            com.google.android.gms.internal.ads.m2 r0 = com.google.android.gms.internal.ads.C1406m2.c(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            java.util.ArrayList r1 = r4.f15172m     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r1 != 0) goto L_0x073c
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r1.<init>()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r4.f15172m = r1     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
        L_0x073c:
            java.util.ArrayList r1 = r4.f15172m     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r1.add(r0)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            goto L_0x0703
        L_0x0742:
            r2 = 0
            throw r2     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
        L_0x0744:
            r4 = 3
            if (r0 != r4) goto L_0x0703
            java.lang.String r0 = r7.getName()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            boolean r0 = r0.equals(r13)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r0 == 0) goto L_0x0765
            M1.n r0 = new M1.n     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            java.lang.Object r1 = r10.peek()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            com.google.android.gms.internal.ads.m2 r1 = (com.google.android.gms.internal.ads.C1406m2) r1     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            if (r1 == 0) goto L_0x0763
            r2 = r45
            r0.<init>((com.google.android.gms.internal.ads.C1406m2) r1, (java.util.HashMap) r8, (java.util.HashMap) r9, (java.util.HashMap) r2)     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r16 = r0
            goto L_0x0767
        L_0x0763:
            r2 = 0
            throw r2     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
        L_0x0765:
            r2 = r45
        L_0x0767:
            r10.pop()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            goto L_0x0705
        L_0x076b:
            r26 = r4
            r29 = r5
            r28 = r14
            r3 = 0
            r14 = r2
            r2 = r10
            r10 = r12
            if (r0 != r14) goto L_0x077d
            r23 = 1
            int r17 = r17 + 1
            goto L_0x0298
        L_0x077d:
            r4 = 3
            r23 = 1
            r25 = -1
            if (r0 != r4) goto L_0x0786
            int r17 = r17 + -1
        L_0x0786:
            r7.next()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            int r0 = r7.getEventType()     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
            r6 = r46
            r12 = r10
            r3 = r23
            r4 = r26
            r5 = r29
            r11 = 0
            r10 = r2
            r2 = r14
            r14 = r28
            goto L_0x005d
        L_0x079d:
            if (r16 == 0) goto L_0x07a0
            return r16
        L_0x07a0:
            r2 = 0
            throw r2     // Catch:{ XmlPullParserException -> 0x0097, IOException -> 0x0094 }
        L_0x07a2:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Unexpected error when reading input."
            r1.<init>(r2, r0)
            throw r1
        L_0x07aa:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Unable to decode source"
            r1.<init>(r2, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1494o2.a(byte[], int, int):M1.n");
    }

    public final void i(byte[] bArr, int i6, int i7, S1 s12) {
        Ih.h(a(bArr, i6, i7), s12);
    }
}
