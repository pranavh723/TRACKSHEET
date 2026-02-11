package o4;

import A5.o;
import T.C0410i;
import c1.l;
import c5.C0686c;
import c5.C0691h;
import java.util.concurrent.atomic.AtomicReference;
import n5.h;
import x5.C2928s;
import x5.C2930u;
import x5.C2931v;

/* renamed from: o4.K  reason: case insensitive filesystem */
public final class C2517K {

    /* renamed from: a  reason: collision with root package name */
    public final C0691h f20940a;

    /* renamed from: b  reason: collision with root package name */
    public final C0410i f20941b;

    /* renamed from: c  reason: collision with root package name */
    public final AtomicReference f20942c = new AtomicReference();

    /* renamed from: d  reason: collision with root package name */
    public final o f20943d;

    public C2517K(C0691h hVar, C0410i iVar) {
        h.e("backgroundDispatcher", hVar);
        h.e("dataStore", iVar);
        this.f20940a = hVar;
        this.f20941b = iVar;
        this.f20943d = new o(6, new o(1, iVar.getData(), new l(3, (C0686c) null, 1)), this);
        C2931v.p(C2931v.b(hVar), (C2928s) null, (C2930u) null, new C2512F(this, (C0686c) null), 3);
    }
}
