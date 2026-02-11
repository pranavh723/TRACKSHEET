package v0;

import Y4.l;
import c5.C0686c;
import d5.a;
import e5.C2254g;
import m5.p;
import w4.C2801C;
import x5.C2929t;

/* renamed from: v0.i  reason: case insensitive filesystem */
public final class C2739i extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public int f22020r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C2741k f22021s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2739i(C2741k kVar, C0686c cVar) {
        super(2, cVar);
        this.f22021s = kVar;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        return new C2739i(this.f22021s, cVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C2739i) create((C2929t) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    public final Object invokeSuspend(Object obj) {
        a aVar = a.f19221r;
        int i6 = this.f22020r;
        if (i6 == 0) {
            C2801C.A(obj);
            C2741k kVar = this.f22021s;
            this.f22020r = 1;
            if (kVar.f22026c.f(this) == aVar) {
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
