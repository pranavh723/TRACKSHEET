package n;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import androidx.appcompat.widget.SearchView;

/* renamed from: n.p0  reason: case insensitive filesystem */
public final class C2472p0 implements TextWatcher {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ SearchView f20779r;

    public C2472p0(SearchView searchView) {
        this.f20779r = searchView;
    }

    public final void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        SearchView searchView = this.f20779r;
        Editable text = searchView.f7420G.getText();
        searchView.f7448p0 = text;
        boolean isEmpty = TextUtils.isEmpty(text);
        searchView.t(!isEmpty);
        int i9 = 8;
        if (searchView.f7447o0 && !searchView.f7442h0 && isEmpty) {
            searchView.f7424L.setVisibility(8);
            i9 = 0;
        }
        searchView.f7426N.setVisibility(i9);
        searchView.p();
        searchView.s();
        charSequence.toString();
    }

    public final void afterTextChanged(Editable editable) {
    }

    public final void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
    }
}
