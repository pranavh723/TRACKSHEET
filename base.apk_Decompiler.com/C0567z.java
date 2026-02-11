package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.T;

/* renamed from: androidx.fragment.app.z  reason: case insensitive filesystem */
public final class C0567z extends F {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ H f8069a;

    public C0567z(H h6) {
        this.f8069a = h6;
    }

    public final void a() {
        Bundle bundle;
        H h6 = this.f8069a;
        h6.mSavedStateRegistryController.a();
        T.d(h6);
        Bundle bundle2 = h6.mSavedFragmentState;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("registryState");
        } else {
            bundle = null;
        }
        h6.mSavedStateRegistryController.b(bundle);
    }
}
