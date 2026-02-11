package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Objects;

public final class Ou extends Gu {

    /* renamed from: d  reason: collision with root package name */
    public Object[] f11266d;

    /* renamed from: e  reason: collision with root package name */
    public int f11267e;

    public final /* bridge */ /* synthetic */ Gu b(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        if (this.f11266d != null) {
            int l5 = Pu.l(this.f9802b);
            Object[] objArr = this.f11266d;
            if (l5 <= objArr.length) {
                int length = objArr.length - 1;
                int hashCode = obj.hashCode();
                int a6 = I7.a(hashCode);
                while (true) {
                    int i6 = a6 & length;
                    Object[] objArr2 = this.f11266d;
                    Object obj2 = objArr2[i6];
                    if (obj2 == null) {
                        objArr2[i6] = obj;
                        this.f11267e += hashCode;
                        a(obj);
                        return;
                    } else if (!obj2.equals(obj)) {
                        a6 = i6 + 1;
                    } else {
                        return;
                    }
                }
            }
        }
        this.f11266d = null;
        a(obj);
    }

    public final void g(Iterable iterable) {
        iterable.getClass();
        if (this.f11266d != null) {
            for (Object f6 : iterable) {
                f(f6);
            }
            return;
        }
        c(iterable);
    }

    public final Pu h() {
        Pu pu;
        int i6 = this.f9802b;
        if (i6 == 0) {
            return C1224hv.f14462A;
        }
        if (i6 != 1) {
            if (this.f11266d == null || Pu.l(i6) != this.f11266d.length) {
                pu = Pu.q(this.f9802b, this.f9801a);
                this.f9802b = pu.size();
            } else {
                int i7 = this.f9802b;
                Object[] objArr = this.f9801a;
                int length = objArr.length;
                if (i7 < (length >> 1) + (length >> 2)) {
                    objArr = Arrays.copyOf(objArr, i7);
                }
                int i8 = this.f11267e;
                Object[] objArr2 = this.f11266d;
                pu = new C1224hv(i8, objArr2.length - 1, this.f9802b, objArr, objArr2);
            }
            this.f9803c = true;
            this.f11266d = null;
            return pu;
        }
        Object obj = this.f9801a[0];
        Objects.requireNonNull(obj);
        return new C1530ov(obj);
    }
}
