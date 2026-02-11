package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import androidx.lifecycle.C0612u;
import androidx.lifecycle.F;

/* renamed from: androidx.fragment.app.s  reason: case insensitive filesystem */
public final class C0560s implements F {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0562u f8032a;

    public C0560s(C0562u uVar) {
        this.f8032a = uVar;
    }

    public final void a(Object obj) {
        if (((C0612u) obj) != null) {
            C0562u uVar = this.f8032a;
            if (uVar.f8048w) {
                View requireView = uVar.requireView();
                if (requireView.getParent() != null) {
                    throw new IllegalStateException("DialogFragment can not be attached to a container view");
                } else if (uVar.f8039A != null) {
                    if (h0.J(3)) {
                        Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + uVar.f8039A);
                    }
                    uVar.f8039A.setContentView(requireView);
                }
            }
        }
    }
}
