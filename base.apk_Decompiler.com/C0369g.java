package Q3;

import T3.k;

/* renamed from: Q3.g  reason: case insensitive filesystem */
public final class C0369g {

    /* renamed from: a  reason: collision with root package name */
    public final C0368f f5213a;

    /* renamed from: b  reason: collision with root package name */
    public final k f5214b;

    public C0369g(C0368f fVar, k kVar) {
        this.f5213a = fVar;
        this.f5214b = kVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0369g)) {
            return false;
        }
        C0369g gVar = (C0369g) obj;
        if (!this.f5213a.equals(gVar.f5213a) || !this.f5214b.equals(gVar.f5214b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        k kVar = this.f5214b;
        int hashCode = kVar.f5910a.f5905r.hashCode();
        return kVar.f5914e.hashCode() + ((hashCode + ((this.f5213a.hashCode() + 1891) * 31)) * 31);
    }

    public final String toString() {
        return "DocumentViewChange(" + this.f5214b + "," + this.f5213a + ")";
    }
}
