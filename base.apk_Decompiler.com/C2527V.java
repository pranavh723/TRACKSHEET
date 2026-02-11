package o4;

import X4.a;
import r4.C2626b;
import s4.j;
import s4.o;

/* renamed from: o4.V  reason: case insensitive filesystem */
public final class C2527V implements C2626b {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f20980r;

    /* renamed from: s  reason: collision with root package name */
    public final a f20981s;

    /* renamed from: t  reason: collision with root package name */
    public final a f20982t;

    public /* synthetic */ C2527V(a aVar, a aVar2, int i6) {
        this.f20980r = i6;
        this.f20981s = aVar;
        this.f20982t = aVar2;
    }

    public final Object get() {
        switch (this.f20980r) {
            case 0:
                return new C2526U((C2541e0) this.f20981s.get(), (C2543f0) this.f20982t.get());
            default:
                return new j((o) this.f20981s.get(), (o) this.f20982t.get());
        }
    }
}
