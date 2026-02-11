package g1;

import P5.d;
import java.util.List;
import n5.h;
import v0.y;

/* renamed from: g1.d  reason: case insensitive filesystem */
public final class C2297d {

    /* renamed from: a  reason: collision with root package name */
    public final y f19525a;

    /* renamed from: b  reason: collision with root package name */
    public final C2296c f19526b = new C2296c(0);

    public C2297d(y yVar) {
        this.f19525a = yVar;
    }

    public final List a(String str) {
        h.e("id", str);
        return (List) d.x(this.f19525a, true, false, new C2295b(str, 1));
    }
}
