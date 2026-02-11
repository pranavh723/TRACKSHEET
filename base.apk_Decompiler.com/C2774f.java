package w2;

import W1.l;
import android.app.Application;
import android.content.ContextWrapper;

/* renamed from: w2.f  reason: case insensitive filesystem */
public final class C2774f implements I {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f22201r;

    /* renamed from: s  reason: collision with root package name */
    public final l f22202s;

    public /* synthetic */ C2774f(l lVar, int i6) {
        this.f22201r = i6;
        this.f22202s = lVar;
    }

    public final Object a() {
        switch (this.f22201r) {
            case 0:
                return new C2773e((Application) this.f22202s.f6343s);
            default:
                return new ContextWrapper((Application) this.f22202s.f6343s);
        }
    }
}
