package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;

public final class Su extends C1618qv {

    /* renamed from: s  reason: collision with root package name */
    public final Object f11909s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f11910t;

    public Su(Object obj) {
        super(0);
        this.f11909s = obj;
    }

    public final boolean hasNext() {
        return !this.f11910t;
    }

    public final Object next() {
        if (!this.f11910t) {
            this.f11910t = true;
            return this.f11909s;
        }
        throw new NoSuchElementException();
    }
}
