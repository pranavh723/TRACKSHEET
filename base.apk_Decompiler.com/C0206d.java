package N;

import android.view.DisplayCutout;
import java.util.Objects;

/* renamed from: N.d  reason: case insensitive filesystem */
public final class C0206d {

    /* renamed from: a  reason: collision with root package name */
    public final DisplayCutout f3307a;

    public C0206d(DisplayCutout displayCutout) {
        this.f3307a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0206d.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f3307a, ((C0206d) obj).f3307a);
    }

    public final int hashCode() {
        return this.f3307a.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f3307a + "}";
    }
}
