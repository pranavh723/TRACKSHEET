package H5;

import A.d;
import T5.c;
import W5.b;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import n.C2477s;
import n5.h;

/* renamed from: H5.a  reason: case insensitive filesystem */
public final class C0118a {

    /* renamed from: a  reason: collision with root package name */
    public final b f2171a;

    /* renamed from: b  reason: collision with root package name */
    public final SocketFactory f2172b;

    /* renamed from: c  reason: collision with root package name */
    public final SSLSocketFactory f2173c;

    /* renamed from: d  reason: collision with root package name */
    public final c f2174d;

    /* renamed from: e  reason: collision with root package name */
    public final d f2175e;

    /* renamed from: f  reason: collision with root package name */
    public final b f2176f;

    /* renamed from: g  reason: collision with root package name */
    public final ProxySelector f2177g;

    /* renamed from: h  reason: collision with root package name */
    public final p f2178h;

    /* renamed from: i  reason: collision with root package name */
    public final List f2179i;
    public final List j;

    public C0118a(String str, int i6, b bVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, c cVar, d dVar, b bVar2, List list, List list2, ProxySelector proxySelector) {
        String str2;
        h.e("uriHost", str);
        h.e("dns", bVar);
        h.e("socketFactory", socketFactory);
        h.e("proxyAuthenticator", bVar2);
        h.e("protocols", list);
        h.e("connectionSpecs", list2);
        h.e("proxySelector", proxySelector);
        this.f2171a = bVar;
        this.f2172b = socketFactory;
        this.f2173c = sSLSocketFactory;
        this.f2174d = cVar;
        this.f2175e = dVar;
        this.f2176f = bVar2;
        this.f2177g = proxySelector;
        o oVar = new o();
        if (sSLSocketFactory != null) {
            str2 = "https";
        } else {
            str2 = "http";
        }
        if (str2.equalsIgnoreCase("http")) {
            oVar.f2251a = "http";
        } else if (str2.equalsIgnoreCase("https")) {
            oVar.f2251a = "https";
        } else {
            throw new IllegalArgumentException("unexpected scheme: ".concat(str2));
        }
        String z3 = b.z(b.e(0, 0, 7, str));
        if (z3 != null) {
            oVar.f2254d = z3;
            if (1 > i6 || i6 >= 65536) {
                throw new IllegalArgumentException(C2477s.c(i6, "unexpected port: ").toString());
            }
            oVar.f2255e = i6;
            this.f2178h = oVar.a();
            this.f2179i = I5.b.w(list);
            this.j = I5.b.w(list2);
            return;
        }
        throw new IllegalArgumentException("unexpected host: ".concat(str));
    }

    public final boolean a(C0118a aVar) {
        h.e("that", aVar);
        if (!h.a(this.f2171a, aVar.f2171a) || !h.a(this.f2176f, aVar.f2176f) || !h.a(this.f2179i, aVar.f2179i) || !h.a(this.j, aVar.j) || !h.a(this.f2177g, aVar.f2177g) || !h.a(this.f2173c, aVar.f2173c) || !h.a(this.f2174d, aVar.f2174d) || !h.a(this.f2175e, aVar.f2175e) || this.f2178h.f2263e != aVar.f2178h.f2263e) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0118a)) {
            return false;
        }
        C0118a aVar = (C0118a) obj;
        if (!h.a(this.f2178h, aVar.f2178h) || !a(aVar)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int f6 = d.f(527, this.f2178h.f2266h, 31);
        int hashCode = this.f2176f.hashCode();
        int hashCode2 = this.f2179i.hashCode();
        int hashCode3 = this.j.hashCode();
        int hashCode4 = this.f2177g.hashCode();
        int hashCode5 = Objects.hashCode(this.f2173c);
        int hashCode6 = Objects.hashCode(this.f2174d);
        return Objects.hashCode(this.f2175e) + ((hashCode6 + ((hashCode5 + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + ((this.f2171a.hashCode() + f6) * 31)) * 31)) * 31)) * 31)) * 961)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        p pVar = this.f2178h;
        sb.append(pVar.f2262d);
        sb.append(':');
        sb.append(pVar.f2263e);
        sb.append(", ");
        sb.append("proxySelector=" + this.f2177g);
        sb.append('}');
        return sb.toString();
    }
}
