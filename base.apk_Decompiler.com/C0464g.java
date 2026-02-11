package Y0;

import Y4.l;
import androidx.work.CoroutineWorker;
import c5.C0686c;
import d5.a;
import e5.C2254g;
import m5.p;
import w4.C2801C;
import x5.C2929t;

/* renamed from: Y0.g  reason: case insensitive filesystem */
public final class C0464g extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public int f6830r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ CoroutineWorker f6831s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0464g(CoroutineWorker coroutineWorker, C0686c cVar) {
        super(2, cVar);
        this.f6831s = coroutineWorker;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        return new C0464g(this.f6831s, cVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        l lVar = l.f6971a;
        ((C0464g) create((C2929t) obj, (C0686c) obj2)).invokeSuspend(lVar);
        return lVar;
    }

    public final Object invokeSuspend(Object obj) {
        a aVar = a.f19221r;
        int i6 = this.f6830r;
        if (i6 == 0) {
            C2801C.A(obj);
            this.f6830r = 1;
            this.f6831s.getClass();
            throw new IllegalStateException("Not implemented");
        } else if (i6 == 1) {
            C2801C.A(obj);
            return obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
