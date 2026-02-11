package Y0;

import Y4.l;
import androidx.work.CoroutineWorker;
import c5.C0686c;
import d5.a;
import e5.C2254g;
import m5.p;
import w4.C2801C;
import x5.C2929t;

/* renamed from: Y0.h  reason: case insensitive filesystem */
public final class C0465h extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public int f6832r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ CoroutineWorker f6833s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0465h(CoroutineWorker coroutineWorker, C0686c cVar) {
        super(2, cVar);
        this.f6833s = coroutineWorker;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        return new C0465h(this.f6833s, cVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C0465h) create((C2929t) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    public final Object invokeSuspend(Object obj) {
        a aVar = a.f19221r;
        int i6 = this.f6832r;
        if (i6 == 0) {
            C2801C.A(obj);
            this.f6832r = 1;
            Object a6 = this.f6833s.a(this);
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
