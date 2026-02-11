package androidx.recyclerview.widget;

import B2.J0;
import F1.u;
import N.H;
import P4.f;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import c1.m;
import com.google.android.gms.internal.ads.Gm;
import com.google.android.gms.internal.measurement.C2051g2;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.BitSet;
import u0.C2672D;
import u0.C2674F;
import u0.q;
import u0.r;
import u0.y;

public class StaggeredGridLayoutManager extends q {

    /* renamed from: h  reason: collision with root package name */
    public final int f8358h = -1;

    /* renamed from: i  reason: collision with root package name */
    public final u[] f8359i;
    public final J0 j;

    /* renamed from: k  reason: collision with root package name */
    public final J0 f8360k;

    /* renamed from: l  reason: collision with root package name */
    public final int f8361l;

    /* renamed from: m  reason: collision with root package name */
    public final boolean f8362m;

    /* renamed from: n  reason: collision with root package name */
    public final boolean f8363n;

    /* renamed from: o  reason: collision with root package name */
    public final m f8364o;

    /* renamed from: p  reason: collision with root package name */
    public final int f8365p;

    /* renamed from: q  reason: collision with root package name */
    public C2674F f8366q;

    /* renamed from: r  reason: collision with root package name */
    public final boolean f8367r;

    /* renamed from: s  reason: collision with root package name */
    public final f f8368s;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v8, resolved type: F1.u[]} */
    /* JADX WARNING: type inference failed for: r1v0, types: [c1.m, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r9v4, types: [F1.u, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public StaggeredGridLayoutManager(android.content.Context r6, android.util.AttributeSet r7, int r8, int r9) {
        /*
            r5 = this;
            r5.<init>()
            r0 = -1
            r5.f8358h = r0
            r0 = 0
            r5.f8362m = r0
            r5.f8363n = r0
            c1.m r1 = new c1.m
            r1.<init>()
            r5.f8364o = r1
            r2 = 2
            r5.f8365p = r2
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            q2.g r2 = new q2.g
            r3 = 6
            r2.<init>(r3, r5)
            r2 = 1
            r5.f8367r = r2
            P4.f r3 = new P4.f
            r4 = 15
            r3.<init>((int) r4, (java.lang.Object) r5)
            r5.f8368s = r3
            u0.i r6 = u0.q.w(r6, r7, r8, r9)
            int r7 = r6.f21631b
            if (r7 == 0) goto L_0x003f
            if (r7 != r2) goto L_0x0037
            goto L_0x003f
        L_0x0037:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "invalid orientation."
            r6.<init>(r7)
            throw r6
        L_0x003f:
            r8 = 0
            r5.a(r8)
            int r9 = r5.f8361l
            if (r7 != r9) goto L_0x0048
            goto L_0x0055
        L_0x0048:
            r5.f8361l = r7
            B2.J0 r7 = r5.j
            B2.J0 r9 = r5.f8360k
            r5.j = r9
            r5.f8360k = r7
            r5.H()
        L_0x0055:
            int r7 = r6.f21632c
            r5.a(r8)
            int r9 = r5.f8358h
            if (r7 == r9) goto L_0x0096
            r1.f8515a = r8
            r5.H()
            r5.f8358h = r7
            java.util.BitSet r7 = new java.util.BitSet
            int r9 = r5.f8358h
            r7.<init>(r9)
            int r7 = r5.f8358h
            F1.u[] r7 = new F1.u[r7]
            r5.f8359i = r7
        L_0x0072:
            int r7 = r5.f8358h
            if (r0 >= r7) goto L_0x0093
            F1.u[] r7 = r5.f8359i
            F1.u r9 = new F1.u
            r9.<init>()
            r9.f1951d = r5
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r9.f1952e = r1
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r9.f1948a = r1
            r9.f1949b = r1
            r9.f1950c = r0
            r7[r0] = r9
            int r0 = r0 + 1
            goto L_0x0072
        L_0x0093:
            r5.H()
        L_0x0096:
            boolean r6 = r6.f21633d
            r5.a(r8)
            u0.F r7 = r5.f8366q
            if (r7 == 0) goto L_0x00a5
            boolean r8 = r7.f21581y
            if (r8 == r6) goto L_0x00a5
            r7.f21581y = r6
        L_0x00a5:
            r5.f8362m = r6
            r5.H()
            int r6 = r5.f8361l
            B2.J0 r6 = B2.J0.g(r5, r6)
            r5.j = r6
            int r6 = r5.f8361l
            int r2 = r2 - r6
            B2.J0 r6 = B2.J0.g(r5, r2)
            r5.f8360k = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }

    public final void A(AccessibilityEvent accessibilityEvent) {
        super.A(accessibilityEvent);
        if (p() > 0) {
            View O6 = O(false);
            View N6 = N(false);
            if (O6 != null && N6 != null) {
                ((r) O6.getLayoutParams()).getClass();
                throw null;
            }
        }
    }

    public final void B(Parcelable parcelable) {
        if (parcelable instanceof C2674F) {
            this.f8366q = (C2674F) parcelable;
            H();
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [android.os.Parcelable, u0.F, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v4, types: [android.os.Parcelable, u0.F, java.lang.Object] */
    public final Parcelable C() {
        View view;
        C2674F f6 = this.f8366q;
        if (f6 != null) {
            ? obj = new Object();
            obj.f21576t = f6.f21576t;
            obj.f21574r = f6.f21574r;
            obj.f21575s = f6.f21575s;
            obj.f21577u = f6.f21577u;
            obj.f21578v = f6.f21578v;
            obj.f21579w = f6.f21579w;
            obj.f21581y = f6.f21581y;
            obj.f21582z = f6.f21582z;
            obj.f21573A = f6.f21573A;
            obj.f21580x = f6.f21580x;
            return obj;
        }
        ? obj2 = new Object();
        obj2.f21581y = this.f8362m;
        obj2.f21582z = false;
        obj2.f21573A = false;
        obj2.f21578v = 0;
        if (p() > 0) {
            P();
            obj2.f21574r = 0;
            if (this.f8363n) {
                view = N(true);
            } else {
                view = O(true);
            }
            if (view == null) {
                obj2.f21575s = -1;
                int i6 = this.f8358h;
                obj2.f21576t = i6;
                obj2.f21577u = new int[i6];
                for (int i7 = 0; i7 < this.f8358h; i7++) {
                    u uVar = this.f8359i[i7];
                    int i8 = uVar.f1948a;
                    if (i8 == Integer.MIN_VALUE) {
                        if (((ArrayList) uVar.f1952e).size() == 0) {
                            i8 = Integer.MIN_VALUE;
                        } else {
                            View view2 = (View) ((ArrayList) uVar.f1952e).get(0);
                            uVar.f1948a = ((StaggeredGridLayoutManager) uVar.f1951d).j.i(view2);
                            ((C2672D) view2.getLayoutParams()).getClass();
                            i8 = uVar.f1948a;
                        }
                    }
                    if (i8 != Integer.MIN_VALUE) {
                        i8 -= this.j.k();
                    }
                    obj2.f21577u[i7] = i8;
                }
                return obj2;
            }
            ((r) view.getLayoutParams()).getClass();
            throw null;
        }
        obj2.f21574r = -1;
        obj2.f21575s = -1;
        obj2.f21576t = 0;
        return obj2;
    }

    public final void D(int i6) {
        if (i6 == 0) {
            J();
        }
    }

    public final boolean J() {
        int i6 = this.f8358h;
        boolean z3 = this.f8363n;
        if (p() == 0 || this.f8365p == 0 || !this.f21647e) {
            return false;
        }
        if (z3) {
            Q();
            P();
        } else {
            P();
            Q();
        }
        int p6 = p();
        int i7 = p6 - 1;
        new BitSet(i6).set(0, i6, true);
        if (this.f8361l == 1) {
            RecyclerView recyclerView = this.f21644b;
            Field field = H.f3262a;
            if (recyclerView.getLayoutDirection() != 1) {
            }
        }
        if (z3) {
            p6 = -1;
        } else {
            i7 = 0;
        }
        if (i7 == p6) {
            return false;
        }
        ((C2672D) o(i7).getLayoutParams()).getClass();
        throw null;
    }

    public final int K(y yVar) {
        if (p() == 0) {
            return 0;
        }
        J0 j02 = this.j;
        boolean z3 = !this.f8367r;
        return C2051g2.f(yVar, j02, O(z3), N(z3), this, this.f8367r);
    }

    public final void L(y yVar) {
        if (p() != 0) {
            boolean z3 = !this.f8367r;
            View O6 = O(z3);
            View N6 = N(z3);
            if (p() != 0 && yVar.a() != 0 && O6 != null && N6 != null) {
                ((r) O6.getLayoutParams()).getClass();
                throw null;
            }
        }
    }

    public final int M(y yVar) {
        if (p() == 0) {
            return 0;
        }
        J0 j02 = this.j;
        boolean z3 = !this.f8367r;
        return C2051g2.g(yVar, j02, O(z3), N(z3), this, this.f8367r);
    }

    public final View N(boolean z3) {
        int k5 = this.j.k();
        int j5 = this.j.j();
        View view = null;
        for (int p6 = p() - 1; p6 >= 0; p6--) {
            View o6 = o(p6);
            int i6 = this.j.i(o6);
            int h6 = this.j.h(o6);
            if (h6 > k5 && i6 < j5) {
                if (h6 <= j5 || !z3) {
                    return o6;
                }
                if (view == null) {
                    view = o6;
                }
            }
        }
        return view;
    }

    public final View O(boolean z3) {
        int k5 = this.j.k();
        int j5 = this.j.j();
        int p6 = p();
        View view = null;
        for (int i6 = 0; i6 < p6; i6++) {
            View o6 = o(i6);
            int i7 = this.j.i(o6);
            if (this.j.h(o6) > k5 && i7 < j5) {
                if (i7 >= k5 || !z3) {
                    return o6;
                }
                if (view == null) {
                    view = o6;
                }
            }
        }
        return view;
    }

    public final void P() {
        if (p() != 0) {
            q.v(o(0));
            throw null;
        }
    }

    public final void Q() {
        int p6 = p();
        if (p6 != 0) {
            q.v(o(p6 - 1));
            throw null;
        }
    }

    public final void a(String str) {
        RecyclerView recyclerView;
        if (this.f8366q == null && (recyclerView = this.f21644b) != null) {
            recyclerView.b(str);
        }
    }

    public final boolean b() {
        if (this.f8361l == 0) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        if (this.f8361l == 1) {
            return true;
        }
        return false;
    }

    public final boolean d(r rVar) {
        return rVar instanceof C2672D;
    }

    public final int f(y yVar) {
        return K(yVar);
    }

    public final void g(y yVar) {
        L(yVar);
    }

    public final int h(y yVar) {
        return M(yVar);
    }

    public final int i(y yVar) {
        return K(yVar);
    }

    public final void j(y yVar) {
        L(yVar);
    }

    public final int k(y yVar) {
        return M(yVar);
    }

    public final r l() {
        if (this.f8361l == 0) {
            return new r(-2, -1);
        }
        return new r(-1, -2);
    }

    public final r m(Context context, AttributeSet attributeSet) {
        return new r(context, attributeSet);
    }

    public final r n(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new r((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new r(layoutParams);
    }

    public final int q(Gm gm, y yVar) {
        if (this.f8361l == 1) {
            return this.f8358h;
        }
        super.q(gm, yVar);
        return 1;
    }

    public final int x(Gm gm, y yVar) {
        if (this.f8361l == 0) {
            return this.f8358h;
        }
        super.x(gm, yVar);
        return 1;
    }

    public final boolean y() {
        if (this.f8365p != 0) {
            return true;
        }
        return false;
    }

    public final void z(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f21644b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.f8368s);
        }
        for (int i6 = 0; i6 < this.f8358h; i6++) {
            u uVar = this.f8359i[i6];
            ((ArrayList) uVar.f1952e).clear();
            uVar.f1948a = Integer.MIN_VALUE;
            uVar.f1949b = Integer.MIN_VALUE;
        }
        recyclerView.requestLayout();
    }
}
