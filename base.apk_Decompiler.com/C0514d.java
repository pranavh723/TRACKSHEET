package androidx.datastore.preferences.protobuf;

import androidx.glance.appwidget.protobuf.C0575h;
import com.google.android.gms.internal.measurement.C2021a2;
import com.google.crypto.tink.shaded.protobuf.C2153g;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: androidx.datastore.preferences.protobuf.d  reason: case insensitive filesystem */
public final class C0514d implements Iterator {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f7686r = 0;

    /* renamed from: s  reason: collision with root package name */
    public int f7687s;

    /* renamed from: t  reason: collision with root package name */
    public final int f7688t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ Object f7689u;

    public C0514d(C2021a2 a2Var) {
        this.f7689u = a2Var;
        this.f7687s = 0;
        this.f7688t = a2Var.f();
    }

    public final boolean hasNext() {
        switch (this.f7686r) {
            case 0:
                if (this.f7687s < this.f7688t) {
                    return true;
                }
                return false;
            case 1:
                if (this.f7687s < this.f7688t) {
                    return true;
                }
                return false;
            case 2:
                if (this.f7687s < this.f7688t) {
                    return true;
                }
                return false;
            default:
                if (this.f7687s < this.f7688t) {
                    return true;
                }
                return false;
        }
    }

    public final Object next() {
        switch (this.f7686r) {
            case 0:
                int i6 = this.f7687s;
                if (i6 < this.f7688t) {
                    this.f7687s = i6 + 1;
                    return Byte.valueOf(((C0517g) this.f7689u).j(i6));
                }
                throw new NoSuchElementException();
            case 1:
                int i7 = this.f7687s;
                if (i7 < this.f7688t) {
                    this.f7687s = i7 + 1;
                    return Byte.valueOf(((C0575h) this.f7689u).j(i7));
                }
                throw new NoSuchElementException();
            case 2:
                int i8 = this.f7687s;
                if (i8 < this.f7688t) {
                    this.f7687s = i8 + 1;
                    return Byte.valueOf(((C2021a2) this.f7689u).c(i8));
                }
                throw new NoSuchElementException();
            default:
                int i9 = this.f7687s;
                if (i9 < this.f7688t) {
                    this.f7687s = i9 + 1;
                    return Byte.valueOf(((C2153g) this.f7689u).k(i9));
                }
                throw new NoSuchElementException();
        }
    }

    public final void remove() {
        switch (this.f7686r) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public C0514d(C0517g gVar) {
        this.f7689u = gVar;
        this.f7687s = 0;
        this.f7688t = gVar.size();
    }

    public C0514d(C0575h hVar) {
        this.f7689u = hVar;
        this.f7687s = 0;
        this.f7688t = hVar.size();
    }

    public C0514d(C2153g gVar) {
        this.f7689u = gVar;
        this.f7687s = 0;
        this.f7688t = gVar.size();
    }
}
