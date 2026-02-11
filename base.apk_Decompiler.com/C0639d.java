package c0;

import android.util.Log;
import androidx.fragment.app.H;
import androidx.fragment.app.h0;
import n5.h;

/* renamed from: c0.d  reason: case insensitive filesystem */
public abstract class C0639d {

    /* renamed from: a  reason: collision with root package name */
    public static final C0638c f8483a = C0638c.f8482a;

    public static C0638c a(H h6) {
        while (h6 != null) {
            if (h6.isAdded()) {
                h.d("declaringFragment.parentFragmentManager", h6.getParentFragmentManager());
            }
            h6 = h6.getParentFragment();
        }
        return f8483a;
    }

    public static void b(i iVar) {
        if (h0.J(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(iVar.f8485r.getClass().getName()), iVar);
        }
    }

    public static final void c(H h6, String str) {
        h.e("fragment", h6);
        h.e("previousFragmentId", str);
        b(new i(h6, "Attempting to reuse fragment " + h6 + " with previous ID " + str));
        a(h6).getClass();
    }
}
