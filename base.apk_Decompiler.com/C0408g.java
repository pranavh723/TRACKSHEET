package T;

import c5.C0686c;
import d5.a;
import e5.C2254g;
import m5.l;
import w4.C2801C;

/* renamed from: T.g  reason: case insensitive filesystem */
public final class C0408g extends C2254g implements l {

    /* renamed from: r  reason: collision with root package name */
    public int f5790r;

    public final C0686c create(C0686c cVar) {
        return new C2254g(1, cVar);
    }

    public final Object d(Object obj) {
        Y4.l lVar = Y4.l.f6971a;
        ((C0408g) create((C0686c) obj)).invokeSuspend(lVar);
        return lVar;
    }

    public final Object invokeSuspend(Object obj) {
        a aVar = a.f19221r;
        int i6 = this.f5790r;
        if (i6 == 0) {
            C2801C.A(obj);
            this.f5790r = 1;
            throw null;
        } else if (i6 == 1) {
            C2801C.A(obj);
            return Y4.l.f6971a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
