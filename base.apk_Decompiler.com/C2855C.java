package x3;

import java.util.List;
import n.C2477s;

/* renamed from: x3.C  reason: case insensitive filesystem */
public final class C2855C {

    /* renamed from: a  reason: collision with root package name */
    public int f22645a;

    /* renamed from: b  reason: collision with root package name */
    public String f22646b;

    /* renamed from: c  reason: collision with root package name */
    public int f22647c;

    /* renamed from: d  reason: collision with root package name */
    public int f22648d;

    /* renamed from: e  reason: collision with root package name */
    public long f22649e;

    /* renamed from: f  reason: collision with root package name */
    public long f22650f;

    /* renamed from: g  reason: collision with root package name */
    public long f22651g;

    /* renamed from: h  reason: collision with root package name */
    public String f22652h;

    /* renamed from: i  reason: collision with root package name */
    public List f22653i;
    public byte j;

    public final C2856D a() {
        String str;
        if (this.j == 63 && (str = this.f22646b) != null) {
            return new C2856D(this.f22645a, str, this.f22647c, this.f22648d, this.f22649e, this.f22650f, this.f22651g, this.f22652h, this.f22653i);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.j & 1) == 0) {
            sb.append(" pid");
        }
        if (this.f22646b == null) {
            sb.append(" processName");
        }
        if ((this.j & 2) == 0) {
            sb.append(" reasonCode");
        }
        if ((this.j & 4) == 0) {
            sb.append(" importance");
        }
        if ((this.j & 8) == 0) {
            sb.append(" pss");
        }
        if ((this.j & 16) == 0) {
            sb.append(" rss");
        }
        if ((this.j & 32) == 0) {
            sb.append(" timestamp");
        }
        throw new IllegalStateException(C2477s.f("Missing required properties:", sb));
    }
}
