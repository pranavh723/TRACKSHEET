package o3;

import A1.l;
import Z2.c;
import a4.C0500a;
import a4.C0501b;
import com.google.firebase.messaging.j;

public final class n implements C0501b {

    /* renamed from: c  reason: collision with root package name */
    public static final c f20898c = new c(24);

    /* renamed from: d  reason: collision with root package name */
    public static final j f20899d = new j(3);

    /* renamed from: a  reason: collision with root package name */
    public C0500a f20900a;

    /* renamed from: b  reason: collision with root package name */
    public volatile C0501b f20901b;

    public n(c cVar, C0501b bVar) {
        this.f20900a = cVar;
        this.f20901b = bVar;
    }

    public final void a(C0500a aVar) {
        C0501b bVar;
        C0501b bVar2;
        C0501b bVar3 = this.f20901b;
        j jVar = f20899d;
        if (bVar3 != jVar) {
            aVar.b(bVar3);
            return;
        }
        synchronized (this) {
            bVar = this.f20901b;
            if (bVar != jVar) {
                bVar2 = bVar;
            } else {
                this.f20900a = new l(25, this.f20900a, aVar);
                bVar2 = null;
            }
        }
        if (bVar2 != null) {
            aVar.b(bVar);
        }
    }

    public final Object get() {
        return this.f20901b.get();
    }
}
