package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.fC  reason: case insensitive filesystem */
public abstract class C1110fC {

    /* renamed from: a  reason: collision with root package name */
    public static final C1712t1 f14118a = new C1712t1(7);

    static {
        YB yb = YB.f12805c;
    }

    public static void a(int i6, List list, Wt wt, boolean z3) {
        if (list != null && !list.isEmpty()) {
            wt.getClass();
            boolean z6 = list instanceof NB;
            int i7 = 0;
            C1591qB qBVar = (C1591qB) wt.f12653r;
            if (z6) {
                NB nb = (NB) list;
                if (z3) {
                    qBVar.j0(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < nb.f11108t; i9++) {
                        i8 += C1591qB.W(nb.c(i9));
                    }
                    qBVar.l0(i8);
                    while (i7 < nb.f11108t) {
                        qBVar.n0(nb.c(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < nb.f11108t) {
                    qBVar.m0(nb.c(i7), i6);
                    i7++;
                }
            } else if (z3) {
                qBVar.j0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    i10 += C1591qB.W(((Long) list.get(i11)).longValue());
                }
                qBVar.l0(i10);
                while (i7 < list.size()) {
                    qBVar.n0(((Long) list.get(i7)).longValue());
                    i7++;
                }
            } else {
                while (i7 < list.size()) {
                    qBVar.m0(((Long) list.get(i7)).longValue(), i6);
                    i7++;
                }
            }
        }
    }

    public static void b(int i6, List list, Wt wt, boolean z3) {
        if (list != null && !list.isEmpty()) {
            wt.getClass();
            boolean z6 = list instanceof C1986zB;
            int i7 = 0;
            C1591qB qBVar = (C1591qB) wt.f12653r;
            if (z6) {
                C1986zB zBVar = (C1986zB) list;
                if (z3) {
                    qBVar.j0(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < zBVar.f17994t; i9++) {
                        zBVar.c(i9);
                        i8 += 4;
                    }
                    qBVar.l0(i8);
                    while (i7 < zBVar.f17994t) {
                        qBVar.c0(zBVar.c(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < zBVar.f17994t) {
                    qBVar.b0(i6, zBVar.c(i7));
                    i7++;
                }
            } else if (z3) {
                qBVar.j0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Integer) list.get(i11)).getClass();
                    i10 += 4;
                }
                qBVar.l0(i10);
                while (i7 < list.size()) {
                    qBVar.c0(((Integer) list.get(i7)).intValue());
                    i7++;
                }
            } else {
                while (i7 < list.size()) {
                    qBVar.b0(i6, ((Integer) list.get(i7)).intValue());
                    i7++;
                }
            }
        }
    }

    public static void c(int i6, List list, Wt wt, boolean z3) {
        if (list != null && !list.isEmpty()) {
            wt.getClass();
            boolean z6 = list instanceof NB;
            int i7 = 0;
            C1591qB qBVar = (C1591qB) wt.f12653r;
            if (z6) {
                NB nb = (NB) list;
                if (z3) {
                    qBVar.j0(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < nb.f11108t; i9++) {
                        nb.c(i9);
                        i8 += 8;
                    }
                    qBVar.l0(i8);
                    while (i7 < nb.f11108t) {
                        qBVar.e0(nb.c(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < nb.f11108t) {
                    qBVar.d0(nb.c(i7), i6);
                    i7++;
                }
            } else if (z3) {
                qBVar.j0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Long) list.get(i11)).getClass();
                    i10 += 8;
                }
                qBVar.l0(i10);
                while (i7 < list.size()) {
                    qBVar.e0(((Long) list.get(i7)).longValue());
                    i7++;
                }
            } else {
                while (i7 < list.size()) {
                    qBVar.d0(((Long) list.get(i7)).longValue(), i6);
                    i7++;
                }
            }
        }
    }

    public static void d(int i6, List list, Wt wt, boolean z3) {
        if (list != null && !list.isEmpty()) {
            wt.getClass();
            boolean z6 = list instanceof C1986zB;
            int i7 = 0;
            C1591qB qBVar = (C1591qB) wt.f12653r;
            if (z6) {
                C1986zB zBVar = (C1986zB) list;
                if (z3) {
                    qBVar.j0(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < zBVar.f17994t; i9++) {
                        int c2 = zBVar.c(i9);
                        i8 += C1591qB.V((c2 >> 31) ^ (c2 + c2));
                    }
                    qBVar.l0(i8);
                    while (i7 < zBVar.f17994t) {
                        int c6 = zBVar.c(i7);
                        qBVar.l0((c6 >> 31) ^ (c6 + c6));
                        i7++;
                    }
                    return;
                }
                while (i7 < zBVar.f17994t) {
                    int c7 = zBVar.c(i7);
                    qBVar.k0(i6, (c7 >> 31) ^ (c7 + c7));
                    i7++;
                }
            } else if (z3) {
                qBVar.j0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    int intValue = ((Integer) list.get(i11)).intValue();
                    i10 += C1591qB.V((intValue >> 31) ^ (intValue + intValue));
                }
                qBVar.l0(i10);
                while (i7 < list.size()) {
                    int intValue2 = ((Integer) list.get(i7)).intValue();
                    qBVar.l0((intValue2 >> 31) ^ (intValue2 + intValue2));
                    i7++;
                }
            } else {
                while (i7 < list.size()) {
                    int intValue3 = ((Integer) list.get(i7)).intValue();
                    qBVar.k0(i6, (intValue3 >> 31) ^ (intValue3 + intValue3));
                    i7++;
                }
            }
        }
    }

    public static void e(int i6, List list, Wt wt, boolean z3) {
        if (list != null && !list.isEmpty()) {
            wt.getClass();
            boolean z6 = list instanceof NB;
            int i7 = 0;
            C1591qB qBVar = (C1591qB) wt.f12653r;
            if (z6) {
                NB nb = (NB) list;
                if (z3) {
                    qBVar.j0(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < nb.f11108t; i9++) {
                        long c2 = nb.c(i9);
                        i8 += C1591qB.W((c2 >> 63) ^ (c2 + c2));
                    }
                    qBVar.l0(i8);
                    while (i7 < nb.f11108t) {
                        long c6 = nb.c(i7);
                        qBVar.n0((c6 >> 63) ^ (c6 + c6));
                        i7++;
                    }
                    return;
                }
                while (i7 < nb.f11108t) {
                    long c7 = nb.c(i7);
                    qBVar.m0((c7 >> 63) ^ (c7 + c7), i6);
                    i7++;
                }
            } else if (z3) {
                qBVar.j0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    long longValue = ((Long) list.get(i11)).longValue();
                    i10 += C1591qB.W((longValue >> 63) ^ (longValue + longValue));
                }
                qBVar.l0(i10);
                while (i7 < list.size()) {
                    long longValue2 = ((Long) list.get(i7)).longValue();
                    qBVar.n0((longValue2 >> 63) ^ (longValue2 + longValue2));
                    i7++;
                }
            } else {
                while (i7 < list.size()) {
                    long longValue3 = ((Long) list.get(i7)).longValue();
                    qBVar.m0((longValue3 >> 63) ^ (longValue3 + longValue3), i6);
                    i7++;
                }
            }
        }
    }

