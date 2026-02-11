package a5;

import A.d;
import Y0.P;
import Z4.f;
import Z4.j;
import com.google.android.gms.internal.measurement.C2051g2;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import n5.h;

/* renamed from: a5.b  reason: case insensitive filesystem */
public final class C0503b extends f implements RandomAccess, Serializable {

    /* renamed from: r  reason: collision with root package name */
    public Object[] f7256r;

    /* renamed from: s  reason: collision with root package name */
    public final int f7257s;

    /* renamed from: t  reason: collision with root package name */
    public int f7258t;

    /* renamed from: u  reason: collision with root package name */
    public final C0503b f7259u;

    /* renamed from: v  reason: collision with root package name */
    public final C0504c f7260v;

    public C0503b(Object[] objArr, int i6, int i7, C0503b bVar, C0504c cVar) {
        h.e("backing", objArr);
        h.e("root", cVar);
        this.f7256r = objArr;
        this.f7257s = i6;
        this.f7258t = i7;
        this.f7259u = bVar;
        this.f7260v = cVar;
        this.modCount = cVar.modCount;
    }

    public final boolean add(Object obj) {
        k();
        j();
        h(this.f7257s + this.f7258t, obj);
        return true;
    }

    public final boolean addAll(Collection collection) {
        h.e("elements", collection);
        k();
        j();
        int size = collection.size();
        g(this.f7257s + this.f7258t, collection, size);
        return size > 0;
    }

    public final int b() {
        j();
        return this.f7258t;
    }

    public final Object c(int i6) {
        k();
        j();
        int i7 = this.f7258t;
        if (i6 >= 0 && i6 < i7) {
            return l(this.f7257s + i6);
        }
        throw new IndexOutOfBoundsException(d.g(i6, i7, "index: ", ", size: "));
    }

    public final void clear() {
        k();
        j();
        n(this.f7257s, this.f7258t);
    }

    public final boolean equals(Object obj) {
        j();
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        if (C2051g2.a(this.f7256r, this.f7257s, this.f7258t, (List) obj)) {
            return true;
        }
        return false;
    }

    public final void g(int i6, Collection collection, int i7) {
        this.modCount++;
        C0504c cVar = this.f7260v;
        C0503b bVar = this.f7259u;
        if (bVar != null) {
            bVar.g(i6, collection, i7);
        } else {
            C0504c cVar2 = C0504c.f7261u;
            cVar.g(i6, collection, i7);
        }
        this.f7256r = cVar.f7262r;
        this.f7258t += i7;
    }

    public final Object get(int i6) {
        j();
        int i7 = this.f7258t;
        if (i6 >= 0 && i6 < i7) {
            return this.f7256r[this.f7257s + i6];
        }
        throw new IndexOutOfBoundsException(d.g(i6, i7, "index: ", ", size: "));
    }

    public final void h(int i6, Object obj) {
        this.modCount++;
        C0504c cVar = this.f7260v;
        C0503b bVar = this.f7259u;
        if (bVar != null) {
            bVar.h(i6, obj);
        } else {
            C0504c cVar2 = C0504c.f7261u;
            cVar.h(i6, obj);
        }
        this.f7256r = cVar.f7262r;
        this.f7258t++;
    }

