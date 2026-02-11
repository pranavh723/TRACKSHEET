package e0;

/* renamed from: e0.a  reason: case insensitive filesystem */
public final class C2235a {

    /* renamed from: a  reason: collision with root package name */
    public final int f19281a;

    public C2235a(int i6) {
        this.f19281a = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C2235a) && this.f19281a == ((C2235a) obj).f19281a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f19281a);
    }

    public final String toString() {
        return "AppWidgetId(appWidgetId=" + this.f19281a + ')';
    }
}
