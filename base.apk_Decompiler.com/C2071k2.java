package com.google.android.gms.internal.measurement;

import androidx.fragment.app.C0564w;
import androidx.glance.appwidget.protobuf.C0571d;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.measurement.k2  reason: case insensitive filesystem */
public final class C2071k2 extends W1 implements RandomAccess, C2086n2, G2 {

    /* renamed from: u  reason: collision with root package name */
    public static final int[] f18471u;

    /* renamed from: v  reason: collision with root package name */
    public static final C2071k2 f18472v;

    /* renamed from: s  reason: collision with root package name */
    public int[] f18473s;

    /* renamed from: t  reason: collision with root package name */
    public int f18474t;

    static {
        int[] iArr = new int[0];
        f18471u = iArr;
        f18472v = new C2071k2(iArr, 0, false);
    }

    public C2071k2(int[] iArr, int i6, boolean z3) {
        super(z3);
        this.f18473s = iArr;
        this.f18474t = i6;
    }

    public final void add(int i6, Object obj) {
        int i7;
        int intValue = ((Integer) obj).intValue();
        b();
        if (i6 < 0 || i6 > (i7 = this.f18474t)) {
            throw new IndexOutOfBoundsException(C0571d.a(this.f18474t, i6, (byte) 13, "Index:", ", Size:"));
        }
        int i8 = i6 + 1;
        int[] iArr = this.f18473s;
        int length = iArr.length;
        if (i7 < length) {
            System.arraycopy(iArr, i6, iArr, i8, i7 - i6);
        } else {
            int[] iArr2 = new int[C0564w.j(length, 3, 2, 1, 10)];
            System.arraycopy(this.f18473s, 0, iArr2, 0, i6);
            System.arraycopy(this.f18473s, i6, iArr2, i8, this.f18474t - i6);
            this.f18473s = iArr2;
        }
        this.f18473s[i6] = intValue;
        this.f18474t++;
        this.modCount++;
    }

    public final boolean addAll(Collection collection) {
        b();
        Charset charset = C2101q2.f18518a;
        collection.getClass();
        if (!(collection instanceof C2071k2)) {
            return super.addAll(collection);
        }
        C2071k2 k2Var = (C2071k2) collection;
        int i6 = k2Var.f18474t;
        if (i6 == 0) {
            return false;
        }
        int i7 = this.f18474t;
        if (Integer.MAX_VALUE - i7 >= i6) {
            int i8 = i7 + i6;
            int[] iArr = this.f18473s;
            if (i8 > iArr.length) {
                this.f18473s = Arrays.copyOf(iArr, i8);
            }
            System.arraycopy(k2Var.f18473s, 0, this.f18473s, this.f18474t, k2Var.f18474t);
            this.f18474t = i8;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    /* renamed from: c */
    public final C2071k2 w(int i6) {
        int[] iArr;
        if (i6 >= this.f18474t) {
            if (i6 == 0) {
                iArr = f18471u;
            } else {
                iArr = Arrays.copyOf(this.f18473s, i6);
            }
            return new C2071k2(iArr, this.f18474t, true);
        }
        throw new IllegalArgumentException();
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
        if (!(obj instanceof C2071k2)) {
            return super.equals(obj);
        }
        C2071k2 k2Var = (C2071k2) obj;
        if (this.f18474t != k2Var.f18474t) {
            return false;
        }
        int[] iArr = k2Var.f18473s;
        for (int i6 = 0; i6 < this.f18474t; i6++) {
            if (this.f18473s[i6] != iArr[i6]) {
                return false;
            }
        }
        return true;
    }

    public final int f(int i6) {
        h(i6);
        return this.f18473s[i6];
    }

    public final void g(int i6) {
        b();
        int i7 = this.f18474t;
        int length = this.f18473s.length;
        if (i7 == length) {
            int[] iArr = new int[C0564w.j(length, 3, 2, 1, 10)];
            System.arraycopy(this.f18473s, 0, iArr, 0, this.f18474t);
            this.f18473s = iArr;
        }
        int[] iArr2 = this.f18473s;
        int i8 = this.f18474t;
        this.f18474t = i8 + 1;
        iArr2[i8] = i6;
    }

    public final /* synthetic */ Object get(int i6) {
        h(i6);
        return Integer.valueOf(this.f18473s[i6]);
    }

    public final void h(int i6) {
        if (i6 < 0 || i6 >= this.f18474t) {
            throw new IndexOutOfBoundsException(C0571d.a(this.f18474t, i6, (byte) 13, "Index:", ", Size:"));
        }
    }

    public final int hashCode() {
        int i6 = 1;
        for (int i7 = 0; i7 < this.f18474t; i7++) {
            i6 = (i6 * 31) + this.f18473s[i7];
        }
        return i6;
    }

    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i6 = this.f18474t;
        for (int i7 = 0; i7 < i6; i7++) {
            if (this.f18473s[i7] == intValue) {
                return i7;
            }
        }
        return -1;
    }

    public final /* bridge */ /* synthetic */ Object remove(int i6) {
        b();
        h(i6);
        int[] iArr = this.f18473s;
        int i7 = iArr[i6];
        int i8 = this.f18474t;
        if (i6 < i8 - 1) {
            System.arraycopy(iArr, i6 + 1, iArr, i6, (i8 - i6) - 1);
        }
        this.f18474t--;
        this.modCount++;
        return Integer.valueOf(i7);
    }

    public final void removeRange(int i6, int i7) {
        b();
        if (i7 >= i6) {
            int[] iArr = this.f18473s;
            System.arraycopy(iArr, i7, iArr, i6, this.f18474t - i7);
            this.f18474t -= i7 - i6;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public final /* bridge */ /* synthetic */ Object set(int i6, Object obj) {
        int intValue = ((Integer) obj).intValue();
        b();
        h(i6);
        int[] iArr = this.f18473s;
        int i7 = iArr[i6];
        iArr[i6] = intValue;
        return Integer.valueOf(i7);
    }

    public final int size() {
        return this.f18474t;
    }

    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        g(((Integer) obj).intValue());
        return true;
    }
}
