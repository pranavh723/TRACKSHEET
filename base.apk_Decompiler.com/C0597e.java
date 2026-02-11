package androidx.lifecycle;

import java.util.HashMap;

/* renamed from: androidx.lifecycle.e  reason: case insensitive filesystem */
public final class C0597e implements C0610s {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f8243r;

    /* renamed from: s  reason: collision with root package name */
    public final Object f8244s;

    public /* synthetic */ C0597e(int i6, Object obj) {
        this.f8243r = i6;
        this.f8244s = obj;
    }

    public final void onStateChanged(C0612u uVar, C0606n nVar) {
        switch (this.f8243r) {
            case 0:
                new HashMap();
                C0601i[] iVarArr = (C0601i[]) this.f8244s;
                if (iVarArr.length > 0) {
                    C0601i iVar = iVarArr[0];
                    throw null;
                } else if (iVarArr.length > 0) {
                    C0601i iVar2 = iVarArr[0];
                    throw null;
                } else {
                    return;
                }
            default:
                if (nVar == C0606n.ON_CREATE) {
                    uVar.getLifecycle().b(this);
                    ((U) this.f8244s).b();
                    return;
                }
                throw new IllegalStateException(("Next event must be ON_CREATE, it was " + nVar).toString());
        }
    }
}
