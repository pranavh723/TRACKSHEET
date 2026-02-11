package x3;

import n.C2477s;

/* renamed from: x3.b0  reason: case insensitive filesystem */
public final class C2873b0 {

    /* renamed from: a  reason: collision with root package name */
    public Double f22793a;

    /* renamed from: b  reason: collision with root package name */
    public int f22794b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f22795c;

    /* renamed from: d  reason: collision with root package name */
    public int f22796d;

    /* renamed from: e  reason: collision with root package name */
    public long f22797e;

    /* renamed from: f  reason: collision with root package name */
    public long f22798f;

    /* renamed from: g  reason: collision with root package name */
    public byte f22799g;

    public final C2875c0 a() {
        if (this.f22799g == 31) {
            return new C2875c0(this.f22793a, this.f22794b, this.f22795c, this.f22796d, this.f22797e, this.f22798f);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f22799g & 1) == 0) {
            sb.append(" batteryVelocity");
        }
        if ((this.f22799g & 2) == 0) {
            sb.append(" proximityOn");
        }
        if ((this.f22799g & 4) == 0) {
            sb.append(" orientation");
        }
        if ((this.f22799g & 8) == 0) {
            sb.append(" ramUsed");
        }
        if ((this.f22799g & 16) == 0) {
            sb.append(" diskUsed");
        }
        throw new IllegalStateException(C2477s.f("Missing required properties:", sb));
    }
}