    public final int hashCode() {
        int i6;
        j();
        Object[] objArr = this.f7256r;
        int i7 = this.f7258t;
        int i8 = 1;
        for (int i9 = 0; i9 < i7; i9++) {
            Object obj = objArr[this.f7257s + i9];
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
        j();
        for (int i6 = 0; i6 < this.f7258t; i6++) {
            if (h.a(this.f7256r[this.f7257s + i6], obj)) {
                return i6;
            }
        }
        return -1;
    }

    public final boolean isEmpty() {
        j();
        if (this.f7258t == 0) {
            return true;
        }
        return false;
    }

    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j() {
        if (this.f7260v.modCount != this.modCount) {
            throw new ConcurrentModificationException();
        }
    }

    public final void k() {
        if (this.f7260v.f7264t) {
            throw new UnsupportedOperationException();
        }
    }

    public final Object l(int i6) {
        Object obj;
        this.modCount++;
        C0503b bVar = this.f7259u;
        if (bVar != null) {
            obj = bVar.l(i6);
        } else {
            C0504c cVar = C0504c.f7261u;
            obj = this.f7260v.l(i6);
        }
        this.f7258t--;
        return obj;
    }

    public final int lastIndexOf(Object obj) {
        j();
        for (int i6 = this.f7258t - 1; i6 >= 0; i6--) {
            if (h.a(this.f7256r[this.f7257s + i6], obj)) {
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
        C0503b bVar = this.f7259u;
        if (bVar != null) {
            bVar.n(i6, i7);
        } else {
            C0504c cVar = C0504c.f7261u;
            this.f7260v.n(i6, i7);
        }
        this.f7258t -= i7;
    }

    public final int p(int i6, int i7, Collection collection, boolean z3) {
        int i8;
        C0503b bVar = this.f7259u;
        if (bVar != null) {
            i8 = bVar.p(i6, i7, collection, z3);
        } else {
            C0504c cVar = C0504c.f7261u;
            i8 = this.f7260v.p(i6, i7, collection, z3);
        }
        if (i8 > 0) {
            this.modCount++;
        }
        this.f7258t -= i8;
        return i8;
    }

    public final boolean remove(Object obj) {
        k();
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
        k();
        j();
        if (p(this.f7257s, this.f7258t, collection, false) > 0) {
            return true;
        }
        return false;
    }

    public final boolean retainAll(Collection collection) {
        h.e("elements", collection);
        k();
        j();
        if (p(this.f7257s, this.f7258t, collection, true) > 0) {
            return true;
        }
        return false;
    }

    public final Object set(int i6, Object obj) {
        k();
        j();
        int i7 = this.f7258t;
        if (i6 < 0 || i6 >= i7) {
            throw new IndexOutOfBoundsException(d.g(i6, i7, "index: ", ", size: "));
        }
        Object[] objArr = this.f7256r;
        int i8 = this.f7257s;
        Object obj2 = objArr[i8 + i6];
        objArr[i8 + i6] = obj;
        return obj2;
    }

    public final List subList(int i6, int i7) {
        P.e(i6, i7, this.f7258t);
        return new C0503b(this.f7256r, this.f7257s + i6, i7 - i6, this, this.f7260v);
    }

    public final Object[] toArray(Object[] objArr) {
        h.e("array", objArr);
        j();
        int length = objArr.length;
        int i6 = this.f7258t;
        int i7 = this.f7257s;
        if (length < i6) {
            Object[] copyOfRange = Arrays.copyOfRange(this.f7256r, i7, i6 + i7, objArr.getClass());
            h.d("copyOfRange(...)", copyOfRange);
            return copyOfRange;
        }
        j.B(0, i7, i6 + i7, this.f7256r, objArr);
        int i8 = this.f7258t;
        if (i8 < objArr.length) {
            objArr[i8] = null;
        }
        return objArr;
    }

    public final String toString() {
        j();
        return C2051g2.b(this.f7256r, this.f7257s, this.f7258t, this);
    }

    public final ListIterator listIterator(int i6) {
        j();
        int i7 = this.f7258t;
        if (i6 >= 0 && i6 <= i7) {
            return new C0502a(this, i6);
        }
        throw new IndexOutOfBoundsException(d.g(i6, i7, "index: ", ", size: "));
    }

    public final void add(int i6, Object obj) {
        k();
        j();
        int i7 = this.f7258t;
        if (i6 < 0 || i6 > i7) {
            throw new IndexOutOfBoundsException(d.g(i6, i7, "index: ", ", size: "));
        }
        h(this.f7257s + i6, obj);
    }

    public final boolean addAll(int i6, Collection collection) {
        h.e("elements", collection);
        k();
        j();
        int i7 = this.f7258t;
        if (i6 < 0 || i6 > i7) {
            throw new IndexOutOfBoundsException(d.g(i6, i7, "index: ", ", size: "));
        }
        int size = collection.size();
        g(this.f7257s + i6, collection, size);
        return size > 0;
    }

    public final Object[] toArray() {
        j();
        Object[] objArr = this.f7256r;
        int i6 = this.f7258t;
        int i7 = this.f7257s;
        return j.D(objArr, i7, i6 + i7);
    }
}
