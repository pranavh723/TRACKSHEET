package com.google.android.gms.internal.ads;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.ads.xu  reason: case insensitive filesystem */
public final class C1924xu implements Iterator {

    /* renamed from: r  reason: collision with root package name */
    public int f17659r;

    /* renamed from: s  reason: collision with root package name */
    public int f17660s;

    /* renamed from: t  reason: collision with root package name */
    public int f17661t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ Au f17662u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ int f17663v;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ Au f17664w;

    public C1924xu(Au au, int i6) {
        int i7;
        this.f17663v = i6;
        this.f17664w = au;
        this.f17662u = au;
        this.f17659r = au.f8916v;
        if (au.isEmpty()) {
            i7 = -1;
        } else {
            i7 = 0;
        }
        this.f17660s = i7;
        this.f17661t = -1;
    }

    public final boolean hasNext() {
        if (this.f17660s >= 0) {
            return true;
        }
        return false;
    }

    public final Object next() {
        C2012zu zuVar;
        Au au = this.f17664w;
        Au au2 = this.f17662u;
        if (au2.f8916v != this.f17659r) {
            throw new ConcurrentModificationException();
        } else if (hasNext()) {
            int i6 = this.f17660s;
            this.f17661t = i6;
            switch (this.f17663v) {
                case 0:
                    Object obj = Au.f8911A;
                    zuVar = au.b()[i6];
                    break;
                case 1:
                    zuVar = new C2012zu(au, i6);
                    break;
                default:
                    Object obj2 = Au.f8911A;
                    zuVar = au.c()[i6];
                    break;
            }
            int i7 = this.f17660s + 1;
            if (i7 >= au2.f8917w) {
                i7 = -1;
            }
            this.f17660s = i7;
            return zuVar;
        } else {
            throw new NoSuchElementException();
        }
    }

    public final void remove() {
        boolean z3;
        Au au = this.f17662u;
        if (au.f8916v == this.f17659r) {
            if (this.f17661t >= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            I7.S("no calls to next() since the last call to remove()", z3);
            this.f17659r += 32;
            au.remove(au.b()[this.f17661t]);
            this.f17660s--;
            this.f17661t = -1;
            return;
        }
        throw new ConcurrentModificationException();
    }
}
