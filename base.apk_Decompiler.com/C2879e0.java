package x3;

import n.C2477s;

/* renamed from: x3.e0  reason: case insensitive filesystem */
public final class C2879e0 {

    /* renamed from: a  reason: collision with root package name */
    public C2883g0 f22825a;

    /* renamed from: b  reason: collision with root package name */
    public String f22826b;

    /* renamed from: c  reason: collision with root package name */
    public String f22827c;

    /* renamed from: d  reason: collision with root package name */
    public long f22828d;

    /* renamed from: e  reason: collision with root package name */
    public byte f22829e;

    public final C2881f0 a() {
        C2883g0 g0Var;
        String str;
        String str2;
        if (this.f22829e == 1 && (g0Var = this.f22825a) != null && (str = this.f22826b) != null && (str2 = this.f22827c) != null) {
            return new C2881f0(g0Var, str, str2, this.f22828d);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f22825a == null) {
            sb.append(" rolloutVariant");
        }
        if (this.f22826b == null) {
            sb.append(" parameterKey");
        }
        if (this.f22827c == null) {
            sb.append(" parameterValue");
        }
        if ((1 & this.f22829e) == 0) {
            sb.append(" templateVersion");
        }
        throw new IllegalStateException(C2477s.f("Missing required properties:", sb));
    }
}
