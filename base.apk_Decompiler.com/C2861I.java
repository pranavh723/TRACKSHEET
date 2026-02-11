package x3;

import java.util.List;
import n.C2477s;

/* renamed from: x3.I  reason: case insensitive filesystem */
public final class C2861I {

    /* renamed from: a  reason: collision with root package name */
    public String f22672a;

    /* renamed from: b  reason: collision with root package name */
    public String f22673b;

    /* renamed from: c  reason: collision with root package name */
    public String f22674c;

    /* renamed from: d  reason: collision with root package name */
    public long f22675d;

    /* renamed from: e  reason: collision with root package name */
    public Long f22676e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f22677f;

    /* renamed from: g  reason: collision with root package name */
    public C2863K f22678g;

    /* renamed from: h  reason: collision with root package name */
    public C2891k0 f22679h;

    /* renamed from: i  reason: collision with root package name */
    public C2889j0 f22680i;
    public C2866N j;

    /* renamed from: k  reason: collision with root package name */
    public List f22681k;

    /* renamed from: l  reason: collision with root package name */
    public int f22682l;

    /* renamed from: m  reason: collision with root package name */
    public byte f22683m;

    public final C2862J a() {
        String str;
        String str2;
        C2863K k5;
        if (this.f22683m == 7 && (str = this.f22672a) != null && (str2 = this.f22673b) != null && (k5 = this.f22678g) != null) {
            return new C2862J(str, str2, this.f22674c, this.f22675d, this.f22676e, this.f22677f, k5, this.f22679h, this.f22680i, this.j, this.f22681k, this.f22682l);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f22672a == null) {
            sb.append(" generator");
        }
        if (this.f22673b == null) {
            sb.append(" identifier");
        }
        if ((this.f22683m & 1) == 0) {
            sb.append(" startedAt");
        }
        if ((this.f22683m & 2) == 0) {
            sb.append(" crashed");
        }
        if (this.f22678g == null) {
            sb.append(" app");
        }
        if ((this.f22683m & 4) == 0) {
            sb.append(" generatorType");
        }
        throw new IllegalStateException(C2477s.f("Missing required properties:", sb));
    }
}
