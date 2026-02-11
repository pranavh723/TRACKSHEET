package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.t  reason: case insensitive filesystem */
public abstract class C2165t implements M, Cloneable {

    /* renamed from: r  reason: collision with root package name */
    public final C2167v f18766r;

    /* renamed from: s  reason: collision with root package name */
    public C2167v f18767s;

    public C2165t(C2167v vVar) {
        this.f18766r = vVar;
        if (!vVar.p()) {
            this.f18767s = vVar.s();
            return;
        }
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    public static void g(Object obj, Object obj2) {
        U u6 = U.f18691c;
        u6.getClass();
        u6.a(obj.getClass()).a(obj, obj2);
    }

    public final C2167v b() {
        C2167v c2 = c();
        c2.getClass();
        if (C2167v.o(c2, true)) {
            return c2;
        }
        throw new Z();
    }

    public final C2167v c() {
        if (!this.f18767s.p()) {
            return this.f18767s;
        }
        C2167v vVar = this.f18767s;
        vVar.getClass();
        U u6 = U.f18691c;
        u6.getClass();
        u6.a(vVar.getClass()).b(vVar);
        vVar.q();
        return this.f18767s;
    }

    public final C2165t d() {
        C2165t r6 = this.f18766r.d();
        r6.f18767s = c();
        return r6;
    }

    public final void e() {
        if (!this.f18767s.p()) {
            C2167v s6 = this.f18766r.s();
            g(s6, this.f18767s);
            this.f18767s = s6;
        }
    }

    public final void f(C2167v vVar) {
        if (!this.f18766r.equals(vVar)) {
            e();
            g(this.f18767s, vVar);
        }
    }
}
