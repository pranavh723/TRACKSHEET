package Q3;

/* renamed from: Q3.j  reason: case insensitive filesystem */
public enum C0372j {
    LESS_THAN("<"),
    LESS_THAN_OR_EQUAL("<="),
    EQUAL("=="),
    NOT_EQUAL("!="),
    GREATER_THAN(">"),
    GREATER_THAN_OR_EQUAL(">="),
    ARRAY_CONTAINS("array_contains"),
    ARRAY_CONTAINS_ANY("array_contains_any"),
    IN("in"),
    NOT_IN("not_in");
    

    /* renamed from: r  reason: collision with root package name */
    public final String f5232r;

    /* access modifiers changed from: public */
    C0372j(String str) {
        this.f5232r = str;
    }

    public final String toString() {
        return this.f5232r;
    }
}
