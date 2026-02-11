package B2;

import com.google.android.gms.internal.measurement.A0;
import com.google.android.gms.internal.measurement.C2066j2;
import com.google.android.gms.internal.measurement.C2108s0;
import com.google.android.gms.internal.measurement.C2133x0;
import com.google.android.gms.internal.measurement.C2143z0;
import i2.y;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* renamed from: B2.b  reason: case insensitive filesystem */
public final class C0016b {

    /* renamed from: a  reason: collision with root package name */
    public final String f968a;

    /* renamed from: b  reason: collision with root package name */
    public final int f969b;

    /* renamed from: c  reason: collision with root package name */
    public Boolean f970c;

    /* renamed from: d  reason: collision with root package name */
    public Boolean f971d;

    /* renamed from: e  reason: collision with root package name */
    public Long f972e;

    /* renamed from: f  reason: collision with root package name */
    public Long f973f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ int f974g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ C0019c f975h;

    /* renamed from: i  reason: collision with root package name */
    public final C2066j2 f976i;

    public C0016b(String str, int i6) {
        this.f968a = str;
        this.f969b = i6;
    }

    public static Boolean c(Boolean bool, boolean z3) {
        boolean z6;
        if (bool == null) {
            return null;
        }
        if (bool.booleanValue() != z3) {
            z6 = true;
        } else {
            z6 = false;
        }
        return Boolean.valueOf(z6);
    }

    public static Boolean d(String str, A0 a02, Z z3) {
        String str2;
        List<String> list;
        String str3;
        int i6;
        y.h(a02);
        if (str != null && a02.p() && a02.x() != 1 && (a02.x() != 7 ? a02.q() : a02.v() != 0)) {
            int x6 = a02.x();
            boolean t4 = a02.t();
            if (t4 || x6 == 2 || x6 == 7) {
                str2 = a02.r();
            } else {
                str2 = a02.r().toUpperCase(Locale.ENGLISH);
            }
            if (a02.v() == 0) {
                list = null;
            } else {
                list = a02.u();
                if (!t4) {
                    ArrayList arrayList = new ArrayList(list.size());
                    for (String upperCase : list) {
                        arrayList.add(upperCase.toUpperCase(Locale.ENGLISH));
                    }
                    list = Collections.unmodifiableList(arrayList);
                }
            }
            if (x6 == 2) {
                str3 = str2;
            } else {
                str3 = null;
            }
            if (x6 != 7 ? str2 != null : list != null && !list.isEmpty()) {
                if (!t4 && x6 != 2) {
                    str = str.toUpperCase(Locale.ENGLISH);
                }
                switch (x6 - 1) {
                    case 1:
                        if (str3 != null) {
                            if (true != t4) {
                                i6 = 66;
                            } else {
                                i6 = 0;
                            }
                            try {
                                return Boolean.valueOf(Pattern.compile(str3, i6).matcher(str).matches());
                            } catch (PatternSyntaxException unused) {
                                if (z3 != null) {
                                    z3.f902A.g("Invalid regular expression in REGEXP audience filter. expression", str3);
                                    break;
                                }
                            }
                        }
                        break;
                    case 2:
                        return Boolean.valueOf(str.startsWith(str2));
                    case 3:
                        return Boolean.valueOf(str.endsWith(str2));
                    case 4:
                        return Boolean.valueOf(str.contains(str2));
                    case 5:
                        return Boolean.valueOf(str.equals(str2));
                    case 6:
                        if (list != null) {
                            return Boolean.valueOf(list.contains(str));
                        }
                        break;
                }
            }
        }
        return null;
    }

