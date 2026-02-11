package u5;

import F0.c;
import Z4.a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import n5.h;
import o5.C2564a;

/* renamed from: u5.c  reason: case insensitive filesystem */
public final class C2707c implements Iterator, C2564a {

    /* renamed from: r  reason: collision with root package name */
    public Object f21854r;

    /* renamed from: s  reason: collision with root package name */
    public int f21855s = -2;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C2708d f21856t;

    public C2707c(C2708d dVar) {
        this.f21856t = dVar;
    }

    public final void a() {
        Object obj;
        int i6;
        int i7 = this.f21855s;
        C2708d dVar = this.f21856t;
        if (i7 == -2) {
            obj = ((c) dVar.f21858b).a();
        } else {
            Object obj2 = this.f21854r;
            h.b(obj2);
            obj = ((a) dVar.f21859c).d(obj2);
        }
        this.f21854r = obj;
        if (obj == null) {
            i6 = 0;
        } else {
            i6 = 1;
        }
        this.f21855s = i6;
    }

    public final boolean hasNext() {
        if (this.f21855s < 0) {
            a();
        }
        if (this.f21855s == 1) {
            return true;
        }
        return false;
    }

    public final Object next() {
        if (this.f21855s < 0) {
            a();
        }
        if (this.f21855s != 0) {
            Object obj = this.f21854r;
            h.c("null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence", obj);
            this.f21855s = -1;
            return obj;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
