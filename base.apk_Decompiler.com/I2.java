package com.google.android.gms.internal.measurement;

import androidx.fragment.app.C0564w;
import androidx.glance.appwidget.protobuf.C0571d;
import java.util.Arrays;
import java.util.RandomAccess;

public final class I2 extends W1 implements RandomAccess {

    /* renamed from: u  reason: collision with root package name */
    public static final Object[] f18159u;

    /* renamed from: v  reason: collision with root package name */
    public static final I2 f18160v;

    /* renamed from: s  reason: collision with root package name */
    public Object[] f18161s;

    /* renamed from: t  reason: collision with root package name */
    public int f18162t;

    static {
        Object[] objArr = new Object[0];
        f18159u = objArr;
        f18160v = new I2(objArr, 0, false);
    }

    public I2(Object[] objArr, int i6, boolean z3) {
        super(z3);
        this.f18161s = objArr;
        this.f18162t = i6;
    }

    public final void add(int i6, Object obj) {
        int i7;
        b();
        if (i6 < 0 || i6 > (i7 = this.f18162t)) {
            throw new IndexOutOfBoundsException(C0571d.a(this.f18162t, i6, (byte) 13, "Index:", ", Size:"));
        }
        int i8 = i6 + 1;
        Object[] objArr = this.f18161s;
        int length = objArr.length;
        if (i7 < length) {
            System.arraycopy(objArr, i6, objArr, i8, i7 - i6);
        } else {
            Object[] objArr2 = new Object[C0564w.j(length, 3, 2, 1, 10)];
            System.arraycopy(this.f18161s, 0, objArr2, 0, i6);
            System.arraycopy(this.f18161s, i6, objArr2, i8, this.f18162t - i6);
            this.f18161s = objArr2;
        }
        this.f18161s[i6] = obj;
        this.f18162t++;
        this.modCount++;
    }

    public final void c(int i6) {
        if (i6 < 0 || i6 >= this.f18162t) {
            throw new IndexOutOfBoundsException(C0571d.a(this.f18162t, i6, (byte) 13, "Index:", ", Size:"));
        }
    }

    public final Object get(int i6) {
        c(i6);
        return this.f18161s[i6];
    }

    public final Object remove(int i6) {
        b();
        c(i6);
        Object[] objArr = this.f18161s;
        Object obj = objArr[i6];
        int i7 = this.f18162t;
        if (i6 < i7 - 1) {
            System.arraycopy(objArr, i6 + 1, objArr, i6, (i7 - i6) - 1);
        }
        this.f18162t--;
        this.modCount++;
        return obj;
    }

    public final Object set(int i6, Object obj) {
        b();
        c(i6);
        Object[] objArr = this.f18161s;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        this.modCount++;
        return obj2;
    }

    public final int size() {
        return this.f18162t;
    }

    public final /* bridge */ /* synthetic */ C2096p2 w(int i6) {
        Object[] objArr;
        if (i6 >= this.f18162t) {
            if (i6 == 0) {
                objArr = f18159u;
            } else {
                objArr = Arrays.copyOf(this.f18161s, i6);
            }
            return new I2(objArr, this.f18162t, true);
        }
        throw new IllegalArgumentException();
    }

    public final boolean add(Object obj) {
        b();
        int i6 = this.f18162t;
        int length = this.f18161s.length;
        if (i6 == length) {
            this.f18161s = Arrays.copyOf(this.f18161s, C0564w.j(length, 3, 2, 1, 10));
        }
        Object[] objArr = this.f18161s;
        int i7 = this.f18162t;
        this.f18162t = i7 + 1;
        objArr[i7] = obj;
        this.modCount++;
        return true;
    }
}
