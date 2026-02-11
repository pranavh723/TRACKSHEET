package com.google.protobuf;

import N3.d0;
import java.util.NoSuchElementException;

/* renamed from: com.google.protobuf.p0  reason: case insensitive filesystem */
public final class C2210p0 extends C2193h {

    /* renamed from: r  reason: collision with root package name */
    public final d0 f19100r;

    /* renamed from: s  reason: collision with root package name */
    public C2193h f19101s = b();

    public C2210p0(C2212q0 q0Var) {
        this.f19100r = new d0(q0Var);
    }

    public final byte a() {
        C2193h hVar = this.f19101s;
        if (hVar != null) {
            byte a6 = hVar.a();
            if (!this.f19101s.hasNext()) {
                this.f19101s = b();
            }
            return a6;
        }
        throw new NoSuchElementException();
    }

    public final C2191g b() {
        d0 d0Var = this.f19100r;
        if (d0Var.hasNext()) {
            return new C2191g(d0Var.a());
        }
        return null;
    }

    public final boolean hasNext() {
        if (this.f19101s != null) {
            return true;
        }
        return false;
    }
}
