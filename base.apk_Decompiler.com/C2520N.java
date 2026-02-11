package o4;

/* renamed from: o4.N  reason: case insensitive filesystem */
public final class C2520N {

    /* renamed from: a  reason: collision with root package name */
    public final C2528W f20951a;

    /* renamed from: b  reason: collision with root package name */
    public final C2534b f20952b;

    public C2520N(C2528W w6, C2534b bVar) {
        this.f20951a = w6;
        this.f20952b = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2520N)) {
            return false;
        }
        C2520N n6 = (C2520N) obj;
        n6.getClass();
        if (this.f20951a.equals(n6.f20951a) && this.f20952b.equals(n6.f20952b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f20951a.hashCode();
        return this.f20952b.hashCode() + ((hashCode + (C2551n.SESSION_START.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + C2551n.SESSION_START + ", sessionData=" + this.f20951a + ", applicationInfo=" + this.f20952b + ')';
    }
}
