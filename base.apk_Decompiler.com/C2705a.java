package u5;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: u5.a  reason: case insensitive filesystem */
public final class C2705a implements C2709e {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicReference f21851a;

    public C2705a(C2709e eVar) {
        this.f21851a = new AtomicReference(eVar);
    }

    public final Iterator iterator() {
        C2709e eVar = (C2709e) this.f21851a.getAndSet((Object) null);
        if (eVar != null) {
            return eVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
