package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.ads.qv  reason: case insensitive filesystem */
public abstract class C1618qv implements Iterator {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f16184r;

    public /* synthetic */ C1618qv(int i6) {
        this.f16184r = i6;
    }

    public abstract byte a();

    public /* synthetic */ Object next() {
        return Byte.valueOf(a());
    }

    public final void remove() {
        switch (this.f16184r) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }
}
