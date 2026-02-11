package a5;

import Z4.g;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import n5.h;

/* renamed from: a5.g  reason: case insensitive filesystem */
public final class C0508g extends g {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f7282r;

    /* renamed from: s  reason: collision with root package name */
    public final C0507f f7283s;

    public /* synthetic */ C0508g(C0507f fVar, int i6) {
        this.f7282r = i6;
        this.f7283s = fVar;
    }

    public final boolean add(Object obj) {
        switch (this.f7282r) {
            case 0:
                h.e("element", (Map.Entry) obj);
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final boolean addAll(Collection collection) {
        switch (this.f7282r) {
            case 0:
                h.e("elements", collection);
                throw new UnsupportedOperationException();
            default:
                h.e("elements", collection);
                throw new UnsupportedOperationException();
        }
    }

    public final int b() {
        switch (this.f7282r) {
            case 0:
                return this.f7283s.f7281z;
            default:
                return this.f7283s.f7281z;
        }
    }

    public final void clear() {
        switch (this.f7282r) {
            case 0:
                this.f7283s.clear();
                return;
            default:
                this.f7283s.clear();
                return;
        }
    }

    public final boolean contains(Object obj) {
        switch (this.f7282r) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                h.e("element", entry);
                return this.f7283s.e(entry);
            default:
                return this.f7283s.containsKey(obj);
        }
    }

    public boolean containsAll(Collection collection) {
        switch (this.f7282r) {
            case 0:
                h.e("elements", collection);
                return this.f7283s.d(collection);
            default:
                return super.containsAll(collection);
        }
    }

    public final boolean isEmpty() {
        switch (this.f7282r) {
            case 0:
                return this.f7283s.isEmpty();
            default:
                return this.f7283s.isEmpty();
        }
    }

    public final Iterator iterator() {
        switch (this.f7282r) {
            case 0:
                C0507f fVar = this.f7283s;
                fVar.getClass();
                return new C0505d(fVar, 0);
            default:
                C0507f fVar2 = this.f7283s;
                fVar2.getClass();
                return new C0505d(fVar2, 1);
        }
    }

    public final boolean remove(Object obj) {
        switch (this.f7282r) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                h.e("element", entry);
                C0507f fVar = this.f7283s;
                fVar.getClass();
                fVar.b();
                int g6 = fVar.g(entry.getKey());
                if (g6 < 0) {
                    return false;
                }
                Object[] objArr = fVar.f7274s;
                h.b(objArr);
                if (!h.a(objArr[g6], entry.getValue())) {
                    return false;
                }
                fVar.k(g6);
                return true;
            default:
                C0507f fVar2 = this.f7283s;
                fVar2.b();
                int g7 = fVar2.g(obj);
                if (g7 < 0) {
                    return false;
                }
                fVar2.k(g7);
                return true;
        }
    }

    public final boolean removeAll(Collection collection) {
        switch (this.f7282r) {
            case 0:
                h.e("elements", collection);
                this.f7283s.b();
                return super.removeAll(collection);
            default:
                h.e("elements", collection);
                this.f7283s.b();
                return super.removeAll(collection);
        }
    }

    public final boolean retainAll(Collection collection) {
        switch (this.f7282r) {
            case 0:
                h.e("elements", collection);
                this.f7283s.b();
                return super.retainAll(collection);
            default:
                h.e("elements", collection);
                this.f7283s.b();
                return super.retainAll(collection);
        }
    }
}
