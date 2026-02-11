package x3;

import n.C2477s;

/* renamed from: x3.A  reason: case insensitive filesystem */
public final class C2853A {

    /* renamed from: a  reason: collision with root package name */
    public String f22622a;

    /* renamed from: b  reason: collision with root package name */
    public String f22623b;

    /* renamed from: c  reason: collision with root package name */
    public int f22624c;

    /* renamed from: d  reason: collision with root package name */
    public String f22625d;

    /* renamed from: e  reason: collision with root package name */
    public String f22626e;

    /* renamed from: f  reason: collision with root package name */
    public String f22627f;

    /* renamed from: g  reason: collision with root package name */
    public String f22628g;

    /* renamed from: h  reason: collision with root package name */
    public String f22629h;

    /* renamed from: i  reason: collision with root package name */
    public String f22630i;
    public C2862J j;

    /* renamed from: k  reason: collision with root package name */
    public C2859G f22631k;

    /* renamed from: l  reason: collision with root package name */
    public C2856D f22632l;

    /* renamed from: m  reason: collision with root package name */
    public byte f22633m;

    public final C2854B a() {
        if (this.f22633m == 1 && this.f22622a != null && this.f22623b != null && this.f22625d != null && this.f22629h != null && this.f22630i != null) {
            return new C2854B(this.f22622a, this.f22623b, this.f22624c, this.f22625d, this.f22626e, this.f22627f, this.f22628g, this.f22629h, this.f22630i, this.j, this.f22631k, this.f22632l);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f22622a == null) {
            sb.append(" sdkVersion");
        }
        if (this.f22623b == null) {
            sb.append(" gmpAppId");
        }
        if ((1 & this.f22633m) == 0) {
            sb.append(" platform");
        }
        if (this.f22625d == null) {
            sb.append(" installationUuid");
        }
        if (this.f22629h == null) {
            sb.append(" buildVersion");
        }
        if (this.f22630i == null) {
            sb.append(" displayVersion");
        }
        throw new IllegalStateException(C2477s.f("Missing required properties:", sb));
    }
}
