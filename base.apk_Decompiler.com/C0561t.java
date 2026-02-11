package androidx.fragment.app;

import android.app.Dialog;
import android.view.View;

/* renamed from: androidx.fragment.app.t  reason: case insensitive filesystem */
public final class C0561t extends P {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ P f8035r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0562u f8036s;

    public C0561t(C0562u uVar, P p6) {
        this.f8036s = uVar;
        this.f8035r = p6;
    }

    public final View b(int i6) {
        P p6 = this.f8035r;
        if (p6.c()) {
            return p6.b(i6);
        }
        Dialog dialog = this.f8036s.f8039A;
        if (dialog != null) {
            return dialog.findViewById(i6);
        }
        return null;
    }

    public final boolean c() {
        if (this.f8035r.c() || this.f8036s.E) {
            return true;
        }
        return false;
    }
}
