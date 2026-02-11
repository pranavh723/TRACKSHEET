package com.google.protobuf;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* renamed from: com.google.protobuf.s0  reason: case insensitive filesystem */
public abstract class C2215s0 {

    /* renamed from: a  reason: collision with root package name */
    public static final Class f19115a;

    /* renamed from: b  reason: collision with root package name */
    public static final C0 f19116b;

    /* renamed from: c  reason: collision with root package name */
    public static final C0 f19117c = new Object();

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, com.google.protobuf.C0] */
    static {
        Class<?> cls;
        Class<?> cls2;
        C0 c02 = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        f19115a = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                c02 = (C0) cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (Throwable unused3) {
            }
        }
        f19116b = c02;
    }

    public static int a(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof H) {
            H h6 = (H) list;
            int i7 = 0;
            while (i6 < size) {
                h6.f(i6);
                i7 += r.A(h6.f18964s[i6]);
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            i8 += r.A(((Integer) list.get(i6)).intValue());
            i6++;
        }
        return i8;
    }

    public static int b(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (r.C(i6) + 4) * size;
    }

    public static int c(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (r.C(i6) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof H) {
            H h6 = (H) list;
            int i7 = 0;
            while (i6 < size) {
                h6.f(i6);
                i7 += r.A(h6.f18964s[i6]);
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            i8 += r.A(((Integer) list.get(i6)).intValue());
            i6++;
        }
        return i8;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof V) {
            V v6 = (V) list;
            if (size <= 0) {
                return 0;
            }
            v6.f(0);
            throw null;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            i6 += r.E(((Long) list.get(i7)).longValue());
        }
        return i6;
    }

    public static int f(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof H) {
            H h6 = (H) list;
            int i7 = 0;
            while (i6 < size) {
                h6.f(i6);
                int i8 = h6.f18964s[i6];
                i7 += r.D((i8 >> 31) ^ (i8 << 1));
                i6++;
            }
            return i7;
        }
        int i9 = 0;
        while (i6 < size) {
            int intValue = ((Integer) list.get(i6)).intValue();
            i9 += r.D((intValue >> 31) ^ (intValue << 1));
            i6++;
        }
        return i9;
    }

    public static int g(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof V) {
            V v6 = (V) list;
            if (size <= 0) {
                return 0;
            }
            v6.f(0);
            throw null;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            long longValue = ((Long) list.get(i7)).longValue();
            i6 += r.E((longValue >> 63) ^ (longValue << 1));
        }
        return i6;
    }

    public static int h(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof H) {
            H h6 = (H) list;
            int i7 = 0;
            while (i6 < size) {
                h6.f(i6);
                i7 += r.D(h6.f18964s[i6]);
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            i8 += r.D(((Integer) list.get(i6)).intValue());
            i6++;
        }
        return i8;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof V) {
            V v6 = (V) list;
            if (size <= 0) {
                return 0;
            }
            v6.f(0);
            throw null;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            i6 += r.E(((Long) list.get(i7)).longValue());
        }
        return i6;
    }

    public static void k(C0 c02, Object obj, Object obj2) {
        c02.getClass();
        D d6 = (D) obj;
        B0 b02 = d6.unknownFields;
        B0 b03 = ((D) obj2).unknownFields;
        B0 b04 = B0.f18953f;
        if (!b04.equals(b03)) {
            if (b04.equals(b02)) {
                int i6 = b02.f18954a + b03.f18954a;
                int[] copyOf = Arrays.copyOf(b02.f18955b, i6);
                System.arraycopy(b03.f18955b, 0, copyOf, b02.f18954a, b03.f18954a);
                Object[] copyOf2 = Arrays.copyOf(b02.f18956c, i6);
                System.arraycopy(b03.f18956c, 0, copyOf2, b02.f18954a, b03.f18954a);
                b02 = new B0(i6, copyOf, copyOf2, true);
            } else {
                b02.getClass();
                if (!b03.equals(b04)) {
                    if (b02.f18958e) {
                        int i7 = b02.f18954a + b03.f18954a;
                        b02.a(i7);
                        System.arraycopy(b03.f18955b, 0, b02.f18955b, b02.f18954a, b03.f18954a);
                        System.arraycopy(b03.f18956c, 0, b02.f18956c, b02.f18954a, b03.f18954a);
                        b02.f18954a = i7;
                    } else {
                        throw new UnsupportedOperationException();
                    }
                }
            }
        }
        d6.unknownFields = b02;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || !obj.equals(obj2)) {
            return false;
        }
        return true;
    }

    public static void m(int i6, List list, X x6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            r rVar = (r) x6.f19015a;
            int i7 = 0;
            if (z3) {
                rVar.V(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Boolean) list.get(i9)).getClass();
                    Logger logger = r.f19112d;
                    i8++;
                }
                rVar.X(i8);
                while (i7 < list.size()) {
                    rVar.G(((Boolean) list.get(i7)).booleanValue() ? (byte) 1 : 0);
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                rVar.H(i6, ((Boolean) list.get(i7)).booleanValue());
                i7++;
            }
        }
    }

    public static void n(int i6, List list, X x6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            r rVar = (r) x6.f19015a;
            int i7 = 0;
            if (z3) {
                rVar.V(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Double) list.get(i9)).getClass();
                    Logger logger = r.f19112d;
                    i8 += 8;
                }
                rVar.X(i8);
                while (i7 < list.size()) {
                    rVar.O(Double.doubleToRawLongBits(((Double) list.get(i7)).doubleValue()));
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                double doubleValue = ((Double) list.get(i7)).doubleValue();
                rVar.getClass();
                rVar.N(Double.doubleToRawLongBits(doubleValue), i6);
                i7++;
            }
        }
    }

    public static void o(int i6, List list, X x6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            r rVar = (r) x6.f19015a;
            int i7 = 0;
            if (z3) {
                rVar.V(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    i8 += r.A(((Integer) list.get(i9)).intValue());
                }
                rVar.X(i8);
                while (i7 < list.size()) {
                    rVar.Q(((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                rVar.P(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
    }

    public static void p(int i6, List list, X x6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            r rVar = (r) x6.f19015a;
            int i7 = 0;
            if (z3) {
                rVar.V(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Integer) list.get(i9)).getClass();
                    Logger logger = r.f19112d;
                    i8 += 4;
                }
                rVar.X(i8);
                while (i7 < list.size()) {
                    rVar.M(((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                rVar.L(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
    }

    public static void q(int i6, List list, X x6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            r rVar = (r) x6.f19015a;
            int i7 = 0;
            if (z3) {
                rVar.V(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Long) list.get(i9)).getClass();
                    Logger logger = r.f19112d;
                    i8 += 8;
                }
                rVar.X(i8);
                while (i7 < list.size()) {
                    rVar.O(((Long) list.get(i7)).longValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                rVar.N(((Long) list.get(i7)).longValue(), i6);
                i7++;
            }
        }
    }

    public static void r(int i6, List list, X x6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            r rVar = (r) x6.f19015a;
            int i7 = 0;
            if (z3) {
                rVar.V(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Float) list.get(i9)).getClass();
                    Logger logger = r.f19112d;
                    i8 += 4;
                }
                rVar.X(i8);
                while (i7 < list.size()) {
                    rVar.M(Float.floatToRawIntBits(((Float) list.get(i7)).floatValue()));
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                float floatValue = ((Float) list.get(i7)).floatValue();
                rVar.getClass();
                rVar.L(i6, Float.floatToRawIntBits(floatValue));
                i7++;
            }
        }
    }

    public static void s(int i6, List list, X x6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            r rVar = (r) x6.f19015a;
            int i7 = 0;
            if (z3) {
                rVar.V(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    i8 += r.A(((Integer) list.get(i9)).intValue());
                }
                rVar.X(i8);
                while (i7 < list.size()) {
                    rVar.Q(((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                rVar.P(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
    }

    public static void t(int i6, List list, X x6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            r rVar = (r) x6.f19015a;
            int i7 = 0;
            if (z3) {
                rVar.V(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    i8 += r.E(((Long) list.get(i9)).longValue());
                }
                rVar.X(i8);
                while (i7 < list.size()) {
                    rVar.Z(((Long) list.get(i7)).longValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                rVar.Y(((Long) list.get(i7)).longValue(), i6);
                i7++;
            }
        }
    }

    public static void u(int i6, List list, X x6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            r rVar = (r) x6.f19015a;
            int i7 = 0;
            if (z3) {
                rVar.V(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Integer) list.get(i9)).getClass();
                    Logger logger = r.f19112d;
                    i8 += 4;
                }
                rVar.X(i8);
                while (i7 < list.size()) {
                    rVar.M(((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                rVar.L(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
    }

    public static void v(int i6, List list, X x6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            r rVar = (r) x6.f19015a;
            int i7 = 0;
            if (z3) {
                rVar.V(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Long) list.get(i9)).getClass();
                    Logger logger = r.f19112d;
                    i8 += 8;
                }
                rVar.X(i8);
                while (i7 < list.size()) {
                    rVar.O(((Long) list.get(i7)).longValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                rVar.N(((Long) list.get(i7)).longValue(), i6);
                i7++;
            }
        }
    }

    public static void w(int i6, List list, X x6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            r rVar = (r) x6.f19015a;
            int i7 = 0;
            if (z3) {
                rVar.V(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    int intValue = ((Integer) list.get(i9)).intValue();
                    i8 += r.D((intValue >> 31) ^ (intValue << 1));
                }
                rVar.X(i8);
                while (i7 < list.size()) {
                    int intValue2 = ((Integer) list.get(i7)).intValue();
                    rVar.X((intValue2 >> 31) ^ (intValue2 << 1));
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                int intValue3 = ((Integer) list.get(i7)).intValue();
                rVar.W(i6, (intValue3 >> 31) ^ (intValue3 << 1));
                i7++;
            }
        }
    }

    public static void x(int i6, List list, X x6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            r rVar = (r) x6.f19015a;
            int i7 = 0;
            if (z3) {
                rVar.V(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    long longValue = ((Long) list.get(i9)).longValue();
                    i8 += r.E((longValue >> 63) ^ (longValue << 1));
                }
                rVar.X(i8);
                while (i7 < list.size()) {
                    long longValue2 = ((Long) list.get(i7)).longValue();
                    rVar.Z((longValue2 >> 63) ^ (longValue2 << 1));
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                long longValue3 = ((Long) list.get(i7)).longValue();
                rVar.Y((longValue3 >> 63) ^ (longValue3 << 1), i6);
                i7++;
            }
        }
    }

    public static void y(int i6, List list, X x6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            r rVar = (r) x6.f19015a;
            int i7 = 0;
            if (z3) {
                rVar.V(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    i8 += r.D(((Integer) list.get(i9)).intValue());
                }
                rVar.X(i8);
                while (i7 < list.size()) {
                    rVar.X(((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                rVar.W(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
    }

    public static void z(int i6, List list, X x6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            r rVar = (r) x6.f19015a;
            int i7 = 0;
            if (z3) {
                rVar.V(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    i8 += r.E(((Long) list.get(i9)).longValue());
                }
                rVar.X(i8);
                while (i7 < list.size()) {
                    rVar.Z(((Long) list.get(i7)).longValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                rVar.Y(((Long) list.get(i7)).longValue(), i6);
                i7++;
            }
        }
    }

    public static Object j(Object obj, int i6, List list, Object obj2, C0 c02) {
        return obj2;
    }
}
