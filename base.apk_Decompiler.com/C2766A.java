package w2;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: w2.A  reason: case insensitive filesystem */
public abstract class C2766A extends x implements List, RandomAccess {

    /* renamed from: s  reason: collision with root package name */
    public static final y f22144s = new y(D.f22148v, 0);

    public final void add(int i6, Object obj) {
        throw new UnsupportedOperationException();
    }

    public final boolean addAll(int i6, Collection collection) {
        throw new UnsupportedOperationException();
    }

    public int b(Object[] objArr) {
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            objArr[i6] = get(i6);
        }
        return size;
    }

    public final boolean contains(Object obj) {
        if (indexOf(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        Object next;
        Object next2;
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
                        Object obj2 = get(i6);
                        Object obj3 = list.get(i6);
                        if (obj2 == obj3 || (obj2 != null && obj2.equals(obj3))) {
                            i6++;
                        }
                    }
                    return true;
                }
                y j = listIterator(0);
                Iterator it = list.iterator();
                while (true) {
                    if (j.hasNext()) {
                        if (!it.hasNext() || ((next = j.next()) != (next2 = it.next()) && (next == null || !next.equals(next2)))) {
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

    /* renamed from: h */
    public C2766A subList(int i6, int i7) {
        v.e(i6, i7, size());
        int i8 = i7 - i6;
        if (i8 == size()) {
            return this;
        }
        if (i8 == 0) {
            return D.f22148v;
        }
        return new z(this, i6, i8);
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

    /* renamed from: j */
    public final y listIterator(int i6) {
        int size = size();
        if (i6 < 0 || i6 > size) {
            throw new IndexOutOfBoundsException(v.f(i6, "index", size));
        } else if (isEmpty()) {
            return f22144s;
        } else {
            return new y(this, i6);
        }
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
}
