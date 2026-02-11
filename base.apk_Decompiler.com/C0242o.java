package N3;

import Q3.C0365c;
import Q3.E;
import Q3.r;
import Q3.u;

/* renamed from: N3.o  reason: case insensitive filesystem */
public final /* synthetic */ class C0242o implements P {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3520a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0365c f3521b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ u f3522c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ E f3523d;

    public /* synthetic */ C0242o(C0365c cVar, u uVar, E e4, int i6) {
        this.f3520a = i6;
        this.f3521b = cVar;
        this.f3522c = uVar;
        this.f3523d = e4;
    }

    public final void remove() {
        switch (this.f3520a) {
            case 0:
                C0365c cVar = this.f3521b;
                u uVar = this.f3522c;
                E e4 = this.f3523d;
                cVar.f5202c = true;
                uVar.getClass();
                uVar.f5265d.a(new r(uVar, e4, 0));
                return;
            default:
                C0365c cVar2 = this.f3521b;
                u uVar2 = this.f3522c;
                E e6 = this.f3523d;
                cVar2.f5202c = true;
                uVar2.getClass();
                uVar2.f5265d.a(new r(uVar2, e6, 0));
                return;
        }
    }
}
