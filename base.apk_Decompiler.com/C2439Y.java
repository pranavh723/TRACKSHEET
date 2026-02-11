package n;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* renamed from: n.Y  reason: case insensitive filesystem */
public final class C2439Y implements AdapterView.OnItemSelectedListener {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f20683r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Object f20684s;

    public /* synthetic */ C2439Y(int i6, Object obj) {
        this.f20683r = i6;
        this.f20684s = obj;
    }

    public final void onItemSelected(AdapterView adapterView, View view, int i6, long j) {
        C2458i0 i0Var;
        switch (this.f20683r) {
            case 0:
                if (i6 != -1 && (i0Var = ((C2448d0) this.f20684s).f20706t) != null) {
                    i0Var.setListSelectionHidden(false);
                    return;
                }
                return;
            default:
                ((SearchView) this.f20684s).m(i6);
                return;
        }
    }

    public final void onNothingSelected(AdapterView adapterView) {
        int i6 = this.f20683r;
    }

    private final void a(AdapterView adapterView) {
    }

    private final void b(AdapterView adapterView) {
    }
}
