package s;

import java.util.Iterator;
import java.util.NoSuchElementException;
import o5.C2564a;

/* renamed from: s.a  reason: case insensitive filesystem */
public final class C2629a implements Iterator, C2564a {

    /* renamed from: r  reason: collision with root package name */
    public int f21275r;

    /* renamed from: s  reason: collision with root package name */
    public int f21276s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f21277t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ int f21278u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ Object f21279v;

    public C2629a(int i6) {
        this.f21275r = i6;
    }

    public final boolean hasNext() {
        if (this.f21276s < this.f21275r) {
            return true;
        }
        return false;
    }

    public final Object next() {
        Object obj;
        if (hasNext()) {
            int i6 = this.f21276s;
            switch (this.f21278u) {
                case 0:
                    obj = ((e) this.f21279v).f(i6);
                    break;
                case 1:
                    obj = ((e) this.f21279v).i(i6);
                    break;
                default:
                    obj = ((f) this.f21279v).f21290s[i6];
                    break;
            }
            this.f21276s++;
            this.f21277t = true;
            return obj;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        if (this.f21277t) {
            int i6 = this.f21276s - 1;
            this.f21276s = i6;
            switch (this.f21278u) {
                case 0:
                    ((e) this.f21279v).g(i6);
                    break;
                case 1:
                    ((e) this.f21279v).g(i6);
                    break;
                default:
                    ((f) this.f21279v).b(i6);
                    break;
            }
            this.f21275r--;
            this.f21277t = false;
            return;
        }
        throw new IllegalStateException("Call next() before removing an element.");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C2629a(f fVar) {
        this(fVar.f21291t);
        this.f21278u = 2;
        this.f21279v = fVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C2629a(e eVar, int i6) {
        this(eVar.f21306t);
        this.f21278u = i6;
        switch (i6) {
            case 1:
                this.f21279v = eVar;
                this(eVar.f21306t);
                return;
            default:
                this.f21279v = eVar;
                return;
        }
    }
}
