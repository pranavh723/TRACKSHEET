package N;

import B2.D;
import a5.C0507f;
import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;

/* renamed from: N.y  reason: case insensitive filesystem */
public abstract class C0226y {

    /* renamed from: r  reason: collision with root package name */
    public int f3342r;

    /* renamed from: s  reason: collision with root package name */
    public int f3343s;

    /* renamed from: t  reason: collision with root package name */
    public int f3344t;

    /* renamed from: u  reason: collision with root package name */
    public Object f3345u;

    public C0226y() {
        if (D.f596C == null) {
            D.f596C = new D(21);
        }
    }

    public int a(int i6) {
        if (i6 < this.f3344t) {
            return ((ByteBuffer) this.f3345u).getShort(this.f3343s + i6);
        }
        return 0;
    }

    public void b() {
        if (((C0507f) this.f3345u).f7280y != this.f3344t) {
            throw new ConcurrentModificationException();
        }
    }

    public abstract Object c(View view);

    public abstract void d(View view, CharSequence charSequence);

    public void e() {
        while (true) {
            int i6 = this.f3342r;
            C0507f fVar = (C0507f) this.f3345u;
            if (i6 < fVar.f7278w && fVar.f7275t[i6] < 0) {
                this.f3342r = i6 + 1;
            } else {
                return;
            }
        }
    }

    public void f(View view, CharSequence charSequence) {
        Object obj;
        C0204b bVar;
        if (Build.VERSION.SDK_INT >= this.f3343s) {
            d(view, charSequence);
            return;
        }
        if (Build.VERSION.SDK_INT >= this.f3343s) {
            obj = c(view);
        } else {
            obj = view.getTag(this.f3342r);
            if (!((Class) this.f3345u).isInstance(obj)) {
                obj = null;
            }
        }
        if (g(obj, charSequence)) {
            View.AccessibilityDelegate b6 = H.b(view);
            if (b6 == null) {
                bVar = null;
            } else if (b6 instanceof C0203a) {
                bVar = ((C0203a) b6).f3292a;
            } else {
                bVar = new C0204b(b6);
            }
            if (bVar == null) {
                bVar = new C0204b();
            }
            H.e(view, bVar);
            view.setTag(this.f3342r, charSequence);
            H.c(view, this.f3344t);
        }
    }

    public abstract boolean g(Object obj, CharSequence charSequence);

    public boolean hasNext() {
        if (this.f3342r < ((C0507f) this.f3345u).f7278w) {
            return true;
        }
        return false;
    }

    public void remove() {
        b();
        if (this.f3343s != -1) {
            C0507f fVar = (C0507f) this.f3345u;
            fVar.b();
            fVar.k(this.f3343s);
            this.f3343s = -1;
            this.f3344t = fVar.f7280y;
            return;
        }
        throw new IllegalStateException("Call next() before removing element from the iterator.");
    }
}
