package M4;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: M4.j  reason: case insensitive filesystem */
public final class C0187j {

    /* renamed from: b  reason: collision with root package name */
    public static final C0187j f3144b = new C0187j(new C0185h(2), C0185h.f3139s);

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap f3145a = new ConcurrentHashMap();

    public C0187j(C0186i... iVarArr) {
        for (C0186i iVar : iVarArr) {
            this.f3145a.put(iVar.f(), iVar);
        }
    }
}
