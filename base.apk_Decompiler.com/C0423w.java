package T;

import c5.C0686c;
import d5.a;
import e5.C2254g;
import m5.l;
import w4.C2801C;

/* renamed from: T.w  reason: case insensitive filesystem */
public final class C0423w extends C2254g implements l {

    /* renamed from: r  reason: collision with root package name */
    public int f5867r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ G f5868s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0423w(G g6, C0686c cVar) {
        super(1, cVar);
        this.f5868s = g6;
    }

    public final C0686c create(C0686c cVar) {
        return new C0423w(this.f5868s, cVar);
    }

    public final Object d(Object obj) {
        return ((C0423w) create((C0686c) obj)).invokeSuspend(Y4.l.f6971a);
    }

    public final Object invokeSuspend(Object obj) {
        a aVar = a.f19221r;
        int i6 = this.f5867r;
        if (i6 == 0) {
            C2801C.A(obj);
            this.f5867r = 1;
            Object d6 = this.f5868s.d(this);
            if (d6 == aVar) {
                return aVar;
            }
            return d6;
        } else if (i6 == 1) {
            C2801C.A(obj);
            return obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
