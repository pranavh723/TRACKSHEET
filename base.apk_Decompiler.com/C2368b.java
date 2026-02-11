package j1;

import Y4.l;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import c5.C0686c;
import d5.a;
import e5.C2254g;
import m5.p;
import w4.C2801C;
import x5.C2929t;

/* renamed from: j1.b  reason: case insensitive filesystem */
public final class C2368b extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public int f20180r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ ConstraintTrackingWorker f20181s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2368b(ConstraintTrackingWorker constraintTrackingWorker, C0686c cVar) {
        super(2, cVar);
        this.f20181s = constraintTrackingWorker;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        return new C2368b(this.f20181s, cVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C2368b) create((C2929t) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    public final Object invokeSuspend(Object obj) {
        a aVar = a.f19221r;
        int i6 = this.f20180r;
        if (i6 == 0) {
            C2801C.A(obj);
            this.f20180r = 1;
            Object d6 = ConstraintTrackingWorker.d(this.f20181s, this);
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
