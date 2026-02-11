package o4;

import T.C0410i;
import X4.a;
import c5.C0691h;
import r4.C2626b;
import r4.C2627c;
import s4.g;

/* renamed from: o4.L  reason: case insensitive filesystem */
public final class C2518L implements C2626b {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f20944r = 1;

    /* renamed from: s  reason: collision with root package name */
    public final a f20945s;

    /* renamed from: t  reason: collision with root package name */
    public final C2627c f20946t;

    public C2518L(a aVar, C2627c cVar) {
        this.f20945s = aVar;
        this.f20946t = cVar;
    }

    public final Object get() {
        switch (this.f20944r) {
            case 0:
                return new C2517K((C0691h) this.f20946t.f21274r, (C0410i) this.f20945s.get());
            default:
                return new g((C2534b) this.f20945s.get(), (C0691h) this.f20946t.f21274r);
        }
    }

    public C2518L(C2627c cVar, a aVar) {
        this.f20946t = cVar;
        this.f20945s = aVar;
    }
}
