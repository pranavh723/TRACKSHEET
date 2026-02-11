package androidx.glance.appwidget.protobuf;

import A.d;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import n.C2477s;

/* renamed from: androidx.glance.appwidget.protobuf.v  reason: case insensitive filesystem */
public final class C0588v extends C0569b implements C0589w, RandomAccess {

    /* renamed from: u  reason: collision with root package name */
    public static final C0588v f8178u = new C0588v(new int[0], 0, false);

    /* renamed from: s  reason: collision with root package name */
    public int[] f8179s;

    /* renamed from: t  reason: collision with root package name */
    public int f8180t;

    public C0588v(int[] iArr, int i6, boolean z3) {
        this.f8134r = z3;
        this.f8179s = iArr;
        this.f8180t = i6;
    }

    public final C0590x a(int i6) {
        if (i6 >= this.f8180t) {
            return new C0588v(Arrays.copyOf(this.f8179s, i6), this.f8180t, true);
        }
        throw new IllegalArgumentException();
    }

    public final void add(int i6, Object obj) {
        int i7;
        int intValue = ((Integer) obj).intValue();
        b();
        if (i6 < 0 || i6 > (i7 = this.f8180t)) {
            StringBuilder i8 = C2477s.i(i6, "Index:", ", Size:");
            i8.append(this.f8180t);
            throw new IndexOutOfBoundsException(i8.toString());
        }
        int[] iArr = this.f8179s;
        if (i7 < iArr.length) {
            System.arraycopy(iArr, i6, iArr, i6 + 1, i7 - i6);
        } else {
            int[] iArr2 = new int[d.q(i7, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i6);
            System.arraycopy(this.f8179s, i6, iArr2, i6 + 1, this.f8180t - i6);
            this.f8179s = iArr2;
        }
        this.f8179s[i6] = intValue;
        this.f8180t++;
        this.modCount++;
    }

    public final boolean addAll(Collection collection) {
        b();
        Charset charset = C0591y.f8181a;
        collection.getClass();
        if (!(collection instanceof C0588v)) {
            return super.addAll(collection);
        }
        C0588v vVar = (C0588v) collection;
        int i6 = vVar.f8180t;
        if (i6 == 0) {
            return false;
        }
        int i7 = this.f8180t;
        if (Integer.MAX_VALUE - i7 >= i6) {
            int i8 = i7 + i6;
            int[] iArr = this.f8179s;
            if (i8 > iArr.length) {
                this.f8179s = Arrays.copyOf(iArr, i8);
            }
            System.arraycopy(vVar.f8179s, 0, this.f8179s, this.f8180t, vVar.f8180t);
            this.f8180t = i8;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    public final void c(int i6) {
        b();
        int i7 = this.f8180t;
        int[] iArr = this.f8179s;
        if (i7 == iArr.length) {
            int[] iArr2 = new int[d.q(i7, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i7);
            this.f8179s = iArr2;
        }
        int[] iArr3 = this.f8179s;
        int i8 = this.f8180t;
        this.f8180t = i8 + 1;
        iArr3[i8] = i6;
    }

    public final boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0588v)) {
            return super.equals(obj);
        }
        C0588v vVar = (C0588v) obj;
        if (this.f8180t != vVar.f8180t) {
            return false;
        }
        int[] iArr = vVar.f8179s;
        for (int i6 = 0; i6 < this.f8180t; i6++) {
            if (this.f8179s[i6] != iArr[i6]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i6) {
        if (i6 < 0 || i6 >= this.f8180t) {
            StringBuilder i7 = C2477s.i(i6, "Index:", ", Size:");
            i7.append(this.f8180t);
            throw new IndexOutOfBoundsException(i7.toString());
        }
    }

    public final int g(int i6) {
        f(i6);
        return this.f8179s[i6];
    }

    public final Object get(int i6) {
        return Integer.valueOf(g(i6));
    }

    public final int hashCode() {
        int i6 = 1;
        for (int i7 = 0; i7 < this.f8180t; i7++) {
            i6 = (i6 * 31) + this.f8179s[i7];
        }
        return i6;
    }

    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i6 = this.f8180t;
        for (int i7 = 0; i7 < i6; i7++) {
            if (this.f8179s[i7] == intValue) {
                return i7;
            }
        }
        return -1;
    }

    public final Object remove(int i6) {
        b();
        f(i6);
        int[] iArr = this.f8179s;
        int i7 = iArr[i6];
        int i8 = this.f8180t;
        if (i6 < i8 - 1) {
            System.arraycopy(iArr, i6 + 1, iArr, i6, (i8 - i6) - 1);
        }
        this.f8180t--;
        this.modCount++;
        return Integer.valueOf(i7);
    }

    public final void removeRange(int i6, int i7) {
        b();
        if (i7 >= i6) {
            int[] iArr = this.f8179s;
            System.arraycopy(iArr, i7, iArr, i6, this.f8180t - i7);
            this.f8180t -= i7 - i6;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public final Object set(int i6, Object obj) {
        int intValue = ((Integer) obj).intValue();
        b();
        f(i6);
        int[] iArr = this.f8179s;
        int i7 = iArr[i6];
        iArr[i6] = intValue;
        return Integer.valueOf(i7);
    }

    public final int size() {
        return this.f8180t;
    }

    public final boolean add(Object obj) {
        c(((Integer) obj).intValue());
        return true;
    }
}
