package N;

import android.view.ScrollFeedbackProvider;
import androidx.core.widget.NestedScrollView;

/* renamed from: N.q  reason: case insensitive filesystem */
public final class C0219q implements r {

    /* renamed from: r  reason: collision with root package name */
    public final ScrollFeedbackProvider f3332r;

    public C0219q(NestedScrollView nestedScrollView) {
        this.f3332r = ScrollFeedbackProvider.createProvider(nestedScrollView);
    }

    public final void c(int i6, int i7, int i8, boolean z3) {
        this.f3332r.onScrollLimit(i6, i7, i8, z3);
    }

    public final void k(int i6, int i7, int i8, int i9) {
        this.f3332r.onScrollProgress(i6, i7, i8, i9);
    }
}
