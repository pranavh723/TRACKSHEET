package com.google.android.gms.internal.ads;

import java.util.ListIterator;
import java.util.NoSuchElementException;

public final class Ku extends C1618qv implements ListIterator {

    /* renamed from: s  reason: collision with root package name */
    public final int f10606s;

    /* renamed from: t  reason: collision with root package name */
    public int f10607t;

    /* renamed from: u  reason: collision with root package name */
    public final Mu f10608u;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Ku(Mu mu, int i6) {
        super(0);
        int size = mu.size();
        I7.x(i6, size);
        this.f10606s = size;
        this.f10607t = i6;
        this.f10608u = mu;
    }

    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final Object b(int i6) {
        return this.f10608u.get(i6);
    }

    public final boolean hasNext() {
        if (this.f10607t < this.f10606s) {
            return true;
        }
        return false;
    }

    public final boolean hasPrevious() {
        if (this.f10607t > 0) {
            return true;
        }
        return false;
    }

    public final Object next() {
        if (hasNext()) {
            int i6 = this.f10607t;
            this.f10607t = i6 + 1;
            return b(i6);
        }
        throw new NoSuchElementException();
    }

    public final int nextIndex() {
        return this.f10607t;
    }

    public final Object previous() {
        if (hasPrevious()) {
            int i6 = this.f10607t - 1;
            this.f10607t = i6;
            return b(i6);
        }
        throw new NoSuchElementException();
    }

    public final int previousIndex() {
        return this.f10607t - 1;
    }

    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
