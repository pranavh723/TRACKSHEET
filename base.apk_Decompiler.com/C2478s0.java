package n;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import com.stoopidideas.attendex.R;

/* renamed from: n.s0  reason: case insensitive filesystem */
public final class C2478s0 implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchView f20783a;

    public C2478s0(SearchView searchView) {
        this.f20783a = searchView;
    }

    public final void onLayoutChange(View view, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        SearchView searchView = this.f20783a;
        View view2 = searchView.f7427O;
        if (view2.getWidth() > 1) {
            Resources resources = searchView.getContext().getResources();
            int paddingLeft = searchView.I.getPaddingLeft();
            Rect rect = new Rect();
            boolean a6 = T0.a(searchView);
            if (searchView.f7441g0) {
                i14 = resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width);
            } else {
                i14 = 0;
            }
            SearchView.SearchAutoComplete searchAutoComplete = searchView.f7420G;
            searchAutoComplete.getDropDownBackground().getPadding(rect);
            if (a6) {
                i15 = -rect.left;
            } else {
                i15 = paddingLeft - (rect.left + i14);
            }
            searchAutoComplete.setDropDownHorizontalOffset(i15);
            searchAutoComplete.setDropDownWidth((((view2.getWidth() + rect.left) + rect.right) + i14) - paddingLeft);
        }
    }
}
