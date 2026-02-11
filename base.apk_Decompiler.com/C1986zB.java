package com.google.android.gms.internal.ads;

import A.d;
import androidx.fragment.app.C0564w;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.ads.zB  reason: case insensitive filesystem */
public final class C1986zB extends C1021dB implements RandomAccess, CB, XB {

    /* renamed from: u  reason: collision with root package name */
    public static final int[] f17991u;

    /* renamed from: v  reason: collision with root package name */
    public static final C1986zB f17992v;

    /* renamed from: s  reason: collision with root package name */
    public int[] f17993s;

    /* renamed from: t  reason: collision with root package name */
    public int f17994t;

    static {
        int[] iArr = new int[0];
        f17991u = iArr;
        f17992v = new C1986zB(iArr, 0, false);
    }

    public C1986zB(int[] iArr, int i6, boolean z3) {
        super(z3);
        this.f17993s = iArr;
        this.f17994t = i6;
    }

    public final void add(int i6, Object obj) {
        int i7;
        int intValue = ((Integer) obj).intValue();
        b();
        if (i6 < 0 || i6 > (i7 = this.f17994t)) {
            throw new IndexOutOfBoundsException(d.g(i6, this.f17994t, "Index:", ", Size:"));
        }
        int i8 = i6 + 1;
        int[] iArr = this.f17993s;
        int length = iArr.length;
        if (i7 < length) {
            System.arraycopy(iArr, i6, iArr, i8, i7 - i6);
        } else {
            int[] iArr2 = new int[C0564w.j(length, 3, 2, 1, 10)];
            System.arraycopy(this.f17993s, 0, iArr2, 0, i6);
            System.arraycopy(this.f17993s, i6, iArr2, i8, this.f17994t - i6);
            this.f17993s = iArr2;
        }
        this.f17993s[i6] = intValue;
        this.f17994t++;
        this.modCount++;
    }

    public final boolean addAll(Collection collection) {
        b();
        Charset charset = GB.f9722a;
        collection.getClass();
        if (!(collection instanceof C1986zB)) {
            return super.addAll(collection);
        }
        C1986zB zBVar = (C1986zB) collection;
        int i6 = zBVar.f17994t;
        if (i6 == 0) {
            return false;
        }
        int i7 = this.f17994t;
        if (Integer.MAX_VALUE - i7 >= i6) {
            int i8 = i7 + i6;
            int[] iArr = this.f17993s;
            if (i8 > iArr.length) {
                this.f17993s = Arrays.copyOf(iArr, i8);
            }
            System.arraycopy(zBVar.f17993s, 0, this.f17993s, this.f17994t, zBVar.f17994t);
            this.f17994t = i8;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    public final int c(int i6) {
        h(i6);
        return this.f17993s[i6];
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
        if (!(obj instanceof C1986zB)) {
            return super.equals(obj);
        }
        C1986zB zBVar = (C1986zB) obj;
        if (this.f17994t != zBVar.f17994t) {
            return false;
        }
        int[] iArr = zBVar.f17993s;
        for (int i6 = 0; i6 < this.f17994t; i6++) {
            if (this.f17993s[i6] != iArr[i6]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: f */
    public final C1986zB e(int i6) {
        int[] iArr;
        if (i6 >= this.f17994t) {
            if (i6 == 0) {
                iArr = f17991u;
            } else {
                iArr = Arrays.copyOf(this.f17993s, i6);
            }
            return new C1986zB(iArr, this.f17994t, true);
        }
        throw new IllegalArgumentException();
    }

    public final void g(int i6) {
        b();
        int i7 = this.f17994t;
        int length = this.f17993s.length;
        if (i7 == length) {
            int[] iArr = new int[C0564w.j(length, 3, 2, 1, 10)];
            System.arraycopy(this.f17993s, 0, iArr, 0, this.f17994t);
            this.f17993s = iArr;
        }
        int[] iArr2 = this.f17993s;
        int i8 = this.f17994t;
        this.f17994t = i8 + 1;
        iArr2[i8] = i6;
    }

    public final /* synthetic */ Object get(int i6) {
        h(i6);
        return Integer.valueOf(this.f17993s[i6]);
    }

    public final void h(int i6) {
        if (i6 < 0 || i6 >= this.f17994t) {
            throw new IndexOutOfBoundsException(d.g(i6, this.f17994t, "Index:", ", Size:"));
        }
    }

    public final int hashCode() {
        int i6 = 1;
        for (int i7 = 0; i7 < this.f17994t; i7++) {
            i6 = (i6 * 31) + this.f17993s[i7];
        }
        return i6;
    }

    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i6 = this.f17994t;
        for (int i7 = 0; i7 < i6; i7++) {
            if (this.f17993s[i7] == intValue) {
                return i7;
            }
        }
        return -1;
    }

    public final /* bridge */ /* synthetic */ Object remove(int i6) {
        b();
        h(i6);
        int[] iArr = this.f17993s;
        int i7 = iArr[i6];
        int i8 = this.f17994t;
        if (i6 < i8 - 1) {
            System.arraycopy(iArr, i6 + 1, iArr, i6, (i8 - i6) - 1);
        }
        this.f17994t--;
        this.modCount++;
        return Integer.valueOf(i7);
    }

    public final void removeRange(int i6, int i7) {
        b();
        if (i7 >= i6) {
            int[] iArr = this.f17993s;
            System.arraycopy(iArr, i7, iArr, i6, this.f17994t - i7);
            this.f17994t -= i7 - i6;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public final Object set(int i6, Object obj) {
        int intValue = ((Integer) obj).intValue();
        b();
        h(i6);
        int[] iArr = this.f17993s;
        int i7 = iArr[i6];
        iArr[i6] = intValue;
        return Integer.valueOf(i7);
    }

    public final int size() {
        return this.f17994t;
    }

    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        g(((Integer) obj).intValue());
        return true;
    }
}
