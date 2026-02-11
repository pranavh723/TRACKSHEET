package x;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import n.C2477s;
import v.C2717e;
import v.C2718f;
import y.g;
import y.m;

/* renamed from: x.c  reason: case insensitive filesystem */
public final class C2847c {

    /* renamed from: a  reason: collision with root package name */
    public HashSet f22402a = null;

    /* renamed from: b  reason: collision with root package name */
    public int f22403b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f22404c;

    /* renamed from: d  reason: collision with root package name */
    public final C2848d f22405d;

    /* renamed from: e  reason: collision with root package name */
    public final int f22406e;

    /* renamed from: f  reason: collision with root package name */
    public C2847c f22407f;

    /* renamed from: g  reason: collision with root package name */
    public int f22408g = 0;

    /* renamed from: h  reason: collision with root package name */
    public int f22409h = Integer.MIN_VALUE;

    /* renamed from: i  reason: collision with root package name */
    public C2718f f22410i;

    public C2847c(C2848d dVar, int i6) {
        this.f22405d = dVar;
        this.f22406e = i6;
    }

    public final void a(C2847c cVar, int i6, int i7) {
        if (cVar == null) {
            g();
            return;
        }
        this.f22407f = cVar;
        if (cVar.f22402a == null) {
            cVar.f22402a = new HashSet();
        }
        HashSet hashSet = this.f22407f.f22402a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f22408g = i6;
        this.f22409h = i7;
    }

    public final void b(int i6, ArrayList arrayList, m mVar) {
        HashSet hashSet = this.f22402a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                g.b(((C2847c) it.next()).f22405d, i6, arrayList, mVar);
            }
        }
    }

    public final int c() {
        if (!this.f22404c) {
            return 0;
        }
        return this.f22403b;
    }

    public final int d() {
        C2847c cVar;
        if (this.f22405d.f22445f0 == 8) {
            return 0;
        }
        int i6 = this.f22409h;
        if (i6 == Integer.MIN_VALUE || (cVar = this.f22407f) == null || cVar.f22405d.f22445f0 != 8) {
            return this.f22408g;
        }
        return i6;
    }

    public final boolean e() {
        C2847c cVar;
        HashSet hashSet = this.f22402a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            C2847c cVar2 = (C2847c) it.next();
            int i6 = cVar2.f22406e;
            int d6 = C2717e.d(i6);
            C2848d dVar = cVar2.f22405d;
            switch (d6) {
                case 0:
                case 5:
                case 6:
                case 7:
                case 8:
                    cVar = null;
                    break;
                case 1:
                    cVar = dVar.f22418J;
                    break;
                case 2:
                    cVar = dVar.f22419K;
                    break;
                case 3:
                    cVar = dVar.f22417H;
                    break;
                case 4:
                    cVar = dVar.I;
                    break;
                default:
                    throw new AssertionError(C2477s.p(i6));
            }
            if (cVar.f()) {
                return true;
            }
        }
        return false;
    }

    public final boolean f() {
        if (this.f22407f != null) {
            return true;
        }
        return false;
    }

    public final void g() {
        HashSet hashSet;
        C2847c cVar = this.f22407f;
        if (!(cVar == null || (hashSet = cVar.f22402a) == null)) {
            hashSet.remove(this);
            if (this.f22407f.f22402a.size() == 0) {
                this.f22407f.f22402a = null;
            }
        }
        this.f22402a = null;
        this.f22407f = null;
        this.f22408g = 0;
        this.f22409h = Integer.MIN_VALUE;
        this.f22404c = false;
        this.f22403b = 0;
    }

    public final void h() {
        C2718f fVar = this.f22410i;
        if (fVar == null) {
            this.f22410i = new C2718f(1);
        } else {
            fVar.c();
        }
    }

    public final void i(int i6) {
        this.f22403b = i6;
        this.f22404c = true;
    }

    public final String toString() {
        return this.f22405d.f22447g0 + ":" + C2477s.p(this.f22406e);
    }
}
