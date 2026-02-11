package a5;

import Z4.f;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import o5.C2564a;

/* renamed from: a5.a  reason: case insensitive filesystem */
public final class C0502a implements ListIterator, C2564a {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f7251r = 0;

    /* renamed from: s  reason: collision with root package name */
    public int f7252s;

    /* renamed from: t  reason: collision with root package name */
    public int f7253t;

    /* renamed from: u  reason: collision with root package name */
    public int f7254u;

    /* renamed from: v  reason: collision with root package name */
    public final f f7255v;

    public C0502a(C0504c cVar, int i6) {
        this.f7255v = cVar;
        this.f7252s = i6;
        this.f7253t = -1;
        this.f7254u = cVar.modCount;
    }

    public void a() {
        if (((C0503b) this.f7255v).f7260v.modCount != this.f7254u) {
            throw new ConcurrentModificationException();
        }
    }

    public final void add(Object obj) {
        switch (this.f7251r) {
            case 0:
                a();
                int i6 = this.f7252s;
                this.f7252s = i6 + 1;
                C0503b bVar = (C0503b) this.f7255v;
                bVar.add(i6, obj);
                this.f7253t = -1;
                this.f7254u = bVar.modCount;
                return;
            default:
                b();
                int i7 = this.f7252s;
                this.f7252s = i7 + 1;
                C0504c cVar = (C0504c) this.f7255v;
                cVar.add(i7, obj);
                this.f7253t = -1;
                this.f7254u = cVar.modCount;
                return;
        }
    }

    public void b() {
        if (((C0504c) this.f7255v).modCount != this.f7254u) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean hasNext() {
        switch (this.f7251r) {
            case 0:
                if (this.f7252s < ((C0503b) this.f7255v).f7258t) {
                    return true;
                }
                return false;
            default:
                if (this.f7252s < ((C0504c) this.f7255v).f7263s) {
                    return true;
                }
                return false;
        }
    }

    public final boolean hasPrevious() {
        switch (this.f7251r) {
            case 0:
                if (this.f7252s > 0) {
                    return true;
                }
                return false;
            default:
                if (this.f7252s > 0) {
                    return true;
                }
                return false;
        }
    }

    public final Object next() {
        switch (this.f7251r) {
            case 0:
                a();
                int i6 = this.f7252s;
                C0503b bVar = (C0503b) this.f7255v;
                if (i6 < bVar.f7258t) {
                    this.f7252s = i6 + 1;
                    this.f7253t = i6;
                    return bVar.f7256r[bVar.f7257s + i6];
                }
                throw new NoSuchElementException();
            default:
                b();
                int i7 = this.f7252s;
                C0504c cVar = (C0504c) this.f7255v;
                if (i7 < cVar.f7263s) {
                    this.f7252s = i7 + 1;
                    this.f7253t = i7;
                    return cVar.f7262r[i7];
                }
                throw new NoSuchElementException();
        }
    }

    public final int nextIndex() {
        switch (this.f7251r) {
            case 0:
                return this.f7252s;
            default:
                return this.f7252s;
        }
    }

    public final Object previous() {
        switch (this.f7251r) {
            case 0:
                a();
                int i6 = this.f7252s;
                if (i6 > 0) {
                    int i7 = i6 - 1;
                    this.f7252s = i7;
                    this.f7253t = i7;
                    C0503b bVar = (C0503b) this.f7255v;
                    return bVar.f7256r[bVar.f7257s + i7];
                }
                throw new NoSuchElementException();
            default:
                b();
                int i8 = this.f7252s;
                if (i8 > 0) {
                    int i9 = i8 - 1;
                    this.f7252s = i9;
                    this.f7253t = i9;
                    return ((C0504c) this.f7255v).f7262r[i9];
                }
                throw new NoSuchElementException();
        }
    }

    public final int previousIndex() {
        switch (this.f7251r) {
            case 0:
                return this.f7252s - 1;
            default:
                return this.f7252s - 1;
        }
    }

    public final void remove() {
        switch (this.f7251r) {
            case 0:
                a();
                int i6 = this.f7253t;
                if (i6 != -1) {
                    C0503b bVar = (C0503b) this.f7255v;
                    bVar.c(i6);
                    this.f7252s = this.f7253t;
                    this.f7253t = -1;
                    this.f7254u = bVar.modCount;
                    return;
                }
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
            default:
                b();
                int i7 = this.f7253t;
                if (i7 != -1) {
                    C0504c cVar = (C0504c) this.f7255v;
                    cVar.c(i7);
                    this.f7252s = this.f7253t;
                    this.f7253t = -1;
                    this.f7254u = cVar.modCount;
                    return;
                }
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
        }
    }

    public final void set(Object obj) {
        switch (this.f7251r) {
            case 0:
                a();
                int i6 = this.f7253t;
                if (i6 != -1) {
                    ((C0503b) this.f7255v).set(i6, obj);
                    return;
                }
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
            default:
                b();
                int i7 = this.f7253t;
                if (i7 != -1) {
                    ((C0504c) this.f7255v).set(i7, obj);
                    return;
                }
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
        }
    }

    public C0502a(C0503b bVar, int i6) {
        this.f7255v = bVar;
        this.f7252s = i6;
        this.f7253t = -1;
        this.f7254u = bVar.modCount;
    }
}
