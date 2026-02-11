package o3;

import M3.a;
import M3.c;
import f3.C2269b;
import java.util.Set;

public final class q implements c {

    /* renamed from: a  reason: collision with root package name */
    public final Set f20904a;

    /* renamed from: b  reason: collision with root package name */
    public final c f20905b;

    public q(Set set, c cVar) {
        this.f20904a = set;
        this.f20905b = cVar;
    }

    public final void a(a aVar) {
        if (this.f20904a.contains(C2269b.class)) {
            this.f20905b.a(aVar);
            return;
        }
        throw new RuntimeException("Attempting to publish an undeclared event " + aVar + ".");
    }
}
