package N3;

/* renamed from: N3.k  reason: case insensitive filesystem */
public final class C0238k {

    /* renamed from: a  reason: collision with root package name */
    public final C0237j f3505a;

    /* renamed from: b  reason: collision with root package name */
    public final c0 f3506b;

    /* renamed from: c  reason: collision with root package name */
    public final int f3507c;

    /* renamed from: d  reason: collision with root package name */
    public final int f3508d;

    public C0238k(c0 c0Var, C0237j jVar, int i6, int i7) {
        this.f3505a = jVar;
        this.f3506b = c0Var;
        this.f3507c = i6;
        this.f3508d = i7;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0238k) {
            C0238k kVar = (C0238k) obj;
            if (!this.f3505a.equals(kVar.f3505a) || !this.f3506b.equals(kVar.f3506b) || this.f3507c != kVar.f3507c || this.f3508d != kVar.f3508d) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f3506b.hashCode() + (this.f3505a.hashCode() * 31)) * 31) + this.f3507c) * 31) + this.f3508d;
    }
}
