package com.google.protobuf;

import A.d;
import java.util.Arrays;
import java.util.RandomAccess;
import n.C2477s;

/* renamed from: com.google.protobuf.n0  reason: case insensitive filesystem */
public final class C2206n0 extends C2181b implements RandomAccess {

    /* renamed from: u  reason: collision with root package name */
    public static final C2206n0 f19082u = new C2206n0(new Object[0], 0, false);

    /* renamed from: s  reason: collision with root package name */
    public Object[] f19083s;

    /* renamed from: t  reason: collision with root package name */
    public int f19084t;

    public C2206n0(Object[] objArr, int i6, boolean z3) {
        super(z3);
        this.f19083s = objArr;
        this.f19084t = i6;
    }

    public final K a(int i6) {
        if (i6 >= this.f19084t) {
            return new C2206n0(Arrays.copyOf(this.f19083s, i6), this.f19084t, true);
        }
        throw new IllegalArgumentException();
    }

    public final boolean add(Object obj) {
        b();
        int i6 = this.f19084t;
        Object[] objArr = this.f19083s;
        if (i6 == objArr.length) {
            this.f19083s = Arrays.copyOf(objArr, ((i6 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f19083s;
        int i7 = this.f19084t;
        this.f19084t = i7 + 1;
        objArr2[i7] = obj;
        this.modCount++;
        return true;
    }

    public final void c(int i6) {
        if (i6 < 0 || i6 >= this.f19084t) {
            StringBuilder i7 = C2477s.i(i6, "Index:", ", Size:");
            i7.append(this.f19084t);
            throw new IndexOutOfBoundsException(i7.toString());
        }
    }

    public final Object get(int i6) {
        c(i6);
        return this.f19083s[i6];
    }

    public final Object remove(int i6) {
        b();
        c(i6);
        Object[] objArr = this.f19083s;
        Object obj = objArr[i6];
        int i7 = this.f19084t;
        if (i6 < i7 - 1) {
            System.arraycopy(objArr, i6 + 1, objArr, i6, (i7 - i6) - 1);
        }
        this.f19084t--;
        this.modCount++;
        return obj;
    }

    public final Object set(int i6, Object obj) {
        b();
        c(i6);
        Object[] objArr = this.f19083s;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        this.modCount++;
        return obj2;
    }

    public final int size() {
        return this.f19084t;
    }

    public final void add(int i6, Object obj) {
        int i7;
        b();
        if (i6 < 0 || i6 > (i7 = this.f19084t)) {
            StringBuilder i8 = C2477s.i(i6, "Index:", ", Size:");
            i8.append(this.f19084t);
            throw new IndexOutOfBoundsException(i8.toString());
        }
        Object[] objArr = this.f19083s;
        if (i7 < objArr.length) {
            System.arraycopy(objArr, i6, objArr, i6 + 1, i7 - i6);
        } else {
            Object[] objArr2 = new Object[d.q(i7, 3, 2, 1)];
            System.arraycopy(objArr, 0, objArr2, 0, i6);
            System.arraycopy(this.f19083s, i6, objArr2, i6 + 1, this.f19084t - i6);
            this.f19083s = objArr2;
        }
        this.f19083s[i6] = obj;
        this.f19084t++;
        this.modCount++;
    }
}
