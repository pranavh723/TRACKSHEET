package Y0;

import android.net.Uri;
import n5.h;

/* renamed from: Y0.d  reason: case insensitive filesystem */
public final class C0461d {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f6817a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f6818b;

    public C0461d(boolean z3, Uri uri) {
        this.f6817a = uri;
        this.f6818b = z3;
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
        if (!C0461d.class.equals(cls)) {
            return false;
        }
        h.c("null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger", obj);
        C0461d dVar = (C0461d) obj;
        if (h.a(this.f6817a, dVar.f6817a) && this.f6818b == dVar.f6818b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f6818b) + (this.f6817a.hashCode() * 31);
    }
}
