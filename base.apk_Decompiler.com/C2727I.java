package v0;

import Y4.l;
import c5.C0686c;
import d5.a;
import e5.C2254g;
import m5.p;
import w4.C2801C;
import x0.o;

/* renamed from: v0.I  reason: case insensitive filesystem */
public final class C2727I extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public int f21937r;

    /* renamed from: s  reason: collision with root package name */
    public /* synthetic */ Object f21938s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Q f21939t;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2727I(Q q6, C0686c cVar) {
        super(2, cVar);
        this.f21939t = q6;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        C2727I i6 = new C2727I(this.f21939t, cVar);
        i6.f21938s = obj;
        return i6;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C2727I) create((o) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    public final Object invokeSuspend(Object obj) {
        a aVar = a.f19221r;
        int i6 = this.f21937r;
        if (i6 == 0) {
            C2801C.A(obj);
            this.f21937r = 1;
            Object a6 = Q.a(this.f21939t, (o) this.f21938s, this);
            if (a6 == aVar) {
                return aVar;
            }
            return a6;
        } else if (i6 == 1) {
            C2801C.A(obj);
            return obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
