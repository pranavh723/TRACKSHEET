package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.google.android.gms.internal.measurement.d  reason: case insensitive filesystem */
public final class C2033d implements Iterable, C2083n, C2063j {

    /* renamed from: r  reason: collision with root package name */
    public final TreeMap f18340r;

    /* renamed from: s  reason: collision with root package name */
    public final TreeMap f18341s;

    public C2033d() {
        this.f18340r = new TreeMap();
        this.f18341s = new TreeMap();
    }

    public final Boolean b() {
        return Boolean.TRUE;
    }

    public final Iterator c() {
        return new C2028c(this, this.f18340r.keySet().iterator(), this.f18341s.keySet().iterator());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2033d)) {
            return false;
        }
        C2033d dVar = (C2033d) obj;
        if (r() != dVar.r()) {
            return false;
        }
        TreeMap treeMap = this.f18340r;
        if (treeMap.isEmpty()) {
            return dVar.f18340r.isEmpty();
        }
        for (int intValue = ((Integer) treeMap.firstKey()).intValue(); intValue <= ((Integer) treeMap.lastKey()).intValue(); intValue++) {
            if (!s(intValue).equals(dVar.s(intValue))) {
                return false;
            }
        }
        return true;
    }

    public final C2083n g(String str) {
        C2083n nVar;
        if ("length".equals(str)) {
            return new C2048g(Double.valueOf((double) r()));
        }
        if (!k(str) || (nVar = (C2083n) this.f18341s.get(str)) == null) {
            return C2083n.f18489f;
        }
        return nVar;
    }

    public final Double h() {
        TreeMap treeMap = this.f18340r;
        if (treeMap.size() == 1) {
            return s(0).h();
        }
        if (treeMap.size() <= 0) {
            return Double.valueOf(0.0d);
        }
        return Double.valueOf(Double.NaN);
    }

    public final int hashCode() {
        return this.f18340r.hashCode() * 31;
    }

    public final Iterator iterator() {
        return new C2093p(2, this);
    }

    public final String j() {
        return y(",");
    }

    public final boolean k(String str) {
        if ("length".equals(str) || this.f18341s.containsKey(str)) {
            return true;
        }
        return false;
    }

    public final void l(String str, C2083n nVar) {
        TreeMap treeMap = this.f18341s;
        if (nVar == null) {
            treeMap.remove(str);
        } else {
            treeMap.put(str, nVar);
        }
    }

    /* JADX WARNING: type inference failed for: r1v95, types: [com.google.android.gms.internal.measurement.n] */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x01bc, code lost:
        r1 = 65535;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x01be, code lost:
        r30 = r1;
        r1 = ",";
        r20 = com.google.android.gms.internal.measurement.C2083n.f18489f;
        r21 = "every";
        r10 = r29;
        r14 = r10.f18340r;
        r24 = r5;
        r25 = "indexOf";
        r26 = "forEach";
        r11 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x01d9, code lost:
        switch(r30) {
            case 0: goto L_0x0861;
            case 1: goto L_0x081d;
            case 2: goto L_0x07ba;
            case 3: goto L_0x078a;
            case 4: goto L_0x06e9;
            case 5: goto L_0x06a9;
            case 6: goto L_0x05f9;
            case 7: goto L_0x05c5;
            case 8: goto L_0x05ad;
            case 9: goto L_0x0574;
            case 10: goto L_0x056a;
            case 11: goto L_0x0560;
            case 12: goto L_0x0529;
            case 13: goto L_0x0513;
            case 14: goto L_0x0482;
            case 15: goto L_0x040c;
            case 16: goto L_0x03ae;
            case 17: goto L_0x0284;
            case 18: goto L_0x0274;
            case 19: goto L_0x01e4;
            default: goto L_0x01dc;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x01e3, code lost:
        throw new java.lang.IllegalArgumentException("Command not supported");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x01e8, code lost:
        if (r32.isEmpty() != false) goto L_0x0265;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x01ea, code lost:
        r0 = new com.google.android.gms.internal.measurement.C2033d();
        r1 = r32.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x01f7, code lost:
        if (r1.hasNext() == false) goto L_0x021d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x01f9, code lost:
        r4 = r31;
        r2 = ((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r1.next());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x020b, code lost:
        if ((r2 instanceof com.google.android.gms.internal.measurement.C2043f) != false) goto L_0x0215;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x020d, code lost:
        r0.u(r0.r(), r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x021c, code lost:
        throw new java.lang.IllegalStateException("Argument evaluation failed");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x021d, code lost:
        r1 = r0.r();
        r2 = q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x0229, code lost:
        if (r2.hasNext() == false) goto L_0x0242;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x022b, code lost:
        r3 = (java.lang.Integer) r2.next();
        r0.u(r3.intValue() + r1, s(r3.intValue()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x0242, code lost:
        r14.clear();
        r1 = r0.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x024d, code lost:
        if (r1.hasNext() == false) goto L_0x0265;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x024f, code lost:
        r2 = (java.lang.Integer) r1.next();
        u(r2.intValue(), r0.s(r2.intValue()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x0273, code lost:
        return new com.google.android.gms.internal.measurement.C2048g(java.lang.Double.valueOf((double) r()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x0274, code lost:
        x3.u0.F(r8, 0, r32);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x0283, code lost:
        return new com.google.android.gms.internal.measurement.C2098q(y(r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x0284, code lost:
        r4 = r31;
        r12 = r32;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x028d, code lost:
        if (r12.isEmpty() == false) goto L_0x0295;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x0294, code lost:
        return new com.google.android.gms.internal.measurement.C2033d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x0295, code lost:
        r0 = (int) x3.u0.M(((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r12.get(0)).h().doubleValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x02b0, code lost:
        if (r0 >= 0) goto L_0x02be;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x02b2, code lost:
        r0 = java.lang.Math.max(0, r() + r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x02c2, code lost:
        if (r0 <= r()) goto L_0x02c8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x02c4, code lost:
        r0 = r();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x02c8, code lost:
        r1 = r();
        r2 = new com.google.android.gms.internal.measurement.C2033d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x02d6, code lost:
        if (r12.size() <= 1) goto L_0x039a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x02d8, code lost:
        r5 = (com.google.android.gms.internal.measurement.C2112t) r4.f18113s;
        r3 = java.lang.Math.max(0, (int) x3.u0.M(r5.c(r4, (com.google.android.gms.internal.measurement.C2083n) r12.get(1)).h().doubleValue()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x02f8, code lost:
        if (r3 <= 0) goto L_0x0316;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x02fa, code lost:
        r6 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x0301, code lost:
        if (r6 >= java.lang.Math.min(r1, r0 + r3)) goto L_0x0316;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x0303, code lost:
        r2.u(r2.r(), s(r0));
        x(r0);
        r6 = r6 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x031b, code lost:
        if (r12.size() <= 2) goto L_0x03ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:159:0x031d, code lost:
        r6 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x0322, code lost:
        if (r6 >= r12.size()) goto L_0x03ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x0324, code lost:
        r1 = r5.c(r4, (com.google.android.gms.internal.measurement.C2083n) r12.get(r6));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:0x0330, code lost:
        if ((r1 instanceof com.google.android.gms.internal.measurement.C2043f) != false) goto L_0x0392;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x0332, code lost:
        r3 = (r0 + r6) - 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x0336, code lost:
        if (r3 < 0) goto L_0x0371;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:167:0x033c, code lost:
        if (r3 < r()) goto L_0x0344;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x033e, code lost:
        u(r3, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:169:0x0344, code lost:
        r7 = ((java.lang.Integer) r14.lastKey()).intValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x034e, code lost:
        if (r7 < r3) goto L_0x0369;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:171:0x0350, code lost:
        r8 = java.lang.Integer.valueOf(r7);
        r9 = (com.google.android.gms.internal.measurement.C2083n) r14.get(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:172:0x035c, code lost:
        if (r9 == null) goto L_0x0366;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:173:0x035e, code lost:
        u(r7 + 1, r9);
        r14.remove(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:174:0x0366, code lost:
        r7 = r7 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:175:0x0369, code lost:
        u(r3, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:176:0x036e, code lost:
        r6 = r6 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:177:0x0371, code lost:
        r2 = new java.lang.StringBuilder(java.lang.String.valueOf(r3).length() + 21);
        r2.append("Invalid value index: ");
        r2.append(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:178:0x0391, code lost:
        throw new java.lang.IllegalArgumentException(r2.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:180:0x0399, code lost:
        throw new java.lang.IllegalArgumentException("Failed to parse elements to add");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:181:0x039a, code lost:
        if (r0 >= r1) goto L_0x03ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:182:0x039c, code lost:
        r2.u(r2.r(), s(r0));
        u(r0, (com.google.android.gms.internal.measurement.C2083n) null);
        r0 = r0 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:183:0x03ad, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:184:0x03ae, code lost:
        r4 = r31;
        r12 = r32;
        x3.u0.H(r13, 1, r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:185:0x03bb, code lost:
        if (r() < 2) goto L_0x055f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:186:0x03bd, code lost:
        r0 = p();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:187:0x03c5, code lost:
        if (r12.isEmpty() != false) goto L_0x03e6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:188:0x03c7, code lost:
        r1 = ((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r12.get(0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:189:0x03d8, code lost:
        if ((r1 instanceof com.google.android.gms.internal.measurement.C2053h) == false) goto L_0x03de;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:190:0x03da, code lost:
        r11 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:192:0x03e5, code lost:
        throw new java.lang.IllegalArgumentException("Comparator should be a method");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:193:0x03e6, code lost:
        java.util.Collections.sort(r0, new com.google.android.gms.internal.measurement.C2117u(r11, r4));
        r14.clear();
        r0 = ((java.util.ArrayList) r0).iterator();
        r5 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:195:0x03fc, code lost:
        if (r0.hasNext() == false) goto L_0x055f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:196:0x03fe, code lost:
        u(r5, (com.google.android.gms.internal.measurement.C2083n) r0.next());
        r5 = r5 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:197:0x040c, code lost:
        r4 = r31;
        r12 = r32;
        x3.u0.F("some", 1, r12);
        r0 = ((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r12.get(0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:198:0x0425, code lost:
        if ((r0 instanceof com.google.android.gms.internal.measurement.C2053h) == false) goto L_0x047c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:200:0x042b, code lost:
        if (r() != 0) goto L_0x042f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:201:0x042f, code lost:
        r0 = (com.google.android.gms.internal.measurement.C2053h) r0;
        r1 = q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:203:0x0439, code lost:
        if (r1.hasNext() == false) goto L_0x0855;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:204:0x043b, code lost:
        r2 = ((java.lang.Integer) r1.next()).intValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:205:0x0449, code lost:
        if (v(r2) == false) goto L_0x0435;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:207:0x0478, code lost:
        if (r0.a(r4, java.util.Arrays.asList(new com.google.android.gms.internal.measurement.C2083n[]{s(r2), new com.google.android.gms.internal.measurement.C2048g(java.lang.Double.valueOf((double) r2)), r10})).b().booleanValue() == false) goto L_0x0435;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:209:0x0481, code lost:
        throw new java.lang.IllegalArgumentException("Callback should be a method");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:210:0x0482, code lost:
        r4 = r31;
        r12 = r32;
        x3.u0.H("slice", 2, r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:211:0x048e, code lost:
        if (r12.isEmpty() == false) goto L_0x0495;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:213:0x0494, code lost:
        return t();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:214:0x0495, code lost:
        r0 = (double) r();
        r2 = x3.u0.M(((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r12.get(0)).h().doubleValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:215:0x04b7, code lost:
        if (r2 >= 0.0d) goto L_0x04c1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:216:0x04b9, code lost:
        r2 = java.lang.Math.max(r2 + r0, 0.0d);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:217:0x04c1, code lost:
        r2 = java.lang.Math.min(r2, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:219:0x04ca, code lost:
        if (r12.size() != 2) goto L_0x04f7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:220:0x04cc, code lost:
        r4 = x3.u0.M(((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r12.get(1)).h().doubleValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:221:0x04eb, code lost:
        if (r4 >= 0.0d) goto L_0x04f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:222:0x04ed, code lost:
        r0 = java.lang.Math.max(r0 + r4, 0.0d);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:223:0x04f3, code lost:
        r0 = java.lang.Math.min(r0, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:224:0x04f7, code lost:
        r4 = new com.google.android.gms.internal.measurement.C2033d();
        r2 = (int) r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:226:0x0500, code lost:
        if (((double) r2) >= r0) goto L_0x0512;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:227:0x0502, code lost:
        r4.u(r4.r(), s(r2));
        r2 = r2 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:228:0x0512, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:229:0x0513, code lost:
        x3.u0.F("shift", 0, r32);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:230:0x051d, code lost:
        if (r() != 0) goto L_0x0521;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:231:0x0521, code lost:
        r1 = s(0);
        x(0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:232:0x0528, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:233:0x0529, code lost:
        x3.u0.F("reverse", 0, r32);
        r0 = r();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:234:0x0533, code lost:
        if (r0 == 0) goto L_0x055f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:235:0x0535, code lost:
        r5 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:237:0x053a, code lost:
        if (r5 >= (r0 / 2)) goto L_0x055f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:239:0x0540, code lost:
        if (v(r5) == false) goto L_0x055c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:240:0x0542, code lost:
        r1 = s(r5);
        u(r5, (com.google.android.gms.internal.measurement.C2083n) null);
        r7 = (r0 - 1) - r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:241:0x0550, code lost:
        if (v(r7) == false) goto L_0x0559;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:242:0x0552, code lost:
        u(r5, s(r7));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:243:0x0559, code lost:
        u(r7, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:244:0x055c, code lost:
        r5 = r5 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:245:0x055f, code lost:
        return r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:247:0x0569, code lost:
        return q2.C2600e.p(r10, r31, r32, false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:249:0x0573, code lost:
        return q2.C2600e.p(r10, r31, r32, true);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:250:0x0574, code lost:
        r4 = r31;
        r12 = r32;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:251:0x057c, code lost:
        if (r12.isEmpty() != false) goto L_0x059e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:252:0x057e, code lost:
        r0 = r12.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:254:0x0586, code lost:
        if (r0.hasNext() == false) goto L_0x059e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:255:0x0588, code lost:
        u(r(), ((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r0.next()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:257:0x05ac, code lost:
        return new com.google.android.gms.internal.measurement.C2048g(java.lang.Double.valueOf((double) r()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:258:0x05ad, code lost:
        x3.u0.F("pop", 0, r32);
        r0 = r();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:259:0x05b7, code lost:
        if (r0 != 0) goto L_0x05bb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:260:0x05bb, code lost:
        r0 = r0 - 1;
        r1 = s(r0);
        x(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:261:0x05c4, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:262:0x05c5, code lost:
        r4 = r31;
        r12 = r32;
        x3.u0.F("map", 1, r12);
        r0 = ((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r12.get(0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:263:0x05de, code lost:
        if ((r0 instanceof com.google.android.gms.internal.measurement.C2078m) == false) goto L_0x05f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:265:0x05e4, code lost:
        if (r() != 0) goto L_0x05ec;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:267:0x05eb, code lost:
        return new com.google.android.gms.internal.measurement.C2033d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:269:0x05f2, code lost:
        return q2.C2600e.q(r10, r4, (com.google.android.gms.internal.measurement.C2078m) r0, (java.lang.Boolean) null, (java.lang.Boolean) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:271:0x05f8, code lost:
        throw new java.lang.IllegalArgumentException("Callback should be a method");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:272:0x05f9, code lost:
        r4 = r31;
        r12 = r32;
        x3.u0.H("lastIndexOf", 2, r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:273:0x0605, code lost:
        if (r12.isEmpty() != false) goto L_0x0617;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:274:0x0607, code lost:
        r0 = ((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r12.get(0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:275:0x0617, code lost:
        r0 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:276:0x0619, code lost:
        r1 = r() - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:277:0x0624, code lost:
        if (r12.size() <= 1) goto L_0x0664;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:278:0x0626, code lost:
        r1 = ((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r12.get(1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:279:0x0640, code lost:
        if (java.lang.Double.isNaN(r1.h().doubleValue()) == false) goto L_0x064c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:280:0x0642, code lost:
        r1 = (double) (r() - 1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:281:0x0649, code lost:
        r27 = 0.0d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:282:0x064c, code lost:
        r1 = x3.u0.M(r1.h().doubleValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:284:0x065b, code lost:
        if (r1 >= 0.0d) goto L_0x0667;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:285:0x065d, code lost:
        r1 = r1 + ((double) r());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:286:0x0664, code lost:
        r27 = 0.0d;
        r1 = (double) r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:288:0x0669, code lost:
        if (r1 >= r27) goto L_0x0675;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:290:0x0674, code lost:
        return new com.google.android.gms.internal.measurement.C2048g(java.lang.Double.valueOf(-1.0d));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:291:0x0675, code lost:
        r1 = (int) java.lang.Math.min((double) r(), r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:292:0x067f, code lost:
        if (r1 < 0) goto L_0x069f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:294:0x0685, code lost:
        if (v(r1) == false) goto L_0x069c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:296:0x068f, code lost:
        if (x3.u0.K(s(r1), r0) == false) goto L_0x069c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:298:0x069b, code lost:
        return new com.google.android.gms.internal.measurement.C2048g(java.lang.Double.valueOf((double) r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:299:0x069c, code lost:
        r1 = r1 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:301:0x06a8, code lost:
        return new com.google.android.gms.internal.measurement.C2048g(java.lang.Double.valueOf(-1.0d));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:302:0x06a9, code lost:
        r4 = r31;
        r12 = r32;
        x3.u0.H("join", 1, r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:303:0x06b5, code lost:
        if (r() != 0) goto L_0x06ba;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:305:0x06b9, code lost:
        return com.google.android.gms.internal.measurement.C2083n.f18495m;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:307:0x06be, code lost:
        if (r12.isEmpty() != false) goto L_0x06df;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:308:0x06c0, code lost:
        r0 = ((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r12.get(0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:309:0x06d1, code lost:
        if ((r0 instanceof com.google.android.gms.internal.measurement.C2073l) != false) goto L_0x06dd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:311:0x06d5, code lost:
        if ((r0 instanceof com.google.android.gms.internal.measurement.r) == false) goto L_0x06d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:312:0x06d8, code lost:
        r1 = r0.j();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:313:0x06dd, code lost:
        r1 = "";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:315:0x06e8, code lost:
        return new com.google.android.gms.internal.measurement.C2098q(y(r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:316:0x06e9, code lost:
        r4 = r31;
        r12 = r32;
        x3.u0.H(r25, 2, r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:317:0x06f7, code lost:
        if (r12.isEmpty() != false) goto L_0x0709;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:318:0x06f9, code lost:
        r0 = ((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r12.get(0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:319:0x0709, code lost:
        r0 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:321:0x0710, code lost:
        if (r12.size() <= 1) goto L_0x074f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:322:0x0712, code lost:
        r1 = x3.u0.M(((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r12.get(1)).h().doubleValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:323:0x0733, code lost:
        if (r1 < ((double) r())) goto L_0x073f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:325:0x073e, code lost:
        return new com.google.android.gms.internal.measurement.C2048g(java.lang.Double.valueOf(-1.0d));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:327:0x0743, code lost:
        if (r1 >= 0.0d) goto L_0x074d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:328:0x0745, code lost:
        r11 = ((double) r()) + r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:329:0x074d, code lost:
        r11 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:330:0x074f, code lost:
        r11 = 0.0d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:331:0x0753, code lost:
        r1 = q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:333:0x075b, code lost:
        if (r1.hasNext() == false) goto L_0x0780;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:334:0x075d, code lost:
        r2 = ((java.lang.Integer) r1.next()).intValue();
        r3 = (double) r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:335:0x076a, code lost:
        if (r3 < r11) goto L_0x0757;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:337:0x0774, code lost:
        if (x3.u0.K(s(r2), r0) == false) goto L_0x0757;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:339:0x077f, code lost:
        return new com.google.android.gms.internal.measurement.C2048g(java.lang.Double.valueOf(r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:341:0x0789, code lost:
        return new com.google.android.gms.internal.measurement.C2048g(java.lang.Double.valueOf(-1.0d));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:342:0x078a, code lost:
        r4 = r31;
        r12 = r32;
        x3.u0.F(r26, 1, r12);
        r0 = ((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r12.get(0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:343:0x07a5, code lost:
        if ((r0 instanceof com.google.android.gms.internal.measurement.C2078m) == false) goto L_0x07b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:345:0x07ab, code lost:
        if (r14.size() != 0) goto L_0x07ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:346:0x07ad, code lost:
        return r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:347:0x07ae, code lost:
        q2.C2600e.q(r10, r4, (com.google.android.gms.internal.measurement.C2078m) r0, (java.lang.Boolean) null, (java.lang.Boolean) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:348:0x07b3, code lost:
        return r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:350:0x07b9, code lost:
        throw new java.lang.IllegalArgumentException("Callback should be a method");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:351:0x07ba, code lost:
        r4 = r31;
        r12 = r32;
        x3.u0.F(r24, 1, r12);
        r0 = ((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r12.get(0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:352:0x07d5, code lost:
        if ((r0 instanceof com.google.android.gms.internal.measurement.C2078m) == false) goto L_0x0817;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:354:0x07db, code lost:
        if (r14.size() != 0) goto L_0x07e3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:356:0x07e2, code lost:
        return new com.google.android.gms.internal.measurement.C2033d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:357:0x07e3, code lost:
        r1 = (com.google.android.gms.internal.measurement.C2033d) t();
        r0 = q2.C2600e.q(r10, r4, (com.google.android.gms.internal.measurement.C2078m) r0, (java.lang.Boolean) null, java.lang.Boolean.TRUE);
        r2 = new com.google.android.gms.internal.measurement.C2033d();
        r0 = r0.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:359:0x07fe, code lost:
        if (r0.hasNext() == false) goto L_0x0816;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:360:0x0800, code lost:
        r2.u(r2.r(), r1.s(((java.lang.Integer) r0.next()).intValue()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:361:0x0816, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:363:0x081c, code lost:
        throw new java.lang.IllegalArgumentException("Callback should be a method");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:364:0x081d, code lost:
        r4 = r31;
        r12 = r32;
        x3.u0.F(r21, 1, r12);
        r0 = ((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r12.get(0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:365:0x0838, code lost:
        if ((r0 instanceof com.google.android.gms.internal.measurement.C2078m) == false) goto L_0x085b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:367:0x083e, code lost:
        if (r() != 0) goto L_0x0841;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:369:0x0853, code lost:
        if (q2.C2600e.q(r10, r4, (com.google.android.gms.internal.measurement.C2078m) r0, java.lang.Boolean.FALSE, java.lang.Boolean.TRUE).r() == r()) goto L_0x0858;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:371:0x0857, code lost:
        return com.google.android.gms.internal.measurement.C2083n.f18494l;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:373:0x085a, code lost:
        return com.google.android.gms.internal.measurement.C2083n.f18493k;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:375:0x0860, code lost:
        throw new java.lang.IllegalArgumentException("Callback should be a method");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:376:0x0861, code lost:
        r4 = r31;
        r12 = r32;
        r0 = (com.google.android.gms.internal.measurement.C2033d) t();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:377:0x086f, code lost:
        if (r12.isEmpty() != false) goto L_0x08c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:378:0x0871, code lost:
        r1 = r12.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:380:0x0879, code lost:
        if (r1.hasNext() == false) goto L_0x08c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:381:0x087b, code lost:
        r2 = ((com.google.android.gms.internal.measurement.C2112t) r4.f18113s).c(r4, (com.google.android.gms.internal.measurement.C2083n) r1.next());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:382:0x088b, code lost:
        if ((r2 instanceof com.google.android.gms.internal.measurement.C2043f) != false) goto L_0x08bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:383:0x088d, code lost:
        r3 = r0.r();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:384:0x0893, code lost:
        if ((r2 instanceof com.google.android.gms.internal.measurement.C2033d) == false) goto L_0x08b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:385:0x0895, code lost:
        r2 = (com.google.android.gms.internal.measurement.C2033d) r2;
        r5 = r2.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:387:0x089f, code lost:
        if (r5.hasNext() == false) goto L_0x0875;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:388:0x08a1, code lost:
        r6 = (java.lang.Integer) r5.next();
        r0.u(r6.intValue() + r3, r2.s(r6.intValue()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:389:0x08b8, code lost:
        r0.u(r3, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:391:0x08c3, code lost:
        throw new java.lang.IllegalStateException("Failed evaluation of arguments");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:392:0x08c4, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00e8, code lost:
        r5 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00ea, code lost:
        r8 = r23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00f5, code lost:
        r5 = r20;
        r8 = r23;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x0189  */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x0195  */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x01a1  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x01af  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00ee  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00fb  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0104  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x010d  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0116  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x011f  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x012c  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0135  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x013e  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0147  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x014f  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0158  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0160  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0169  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0171  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x017d  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.measurement.C2083n n(java.lang.String r30, com.google.android.gms.internal.measurement.D0 r31, java.util.ArrayList r32) {
        /*
            r29 = this;
            r1 = r30
            java.lang.String r9 = "concat"
            boolean r10 = r9.equals(r1)
            java.lang.String r11 = "unshift"
            java.lang.String r12 = "toString"
            java.lang.String r13 = "splice"
            java.lang.String r14 = "sort"
            java.lang.String r15 = "some"
            r16 = -1
            java.lang.String r7 = "slice"
            java.lang.String r4 = "shift"
            java.lang.String r6 = "reverse"
            java.lang.String r8 = "reduceRight"
            java.lang.String r5 = "reduce"
            r20 = r10
            java.lang.String r10 = "push"
            r21 = r9
            java.lang.String r9 = "pop"
            java.lang.String r0 = "map"
            java.lang.String r2 = "lastIndexOf"
            java.lang.String r3 = "join"
            r22 = r11
            java.lang.String r11 = "indexOf"
            r23 = r12
            java.lang.String r12 = "forEach"
            r24 = r13
            java.lang.String r13 = "filter"
            r25 = r14
            java.lang.String r14 = "every"
            if (r20 != 0) goto L_0x00dc
            boolean r20 = r14.equals(r1)
            if (r20 != 0) goto L_0x00dc
            boolean r20 = r13.equals(r1)
            if (r20 != 0) goto L_0x00dc
            boolean r20 = r12.equals(r1)
            if (r20 != 0) goto L_0x00dc
            boolean r20 = r11.equals(r1)
            if (r20 != 0) goto L_0x00dc
            boolean r20 = r3.equals(r1)
            if (r20 != 0) goto L_0x00dc
            boolean r20 = r2.equals(r1)
            if (r20 != 0) goto L_0x00dc
            boolean r20 = r0.equals(r1)
            if (r20 != 0) goto L_0x00dc
            boolean r20 = r9.equals(r1)
            if (r20 != 0) goto L_0x00dc
            boolean r20 = r10.equals(r1)
            if (r20 != 0) goto L_0x00dc
            boolean r20 = r5.equals(r1)
            if (r20 != 0) goto L_0x00dc
            boolean r20 = r8.equals(r1)
            if (r20 != 0) goto L_0x00dc
            boolean r20 = r6.equals(r1)
            if (r20 != 0) goto L_0x00dc
            boolean r20 = r4.equals(r1)
            if (r20 != 0) goto L_0x00dc
            boolean r20 = r7.equals(r1)
            if (r20 != 0) goto L_0x00dc
            boolean r20 = r15.equals(r1)
            if (r20 != 0) goto L_0x00dc
            r20 = r13
            r13 = r25
            boolean r25 = r13.equals(r1)
            if (r25 != 0) goto L_0x00d9
            r25 = r5
            r5 = r24
            boolean r24 = r5.equals(r1)
            if (r24 != 0) goto L_0x00d6
            r24 = r5
            r5 = r23
            boolean r23 = r5.equals(r1)
            if (r23 != 0) goto L_0x00d1
            r23 = r5
            r5 = r22
            boolean r22 = r5.equals(r1)
            if (r22 == 0) goto L_0x00c1
            goto L_0x00e1
        L_0x00c1:
            com.google.android.gms.internal.measurement.q r0 = new com.google.android.gms.internal.measurement.q
            r0.<init>(r1)
            r1 = r29
            r2 = r31
            r3 = r32
            com.google.android.gms.internal.measurement.n r0 = com.google.android.gms.internal.measurement.C2063j.f(r1, r0, r2, r3)
            return r0
        L_0x00d1:
            r23 = r5
        L_0x00d3:
            r5 = r22
            goto L_0x00e1
        L_0x00d6:
            r24 = r5
            goto L_0x00d3
        L_0x00d9:
            r25 = r5
            goto L_0x00d3
        L_0x00dc:
            r20 = r13
            r13 = r25
            goto L_0x00d9
        L_0x00e1:
            int r22 = r1.hashCode()
            switch(r22) {
                case -1776922004: goto L_0x01af;
                case -1354795244: goto L_0x01a1;
                case -1274492040: goto L_0x0195;
                case -934873754: goto L_0x0189;
                case -895859076: goto L_0x017d;
                case -678635926: goto L_0x0171;
                case -467511597: goto L_0x0169;
                case -277637751: goto L_0x0160;
                case 107868: goto L_0x0158;
                case 111185: goto L_0x014f;
                case 3267882: goto L_0x0147;
                case 3452698: goto L_0x013e;
                case 3536116: goto L_0x0135;
                case 3536286: goto L_0x012c;
                case 96891675: goto L_0x011f;
                case 109407362: goto L_0x0116;
                case 109526418: goto L_0x010d;
                case 965561430: goto L_0x0104;
                case 1099846370: goto L_0x00fb;
                case 1943291465: goto L_0x00ee;
                default: goto L_0x00e8;
            }
        L_0x00e8:
            r5 = r20
        L_0x00ea:
            r8 = r23
            goto L_0x01bc
        L_0x00ee:
            boolean r1 = r1.equals(r11)
            if (r1 == 0) goto L_0x00e8
            r1 = 4
        L_0x00f5:
            r5 = r20
            r8 = r23
            goto L_0x01be
        L_0x00fb:
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto L_0x00e8
            r1 = 12
            goto L_0x00f5
        L_0x0104:
            boolean r1 = r1.equals(r8)
            if (r1 == 0) goto L_0x00e8
            r1 = 11
            goto L_0x00f5
        L_0x010d:
            boolean r1 = r1.equals(r7)
            if (r1 == 0) goto L_0x00e8
            r1 = 14
            goto L_0x00f5
        L_0x0116:
            boolean r1 = r1.equals(r4)
            if (r1 == 0) goto L_0x00e8
            r1 = 13
            goto L_0x00f5
        L_0x011f:
            boolean r1 = r1.equals(r14)
            if (r1 == 0) goto L_0x00e8
            r5 = r20
            r8 = r23
            r1 = 1
            goto L_0x01be
        L_0x012c:
            boolean r1 = r1.equals(r13)
            if (r1 == 0) goto L_0x00e8
            r1 = 16
            goto L_0x00f5
        L_0x0135:
            boolean r1 = r1.equals(r15)
            if (r1 == 0) goto L_0x00e8
            r1 = 15
            goto L_0x00f5
        L_0x013e:
            boolean r1 = r1.equals(r10)
            if (r1 == 0) goto L_0x00e8
            r1 = 9
            goto L_0x00f5
        L_0x0147:
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x00e8
            r1 = 5
            goto L_0x00f5
        L_0x014f:
            boolean r1 = r1.equals(r9)
            if (r1 == 0) goto L_0x00e8
            r1 = 8
            goto L_0x00f5
        L_0x0158:
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x00e8
            r1 = 7
            goto L_0x00f5
        L_0x0160:
            boolean r1 = r1.equals(r5)
            if (r1 == 0) goto L_0x00e8
            r1 = 19
            goto L_0x00f5
        L_0x0169:
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x00e8
            r1 = 6
            goto L_0x00f5
        L_0x0171:
            boolean r1 = r1.equals(r12)
            if (r1 == 0) goto L_0x00e8
            r5 = r20
            r8 = r23
            r1 = 3
            goto L_0x01be
        L_0x017d:
            r5 = r24
            boolean r1 = r1.equals(r5)
            if (r1 == 0) goto L_0x00e8
            r1 = 17
            goto L_0x00f5
        L_0x0189:
            r5 = r25
            boolean r1 = r1.equals(r5)
            if (r1 == 0) goto L_0x00e8
            r1 = 10
            goto L_0x00f5
        L_0x0195:
            r5 = r20
            boolean r1 = r1.equals(r5)
            if (r1 == 0) goto L_0x00ea
            r8 = r23
            r1 = 2
            goto L_0x01be
        L_0x01a1:
            r5 = r20
            r8 = r21
            boolean r1 = r1.equals(r8)
            if (r1 == 0) goto L_0x00ea
            r8 = r23
            r1 = 0
            goto L_0x01be
        L_0x01af:
            r5 = r20
            r8 = r23
            boolean r1 = r1.equals(r8)
            if (r1 == 0) goto L_0x01bc
            r1 = 18
            goto L_0x01be
        L_0x01bc:
            r1 = r16
        L_0x01be:
            com.google.android.gms.internal.measurement.r r10 = com.google.android.gms.internal.measurement.C2083n.f18489f
            r30 = r1
            java.lang.String r1 = ","
            r20 = r10
            r21 = r14
            r10 = r29
            java.util.TreeMap r14 = r10.f18340r
            r22 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            r24 = r5
            java.lang.String r5 = "Callback should be a method"
            r25 = r11
            r26 = r12
            r27 = 0
            r11 = 0
            switch(r30) {
                case 0: goto L_0x0861;
                case 1: goto L_0x081d;
                case 2: goto L_0x07ba;
                case 3: goto L_0x078a;
                case 4: goto L_0x06e9;
                case 5: goto L_0x06a9;
                case 6: goto L_0x05f9;
                case 7: goto L_0x05c5;
                case 8: goto L_0x05ad;
                case 9: goto L_0x0574;
                case 10: goto L_0x056a;
                case 11: goto L_0x0560;
                case 12: goto L_0x0529;
                case 13: goto L_0x0513;
                case 14: goto L_0x0482;
                case 15: goto L_0x040c;
                case 16: goto L_0x03ae;
                case 17: goto L_0x0284;
                case 18: goto L_0x0274;
                case 19: goto L_0x01e4;
                default: goto L_0x01dc;
            }
        L_0x01dc:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Command not supported"
            r0.<init>(r1)
            throw r0
        L_0x01e4:
            boolean r0 = r32.isEmpty()
            if (r0 != 0) goto L_0x0265
            com.google.android.gms.internal.measurement.d r0 = new com.google.android.gms.internal.measurement.d
            r0.<init>()
            java.util.Iterator r1 = r32.iterator()
        L_0x01f3:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x021d
            java.lang.Object r2 = r1.next()
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.C2083n) r2
            r4 = r31
            java.lang.Object r3 = r4.f18113s
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C2112t) r3
            com.google.android.gms.internal.measurement.n r2 = r3.c(r4, r2)
            boolean r3 = r2 instanceof com.google.android.gms.internal.measurement.C2043f
            if (r3 != 0) goto L_0x0215
            int r3 = r0.r()
            r0.u(r3, r2)
            goto L_0x01f3
        L_0x0215:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Argument evaluation failed"
            r0.<init>(r1)
            throw r0
        L_0x021d:
            int r1 = r0.r()
            java.util.Iterator r2 = r10.q()
        L_0x0225:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0242
            java.lang.Object r3 = r2.next()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r4 = r3.intValue()
            int r4 = r4 + r1
            int r3 = r3.intValue()
            com.google.android.gms.internal.measurement.n r3 = r10.s(r3)
            r0.u(r4, r3)
            goto L_0x0225
        L_0x0242:
            r14.clear()
            java.util.Iterator r1 = r0.q()
        L_0x0249:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0265
            java.lang.Object r2 = r1.next()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r3 = r2.intValue()
            int r2 = r2.intValue()
            com.google.android.gms.internal.measurement.n r2 = r0.s(r2)
            r10.u(r3, r2)
            goto L_0x0249
        L_0x0265:
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            int r1 = r10.r()
            double r1 = (double) r1
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            r0.<init>(r1)
            return r0
        L_0x0274:
            r12 = r32
            r0 = 0
            x3.u0.F(r8, r0, r12)
            com.google.android.gms.internal.measurement.q r0 = new com.google.android.gms.internal.measurement.q
            java.lang.String r1 = r10.y(r1)
            r0.<init>(r1)
            return r0
        L_0x0284:
            r4 = r31
            r12 = r32
            r0 = 0
            boolean r1 = r12.isEmpty()
            if (r1 == 0) goto L_0x0295
            com.google.android.gms.internal.measurement.d r0 = new com.google.android.gms.internal.measurement.d
            r0.<init>()
            return r0
        L_0x0295:
            java.lang.Object r1 = r12.get(r0)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.C2083n) r1
            java.lang.Object r0 = r4.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r0 = r0.c(r4, r1)
            java.lang.Double r0 = r0.h()
            double r0 = r0.doubleValue()
            double r0 = x3.u0.M(r0)
            int r0 = (int) r0
            if (r0 >= 0) goto L_0x02be
            int r1 = r10.r()
            int r1 = r1 + r0
            r0 = 0
            int r1 = java.lang.Math.max(r0, r1)
            r0 = r1
            goto L_0x02c8
        L_0x02be:
            int r1 = r10.r()
            if (r0 <= r1) goto L_0x02c8
            int r0 = r10.r()
        L_0x02c8:
            int r1 = r10.r()
            com.google.android.gms.internal.measurement.d r2 = new com.google.android.gms.internal.measurement.d
            r2.<init>()
            int r3 = r12.size()
            r5 = 1
            if (r3 <= r5) goto L_0x039a
            java.lang.Object r3 = r12.get(r5)
            com.google.android.gms.internal.measurement.n r3 = (com.google.android.gms.internal.measurement.C2083n) r3
            java.lang.Object r5 = r4.f18113s
            com.google.android.gms.internal.measurement.t r5 = (com.google.android.gms.internal.measurement.C2112t) r5
            com.google.android.gms.internal.measurement.n r3 = r5.c(r4, r3)
            java.lang.Double r3 = r3.h()
            double r6 = r3.doubleValue()
            double r6 = x3.u0.M(r6)
            int r3 = (int) r6
            r6 = 0
            int r3 = java.lang.Math.max(r6, r3)
            if (r3 <= 0) goto L_0x0316
            r6 = r0
        L_0x02fb:
            int r7 = r0 + r3
            int r7 = java.lang.Math.min(r1, r7)
            if (r6 >= r7) goto L_0x0316
            com.google.android.gms.internal.measurement.n r7 = r10.s(r0)
            int r8 = r2.r()
            r2.u(r8, r7)
            r10.x(r0)
            r18 = 1
            int r6 = r6 + 1
            goto L_0x02fb
        L_0x0316:
            int r1 = r12.size()
            r3 = 2
            if (r1 <= r3) goto L_0x03ad
            r6 = 2
        L_0x031e:
            int r1 = r12.size()
            if (r6 >= r1) goto L_0x03ad
            java.lang.Object r1 = r12.get(r6)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.C2083n) r1
            com.google.android.gms.internal.measurement.n r1 = r5.c(r4, r1)
            boolean r3 = r1 instanceof com.google.android.gms.internal.measurement.C2043f
            if (r3 != 0) goto L_0x0392
            int r3 = r0 + r6
            int r3 = r3 + -2
            if (r3 < 0) goto L_0x0371
            int r7 = r10.r()
            if (r3 < r7) goto L_0x0344
            r10.u(r3, r1)
            r18 = 1
            goto L_0x036e
        L_0x0344:
            java.lang.Object r7 = r14.lastKey()
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
        L_0x034e:
            if (r7 < r3) goto L_0x0369
            java.lang.Integer r8 = java.lang.Integer.valueOf(r7)
            java.lang.Object r9 = r14.get(r8)
            com.google.android.gms.internal.measurement.n r9 = (com.google.android.gms.internal.measurement.C2083n) r9
            r18 = 1
            if (r9 == 0) goto L_0x0366
            int r11 = r7 + 1
            r10.u(r11, r9)
            r14.remove(r8)
        L_0x0366:
            int r7 = r7 + -1
            goto L_0x034e
        L_0x0369:
            r18 = 1
            r10.u(r3, r1)
        L_0x036e:
            int r6 = r6 + 1
            goto L_0x031e
        L_0x0371:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = java.lang.String.valueOf(r3)
            int r1 = r1.length()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            int r1 = r1 + 21
            r2.<init>(r1)
            java.lang.String r1 = "Invalid value index: "
            r2.append(r1)
            r2.append(r3)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L_0x0392:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Failed to parse elements to add"
            r0.<init>(r1)
            throw r0
        L_0x039a:
            if (r0 >= r1) goto L_0x03ad
            com.google.android.gms.internal.measurement.n r3 = r10.s(r0)
            int r4 = r2.r()
            r2.u(r4, r3)
            r10.u(r0, r11)
            r5 = 1
            int r0 = r0 + r5
            goto L_0x039a
        L_0x03ad:
            return r2
        L_0x03ae:
            r4 = r31
            r12 = r32
            r5 = 1
            x3.u0.H(r13, r5, r12)
            int r0 = r10.r()
            r3 = 2
            if (r0 < r3) goto L_0x055f
            java.util.List r0 = r10.p()
            boolean r1 = r12.isEmpty()
            if (r1 != 0) goto L_0x03e6
            r6 = 0
            java.lang.Object r1 = r12.get(r6)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.C2083n) r1
            java.lang.Object r2 = r4.f18113s
            com.google.android.gms.internal.measurement.t r2 = (com.google.android.gms.internal.measurement.C2112t) r2
            com.google.android.gms.internal.measurement.n r1 = r2.c(r4, r1)
            boolean r2 = r1 instanceof com.google.android.gms.internal.measurement.C2053h
            if (r2 == 0) goto L_0x03de
            r11 = r1
            com.google.android.gms.internal.measurement.h r11 = (com.google.android.gms.internal.measurement.C2053h) r11
            goto L_0x03e6
        L_0x03de:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Comparator should be a method"
            r0.<init>(r1)
            throw r0
        L_0x03e6:
            com.google.android.gms.internal.measurement.u r1 = new com.google.android.gms.internal.measurement.u
            r1.<init>(r11, r4)
            java.util.Collections.sort(r0, r1)
            r14.clear()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r0 = r0.iterator()
            r5 = 0
        L_0x03f8:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x055f
            java.lang.Object r1 = r0.next()
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.C2083n) r1
            r2 = 1
            int r3 = r5 + 1
            r10.u(r5, r1)
            r5 = r3
            goto L_0x03f8
        L_0x040c:
            r4 = r31
            r12 = r32
            r2 = 1
            x3.u0.F(r15, r2, r12)
            r0 = 0
            java.lang.Object r1 = r12.get(r0)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.C2083n) r1
            java.lang.Object r0 = r4.f18113s
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C2112t) r0
            com.google.android.gms.internal.measurement.n r0 = r0.c(r4, r1)
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.C2053h
            if (r1 == 0) goto L_0x047c
            int r1 = r10.r()
            if (r1 != 0) goto L_0x042f
            goto L_0x0855
        L_0x042f:
            com.google.android.gms.internal.measurement.h r0 = (com.google.android.gms.internal.measurement.C2053h) r0
            java.util.Iterator r1 = r10.q()
        L_0x0435:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0855
            java.lang.Object r2 = r1.next()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            boolean r3 = r10.v(r2)
            if (r3 == 0) goto L_0x0435
            com.google.android.gms.internal.measurement.n r3 = r10.s(r2)
            double r5 = (double) r2
            com.google.android.gms.internal.measurement.g r2 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r5 = java.lang.Double.valueOf(r5)
            r2.<init>(r5)
            r5 = 3
            com.google.android.gms.internal.measurement.n[] r6 = new com.google.android.gms.internal.measurement.C2083n[r5]
            r19 = 0
            r6[r19] = r3
            r18 = 1
            r6[r18] = r2
            r17 = 2
            r6[r17] = r10
            java.util.List r2 = java.util.Arrays.asList(r6)
            com.google.android.gms.internal.measurement.n r2 = r0.a(r4, r2)
            java.lang.Boolean r2 = r2.b()
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x0435
            goto L_0x0858
        L_0x047c:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r5)
            throw r0
        L_0x0482:
            r4 = r31
            r12 = r32
            r3 = 2
            x3.u0.H(r7, r3, r12)
            boolean r0 = r12.isEmpty()
            if (r0 == 0) goto L_0x0495
            com.google.android.gms.internal.measurement.n r0 = r10.t()
            return r0
        L_0x0495:
            int r0 = r10.r()
            double r0 = (double) r0
            r6 = 0
            java.lang.Object r2 = r12.get(r6)
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.C2083n) r2
            java.lang.Object r3 = r4.f18113s
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C2112t) r3
            com.google.android.gms.internal.measurement.n r2 = r3.c(r4, r2)
            java.lang.Double r2 = r2.h()
            double r2 = r2.doubleValue()
            double r2 = x3.u0.M(r2)
            int r5 = (r2 > r27 ? 1 : (r2 == r27 ? 0 : -1))
            if (r5 >= 0) goto L_0x04c1
            double r2 = r2 + r0
            r5 = r27
            double r2 = java.lang.Math.max(r2, r5)
            goto L_0x04c5
        L_0x04c1:
            double r2 = java.lang.Math.min(r2, r0)
        L_0x04c5:
            int r5 = r12.size()
            r6 = 2
            if (r5 != r6) goto L_0x04f7
            r5 = 1
            java.lang.Object r6 = r12.get(r5)
            com.google.android.gms.internal.measurement.n r6 = (com.google.android.gms.internal.measurement.C2083n) r6
            java.lang.Object r5 = r4.f18113s
            com.google.android.gms.internal.measurement.t r5 = (com.google.android.gms.internal.measurement.C2112t) r5
            com.google.android.gms.internal.measurement.n r4 = r5.c(r4, r6)
            java.lang.Double r4 = r4.h()
            double r4 = r4.doubleValue()
            double r4 = x3.u0.M(r4)
            r6 = 0
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 >= 0) goto L_0x04f3
            double r0 = r0 + r4
            double r0 = java.lang.Math.max(r0, r6)
            goto L_0x04f7
        L_0x04f3:
            double r0 = java.lang.Math.min(r0, r4)
        L_0x04f7:
            com.google.android.gms.internal.measurement.d r4 = new com.google.android.gms.internal.measurement.d
            r4.<init>()
            int r2 = (int) r2
        L_0x04fd:
            double r5 = (double) r2
            int r3 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r3 >= 0) goto L_0x0512
            com.google.android.gms.internal.measurement.n r3 = r10.s(r2)
            int r5 = r4.r()
            r4.u(r5, r3)
            r18 = 1
            int r2 = r2 + 1
            goto L_0x04fd
        L_0x0512:
            return r4
        L_0x0513:
            r12 = r32
            r0 = 0
            x3.u0.F(r4, r0, r12)
            int r1 = r10.r()
            if (r1 != 0) goto L_0x0521
            goto L_0x07ad
        L_0x0521:
            com.google.android.gms.internal.measurement.n r1 = r10.s(r0)
            r10.x(r0)
            return r1
        L_0x0529:
            r12 = r32
            r0 = 0
            x3.u0.F(r6, r0, r12)
            int r0 = r10.r()
            if (r0 == 0) goto L_0x055f
            r5 = 0
        L_0x0536:
            r17 = 2
            int r1 = r0 / 2
            if (r5 >= r1) goto L_0x055f
            boolean r1 = r10.v(r5)
            if (r1 == 0) goto L_0x055c
            com.google.android.gms.internal.measurement.n r1 = r10.s(r5)
            r10.u(r5, r11)
            int r7 = r0 + -1
            int r7 = r7 - r5
            boolean r2 = r10.v(r7)
            if (r2 == 0) goto L_0x0559
            com.google.android.gms.internal.measurement.n r2 = r10.s(r7)
            r10.u(r5, r2)
        L_0x0559:
            r10.u(r7, r1)
        L_0x055c:
            r2 = 1
            int r5 = r5 + r2
            goto L_0x0536
        L_0x055f:
            return r10
        L_0x0560:
            r4 = r31
            r12 = r32
            r0 = 0
            com.google.android.gms.internal.measurement.n r0 = q2.C2600e.p(r10, r4, r12, r0)
            return r0
        L_0x056a:
            r4 = r31
            r12 = r32
            r2 = 1
            com.google.android.gms.internal.measurement.n r0 = q2.C2600e.p(r10, r4, r12, r2)
            return r0
        L_0x0574:
            r4 = r31
            r12 = r32
            boolean r0 = r12.isEmpty()
            if (r0 != 0) goto L_0x059e
            java.util.Iterator r0 = r12.iterator()
        L_0x0582:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x059e
            java.lang.Object r1 = r0.next()
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.C2083n) r1
            java.lang.Object r2 = r4.f18113s
            com.google.android.gms.internal.measurement.t r2 = (com.google.android.gms.internal.measurement.C2112t) r2
            com.google.android.gms.internal.measurement.n r1 = r2.c(r4, r1)
            int r2 = r10.r()
            r10.u(r2, r1)
            goto L_0x0582
        L_0x059e:
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            int r1 = r10.r()
            double r1 = (double) r1
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            r0.<init>(r1)
            return r0
        L_0x05ad:
            r12 = r32
            r6 = 0
            x3.u0.F(r9, r6, r12)
            int r0 = r10.r()
            if (r0 != 0) goto L_0x05bb
            goto L_0x07ad
        L_0x05bb:
            int r0 = r0 + -1
            com.google.android.gms.internal.measurement.n r1 = r10.s(r0)
            r10.x(r0)
            return r1
        L_0x05c5:
            r4 = r31
            r12 = r32
            r2 = 1
            r6 = 0
            x3.u0.F(r0, r2, r12)
            java.lang.Object r0 = r12.get(r6)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C2083n) r0
            java.lang.Object r1 = r4.f18113s
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C2112t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r4, r0)
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.C2078m
            if (r1 == 0) goto L_0x05f3
            int r1 = r10.r()
            if (r1 != 0) goto L_0x05ec
            com.google.android.gms.internal.measurement.d r0 = new com.google.android.gms.internal.measurement.d
            r0.<init>()
            return r0
        L_0x05ec:
            com.google.android.gms.internal.measurement.m r0 = (com.google.android.gms.internal.measurement.C2078m) r0
            com.google.android.gms.internal.measurement.d r0 = q2.C2600e.q(r10, r4, r0, r11, r11)
            return r0
        L_0x05f3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r5)
            throw r0
        L_0x05f9:
            r4 = r31
            r12 = r32
            r3 = 2
            x3.u0.H(r2, r3, r12)
            boolean r0 = r12.isEmpty()
            if (r0 != 0) goto L_0x0617
            r0 = 0
            java.lang.Object r0 = r12.get(r0)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C2083n) r0
            java.lang.Object r1 = r4.f18113s
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C2112t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r4, r0)
            goto L_0x0619
        L_0x0617:
            r0 = r20
        L_0x0619:
            int r1 = r10.r()
            int r1 = r1 + -1
            int r2 = r12.size()
            r5 = 1
            if (r2 <= r5) goto L_0x0664
            java.lang.Object r1 = r12.get(r5)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.C2083n) r1
            java.lang.Object r2 = r4.f18113s
            com.google.android.gms.internal.measurement.t r2 = (com.google.android.gms.internal.measurement.C2112t) r2
            com.google.android.gms.internal.measurement.n r1 = r2.c(r4, r1)
            java.lang.Double r2 = r1.h()
            double r2 = r2.doubleValue()
            boolean r2 = java.lang.Double.isNaN(r2)
            if (r2 == 0) goto L_0x064c
            int r1 = r10.r()
            int r1 = r1 + -1
            double r1 = (double) r1
        L_0x0649:
            r27 = 0
            goto L_0x0659
        L_0x064c:
            java.lang.Double r1 = r1.h()
            double r1 = r1.doubleValue()
            double r1 = x3.u0.M(r1)
            goto L_0x0649
        L_0x0659:
            int r3 = (r1 > r27 ? 1 : (r1 == r27 ? 0 : -1))
            if (r3 >= 0) goto L_0x0667
            int r3 = r10.r()
            double r3 = (double) r3
            double r1 = r1 + r3
            goto L_0x0667
        L_0x0664:
            r27 = 0
            double r1 = (double) r1
        L_0x0667:
            int r3 = (r1 > r27 ? 1 : (r1 == r27 ? 0 : -1))
            if (r3 >= 0) goto L_0x0675
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r1 = java.lang.Double.valueOf(r22)
            r0.<init>(r1)
            return r0
        L_0x0675:
            int r3 = r10.r()
            double r3 = (double) r3
            double r1 = java.lang.Math.min(r3, r1)
            int r1 = (int) r1
        L_0x067f:
            if (r1 < 0) goto L_0x069f
            boolean r2 = r10.v(r1)
            if (r2 == 0) goto L_0x069c
            com.google.android.gms.internal.measurement.n r2 = r10.s(r1)
            boolean r2 = x3.u0.K(r2, r0)
            if (r2 == 0) goto L_0x069c
            double r0 = (double) r1
            com.google.android.gms.internal.measurement.g r2 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            r2.<init>(r0)
            return r2
        L_0x069c:
            int r1 = r1 + -1
            goto L_0x067f
        L_0x069f:
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r1 = java.lang.Double.valueOf(r22)
            r0.<init>(r1)
            return r0
        L_0x06a9:
            r4 = r31
            r12 = r32
            r5 = 1
            x3.u0.H(r3, r5, r12)
            int r0 = r10.r()
            if (r0 != 0) goto L_0x06ba
            com.google.android.gms.internal.measurement.q r0 = com.google.android.gms.internal.measurement.C2083n.f18495m
            return r0
        L_0x06ba:
            boolean r0 = r12.isEmpty()
            if (r0 != 0) goto L_0x06df
            r0 = 0
            java.lang.Object r0 = r12.get(r0)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C2083n) r0
            java.lang.Object r1 = r4.f18113s
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C2112t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r4, r0)
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.C2073l
            if (r1 != 0) goto L_0x06dd
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.r
            if (r1 == 0) goto L_0x06d8
            goto L_0x06dd
        L_0x06d8:
            java.lang.String r1 = r0.j()
            goto L_0x06df
        L_0x06dd:
            java.lang.String r1 = ""
        L_0x06df:
            com.google.android.gms.internal.measurement.q r0 = new com.google.android.gms.internal.measurement.q
            java.lang.String r1 = r10.y(r1)
            r0.<init>(r1)
            return r0
        L_0x06e9:
            r4 = r31
            r12 = r32
            r0 = r25
            r3 = 2
            x3.u0.H(r0, r3, r12)
            boolean r0 = r12.isEmpty()
            if (r0 != 0) goto L_0x0709
            r0 = 0
            java.lang.Object r0 = r12.get(r0)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C2083n) r0
            java.lang.Object r1 = r4.f18113s
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C2112t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r4, r0)
            goto L_0x070b
        L_0x0709:
            r0 = r20
        L_0x070b:
            int r1 = r12.size()
            r5 = 1
            if (r1 <= r5) goto L_0x074f
            java.lang.Object r1 = r12.get(r5)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.C2083n) r1
            java.lang.Object r2 = r4.f18113s
            com.google.android.gms.internal.measurement.t r2 = (com.google.android.gms.internal.measurement.C2112t) r2
            com.google.android.gms.internal.measurement.n r1 = r2.c(r4, r1)
            java.lang.Double r1 = r1.h()
            double r1 = r1.doubleValue()
            double r1 = x3.u0.M(r1)
            int r3 = r10.r()
            double r3 = (double) r3
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 < 0) goto L_0x073f
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r1 = java.lang.Double.valueOf(r22)
            r0.<init>(r1)
            return r0
        L_0x073f:
            r27 = 0
            int r3 = (r1 > r27 ? 1 : (r1 == r27 ? 0 : -1))
            if (r3 >= 0) goto L_0x074d
            int r3 = r10.r()
            double r3 = (double) r3
            double r11 = r3 + r1
            goto L_0x0753
        L_0x074d:
            r11 = r1
            goto L_0x0753
        L_0x074f:
            r27 = 0
            r11 = r27
        L_0x0753:
            java.util.Iterator r1 = r10.q()
        L_0x0757:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0780
            java.lang.Object r2 = r1.next()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            double r3 = (double) r2
            int r5 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r5 < 0) goto L_0x0757
            com.google.android.gms.internal.measurement.n r2 = r10.s(r2)
            boolean r2 = x3.u0.K(r2, r0)
            if (r2 == 0) goto L_0x0757
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r1 = java.lang.Double.valueOf(r3)
            r0.<init>(r1)
            return r0
        L_0x0780:
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r1 = java.lang.Double.valueOf(r22)
            r0.<init>(r1)
            return r0
        L_0x078a:
            r4 = r31
            r12 = r32
            r0 = r26
            r2 = 1
            x3.u0.F(r0, r2, r12)
            r0 = 0
            java.lang.Object r0 = r12.get(r0)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C2083n) r0
            java.lang.Object r1 = r4.f18113s
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C2112t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r4, r0)
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.C2078m
            if (r1 == 0) goto L_0x07b4
            int r1 = r14.size()
            if (r1 != 0) goto L_0x07ae
        L_0x07ad:
            return r20
        L_0x07ae:
            com.google.android.gms.internal.measurement.m r0 = (com.google.android.gms.internal.measurement.C2078m) r0
            q2.C2600e.q(r10, r4, r0, r11, r11)
            return r20
        L_0x07b4:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r5)
            throw r0
        L_0x07ba:
            r4 = r31
            r12 = r32
            r0 = r24
            r2 = 1
            x3.u0.F(r0, r2, r12)
            r0 = 0
            java.lang.Object r0 = r12.get(r0)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C2083n) r0
            java.lang.Object r1 = r4.f18113s
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C2112t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r4, r0)
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.C2078m
            if (r1 == 0) goto L_0x0817
            int r1 = r14.size()
            if (r1 != 0) goto L_0x07e3
            com.google.android.gms.internal.measurement.d r0 = new com.google.android.gms.internal.measurement.d
            r0.<init>()
            return r0
        L_0x07e3:
            com.google.android.gms.internal.measurement.n r1 = r10.t()
            com.google.android.gms.internal.measurement.d r1 = (com.google.android.gms.internal.measurement.C2033d) r1
            com.google.android.gms.internal.measurement.m r0 = (com.google.android.gms.internal.measurement.C2078m) r0
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            com.google.android.gms.internal.measurement.d r0 = q2.C2600e.q(r10, r4, r0, r11, r2)
            com.google.android.gms.internal.measurement.d r2 = new com.google.android.gms.internal.measurement.d
            r2.<init>()
            java.util.Iterator r0 = r0.q()
        L_0x07fa:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0816
            java.lang.Object r3 = r0.next()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            com.google.android.gms.internal.measurement.n r3 = r1.s(r3)
            int r4 = r2.r()
            r2.u(r4, r3)
            goto L_0x07fa
        L_0x0816:
            return r2
        L_0x0817:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r5)
            throw r0
        L_0x081d:
            r4 = r31
            r12 = r32
            r0 = r21
            r2 = 1
            x3.u0.F(r0, r2, r12)
            r0 = 0
            java.lang.Object r0 = r12.get(r0)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C2083n) r0
            java.lang.Object r1 = r4.f18113s
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C2112t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r4, r0)
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.C2078m
            if (r1 == 0) goto L_0x085b
            int r1 = r10.r()
            if (r1 != 0) goto L_0x0841
            goto L_0x0858
        L_0x0841:
            com.google.android.gms.internal.measurement.m r0 = (com.google.android.gms.internal.measurement.C2078m) r0
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            com.google.android.gms.internal.measurement.d r0 = q2.C2600e.q(r10, r4, r0, r1, r2)
            int r0 = r0.r()
            int r1 = r10.r()
            if (r0 == r1) goto L_0x0858
        L_0x0855:
            com.google.android.gms.internal.measurement.e r0 = com.google.android.gms.internal.measurement.C2083n.f18494l
            return r0
        L_0x0858:
            com.google.android.gms.internal.measurement.e r0 = com.google.android.gms.internal.measurement.C2083n.f18493k
            return r0
        L_0x085b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r5)
            throw r0
        L_0x0861:
            r4 = r31
            r12 = r32
            com.google.android.gms.internal.measurement.n r0 = r10.t()
            com.google.android.gms.internal.measurement.d r0 = (com.google.android.gms.internal.measurement.C2033d) r0
            boolean r1 = r12.isEmpty()
            if (r1 != 0) goto L_0x08c4
            java.util.Iterator r1 = r12.iterator()
        L_0x0875:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x08c4
            java.lang.Object r2 = r1.next()
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.C2083n) r2
            java.lang.Object r3 = r4.f18113s
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C2112t) r3
            com.google.android.gms.internal.measurement.n r2 = r3.c(r4, r2)
            boolean r3 = r2 instanceof com.google.android.gms.internal.measurement.C2043f
            if (r3 != 0) goto L_0x08bc
            int r3 = r0.r()
            boolean r5 = r2 instanceof com.google.android.gms.internal.measurement.C2033d
            if (r5 == 0) goto L_0x08b8
            com.google.android.gms.internal.measurement.d r2 = (com.google.android.gms.internal.measurement.C2033d) r2
            java.util.Iterator r5 = r2.q()
        L_0x089b:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x0875
            java.lang.Object r6 = r5.next()
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r7 = r6.intValue()
            int r7 = r7 + r3
            int r6 = r6.intValue()
            com.google.android.gms.internal.measurement.n r6 = r2.s(r6)
            r0.u(r7, r6)
            goto L_0x089b
        L_0x08b8:
            r0.u(r3, r2)
            goto L_0x0875
        L_0x08bc:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Failed evaluation of arguments"
            r0.<init>(r1)
            throw r0
        L_0x08c4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C2033d.n(java.lang.String, com.google.android.gms.internal.measurement.D0, java.util.ArrayList):com.google.android.gms.internal.measurement.n");
    }

    public final List p() {
        ArrayList arrayList = new ArrayList(r());
        for (int i6 = 0; i6 < r(); i6++) {
            arrayList.add(s(i6));
        }
        return arrayList;
    }

    public final Iterator q() {
        return this.f18340r.keySet().iterator();
    }

    public final int r() {
        TreeMap treeMap = this.f18340r;
        if (treeMap.isEmpty()) {
            return 0;
        }
        return ((Integer) treeMap.lastKey()).intValue() + 1;
    }

    public final C2083n s(int i6) {
        C2083n nVar;
        if (i6 >= r()) {
            throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
        } else if (!v(i6) || (nVar = (C2083n) this.f18340r.get(Integer.valueOf(i6))) == null) {
            return C2083n.f18489f;
        } else {
            return nVar;
        }
    }

    public final C2083n t() {
        C2033d dVar = new C2033d();
        for (Map.Entry entry : this.f18340r.entrySet()) {
            boolean z3 = entry.getValue() instanceof C2063j;
            TreeMap treeMap = dVar.f18340r;
            if (z3) {
                treeMap.put((Integer) entry.getKey(), (C2083n) entry.getValue());
            } else {
                treeMap.put((Integer) entry.getKey(), ((C2083n) entry.getValue()).t());
            }
        }
        return dVar;
    }

    public final String toString() {
        return y(",");
    }

    public final void u(int i6, C2083n nVar) {
        if (i6 > 32468) {
            throw new IllegalStateException("Array too large");
        } else if (i6 >= 0) {
            TreeMap treeMap = this.f18340r;
            if (nVar == null) {
                treeMap.remove(Integer.valueOf(i6));
            } else {
                treeMap.put(Integer.valueOf(i6), nVar);
            }
        } else {
            StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 21);
            sb.append("Out of bounds index: ");
            sb.append(i6);
            throw new IndexOutOfBoundsException(sb.toString());
        }
    }

    public final boolean v(int i6) {
        if (i6 >= 0) {
            TreeMap treeMap = this.f18340r;
            if (i6 <= ((Integer) treeMap.lastKey()).intValue()) {
                return treeMap.containsKey(Integer.valueOf(i6));
            }
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 21);
        sb.append("Out of bounds index: ");
        sb.append(i6);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public final void x(int i6) {
        TreeMap treeMap = this.f18340r;
        int intValue = ((Integer) treeMap.lastKey()).intValue();
        if (i6 <= intValue && i6 >= 0) {
            treeMap.remove(Integer.valueOf(i6));
            if (i6 == intValue) {
                int i7 = i6 - 1;
                Integer valueOf = Integer.valueOf(i7);
                if (!treeMap.containsKey(valueOf) && i7 >= 0) {
                    treeMap.put(valueOf, C2083n.f18489f);
                    return;
                }
                return;
            }
            while (true) {
                i6++;
                if (i6 <= ((Integer) treeMap.lastKey()).intValue()) {
                    Integer valueOf2 = Integer.valueOf(i6);
                    C2083n nVar = (C2083n) treeMap.get(valueOf2);
                    if (nVar != null) {
                        treeMap.put(Integer.valueOf(i6 - 1), nVar);
                        treeMap.remove(valueOf2);
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final String y(String str) {
        String str2;
        StringBuilder sb = new StringBuilder();
        if (!this.f18340r.isEmpty()) {
            int i6 = 0;
            while (true) {
                if (str == null) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (i6 >= r()) {
                    break;
                }
                C2083n s6 = s(i6);
                sb.append(str2);
                if (!(s6 instanceof r) && !(s6 instanceof C2073l)) {
                    sb.append(s6.j());
                }
                i6++;
            }
            sb.delete(0, str2.length());
        }
        return sb.toString();
    }

    public C2033d(List list) {
        this();
        if (list != null) {
            for (int i6 = 0; i6 < list.size(); i6++) {
                u(i6, (C2083n) list.get(i6));
            }
        }
    }
}
