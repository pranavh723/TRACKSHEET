package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.ads.hv  reason: case insensitive filesystem */
public final class C1224hv extends Pu {

    /* renamed from: A  reason: collision with root package name */
    public static final C1224hv f14462A;

    /* renamed from: z  reason: collision with root package name */
    public static final Object[] f14463z;

    /* renamed from: u  reason: collision with root package name */
    public final transient Object[] f14464u;

    /* renamed from: v  reason: collision with root package name */
    public final transient int f14465v;

    /* renamed from: w  reason: collision with root package name */
    public final transient Object[] f14466w;

    /* renamed from: x  reason: collision with root package name */
    public final transient int f14467x;

    /* renamed from: y  reason: collision with root package name */
    public final transient int f14468y;

    static {
        Object[] objArr = new Object[0];
        f14463z = objArr;
        f14462A = new C1224hv(0, 0, 0, objArr, objArr);
    }

    public C1224hv(int i6, int i7, int i8, Object[] objArr, Object[] objArr2) {
        this.f14464u = objArr;
        this.f14465v = i6;
        this.f14466w = objArr2;
        this.f14467x = i7;
        this.f14468y = i8;
    }

    public final int b(int i6, Object[] objArr) {
        Object[] objArr2 = this.f14464u;
        int i7 = this.f14468y;
        System.arraycopy(objArr2, 0, objArr, i6, i7);
        return i6 + i7;
    }

    public final int c() {
        return this.f14468y;
    }

    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f14466w;
            if (objArr.length != 0) {
                int u6 = I7.u(obj);
                while (true) {
                    int i6 = u6 & this.f14467x;
                    Object obj2 = objArr[i6];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    u6 = i6 + 1;
                }
            }
        }
        return false;
    }

    public final int f() {
        return 0;
    }

    public final C1618qv h() {
        return g().listIterator(0);
    }

    public final int hashCode() {
        return this.f14465v;
    }

    public final /* synthetic */ Iterator iterator() {
        return g().listIterator(0);
    }

    public final boolean j() {
        return false;
    }

    public final Object[] k() {
        return this.f14464u;
    }

    public final Mu n() {
        return Mu.n(this.f14468y, this.f14464u);
    }

    public final int size() {
        return this.f14468y;
    }
}
