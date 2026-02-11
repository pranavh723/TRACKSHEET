package P0;

import A.d;
import android.graphics.Rect;
import n.C2477s;
import n5.h;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final int f4449a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4450b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4451c;

    /* renamed from: d  reason: collision with root package name */
    public final int f4452d;

    public b(Rect rect) {
        int i6 = rect.left;
        int i7 = rect.top;
        int i8 = rect.right;
        int i9 = rect.bottom;
        this.f4449a = i6;
        this.f4450b = i7;
        this.f4451c = i8;
        this.f4452d = i9;
        if (i6 > i8) {
            throw new IllegalArgumentException(d.g(i6, i8, "Left must be less than or equal to right, left: ", ", right: ").toString());
        } else if (i7 > i9) {
            throw new IllegalArgumentException(d.g(i7, i9, "top must be less than or equal to bottom, top: ", ", bottom: ").toString());
        }
    }

    public final Rect a() {
        return new Rect(this.f4449a, this.f4450b, this.f4451c, this.f4452d);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!b.class.equals(cls)) {
            return false;
        }
        h.c("null cannot be cast to non-null type androidx.window.core.Bounds", obj);
        b bVar = (b) obj;
        if (this.f4449a == bVar.f4449a && this.f4450b == bVar.f4450b && this.f4451c == bVar.f4451c && this.f4452d == bVar.f4452d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f4449a * 31) + this.f4450b) * 31) + this.f4451c) * 31) + this.f4452d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(b.class.getSimpleName());
        sb.append(" { [");
        sb.append(this.f4449a);
        sb.append(',');
        sb.append(this.f4450b);
        sb.append(',');
        sb.append(this.f4451c);
        sb.append(',');
        return C2477s.g(sb, this.f4452d, "] }");
    }
}