    public static void f(int i6, List list, Wt wt, boolean z3) {
        if (list != null && !list.isEmpty()) {
            wt.getClass();
            boolean z6 = list instanceof C1986zB;
            int i7 = 0;
            C1591qB qBVar = (C1591qB) wt.f12653r;
            if (z6) {
                C1986zB zBVar = (C1986zB) list;
                if (z3) {
                    qBVar.j0(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < zBVar.f17994t; i9++) {
                        i8 += C1591qB.V(zBVar.c(i9));
                    }
                    qBVar.l0(i8);
                    while (i7 < zBVar.f17994t) {
                        qBVar.l0(zBVar.c(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < zBVar.f17994t) {
                    qBVar.k0(i6, zBVar.c(i7));
                    i7++;
                }
            } else if (z3) {
                qBVar.j0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    i10 += C1591qB.V(((Integer) list.get(i11)).intValue());
                }
                qBVar.l0(i10);
                while (i7 < list.size()) {
                    qBVar.l0(((Integer) list.get(i7)).intValue());
                    i7++;
                }
            } else {
                while (i7 < list.size()) {
                    qBVar.k0(i6, ((Integer) list.get(i7)).intValue());
                    i7++;
                }
            }
        }
    }

    public static void g(int i6, List list, Wt wt, boolean z3) {
        if (list != null && !list.isEmpty()) {
            wt.getClass();
            boolean z6 = list instanceof NB;
            int i7 = 0;
            C1591qB qBVar = (C1591qB) wt.f12653r;
            if (z6) {
                NB nb = (NB) list;
                if (z3) {
                    qBVar.j0(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < nb.f11108t; i9++) {
                        i8 += C1591qB.W(nb.c(i9));
                    }
                    qBVar.l0(i8);
                    while (i7 < nb.f11108t) {
                        qBVar.n0(nb.c(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < nb.f11108t) {
                    qBVar.m0(nb.c(i7), i6);
                    i7++;
                }
            } else if (z3) {
                qBVar.j0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    i10 += C1591qB.W(((Long) list.get(i11)).longValue());
                }
                qBVar.l0(i10);
                while (i7 < list.size()) {
                    qBVar.n0(((Long) list.get(i7)).longValue());
                    i7++;
                }
            } else {
                while (i7 < list.size()) {
                    qBVar.m0(((Long) list.get(i7)).longValue(), i6);
                    i7++;
                }
            }
        }
    }

    public static boolean h(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || !obj.equals(obj2)) {
            return false;
        }
        return true;
    }

    public static int i(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1986zB) {
            C1986zB zBVar = (C1986zB) list;
            int i7 = 0;
            while (i6 < size) {
                i7 += C1591qB.W((long) zBVar.c(i6));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            i8 += C1591qB.W((long) ((Integer) list.get(i6)).intValue());
            i6++;
        }
        return i8;
    }

    public static int j(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C1591qB.V(i6 << 3) + 4) * size;
    }

    public static int k(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C1591qB.V(i6 << 3) + 8) * size;
    }

    public static int l(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1986zB) {
            C1986zB zBVar = (C1986zB) list;
            int i7 = 0;
            while (i6 < size) {
                i7 += C1591qB.W((long) zBVar.c(i6));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            i8 += C1591qB.W((long) ((Integer) list.get(i6)).intValue());
            i6++;
        }
        return i8;
    }

    public static int m(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof NB) {
            NB nb = (NB) list;
            int i7 = 0;
            while (i6 < size) {
                i7 += C1591qB.W(nb.c(i6));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            i8 += C1591qB.W(((Long) list.get(i6)).longValue());
            i6++;
        }
        return i8;
    }

    public static int n(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1986zB) {
            C1986zB zBVar = (C1986zB) list;
            int i7 = 0;
            while (i6 < size) {
                int c2 = zBVar.c(i6);
                i7 += C1591qB.V((c2 >> 31) ^ (c2 + c2));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            int intValue = ((Integer) list.get(i6)).intValue();
            i8 += C1591qB.V((intValue >> 31) ^ (intValue + intValue));
            i6++;
        }
        return i8;
    }

    public static int o(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof NB) {
            NB nb = (NB) list;
            int i7 = 0;
            while (i6 < size) {
                long c2 = nb.c(i6);
                i7 += C1591qB.W((c2 >> 63) ^ (c2 + c2));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            long longValue = ((Long) list.get(i6)).longValue();
            i8 += C1591qB.W((longValue >> 63) ^ (longValue + longValue));
            i6++;
        }
        return i8;
    }

    public static int p(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1986zB) {
            C1986zB zBVar = (C1986zB) list;
            int i7 = 0;
            while (i6 < size) {
                i7 += C1591qB.V(zBVar.c(i6));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            i8 += C1591qB.V(((Integer) list.get(i6)).intValue());
            i6++;
        }
        return i8;
    }

    public static int q(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof NB) {
            NB nb = (NB) list;
            int i7 = 0;
            while (i6 < size) {
                i7 += C1591qB.W(nb.c(i6));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            i8 += C1591qB.W(((Long) list.get(i6)).longValue());
            i6++;
        }
        return i8;
    }

    public static Object r(Object obj, int i6, FB fb, BB bb, Object obj2, C1712t1 t1Var) {
        if (bb == null) {
            return obj2;
        }
        if (fb != null) {
            int size = fb.size();
            int i7 = 0;
            for (int i8 = 0; i8 < size; i8++) {
                Integer num = (Integer) fb.get(i8);
                int intValue = num.intValue();
                if (bb.a(intValue)) {
                    if (i8 != i7) {
                        fb.set(i7, num);
                    }
                    i7++;
                } else {
                    if (obj2 == null) {
                        t1Var.getClass();
                        obj2 = C1712t1.p(obj);
                    }
                    t1Var.getClass();
                    ((C1198hC) obj2).c(i6 << 3, Long.valueOf((long) intValue));
                }
            }
            if (i7 != size) {
                fb.subList(i7, size).clear();
            }
            return obj2;
        }
        Iterator it = fb.iterator();
        while (it.hasNext()) {
            int intValue2 = ((Integer) it.next()).intValue();
            if (!bb.a(intValue2)) {
                if (obj2 == null) {
                    t1Var.getClass();
                    obj2 = C1712t1.p(obj);
                }
                t1Var.getClass();
                ((C1198hC) obj2).c(i6 << 3, Long.valueOf((long) intValue2));
                it.remove();
            }
        }
        return obj2;
    }

    public static void s(Object obj, Object obj2) {
        C1942yB yBVar = (C1942yB) obj;
        C1198hC hCVar = yBVar.zzt;
        C1198hC hCVar2 = ((C1942yB) obj2).zzt;
        C1198hC hCVar3 = C1198hC.f14393f;
        if (!hCVar3.equals(hCVar2)) {
            if (hCVar3.equals(hCVar)) {
                int i6 = hCVar.f14394a + hCVar2.f14394a;
                int[] copyOf = Arrays.copyOf(hCVar.f14395b, i6);
                System.arraycopy(hCVar2.f14395b, 0, copyOf, hCVar.f14394a, hCVar2.f14394a);
                Object[] copyOf2 = Arrays.copyOf(hCVar.f14396c, i6);
                System.arraycopy(hCVar2.f14396c, 0, copyOf2, hCVar.f14394a, hCVar2.f14394a);
                hCVar = new C1198hC(i6, copyOf, copyOf2, true);
            } else {
                hCVar.getClass();
                if (!hCVar2.equals(hCVar3)) {
                    if (hCVar.f14398e) {
                        int i7 = hCVar.f14394a + hCVar2.f14394a;
                        hCVar.e(i7);
                        System.arraycopy(hCVar2.f14395b, 0, hCVar.f14395b, hCVar.f14394a, hCVar2.f14394a);
                        System.arraycopy(hCVar2.f14396c, 0, hCVar.f14396c, hCVar.f14394a, hCVar2.f14394a);
                        hCVar.f14394a = i7;
                    } else {
                        throw new UnsupportedOperationException();
                    }
                }
            }
        }
        yBVar.zzt = hCVar;
    }

    public static void t(int i6, List list, Wt wt, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C1591qB qBVar = (C1591qB) wt.f12653r;
            int i7 = 0;
            if (z3) {
                qBVar.j0(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Boolean) list.get(i9)).getClass();
                    i8++;
                }
                qBVar.l0(i8);
                while (i7 < list.size()) {
                    qBVar.Y(((Boolean) list.get(i7)).booleanValue() ? (byte) 1 : 0);
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                qBVar.Z(i6, ((Boolean) list.get(i7)).booleanValue());
                i7++;
            }
        }
    }

    public static void u(int i6, List list, Wt wt, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C1591qB qBVar = (C1591qB) wt.f12653r;
            int i7 = 0;
            if (z3) {
                qBVar.j0(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Double) list.get(i9)).getClass();
                    i8 += 8;
                }
                qBVar.l0(i8);
                while (i7 < list.size()) {
                    qBVar.e0(Double.doubleToRawLongBits(((Double) list.get(i7)).doubleValue()));
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                qBVar.d0(Double.doubleToRawLongBits(((Double) list.get(i7)).doubleValue()), i6);
                i7++;
            }
        }
    }

    public static void v(int i6, List list, Wt wt, boolean z3) {
        if (list != null && !list.isEmpty()) {
            wt.getClass();
            boolean z6 = list instanceof C1986zB;
            int i7 = 0;
            C1591qB qBVar = (C1591qB) wt.f12653r;
            if (z6) {
                C1986zB zBVar = (C1986zB) list;
                if (z3) {
                    qBVar.j0(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < zBVar.f17994t; i9++) {
                        i8 += C1591qB.W((long) zBVar.c(i9));
                    }
                    qBVar.l0(i8);
                    while (i7 < zBVar.f17994t) {
                        qBVar.g0(zBVar.c(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < zBVar.f17994t) {
                    qBVar.f0(i6, zBVar.c(i7));
                    i7++;
                }
            } else if (z3) {
                qBVar.j0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    i10 += C1591qB.W((long) ((Integer) list.get(i11)).intValue());
                }
                qBVar.l0(i10);
                while (i7 < list.size()) {
                    qBVar.g0(((Integer) list.get(i7)).intValue());
                    i7++;
                }
            } else {
                while (i7 < list.size()) {
                    qBVar.f0(i6, ((Integer) list.get(i7)).intValue());
                    i7++;
                }
            }
        }
    }

    public static void w(int i6, List list, Wt wt, boolean z3) {
        if (list != null && !list.isEmpty()) {
            wt.getClass();
            boolean z6 = list instanceof C1986zB;
            int i7 = 0;
            C1591qB qBVar = (C1591qB) wt.f12653r;
            if (z6) {
                C1986zB zBVar = (C1986zB) list;
                if (z3) {
                    qBVar.j0(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < zBVar.f17994t; i9++) {
                        zBVar.c(i9);
                        i8 += 4;
                    }
                    qBVar.l0(i8);
                    while (i7 < zBVar.f17994t) {
                        qBVar.c0(zBVar.c(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < zBVar.f17994t) {
                    qBVar.b0(i6, zBVar.c(i7));
                    i7++;
                }
            } else if (z3) {
                qBVar.j0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Integer) list.get(i11)).getClass();
                    i10 += 4;
                }
                qBVar.l0(i10);
                while (i7 < list.size()) {
                    qBVar.c0(((Integer) list.get(i7)).intValue());
                    i7++;
                }
            } else {
                while (i7 < list.size()) {
                    qBVar.b0(i6, ((Integer) list.get(i7)).intValue());
                    i7++;
                }
            }
        }
    }

    public static void x(int i6, List list, Wt wt, boolean z3) {
        if (list != null && !list.isEmpty()) {
            wt.getClass();
            boolean z6 = list instanceof NB;
            int i7 = 0;
            C1591qB qBVar = (C1591qB) wt.f12653r;
            if (z6) {
                NB nb = (NB) list;
                if (z3) {
                    qBVar.j0(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < nb.f11108t; i9++) {
                        nb.c(i9);
                        i8 += 8;
                    }
                    qBVar.l0(i8);
                    while (i7 < nb.f11108t) {
                        qBVar.e0(nb.c(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < nb.f11108t) {
                    qBVar.d0(nb.c(i7), i6);
                    i7++;
                }
            } else if (z3) {
                qBVar.j0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Long) list.get(i11)).getClass();
                    i10 += 8;
                }
                qBVar.l0(i10);
                while (i7 < list.size()) {
                    qBVar.e0(((Long) list.get(i7)).longValue());
                    i7++;
                }
            } else {
                while (i7 < list.size()) {
                    qBVar.d0(((Long) list.get(i7)).longValue(), i6);
                    i7++;
                }
            }
        }
    }

    public static void y(int i6, List list, Wt wt, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C1591qB qBVar = (C1591qB) wt.f12653r;
            int i7 = 0;
            if (z3) {
                qBVar.j0(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Float) list.get(i9)).getClass();
                    i8 += 4;
                }
                qBVar.l0(i8);
                while (i7 < list.size()) {
                    qBVar.c0(Float.floatToRawIntBits(((Float) list.get(i7)).floatValue()));
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                qBVar.b0(i6, Float.floatToRawIntBits(((Float) list.get(i7)).floatValue()));
                i7++;
            }
        }
    }

    public static void z(int i6, List list, Wt wt, boolean z3) {
        if (list != null && !list.isEmpty()) {
            wt.getClass();
            boolean z6 = list instanceof C1986zB;
            int i7 = 0;
            C1591qB qBVar = (C1591qB) wt.f12653r;
            if (z6) {
                C1986zB zBVar = (C1986zB) list;
                if (z3) {
                    qBVar.j0(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < zBVar.f17994t; i9++) {
                        i8 += C1591qB.W((long) zBVar.c(i9));
                    }
                    qBVar.l0(i8);
                    while (i7 < zBVar.f17994t) {
                        qBVar.g0(zBVar.c(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < zBVar.f17994t) {
                    qBVar.f0(i6, zBVar.c(i7));
                    i7++;
                }
            } else if (z3) {
                qBVar.j0(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    i10 += C1591qB.W((long) ((Integer) list.get(i11)).intValue());
                }
                qBVar.l0(i10);
                while (i7 < list.size()) {
                    qBVar.g0(((Integer) list.get(i7)).intValue());
                    i7++;
                }
            } else {
                while (i7 < list.size()) {
                    qBVar.f0(i6, ((Integer) list.get(i7)).intValue());
                    i7++;
                }
            }
        }
    }
}
