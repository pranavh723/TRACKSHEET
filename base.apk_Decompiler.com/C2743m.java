package v0;

import A5.G;
import Y4.l;
import Z4.j;
import c5.C0686c;
import d5.a;
import e5.C2254g;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import m5.p;
import n5.h;
import w4.C2801C;
import x5.C2929t;

/* renamed from: v0.m  reason: case insensitive filesystem */
public final class C2743m extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public Set f22036r;

    /* renamed from: s  reason: collision with root package name */
    public int f22037s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ String[] f22038t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ C2745o f22039u;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2743m(String[] strArr, C2745o oVar, C0686c cVar) {
        super(2, cVar);
        this.f22038t = strArr;
        this.f22039u = oVar;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        return new C2743m(this.f22038t, this.f22039u, cVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C2743m) create((C2929t) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    /* JADX INFO: finally extract failed */
    public final Object invokeSuspend(Object obj) {
        Set set;
        a aVar = a.f19221r;
        int i6 = this.f22037s;
        C2745o oVar = this.f22039u;
        if (i6 == 0) {
            C2801C.A(obj);
            String[] strArr = this.f22038t;
            Object[] copyOf = Arrays.copyOf(strArr, strArr.length);
            h.e("elements", copyOf);
            Set K4 = j.K(copyOf);
            G g6 = oVar.f22048h;
            this.f22036r = K4;
            this.f22037s = 1;
            if (g6.emit(K4, this) == aVar) {
                return aVar;
            }
            set = K4;
        } else if (i6 == 1) {
            set = this.f22036r;
            C2801C.A(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C2741k kVar = oVar.f22042b;
        h.e("tables", set);
        ReentrantLock reentrantLock = kVar.f22028e;
        reentrantLock.lock();
        try {
            List<t> k0 = Z4.l.k0(kVar.f22027d.values());
            reentrantLock.unlock();
            for (t tVar : k0) {
                tVar.f22061a.getClass();
            }
            return l.f6971a;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
