package w2;

import java.util.NoSuchElementException;

/* renamed from: w2.C  reason: case insensitive filesystem */
public final class C2768C extends G {

    /* renamed from: r  reason: collision with root package name */
    public final Object f22146r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f22147s;

    public C2768C(Object obj) {
        this.f22146r = obj;
    }

    public final boolean hasNext() {
        if (!this.f22147s) {
            return true;
        }
        return false;
    }

    public final Object next() {
        if (!this.f22147s) {
            this.f22147s = true;
            return this.f22146r;
        }
        throw new NoSuchElementException();
    }
}
