package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.List;

public abstract class L2 {

    /* renamed from: a  reason: collision with root package name */
    public static final C2056h2 f18175a = new C2056h2(6);

    static {
        H2 h22 = H2.f18146c;
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || !obj.equals(obj2)) {
            return false;
        }
        return true;
    }

    public static void b(Object obj, Object obj2) {
        C2066j2 j2Var = (C2066j2) obj;
        O2 o22 = j2Var.zzc;
        O2 o23 = ((C2066j2) obj2).zzc;
        O2 o24 = O2.f18199f;
        if (!o24.equals(o23)) {
            if (o24.equals(o22)) {
                int i6 = o22.f18200a + o23.f18200a;
                int[] copyOf = Arrays.copyOf(o22.f18201b, i6);
                System.arraycopy(o23.f18201b, 0, copyOf, o22.f18200a, o23.f18200a);
                Object[] copyOf2 = Arrays.copyOf(o22.f18202c, i6);
                System.arraycopy(o23.f18202c, 0, copyOf2, o22.f18200a, o23.f18200a);
                o22 = new O2(i6, copyOf, copyOf2, true);
            } else {
                o22.getClass();
                if (!o23.equals(o24)) {
                    if (o22.f18204e) {
                        int i7 = o22.f18200a + o23.f18200a;
                        o22.e(i7);
                        System.arraycopy(o23.f18201b, 0, o22.f18201b, o22.f18200a, o23.f18200a);
                        System.arraycopy(o23.f18202c, 0, o22.f18202c, o22.f18200a, o23.f18200a);
                        o22.f18200a = i7;
                    } else {
                        throw new UnsupportedOperationException();
                    }
                }
            }
        }
        j2Var.zzc = o22;
    }

    public static void c(int i6, List list, C2135x2 x2Var, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C2026b2 b2Var = (C2026b2) x2Var.f18634r;
            int i7 = 0;
            if (z3) {
                b2Var.P(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Double) list.get(i9)).getClass();
                    i8 += 8;
                }
                b2Var.Y(i8);
                while (i7 < list.size()) {
                    b2Var.b0(Double.doubleToRawLongBits(((Double) list.get(i7)).doubleValue()));
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                b2Var.U(Double.doubleToRawLongBits(((Double) list.get(i7)).doubleValue()), i6);
                i7++;
            }
        }
    }

    public static void d(int i6, List list, C2135x2 x2Var, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C2026b2 b2Var = (C2026b2) x2Var.f18634r;
            int i7 = 0;
            if (z3) {
                b2Var.P(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Float) list.get(i9)).getClass();
                    i8 += 4;
                }
                b2Var.Y(i8);
                while (i7 < list.size()) {
                    b2Var.Z(Float.floatToRawIntBits(((Float) list.get(i7)).floatValue()));
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                b2Var.S(i6, Float.floatToRawIntBits(((Float) list.get(i7)).floatValue()));
                i7++;
            }
        }
    }

    public static void e(int i6, List list, C2135x2 x2Var, boolean z3) {
        if (list != null && !list.isEmpty()) {
            x2Var.getClass();
            boolean z6 = list instanceof C2125v2;
            C2026b2 b2Var = (C2026b2) x2Var.f18634r;
            int i7 = 0;
            if (z6) {
                C2125v2 v2Var = (C2125v2) list;
                if (z3) {
                    b2Var.P(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < v2Var.f18552t; i9++) {
                        i8 += C2026b2.N(v2Var.c(i9));
                    }
                    b2Var.Y(i8);
                    while (i7 < v2Var.f18552t) {
                        b2Var.a0(v2Var.c(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < v2Var.f18552t) {
                    b2Var.T(v2Var.c(i7), i6);
                    i7++;
                }
            } else if (z3) {
                b2Var.P(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    i10 += C2026b2.N(((Long) list.get(i11)).longValue());
                }
                b2Var.Y(i10);
                while (i7 < list.size()) {
                    b2Var.a0(((Long) list.get(i7)).longValue());
                    i7++;
                }
            } else {
                while (i7 < list.size()) {
                    b2Var.T(((Long) list.get(i7)).longValue(), i6);
                    i7++;
                }
            }
        }
    }

    public static void f(int i6, List list, C2135x2 x2Var, boolean z3) {
        if (list != null && !list.isEmpty()) {
            x2Var.getClass();
            boolean z6 = list instanceof C2125v2;
            C2026b2 b2Var = (C2026b2) x2Var.f18634r;
            int i7 = 0;
            if (z6) {
                C2125v2 v2Var = (C2125v2) list;
                if (z3) {
                    b2Var.P(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < v2Var.f18552t; i9++) {
                        i8 += C2026b2.N(v2Var.c(i9));
                    }
                    b2Var.Y(i8);
                    while (i7 < v2Var.f18552t) {
                        b2Var.a0(v2Var.c(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < v2Var.f18552t) {
                    b2Var.T(v2Var.c(i7), i6);
                    i7++;
                }
            } else if (z3) {
                b2Var.P(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    i10 += C2026b2.N(((Long) list.get(i11)).longValue());
                }
                b2Var.Y(i10);
                while (i7 < list.size()) {
                    b2Var.a0(((Long) list.get(i7)).longValue());
                    i7++;
                }
            } else {
                while (i7 < list.size()) {
                    b2Var.T(((Long) list.get(i7)).longValue(), i6);
                    i7++;
                }
            }
        }
    }

    public static void g(int i6, List list, C2135x2 x2Var, boolean z3) {
        if (list != null && !list.isEmpty()) {
            x2Var.getClass();
            boolean z6 = list instanceof C2125v2;
            C2026b2 b2Var = (C2026b2) x2Var.f18634r;
            int i7 = 0;
            if (z6) {
                C2125v2 v2Var = (C2125v2) list;
                if (z3) {
                    b2Var.P(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < v2Var.f18552t; i9++) {
                        long c2 = v2Var.c(i9);
                        i8 += C2026b2.N((c2 >> 63) ^ (c2 + c2));
                    }
                    b2Var.Y(i8);
                    while (i7 < v2Var.f18552t) {
                        long c6 = v2Var.c(i7);
                        b2Var.a0((c6 >> 63) ^ (c6 + c6));
                        i7++;
                    }
                    return;
                }
                while (i7 < v2Var.f18552t) {
                    long c7 = v2Var.c(i7);
                    b2Var.T((c7 >> 63) ^ (c7 + c7), i6);
                    i7++;
                }
            } else if (z3) {
                b2Var.P(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    long longValue = ((Long) list.get(i11)).longValue();
                    i10 += C2026b2.N((longValue >> 63) ^ (longValue + longValue));
                }
                b2Var.Y(i10);
                while (i7 < list.size()) {
                    long longValue2 = ((Long) list.get(i7)).longValue();
                    b2Var.a0((longValue2 >> 63) ^ (longValue2 + longValue2));
                    i7++;
                }
            } else {
                while (i7 < list.size()) {
                    long longValue3 = ((Long) list.get(i7)).longValue();
                    b2Var.T((longValue3 >> 63) ^ (longValue3 + longValue3), i6);
                    i7++;
                }
            }
        }
    }

    public static void h(int i6, List list, C2135x2 x2Var, boolean z3) {
        if (list != null && !list.isEmpty()) {
            x2Var.getClass();
            boolean z6 = list instanceof C2125v2;
            C2026b2 b2Var = (C2026b2) x2Var.f18634r;
            int i7 = 0;
            if (z6) {
                C2125v2 v2Var = (C2125v2) list;
                if (z3) {
                    b2Var.P(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < v2Var.f18552t; i9++) {
                        v2Var.c(i9);
                        i8 += 8;
                    }
                    b2Var.Y(i8);
                    while (i7 < v2Var.f18552t) {
                        b2Var.b0(v2Var.c(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < v2Var.f18552t) {
                    b2Var.U(v2Var.c(i7), i6);
                    i7++;
                }
            } else if (z3) {
                b2Var.P(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Long) list.get(i11)).getClass();
                    i10 += 8;
                }
                b2Var.Y(i10);
                while (i7 < list.size()) {
                    b2Var.b0(((Long) list.get(i7)).longValue());
                    i7++;
                }
            } else {
                while (i7 < list.size()) {
                    b2Var.U(((Long) list.get(i7)).longValue(), i6);
                    i7++;
                }
            }
        }
    }

    public static void i(int i6, List list, C2135x2 x2Var, boolean z3) {
        if (list != null && !list.isEmpty()) {
            x2Var.getClass();
            boolean z6 = list instanceof C2125v2;
            C2026b2 b2Var = (C2026b2) x2Var.f18634r;
            int i7 = 0;
            if (z6) {
                C2125v2 v2Var = (C2125v2) list;
                if (z3) {
                    b2Var.P(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < v2Var.f18552t; i9++) {
                        v2Var.c(i9);
                        i8 += 8;
                    }
                    b2Var.Y(i8);
                    while (i7 < v2Var.f18552t) {
                        b2Var.b0(v2Var.c(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < v2Var.f18552t) {
                    b2Var.U(v2Var.c(i7), i6);
                    i7++;
                }
            } else if (z3) {
                b2Var.P(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Long) list.get(i11)).getClass();
                    i10 += 8;
                }
                b2Var.Y(i10);
                while (i7 < list.size()) {
                    b2Var.b0(((Long) list.get(i7)).longValue());
                    i7++;
                }
            } else {
                while (i7 < list.size()) {
                    b2Var.U(((Long) list.get(i7)).longValue(), i6);
                    i7++;
                }
            }
        }
    }

    public static void j(int i6, List list, C2135x2 x2Var, boolean z3) {
        if (list != null && !list.isEmpty()) {
            x2Var.getClass();
            boolean z6 = list instanceof C2071k2;
            C2026b2 b2Var = (C2026b2) x2Var.f18634r;
            int i7 = 0;
            if (z6) {
                C2071k2 k2Var = (C2071k2) list;
                if (z3) {
                    b2Var.P(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < k2Var.f18474t; i9++) {
                        i8 += C2026b2.N((long) k2Var.f(i9));
                    }
                    b2Var.Y(i8);
                    while (i7 < k2Var.f18474t) {
                        b2Var.X(k2Var.f(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < k2Var.f18474t) {
                    b2Var.Q(i6, k2Var.f(i7));
                    i7++;
                }
            } else if (z3) {
                b2Var.P(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    i10 += C2026b2.N((long) ((Integer) list.get(i11)).intValue());
                }
                b2Var.Y(i10);
                while (i7 < list.size()) {
                    b2Var.X(((Integer) list.get(i7)).intValue());
                    i7++;
                }
            } else {
                while (i7 < list.size()) {
                    b2Var.Q(i6, ((Integer) list.get(i7)).intValue());
                    i7++;
                }
            }
        }
    }

    public static void k(int i6, List list, C2135x2 x2Var, boolean z3) {
        if (list != null && !list.isEmpty()) {
            x2Var.getClass();
            boolean z6 = list instanceof C2071k2;
            C2026b2 b2Var = (C2026b2) x2Var.f18634r;
            int i7 = 0;
            if (z6) {
                C2071k2 k2Var = (C2071k2) list;
                if (z3) {
                    b2Var.P(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < k2Var.f18474t; i9++) {
                        i8 += C2026b2.e0(k2Var.f(i9));
                    }
                    b2Var.Y(i8);
                    while (i7 < k2Var.f18474t) {
                        b2Var.Y(k2Var.f(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < k2Var.f18474t) {
                    b2Var.R(i6, k2Var.f(i7));
                    i7++;
                }
            } else if (z3) {
                b2Var.P(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    i10 += C2026b2.e0(((Integer) list.get(i11)).intValue());
                }
                b2Var.Y(i10);
                while (i7 < list.size()) {
                    b2Var.Y(((Integer) list.get(i7)).intValue());
                    i7++;
                }
            } else {
                while (i7 < list.size()) {
                    b2Var.R(i6, ((Integer) list.get(i7)).intValue());
                    i7++;
                }
            }
        }
    }

    public static void l(int i6, List list, C2135x2 x2Var, boolean z3) {
        if (list != null && !list.isEmpty()) {
            x2Var.getClass();
            boolean z6 = list instanceof C2071k2;
            C2026b2 b2Var = (C2026b2) x2Var.f18634r;
            int i7 = 0;
            if (z6) {
                C2071k2 k2Var = (C2071k2) list;
                if (z3) {
                    b2Var.P(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < k2Var.f18474t; i9++) {
                        int f6 = k2Var.f(i9);
                        i8 += C2026b2.e0((f6 >> 31) ^ (f6 + f6));
                    }
                    b2Var.Y(i8);
                    while (i7 < k2Var.f18474t) {
                        int f7 = k2Var.f(i7);
                        b2Var.Y((f7 >> 31) ^ (f7 + f7));
                        i7++;
                    }
                    return;
                }
                while (i7 < k2Var.f18474t) {
                    int f8 = k2Var.f(i7);
                    b2Var.R(i6, (f8 >> 31) ^ (f8 + f8));
                    i7++;
                }
            } else if (z3) {
                b2Var.P(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    int intValue = ((Integer) list.get(i11)).intValue();
                    i10 += C2026b2.e0((intValue >> 31) ^ (intValue + intValue));
                }
                b2Var.Y(i10);
                while (i7 < list.size()) {
                    int intValue2 = ((Integer) list.get(i7)).intValue();
                    b2Var.Y((intValue2 >> 31) ^ (intValue2 + intValue2));
                    i7++;
                }
            } else {
                while (i7 < list.size()) {
                    int intValue3 = ((Integer) list.get(i7)).intValue();
                    b2Var.R(i6, (intValue3 >> 31) ^ (intValue3 + intValue3));
                    i7++;
                }
            }
        }
    }

    public static void m(int i6, List list, C2135x2 x2Var, boolean z3) {
        if (list != null && !list.isEmpty()) {
            x2Var.getClass();
            boolean z6 = list instanceof C2071k2;
            C2026b2 b2Var = (C2026b2) x2Var.f18634r;
            int i7 = 0;
            if (z6) {
                C2071k2 k2Var = (C2071k2) list;
                if (z3) {
                    b2Var.P(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < k2Var.f18474t; i9++) {
                        k2Var.f(i9);
                        i8 += 4;
                    }
                    b2Var.Y(i8);
                    while (i7 < k2Var.f18474t) {
                        b2Var.Z(k2Var.f(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < k2Var.f18474t) {
                    b2Var.S(i6, k2Var.f(i7));
                    i7++;
                }
            } else if (z3) {
                b2Var.P(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Integer) list.get(i11)).getClass();
                    i10 += 4;
                }
                b2Var.Y(i10);
                while (i7 < list.size()) {
                    b2Var.Z(((Integer) list.get(i7)).intValue());
                    i7++;
                }
            } else {
                while (i7 < list.size()) {
                    b2Var.S(i6, ((Integer) list.get(i7)).intValue());
                    i7++;
                }
            }
        }
    }

    public static void n(int i6, List list, C2135x2 x2Var, boolean z3) {
        if (list != null && !list.isEmpty()) {
            x2Var.getClass();
            boolean z6 = list instanceof C2071k2;
            C2026b2 b2Var = (C2026b2) x2Var.f18634r;
            int i7 = 0;
            if (z6) {
                C2071k2 k2Var = (C2071k2) list;
                if (z3) {
                    b2Var.P(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < k2Var.f18474t; i9++) {
                        k2Var.f(i9);
                        i8 += 4;
                    }
                    b2Var.Y(i8);
                    while (i7 < k2Var.f18474t) {
                        b2Var.Z(k2Var.f(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < k2Var.f18474t) {
                    b2Var.S(i6, k2Var.f(i7));
                    i7++;
                }
            } else if (z3) {
                b2Var.P(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Integer) list.get(i11)).getClass();
                    i10 += 4;
                }
                b2Var.Y(i10);
                while (i7 < list.size()) {
                    b2Var.Z(((Integer) list.get(i7)).intValue());
                    i7++;
                }
            } else {
                while (i7 < list.size()) {
                    b2Var.S(i6, ((Integer) list.get(i7)).intValue());
                    i7++;
                }
            }
        }
    }

    public static void o(int i6, List list, C2135x2 x2Var, boolean z3) {
        if (list != null && !list.isEmpty()) {
            x2Var.getClass();
            boolean z6 = list instanceof C2071k2;
            C2026b2 b2Var = (C2026b2) x2Var.f18634r;
            int i7 = 0;
            if (z6) {
                C2071k2 k2Var = (C2071k2) list;
                if (z3) {
                    b2Var.P(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < k2Var.f18474t; i9++) {
                        i8 += C2026b2.N((long) k2Var.f(i9));
                    }
                    b2Var.Y(i8);
                    while (i7 < k2Var.f18474t) {
                        b2Var.X(k2Var.f(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < k2Var.f18474t) {
                    b2Var.Q(i6, k2Var.f(i7));
                    i7++;
                }
            } else if (z3) {
                b2Var.P(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    i10 += C2026b2.N((long) ((Integer) list.get(i11)).intValue());
                }
                b2Var.Y(i10);
                while (i7 < list.size()) {
                    b2Var.X(((Integer) list.get(i7)).intValue());
                    i7++;
                }
            } else {
                while (i7 < list.size()) {
                    b2Var.Q(i6, ((Integer) list.get(i7)).intValue());
                    i7++;
                }
            }
        }
    }

    public static void p(int i6, List list, C2135x2 x2Var, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C2026b2 b2Var = (C2026b2) x2Var.f18634r;
            int i7 = 0;
            if (z3) {
                b2Var.P(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Boolean) list.get(i9)).getClass();
                    i8++;
                }
                b2Var.Y(i8);
                while (i7 < list.size()) {
                    b2Var.W(((Boolean) list.get(i7)).booleanValue() ? (byte) 1 : 0);
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i7)).booleanValue();
                b2Var.Y(i6 << 3);
                b2Var.W(booleanValue ? (byte) 1 : 0);
                i7++;
            }
        }
    }

    public static int q(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C2125v2) {
            C2125v2 v2Var = (C2125v2) list;
            int i7 = 0;
            while (i6 < size) {
                i7 += C2026b2.N(v2Var.c(i6));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            i8 += C2026b2.N(((Long) list.get(i6)).longValue());
            i6++;
        }
        return i8;
    }

    public static int r(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C2125v2) {
            C2125v2 v2Var = (C2125v2) list;
            int i7 = 0;
            while (i6 < size) {
                i7 += C2026b2.N(v2Var.c(i6));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            i8 += C2026b2.N(((Long) list.get(i6)).longValue());
            i6++;
        }
        return i8;
    }

    public static int s(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C2125v2) {
            C2125v2 v2Var = (C2125v2) list;
            int i7 = 0;
            while (i6 < size) {
                long c2 = v2Var.c(i6);
                i7 += C2026b2.N((c2 >> 63) ^ (c2 + c2));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            long longValue = ((Long) list.get(i6)).longValue();
            i8 += C2026b2.N((longValue >> 63) ^ (longValue + longValue));
            i6++;
        }
        return i8;
    }

    public static int t(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C2071k2) {
            C2071k2 k2Var = (C2071k2) list;
            int i7 = 0;
            while (i6 < size) {
                i7 += C2026b2.N((long) k2Var.f(i6));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            i8 += C2026b2.N((long) ((Integer) list.get(i6)).intValue());
            i6++;
        }
        return i8;
    }

    public static int u(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C2071k2) {
            C2071k2 k2Var = (C2071k2) list;
            int i7 = 0;
            while (i6 < size) {
                i7 += C2026b2.N((long) k2Var.f(i6));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            i8 += C2026b2.N((long) ((Integer) list.get(i6)).intValue());
            i6++;
        }
        return i8;
    }

    public static int v(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C2071k2) {
            C2071k2 k2Var = (C2071k2) list;
            int i7 = 0;
            while (i6 < size) {
                i7 += C2026b2.e0(k2Var.f(i6));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            i8 += C2026b2.e0(((Integer) list.get(i6)).intValue());
            i6++;
        }
        return i8;
    }

    public static int w(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C2071k2) {
            C2071k2 k2Var = (C2071k2) list;
            int i7 = 0;
            while (i6 < size) {
                int f6 = k2Var.f(i6);
                i7 += C2026b2.e0((f6 >> 31) ^ (f6 + f6));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            int intValue = ((Integer) list.get(i6)).intValue();
            i8 += C2026b2.e0((intValue >> 31) ^ (intValue + intValue));
            i6++;
        }
        return i8;
    }

    public static int x(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C2026b2.e0(i6 << 3) + 4) * size;
    }

    public static int y(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C2026b2.e0(i6 << 3) + 8) * size;
    }
}
