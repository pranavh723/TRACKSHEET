package T;

import Y4.l;
import c5.C0686c;
import d5.a;
import e5.C2254g;
import m5.p;
import w4.C2801C;

/* renamed from: T.p  reason: case insensitive filesystem */
public final class C0417p extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public /* synthetic */ Object f5847r;

    /* JADX WARNING: type inference failed for: r0v0, types: [e5.g, T.p, c5.c] */
    public final C0686c create(Object obj, C0686c cVar) {
        ? gVar = new C2254g(2, cVar);
        gVar.f5847r = obj;
        return gVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C0417p) create((l0) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    public final Object invokeSuspend(Object obj) {
        a aVar = a.f19221r;
        C2801C.A(obj);
        return Boolean.valueOf(!(((l0) this.f5847r) instanceof b0));
    }
}
