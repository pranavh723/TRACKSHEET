package B2;

public enum M0 {
    UNINITIALIZED("uninitialized"),
    POLICY("eu_consent_policy"),
    DENIED("denied"),
    GRANTED("granted");
    

    /* renamed from: r  reason: collision with root package name */
    public final String f785r;

    /* access modifiers changed from: public */
    M0(String str) {
        this.f785r = str;
    }

    public final String toString() {
        return this.f785r;
    }
}
