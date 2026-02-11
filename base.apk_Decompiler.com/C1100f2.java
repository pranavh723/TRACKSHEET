package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.ads.f2  reason: case insensitive filesystem */
public final class C1100f2 implements R1 {

    /* renamed from: x  reason: collision with root package name */
    public static final Pattern f14102x = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* renamed from: r  reason: collision with root package name */
    public final boolean f14103r;

    /* renamed from: s  reason: collision with root package name */
    public final C1056e2 f14104s;

    /* renamed from: t  reason: collision with root package name */
    public final C1128fn f14105t = new C1128fn();

    /* renamed from: u  reason: collision with root package name */
    public LinkedHashMap f14106u;

    /* renamed from: v  reason: collision with root package name */
    public float f14107v = -3.4028235E38f;

    /* renamed from: w  reason: collision with root package name */
    public float f14108w = -3.4028235E38f;

    public C1100f2(List list) {
        if (list == null || list.isEmpty()) {
            this.f14103r = false;
            this.f14104s = null;
            return;
        }
        this.f14103r = true;
        Charset charset = StandardCharsets.UTF_8;
        String str = new String((byte[]) list.get(0), charset);
        C7.V(str.startsWith("Format:"));
        C1056e2 b6 = C1056e2.b(str);
        b6.getClass();
        this.f14104s = b6;
        c(new C1128fn((byte[]) list.get(1)), charset);
    }

