package s;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import n5.h;

/* renamed from: s.c  reason: case insensitive filesystem */
public final class C2631c implements Iterator, Map.Entry {

    /* renamed from: r  reason: collision with root package name */
    public int f21281r;

    /* renamed from: s  reason: collision with root package name */
    public int f21282s = -1;

    /* renamed from: t  reason: collision with root package name */
    public boolean f21283t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ e f21284u;

    public C2631c(e eVar) {
        this.f21284u = eVar;
        this.f21281r = eVar.f21306t - 1;
    }

    public final boolean equals(Object obj) {
        if (!this.f21283t) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        } else if (!(obj instanceof Map.Entry)) {
            return false;
        } else {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            int i6 = this.f21282s;
            e eVar = this.f21284u;
            if (!h.a(key, eVar.f(i6)) || !h.a(entry.getValue(), eVar.i(this.f21282s))) {
                return false;
            }
            return true;
        }
    }

    public final Object getKey() {
        if (this.f21283t) {
            return this.f21284u.f(this.f21282s);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final Object getValue() {
        if (this.f21283t) {
            return this.f21284u.i(this.f21282s);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final boolean hasNext() {
        if (this.f21282s < this.f21281r) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        if (this.f21283t) {
            int i7 = this.f21282s;
            e eVar = this.f21284u;
            Object f6 = eVar.f(i7);
            Object i8 = eVar.i(this.f21282s);
            int i9 = 0;
            if (f6 == null) {
                i6 = 0;
            } else {
                i6 = f6.hashCode();
            }
            if (i8 != null) {
                i9 = i8.hashCode();
            }
            return i6 ^ i9;
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final Object next() {
        if (hasNext()) {
            this.f21282s++;
            this.f21283t = true;
            return this;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        if (this.f21283t) {
            this.f21284u.g(this.f21282s);
            this.f21282s--;
            this.f21281r--;
            this.f21283t = false;
            return;
        }
        throw new IllegalStateException();
    }

    public final Object setValue(Object obj) {
        if (this.f21283t) {
            return this.f21284u.h(this.f21282s, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
