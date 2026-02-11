package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

public abstract class Mu extends Hu implements List, RandomAccess {

    /* renamed from: s  reason: collision with root package name */
    public static final Ku f10874s = new Ku(C0960bv.f13573v, 0);

    public static C0960bv n(int i6, Object[] objArr) {
        if (i6 == 0) {
            return C0960bv.f13573v;
        }
        return new C0960bv(i6, objArr);
    }

    public static Mu p(Collection collection) {
        if (collection instanceof Hu) {
            Mu g6 = ((Hu) collection).g();
            if (!g6.j()) {
                return g6;
            }
            Object[] array = g6.toArray(Hu.f10227r);
            return n(array.length, array);
        }
        Object[] array2 = collection.toArray();
        int length = array2.length;
        J7.B(length, array2);
        return n(length, array2);
    }

    public static C0960bv q(Object[] objArr) {
        if (objArr.length == 0) {
            return C0960bv.f13573v;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        int length = objArr2.length;
        J7.B(length, objArr2);
        return n(length, objArr2);
    }

    public static C0960bv r(Object obj) {
        Object[] objArr = {obj};
        J7.B(1, objArr);
        return n(1, objArr);
    }

    public static C0960bv s(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        J7.B(2, objArr);
        return n(2, objArr);
    }

    public static C0960bv t(Long l5, Long l6, Long l7, Long l8, Long l9) {
        Object[] objArr = {l5, l6, l7, l8, l9};
        J7.B(5, objArr);
        return n(5, objArr);
    }

    public static C0960bv u(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object... objArr) {
        Object[] objArr2 = objArr;
        int length = objArr2.length;
        int i6 = length + 12;
        Object[] objArr3 = new Object[i6];
        objArr3[0] = obj;
        objArr3[1] = obj2;
        objArr3[2] = obj3;
        objArr3[3] = obj4;
        objArr3[4] = obj5;
        objArr3[5] = obj6;
        objArr3[6] = obj7;
        objArr3[7] = obj8;
        objArr3[8] = obj9;
        objArr3[9] = obj10;
        objArr3[10] = obj11;
        objArr3[11] = obj12;
        System.arraycopy(objArr2, 0, objArr3, 12, length);
        J7.B(i6, objArr3);
        return n(i6, objArr3);
    }

    public final void add(int i6, Object obj) {
        throw new UnsupportedOperationException();
    }

    public final boolean addAll(int i6, Collection collection) {
        throw new UnsupportedOperationException();
    }

    public int b(int i6, Object[] objArr) {
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            objArr[i6 + i7] = get(i7);
        }
        return i6 + size;
    }

    public final boolean contains(Object obj) {
        if (indexOf(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    int i6 = 0;
                    while (i6 < size) {
                        if (J7.r(get(i6), list.get(i6))) {
                            i6++;
                        }
                    }
                    return true;
                }
                Ku v6 = listIterator(0);
                Iterator it = list.iterator();
                while (true) {
                    if (v6.hasNext()) {
                        if (it.hasNext()) {
                            if (!J7.r(v6.next(), it.next())) {
                                break;
                            }
                        } else {
                            break;
                        }
                    } else if (!it.hasNext()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final Mu g() {
        return this;
    }

    public final C1618qv h() {
        return listIterator(0);
    }

    public final int hashCode() {
        int size = size();
        int i6 = 1;
        for (int i7 = 0; i7 < size; i7++) {
            i6 = (i6 * 31) + get(i7).hashCode();
        }
        return i6;
    }

    public final int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            if (obj.equals(get(i6))) {
                return i6;
            }
        }
        return -1;
    }

    public final /* synthetic */ Iterator iterator() {
        return listIterator(0);
    }

    /* renamed from: l */
    public Mu subList(int i6, int i7) {
        I7.Q(i6, i7, size());
        int i8 = i7 - i6;
        if (i8 == size()) {
            return this;
        }
        if (i8 == 0) {
            return C0960bv.f13573v;
        }
        return new Lu(this, i6, i8);
    }

    public final int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    public final /* synthetic */ ListIterator listIterator() {
        return listIterator(0);
    }

    public final Object remove(int i6) {
        throw new UnsupportedOperationException();
    }

    public final Object set(int i6, Object obj) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: v */
    public final Ku listIterator(int i6) {
        I7.x(i6, size());
        if (isEmpty()) {
            return f10874s;
        }
        return new Ku(this, i6);
    }
}