    public static Boolean e(long j, C2133x0 x0Var) {
        try {
            return f(new BigDecimal(j), x0Var, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Boolean f(BigDecimal bigDecimal, C2133x0 x0Var, double d6) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        y.h(x0Var);
        if (x0Var.p()) {
            boolean z3 = true;
            if (x0Var.z() != 1 && (x0Var.z() != 5 ? x0Var.s() : x0Var.u() && x0Var.w())) {
                int z6 = x0Var.z();
                if (x0Var.z() == 5) {
                    if (C0023d0.X(x0Var.v()) && C0023d0.X(x0Var.x())) {
                        try {
                            BigDecimal bigDecimal5 = new BigDecimal(x0Var.v());
                            bigDecimal3 = new BigDecimal(x0Var.x());
                            bigDecimal2 = bigDecimal5;
                            bigDecimal4 = null;
                        } catch (NumberFormatException unused) {
                        }
                    }
                } else if (C0023d0.X(x0Var.t())) {
                    bigDecimal4 = new BigDecimal(x0Var.t());
                    bigDecimal2 = null;
                    bigDecimal3 = null;
                }
                if (z6 != 5 ? bigDecimal4 != null : bigDecimal2 != null) {
                    int i6 = z6 - 1;
                    if (i6 != 1) {
                        if (i6 != 2) {
                            if (i6 != 3) {
                                if (i6 == 4 && bigDecimal2 != null) {
                                    if (bigDecimal.compareTo(bigDecimal2) < 0 || bigDecimal.compareTo(bigDecimal3) > 0) {
                                        z3 = false;
                                    }
                                    return Boolean.valueOf(z3);
                                }
                            } else if (bigDecimal4 != null) {
                                if (d6 != 0.0d) {
                                    if (bigDecimal.compareTo(bigDecimal4.subtract(new BigDecimal(d6).multiply(new BigDecimal(2)))) <= 0 || bigDecimal.compareTo(bigDecimal4.add(new BigDecimal(d6).multiply(new BigDecimal(2)))) >= 0) {
                                        z3 = false;
                                    }
                                    return Boolean.valueOf(z3);
                                }
                                if (bigDecimal.compareTo(bigDecimal4) != 0) {
                                    z3 = false;
                                }
                                return Boolean.valueOf(z3);
                            }
                        } else if (bigDecimal4 != null) {
                            if (bigDecimal.compareTo(bigDecimal4) <= 0) {
                                z3 = false;
                            }
                            return Boolean.valueOf(z3);
                        }
                    } else if (bigDecimal4 != null) {
                        if (bigDecimal.compareTo(bigDecimal4) >= 0) {
                            z3 = false;
                        }
                        return Boolean.valueOf(z3);
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:101:0x0292, code lost:
        r16 = r3;
        r17 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x02b1, code lost:
        r16 = r3;
        r17 = r4;
     */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x03bd  */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x03c0  */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x03c8 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x03c9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean a(java.lang.Long r19, java.lang.Long r20, com.google.android.gms.internal.measurement.C2050g1 r21, long r22, B2.C0072u r24, boolean r25) {
        /*
            r18 = this;
            r0 = r18
            com.google.android.gms.internal.measurement.C2116t3.a()
            B2.c r1 = r0.f975h
            java.lang.Object r2 = r1.f768s
            B2.z0 r2 = (B2.C0088z0) r2
            B2.h r3 = r2.f1412u
            B2.G r4 = B2.H.f657F0
            java.lang.String r5 = r0.f968a
            boolean r3 = r3.B(r5, r4)
            com.google.android.gms.internal.measurement.j2 r4 = r0.f976i
            com.google.android.gms.internal.measurement.s0 r4 = (com.google.android.gms.internal.measurement.C2108s0) r4
            boolean r6 = r4.A()
            if (r6 == 0) goto L_0x0024
            r6 = r24
            long r6 = r6.f1344e
            goto L_0x0026
        L_0x0024:
            r6 = r22
        L_0x0026:
            B2.Z r8 = r2.f1414w
            B2.C0088z0.l(r8)
            java.lang.String r9 = r8.B()
            r10 = 2
            boolean r9 = android.util.Log.isLoggable(r9, r10)
            r11 = 0
            B2.X r13 = r8.f906F
            int r14 = r0.f969b
            B2.T r2 = r2.f1391A
            if (r9 == 0) goto L_0x00fe
            B2.C0088z0.l(r8)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r14)
            boolean r16 = r4.p()
            if (r16 == 0) goto L_0x0055
            int r16 = r4.q()
            java.lang.Integer r16 = java.lang.Integer.valueOf(r16)
            r12 = r16
            goto L_0x0056
        L_0x0055:
            r12 = 0
        L_0x0056:
            java.lang.String r10 = r4.r()
            java.lang.String r10 = r2.a(r10)
            java.lang.String r15 = "Evaluating filter. audience, filter, event"
            r13.i(r15, r9, r12, r10)
            B2.C0088z0.l(r8)
            B2.Z1 r1 = r1.f835t
            B2.d0 r1 = r1.f952x
            B2.Z1.S(r1)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "\nevent_filter {\n"
            r9.append(r10)
            boolean r10 = r4.p()
            if (r10 == 0) goto L_0x008a
            int r10 = r4.q()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.String r12 = "filter_id"
            B2.C0023d0.J(r9, r11, r12, r10)
        L_0x008a:
            java.lang.Object r10 = r1.f768s
            B2.z0 r10 = (B2.C0088z0) r10
            B2.T r10 = r10.f1391A
            java.lang.String r12 = r4.r()
            java.lang.String r10 = r10.a(r12)
            java.lang.String r12 = "event_name"
            B2.C0023d0.J(r9, r11, r12, r10)
            boolean r10 = r4.x()
            boolean r12 = r4.y()
            boolean r15 = r4.A()
            java.lang.String r10 = B2.C0023d0.F(r10, r12, r15)
            boolean r12 = r10.isEmpty()
            if (r12 != 0) goto L_0x00b8
            java.lang.String r12 = "filter_type"
            B2.C0023d0.J(r9, r11, r12, r10)
        L_0x00b8:
            boolean r10 = r4.v()
            if (r10 == 0) goto L_0x00c8
            com.google.android.gms.internal.measurement.x0 r10 = r4.w()
            java.lang.String r12 = "event_count_filter"
            r15 = 1
            B2.C0023d0.K(r9, r15, r12, r10)
        L_0x00c8:
            int r10 = r4.t()
            if (r10 <= 0) goto L_0x00ec
            java.lang.String r10 = "  filters {\n"
            r9.append(r10)
            java.util.List r10 = r4.s()
            java.util.Iterator r10 = r10.iterator()
        L_0x00db:
            boolean r12 = r10.hasNext()
            if (r12 == 0) goto L_0x00ec
            java.lang.Object r12 = r10.next()
            com.google.android.gms.internal.measurement.u0 r12 = (com.google.android.gms.internal.measurement.C2118u0) r12
            r15 = 2
            r1.C(r9, r15, r12)
            goto L_0x00db
        L_0x00ec:
            r15 = 1
            B2.C0023d0.D(r15, r9)
            java.lang.String r1 = "}\n}\n"
            r9.append(r1)
            java.lang.String r1 = r9.toString()
            java.lang.String r9 = "Filter definition"
            r13.g(r9, r1)
        L_0x00fe:
            boolean r1 = r4.p()
            B2.X r9 = r8.f902A
            if (r1 == 0) goto L_0x010e
            int r1 = r4.q()
            r10 = 256(0x100, float:3.59E-43)
            if (r1 <= r10) goto L_0x0114
        L_0x010e:
            r17 = r4
            r23 = r11
            goto L_0x040a
        L_0x0114:
            boolean r1 = r4.x()
            boolean r5 = r4.y()
            boolean r10 = r4.A()
            if (r1 != 0) goto L_0x0126
            if (r5 != 0) goto L_0x0126
            if (r10 == 0) goto L_0x0128
        L_0x0126:
            r15 = 1
            goto L_0x0129
        L_0x0128:
            r15 = r11
        L_0x0129:
            if (r25 == 0) goto L_0x014b
            if (r15 != 0) goto L_0x014b
            B2.C0088z0.l(r8)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r14)
            boolean r2 = r4.p()
            if (r2 == 0) goto L_0x0143
            int r2 = r4.q()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r2)
            goto L_0x0144
        L_0x0143:
            r12 = 0
        L_0x0144:
            java.lang.String r2 = "Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID"
            r13.h(r1, r12, r2)
            r15 = 1
            return r15
        L_0x014b:
            java.lang.String r1 = r21.s()
            boolean r5 = r4.v()
            if (r5 == 0) goto L_0x0178
            com.google.android.gms.internal.measurement.x0 r5 = r4.w()
            java.lang.Boolean r5 = e(r6, r5)
            if (r5 != 0) goto L_0x0168
        L_0x015f:
            r16 = r3
            r17 = r4
            r23 = r11
        L_0x0165:
            r12 = 0
            goto L_0x03b8
        L_0x0168:
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L_0x0178
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            r16 = r3
            r17 = r4
            r23 = r11
            goto L_0x03b8
        L_0x0178:
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>()
            java.util.List r6 = r4.s()
            java.util.Iterator r6 = r6.iterator()
        L_0x0185:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x01b0
            java.lang.Object r7 = r6.next()
            com.google.android.gms.internal.measurement.u0 r7 = (com.google.android.gms.internal.measurement.C2118u0) r7
            java.lang.String r10 = r7.w()
            boolean r10 = r10.isEmpty()
            if (r10 == 0) goto L_0x01a8
            B2.C0088z0.l(r8)
            java.lang.String r1 = r2.a(r1)
            java.lang.String r2 = "null or empty param name in filter. event"
            r9.g(r2, r1)
            goto L_0x015f
        L_0x01a8:
            java.lang.String r7 = r7.w()
            r5.add(r7)
            goto L_0x0185
        L_0x01b0:
            s.e r6 = new s.e
            r6.<init>((int) r11)
            java.util.List r7 = r21.p()
            java.util.Iterator r7 = r7.iterator()
        L_0x01bd:
            boolean r10 = r7.hasNext()
            if (r10 == 0) goto L_0x0237
            java.lang.Object r10 = r7.next()
            com.google.android.gms.internal.measurement.j1 r10 = (com.google.android.gms.internal.measurement.C2065j1) r10
            java.lang.String r12 = r10.q()
            boolean r12 = r5.contains(r12)
            if (r12 == 0) goto L_0x01bd
            boolean r12 = r10.t()
            if (r12 == 0) goto L_0x01f1
            java.lang.String r12 = r10.q()
            boolean r14 = r10.t()
            if (r14 == 0) goto L_0x01ec
            long r16 = r10.u()
            java.lang.Long r10 = java.lang.Long.valueOf(r16)
            goto L_0x01ed
        L_0x01ec:
            r10 = 0
        L_0x01ed:
            r6.put(r12, r10)
            goto L_0x01bd
        L_0x01f1:
            boolean r12 = r10.x()
            if (r12 == 0) goto L_0x020f
            java.lang.String r12 = r10.q()
            boolean r14 = r10.x()
            if (r14 == 0) goto L_0x020a
            double r16 = r10.y()
            java.lang.Double r10 = java.lang.Double.valueOf(r16)
            goto L_0x020b
        L_0x020a:
            r10 = 0
        L_0x020b:
            r6.put(r12, r10)
            goto L_0x01bd
        L_0x020f:
            boolean r12 = r10.r()
            if (r12 == 0) goto L_0x0221
            java.lang.String r12 = r10.q()
            java.lang.String r10 = r10.s()
            r6.put(r12, r10)
            goto L_0x01bd
        L_0x0221:
            B2.C0088z0.l(r8)
            java.lang.String r1 = r2.a(r1)
            java.lang.String r5 = r10.q()
            java.lang.String r2 = r2.b(r5)
            java.lang.String r5 = "Unknown value for param. event, param"
            r9.h(r1, r2, r5)
            goto L_0x015f
        L_0x0237:
            java.util.List r5 = r4.s()
            java.util.Iterator r5 = r5.iterator()
        L_0x023f:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x03b0
            java.lang.Object r7 = r5.next()
            com.google.android.gms.internal.measurement.u0 r7 = (com.google.android.gms.internal.measurement.C2118u0) r7
            boolean r10 = r7.t()
            if (r10 == 0) goto L_0x0259
            boolean r10 = r7.u()
            if (r10 == 0) goto L_0x0259
            r10 = 1
            goto L_0x025a
        L_0x0259:
            r10 = r11
        L_0x025a:
            java.lang.String r12 = r7.w()
            boolean r14 = r12.isEmpty()
            if (r14 == 0) goto L_0x0272
            B2.C0088z0.l(r8)
            java.lang.String r1 = r2.a(r1)
            java.lang.String r2 = "Event has empty param name. event"
            r9.g(r2, r1)
            goto L_0x015f
        L_0x0272:
            java.lang.Object r14 = r6.get(r12)
            r23 = r11
            boolean r11 = r14 instanceof java.lang.Long
            if (r11 == 0) goto L_0x02ba
            boolean r11 = r7.r()
            if (r11 != 0) goto L_0x0298
            B2.C0088z0.l(r8)
            java.lang.String r1 = r2.a(r1)
            java.lang.String r2 = r2.b(r12)
            java.lang.String r5 = "No number filter for long param. event, param"
            r9.h(r1, r2, r5)
        L_0x0292:
            r16 = r3
            r17 = r4
            goto L_0x0165
        L_0x0298:
            java.lang.Long r14 = (java.lang.Long) r14
            long r11 = r14.longValue()
            com.google.android.gms.internal.measurement.x0 r7 = r7.s()
            java.lang.Boolean r7 = e(r11, r7)
            if (r7 != 0) goto L_0x02a9
        L_0x02a8:
            goto L_0x0292
        L_0x02a9:
            boolean r7 = r7.booleanValue()
            if (r7 != r10) goto L_0x02b7
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
        L_0x02b1:
            r16 = r3
            r17 = r4
            goto L_0x03b8
        L_0x02b7:
            r11 = r23
            goto L_0x023f
        L_0x02ba:
            boolean r11 = r14 instanceof java.lang.Double
            if (r11 == 0) goto L_0x02fa
            boolean r11 = r7.r()
            if (r11 != 0) goto L_0x02d5
            B2.C0088z0.l(r8)
            java.lang.String r1 = r2.a(r1)
            java.lang.String r2 = r2.b(r12)
            java.lang.String r5 = "No number filter for double param. event, param"
            r9.h(r1, r2, r5)
            goto L_0x0292
        L_0x02d5:
            java.lang.Double r14 = (java.lang.Double) r14
            double r11 = r14.doubleValue()
            com.google.android.gms.internal.measurement.x0 r7 = r7.s()
            java.math.BigDecimal r14 = new java.math.BigDecimal     // Catch:{ NumberFormatException -> 0x02ed }
            r14.<init>(r11)     // Catch:{ NumberFormatException -> 0x02ed }
            double r11 = java.lang.Math.ulp(r11)     // Catch:{ NumberFormatException -> 0x02ed }
            java.lang.Boolean r7 = f(r14, r7, r11)     // Catch:{ NumberFormatException -> 0x02ed }
            goto L_0x02ee
        L_0x02ed:
            r7 = 0
        L_0x02ee:
            if (r7 != 0) goto L_0x02f1
            goto L_0x02a8
        L_0x02f1:
            boolean r7 = r7.booleanValue()
            if (r7 != r10) goto L_0x02b7
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            goto L_0x02b1
        L_0x02fa:
            boolean r11 = r14 instanceof java.lang.String
            if (r11 == 0) goto L_0x0385
            boolean r11 = r7.p()
            if (r11 == 0) goto L_0x0316
            java.lang.String r14 = (java.lang.String) r14
            com.google.android.gms.internal.measurement.A0 r7 = r7.q()
            B2.C0088z0.l(r8)
            java.lang.Boolean r7 = d(r14, r7, r8)
            r16 = r3
            r17 = r4
            goto L_0x0344
        L_0x0316:
            boolean r11 = r7.r()
            if (r11 == 0) goto L_0x036f
            java.lang.String r14 = (java.lang.String) r14
            boolean r11 = B2.C0023d0.X(r14)
            if (r11 == 0) goto L_0x0359
            com.google.android.gms.internal.measurement.x0 r7 = r7.s()
            boolean r11 = B2.C0023d0.X(r14)
            if (r11 != 0) goto L_0x0334
        L_0x032e:
            r16 = r3
            r17 = r4
        L_0x0332:
            r7 = 0
            goto L_0x0344
        L_0x0334:
            java.math.BigDecimal r11 = new java.math.BigDecimal     // Catch:{ NumberFormatException -> 0x032e }
            r11.<init>(r14)     // Catch:{ NumberFormatException -> 0x032e }
            r16 = r3
            r17 = r4
            r3 = 0
            java.lang.Boolean r3 = f(r11, r7, r3)     // Catch:{ NumberFormatException -> 0x0332 }
            r7 = r3
        L_0x0344:
            if (r7 != 0) goto L_0x0348
            goto L_0x0165
        L_0x0348:
            boolean r3 = r7.booleanValue()
            if (r3 != r10) goto L_0x0351
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            goto L_0x03b8
        L_0x0351:
            r11 = r23
            r3 = r16
            r4 = r17
            goto L_0x023f
        L_0x0359:
            r16 = r3
            r17 = r4
            B2.C0088z0.l(r8)
            java.lang.String r1 = r2.a(r1)
            java.lang.String r2 = r2.b(r12)
            java.lang.String r3 = "Invalid param value for number filter. event, param"
            r9.h(r1, r2, r3)
            goto L_0x0165
        L_0x036f:
            r16 = r3
            r17 = r4
            B2.C0088z0.l(r8)
            java.lang.String r1 = r2.a(r1)
            java.lang.String r2 = r2.b(r12)
            java.lang.String r3 = "No filter for String param. event, param"
            r9.h(r1, r2, r3)
            goto L_0x0165
        L_0x0385:
            r16 = r3
            r17 = r4
            if (r14 != 0) goto L_0x039e
            B2.C0088z0.l(r8)
            java.lang.String r1 = r2.a(r1)
            java.lang.String r2 = r2.b(r12)
            java.lang.String r3 = "Missing param for filter. event, param"
            r13.h(r1, r2, r3)
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            goto L_0x03b8
        L_0x039e:
            B2.C0088z0.l(r8)
            java.lang.String r1 = r2.a(r1)
            java.lang.String r2 = r2.b(r12)
            java.lang.String r3 = "Unknown param type. event, param"
            r9.h(r1, r2, r3)
            goto L_0x0165
        L_0x03b0:
            r16 = r3
            r17 = r4
            r23 = r11
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
        L_0x03b8:
            B2.C0088z0.l(r8)
            if (r12 != 0) goto L_0x03c0
            java.lang.String r1 = "null"
            goto L_0x03c1
        L_0x03c0:
            r1 = r12
        L_0x03c1:
            java.lang.String r2 = "Event filter result"
            r13.g(r2, r1)
            if (r12 != 0) goto L_0x03c9
            return r23
        L_0x03c9:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.f970c = r1
            boolean r2 = r12.booleanValue()
            if (r2 != 0) goto L_0x03d5
        L_0x03d3:
            r15 = 1
            goto L_0x0409
        L_0x03d5:
            r0.f971d = r1
            if (r15 == 0) goto L_0x03d3
            boolean r1 = r21.t()
            if (r1 == 0) goto L_0x03d3
            long r1 = r21.u()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            boolean r2 = r17.y()
            if (r2 == 0) goto L_0x03fb
            if (r16 == 0) goto L_0x03f8
            boolean r2 = r17.v()
            if (r2 != 0) goto L_0x03f6
            goto L_0x03f8
        L_0x03f6:
            r1 = r19
        L_0x03f8:
            r0.f973f = r1
            goto L_0x03d3
        L_0x03fb:
            if (r16 == 0) goto L_0x0406
            boolean r2 = r17.v()
            if (r2 != 0) goto L_0x0404
            goto L_0x0406
        L_0x0404:
            r1 = r20
        L_0x0406:
            r0.f972e = r1
            goto L_0x03d3
        L_0x0409:
            return r15
        L_0x040a:
            B2.C0088z0.l(r8)
            B2.Y r1 = B2.Z.z(r5)
            boolean r2 = r17.p()
            if (r2 == 0) goto L_0x0420
            int r2 = r17.q()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r2)
            goto L_0x0421
        L_0x0420:
            r12 = 0
        L_0x0421:
            java.lang.String r2 = java.lang.String.valueOf(r12)
            java.lang.String r3 = "Invalid event filter ID. appId, id"
            r9.h(r1, r2, r3)
            return r23
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0016b.a(java.lang.Long, java.lang.Long, com.google.android.gms.internal.measurement.g1, long, B2.u, boolean):boolean");
    }

    /* JADX WARNING: type inference failed for: r4v13, types: [java.lang.Integer] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean b(java.lang.Long r15, java.lang.Long r16, com.google.android.gms.internal.measurement.C2134x1 r17, boolean r18) {
        /*
            r14 = this;
            com.google.android.gms.internal.measurement.C2116t3.a()
            B2.c r0 = r14.f975h
            java.lang.Object r0 = r0.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            B2.h r1 = r0.f1412u
            java.lang.String r2 = r14.f968a
            B2.G r3 = B2.H.f654D0
            boolean r1 = r1.B(r2, r3)
            com.google.android.gms.internal.measurement.j2 r2 = r14.f976i
            com.google.android.gms.internal.measurement.z0 r2 = (com.google.android.gms.internal.measurement.C2143z0) r2
            boolean r3 = r2.t()
            boolean r4 = r2.u()
            boolean r5 = r2.w()
            r6 = 0
            r7 = 1
            if (r3 != 0) goto L_0x002b
            if (r4 != 0) goto L_0x002b
            if (r5 == 0) goto L_0x002d
        L_0x002b:
            r3 = r7
            goto L_0x002e
        L_0x002d:
            r3 = r6
        L_0x002e:
            r4 = 0
            B2.Z r8 = r0.f1414w
            if (r18 == 0) goto L_0x0054
            if (r3 != 0) goto L_0x0054
            B2.C0088z0.l(r8)
            int r15 = r14.f969b
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            boolean r0 = r2.p()
            if (r0 == 0) goto L_0x004c
            int r0 = r2.q()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L_0x004c:
            java.lang.String r0 = "Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID"
            B2.X r1 = r8.f906F
            r1.h(r15, r4, r0)
            return r7
        L_0x0054:
            com.google.android.gms.internal.measurement.u0 r9 = r2.s()
            boolean r10 = r9.u()
            boolean r11 = r17.u()
            B2.T r0 = r0.f1391A
            if (r11 == 0) goto L_0x0090
            boolean r11 = r9.r()
            if (r11 != 0) goto L_0x007e
            B2.C0088z0.l(r8)
            java.lang.String r9 = r17.r()
            java.lang.String r0 = r0.c(r9)
            java.lang.String r9 = "No number filter for long property. property"
            B2.X r10 = r8.f902A
            r10.g(r9, r0)
            goto L_0x0156
        L_0x007e:
            long r11 = r17.v()
            com.google.android.gms.internal.measurement.x0 r0 = r9.s()
            java.lang.Boolean r0 = e(r11, r0)
            java.lang.Boolean r4 = c(r0, r10)
            goto L_0x0156
        L_0x0090:
            boolean r11 = r17.y()
            if (r11 == 0) goto L_0x00cb
            boolean r11 = r9.r()
            if (r11 != 0) goto L_0x00b0
            B2.C0088z0.l(r8)
            java.lang.String r9 = r17.r()
            java.lang.String r0 = r0.c(r9)
            java.lang.String r9 = "No number filter for double property. property"
            B2.X r10 = r8.f902A
            r10.g(r9, r0)
            goto L_0x0156
        L_0x00b0:
            double r11 = r17.z()
            com.google.android.gms.internal.measurement.x0 r0 = r9.s()
            java.math.BigDecimal r9 = new java.math.BigDecimal     // Catch:{ NumberFormatException -> 0x00c5 }
            r9.<init>(r11)     // Catch:{ NumberFormatException -> 0x00c5 }
            double r11 = java.lang.Math.ulp(r11)     // Catch:{ NumberFormatException -> 0x00c5 }
            java.lang.Boolean r4 = f(r9, r0, r11)     // Catch:{ NumberFormatException -> 0x00c5 }
        L_0x00c5:
            java.lang.Boolean r4 = c(r4, r10)
            goto L_0x0156
        L_0x00cb:
            boolean r11 = r17.s()
            if (r11 == 0) goto L_0x0144
            boolean r11 = r9.p()
            if (r11 != 0) goto L_0x0130
            boolean r11 = r9.r()
            if (r11 != 0) goto L_0x00f0
            B2.C0088z0.l(r8)
            java.lang.String r9 = r17.r()
            java.lang.String r0 = r0.c(r9)
            java.lang.String r9 = "No string or number filter defined. property"
            B2.X r10 = r8.f902A
            r10.g(r9, r0)
            goto L_0x0156
        L_0x00f0:
            java.lang.String r11 = r17.t()
            boolean r11 = B2.C0023d0.X(r11)
            if (r11 == 0) goto L_0x0119
            java.lang.String r0 = r17.t()
            com.google.android.gms.internal.measurement.x0 r9 = r9.s()
            boolean r11 = B2.C0023d0.X(r0)
            if (r11 != 0) goto L_0x0109
            goto L_0x0114
        L_0x0109:
            java.math.BigDecimal r11 = new java.math.BigDecimal     // Catch:{ NumberFormatException -> 0x0114 }
            r11.<init>(r0)     // Catch:{ NumberFormatException -> 0x0114 }
            r12 = 0
            java.lang.Boolean r4 = f(r11, r9, r12)     // Catch:{ NumberFormatException -> 0x0114 }
        L_0x0114:
            java.lang.Boolean r4 = c(r4, r10)
            goto L_0x0156
        L_0x0119:
            B2.C0088z0.l(r8)
            java.lang.String r9 = r17.r()
            java.lang.String r0 = r0.c(r9)
            java.lang.String r9 = r17.t()
            java.lang.String r10 = "Invalid user property value for Numeric number filter. property, value"
            B2.X r11 = r8.f902A
            r11.h(r0, r9, r10)
            goto L_0x0156
        L_0x0130:
            java.lang.String r0 = r17.t()
            com.google.android.gms.internal.measurement.A0 r4 = r9.q()
            B2.C0088z0.l(r8)
            java.lang.Boolean r0 = d(r0, r4, r8)
            java.lang.Boolean r4 = c(r0, r10)
            goto L_0x0156
        L_0x0144:
            B2.C0088z0.l(r8)
            java.lang.String r9 = r17.r()
            java.lang.String r0 = r0.c(r9)
            java.lang.String r9 = "User property has no value, property"
            B2.X r10 = r8.f902A
            r10.g(r9, r0)
        L_0x0156:
            B2.C0088z0.l(r8)
            if (r4 != 0) goto L_0x015e
            java.lang.String r0 = "null"
            goto L_0x015f
        L_0x015e:
            r0 = r4
        L_0x015f:
            java.lang.String r9 = "Property filter result"
            B2.X r8 = r8.f906F
            r8.g(r9, r0)
            if (r4 != 0) goto L_0x0169
            return r6
        L_0x0169:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r14.f970c = r0
            if (r5 == 0) goto L_0x0175
            boolean r0 = r4.booleanValue()
            if (r0 == 0) goto L_0x01be
        L_0x0175:
            if (r18 == 0) goto L_0x017d
            boolean r0 = r2.t()
            if (r0 == 0) goto L_0x017f
        L_0x017d:
            r14.f971d = r4
        L_0x017f:
            boolean r0 = r4.booleanValue()
            if (r0 == 0) goto L_0x01be
            if (r3 == 0) goto L_0x01be
            boolean r0 = r17.p()
            if (r0 == 0) goto L_0x01be
            long r3 = r17.q()
            if (r15 == 0) goto L_0x0197
            long r3 = r15.longValue()
        L_0x0197:
            if (r1 == 0) goto L_0x01ab
            boolean r15 = r2.t()
            if (r15 == 0) goto L_0x01ab
            boolean r15 = r2.u()
            if (r15 != 0) goto L_0x01ab
            if (r16 == 0) goto L_0x01ab
            long r3 = r16.longValue()
        L_0x01ab:
            boolean r15 = r2.u()
            if (r15 == 0) goto L_0x01b8
            java.lang.Long r15 = java.lang.Long.valueOf(r3)
            r14.f973f = r15
            goto L_0x01be
        L_0x01b8:
            java.lang.Long r15 = java.lang.Long.valueOf(r3)
            r14.f972e = r15
        L_0x01be:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0016b.b(java.lang.Long, java.lang.Long, com.google.android.gms.internal.measurement.x1, boolean):boolean");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C0016b(C0019c cVar, String str, int i6, C2108s0 s0Var) {
        this(str, i6);
        this.f974g = 0;
        Objects.requireNonNull(cVar);
        this.f975h = cVar;
        this.f976i = s0Var;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C0016b(C0019c cVar, String str, int i6, C2143z0 z0Var) {
        this(str, i6);
        this.f974g = 1;
        Objects.requireNonNull(cVar);
        this.f975h = cVar;
        this.f976i = z0Var;
    }
}
