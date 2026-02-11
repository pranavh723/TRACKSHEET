package o4;

import Q3.A;
import W.e;
import a4.C0501b;
import android.content.Context;
import m5.l;
import n5.h;
import r4.C2626b;
import r4.C2627c;

/* renamed from: o4.m  reason: case insensitive filesystem */
public final class C2550m implements C2626b {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f21069r;

    /* renamed from: s  reason: collision with root package name */
    public final C2627c f21070s;

    public /* synthetic */ C2550m(C2627c cVar, int i6) {
        this.f21069r = i6;
        this.f21070s = cVar;
    }

    public final Object get() {
        switch (this.f21069r) {
            case 0:
                return new C2549l((C0501b) this.f21070s.f21274r);
            case 1:
                Context context = (Context) this.f21070s.f21274r;
                h.e("appContext", context);
                return e.a(new A((l) C2555r.f21080t), new C2556s(context, 0));
            default:
                return new C2537c0((Context) this.f21070s.f21274r);
        }
    }
}
