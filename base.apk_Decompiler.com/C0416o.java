package T;

import A5.C0007h;
import Y4.l;
import c5.C0686c;
import d5.a;
import e5.C2254g;
import m5.p;
import w4.C2801C;

/* renamed from: T.o  reason: case insensitive filesystem */
public final class C0416o extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public int f5843r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ P f5844s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0416o(P p6, C0686c cVar) {
        super(2, cVar);
        this.f5844s = p6;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        return new C0416o(this.f5844s, cVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C0416o) create((C0007h) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    public final Object invokeSuspend(Object obj) {
        a aVar = a.f19221r;
        int i6 = this.f5843r;
        if (i6 == 0) {
            C2801C.A(obj);
            this.f5843r = 1;
            if (P.d(this.f5844s, this) == aVar) {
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
