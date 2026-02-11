package o4;

import Q3.A;
import W.e;
import android.content.Context;
import f3.C2274g;
import m5.l;
import n5.h;
import r4.C2626b;
import r4.C2627c;
import s4.C2646a;

/* renamed from: o4.u  reason: case insensitive filesystem */
public final class C2558u implements C2626b {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f21085r;

    /* renamed from: s  reason: collision with root package name */
    public final C2627c f21086s;

    public /* synthetic */ C2558u(C2627c cVar, int i6) {
        this.f21085r = i6;
        this.f21086s = cVar;
    }

    public final Object get() {
        C2627c cVar = this.f21086s;
        switch (this.f21085r) {
            case 0:
                C2274g gVar = (C2274g) cVar.f21274r;
                h.e("firebaseApp", gVar);
                C2521O o6 = C2521O.f20953a;
                return C2521O.a(gVar);
            case 1:
                Context context = (Context) cVar.f21274r;
                h.e("appContext", context);
                return e.a(new A((l) C2555r.f21081u), new C2556s(context, 1));
            default:
                return new C2646a((Context) cVar.f21274r);
        }
    }
}
