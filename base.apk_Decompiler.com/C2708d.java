package u5;

import Y4.a;
import java.util.Iterator;
import m5.l;
import m5.p;
import n5.h;
import v5.C2761b;

/* renamed from: u5.d  reason: case insensitive filesystem */
public final class C2708d implements C2709e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f21857a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f21858b;

    /* renamed from: c  reason: collision with root package name */
    public final a f21859c;

    public /* synthetic */ C2708d(Object obj, l lVar, int i6) {
        this.f21857a = i6;
        this.f21858b = obj;
        this.f21859c = lVar;
    }

    public final Iterator iterator() {
        switch (this.f21857a) {
            case 0:
                return new C2707c(this);
            case 1:
                return new C2712h(this);
            default:
                return new C2761b(this);
        }
    }

    public C2708d(CharSequence charSequence, p pVar) {
        this.f21857a = 2;
        h.e("input", charSequence);
        this.f21858b = charSequence;
        this.f21859c = pVar;
    }
}
