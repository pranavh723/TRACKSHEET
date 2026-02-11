package o4;

import A5.o;
import Y4.l;
import c5.C0686c;
import d5.a;
import e5.C2254g;
import m5.p;
import w4.C2801C;
import x5.C2929t;

/* renamed from: o4.F  reason: case insensitive filesystem */
public final class C2512F extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public int f20929r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C2517K f20930s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2512F(C2517K k5, C0686c cVar) {
        super(2, cVar);
        this.f20930s = k5;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        return new C2512F(this.f20930s, cVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C2512F) create((C2929t) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    public final Object invokeSuspend(Object obj) {
        a aVar = a.f19221r;
        int i6 = this.f20929r;
        if (i6 == 0) {
            C2801C.A(obj);
            C2517K k5 = this.f20930s;
            o oVar = k5.f20943d;
            Q0.a aVar2 = new Q0.a(2, k5);
            this.f20929r = 1;
            if (oVar.collect(aVar2, this) == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            C2801C.A(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return l.f6971a;
    }
}
