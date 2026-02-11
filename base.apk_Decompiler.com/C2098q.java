package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.measurement.q  reason: case insensitive filesystem */
public final class C2098q implements Iterable, C2083n {

    /* renamed from: r  reason: collision with root package name */
    public final String f18517r;

    public C2098q(String str) {
        if (str != null) {
            this.f18517r = str;
            return;
        }
        throw new IllegalArgumentException("StringValue cannot be null.");
    }

    public final Boolean b() {
        return Boolean.valueOf(!this.f18517r.isEmpty());
    }

    public final Iterator c() {
        return new C2093p(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2098q)) {
            return false;
        }
        return this.f18517r.equals(((C2098q) obj).f18517r);
    }

    public final Double h() {
        String str = this.f18517r;
        if (str.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(str);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    public final int hashCode() {
        return this.f18517r.hashCode();
    }

    public final Iterator iterator() {
        return new C2093p(1, this);
    }

    public final String j() {
        return this.f18517r;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x018c, code lost:
        return new com.google.android.gms.internal.measurement.C2098q(r1.trim());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x018d, code lost:
        x3.u0.F("toUpperCase", 0, r27);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x019e, code lost:
        return new com.google.android.gms.internal.measurement.C2098q(r1.toUpperCase(java.util.Locale.ENGLISH));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x019f, code lost:
        x3.u0.F("toString", 0, r27);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x01a5, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x01a6, code lost:
        x3.u0.F("toLowerCase", 0, r27);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x01b7, code lost:
        return new com.google.android.gms.internal.measurement.C2098q(r1.toLowerCase(java.util.Locale.ENGLISH));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x01b8, code lost:
        x3.u0.F("toLocaleLowerCase", 0, r27);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x01c7, code lost:
        return new com.google.android.gms.internal.measurement.C2098q(r1.toLowerCase());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x01c8, code lost:
        x3.u0.F("toLocaleUpperCase", 0, r27);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x01d7, code lost:
        return new com.google.android.gms.internal.measurement.C2098q(r1.toUpperCase());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x01d8, code lost:
        r9 = r27;
        x3.u0.H("substring", 2, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x01e3, code lost:
        if (r9.isEmpty() != false) goto L_0x0203;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x01e5, code lost:
        r4 = r26;
        r2 = (int) x3.u0.M(((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r9.get(0)).h().doubleValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x0203, code lost:
        r4 = r26;
        r2 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x020b, code lost:
        if (r9.size() <= 1) goto L_0x022a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x020d, code lost:
        r3 = (int) x3.u0.M(((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r9.get(1)).h().doubleValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x022a, code lost:
        r3 = r1.length();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x022f, code lost:
        r2 = java.lang.Math.min(java.lang.Math.max(r2, 0), r1.length());
        r3 = java.lang.Math.min(java.lang.Math.max(r3, 0), r1.length());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x0258, code lost:
        return new com.google.android.gms.internal.measurement.C2098q(r1.substring(java.lang.Math.min(r2, r3), java.lang.Math.max(r2, r3)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x0259, code lost:
        r4 = r26;
        r9 = r27;
        x3.u0.H("split", 2, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x0265, code lost:
        if (r1.length() != 0) goto L_0x0277;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x0276, code lost:
        return new com.google.android.gms.internal.measurement.C2033d(java.util.Arrays.asList(new com.google.android.gms.internal.measurement.C2083n[]{r0}));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x0277, code lost:
        r2 = new java.util.ArrayList();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x0281, code lost:
        if (r9.isEmpty() == false) goto L_0x0288;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x0283, code lost:
        r2.add(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x0288, code lost:
        r3 = ((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r9.get(0)).j();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x029f, code lost:
        if (r9.size() <= 1) goto L_0x02c3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x02a1, code lost:
        r4 = ((long) x3.u0.L(((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r9.get(1)).h().doubleValue())) & io.flutter.embedding.android.KeyboardMap.kValueMask;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x02c3, code lost:
        r4 = 2147483647L;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x02ca, code lost:
        if (r4 != 0) goto L_0x02d2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x02d1, code lost:
        return new com.google.android.gms.internal.measurement.C2033d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x02d2, code lost:
        r1 = r1.split(java.util.regex.Pattern.quote(r3), ((int) r4) + 1);
        r6 = r1.length;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x02e4, code lost:
        if (r3.isEmpty() == false) goto L_0x02fc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x02e6, code lost:
        if (r6 <= 0) goto L_0x02fc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x02e8, code lost:
        r7 = r1[0].isEmpty();
        r3 = r6 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x02f8, code lost:
        if (r1[r3].isEmpty() != false) goto L_0x02fe;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x02fa, code lost:
        r3 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x02fc, code lost:
        r3 = r6;
        r7 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x0301, code lost:
        if (((long) r6) <= r4) goto L_0x0305;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x0303, code lost:
        r3 = r3 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x0305, code lost:
        if (r7 >= r3) goto L_0x0316;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x0307, code lost:
        r2.add(new com.google.android.gms.internal.measurement.C2098q(r1[r7]));
        r7 = r7 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x031b, code lost:
        return new com.google.android.gms.internal.measurement.C2033d(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x031c, code lost:
        r4 = r26;
        r9 = r27;
        x3.u0.H("slice", 2, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x0328, code lost:
        if (r9.isEmpty() != false) goto L_0x0342;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x032a, code lost:
        r2 = ((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r9.get(0)).h().doubleValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x0342, code lost:
        r2 = 0.0d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x0344, code lost:
        r2 = x3.u0.M(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x034a, code lost:
        if (r2 >= 0.0d) goto L_0x0359;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x034c, code lost:
        r5 = java.lang.Math.max(((double) r1.length()) + r2, 0.0d);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x0359, code lost:
        r5 = java.lang.Math.min(r2, (double) r1.length());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x0367, code lost:
        if (r9.size() <= 1) goto L_0x0380;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x0369, code lost:
        r2 = ((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r9.get(1)).h().doubleValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x0380, code lost:
        r2 = (double) r1.length();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:0x0385, code lost:
        r2 = x3.u0.M(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x038d, code lost:
        if (r2 >= 0.0d) goto L_0x039a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x038f, code lost:
        r2 = java.lang.Math.max(((double) r1.length()) + r2, 0.0d);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:166:0x039a, code lost:
        r2 = java.lang.Math.min(r2, (double) r1.length());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:167:0x03a3, code lost:
        r4 = (int) r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x03b5, code lost:
        return new com.google.android.gms.internal.measurement.C2098q(r1.substring(r4, java.lang.Math.max(0, ((int) r2) - r4) + r4));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:169:0x03b6, code lost:
        r4 = r26;
        r9 = r27;
        x3.u0.H("search", 1, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x03c3, code lost:
        if (r9.isEmpty() != false) goto L_0x03d7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:171:0x03c5, code lost:
        r20 = ((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r9.get(0)).j();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:172:0x03d7, code lost:
        r1 = java.util.regex.Pattern.compile(r20).matcher(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:173:0x03e3, code lost:
        if (r1.find() == false) goto L_0x03f4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:175:0x03f3, code lost:
        return new com.google.android.gms.internal.measurement.C2048g(java.lang.Double.valueOf((double) r1.start()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:177:0x03ff, code lost:
        return new com.google.android.gms.internal.measurement.C2048g(java.lang.Double.valueOf(-1.0d));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:178:0x0400, code lost:
        r4 = r26;
        r9 = r27;
        x3.u0.H("replace", 2, r9);
        r2 = com.google.android.gms.internal.measurement.C2083n.f18489f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:179:0x040e, code lost:
        if (r9.isEmpty() != false) goto L_0x0438;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:180:0x0410, code lost:
        r20 = ((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r9.get(0)).j();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:181:0x0428, code lost:
        if (r9.size() <= 1) goto L_0x0438;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:182:0x042a, code lost:
        r2 = ((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r9.get(1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:183:0x0438, code lost:
        r3 = r20;
        r5 = r1.indexOf(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:184:0x043e, code lost:
        if (r5 < 0) goto L_0x0639;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:186:0x0442, code lost:
        if ((r2 instanceof com.google.android.gms.internal.measurement.C2053h) == false) goto L_0x046c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:187:0x0444, code lost:
        r8 = 0;
        r2 = ((com.google.android.gms.internal.measurement.C2053h) r2).a(r4, java.util.Arrays.asList(new com.google.android.gms.internal.measurement.C2083n[]{new com.google.android.gms.internal.measurement.C2098q(r3), new com.google.android.gms.internal.measurement.C2048g(java.lang.Double.valueOf((double) r5)), r0}));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:188:0x046c, code lost:
        r8 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:189:0x046d, code lost:
        r6 = r1.substring(r8, r5);
        r2 = r2.j();
        r1 = r1.substring(r3.length() + r5);
        r8 = new java.lang.StringBuilder((java.lang.String.valueOf(r6).length() + java.lang.String.valueOf(r2).length()) + java.lang.String.valueOf(r1).length());
        r8.append(r6);
        r8.append(r2);
        r8.append(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:190:0x04af, code lost:
        return new com.google.android.gms.internal.measurement.C2098q(r8.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:191:0x04b0, code lost:
        r4 = r26;
        r9 = r27;
        x3.u0.H("match", 1, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:192:0x04bc, code lost:
        if (r9.size() > 0) goto L_0x04c1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:193:0x04be, code lost:
        r2 = "";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:194:0x04c1, code lost:
        r2 = ((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r9.get(0)).j();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:195:0x04d4, code lost:
        r1 = java.util.regex.Pattern.compile(r2).matcher(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:196:0x04e0, code lost:
        if (r1.find() == false) goto L_0x04fb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:198:0x04fa, code lost:
        return new com.google.android.gms.internal.measurement.C2033d(java.util.Arrays.asList(new com.google.android.gms.internal.measurement.C2083n[]{new com.google.android.gms.internal.measurement.C2098q(r1.group())}));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:200:0x04fd, code lost:
        return com.google.android.gms.internal.measurement.C2083n.f18490g;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:201:0x04fe, code lost:
        r4 = r26;
        r9 = r27;
        x3.u0.H("lastIndexOf", 2, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:202:0x050b, code lost:
        if (r9.size() > 0) goto L_0x0510;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:203:0x050d, code lost:
        r2 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:204:0x0510, code lost:
        r20 = ((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r9.get(0)).j();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:206:0x0528, code lost:
        if (r9.size() >= 2) goto L_0x052d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:207:0x052a, code lost:
        r3 = Double.NaN;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:208:0x052d, code lost:
        r3 = ((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r9.get(1)).h().doubleValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:210:0x0548, code lost:
        if (java.lang.Double.isNaN(r3) == false) goto L_0x054d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:211:0x054a, code lost:
        r3 = Double.POSITIVE_INFINITY;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:212:0x054d, code lost:
        r3 = x3.u0.M(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:214:0x0560, code lost:
        return new com.google.android.gms.internal.measurement.C2048g(java.lang.Double.valueOf((double) r1.lastIndexOf(r2, (int) r3)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:215:0x0561, code lost:
        r4 = r26;
        r9 = r27;
        x3.u0.H(r21, 2, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:216:0x0571, code lost:
        if (r9.size() > 0) goto L_0x0576;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:217:0x0573, code lost:
        r2 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:218:0x0576, code lost:
        r20 = ((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r9.get(0)).j();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:220:0x058f, code lost:
        if (r9.size() >= 2) goto L_0x0593;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:221:0x0591, code lost:
        r3 = 0.0d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:222:0x0593, code lost:
        r3 = ((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r9.get(1)).h().doubleValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:224:0x05bd, code lost:
        return new com.google.android.gms.internal.measurement.C2048g(java.lang.Double.valueOf((double) r1.indexOf(r2, (int) x3.u0.M(r3))));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:225:0x05be, code lost:
        r4 = r26;
        r9 = r27;
        x3.u0.F(r12, 1, r9);
        r2 = ((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r9.get(0));
        r3 = "length".equals(r2.j());
        r4 = com.google.android.gms.internal.measurement.C2083n.f18493k;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:226:0x05e1, code lost:
        if (r3 == false) goto L_0x05e4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:227:0x05e3, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:228:0x05e4, code lost:
        r2 = r2.h().doubleValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:229:0x05f2, code lost:
        if (r2 != java.lang.Math.floor(r2)) goto L_0x05fe;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:230:0x05f4, code lost:
        r2 = (int) r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:231:0x05f5, code lost:
        if (r2 < 0) goto L_0x05fe;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:233:0x05fb, code lost:
        if (r2 >= r1.length()) goto L_0x05fe;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:234:0x05fd, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:236:0x0600, code lost:
        return com.google.android.gms.internal.measurement.C2083n.f18494l;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:237:0x0601, code lost:
        r4 = r26;
        r9 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:238:0x0609, code lost:
        if (r9.isEmpty() != false) goto L_0x0639;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:239:0x060b, code lost:
        r2 = new java.lang.StringBuilder(r1);
        r7 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:241:0x0615, code lost:
        if (r7 >= r9.size()) goto L_0x062f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:242:0x0617, code lost:
        r2.append(((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r9.get(r7)).j());
        r7 = r7 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:244:0x0638, code lost:
        return new com.google.android.gms.internal.measurement.C2098q(r2.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:245:0x0639, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:246:0x063a, code lost:
        r4 = r26;
        r3 = r27;
        x3.u0.H(r9, 1, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:247:0x0646, code lost:
        if (r3.isEmpty() != false) goto L_0x0665;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:248:0x0648, code lost:
        r7 = (int) x3.u0.M(((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r3.get(0)).h().doubleValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:249:0x0665, code lost:
        r7 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:250:0x0667, code lost:
        if (r7 < 0) goto L_0x067e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:252:0x066d, code lost:
        if (r7 < r1.length()) goto L_0x0670;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:254:0x067d, code lost:
        return new com.google.android.gms.internal.measurement.C2098q(java.lang.String.valueOf(r1.charAt(r7)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:256:0x0680, code lost:
        return com.google.android.gms.internal.measurement.C2083n.f18495m;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00ae, code lost:
        r12 = r20;
        r9 = r21;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00c8, code lost:
        r12 = r20;
        r9 = r21;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x013d, code lost:
        r12 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x014a, code lost:
        r12 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x0164, code lost:
        r1 = 65535;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x0166, code lost:
        r20 = "undefined";
        r21 = "indexOf";
        r25 = r1;
        r0 = r24;
        r1 = r0.f18517r;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x0172, code lost:
        switch(r25) {
            case 0: goto L_0x063a;
            case 1: goto L_0x0601;
            case 2: goto L_0x05be;
            case 3: goto L_0x0561;
            case 4: goto L_0x04fe;
            case 5: goto L_0x04b0;
            case 6: goto L_0x0400;
            case 7: goto L_0x03b6;
            case 8: goto L_0x031c;
            case 9: goto L_0x0259;
            case 10: goto L_0x01d8;
            case 11: goto L_0x01c8;
            case 12: goto L_0x01b8;
            case 13: goto L_0x01a6;
            case 14: goto L_0x019f;
            case 15: goto L_0x018d;
            case 16: goto L_0x017d;
            default: goto L_0x0175;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x017c, code lost:
        throw new java.lang.IllegalArgumentException("Command not supported");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x017d, code lost:
        x3.u0.F("toUpperCase", 0, r27);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.measurement.C2083n n(java.lang.String r25, com.google.android.gms.internal.measurement.D0 r26, java.util.ArrayList r27) {
        /*
            r24 = this;
            r1 = r25
            java.lang.String r9 = "charAt"
            boolean r10 = r9.equals(r1)
            java.lang.String r11 = "trim"
            java.lang.String r12 = "concat"
            java.lang.String r13 = "toLocaleUpperCase"
            java.lang.String r14 = "toString"
            java.lang.String r15 = "toLocaleLowerCase"
            r16 = -1
            java.lang.String r6 = "toLowerCase"
            java.lang.String r4 = "substring"
            java.lang.String r8 = "split"
            java.lang.String r5 = "slice"
            java.lang.String r7 = "search"
            r20 = r10
            java.lang.String r10 = "replace"
            java.lang.String r2 = "match"
            java.lang.String r3 = "lastIndexOf"
            java.lang.String r0 = "indexOf"
            r21 = r9
            java.lang.String r9 = "hasOwnProperty"
            r22 = r11
            java.lang.String r11 = "toUpperCase"
            if (r20 != 0) goto L_0x00a3
            boolean r20 = r12.equals(r1)
            if (r20 != 0) goto L_0x00a3
            boolean r20 = r9.equals(r1)
            if (r20 != 0) goto L_0x00a3
            boolean r20 = r0.equals(r1)
            if (r20 != 0) goto L_0x00a3
            boolean r20 = r3.equals(r1)
            if (r20 != 0) goto L_0x00a3
            boolean r20 = r2.equals(r1)
            if (r20 != 0) goto L_0x00a3
            boolean r20 = r10.equals(r1)
            if (r20 != 0) goto L_0x00a3
            boolean r20 = r7.equals(r1)
            if (r20 != 0) goto L_0x00a3
            boolean r20 = r5.equals(r1)
            if (r20 != 0) goto L_0x00a3
            boolean r20 = r8.equals(r1)
            if (r20 != 0) goto L_0x00a3
            boolean r20 = r4.equals(r1)
            if (r20 != 0) goto L_0x00a3
            boolean r20 = r6.equals(r1)
            if (r20 != 0) goto L_0x00a3
            boolean r20 = r15.equals(r1)
            if (r20 != 0) goto L_0x00a3
            boolean r20 = r14.equals(r1)
            if (r20 != 0) goto L_0x00a3
            boolean r20 = r11.equals(r1)
            if (r20 != 0) goto L_0x00a3
            boolean r20 = r13.equals(r1)
            if (r20 != 0) goto L_0x00a3
            r20 = r9
            r9 = r22
            boolean r22 = r9.equals(r1)
            if (r22 == 0) goto L_0x0097
            goto L_0x00a7
        L_0x0097:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = " is not a String function"
            java.lang.String r1 = r1.concat(r2)
            r0.<init>(r1)
            throw r0
        L_0x00a3:
            r20 = r9
            r9 = r22
        L_0x00a7:
            int r22 = r1.hashCode()
            switch(r22) {
                case -1789698943: goto L_0x0158;
                case -1776922004: goto L_0x014d;
                case -1464939364: goto L_0x0140;
                case -1361633751: goto L_0x0131;
                case -1354795244: goto L_0x0125;
                case -1137582698: goto L_0x011c;
                case -906336856: goto L_0x0114;
                case -726908483: goto L_0x010b;
                case -467511597: goto L_0x0103;
                case -399551817: goto L_0x00fa;
                case 3568674: goto L_0x00f1;
                case 103668165: goto L_0x00e9;
                case 109526418: goto L_0x00e0;
                case 109648666: goto L_0x00d7;
                case 530542161: goto L_0x00ce;
                case 1094496948: goto L_0x00c1;
                case 1943291465: goto L_0x00b4;
                default: goto L_0x00ae;
            }
        L_0x00ae:
            r12 = r20
            r9 = r21
            goto L_0x0164
        L_0x00b4:
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x00ae
            r12 = r20
            r9 = r21
            r1 = 3
            goto L_0x0166
        L_0x00c1:
            boolean r1 = r1.equals(r10)
            if (r1 == 0) goto L_0x00ae
            r1 = 6
        L_0x00c8:
            r12 = r20
            r9 = r21
            goto L_0x0166
        L_0x00ce:
            boolean r1 = r1.equals(r4)
            if (r1 == 0) goto L_0x00ae
            r1 = 10
            goto L_0x00c8
        L_0x00d7:
            boolean r1 = r1.equals(r8)
            if (r1 == 0) goto L_0x00ae
            r1 = 9
            goto L_0x00c8
        L_0x00e0:
            boolean r1 = r1.equals(r5)
            if (r1 == 0) goto L_0x00ae
            r1 = 8
            goto L_0x00c8
        L_0x00e9:
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x00ae
            r1 = 5
            goto L_0x00c8
        L_0x00f1:
            boolean r1 = r1.equals(r9)
            if (r1 == 0) goto L_0x00ae
            r1 = 16
            goto L_0x00c8
        L_0x00fa:
            boolean r1 = r1.equals(r11)
            if (r1 == 0) goto L_0x00ae
            r1 = 15
            goto L_0x00c8
        L_0x0103:
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x00ae
            r1 = 4
            goto L_0x00c8
        L_0x010b:
            boolean r1 = r1.equals(r13)
            if (r1 == 0) goto L_0x00ae
            r1 = 11
            goto L_0x00c8
        L_0x0114:
            boolean r1 = r1.equals(r7)
            if (r1 == 0) goto L_0x00ae
            r1 = 7
            goto L_0x00c8
        L_0x011c:
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto L_0x00ae
            r1 = 13
            goto L_0x00c8
        L_0x0125:
            boolean r1 = r1.equals(r12)
            if (r1 == 0) goto L_0x00ae
            r12 = r20
            r9 = r21
            r1 = 1
            goto L_0x0166
        L_0x0131:
            r9 = r21
            boolean r1 = r1.equals(r9)
            if (r1 == 0) goto L_0x013d
            r12 = r20
            r1 = 0
            goto L_0x0166
        L_0x013d:
            r12 = r20
            goto L_0x0164
        L_0x0140:
            r9 = r21
            boolean r1 = r1.equals(r15)
            if (r1 == 0) goto L_0x013d
            r1 = 12
        L_0x014a:
            r12 = r20
            goto L_0x0166
        L_0x014d:
            r9 = r21
            boolean r1 = r1.equals(r14)
            if (r1 == 0) goto L_0x013d
            r1 = 14
            goto L_0x014a
        L_0x0158:
            r12 = r20
            r9 = r21
            boolean r1 = r1.equals(r12)
            if (r1 == 0) goto L_0x0164
            r1 = 2
            goto L_0x0166
        L_0x0164:
            r1 = r16
        L_0x0166:
            java.lang.String r20 = "undefined"
            r21 = r0
            r25 = r1
            r22 = 0
            r0 = r24
            java.lang.String r1 = r0.f18517r
            switch(r25) {
                case 0: goto L_0x063a;
                case 1: goto L_0x0601;
                case 2: goto L_0x05be;
                case 3: goto L_0x0561;
                case 4: goto L_0x04fe;
                case 5: goto L_0x04b0;
                case 6: goto L_0x0400;
                case 7: goto L_0x03b6;
                case 8: goto L_0x031c;
                case 9: goto L_0x0259;
                case 10: goto L_0x01d8;
                case 11: goto L_0x01c8;
                case 12: goto L_0x01b8;
                case 13: goto L_0x01a6;
                case 14: goto L_0x019f;
                case 15: goto L_0x018d;
                case 16: goto L_0x017d;
                default: goto L_0x0175;
            }
        L_0x0175:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Command not supported"
            r1.<init>(r2)
            throw r1
        L_0x017d:
            r9 = r27
            r2 = 0
            x3.u0.F(r11, r2, r9)
            com.google.android.gms.internal.measurement.q r2 = new com.google.android.gms.internal.measurement.q
            java.lang.String r1 = r1.trim()
            r2.<init>(r1)
            return r2
        L_0x018d:
            r9 = r27
            r2 = 0
            x3.u0.F(r11, r2, r9)
            com.google.android.gms.internal.measurement.q r2 = new com.google.android.gms.internal.measurement.q
            java.util.Locale r3 = java.util.Locale.ENGLISH
            java.lang.String r1 = r1.toUpperCase(r3)
            r2.<init>(r1)
            return r2
        L_0x019f:
            r9 = r27
            r2 = 0
            x3.u0.F(r14, r2, r9)
            return r0
        L_0x01a6:
            r9 = r27
            r2 = 0
            x3.u0.F(r6, r2, r9)
            com.google.android.gms.internal.measurement.q r2 = new com.google.android.gms.internal.measurement.q
            java.util.Locale r3 = java.util.Locale.ENGLISH
            java.lang.String r1 = r1.toLowerCase(r3)
            r2.<init>(r1)
            return r2
        L_0x01b8:
            r9 = r27
            r2 = 0
            x3.u0.F(r15, r2, r9)
            com.google.android.gms.internal.measurement.q r2 = new com.google.android.gms.internal.measurement.q
            java.lang.String r1 = r1.toLowerCase()
            r2.<init>(r1)
            return r2
        L_0x01c8:
            r9 = r27
            r2 = 0
            x3.u0.F(r13, r2, r9)
            com.google.android.gms.internal.measurement.q r2 = new com.google.android.gms.internal.measurement.q
            java.lang.String r1 = r1.toUpperCase()
            r2.<init>(r1)
            return r2
        L_0x01d8:
            r9 = r27
            r2 = 0
            r3 = 2
            x3.u0.H(r4, r3, r9)
            boolean r3 = r9.isEmpty()
            if (r3 != 0) goto L_0x0203
            java.lang.Object r3 = r9.get(r2)
            com.google.android.gms.internal.measurement.n r3 = (com.google.android.gms.internal.measurement.C2083n) r3
            r4 = r26
            java.lang.Object r2 = r4.f18113s
            com.google.android.gms.internal.measurement.t r2 = (com.google.android.gms.internal.measurement.C2112t) r2
            com.google.android.gms.internal.measurement.n r2 = r2.c(r4, r3)
            java.lang.Double r2 = r2.h()
            double r2 = r2.doubleValue()
            double r2 = x3.u0.M(r2)
            int r2 = (int) r2
            goto L_0x0206
        L_0x0203:
            r4 = r26
            r2 = 0
        L_0x0206:
            int r3 = r9.size()
            r5 = 1
            if (r3 <= r5) goto L_0x022a
            java.lang.Object r3 = r9.get(r5)
            com.google.android.gms.internal.measurement.n r3 = (com.google.android.gms.internal.measurement.C2083n) r3
            java.lang.Object r5 = r4.f18113s
            com.google.android.gms.internal.measurement.t r5 = (com.google.android.gms.internal.measurement.C2112t) r5
            com.google.android.gms.internal.measurement.n r3 = r5.c(r4, r3)
            java.lang.Double r3 = r3.h()
            double r3 = r3.doubleValue()
            double r3 = x3.u0.M(r3)
            int r3 = (int) r3
        L_0x0228:
            r4 = 0
            goto L_0x022f
        L_0x022a:
            int r3 = r1.length()
            goto L_0x0228
        L_0x022f:
            int r2 = java.lang.Math.max(r2, r4)
            int r5 = r1.length()
            int r2 = java.lang.Math.min(r2, r5)
            int r3 = java.lang.Math.max(r3, r4)
            int r4 = r1.length()
            int r3 = java.lang.Math.min(r3, r4)
            com.google.android.gms.internal.measurement.q r4 = new com.google.android.gms.internal.measurement.q
            int r5 = java.lang.Math.min(r2, r3)
            int r2 = java.lang.Math.max(r2, r3)
            java.lang.String r1 = r1.substring(r5, r2)
            r4.<init>(r1)
            return r4
        L_0x0259:
            r4 = r26
            r9 = r27
            r3 = 2
            x3.u0.H(r8, r3, r9)
            int r2 = r1.length()
            if (r2 != 0) goto L_0x0277
            com.google.android.gms.internal.measurement.d r1 = new com.google.android.gms.internal.measurement.d
            r5 = 1
            com.google.android.gms.internal.measurement.n[] r2 = new com.google.android.gms.internal.measurement.C2083n[r5]
            r3 = 0
            r2[r3] = r0
            java.util.List r2 = java.util.Arrays.asList(r2)
            r1.<init>(r2)
            return r1
        L_0x0277:
            r3 = 0
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            boolean r5 = r9.isEmpty()
            if (r5 == 0) goto L_0x0288
            r2.add(r0)
            goto L_0x0316
        L_0x0288:
            java.lang.Object r5 = r9.get(r3)
            com.google.android.gms.internal.measurement.n r5 = (com.google.android.gms.internal.measurement.C2083n) r5
            java.lang.Object r3 = r4.f18113s
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C2112t) r3
            com.google.android.gms.internal.measurement.n r3 = r3.c(r4, r5)
            java.lang.String r3 = r3.j()
            int r5 = r9.size()
            r6 = 1
            if (r5 <= r6) goto L_0x02c3
            java.lang.Object r5 = r9.get(r6)
            com.google.android.gms.internal.measurement.n r5 = (com.google.android.gms.internal.measurement.C2083n) r5
            java.lang.Object r6 = r4.f18113s
            com.google.android.gms.internal.measurement.t r6 = (com.google.android.gms.internal.measurement.C2112t) r6
            com.google.android.gms.internal.measurement.n r4 = r6.c(r4, r5)
            java.lang.Double r4 = r4.h()
            double r4 = r4.doubleValue()
            int r4 = x3.u0.L(r4)
            long r4 = (long) r4
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r6
            goto L_0x02c6
        L_0x02c3:
            r4 = 2147483647(0x7fffffff, double:1.060997895E-314)
        L_0x02c6:
            r6 = 0
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 != 0) goto L_0x02d2
            com.google.android.gms.internal.measurement.d r1 = new com.google.android.gms.internal.measurement.d
            r1.<init>()
            return r1
        L_0x02d2:
            java.lang.String r6 = java.util.regex.Pattern.quote(r3)
            int r7 = (int) r4
            r17 = 1
            int r7 = r7 + 1
            java.lang.String[] r1 = r1.split(r6, r7)
            int r6 = r1.length
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x02fc
            if (r6 <= 0) goto L_0x02fc
            r19 = 0
            r3 = r1[r19]
            boolean r7 = r3.isEmpty()
            int r3 = r6 + -1
            r8 = r1[r3]
            boolean r8 = r8.isEmpty()
            if (r8 != 0) goto L_0x02fe
            r3 = r6
            goto L_0x02fe
        L_0x02fc:
            r3 = r6
            r7 = 0
        L_0x02fe:
            long r8 = (long) r6
            int r4 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r4 <= 0) goto L_0x0305
            int r3 = r3 + -1
        L_0x0305:
            if (r7 >= r3) goto L_0x0316
            com.google.android.gms.internal.measurement.q r4 = new com.google.android.gms.internal.measurement.q
            r5 = r1[r7]
            r4.<init>(r5)
            r2.add(r4)
            r17 = 1
            int r7 = r7 + 1
            goto L_0x0305
        L_0x0316:
            com.google.android.gms.internal.measurement.d r1 = new com.google.android.gms.internal.measurement.d
            r1.<init>(r2)
            return r1
        L_0x031c:
            r4 = r26
            r9 = r27
            r3 = 2
            x3.u0.H(r5, r3, r9)
            boolean r2 = r9.isEmpty()
            if (r2 != 0) goto L_0x0342
            r2 = 0
            java.lang.Object r3 = r9.get(r2)
            com.google.android.gms.internal.measurement.n r3 = (com.google.android.gms.internal.measurement.C2083n) r3
            java.lang.Object r2 = r4.f18113s
            com.google.android.gms.internal.measurement.t r2 = (com.google.android.gms.internal.measurement.C2112t) r2
            com.google.android.gms.internal.measurement.n r2 = r2.c(r4, r3)
            java.lang.Double r2 = r2.h()
            double r2 = r2.doubleValue()
            goto L_0x0344
        L_0x0342:
            r2 = r22
        L_0x0344:
            double r2 = x3.u0.M(r2)
            int r5 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r5 >= 0) goto L_0x0359
            int r5 = r1.length()
            double r5 = (double) r5
            double r5 = r5 + r2
            r2 = r22
            double r5 = java.lang.Math.max(r5, r2)
            goto L_0x0362
        L_0x0359:
            int r5 = r1.length()
            double r5 = (double) r5
            double r5 = java.lang.Math.min(r2, r5)
        L_0x0362:
            int r2 = r9.size()
            r3 = 1
            if (r2 <= r3) goto L_0x0380
            java.lang.Object r2 = r9.get(r3)
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.C2083n) r2
            java.lang.Object r3 = r4.f18113s
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C2112t) r3
            com.google.android.gms.internal.measurement.n r2 = r3.c(r4, r2)
            java.lang.Double r2 = r2.h()
            double r2 = r2.doubleValue()
            goto L_0x0385
        L_0x0380:
            int r2 = r1.length()
            double r2 = (double) r2
        L_0x0385:
            double r2 = x3.u0.M(r2)
            r7 = 0
            int r4 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r4 >= 0) goto L_0x039a
            int r4 = r1.length()
            double r9 = (double) r4
            double r9 = r9 + r2
            double r2 = java.lang.Math.max(r9, r7)
            goto L_0x03a3
        L_0x039a:
            int r4 = r1.length()
            double r7 = (double) r4
            double r2 = java.lang.Math.min(r2, r7)
        L_0x03a3:
            int r4 = (int) r5
            int r2 = (int) r2
            int r2 = r2 - r4
            r3 = 0
            int r2 = java.lang.Math.max(r3, r2)
            int r2 = r2 + r4
            com.google.android.gms.internal.measurement.q r3 = new com.google.android.gms.internal.measurement.q
            java.lang.String r1 = r1.substring(r4, r2)
            r3.<init>(r1)
            return r3
        L_0x03b6:
            r4 = r26
            r9 = r27
            r3 = 0
            r5 = 1
            x3.u0.H(r7, r5, r9)
            boolean r2 = r9.isEmpty()
            if (r2 != 0) goto L_0x03d7
            java.lang.Object r2 = r9.get(r3)
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.C2083n) r2
            java.lang.Object r3 = r4.f18113s
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C2112t) r3
            com.google.android.gms.internal.measurement.n r2 = r3.c(r4, r2)
            java.lang.String r20 = r2.j()
        L_0x03d7:
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r20)
            java.util.regex.Matcher r1 = r2.matcher(r1)
            boolean r2 = r1.find()
            if (r2 == 0) goto L_0x03f4
            com.google.android.gms.internal.measurement.g r2 = new com.google.android.gms.internal.measurement.g
            int r1 = r1.start()
            double r3 = (double) r1
            java.lang.Double r1 = java.lang.Double.valueOf(r3)
            r2.<init>(r1)
            return r2
        L_0x03f4:
            com.google.android.gms.internal.measurement.g r1 = new com.google.android.gms.internal.measurement.g
            r2 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
            r1.<init>(r2)
            return r1
        L_0x0400:
            r4 = r26
            r9 = r27
            r3 = 2
            x3.u0.H(r10, r3, r9)
            com.google.android.gms.internal.measurement.r r2 = com.google.android.gms.internal.measurement.C2083n.f18489f
            boolean r3 = r9.isEmpty()
            if (r3 != 0) goto L_0x0438
            r3 = 0
            java.lang.Object r5 = r9.get(r3)
            com.google.android.gms.internal.measurement.n r5 = (com.google.android.gms.internal.measurement.C2083n) r5
            java.lang.Object r3 = r4.f18113s
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C2112t) r3
            com.google.android.gms.internal.measurement.n r3 = r3.c(r4, r5)
            java.lang.String r20 = r3.j()
            int r3 = r9.size()
            r5 = 1
            if (r3 <= r5) goto L_0x0438
            java.lang.Object r2 = r9.get(r5)
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.C2083n) r2
            java.lang.Object r3 = r4.f18113s
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C2112t) r3
            com.google.android.gms.internal.measurement.n r2 = r3.c(r4, r2)
        L_0x0438:
            r3 = r20
            int r5 = r1.indexOf(r3)
            if (r5 < 0) goto L_0x0639
            boolean r6 = r2 instanceof com.google.android.gms.internal.measurement.C2053h
            if (r6 == 0) goto L_0x046c
            com.google.android.gms.internal.measurement.h r2 = (com.google.android.gms.internal.measurement.C2053h) r2
            com.google.android.gms.internal.measurement.q r6 = new com.google.android.gms.internal.measurement.q
            r6.<init>(r3)
            double r7 = (double) r5
            com.google.android.gms.internal.measurement.g r9 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r7 = java.lang.Double.valueOf(r7)
            r9.<init>(r7)
            r7 = 3
            com.google.android.gms.internal.measurement.n[] r7 = new com.google.android.gms.internal.measurement.C2083n[r7]
            r8 = 0
            r7[r8] = r6
            r17 = 1
            r7[r17] = r9
            r18 = 2
            r7[r18] = r0
            java.util.List r6 = java.util.Arrays.asList(r7)
            com.google.android.gms.internal.measurement.n r2 = r2.a(r4, r6)
            goto L_0x046d
        L_0x046c:
            r8 = 0
        L_0x046d:
            com.google.android.gms.internal.measurement.q r4 = new com.google.android.gms.internal.measurement.q
            java.lang.String r6 = r1.substring(r8, r5)
            java.lang.String r2 = r2.j()
            int r3 = r3.length()
            int r3 = r3 + r5
            java.lang.String r1 = r1.substring(r3)
            java.lang.String r3 = java.lang.String.valueOf(r6)
            int r3 = r3.length()
            java.lang.String r5 = java.lang.String.valueOf(r2)
            int r5 = r5.length()
            java.lang.String r7 = java.lang.String.valueOf(r1)
            int r7 = r7.length()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            int r3 = r3 + r5
            int r3 = r3 + r7
            r8.<init>(r3)
            r8.append(r6)
            r8.append(r2)
            r8.append(r1)
            java.lang.String r1 = r8.toString()
            r4.<init>(r1)
            return r4
        L_0x04b0:
            r4 = r26
            r9 = r27
            r5 = 1
            x3.u0.H(r2, r5, r9)
            int r2 = r9.size()
            if (r2 > 0) goto L_0x04c1
            java.lang.String r2 = ""
            goto L_0x04d4
        L_0x04c1:
            r3 = 0
            java.lang.Object r2 = r9.get(r3)
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.C2083n) r2
            java.lang.Object r3 = r4.f18113s
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C2112t) r3
            com.google.android.gms.internal.measurement.n r2 = r3.c(r4, r2)
            java.lang.String r2 = r2.j()
        L_0x04d4:
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            java.util.regex.Matcher r1 = r2.matcher(r1)
            boolean r2 = r1.find()
            if (r2 == 0) goto L_0x04fb
            com.google.android.gms.internal.measurement.d r2 = new com.google.android.gms.internal.measurement.d
            com.google.android.gms.internal.measurement.q r3 = new com.google.android.gms.internal.measurement.q
            java.lang.String r1 = r1.group()
            r3.<init>(r1)
            r5 = 1
            com.google.android.gms.internal.measurement.n[] r1 = new com.google.android.gms.internal.measurement.C2083n[r5]
            r8 = 0
            r1[r8] = r3
            java.util.List r1 = java.util.Arrays.asList(r1)
            r2.<init>(r1)
            return r2
        L_0x04fb:
            com.google.android.gms.internal.measurement.l r1 = com.google.android.gms.internal.measurement.C2083n.f18490g
            return r1
        L_0x04fe:
            r4 = r26
            r9 = r27
            r2 = 2
            r8 = 0
            x3.u0.H(r3, r2, r9)
            int r2 = r9.size()
            if (r2 > 0) goto L_0x0510
        L_0x050d:
            r2 = r20
            goto L_0x0523
        L_0x0510:
            java.lang.Object r2 = r9.get(r8)
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.C2083n) r2
            java.lang.Object r3 = r4.f18113s
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C2112t) r3
            com.google.android.gms.internal.measurement.n r2 = r3.c(r4, r2)
            java.lang.String r20 = r2.j()
            goto L_0x050d
        L_0x0523:
            int r3 = r9.size()
            r5 = 2
            if (r3 >= r5) goto L_0x052d
            r3 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            goto L_0x0544
        L_0x052d:
            r5 = 1
            java.lang.Object r3 = r9.get(r5)
            com.google.android.gms.internal.measurement.n r3 = (com.google.android.gms.internal.measurement.C2083n) r3
            java.lang.Object r5 = r4.f18113s
            com.google.android.gms.internal.measurement.t r5 = (com.google.android.gms.internal.measurement.C2112t) r5
            com.google.android.gms.internal.measurement.n r3 = r5.c(r4, r3)
            java.lang.Double r3 = r3.h()
            double r3 = r3.doubleValue()
        L_0x0544:
            boolean r5 = java.lang.Double.isNaN(r3)
            if (r5 == 0) goto L_0x054d
            r3 = 9218868437227405312(0x7ff0000000000000, double:Infinity)
            goto L_0x0551
        L_0x054d:
            double r3 = x3.u0.M(r3)
        L_0x0551:
            int r3 = (int) r3
            com.google.android.gms.internal.measurement.g r4 = new com.google.android.gms.internal.measurement.g
            int r1 = r1.lastIndexOf(r2, r3)
            double r1 = (double) r1
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            r4.<init>(r1)
            return r4
        L_0x0561:
            r4 = r26
            r9 = r27
            r2 = r21
            r7 = r22
            r3 = 2
            x3.u0.H(r2, r3, r9)
            int r2 = r9.size()
            if (r2 > 0) goto L_0x0576
        L_0x0573:
            r2 = r20
            goto L_0x058a
        L_0x0576:
            r3 = 0
            java.lang.Object r2 = r9.get(r3)
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.C2083n) r2
            java.lang.Object r3 = r4.f18113s
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C2112t) r3
            com.google.android.gms.internal.measurement.n r2 = r3.c(r4, r2)
            java.lang.String r20 = r2.j()
            goto L_0x0573
        L_0x058a:
            int r3 = r9.size()
            r5 = 2
            if (r3 >= r5) goto L_0x0593
            r3 = r7
            goto L_0x05aa
        L_0x0593:
            r5 = 1
            java.lang.Object r3 = r9.get(r5)
            com.google.android.gms.internal.measurement.n r3 = (com.google.android.gms.internal.measurement.C2083n) r3
            java.lang.Object r5 = r4.f18113s
            com.google.android.gms.internal.measurement.t r5 = (com.google.android.gms.internal.measurement.C2112t) r5
            com.google.android.gms.internal.measurement.n r3 = r5.c(r4, r3)
            java.lang.Double r3 = r3.h()
            double r3 = r3.doubleValue()
        L_0x05aa:
            double r3 = x3.u0.M(r3)
            int r3 = (int) r3
            com.google.android.gms.internal.measurement.g r4 = new com.google.android.gms.internal.measurement.g
            int r1 = r1.indexOf(r2, r3)
            double r1 = (double) r1
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            r4.<init>(r1)
            return r4
        L_0x05be:
            r4 = r26
            r9 = r27
            r5 = 1
            x3.u0.F(r12, r5, r9)
            r3 = 0
            java.lang.Object r2 = r9.get(r3)
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.C2083n) r2
            java.lang.Object r3 = r4.f18113s
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C2112t) r3
            com.google.android.gms.internal.measurement.n r2 = r3.c(r4, r2)
            java.lang.String r3 = r2.j()
            java.lang.String r4 = "length"
            boolean r3 = r4.equals(r3)
            com.google.android.gms.internal.measurement.e r4 = com.google.android.gms.internal.measurement.C2083n.f18493k
            if (r3 == 0) goto L_0x05e4
            return r4
        L_0x05e4:
            java.lang.Double r2 = r2.h()
            double r2 = r2.doubleValue()
            double r5 = java.lang.Math.floor(r2)
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 != 0) goto L_0x05fe
            int r2 = (int) r2
            if (r2 < 0) goto L_0x05fe
            int r1 = r1.length()
            if (r2 >= r1) goto L_0x05fe
            return r4
        L_0x05fe:
            com.google.android.gms.internal.measurement.e r1 = com.google.android.gms.internal.measurement.C2083n.f18494l
            return r1
        L_0x0601:
            r4 = r26
            r9 = r27
            boolean r2 = r9.isEmpty()
            if (r2 != 0) goto L_0x0639
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            r7 = 0
        L_0x0611:
            int r1 = r9.size()
            if (r7 >= r1) goto L_0x062f
            java.lang.Object r1 = r9.get(r7)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.C2083n) r1
            java.lang.Object r3 = r4.f18113s
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C2112t) r3
            com.google.android.gms.internal.measurement.n r1 = r3.c(r4, r1)
            java.lang.String r1 = r1.j()
            r2.append(r1)
            r5 = 1
            int r7 = r7 + r5
            goto L_0x0611
        L_0x062f:
            java.lang.String r1 = r2.toString()
            com.google.android.gms.internal.measurement.q r2 = new com.google.android.gms.internal.measurement.q
            r2.<init>(r1)
            return r2
        L_0x0639:
            return r0
        L_0x063a:
            r4 = r26
            r3 = r27
            r5 = 1
            x3.u0.H(r9, r5, r3)
            boolean r2 = r3.isEmpty()
            if (r2 != 0) goto L_0x0665
            r2 = 0
            java.lang.Object r2 = r3.get(r2)
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.C2083n) r2
            java.lang.Object r3 = r4.f18113s
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C2112t) r3
            com.google.android.gms.internal.measurement.n r2 = r3.c(r4, r2)
            java.lang.Double r2 = r2.h()
            double r2 = r2.doubleValue()
            double r2 = x3.u0.M(r2)
            int r7 = (int) r2
            goto L_0x0667
        L_0x0665:
            r2 = 0
            r7 = r2
        L_0x0667:
            if (r7 < 0) goto L_0x067e
            int r2 = r1.length()
            if (r7 < r2) goto L_0x0670
            goto L_0x067e
        L_0x0670:
            com.google.android.gms.internal.measurement.q r2 = new com.google.android.gms.internal.measurement.q
            char r1 = r1.charAt(r7)
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r2.<init>(r1)
            return r2
        L_0x067e:
            com.google.android.gms.internal.measurement.q r1 = com.google.android.gms.internal.measurement.C2083n.f18495m
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C2098q.n(java.lang.String, com.google.android.gms.internal.measurement.D0, java.util.ArrayList):com.google.android.gms.internal.measurement.n");
    }

    public final C2083n t() {
        return new C2098q(this.f18517r);
    }

    public final String toString() {
        String str = this.f18517r;
        StringBuilder sb = new StringBuilder(str.length() + 2);
        sb.append("\"");
        sb.append(str);
        sb.append("\"");
        return sb.toString();
    }
}
