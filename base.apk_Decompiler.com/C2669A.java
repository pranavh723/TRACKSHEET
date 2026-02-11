package u0;

import N.H;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.ads.C0920b;
import java.lang.reflect.Field;

/* renamed from: u0.A  reason: case insensitive filesystem */
public final class C2669A implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public int f21560r;

    /* renamed from: s  reason: collision with root package name */
    public int f21561s;

    /* renamed from: t  reason: collision with root package name */
    public OverScroller f21562t;

    /* renamed from: u  reason: collision with root package name */
    public Interpolator f21563u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f21564v = false;

    /* renamed from: w  reason: collision with root package name */
    public boolean f21565w = false;

    /* renamed from: x  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f21566x;

    public C2669A(RecyclerView recyclerView) {
        this.f21566x = recyclerView;
        l lVar = RecyclerView.f8304B0;
        this.f21563u = lVar;
        this.f21562t = new OverScroller(recyclerView.getContext(), lVar);
    }

    public final void a() {
        if (this.f21564v) {
            this.f21565w = true;
            return;
        }
        RecyclerView recyclerView = this.f21566x;
        recyclerView.removeCallbacks(this);
        Field field = H.f3262a;
        recyclerView.postOnAnimation(this);
    }

    public final void run() {
        int i6;
        int i7;
        boolean z3;
        boolean z6;
        boolean z7;
        RecyclerView recyclerView = this.f21566x;
        if (recyclerView.f8357z == null) {
            recyclerView.removeCallbacks(this);
            this.f21562t.abortAnimation();
            return;
        }
        this.f21565w = false;
        this.f21564v = true;
        recyclerView.d();
        OverScroller overScroller = this.f21562t;
        recyclerView.f8357z.getClass();
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            this.f21560r = currX;
            this.f21561s = currY;
            int i8 = currX - this.f21560r;
            int i9 = currY - this.f21561s;
            int[] iArr = recyclerView.f8349u0;
            if (recyclerView.f(i8, i9, 1, iArr, (int[]) null)) {
                i7 = i8 - iArr[0];
                i6 = i9 - iArr[1];
            } else {
                i7 = i8;
                i6 = i9;
            }
            if (!recyclerView.f8307A.isEmpty()) {
                recyclerView.invalidate();
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.c(i7, i6);
            }
            recyclerView.g((int[]) null, 1);
            if (!recyclerView.awakenScrollBars()) {
                recyclerView.invalidate();
            }
            if (i6 == 0 || !recyclerView.f8357z.c() || i6 != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (i7 == 0 || !recyclerView.f8357z.b() || i7 != 0) {
                z6 = false;
            } else {
                z6 = true;
            }
            if (!(i7 == 0 && i6 == 0) && !z6 && !z3) {
                z7 = false;
            } else {
                z7 = true;
            }
            if (overScroller.isFinished() || (!z7 && !recyclerView.k())) {
                recyclerView.setScrollState(0);
                C0920b bVar = recyclerView.n0;
                bVar.getClass();
                bVar.f13335c = 0;
                recyclerView.s(1);
            } else {
                a();
                C2681g gVar = recyclerView.f8338m0;
                if (gVar != null) {
                    gVar.a(recyclerView, i7, i6);
                }
            }
        }
        this.f21564v = false;
        if (this.f21565w) {
            a();
        }
    }
}
