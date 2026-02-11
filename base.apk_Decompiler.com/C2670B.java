package u0;

import N.C0204b;
import O.d;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.ads.Gm;

/* renamed from: u0.B  reason: case insensitive filesystem */
public final class C2670B extends C0204b {

    /* renamed from: d  reason: collision with root package name */
    public final C2671C f21567d;

    public C2670B(C2671C c2) {
        this.f21567d = c2;
    }

    public final void b(View view, d dVar) {
        this.f3294a.onInitializeAccessibilityNodeInfo(view, dVar.f3574a);
        C2671C c2 = this.f21567d;
        if (!c2.f21568d.l()) {
            RecyclerView recyclerView = c2.f21568d;
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().getClass();
                RecyclerView.j(view);
            }
        }
    }

    public final boolean c(View view, int i6, Bundle bundle) {
        if (super.c(view, i6, bundle)) {
            return true;
        }
        C2671C c2 = this.f21567d;
        if (!c2.f21568d.l()) {
            RecyclerView recyclerView = c2.f21568d;
            if (recyclerView.getLayoutManager() != null) {
                Gm gm = recyclerView.getLayoutManager().f21644b.f8342r;
            }
        }
        return false;
    }
}
