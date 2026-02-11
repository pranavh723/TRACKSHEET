package r1;

/* renamed from: r1.b  reason: case insensitive filesystem */
public final class C2620b {

    /* renamed from: a  reason: collision with root package name */
    public final Integer f21256a;

    public C2620b(Integer num) {
        this.f21256a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2620b)) {
            return false;
        }
        C2620b bVar = (C2620b) obj;
        Integer num = this.f21256a;
        if (num != null) {
            return num.equals(bVar.f21256a);
        }
        if (bVar.f21256a == null) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        Integer num = this.f21256a;
        if (num == null) {
            i6 = 0;
        } else {
            i6 = num.hashCode();
        }
        return i6 ^ 1000003;
    }

    public final String toString() {
        return "ProductData{productId=" + this.f21256a + "}";
    }
}
