package n4;

import n.C2477s;

/* renamed from: n4.b  reason: case insensitive filesystem */
public final class C2491b {

    /* renamed from: a  reason: collision with root package name */
    public String f20810a;

    /* renamed from: b  reason: collision with root package name */
    public String f20811b;

    /* renamed from: c  reason: collision with root package name */
    public String f20812c;

    /* renamed from: d  reason: collision with root package name */
    public String f20813d;

    /* renamed from: e  reason: collision with root package name */
    public long f20814e;

    /* renamed from: f  reason: collision with root package name */
    public byte f20815f;

    public final C2492c a() {
        if (this.f20815f == 1 && this.f20810a != null && this.f20811b != null && this.f20812c != null && this.f20813d != null) {
            return new C2492c(this.f20810a, this.f20811b, this.f20812c, this.f20813d, this.f20814e);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f20810a == null) {
            sb.append(" rolloutId");
        }
        if (this.f20811b == null) {
            sb.append(" variantId");
        }
        if (this.f20812c == null) {
            sb.append(" parameterKey");
        }
        if (this.f20813d == null) {
            sb.append(" parameterValue");
        }
        if ((1 & this.f20815f) == 0) {
            sb.append(" templateVersion");
        }
        throw new IllegalStateException(C2477s.f("Missing required properties:", sb));
    }
}
