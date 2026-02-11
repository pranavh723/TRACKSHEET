package x3;

import n.C2477s;

/* renamed from: x3.M  reason: case insensitive filesystem */
public final class C2865M {

    /* renamed from: a  reason: collision with root package name */
    public int f22701a;

    /* renamed from: b  reason: collision with root package name */
    public String f22702b;

    /* renamed from: c  reason: collision with root package name */
    public int f22703c;

    /* renamed from: d  reason: collision with root package name */
    public long f22704d;

    /* renamed from: e  reason: collision with root package name */
    public long f22705e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f22706f;

    /* renamed from: g  reason: collision with root package name */
    public int f22707g;

    /* renamed from: h  reason: collision with root package name */
    public String f22708h;

    /* renamed from: i  reason: collision with root package name */
    public String f22709i;
    public byte j;

    public final C2866N a() {
        String str;
        String str2;
        String str3;
        if (this.j == 63 && (str = this.f22702b) != null && (str2 = this.f22708h) != null && (str3 = this.f22709i) != null) {
            return new C2866N(this.f22701a, str, this.f22703c, this.f22704d, this.f22705e, this.f22706f, this.f22707g, str2, str3);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.j & 1) == 0) {
            sb.append(" arch");
        }
        if (this.f22702b == null) {
            sb.append(" model");
        }
        if ((this.j & 2) == 0) {
            sb.append(" cores");
        }
        if ((this.j & 4) == 0) {
            sb.append(" ram");
        }
        if ((this.j & 8) == 0) {
            sb.append(" diskSpace");
        }
        if ((this.j & 16) == 0) {
            sb.append(" simulator");
        }
        if ((this.j & 32) == 0) {
            sb.append(" state");
        }
        if (this.f22708h == null) {
            sb.append(" manufacturer");
        }
        if (this.f22709i == null) {
            sb.append(" modelClass");
        }
        throw new IllegalStateException(C2477s.f("Missing required properties:", sb));
    }
}
