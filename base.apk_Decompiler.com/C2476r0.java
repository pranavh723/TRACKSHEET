package n;

import android.view.View;
import androidx.appcompat.widget.SearchView;

/* renamed from: n.r0  reason: case insensitive filesystem */
public final class C2476r0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchView f20782a;

    public C2476r0(SearchView searchView) {
        this.f20782a = searchView;
    }

    public final void onFocusChange(View view, boolean z3) {
        SearchView searchView = this.f20782a;
        View.OnFocusChangeListener onFocusChangeListener = searchView.f7439e0;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(searchView, z3);
        }
    }
}
