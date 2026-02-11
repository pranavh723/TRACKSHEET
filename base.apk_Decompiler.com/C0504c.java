package a5;

import A.d;
import Y0.P;
import Z4.f;
import Z4.j;
import com.google.android.gms.internal.measurement.C2051g2;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import n5.h;

/* renamed from: a5.c  reason: case insensitive filesystem */
public final class C0504c extends f implements RandomAccess, Serializable {

    /* renamed from: u  reason: collision with root package name */
    public static final C0504c f7261u;

    /* renamed from: r  reason: collision with root package name */
    public Object[] f7262r;

    /* renamed from: s  reason: collision with root package name */
    public int f7263s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f7264t;

    static {
        C0504c cVar = new C0504c(0);
        cVar.f7264t = true;
        f7261u = cVar;
    }

    public C0504c(int i6) {
        if (i6 >= 0) {
            this.f7262r = new Object[i6];
            return;
        }
        throw new IllegalArgumentException("capacity must be non-negative.");
    }

    public final boolean add(Object obj) {
        j();
        int i6 = this.f7263s;
        this.modCount++;
        k(i6, 1);
        this.f7262r[i6] = obj;
        return true;
    }

    public final boolean addAll(Collection collection) {
        h.e("elements", collection);
        j();
        int size = collection.size();
        g(this.f7263s, collection, size);
        return size > 0;
    }

    public final int b() {
        return this.f7263s;
    }

    public final Object c(int i6) {
        j();
        int i7 = this.f7263s;
        if (i6 >= 0 && i6 < i7) {
            return l(i6);
        }
        throw new IndexOutOfBoundsException(d.g(i6, i7, "index: ", ", size: "));
    }

