package r1;

/* renamed from: r1.a  reason: case insensitive filesystem */
public final class C2619a {

    /* renamed from: a  reason: collision with root package name */
    public final Object f21253a;

    /* renamed from: b  reason: collision with root package name */
    public final d f21254b;

    /* renamed from: c  reason: collision with root package name */
    public final C2620b f21255c;

    public C2619a(Object obj, d dVar, C2620b bVar) {
        this.f21253a = obj;
        this.f21254b = dVar;
        this.f21255c = bVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2619a) {
            C2619a aVar = (C2619a) obj;
            aVar.getClass();
            if (this.f21253a.equals(aVar.f21253a) && this.f21254b.equals(aVar.f21254b)) {
                C2620b bVar = aVar.f21255c;
                C2620b bVar2 = this.f21255c;
                if (bVar2 != null ? !bVar2.equals(bVar) : bVar != null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = ((((1000003 * 1000003) ^ this.f21253a.hashCode()) * 1000003) ^ this.f21254b.hashCode()) * 1000003;
        C2620b bVar = this.f21255c;
        if (bVar == null) {
            i6 = 0;
        } else {
            i6 = bVar.hashCode();
        }
        return (hashCode ^ i6) * 1000003;
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.f21253a + ", priority=" + this.f21254b + ", productData=" + this.f21255c + ", eventContext=null}";
    }
}
