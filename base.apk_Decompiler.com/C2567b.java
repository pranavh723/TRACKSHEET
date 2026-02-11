package p;

import java.util.Iterator;

/* renamed from: p.b  reason: case insensitive filesystem */
public final class C2567b extends e implements Iterator {

    /* renamed from: r  reason: collision with root package name */
    public c f21106r;

    /* renamed from: s  reason: collision with root package name */
    public c f21107s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ int f21108t;

    public C2567b(c cVar, c cVar2, int i6) {
        this.f21108t = i6;
        this.f21106r = cVar2;
        this.f21107s = cVar;
    }

    public final void a(c cVar) {
        c cVar2;
        c cVar3 = null;
        if (this.f21106r == cVar && cVar == this.f21107s) {
            this.f21107s = null;
            this.f21106r = null;
        }
        c cVar4 = this.f21106r;
        if (cVar4 == cVar) {
            switch (this.f21108t) {
                case 0:
                    cVar2 = cVar4.f21112u;
                    break;
                default:
                    cVar2 = cVar4.f21111t;
                    break;
            }
            this.f21106r = cVar2;
        }
        c cVar5 = this.f21107s;
        if (cVar5 == cVar) {
            c cVar6 = this.f21106r;
            if (!(cVar5 == cVar6 || cVar6 == null)) {
                cVar3 = b(cVar5);
            }
            this.f21107s = cVar3;
        }
    }

    public final c b(c cVar) {
        switch (this.f21108t) {
            case 0:
                return cVar.f21111t;
            default:
                return cVar.f21112u;
        }
    }

    public final boolean hasNext() {
        if (this.f21107s != null) {
            return true;
        }
        return false;
    }

    public final Object next() {
        c cVar;
        c cVar2 = this.f21107s;
        c cVar3 = this.f21106r;
        if (cVar2 == cVar3 || cVar3 == null) {
            cVar = null;
        } else {
            cVar = b(cVar2);
        }
        this.f21107s = cVar;
        return cVar2;
    }
}
