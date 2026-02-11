package com.google.protobuf;

import java.util.NoSuchElementException;

/* renamed from: com.google.protobuf.g  reason: case insensitive filesystem */
public final class C2191g extends C2193h {

    /* renamed from: r  reason: collision with root package name */
    public int f19043r = 0;

    /* renamed from: s  reason: collision with root package name */
    public final int f19044s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C2201l f19045t;

    public C2191g(C2201l lVar) {
        this.f19045t = lVar;
        this.f19044s = lVar.size();
    }

    public final byte a() {
        int i6 = this.f19043r;
        if (i6 < this.f19044s) {
            this.f19043r = i6 + 1;
            return this.f19045t.n(i6);
        }
        throw new NoSuchElementException();
    }

    public final boolean hasNext() {
        if (this.f19043r < this.f19044s) {
            return true;
        }
        return false;
    }
}
