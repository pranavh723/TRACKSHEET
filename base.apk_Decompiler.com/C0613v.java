package androidx.lifecycle;

import n5.h;

/* renamed from: androidx.lifecycle.v  reason: case insensitive filesystem */
public final class C0613v {

    /* renamed from: a  reason: collision with root package name */
    public C0607o f8257a;

    /* renamed from: b  reason: collision with root package name */
    public C0610s f8258b;

    public final void a(C0612u uVar, C0606n nVar) {
        C0607o a6 = nVar.a();
        C0607o oVar = this.f8257a;
        h.e("state1", oVar);
        if (a6.compareTo(oVar) < 0) {
            oVar = a6;
        }
        this.f8257a = oVar;
        this.f8258b.onStateChanged(uVar, nVar);
        this.f8257a = a6;
    }
}
