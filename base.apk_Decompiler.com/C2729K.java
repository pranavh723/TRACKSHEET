package v0;

import Y4.l;
import c5.C0686c;
import d5.a;
import e5.C2254g;
import java.util.Set;
import m5.p;
import w4.C2801C;
import x5.C2929t;

/* renamed from: v0.K  reason: case insensitive filesystem */
public final class C2729K extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public int f21943r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Q f21944s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C2737g f21945t;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2729K(Q q6, C2737g gVar, C0686c cVar) {
        super(2, cVar);
        this.f21944s = q6;
        this.f21945t = gVar;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        return new C2729K(this.f21944s, this.f21945t, cVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C2729K) create((C2929t) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    public final Object invokeSuspend(Object obj) {
        a aVar = a.f19221r;
        int i6 = this.f21943r;
        C2737g gVar = this.f21945t;
        if (i6 == 0) {
            C2801C.A(obj);
            Q q6 = this.f21944s;
            this.f21943r = 1;
            obj = Q.b(q6, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                C2801C.A(obj);
            } catch (Throwable th) {
                gVar.a();
                throw th;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Set set = (Set) obj;
        gVar.a();
        return l.f6971a;
    }
}
