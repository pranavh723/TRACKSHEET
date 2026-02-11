package androidx.recyclerview.widget;

import Q3.A;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.ViewGroup;
import com.google.android.gms.internal.ads.Gm;
import n.C2477s;
import u0.C2682h;
import u0.q;
import u0.r;
import u0.y;

public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: p  reason: collision with root package name */
    public final int f8294p = -1;

    /* renamed from: q  reason: collision with root package name */
    public final A f8295q;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6, i7);
        new SparseIntArray();
        new SparseIntArray();
        A a6 = new A(22);
        this.f8295q = a6;
        new Rect();
        int i8 = q.w(context, attributeSet, i6, i7).f21632c;
        if (i8 != this.f8294p) {
            if (i8 >= 1) {
                this.f8294p = i8;
                ((SparseIntArray) a6.f5106s).clear();
                H();
                return;
            }
            throw new IllegalArgumentException(C2477s.c(i8, "Span count should be at least 1. Provided "));
        }
    }

    public final void Q(boolean z3) {
        if (!z3) {
            super.Q(false);
            return;
        }
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    public final int R(Gm gm, y yVar, int i6) {
        int i7;
        boolean z3 = yVar.f21657c;
        A a6 = this.f8295q;
        if (!z3) {
            int i8 = this.f8294p;
            a6.getClass();
            return A.Q(i6, i8);
        }
        RecyclerView recyclerView = (RecyclerView) gm.f9783f;
        y yVar2 = recyclerView.f8339o0;
        if (i6 < 0 || i6 >= yVar2.a()) {
            StringBuilder i9 = C2477s.i(i6, "invalid position ", ". State item count is ");
            i9.append(yVar2.a());
            i9.append(recyclerView.h());
            throw new IndexOutOfBoundsException(i9.toString());
        }
        if (!yVar2.f21657c) {
            i7 = i6;
        } else {
            i7 = recyclerView.f8346t.m(i6, 0);
        }
        if (i7 == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i6);
            return 0;
        }
        int i10 = this.f8294p;
        a6.getClass();
        return A.Q(i7, i10);
    }

    public final boolean d(r rVar) {
        return rVar instanceof C2682h;
    }

    public final r l() {
        if (this.f8296h == 0) {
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
        if (this.f8296h == 1) {
            return this.f8294p;
        }
        if (yVar.a() < 1) {
            return 0;
        }
        return R(gm, yVar, yVar.a() - 1) + 1;
    }

    public final int x(Gm gm, y yVar) {
        if (this.f8296h == 0) {
            return this.f8294p;
        }
        if (yVar.a() < 1) {
            return 0;
        }
        return R(gm, yVar, yVar.a() - 1) + 1;
    }
}
