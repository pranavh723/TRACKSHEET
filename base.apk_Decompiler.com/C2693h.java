package u3;

import A3.e;
import java.util.Objects;

/* renamed from: u3.h  reason: case insensitive filesystem */
public final class C2693h {

    /* renamed from: a  reason: collision with root package name */
    public final u f21741a;

    /* renamed from: b  reason: collision with root package name */
    public final C2692g f21742b;

    public C2693h(u uVar, e eVar) {
        this.f21741a = uVar;
        this.f21742b = new C2692g(eVar);
    }

    public final void a(String str) {
        C2692g gVar = this.f21742b;
        synchronized (gVar) {
            if (!Objects.equals(gVar.f21739b, str)) {
                C2692g.a(gVar.f21738a, str, gVar.f21740c);
                gVar.f21739b = str;
            }
        }
    }
}
