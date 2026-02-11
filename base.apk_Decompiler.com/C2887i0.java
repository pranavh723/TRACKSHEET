package x3;

import n.C2477s;

/* renamed from: x3.i0  reason: case insensitive filesystem */
public final class C2887i0 {

    /* renamed from: a  reason: collision with root package name */
    public int f22858a;

    /* renamed from: b  reason: collision with root package name */
    public String f22859b;

    /* renamed from: c  reason: collision with root package name */
    public String f22860c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f22861d;

    /* renamed from: e  reason: collision with root package name */
    public byte f22862e;

    public final C2889j0 a() {
        String str;
        String str2;
        if (this.f22862e == 3 && (str = this.f22859b) != null && (str2 = this.f22860c) != null) {
            return new C2889j0(str, this.f22858a, str2, this.f22861d);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f22862e & 1) == 0) {
            sb.append(" platform");
        }
        if (this.f22859b == null) {
            sb.append(" version");
        }
        if (this.f22860c == null) {
            sb.append(" buildVersion");
        }
        if ((this.f22862e & 2) == 0) {
            sb.append(" jailbroken");
        }
        throw new IllegalStateException(C2477s.f("Missing required properties:", sb));
    }
}
