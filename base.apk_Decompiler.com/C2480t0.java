package n;

import android.view.KeyEvent;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;

/* renamed from: n.t0  reason: case insensitive filesystem */
public final class C2480t0 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchView f20788a;

    public C2480t0(SearchView searchView) {
        this.f20788a = searchView;
    }

    public final boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
        this.f20788a.o();
        return true;
    }
}
