package N;

import B2.D;
import android.os.Build;
import androidx.core.widget.NestedScrollView;

/* renamed from: N.s  reason: case insensitive filesystem */
public final class C0220s {

    /* renamed from: a  reason: collision with root package name */
    public final r f3333a;

    public C0220s(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f3333a = new C0219q(nestedScrollView);
        } else {
            this.f3333a = new D(13);
        }
    }
}
