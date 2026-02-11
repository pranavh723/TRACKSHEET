package e0;

import Y4.l;
import c5.C0686c;
import d5.a;
import e5.C2254g;
import m5.p;
import w4.C2801C;
import x5.C2929t;

/* renamed from: e0.c  reason: case insensitive filesystem */
public final class C2237c extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public int f19285r;

    /* renamed from: s  reason: collision with root package name */
    public /* synthetic */ Object f19286s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C2254g f19287t;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2237c(p pVar, C0686c cVar) {
        super(2, cVar);
        this.f19287t = (C2254g) pVar;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [e5.g, m5.p] */
    public final C0686c create(Object obj, C0686c cVar) {
        C2237c cVar2 = new C2237c(this.f19287t, cVar);
        cVar2.f19286s = obj;
        return cVar2;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C2237c) create((C2929t) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [e5.g, m5.p] */
    public final Object invokeSuspend(Object obj) {
        Object obj2 = a.f19221r;
        int i6 = this.f19285r;
        if (i6 == 0) {
            C2801C.A(obj);
            this.f19285r = 1;
            if (this.f19287t.invoke((C2929t) this.f19286s, this) == obj2) {
                return obj2;
            }
        } else if (i6 == 1) {
            C2801C.A(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return l.f6971a;
    }
}