    public static int a(long j, ArrayList arrayList, ArrayList arrayList2) {
        int i6;
        ArrayList arrayList3;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size >= 0) {
                if (((Long) arrayList.get(size)).longValue() != j) {
                    if (((Long) arrayList.get(size)).longValue() < j) {
                        i6 = size + 1;
                        break;
                    }
                } else {
                    return size;
                }
            } else {
                i6 = 0;
                break;
            }
        }
        arrayList.add(i6, Long.valueOf(j));
        if (i6 == 0) {
            arrayList3 = new ArrayList();
        } else {
            arrayList3 = new ArrayList((Collection) arrayList2.get(i6 - 1));
        }
        arrayList2.add(i6, arrayList3);
        return i6;
    }

    public static long b(String str) {
        Matcher matcher = f14102x.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String group = matcher.group(1);
        int i6 = So.f11890a;
        return (Long.parseLong(group) * 3600000000L) + (Long.parseLong(matcher.group(2)) * 60000000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(4)) * 10000);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Can't wrap try/catch for region: R(2:106|107) */
    /* JADX WARNING: Code restructure failed: missing block: B:107:?, code lost:
        com.google.android.gms.internal.ads.Ih.M("SsaStyle", "Ignoring unknown alignment: ".concat(java.lang.String.valueOf(r0)));
        r9 = -1;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:106:0x0210 */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x022a A[Catch:{ RuntimeException -> 0x0221 }] */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x0237 A[Catch:{ RuntimeException -> 0x0221 }] */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x023d A[Catch:{ RuntimeException -> 0x0221 }] */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x024a A[Catch:{ RuntimeException -> 0x0221 }] */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0250 A[Catch:{ RuntimeException -> 0x0221 }] */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x0283 A[Catch:{ RuntimeException -> 0x0221 }] */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x0286 A[Catch:{ RuntimeException -> 0x0221 }] */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x0298 A[Catch:{ RuntimeException -> 0x0221 }] */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x029b A[Catch:{ RuntimeException -> 0x0221 }] */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x02ad A[Catch:{ RuntimeException -> 0x0221 }] */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x02b0 A[Catch:{ RuntimeException -> 0x0221 }] */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x02c2 A[Catch:{ RuntimeException -> 0x0221 }] */
    /* JADX WARNING: Removed duplicated region for block: B:153:0x02c5 A[Catch:{ RuntimeException -> 0x0221 }] */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x02cb A[Catch:{ RuntimeException -> 0x0221 }] */
    /* JADX WARNING: Removed duplicated region for block: B:172:0x030f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(com.google.android.gms.internal.ads.C1128fn r40, java.nio.charset.Charset r41) {
        /*
            r39 = this;
            r1 = r39
            r2 = r41
            r3 = 1
        L_0x0005:
            java.lang.String r0 = r40.H(r41)
            if (r0 == 0) goto L_0x0335
            java.lang.String r4 = "[Script Info]"
            boolean r4 = r4.equalsIgnoreCase(r0)
            java.lang.String r5 = "Unsupported charset: "
            r6 = -1
            r7 = 2
            r8 = 91
            r9 = 0
            if (r4 == 0) goto L_0x008f
        L_0x001a:
            java.lang.String r0 = r40.H(r41)
            if (r0 == 0) goto L_0x0005
            int r4 = r40.o()
            if (r4 == 0) goto L_0x0040
            com.google.android.gms.internal.ads.Pu r4 = com.google.android.gms.internal.ads.C1128fn.f14188f
            boolean r4 = r4.contains(r2)
            java.lang.String r10 = java.lang.String.valueOf(r2)
            java.lang.String r10 = r5.concat(r10)
            com.google.android.gms.internal.ads.C7.c0(r10, r4)
            int r4 = r40.n(r41)
            int r4 = r4 >> 16
            char r4 = (char) r4
            if (r4 == r8) goto L_0x0005
        L_0x0040:
            java.lang.String r4 = ":"
            java.lang.String[] r0 = r0.split(r4)
            int r4 = r0.length
            if (r4 != r7) goto L_0x001a
            r4 = r0[r9]
            java.lang.String r4 = r4.trim()
            java.lang.String r4 = com.google.android.gms.internal.ads.J7.l(r4)
            int r10 = r4.hashCode()
            switch(r10) {
                case 1879649548: goto L_0x0065;
                case 1879649549: goto L_0x005b;
                default: goto L_0x005a;
            }
        L_0x005a:
            goto L_0x006f
        L_0x005b:
            java.lang.String r10 = "playresy"
            boolean r4 = r4.equals(r10)
            if (r4 == 0) goto L_0x006f
            r4 = r3
            goto L_0x0070
        L_0x0065:
            java.lang.String r10 = "playresx"
            boolean r4 = r4.equals(r10)
            if (r4 == 0) goto L_0x006f
            r4 = r9
            goto L_0x0070
        L_0x006f:
            r4 = r6
        L_0x0070:
            if (r4 == 0) goto L_0x0082
            if (r4 == r3) goto L_0x0075
            goto L_0x001a
        L_0x0075:
            r0 = r0[r3]     // Catch:{ NumberFormatException -> 0x001a }
            java.lang.String r0 = r0.trim()     // Catch:{ NumberFormatException -> 0x001a }
            float r0 = java.lang.Float.parseFloat(r0)     // Catch:{ NumberFormatException -> 0x001a }
            r1.f14108w = r0     // Catch:{ NumberFormatException -> 0x001a }
            goto L_0x001a
        L_0x0082:
            r0 = r0[r3]     // Catch:{ NumberFormatException -> 0x001a }
            java.lang.String r0 = r0.trim()     // Catch:{ NumberFormatException -> 0x001a }
            float r0 = java.lang.Float.parseFloat(r0)     // Catch:{ NumberFormatException -> 0x001a }
            r1.f14107v = r0     // Catch:{ NumberFormatException -> 0x001a }
            goto L_0x001a
        L_0x008f:
            java.lang.String r4 = "[V4+ Styles]"
            boolean r4 = r4.equalsIgnoreCase(r0)
            java.lang.String r10 = "SsaParser"
            if (r4 == 0) goto L_0x031e
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            r12 = 0
        L_0x009f:
            java.lang.String r13 = r40.H(r41)
            if (r13 == 0) goto L_0x031a
            int r0 = r40.o()
            if (r0 == 0) goto L_0x00c5
            com.google.android.gms.internal.ads.Pu r0 = com.google.android.gms.internal.ads.C1128fn.f14188f
            boolean r0 = r0.contains(r2)
            java.lang.String r14 = java.lang.String.valueOf(r2)
            java.lang.String r14 = r5.concat(r14)
            com.google.android.gms.internal.ads.C7.c0(r14, r0)
            int r0 = r40.n(r41)
            int r0 = r0 >> 16
            char r0 = (char) r0
            if (r0 == r8) goto L_0x031a
        L_0x00c5:
            java.lang.String r0 = "Format:"
            boolean r0 = r13.startsWith(r0)
            r14 = 6
            java.lang.String r7 = ","
            if (r0 == 0) goto L_0x01a4
            r0 = 7
            java.lang.String r12 = r13.substring(r0)
            java.lang.String[] r7 = android.text.TextUtils.split(r12, r7)
            r13 = r6
            r18 = r13
            r19 = r18
            r20 = r19
            r21 = r20
            r22 = r21
            r23 = r22
            r24 = r23
            r25 = r24
            r26 = r25
            r12 = r9
        L_0x00ed:
            int r0 = r7.length
            if (r12 >= r0) goto L_0x0190
            r0 = r7[r12]
            java.lang.String r0 = r0.trim()
            java.lang.String r0 = com.google.android.gms.internal.ads.J7.l(r0)
            int r17 = r0.hashCode()
            switch(r17) {
                case -1178781136: goto L_0x0160;
                case -1026963764: goto L_0x0156;
                case -192095652: goto L_0x014b;
                case -70925746: goto L_0x0141;
                case 3029637: goto L_0x0137;
                case 3373707: goto L_0x012d;
                case 366554320: goto L_0x0123;
                case 767321349: goto L_0x0118;
                case 1767875043: goto L_0x010e;
                case 1988365454: goto L_0x0103;
                default: goto L_0x0101;
            }
        L_0x0101:
            goto L_0x016a
        L_0x0103:
            java.lang.String r8 = "outlinecolour"
            boolean r0 = r0.equals(r8)
            if (r0 == 0) goto L_0x016a
            r0 = 3
            goto L_0x016b
        L_0x010e:
            java.lang.String r8 = "alignment"
            boolean r0 = r0.equals(r8)
            if (r0 == 0) goto L_0x016a
            r0 = r3
            goto L_0x016b
        L_0x0118:
            java.lang.String r8 = "borderstyle"
            boolean r0 = r0.equals(r8)
            if (r0 == 0) goto L_0x016a
            r0 = 9
            goto L_0x016b
        L_0x0123:
            java.lang.String r8 = "fontsize"
            boolean r0 = r0.equals(r8)
            if (r0 == 0) goto L_0x016a
            r0 = 4
            goto L_0x016b
        L_0x012d:
            java.lang.String r8 = "name"
            boolean r0 = r0.equals(r8)
            if (r0 == 0) goto L_0x016a
            r0 = r9
            goto L_0x016b
        L_0x0137:
            java.lang.String r8 = "bold"
            boolean r0 = r0.equals(r8)
            if (r0 == 0) goto L_0x016a
            r0 = 5
            goto L_0x016b
        L_0x0141:
            java.lang.String r8 = "primarycolour"
            boolean r0 = r0.equals(r8)
            if (r0 == 0) goto L_0x016a
            r0 = 2
            goto L_0x016b
        L_0x014b:
            java.lang.String r8 = "strikeout"
            boolean r0 = r0.equals(r8)
            if (r0 == 0) goto L_0x016a
            r0 = 8
            goto L_0x016b
        L_0x0156:
            java.lang.String r8 = "underline"
            boolean r0 = r0.equals(r8)
            if (r0 == 0) goto L_0x016a
            r0 = 7
            goto L_0x016b
        L_0x0160:
            java.lang.String r8 = "italic"
            boolean r0 = r0.equals(r8)
            if (r0 == 0) goto L_0x016a
            r0 = r14
            goto L_0x016b
        L_0x016a:
            r0 = r6
        L_0x016b:
            switch(r0) {
                case 0: goto L_0x018a;
                case 1: goto L_0x0187;
                case 2: goto L_0x0184;
                case 3: goto L_0x0181;
                case 4: goto L_0x017e;
                case 5: goto L_0x017b;
                case 6: goto L_0x0178;
                case 7: goto L_0x0175;
                case 8: goto L_0x0172;
                case 9: goto L_0x016f;
                default: goto L_0x016e;
            }
        L_0x016e:
            goto L_0x018b
        L_0x016f:
            r26 = r12
            goto L_0x018b
        L_0x0172:
            r25 = r12
            goto L_0x018b
        L_0x0175:
            r24 = r12
            goto L_0x018b
        L_0x0178:
            r23 = r12
            goto L_0x018b
        L_0x017b:
            r22 = r12
            goto L_0x018b
        L_0x017e:
            r21 = r12
            goto L_0x018b
        L_0x0181:
            r20 = r12
            goto L_0x018b
        L_0x0184:
            r19 = r12
            goto L_0x018b
        L_0x0187:
            r18 = r12
            goto L_0x018b
        L_0x018a:
            r13 = r12
        L_0x018b:
            int r12 = r12 + r3
            r8 = 91
            goto L_0x00ed
        L_0x0190:
            if (r13 == r6) goto L_0x019e
            com.google.android.gms.internal.ads.g2 r16 = new com.google.android.gms.internal.ads.g2
            r27 = r0
            r17 = r13
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r12 = r16
            goto L_0x019f
        L_0x019e:
            r12 = 0
        L_0x019f:
            r7 = 2
            r8 = 91
            goto L_0x009f
        L_0x01a4:
            java.lang.String r0 = "Style:"
            boolean r8 = r13.startsWith(r0)
            if (r8 == 0) goto L_0x0314
            if (r12 != 0) goto L_0x01b9
            java.lang.String r0 = "Skipping 'Style:' line before 'Format:' line: "
            java.lang.String r0 = r0.concat(r13)
            com.google.android.gms.internal.ads.Ih.M(r10, r0)
            goto L_0x0314
        L_0x01b9:
            java.lang.String r8 = "Failed to parse font size: '"
            boolean r0 = r13.startsWith(r0)
            com.google.android.gms.internal.ads.C7.V(r0)
            java.lang.String r0 = r13.substring(r14)
            java.lang.String[] r7 = android.text.TextUtils.split(r0, r7)
            int r0 = r7.length
            java.lang.String r14 = "SsaStyle"
            int r9 = r12.f14247k
            java.lang.String r11 = "'"
            if (r0 == r9) goto L_0x01f1
            int r7 = com.google.android.gms.internal.ads.So.f11890a
            java.util.Locale r7 = java.util.Locale.US
            java.lang.String r7 = "Skipping malformed 'Style:' line (expected "
            java.lang.String r8 = " values, found "
            java.lang.String r15 = "): '"
            java.lang.StringBuilder r0 = n.C2477s.k(r7, r9, r8, r0, r15)
            r0.append(r13)
            r0.append(r11)
            java.lang.String r0 = r0.toString()
            com.google.android.gms.internal.ads.Ih.M(r14, r0)
        L_0x01ee:
            r0 = 0
            goto L_0x030d
        L_0x01f1:
            com.google.android.gms.internal.ads.i2 r28 = new com.google.android.gms.internal.ads.i2     // Catch:{ RuntimeException -> 0x0221 }
            int r0 = r12.f14238a     // Catch:{ RuntimeException -> 0x0221 }
            r0 = r7[r0]     // Catch:{ RuntimeException -> 0x0221 }
            java.lang.String r29 = r0.trim()     // Catch:{ RuntimeException -> 0x0221 }
            int r0 = r12.f14239b     // Catch:{ RuntimeException -> 0x0221 }
            if (r0 == r6) goto L_0x0224
            r0 = r7[r0]     // Catch:{ RuntimeException -> 0x0221 }
            java.lang.String r0 = r0.trim()     // Catch:{ RuntimeException -> 0x0221 }
            java.lang.String r9 = r0.trim()     // Catch:{ NumberFormatException -> 0x0210 }
            int r9 = java.lang.Integer.parseInt(r9)     // Catch:{ NumberFormatException -> 0x0210 }
            switch(r9) {
                case 1: goto L_0x021e;
                case 2: goto L_0x021e;
                case 3: goto L_0x021e;
                case 4: goto L_0x021e;
                case 5: goto L_0x021e;
                case 6: goto L_0x021e;
                case 7: goto L_0x021e;
                case 8: goto L_0x021e;
                case 9: goto L_0x021e;
                default: goto L_0x0210;
            }
        L_0x0210:
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ RuntimeException -> 0x0221 }
            java.lang.String r9 = "Ignoring unknown alignment: "
            java.lang.String r0 = r9.concat(r0)     // Catch:{ RuntimeException -> 0x0221 }
            com.google.android.gms.internal.ads.Ih.M(r14, r0)     // Catch:{ RuntimeException -> 0x0221 }
            r9 = r6
        L_0x021e:
            r30 = r9
            goto L_0x0226
        L_0x0221:
            r0 = move-exception
            goto L_0x02f7
        L_0x0224:
            r30 = r6
        L_0x0226:
            int r0 = r12.f14240c     // Catch:{ RuntimeException -> 0x0221 }
            if (r0 == r6) goto L_0x0237
            r0 = r7[r0]     // Catch:{ RuntimeException -> 0x0221 }
            java.lang.String r0 = r0.trim()     // Catch:{ RuntimeException -> 0x0221 }
            java.lang.Integer r0 = com.google.android.gms.internal.ads.C1232i2.a(r0)     // Catch:{ RuntimeException -> 0x0221 }
            r31 = r0
            goto L_0x0239
        L_0x0237:
            r31 = 0
        L_0x0239:
            int r0 = r12.f14241d     // Catch:{ RuntimeException -> 0x0221 }
            if (r0 == r6) goto L_0x024a
            r0 = r7[r0]     // Catch:{ RuntimeException -> 0x0221 }
            java.lang.String r0 = r0.trim()     // Catch:{ RuntimeException -> 0x0221 }
            java.lang.Integer r0 = com.google.android.gms.internal.ads.C1232i2.a(r0)     // Catch:{ RuntimeException -> 0x0221 }
            r32 = r0
            goto L_0x024c
        L_0x024a:
            r32 = 0
        L_0x024c:
            int r0 = r12.f14242e     // Catch:{ RuntimeException -> 0x0221 }
            if (r0 == r6) goto L_0x0270
            r0 = r7[r0]     // Catch:{ RuntimeException -> 0x0221 }
            java.lang.String r9 = r0.trim()     // Catch:{ RuntimeException -> 0x0221 }
            float r9 = java.lang.Float.parseFloat(r9)     // Catch:{ NumberFormatException -> 0x025d }
            r33 = r9
            goto L_0x0273
        L_0x025d:
            r0 = move-exception
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch:{ RuntimeException -> 0x0221 }
            r15.<init>(r8)     // Catch:{ RuntimeException -> 0x0221 }
            r15.append(r9)     // Catch:{ RuntimeException -> 0x0221 }
            r15.append(r11)     // Catch:{ RuntimeException -> 0x0221 }
            java.lang.String r8 = r15.toString()     // Catch:{ RuntimeException -> 0x0221 }
            com.google.android.gms.internal.ads.Ih.P(r14, r8, r0)     // Catch:{ RuntimeException -> 0x0221 }
        L_0x0270:
            r33 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
        L_0x0273:
            int r0 = r12.f14243f     // Catch:{ RuntimeException -> 0x0221 }
            if (r0 == r6) goto L_0x0286
            r0 = r7[r0]     // Catch:{ RuntimeException -> 0x0221 }
            java.lang.String r0 = r0.trim()     // Catch:{ RuntimeException -> 0x0221 }
            boolean r0 = com.google.android.gms.internal.ads.C1232i2.b(r0)     // Catch:{ RuntimeException -> 0x0221 }
            if (r0 == 0) goto L_0x0286
            r34 = r3
            goto L_0x0288
        L_0x0286:
            r34 = 0
        L_0x0288:
            int r0 = r12.f14244g     // Catch:{ RuntimeException -> 0x0221 }
            if (r0 == r6) goto L_0x029b
            r0 = r7[r0]     // Catch:{ RuntimeException -> 0x0221 }
            java.lang.String r0 = r0.trim()     // Catch:{ RuntimeException -> 0x0221 }
            boolean r0 = com.google.android.gms.internal.ads.C1232i2.b(r0)     // Catch:{ RuntimeException -> 0x0221 }
            if (r0 == 0) goto L_0x029b
            r35 = r3
            goto L_0x029d
        L_0x029b:
            r35 = 0
        L_0x029d:
            int r0 = r12.f14245h     // Catch:{ RuntimeException -> 0x0221 }
            if (r0 == r6) goto L_0x02b0
            r0 = r7[r0]     // Catch:{ RuntimeException -> 0x0221 }
            java.lang.String r0 = r0.trim()     // Catch:{ RuntimeException -> 0x0221 }
            boolean r0 = com.google.android.gms.internal.ads.C1232i2.b(r0)     // Catch:{ RuntimeException -> 0x0221 }
            if (r0 == 0) goto L_0x02b0
            r36 = r3
            goto L_0x02b2
        L_0x02b0:
            r36 = 0
        L_0x02b2:
            int r0 = r12.f14246i     // Catch:{ RuntimeException -> 0x0221 }
            if (r0 == r6) goto L_0x02c5
            r0 = r7[r0]     // Catch:{ RuntimeException -> 0x0221 }
            java.lang.String r0 = r0.trim()     // Catch:{ RuntimeException -> 0x0221 }
            boolean r0 = com.google.android.gms.internal.ads.C1232i2.b(r0)     // Catch:{ RuntimeException -> 0x0221 }
            if (r0 == 0) goto L_0x02c5
            r37 = r3
            goto L_0x02c7
        L_0x02c5:
            r37 = 0
        L_0x02c7:
            int r0 = r12.j     // Catch:{ RuntimeException -> 0x0221 }
            if (r0 == r6) goto L_0x02ef
            r0 = r7[r0]     // Catch:{ RuntimeException -> 0x0221 }
            java.lang.String r0 = r0.trim()     // Catch:{ RuntimeException -> 0x0221 }
            java.lang.String r7 = r0.trim()     // Catch:{ NumberFormatException -> 0x02e2 }
            int r7 = java.lang.Integer.parseInt(r7)     // Catch:{ NumberFormatException -> 0x02e2 }
            if (r7 == r3) goto L_0x02df
            r8 = 3
            if (r7 == r8) goto L_0x02df
            goto L_0x02e2
        L_0x02df:
            r38 = r7
            goto L_0x02f1
        L_0x02e2:
            java.lang.String r7 = "Ignoring unknown BorderStyle: "
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ RuntimeException -> 0x0221 }
            java.lang.String r0 = r7.concat(r0)     // Catch:{ RuntimeException -> 0x0221 }
            com.google.android.gms.internal.ads.Ih.M(r14, r0)     // Catch:{ RuntimeException -> 0x0221 }
        L_0x02ef:
            r38 = r6
        L_0x02f1:
            r28.<init>(r29, r30, r31, r32, r33, r34, r35, r36, r37, r38)     // Catch:{ RuntimeException -> 0x0221 }
            r0 = r28
            goto L_0x030d
        L_0x02f7:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Skipping malformed 'Style:' line: '"
            r7.<init>(r8)
            r7.append(r13)
            r7.append(r11)
            java.lang.String r7 = r7.toString()
            com.google.android.gms.internal.ads.Ih.P(r14, r7, r0)
            goto L_0x01ee
        L_0x030d:
            if (r0 == 0) goto L_0x0314
            java.lang.String r7 = r0.f14494a
            r4.put(r7, r0)
        L_0x0314:
            r7 = 2
            r8 = 91
            r9 = 0
            goto L_0x009f
        L_0x031a:
            r1.f14106u = r4
            goto L_0x0005
        L_0x031e:
            java.lang.String r4 = "[V4 Styles]"
            boolean r4 = r4.equalsIgnoreCase(r0)
            if (r4 == 0) goto L_0x032d
            java.lang.String r0 = "[V4 Styles] are not supported"
            com.google.android.gms.internal.ads.Ih.I(r10, r0)
            goto L_0x0005
        L_0x032d:
            java.lang.String r4 = "[Events]"
            boolean r0 = r4.equalsIgnoreCase(r0)
            if (r0 == 0) goto L_0x0005
        L_0x0335:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1100f2.c(com.google.android.gms.internal.ads.fn, java.nio.charset.Charset):void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x02b3, code lost:
        r6 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x02be, code lost:
        r10 = Integer.MIN_VALUE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x02c0, code lost:
        switch(r8) {
            case io.flutter.embedding.engine.renderer.FlutterRenderer.ViewportMetrics.unsetValue :int: goto L_0x02c6;
            case 0: goto L_0x02c3;
            case 1: goto L_0x02cc;
            case 2: goto L_0x02ca;
            case 3: goto L_0x02c8;
            case 4: goto L_0x02cc;
            case 5: goto L_0x02ca;
            case 6: goto L_0x02c8;
            case 7: goto L_0x02cc;
            case 8: goto L_0x02ca;
            case 9: goto L_0x02c8;
            default: goto L_0x02c3;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x02c3, code lost:
        androidx.fragment.app.C0564w.o(r8, "Unknown alignment: ", "SsaParser");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x02c6, code lost:
        r15 = Integer.MIN_VALUE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x02c8, code lost:
        r15 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x02ca, code lost:
        r15 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x02cc, code lost:
        r15 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x02cd, code lost:
        switch(r8) {
            case io.flutter.embedding.engine.renderer.FlutterRenderer.ViewportMetrics.unsetValue :int: goto L_0x02d3;
            case 0: goto L_0x02d0;
            case 1: goto L_0x02dc;
            case 2: goto L_0x02dc;
            case 3: goto L_0x02dc;
            case 4: goto L_0x02d8;
            case 5: goto L_0x02d8;
            case 6: goto L_0x02d8;
            case 7: goto L_0x02d6;
            case 8: goto L_0x02d6;
            case 9: goto L_0x02d6;
            default: goto L_0x02d0;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x02d0, code lost:
        androidx.fragment.app.C0564w.o(r8, "Unknown alignment: ", "SsaParser");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x02d3, code lost:
        r1 = r26;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x02d6, code lost:
        r10 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x02d8, code lost:
        r1 = r26;
        r10 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x02dc, code lost:
        r1 = r26;
        r10 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x02df, code lost:
        if (r1 == null) goto L_0x02f6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x02e3, code lost:
        if (r7 == r20) goto L_0x02f6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x02e7, code lost:
        if (r4 == r20) goto L_0x02f6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x02e9, code lost:
        r1 = r1.y / r7;
        r18 = r1.x / r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x02f1, code lost:
        r7 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x02f6, code lost:
        r1 = 0.05f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:159:0x0300, code lost:
        if (r15 == 0) goto L_0x030f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x0302, code lost:
        if (r15 == 1) goto L_0x030c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x0304, code lost:
        if (r15 == 2) goto L_0x0309;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x0306, code lost:
        r18 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:0x0309, code lost:
        r18 = 0.95f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x030c, code lost:
        r18 = 0.5f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x030f, code lost:
        r18 = 0.05f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:166:0x0311, code lost:
        if (r10 == 0) goto L_0x02f1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:167:0x0313, code lost:
        if (r10 == 1) goto L_0x031c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x0315, code lost:
        if (r10 == 2) goto L_0x031a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:169:0x0317, code lost:
        r1 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x031a, code lost:
        r1 = 0.95f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:171:0x031c, code lost:
        r1 = 0.5f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:172:0x031e, code lost:
        r10 = new com.google.android.gms.internal.ads.C1515og(r11, r6, (android.text.Layout.Alignment) null, (android.graphics.Bitmap) null, r1, r0, r10, r18, r15, r9, r21, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, 0.0f);
        r4 = a(r7, r3, r2);
        r0 = a(r13, r3, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:173:0x033f, code lost:
        if (r4 >= r0) goto L_0x0354;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:174:0x0341, code lost:
        ((java.util.List) r2.get(r4)).add(r10);
        r4 = r4 + 1;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:72:0x0171 */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x016f  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x017d A[Catch:{ RuntimeException -> 0x01ab }] */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x01a2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(byte[] r31, int r32, int r33, com.google.android.gms.internal.ads.S1 r34) {
        /*
            r30 = this;
            r0 = r30
            r1 = r32
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r4 = r1 + r33
            com.google.android.gms.internal.ads.fn r5 = r0.f14105t
            r6 = r31
            r5.h(r4, r6)
            r5.j(r1)
            java.nio.charset.Charset r1 = r5.c()
            if (r1 != 0) goto L_0x0022
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8
        L_0x0022:
            boolean r4 = r0.f14103r
            if (r4 != 0) goto L_0x0029
            r0.c(r5, r1)
        L_0x0029:
            if (r4 == 0) goto L_0x002e
            com.google.android.gms.internal.ads.e2 r4 = r0.f14104s
            goto L_0x002f
        L_0x002e:
            r4 = 0
        L_0x002f:
            java.lang.String r7 = r5.H(r1)
            r8 = -1
            r9 = 1
            if (r7 == 0) goto L_0x035c
            java.lang.String r11 = "Format:"
            boolean r11 = r7.startsWith(r11)
            if (r11 == 0) goto L_0x0044
            com.google.android.gms.internal.ads.e2 r4 = com.google.android.gms.internal.ads.C1056e2.b(r7)
            goto L_0x002f
        L_0x0044:
            java.lang.String r11 = "Dialogue:"
            boolean r12 = r7.startsWith(r11)
            if (r12 == 0) goto L_0x0059
            java.lang.String r12 = "SsaParser"
            if (r4 != 0) goto L_0x0061
            java.lang.String r8 = "Skipping dialogue line before complete format: "
            java.lang.String r7 = r8.concat(r7)
            com.google.android.gms.internal.ads.Ih.M(r12, r7)
        L_0x0059:
            r27 = r1
            r28 = r4
            r31 = 0
            goto L_0x0354
        L_0x0061:
            boolean r11 = r7.startsWith(r11)
            com.google.android.gms.internal.ads.C7.V(r11)
            r11 = 9
            java.lang.String r11 = r7.substring(r11)
            java.lang.String r13 = ","
            int r14 = r4.f13986e
            java.lang.String[] r11 = r11.split(r13, r14)
            int r13 = r11.length
            if (r13 == r14) goto L_0x0083
            java.lang.String r8 = "Skipping dialogue line with fewer columns than format: "
            java.lang.String r7 = r8.concat(r7)
            com.google.android.gms.internal.ads.Ih.M(r12, r7)
            goto L_0x0059
        L_0x0083:
            int r13 = r4.f13982a
            r13 = r11[r13]
            long r13 = b(r13)
            r15 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r17 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            r31 = 0
            java.lang.String r6 = "Skipping invalid timing: "
            if (r17 != 0) goto L_0x00a5
            java.lang.String r6 = r6.concat(r7)
            com.google.android.gms.internal.ads.Ih.M(r12, r6)
            r27 = r1
            r28 = r4
            goto L_0x0354
        L_0x00a5:
            r32 = r15
            int r15 = r4.f13983b
            r15 = r11[r15]
            r16 = r13
            long r13 = b(r15)
            int r15 = (r13 > r32 ? 1 : (r13 == r32 ? 0 : -1))
            if (r15 == 0) goto L_0x00b9
            int r15 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            if (r15 > 0) goto L_0x00bf
        L_0x00b9:
            r27 = r1
            r28 = r4
            goto L_0x034d
        L_0x00bf:
            java.util.LinkedHashMap r6 = r0.f14106u
            if (r6 == 0) goto L_0x00d4
            int r7 = r4.f13984c
            if (r7 == r8) goto L_0x00d4
            r7 = r11[r7]
            java.lang.String r7 = r7.trim()
            java.lang.Object r6 = r6.get(r7)
            com.google.android.gms.internal.ads.i2 r6 = (com.google.android.gms.internal.ads.C1232i2) r6
            goto L_0x00d6
        L_0x00d4:
            r6 = r31
        L_0x00d6:
            int r7 = r4.f13985d
            r7 = r11[r7]
            java.util.regex.Pattern r11 = com.google.android.gms.internal.ads.C1188h2.f14364a
            java.util.regex.Matcher r11 = r11.matcher(r7)
            r26 = r31
            r15 = r8
        L_0x00e3:
            boolean r18 = r11.find()
            if (r18 == 0) goto L_0x01b1
            java.lang.String r8 = r11.group(r9)
            r8.getClass()
            java.util.regex.Pattern r10 = com.google.android.gms.internal.ads.C1188h2.f14365b     // Catch:{ RuntimeException -> 0x012c }
            java.util.regex.Matcher r10 = r10.matcher(r8)     // Catch:{ RuntimeException -> 0x012c }
            java.util.regex.Pattern r9 = com.google.android.gms.internal.ads.C1188h2.f14366c     // Catch:{ RuntimeException -> 0x012c }
            java.util.regex.Matcher r9 = r9.matcher(r8)     // Catch:{ RuntimeException -> 0x012c }
            boolean r20 = r10.find()     // Catch:{ RuntimeException -> 0x012c }
            boolean r21 = r9.find()     // Catch:{ RuntimeException -> 0x012c }
            if (r20 == 0) goto L_0x013e
            if (r21 == 0) goto L_0x012f
            java.lang.String r9 = "SsaStyle.Overrides"
            r27 = r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ RuntimeException -> 0x0129 }
            r1.<init>()     // Catch:{ RuntimeException -> 0x0129 }
            r28 = r4
            java.lang.String r4 = "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='"
            r1.append(r4)     // Catch:{ RuntimeException -> 0x0171 }
            r1.append(r8)     // Catch:{ RuntimeException -> 0x0171 }
            java.lang.String r4 = "'"
            r1.append(r4)     // Catch:{ RuntimeException -> 0x0171 }
            java.lang.String r1 = r1.toString()     // Catch:{ RuntimeException -> 0x0171 }
            com.google.android.gms.internal.ads.Ih.I(r9, r1)     // Catch:{ RuntimeException -> 0x0171 }
        L_0x0127:
            r1 = 1
            goto L_0x0134
        L_0x0129:
            r28 = r4
            goto L_0x0171
        L_0x012c:
            r27 = r1
            goto L_0x0129
        L_0x012f:
            r27 = r1
            r28 = r4
            goto L_0x0127
        L_0x0134:
            java.lang.String r4 = r10.group(r1)     // Catch:{ RuntimeException -> 0x0171 }
            r9 = 2
            java.lang.String r9 = r10.group(r9)     // Catch:{ RuntimeException -> 0x0171 }
            goto L_0x014f
        L_0x013e:
            r27 = r1
            r28 = r4
            r1 = 1
            r4 = 2
            if (r21 == 0) goto L_0x016b
            java.lang.String r10 = r9.group(r1)     // Catch:{ RuntimeException -> 0x0171 }
            java.lang.String r9 = r9.group(r4)     // Catch:{ RuntimeException -> 0x0171 }
            r4 = r10
        L_0x014f:
            android.graphics.PointF r1 = new android.graphics.PointF     // Catch:{ RuntimeException -> 0x0171 }
            if (r4 == 0) goto L_0x016a
            java.lang.String r4 = r4.trim()     // Catch:{ RuntimeException -> 0x0171 }
            float r4 = java.lang.Float.parseFloat(r4)     // Catch:{ RuntimeException -> 0x0171 }
            if (r9 == 0) goto L_0x0169
            java.lang.String r9 = r9.trim()     // Catch:{ RuntimeException -> 0x0171 }
            float r9 = java.lang.Float.parseFloat(r9)     // Catch:{ RuntimeException -> 0x0171 }
            r1.<init>(r4, r9)     // Catch:{ RuntimeException -> 0x0171 }
            goto L_0x016d
        L_0x0169:
            throw r31     // Catch:{ RuntimeException -> 0x0171 }
        L_0x016a:
            throw r31     // Catch:{ RuntimeException -> 0x0171 }
        L_0x016b:
            r1 = r31
        L_0x016d:
            if (r1 == 0) goto L_0x0171
            r26 = r1
        L_0x0171:
            java.util.regex.Pattern r1 = com.google.android.gms.internal.ads.C1188h2.f14367d     // Catch:{ RuntimeException -> 0x01ab }
            java.util.regex.Matcher r1 = r1.matcher(r8)     // Catch:{ RuntimeException -> 0x01ab }
            boolean r4 = r1.find()     // Catch:{ RuntimeException -> 0x01ab }
            if (r4 == 0) goto L_0x019e
            r4 = 1
            java.lang.String r1 = r1.group(r4)     // Catch:{ RuntimeException -> 0x01ab }
            if (r1 == 0) goto L_0x019d
            java.lang.String r4 = r1.trim()     // Catch:{ NumberFormatException -> 0x018f }
            int r4 = java.lang.Integer.parseInt(r4)     // Catch:{ NumberFormatException -> 0x018f }
            switch(r4) {
                case 1: goto L_0x019b;
                case 2: goto L_0x019b;
                case 3: goto L_0x019b;
                case 4: goto L_0x019b;
                case 5: goto L_0x019b;
                case 6: goto L_0x019b;
                case 7: goto L_0x019b;
                case 8: goto L_0x019b;
                case 9: goto L_0x019b;
                default: goto L_0x018f;
            }
        L_0x018f:
            java.lang.String r4 = "SsaStyle"
            java.lang.String r8 = "Ignoring unknown alignment: "
            java.lang.String r1 = r8.concat(r1)     // Catch:{ RuntimeException -> 0x01ab }
            com.google.android.gms.internal.ads.Ih.M(r4, r1)     // Catch:{ RuntimeException -> 0x01ab }
            goto L_0x019e
        L_0x019b:
            r1 = -1
            goto L_0x01a0
        L_0x019d:
            throw r31     // Catch:{ RuntimeException -> 0x01ab }
        L_0x019e:
            r4 = -1
            goto L_0x019b
        L_0x01a0:
            if (r4 == r1) goto L_0x01ab
            r8 = r1
            r15 = r4
            r1 = r27
            r4 = r28
        L_0x01a8:
            r9 = 1
            goto L_0x00e3
        L_0x01ab:
            r1 = r27
            r4 = r28
            r8 = -1
            goto L_0x01a8
        L_0x01b1:
            r27 = r1
            r28 = r4
            com.google.android.gms.internal.ads.h2 r1 = new com.google.android.gms.internal.ads.h2
            java.util.regex.Pattern r1 = com.google.android.gms.internal.ads.C1188h2.f14364a
            java.util.regex.Matcher r1 = r1.matcher(r7)
            java.lang.String r4 = ""
            java.lang.String r1 = r1.replaceAll(r4)
            java.lang.String r4 = "\\N"
            java.lang.String r7 = "\n"
            java.lang.String r1 = r1.replace(r4, r7)
            java.lang.String r4 = "\\n"
            java.lang.String r1 = r1.replace(r4, r7)
            java.lang.String r4 = "\\h"
            java.lang.String r7 = " "
            java.lang.String r1 = r1.replace(r4, r7)
            float r4 = r0.f14107v
            float r7 = r0.f14108w
            android.text.SpannableString r11 = new android.text.SpannableString
            r11.<init>(r1)
            r22 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            r24 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r6 == 0) goto L_0x0298
            r8 = 33
            java.lang.Integer r9 = r6.f14496c
            if (r9 == 0) goto L_0x0204
            android.text.style.ForegroundColorSpan r10 = new android.text.style.ForegroundColorSpan
            int r9 = r9.intValue()
            r10.<init>(r9)
            int r9 = r11.length()
            r1 = 0
            r20 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            r11.setSpan(r10, r1, r9, r8)
            goto L_0x0207
        L_0x0204:
            r20 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
        L_0x0207:
            int r1 = r6.j
            r9 = 3
            if (r1 != r9) goto L_0x0221
            java.lang.Integer r1 = r6.f14497d
            if (r1 == 0) goto L_0x0221
            android.text.style.BackgroundColorSpan r10 = new android.text.style.BackgroundColorSpan
            int r1 = r1.intValue()
            r10.<init>(r1)
            int r1 = r11.length()
            r9 = 0
            r11.setSpan(r10, r9, r1, r8)
        L_0x0221:
            float r1 = r6.f14498e
            int r9 = (r1 > r20 ? 1 : (r1 == r20 ? 0 : -1))
            if (r9 == 0) goto L_0x022e
            int r9 = (r7 > r20 ? 1 : (r7 == r20 ? 0 : -1))
            if (r9 == 0) goto L_0x022e
            float r1 = r1 / r7
            r9 = 1
            goto L_0x0232
        L_0x022e:
            r1 = r22
            r9 = r24
        L_0x0232:
            boolean r10 = r6.f14499f
            boolean r8 = r6.f14500g
            if (r10 == 0) goto L_0x0260
            if (r8 == 0) goto L_0x024d
            android.text.style.StyleSpan r8 = new android.text.style.StyleSpan
            r10 = 3
            r8.<init>(r10)
            int r10 = r11.length()
            r32 = r1
            r0 = 0
            r1 = 33
            r11.setSpan(r8, r0, r10, r1)
            goto L_0x0274
        L_0x024d:
            r32 = r1
            r0 = 0
            r1 = 33
            android.text.style.StyleSpan r8 = new android.text.style.StyleSpan
            r10 = 1
            r8.<init>(r10)
            int r10 = r11.length()
            r11.setSpan(r8, r0, r10, r1)
            goto L_0x0274
        L_0x0260:
            r32 = r1
            r0 = 0
            r1 = 33
            if (r8 == 0) goto L_0x0274
            android.text.style.StyleSpan r8 = new android.text.style.StyleSpan
            r10 = 2
            r8.<init>(r10)
            int r10 = r11.length()
            r11.setSpan(r8, r0, r10, r1)
        L_0x0274:
            boolean r8 = r6.f14501h
            if (r8 == 0) goto L_0x0284
            android.text.style.UnderlineSpan r8 = new android.text.style.UnderlineSpan
            r8.<init>()
            int r10 = r11.length()
            r11.setSpan(r8, r0, r10, r1)
        L_0x0284:
            boolean r8 = r6.f14502i
            if (r8 == 0) goto L_0x0294
            android.text.style.StrikethroughSpan r8 = new android.text.style.StrikethroughSpan
            r8.<init>()
            int r10 = r11.length()
            r11.setSpan(r8, r0, r10, r1)
        L_0x0294:
            r21 = r32
        L_0x0296:
            r1 = -1
            goto L_0x02a1
        L_0x0298:
            r0 = 0
            r20 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            r21 = r22
            r9 = r24
            goto L_0x0296
        L_0x02a1:
            if (r15 == r1) goto L_0x02a5
            r8 = r15
            goto L_0x02ab
        L_0x02a5:
            if (r6 == 0) goto L_0x02aa
            int r8 = r6.f14495b
            goto L_0x02ab
        L_0x02aa:
            r8 = -1
        L_0x02ab:
            java.lang.String r1 = "Unknown alignment: "
            switch(r8) {
                case -1: goto L_0x02b3;
                case 0: goto L_0x02b0;
                case 1: goto L_0x02bc;
                case 2: goto L_0x02b9;
                case 3: goto L_0x02b6;
                case 4: goto L_0x02bc;
                case 5: goto L_0x02b9;
                case 6: goto L_0x02b6;
                case 7: goto L_0x02bc;
                case 8: goto L_0x02b9;
                case 9: goto L_0x02b6;
                default: goto L_0x02b0;
            }
        L_0x02b0:
            androidx.fragment.app.C0564w.o(r8, r1, r12)
        L_0x02b3:
            r6 = r31
            goto L_0x02be
        L_0x02b6:
            android.text.Layout$Alignment r6 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            goto L_0x02be
        L_0x02b9:
            android.text.Layout$Alignment r6 = android.text.Layout.Alignment.ALIGN_CENTER
            goto L_0x02be
        L_0x02bc:
            android.text.Layout$Alignment r6 = android.text.Layout.Alignment.ALIGN_NORMAL
        L_0x02be:
            r10 = -2147483648(0xffffffff80000000, float:-0.0)
            switch(r8) {
                case -1: goto L_0x02c6;
                case 0: goto L_0x02c3;
                case 1: goto L_0x02cc;
                case 2: goto L_0x02ca;
                case 3: goto L_0x02c8;
                case 4: goto L_0x02cc;
                case 5: goto L_0x02ca;
                case 6: goto L_0x02c8;
                case 7: goto L_0x02cc;
                case 8: goto L_0x02ca;
                case 9: goto L_0x02c8;
                default: goto L_0x02c3;
            }
        L_0x02c3:
            androidx.fragment.app.C0564w.o(r8, r1, r12)
        L_0x02c6:
            r15 = r10
            goto L_0x02cd
        L_0x02c8:
            r15 = 2
            goto L_0x02cd
        L_0x02ca:
            r15 = 1
            goto L_0x02cd
        L_0x02cc:
            r15 = r0
        L_0x02cd:
            switch(r8) {
                case -1: goto L_0x02d3;
                case 0: goto L_0x02d0;
                case 1: goto L_0x02dc;
                case 2: goto L_0x02dc;
                case 3: goto L_0x02dc;
                case 4: goto L_0x02d8;
                case 5: goto L_0x02d8;
                case 6: goto L_0x02d8;
                case 7: goto L_0x02d6;
                case 8: goto L_0x02d6;
                case 9: goto L_0x02d6;
                default: goto L_0x02d0;
            }
        L_0x02d0:
            androidx.fragment.app.C0564w.o(r8, r1, r12)
        L_0x02d3:
            r1 = r26
            goto L_0x02df
        L_0x02d6:
            r10 = r0
            goto L_0x02d3
        L_0x02d8:
            r1 = r26
            r10 = 1
            goto L_0x02df
        L_0x02dc:
            r1 = r26
            r10 = 2
        L_0x02df:
            if (r1 == 0) goto L_0x02f6
            int r8 = (r7 > r20 ? 1 : (r7 == r20 ? 0 : -1))
            if (r8 == 0) goto L_0x02f6
            int r8 = (r4 > r20 ? 1 : (r4 == r20 ? 0 : -1))
            if (r8 == 0) goto L_0x02f6
            float r8 = r1.x
            float r8 = r8 / r4
            float r1 = r1.y
            float r1 = r1 / r7
            r18 = r8
        L_0x02f1:
            r7 = r16
            r17 = r10
            goto L_0x031e
        L_0x02f6:
            r1 = 1028443341(0x3d4ccccd, float:0.05)
            r4 = 1056964608(0x3f000000, float:0.5)
            r7 = 1064514355(0x3f733333, float:0.95)
            r8 = 1
            r12 = 2
            if (r15 == 0) goto L_0x030f
            if (r15 == r8) goto L_0x030c
            if (r15 == r12) goto L_0x0309
            r18 = r20
            goto L_0x0311
        L_0x0309:
            r18 = r7
            goto L_0x0311
        L_0x030c:
            r18 = r4
            goto L_0x0311
        L_0x030f:
            r18 = r1
        L_0x0311:
            if (r10 == 0) goto L_0x02f1
            if (r10 == r8) goto L_0x031c
            if (r10 == r12) goto L_0x031a
            r1 = r20
            goto L_0x02f1
        L_0x031a:
            r1 = r7
            goto L_0x02f1
        L_0x031c:
            r1 = r4
            goto L_0x02f1
        L_0x031e:
            com.google.android.gms.internal.ads.og r10 = new com.google.android.gms.internal.ads.og
            r19 = r13
            r13 = 0
            r25 = 0
            r14 = r13
            r23 = r22
            r16 = r0
            r12 = r6
            r29 = r15
            r15 = r1
            r0 = r19
            r20 = r9
            r19 = r29
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            int r4 = a(r7, r3, r2)
            int r0 = a(r0, r3, r2)
        L_0x033f:
            if (r4 >= r0) goto L_0x0354
            java.lang.Object r1 = r2.get(r4)
            java.util.List r1 = (java.util.List) r1
            r1.add(r10)
            int r4 = r4 + 1
            goto L_0x033f
        L_0x034d:
            java.lang.String r0 = r6.concat(r7)
            com.google.android.gms.internal.ads.Ih.M(r12, r0)
        L_0x0354:
            r0 = r30
            r1 = r27
            r4 = r28
            goto L_0x002f
        L_0x035c:
            r0 = 0
            r10 = r0
        L_0x035e:
            int r1 = r2.size()
            if (r10 >= r1) goto L_0x03b7
            java.lang.Object r1 = r2.get(r10)
            r5 = r1
            java.util.List r5 = (java.util.List) r5
            boolean r1 = r5.isEmpty()
            if (r1 == 0) goto L_0x037a
            if (r10 == 0) goto L_0x0379
            r1 = r34
            r11 = -1
        L_0x0376:
            r19 = 1
            goto L_0x03ae
        L_0x0379:
            r10 = r0
        L_0x037a:
            int r1 = r2.size()
            r11 = -1
            int r1 = r1 + r11
            if (r10 == r1) goto L_0x03b1
            java.lang.Object r1 = r3.get(r10)
            java.lang.Long r1 = (java.lang.Long) r1
            long r6 = r1.longValue()
            int r1 = r10 + 1
            java.lang.Object r1 = r3.get(r1)
            java.lang.Long r1 = (java.lang.Long) r1
            long r8 = r1.longValue()
            java.lang.Object r1 = r3.get(r10)
            java.lang.Long r1 = (java.lang.Long) r1
            long r12 = r1.longValue()
            long r8 = r8 - r12
            com.google.android.gms.internal.ads.N1 r4 = new com.google.android.gms.internal.ads.N1
            r4.<init>(r5, r6, r8)
            r1 = r34
            r1.k(r4)
            goto L_0x0376
        L_0x03ae:
            int r10 = r10 + 1
            goto L_0x035e
        L_0x03b1:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L_0x03b7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1100f2.i(byte[], int, int, com.google.android.gms.internal.ads.S1):void");
    }
}
