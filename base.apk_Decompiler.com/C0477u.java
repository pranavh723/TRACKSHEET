package Y0;

import Y4.l;
import c5.C0686c;
import d5.a;
import e5.C2254g;
import java.util.concurrent.CancellationException;
import m5.p;
import u.h;
import u.k;
import w4.C2801C;
import x5.C2929t;

/* renamed from: Y0.u  reason: case insensitive filesystem */
public final class C0477u extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public int f6860r;

    /* renamed from: s  reason: collision with root package name */
    public /* synthetic */ Object f6861s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C2254g f6862t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ h f6863u;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0477u(p pVar, h hVar, C0686c cVar) {
        super(2, cVar);
        this.f6862t = (C2254g) pVar;
        this.f6863u = hVar;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [e5.g, m5.p] */
    public final C0686c create(Object obj, C0686c cVar) {
        C0477u uVar = new C0477u(this.f6862t, this.f6863u, cVar);
        uVar.f6861s = obj;
        return uVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C0477u) create((C2929t) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [e5.g, m5.p] */
    public final Object invokeSuspend(Object obj) {
        Object obj2 = a.f19221r;
        int i6 = this.f6860r;
        h hVar = this.f6863u;
        if (i6 == 0) {
            C2801C.A(obj);
            C2929t tVar = (C2929t) this.f6861s;
            ? r12 = this.f6862t;
            this.f6860r = 1;
            obj = r12.invoke(tVar, this);
            if (obj == obj2) {
                return obj2;
            }
        } else if (i6 == 1) {
            try {
                C2801C.A(obj);
            } catch (CancellationException unused) {
                hVar.f21554d = true;
                k kVar = hVar.f21552b;
                if (kVar != null && kVar.f21557s.cancel(true)) {
                    hVar.f21551a = null;
                    hVar.f21552b = null;
                    hVar.f21553c = null;
                }
            } catch (Throwable th) {
                hVar.b(th);
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        hVar.a(obj);
        return l.f6971a;
    }
}
