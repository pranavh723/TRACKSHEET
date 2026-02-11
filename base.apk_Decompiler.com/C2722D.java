package v0;

import Y4.l;
import c5.C0686c;
import d5.a;
import e5.C2254g;
import m5.p;
import w4.C2801C;
import x5.C2929t;

/* renamed from: v0.D  reason: case insensitive filesystem */
public final class C2722D extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public int f21916r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Q f21917s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2722D(Q q6, C0686c cVar) {
        super(2, cVar);
        this.f21917s = q6;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        return new C2722D(this.f21917s, cVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C2722D) create((C2929t) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    public final Object invokeSuspend(Object obj) {
        a aVar = a.f19221r;
        int i6 = this.f21916r;
        if (i6 == 0) {
            C2801C.A(obj);
            this.f21916r = 1;
            if (this.f21917s.f(this) == aVar) {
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
