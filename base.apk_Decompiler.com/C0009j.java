package A5;

import B5.s;
import Y4.l;
import c5.C0686c;
import d5.a;
import e5.C2254g;
import m5.p;
import w4.C2801C;
import x5.C2929t;

/* renamed from: A5.j  reason: case insensitive filesystem */
public final class C0009j extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public int f385r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ o f386s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0009j(o oVar, C0686c cVar) {
        super(2, cVar);
        this.f386s = oVar;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        return new C0009j(this.f386s, cVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C0009j) create((C2929t) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    public final Object invokeSuspend(Object obj) {
        a aVar = a.f19221r;
        int i6 = this.f385r;
        l lVar = l.f6971a;
        if (i6 == 0) {
            C2801C.A(obj);
            this.f385r = 1;
            Object collect = this.f386s.collect(s.f1501r, this);
            if (collect != aVar) {
                collect = lVar;
            }
            if (collect == aVar) {
                return aVar;
            }
            return lVar;
        } else if (i6 == 1) {
            C2801C.A(obj);
            return lVar;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
