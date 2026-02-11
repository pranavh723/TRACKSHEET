package com.google.android.gms.internal.ads;

import A.d;
import androidx.fragment.app.C0564w;
import java.util.Arrays;
import java.util.RandomAccess;

public final class ZB extends C1021dB implements RandomAccess {

    /* renamed from: u  reason: collision with root package name */
    public static final Object[] f13049u;

    /* renamed from: v  reason: collision with root package name */
    public static final ZB f13050v;

    /* renamed from: s  reason: collision with root package name */
    public Object[] f13051s;

    /* renamed from: t  reason: collision with root package name */
    public int f13052t;

    static {
        Object[] objArr = new Object[0];
        f13049u = objArr;
        f13050v = new ZB(objArr, 0, false);
    }

    public ZB(Object[] objArr, int i6, boolean z3) {
        super(z3);
        this.f13051s = objArr;
        this.f13052t = i6;
    }

    public final void add(int i6, Object obj) {
        int i7;
        b();
        if (i6 < 0 || i6 > (i7 = this.f13052t)) {
            throw new IndexOutOfBoundsException(d.g(i6, this.f13052t, "Index:", ", Size:"));
        }
        int i8 = i6 + 1;
        Object[] objArr = this.f13051s;
        int length = objArr.length;
        if (i7 < length) {
            System.arraycopy(objArr, i6, objArr, i8, i7 - i6);
        } else {
            Object[] objArr2 = new Object[C0564w.j(length, 3, 2, 1, 10)];
            System.arraycopy(this.f13051s, 0, objArr2, 0, i6);
            System.arraycopy(this.f13051s, i6, objArr2, i8, this.f13052t - i6);
            this.f13051s = objArr2;
        }
        this.f13051s[i6] = obj;
        this.f13052t++;
        this.modCount++;
    }

    public final void c(int i6) {
        if (i6 < 0 || i6 >= this.f13052t) {
            throw new IndexOutOfBoundsException(d.g(i6, this.f13052t, "Index:", ", Size:"));
        }
    }

    public final /* bridge */ /* synthetic */ FB e(int i6) {
        Object[] objArr;
        if (i6 >= this.f13052t) {
            if (i6 == 0) {
                objArr = f13049u;
            } else {
                objArr = Arrays.copyOf(this.f13051s, i6);
            }
            return new ZB(objArr, this.f13052t, true);
        }
        throw new IllegalArgumentException();
    }

    public final Object get(int i6) {
        c(i6);
        return this.f13051s[i6];
    }

    public final Object remove(int i6) {
        b();
        c(i6);
        Object[] objArr = this.f13051s;
        Object obj = objArr[i6];
        int i7 = this.f13052t;
        if (i6 < i7 - 1) {
            System.arraycopy(objArr, i6 + 1, objArr, i6, (i7 - i6) - 1);
        }
        this.f13052t--;
        this.modCount++;
        return obj;
    }

    public final Object set(int i6, Object obj) {
        b();
        c(i6);
        Object[] objArr = this.f13051s;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        this.modCount++;
        return obj2;
    }

    public final int size() {
        return this.f13052t;
    }

    public final boolean add(Object obj) {
        b();
        int i6 = this.f13052t;
        int length = this.f13051s.length;
        if (i6 == length) {
            this.f13051s = Arrays.copyOf(this.f13051s, C0564w.j(length, 3, 2, 1, 10));
        }
        Object[] objArr = this.f13051s;
        int i7 = this.f13052t;
        this.f13052t = i7 + 1;
        objArr[i7] = obj;
        this.modCount++;
        return true;
    }
}
