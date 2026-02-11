package androidx.glance.appwidget.protobuf;

/* renamed from: androidx.glance.appwidget.protobuf.s  reason: case insensitive filesystem */
public abstract class C0585s implements Cloneable {

    /* renamed from: r  reason: collision with root package name */
    public final C0587u f8176r;

    /* renamed from: s  reason: collision with root package name */
    public C0587u f8177s;

    public C0585s(C0587u uVar) {
        this.f8176r = uVar;
        if (!uVar.f()) {
            this.f8177s = uVar.h();
            return;
        }
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    public final C0587u a() {
        C0587u b6 = b();
        b6.getClass();
        if (C0587u.e(b6, true)) {
            return b6;
        }
        throw new W();
    }

    public final C0587u b() {
        if (!this.f8177s.f()) {
            return this.f8177s;
        }
        C0587u uVar = this.f8177s;
        uVar.getClass();
        S s6 = S.f8117c;
        s6.getClass();
        s6.a(uVar.getClass()).b(uVar);
        uVar.g();
        return this.f8177s;
    }

    public final void c() {
        if (!this.f8177s.f()) {
            C0587u h6 = this.f8176r.h();
            C0587u uVar = this.f8177s;
            S s6 = S.f8117c;
            s6.getClass();
            s6.a(h6.getClass()).a(h6, uVar);
            this.f8177s = h6;
        }
    }

    public final Object clone() {
        C0585s sVar = (C0585s) this.f8176r.b(5);
        sVar.f8177s = b();
        return sVar;
    }
}
