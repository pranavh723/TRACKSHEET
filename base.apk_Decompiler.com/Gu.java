package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collection;

public abstract class Gu {

    /* renamed from: a  reason: collision with root package name */
    public Object[] f9801a;

    /* renamed from: b  reason: collision with root package name */
    public int f9802b = 0;

    /* renamed from: c  reason: collision with root package name */
    public boolean f9803c;

    public Gu(int i6) {
        I7.j(i6, "initialCapacity");
        this.f9801a = new Object[i6];
    }

    public static int d(int i6, int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
        } else if (i7 <= i6) {
            return i6;
        } else {
            int i8 = i6 + (i6 >> 1) + 1;
            if (i8 < i7) {
                int highestOneBit = Integer.highestOneBit(i7 - 1);
                i8 = highestOneBit + highestOneBit;
            }
            if (i8 < 0) {
                return Integer.MAX_VALUE;
            }
            return i8;
        }
    }

    public final void a(Object obj) {
        obj.getClass();
        e(1);
        Object[] objArr = this.f9801a;
        int i6 = this.f9802b;
        this.f9802b = i6 + 1;
        objArr[i6] = obj;
    }

    public abstract Gu b(Object obj);

    public final void c(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            e(collection.size());
            if (collection instanceof Hu) {
                this.f9802b = ((Hu) collection).b(this.f9802b, this.f9801a);
                return;
            }
        }
        for (Object b6 : iterable) {
            b(b6);
        }
    }

    public final void e(int i6) {
        int length = this.f9801a.length;
        int d6 = d(length, this.f9802b + i6);
        if (d6 > length || this.f9803c) {
            this.f9801a = Arrays.copyOf(this.f9801a, d6);
            this.f9803c = false;
        }
    }
}
