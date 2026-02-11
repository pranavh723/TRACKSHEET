package androidx.recyclerview.widget;

import B2.J0;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.gms.internal.measurement.C2051g2;
import n.C2477s;
import p1.C2572c;
import u0.i;
import u0.j;
import u0.q;
import u0.r;
import u0.y;

public class LinearLayoutManager extends q {

    /* renamed from: h  reason: collision with root package name */
    public final int f8296h = 1;

    /* renamed from: i  reason: collision with root package name */
    public C2572c f8297i;
    public final J0 j;

    /* renamed from: k  reason: collision with root package name */
    public final boolean f8298k = false;

    /* renamed from: l  reason: collision with root package name */
    public final boolean f8299l = false;

    /* renamed from: m  reason: collision with root package name */
    public boolean f8300m = false;

    /* renamed from: n  reason: collision with root package name */
    public final boolean f8301n = true;

    /* renamed from: o  reason: collision with root package name */
    public j f8302o = null;

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i6, int i7) {
        i iVar = new i(0);
        iVar.f21631b = -1;
        iVar.f21632c = Integer.MIN_VALUE;
        iVar.f21633d = false;
        iVar.f21634e = false;
        i w6 = q.w(context, attributeSet, i6, i7);
        int i8 = w6.f21631b;
        if (i8 == 0 || i8 == 1) {
            a((String) null);
            if (i8 != this.f8296h || this.j == null) {
                this.j = J0.g(this, i8);
                this.f8296h = i8;
                H();
            }
            boolean z3 = w6.f21633d;
            a((String) null);
            if (z3 != this.f8298k) {
                this.f8298k = z3;
                H();
            }
            Q(w6.f21634e);
            return;
        }
        throw new IllegalArgumentException(C2477s.c(i8, "invalid orientation:"));
    }

    public final void A(AccessibilityEvent accessibilityEvent) {
        super.A(accessibilityEvent);
        if (p() > 0) {
            View P6 = P(0, false, p());
            if (P6 == null) {
                accessibilityEvent.setFromIndex(-1);
                View P7 = P(p() - 1, false, -1);
                if (P7 == null) {
                    accessibilityEvent.setToIndex(-1);
                } else {
                    ((r) P7.getLayoutParams()).getClass();
                    throw null;
                }
            } else {
                ((r) P6.getLayoutParams()).getClass();
                throw null;
            }
        }
    }

    public final void B(Parcelable parcelable) {
        if (parcelable instanceof j) {
            this.f8302o = (j) parcelable;
            H();
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [u0.j, android.os.Parcelable, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v5, types: [u0.j, android.os.Parcelable, java.lang.Object] */
    public final Parcelable C() {
        j jVar = this.f8302o;
        if (jVar != null) {
            ? obj = new Object();
            obj.f21635r = jVar.f21635r;
            obj.f21636s = jVar.f21636s;
            obj.f21637t = jVar.f21637t;
            return obj;
        }
        ? obj2 = new Object();
        if (p() > 0) {
            M();
            boolean z3 = this.f8299l;
            obj2.f21637t = z3;
            int i6 = 0;
            if (z3) {
                if (!z3) {
                    i6 = p() - 1;
                }
                View o6 = o(i6);
                obj2.f21636s = this.j.j() - this.j.h(o6);
                q.v(o6);
                throw null;
            }
            if (z3) {
                i6 = p() - 1;
            }
            q.v(o(i6));
            throw null;
        }
        obj2.f21635r = -1;
        return obj2;
    }

    public final int J(y yVar) {
        if (p() == 0) {
            return 0;
        }
        M();
        J0 j02 = this.j;
        boolean z3 = !this.f8301n;
        return C2051g2.f(yVar, j02, O(z3), N(z3), this, this.f8301n);
    }

    public final void K(y yVar) {
        if (p() != 0) {
            M();
            boolean z3 = !this.f8301n;
            View O6 = O(z3);
            View N6 = N(z3);
            if (p() != 0 && yVar.a() != 0 && O6 != null && N6 != null) {
                ((r) O6.getLayoutParams()).getClass();
                throw null;
            }
        }
    }

    public final int L(y yVar) {
        if (p() == 0) {
            return 0;
        }
        M();
        J0 j02 = this.j;
        boolean z3 = !this.f8301n;
        return C2051g2.g(yVar, j02, O(z3), N(z3), this, this.f8301n);
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [p1.c, java.lang.Object] */
    public final void M() {
        if (this.f8297i == null) {
            this.f8297i = new Object();
        }
    }

    public final View N(boolean z3) {
        if (this.f8299l) {
            return P(0, z3, p());
        }
        return P(p() - 1, z3, -1);
    }

    public final View O(boolean z3) {
        if (this.f8299l) {
            return P(p() - 1, z3, -1);
        }
        return P(0, z3, p());
    }

    public final View P(int i6, boolean z3, int i7) {
        int i8;
        M();
        if (z3) {
            i8 = 24579;
        } else {
            i8 = 320;
        }
        if (this.f8296h == 0) {
            return this.f21645c.v(i6, i7, i8, 320);
        }
        return this.f21646d.v(i6, i7, i8, 320);
    }

    public void Q(boolean z3) {
        a((String) null);
        if (this.f8300m != z3) {
            this.f8300m = z3;
            H();
        }
    }

    public final void a(String str) {
        RecyclerView recyclerView;
        if (this.f8302o == null && (recyclerView = this.f21644b) != null) {
            recyclerView.b(str);
        }
    }

    public final boolean b() {
        if (this.f8296h == 0) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        if (this.f8296h == 1) {
            return true;
        }
        return false;
    }

    public final int f(y yVar) {
        return J(yVar);
    }

    public final void g(y yVar) {
        K(yVar);
    }

    public final int h(y yVar) {
        return L(yVar);
    }

    public final int i(y yVar) {
        return J(yVar);
    }

    public final void j(y yVar) {
        K(yVar);
    }

    public final int k(y yVar) {
        return L(yVar);
    }

    public r l() {
        return new r(-2, -2);
    }

    public final boolean y() {
        return true;
    }

    public final void z(RecyclerView recyclerView) {
    }
}
