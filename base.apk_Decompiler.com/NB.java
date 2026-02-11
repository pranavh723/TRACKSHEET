package com.google.android.gms.internal.ads;

import A.d;
import androidx.fragment.app.C0564w;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

public final class NB extends C1021dB implements RandomAccess, EB, XB {

    /* renamed from: u  reason: collision with root package name */
    public static final long[] f11105u;

    /* renamed from: v  reason: collision with root package name */
    public static final NB f11106v;

    /* renamed from: s  reason: collision with root package name */
    public long[] f11107s;

    /* renamed from: t  reason: collision with root package name */
    public int f11108t;

    static {
        long[] jArr = new long[0];
        f11105u = jArr;
        f11106v = new NB(jArr, 0, false);
    }

    public NB(long[] jArr, int i6, boolean z3) {
        super(z3);
        this.f11107s = jArr;
        this.f11108t = i6;
    }

    public final void add(int i6, Object obj) {
        int i7;
        long longValue = ((Long) obj).longValue();
        b();
        if (i6 < 0 || i6 > (i7 = this.f11108t)) {
            throw new IndexOutOfBoundsException(d.g(i6, this.f11108t, "Index:", ", Size:"));
        }
        int i8 = i6 + 1;
        long[] jArr = this.f11107s;
        int length = jArr.length;
        if (i7 < length) {
            System.arraycopy(jArr, i6, jArr, i8, i7 - i6);
        } else {
            long[] jArr2 = new long[C0564w.j(length, 3, 2, 1, 10)];
            System.arraycopy(this.f11107s, 0, jArr2, 0, i6);
            System.arraycopy(this.f11107s, i6, jArr2, i8, this.f11108t - i6);
            this.f11107s = jArr2;
        }
        this.f11107s[i6] = longValue;
        this.f11108t++;
        this.modCount++;
    }

    public final boolean addAll(Collection collection) {
        b();
        Charset charset = GB.f9722a;
        collection.getClass();
        if (!(collection instanceof NB)) {
            return super.addAll(collection);
        }
        NB nb = (NB) collection;
        int i6 = nb.f11108t;
        if (i6 == 0) {
            return false;
        }
        int i7 = this.f11108t;
        if (Integer.MAX_VALUE - i7 >= i6) {
            int i8 = i7 + i6;
            long[] jArr = this.f11107s;
            if (i8 > jArr.length) {
                this.f11107s = Arrays.copyOf(jArr, i8);
            }
            System.arraycopy(nb.f11107s, 0, this.f11107s, this.f11108t, nb.f11108t);
            this.f11108t = i8;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    public final long c(int i6) {
        h(i6);
        return this.f11107s[i6];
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
        if (!(obj instanceof NB)) {
            return super.equals(obj);
        }
        NB nb = (NB) obj;
        if (this.f11108t != nb.f11108t) {
            return false;
        }
        long[] jArr = nb.f11107s;
        for (int i6 = 0; i6 < this.f11108t; i6++) {
            if (this.f11107s[i6] != jArr[i6]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: f */
    public final NB e(int i6) {
        long[] jArr;
        if (i6 >= this.f11108t) {
            if (i6 == 0) {
                jArr = f11105u;
            } else {
                jArr = Arrays.copyOf(this.f11107s, i6);
            }
            return new NB(jArr, this.f11108t, true);
        }
        throw new IllegalArgumentException();
    }

    public final void g(long j) {
        b();
        int i6 = this.f11108t;
        int length = this.f11107s.length;
        if (i6 == length) {
            long[] jArr = new long[C0564w.j(length, 3, 2, 1, 10)];
            System.arraycopy(this.f11107s, 0, jArr, 0, this.f11108t);
            this.f11107s = jArr;
        }
        long[] jArr2 = this.f11107s;
        int i7 = this.f11108t;
        this.f11108t = i7 + 1;
        jArr2[i7] = j;
    }

    public final /* synthetic */ Object get(int i6) {
        h(i6);
        return Long.valueOf(this.f11107s[i6]);
    }

    public final void h(int i6) {
        if (i6 < 0 || i6 >= this.f11108t) {
            throw new IndexOutOfBoundsException(d.g(i6, this.f11108t, "Index:", ", Size:"));
        }
    }

    public final int hashCode() {
        int i6 = 1;
        for (int i7 = 0; i7 < this.f11108t; i7++) {
            long j = this.f11107s[i7];
            Charset charset = GB.f9722a;
            i6 = (i6 * 31) + ((int) (j ^ (j >>> 32)));
        }
        return i6;
    }

    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long longValue = ((Long) obj).longValue();
        int i6 = this.f11108t;
        for (int i7 = 0; i7 < i6; i7++) {
            if (this.f11107s[i7] == longValue) {
                return i7;
            }
        }
        return -1;
    }

    public final /* bridge */ /* synthetic */ Object remove(int i6) {
        b();
        h(i6);
        long[] jArr = this.f11107s;
        long j = jArr[i6];
        int i7 = this.f11108t;
        if (i6 < i7 - 1) {
            System.arraycopy(jArr, i6 + 1, jArr, i6, (i7 - i6) - 1);
        }
        this.f11108t--;
        this.modCount++;
        return Long.valueOf(j);
    }

    public final void removeRange(int i6, int i7) {
        b();
        if (i7 >= i6) {
            long[] jArr = this.f11107s;
            System.arraycopy(jArr, i7, jArr, i6, this.f11108t - i7);
            this.f11108t -= i7 - i6;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public final Object set(int i6, Object obj) {
        long longValue = ((Long) obj).longValue();
        b();
        h(i6);
        long[] jArr = this.f11107s;
        long j = jArr[i6];
        jArr[i6] = longValue;
        return Long.valueOf(j);
    }

    public final int size() {
        return this.f11108t;
    }

    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        g(((Long) obj).longValue());
        return true;
    }
}
