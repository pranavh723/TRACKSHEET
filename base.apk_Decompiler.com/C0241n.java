package N3;

import G2.j;
import T3.k;
import W5.b;
import java.util.concurrent.ExecutionException;

/* renamed from: N3.n  reason: case insensitive filesystem */
public final /* synthetic */ class C0241n implements C0245s {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3516a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ j f3517b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ j f3518c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ i0 f3519d;

    public /* synthetic */ C0241n(j jVar, j jVar2, i0 i0Var, int i6) {
        this.f3516a = i6;
        this.f3517b = jVar;
        this.f3518c = jVar2;
        this.f3519d = i0Var;
    }

    public final void a(Object obj, J j) {
        boolean z3;
        switch (this.f3516a) {
            case 0:
                j jVar = this.f3518c;
                r rVar = (r) obj;
                j jVar2 = this.f3517b;
                if (j != null) {
                    jVar2.a(j);
                    return;
                }
                try {
                    ((P) b.e(jVar.f2110a)).remove();
                    k kVar = rVar.f3533c;
                    boolean z6 = false;
                    if (kVar != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z7 = rVar.f3534d.f3496b;
                    if (z3 || !z7) {
                        if (kVar != null) {
                            z6 = true;
                        }
                        if (z6 && z7) {
                            if (this.f3519d == i0.f3498s) {
                                jVar2.a(new J("Failed to get document from server. (However, this document does exist in the local cache. Run again without setting source to SERVER to retrieve the cached document.)", I.UNAVAILABLE));
                                return;
                            }
                        }
                        jVar2.b(rVar);
                        return;
                    }
                    jVar2.a(new J("Failed to get document because the client is offline.", I.UNAVAILABLE));
                    return;
                } catch (ExecutionException e4) {
                    AssertionError assertionError = new AssertionError("INTERNAL ASSERTION FAILED: ".concat("Failed to register a listener for a single document"));
                    assertionError.initCause(e4);
                    throw assertionError;
                } catch (InterruptedException e6) {
                    Thread.currentThread().interrupt();
                    AssertionError assertionError2 = new AssertionError("INTERNAL ASSERTION FAILED: ".concat("Failed to register a listener for a single document"));
                    assertionError2.initCause(e6);
                    throw assertionError2;
                }
            default:
                j jVar3 = this.f3518c;
                e0 e0Var = (e0) obj;
                j jVar4 = this.f3517b;
                if (j != null) {
                    jVar4.a(j);
                    return;
                }
                try {
                    ((P) b.e(jVar3.f2110a)).remove();
                    if (e0Var.f3485w.f3496b) {
                        if (this.f3519d == i0.f3498s) {
                            jVar4.a(new J("Failed to get documents from server. (However, these documents may exist in the local cache. Run again without setting source to SERVER to retrieve the cached documents.)", I.UNAVAILABLE));
                            return;
                        }
                    }
                    jVar4.b(e0Var);
                    return;
                } catch (ExecutionException e7) {
                    AssertionError assertionError3 = new AssertionError("INTERNAL ASSERTION FAILED: ".concat("Failed to register a listener for a query result"));
                    assertionError3.initCause(e7);
                    throw assertionError3;
                } catch (InterruptedException e8) {
                    Thread.currentThread().interrupt();
                    AssertionError assertionError4 = new AssertionError("INTERNAL ASSERTION FAILED: ".concat("Failed to register a listener for a query result"));
                    assertionError4.initCause(e8);
                    throw assertionError4;
                }
        }
    }
}
