package T;

import Y4.l;
import c5.C0686c;
import d5.a;
import e5.C2254g;
import m5.p;
import w4.C2801C;

/* renamed from: T.q  reason: case insensitive filesystem */
public final class C0418q extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public /* synthetic */ Object f5848r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ l0 f5849s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0418q(l0 l0Var, C0686c cVar) {
        super(2, cVar);
        this.f5849s = l0Var;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        C0418q qVar = new C0418q(this.f5849s, cVar);
        qVar.f5848r = obj;
        return qVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C0418q) create((l0) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    public final Object invokeSuspend(Object obj) {
        boolean z3;
        a aVar = a.f19221r;
        C2801C.A(obj);
        l0 l0Var = (l0) this.f5848r;
        if (!(l0Var instanceof C0405d) || l0Var.f5829a > this.f5849s.f5829a) {
            z3 = false;
        } else {
            z3 = true;
        }
        return Boolean.valueOf(z3);
    }
}
