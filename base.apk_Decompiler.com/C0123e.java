package J0;

import android.view.ViewGroup;
import com.google.android.gms.internal.measurement.M1;

/* renamed from: J0.e  reason: case insensitive filesystem */
public final class C0123e extends u {

    /* renamed from: a  reason: collision with root package name */
    public boolean f2412a = false;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ViewGroup f2413b;

    public C0123e(ViewGroup viewGroup) {
        this.f2413b = viewGroup;
    }

    public final void a() {
        M1.p(this.f2413b, false);
    }

    public final void c() {
        M1.p(this.f2413b, true);
    }

    public final void d() {
        M1.p(this.f2413b, false);
        this.f2412a = true;
    }

    public final void e(t tVar) {
        if (!this.f2412a) {
            M1.p(this.f2413b, false);
        }
        tVar.w(this);
    }
}