    public final void clear() {
        j();
        n(0, this.f7263s);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            if (C2051g2.a(this.f7262r, 0, this.f7263s, (List) obj)) {
                return true;
            }
        }
        return false;
    }

    public final void g(int i6, Collection collection, int i7) {
        this.modCount++;
        k(i6, i7);
        Iterator it = collection.iterator();
        for (int i8 = 0; i8 < i7; i8++) {
            this.f7262r[i6 + i8] = it.next();
        }
    }

    public final Object get(int i6) {
        int i7 = this.f7263s;
        if (i6 >= 0 && i6 < i7) {
            return this.f7262r[i6];
        }
        throw new IndexOutOfBoundsException(d.g(i6, i7, "index: ", ", size: "));
    }

    public final void h(int i6, Object obj) {
        this.modCount++;
        k(i6, 1);
        this.f7262r[i6] = obj;
    }

    public final int hashCode() {
        int i6;
        Object[] objArr = this.f7262r;
        int i7 = this.f7263s;
        int i8 = 1;
        for (int i9 = 0; i9 < i7; i9++) {
            Object obj = objArr[i9];
            int i10 = i8 * 31;
            if (obj != null) {
                i6 = obj.hashCode();
            } else {
                i6 = 0;
            }
            i8 = i10 + i6;
        }
        return i8;
    }

    public final int indexOf(Object obj) {
        for (int i6 = 0; i6 < this.f7263s; i6++) {
            if (h.a(this.f7262r[i6], obj)) {
                return i6;
            }
        }
        return -1;
    }

    public final boolean isEmpty() {
        if (this.f7263s == 0) {
            return true;
        }
        return false;
    }

    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j() {
        if (this.f7264t) {
            throw new UnsupportedOperationException();
        }
    }

    public final void k(int i6, int i7) {
        int i8 = this.f7263s + i7;
        if (i8 >= 0) {
            Object[] objArr = this.f7262r;
            if (i8 > objArr.length) {
                int length = objArr.length;
                int i9 = length + (length >> 1);
                if (i9 - i8 < 0) {
                    i9 = i8;
                }
                if (i9 - 2147483639 > 0) {
                    if (i8 > 2147483639) {
                        i9 = Integer.MAX_VALUE;
                    } else {
                        i9 = 2147483639;
                    }
                }
                Object[] copyOf = Arrays.copyOf(objArr, i9);
                h.d("copyOf(...)", copyOf);
                this.f7262r = copyOf;
            }
            Object[] objArr2 = this.f7262r;
            j.B(i6 + i7, i6, this.f7263s, objArr2, objArr2);
            this.f7263s += i7;
            return;
        }
        throw new OutOfMemoryError();
    }

    public final Object l(int i6) {
        this.modCount++;
        Object[] objArr = this.f7262r;
        Object obj = objArr[i6];
        j.B(i6, i6 + 1, this.f7263s, objArr, objArr);
        Object[] objArr2 = this.f7262r;
        h.e("<this>", objArr2);
        objArr2[this.f7263s - 1] = null;
        this.f7263s--;
        return obj;
    }

    public final int lastIndexOf(Object obj) {
        for (int i6 = this.f7263s - 1; i6 >= 0; i6--) {
            if (h.a(this.f7262r[i6], obj)) {
                return i6;
            }
        }
        return -1;
    }

    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public final void n(int i6, int i7) {
        if (i7 > 0) {
            this.modCount++;
        }
        Object[] objArr = this.f7262r;
        j.B(i6, i6 + i7, this.f7263s, objArr, objArr);
        Object[] objArr2 = this.f7262r;
        int i8 = this.f7263s;
        C2051g2.r(objArr2, i8 - i7, i8);
        this.f7263s -= i7;
    }

    public final int p(int i6, int i7, Collection collection, boolean z3) {
        int i8 = 0;
        int i9 = 0;
        while (i8 < i7) {
            int i10 = i6 + i8;
            if (collection.contains(this.f7262r[i10]) == z3) {
                Object[] objArr = this.f7262r;
                i8++;
                objArr[i9 + i6] = objArr[i10];
                i9++;
            } else {
                i8++;
            }
        }
        int i11 = i7 - i9;
        Object[] objArr2 = this.f7262r;
        j.B(i6 + i9, i7 + i6, this.f7263s, objArr2, objArr2);
        Object[] objArr3 = this.f7262r;
        int i12 = this.f7263s;
        C2051g2.r(objArr3, i12 - i11, i12);
        if (i11 > 0) {
            this.modCount++;
        }
        this.f7263s -= i11;
        return i11;
    }

    public final boolean remove(Object obj) {
        j();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            c(indexOf);
        }
        if (indexOf >= 0) {
            return true;
        }
        return false;
    }

    public final boolean removeAll(Collection collection) {
        h.e("elements", collection);
        j();
        if (p(0, this.f7263s, collection, false) > 0) {
            return true;
        }
        return false;
    }

    public final boolean retainAll(Collection collection) {
        h.e("elements", collection);
        j();
        if (p(0, this.f7263s, collection, true) > 0) {
            return true;
        }
        return false;
    }

    public final Object set(int i6, Object obj) {
        j();
        int i7 = this.f7263s;
        if (i6 < 0 || i6 >= i7) {
            throw new IndexOutOfBoundsException(d.g(i6, i7, "index: ", ", size: "));
        }
        Object[] objArr = this.f7262r;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        return obj2;
    }

    public final List subList(int i6, int i7) {
        P.e(i6, i7, this.f7263s);
        return new C0503b(this.f7262r, i6, i7 - i6, (C0503b) null, this);
    }

    public final Object[] toArray(Object[] objArr) {
        h.e("array", objArr);
        int length = objArr.length;
        int i6 = this.f7263s;
        if (length < i6) {
            Object[] copyOfRange = Arrays.copyOfRange(this.f7262r, 0, i6, objArr.getClass());
            h.d("copyOfRange(...)", copyOfRange);
            return copyOfRange;
        }
        j.B(0, 0, i6, this.f7262r, objArr);
        int i7 = this.f7263s;
        if (i7 < objArr.length) {
            objArr[i7] = null;
        }
        return objArr;
    }

    public final String toString() {
        return C2051g2.b(this.f7262r, 0, this.f7263s, this);
    }

    public final ListIterator listIterator(int i6) {
        int i7 = this.f7263s;
        if (i6 >= 0 && i6 <= i7) {
            return new C0502a(this, i6);
        }
        throw new IndexOutOfBoundsException(d.g(i6, i7, "index: ", ", size: "));
    }

    public final boolean addAll(int i6, Collection collection) {
        h.e("elements", collection);
        j();
        int i7 = this.f7263s;
        if (i6 < 0 || i6 > i7) {
            throw new IndexOutOfBoundsException(d.g(i6, i7, "index: ", ", size: "));
        }
        int size = collection.size();
        g(i6, collection, size);
        return size > 0;
    }

    public final void add(int i6, Object obj) {
        j();
        int i7 = this.f7263s;
        if (i6 < 0 || i6 > i7) {
            throw new IndexOutOfBoundsException(d.g(i6, i7, "index: ", ", size: "));
        }
        this.modCount++;
        k(i6, 1);
        this.f7262r[i6] = obj;
    }

    public final Object[] toArray() {
        return j.D(this.f7262r, 0, this.f7263s);
    }
}
