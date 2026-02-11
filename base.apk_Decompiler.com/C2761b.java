package v5;

import A.d;
import Y4.g;
import android.support.v4.media.session.b;
import java.util.Iterator;
import java.util.NoSuchElementException;
import m5.p;
import n5.h;
import o5.C2564a;
import s5.a;
import s5.c;
import u5.C2708d;

/* renamed from: v5.b  reason: case insensitive filesystem */
public final class C2761b implements Iterator, C2564a {

    /* renamed from: r  reason: collision with root package name */
    public int f22125r = -1;

    /* renamed from: s  reason: collision with root package name */
    public int f22126s;

    /* renamed from: t  reason: collision with root package name */
    public int f22127t;

    /* renamed from: u  reason: collision with root package name */
    public c f22128u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ C2708d f22129v;

    public C2761b(C2708d dVar) {
        this.f22129v = dVar;
        dVar.getClass();
        int length = ((CharSequence) dVar.f21858b).length();
        if (length >= 0) {
            length = length >= 0 ? 0 : length;
            this.f22126s = length;
            this.f22127t = length;
            return;
        }
        throw new IllegalArgumentException(d.h(length, "Cannot coerce value to an empty range: maximum ", " is less than minimum 0."));
    }

    /* JADX WARNING: type inference failed for: r0v8, types: [s5.a, s5.c] */
    /* JADX WARNING: type inference failed for: r0v9, types: [s5.a, s5.c] */
    public final void a() {
        int i6 = this.f22127t;
        int i7 = 0;
        if (i6 < 0) {
            this.f22125r = 0;
            this.f22128u = null;
            return;
        }
        C2708d dVar = this.f22129v;
        dVar.getClass();
        CharSequence charSequence = (CharSequence) dVar.f21858b;
        if (i6 > charSequence.length()) {
            this.f22128u = new a(this.f22126s, e.W(charSequence), 1);
            this.f22127t = -1;
        } else {
            g gVar = (g) ((p) dVar.f21859c).invoke(charSequence, Integer.valueOf(this.f22127t));
            if (gVar == null) {
                this.f22128u = new a(this.f22126s, e.W(charSequence), 1);
                this.f22127t = -1;
            } else {
                int intValue = ((Number) gVar.f6963r).intValue();
                int intValue2 = ((Number) gVar.f6964s).intValue();
                this.f22128u = b.N(this.f22126s, intValue);
                int i8 = intValue + intValue2;
                this.f22126s = i8;
                if (intValue2 == 0) {
                    i7 = 1;
                }
                this.f22127t = i8 + i7;
            }
        }
        this.f22125r = 1;
    }

    public final boolean hasNext() {
        if (this.f22125r == -1) {
            a();
        }
        if (this.f22125r == 1) {
            return true;
        }
        return false;
    }

    public final Object next() {
        if (this.f22125r == -1) {
            a();
        }
        if (this.f22125r != 0) {
            c cVar = this.f22128u;
            h.c("null cannot be cast to non-null type kotlin.ranges.IntRange", cVar);
            this.f22128u = null;
            this.f22125r = -1;
            return cVar;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
