package com.google.android.gms.internal.measurement;

import androidx.fragment.app.C0564w;
import androidx.glance.appwidget.protobuf.C0571d;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.measurement.v2  reason: case insensitive filesystem */
public final class C2125v2 extends W1 implements RandomAccess, C2091o2, G2 {

    /* renamed from: u  reason: collision with root package name */
    public static final long[] f18549u;

    /* renamed from: v  reason: collision with root package name */
    public static final C2125v2 f18550v;

    /* renamed from: s  reason: collision with root package name */
    public long[] f18551s;

    /* renamed from: t  reason: collision with root package name */
    public int f18552t;

    static {
        long[] jArr = new long[0];
        f18549u = jArr;
        f18550v = new C2125v2(jArr, 0, false);
    }

    public C2125v2(long[] jArr, int i6, boolean z3) {
        super(z3);
        this.f18551s = jArr;
        this.f18552t = i6;
    }

    public final void add(int i6, Object obj) {
        int i7;
        long longValue = ((Long) obj).longValue();
        b();
        if (i6 < 0 || i6 > (i7 = this.f18552t)) {
            throw new IndexOutOfBoundsException(C0571d.a(this.f18552t, i6, (byte) 13, "Index:", ", Size:"));
        }
        int i8 = i6 + 1;
        long[] jArr = this.f18551s;
        int length = jArr.length;
        if (i7 < length) {
            System.arraycopy(jArr, i6, jArr, i8, i7 - i6);
        } else {
            long[] jArr2 = new long[C0564w.j(length, 3, 2, 1, 10)];
            System.arraycopy(this.f18551s, 0, jArr2, 0, i6);
            System.arraycopy(this.f18551s, i6, jArr2, i8, this.f18552t - i6);
            this.f18551s = jArr2;
        }
        this.f18551s[i6] = longValue;
        this.f18552t++;
        this.modCount++;
    }

    public final boolean addAll(Collection collection) {
        b();
        Charset charset = C2101q2.f18518a;
        collection.getClass();
        if (!(collection instanceof C2125v2)) {
            return super.addAll(collection);
        }
        C2125v2 v2Var = (C2125v2) collection;
        int i6 = v2Var.f18552t;
        if (i6 == 0) {
            return false;
        }
        int i7 = this.f18552t;
        if (Integer.MAX_VALUE - i7 >= i6) {
            int i8 = i7 + i6;
            long[] jArr = this.f18551s;
            if (i8 > jArr.length) {
                this.f18551s = Arrays.copyOf(jArr, i8);
            }
            System.arraycopy(v2Var.f18551s, 0, this.f18551s, this.f18552t, v2Var.f18552t);
            this.f18552t = i8;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    public final long c(int i6) {
        h(i6);
        return this.f18551s[i6];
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
        if (!(obj instanceof C2125v2)) {
            return super.equals(obj);
        }
        C2125v2 v2Var = (C2125v2) obj;
        if (this.f18552t != v2Var.f18552t) {
            return false;
        }
        long[] jArr = v2Var.f18551s;
        for (int i6 = 0; i6 < this.f18552t; i6++) {
            if (this.f18551s[i6] != jArr[i6]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: f */
    public final C2125v2 w(int i6) {
        long[] jArr;
        if (i6 >= this.f18552t) {
            if (i6 == 0) {
                jArr = f18549u;
            } else {
                jArr = Arrays.copyOf(this.f18551s, i6);
            }
            return new C2125v2(jArr, this.f18552t, true);
        }
        throw new IllegalArgumentException();
    }

    public final void g(long j) {
        b();
        int i6 = this.f18552t;
        int length = this.f18551s.length;
        if (i6 == length) {
            long[] jArr = new long[C0564w.j(length, 3, 2, 1, 10)];
            System.arraycopy(this.f18551s, 0, jArr, 0, this.f18552t);
            this.f18551s = jArr;
        }
        long[] jArr2 = this.f18551s;
        int i7 = this.f18552t;
        this.f18552t = i7 + 1;
        jArr2[i7] = j;
    }

    public final /* synthetic */ Object get(int i6) {
        h(i6);
        return Long.valueOf(this.f18551s[i6]);
    }

    public final void h(int i6) {
        if (i6 < 0 || i6 >= this.f18552t) {
            throw new IndexOutOfBoundsException(C0571d.a(this.f18552t, i6, (byte) 13, "Index:", ", Size:"));
        }
    }

    public final int hashCode() {
        int i6 = 1;
        for (int i7 = 0; i7 < this.f18552t; i7++) {
            long j = this.f18551s[i7];
            Charset charset = C2101q2.f18518a;
            i6 = (i6 * 31) + ((int) (j ^ (j >>> 32)));
        }
        return i6;
    }

    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long longValue = ((Long) obj).longValue();
        int i6 = this.f18552t;
        for (int i7 = 0; i7 < i6; i7++) {
            if (this.f18551s[i7] == longValue) {
                return i7;
            }
        }
        return -1;
    }

    public final /* bridge */ /* synthetic */ Object remove(int i6) {
        b();
        h(i6);
        long[] jArr = this.f18551s;
        long j = jArr[i6];
        int i7 = this.f18552t;
        if (i6 < i7 - 1) {
            System.arraycopy(jArr, i6 + 1, jArr, i6, (i7 - i6) - 1);
        }
        this.f18552t--;
        this.modCount++;
        return Long.valueOf(j);
    }

    public final void removeRange(int i6, int i7) {
        b();
        if (i7 >= i6) {
            long[] jArr = this.f18551s;
            System.arraycopy(jArr, i7, jArr, i6, this.f18552t - i7);
            this.f18552t -= i7 - i6;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public final /* bridge */ /* synthetic */ Object set(int i6, Object obj) {
        long longValue = ((Long) obj).longValue();
        b();
        h(i6);
        long[] jArr = this.f18551s;
        long j = jArr[i6];
        jArr[i6] = longValue;
        return Long.valueOf(j);
    }

    public final int size() {
        return this.f18552t;
    }

    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        g(((Long) obj).longValue());
        return true;
    }
}
