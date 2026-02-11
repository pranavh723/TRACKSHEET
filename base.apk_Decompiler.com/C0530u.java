package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.u  reason: case insensitive filesystem */
public abstract class C0530u implements Cloneable {

    /* renamed from: r  reason: collision with root package name */
    public final C0532w f7773r;

    /* renamed from: s  reason: collision with root package name */
    public C0532w f7774s;

    public C0530u(C0532w wVar) {
        this.f7773r = wVar;
        if (!wVar.g()) {
            this.f7774s = wVar.i();
            return;
        }
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    public final C0532w a() {
        C0532w b6 = b();
        b6.getClass();
        if (C0532w.f(b6, true)) {
            return b6;
        }
        throw new c0();
    }

    public final C0532w b() {
        if (!this.f7774s.g()) {
            return this.f7774s;
        }
        C0532w wVar = this.f7774s;
        wVar.getClass();
        T t4 = T.f7654c;
        t4.getClass();
        t4.a(wVar.getClass()).b(wVar);
        wVar.h();
        return this.f7774s;
    }

    public final void c() {
        if (!this.f7774s.g()) {
            C0532w i6 = this.f7773r.i();
            C0532w wVar = this.f7774s;
            T t4 = T.f7654c;
            t4.getClass();
            t4.a(i6.getClass()).a(i6, wVar);
            this.f7774s = i6;
        }
    }

    public final Object clone() {
        C0530u uVar = (C0530u) this.f7773r.c(5);
        uVar.f7774s = b();
        return uVar;
    }
}
