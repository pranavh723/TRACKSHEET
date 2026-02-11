package androidx.fragment.app;

import android.view.View;
import n.C2477s;
import n5.h;

/* renamed from: androidx.fragment.app.k  reason: case insensitive filesystem */
public abstract class C0553k {

    /* renamed from: a  reason: collision with root package name */
    public final E0 f7964a;

    public C0553k(E0 e02) {
        h.e("operation", e02);
        this.f7964a = e02;
    }

    public final boolean a() {
        int i6;
        E0 e02 = this.f7964a;
        View view = e02.f7818c.mView;
        if (view != null) {
            i6 = 4;
            if (!(view.getAlpha() == 0.0f && view.getVisibility() == 0)) {
                int visibility = view.getVisibility();
                if (visibility == 0) {
                    i6 = 2;
                } else if (visibility != 4) {
                    if (visibility == 8) {
                        i6 = 3;
                    } else {
                        throw new IllegalArgumentException(C2477s.c(visibility, "Unknown visibility "));
                    }
                }
            }
        } else {
            i6 = 0;
        }
        int i7 = e02.f7816a;
        if (i6 == i7) {
            return true;
        }
        if (i6 == 2 || i7 == 2) {
            return false;
        }
        return true;
    }
}
