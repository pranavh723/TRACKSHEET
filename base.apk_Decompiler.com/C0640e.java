package c0;

import android.view.ViewGroup;
import androidx.fragment.app.H;
import n5.h;

/* renamed from: c0.e  reason: case insensitive filesystem */
public final class C0640e extends i {

    /* renamed from: s  reason: collision with root package name */
    public final ViewGroup f8484s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0640e(H h6, ViewGroup viewGroup, int i6) {
        super(h6, "Attempting to use <fragment> tag to add fragment " + h6 + " to container " + viewGroup);
        switch (i6) {
            case 1:
                h.e("fragment", h6);
                super(h6, "Attempting to add fragment " + h6 + " to container " + viewGroup + " which is not a FragmentContainerView");
                this.f8484s = viewGroup;
                return;
            default:
                this.f8484s = viewGroup;
                return;
        }
    }
}
