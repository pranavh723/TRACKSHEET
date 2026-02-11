package u0;

import N.C0204b;
import O.d;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.ads.Gm;

/* renamed from: u0.C  reason: case insensitive filesystem */
public final class C2671C extends C0204b {

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f21568d;

    public C2671C(RecyclerView recyclerView) {
        this.f21568d = recyclerView;
        new C2670B(this);
    }

    public final void a(View view, AccessibilityEvent accessibilityEvent) {
        super.a(view, accessibilityEvent);
        accessibilityEvent.setClassName(RecyclerView.class.getName());
        if ((view instanceof RecyclerView) && !this.f21568d.l()) {
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().A(accessibilityEvent);
            }
        }
    }

    public final void b(View view, d dVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f3294a;
        AccessibilityNodeInfo accessibilityNodeInfo = dVar.f3574a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = this.f21568d;
        if (!recyclerView.l() && recyclerView.getLayoutManager() != null) {
            q layoutManager = recyclerView.getLayoutManager();
            RecyclerView recyclerView2 = layoutManager.f21644b;
            Gm gm = recyclerView2.f8342r;
            if (recyclerView2.canScrollVertically(-1) || layoutManager.f21644b.canScrollHorizontally(-1)) {
                accessibilityNodeInfo.addAction(8192);
                accessibilityNodeInfo.setScrollable(true);
            }
            if (layoutManager.f21644b.canScrollVertically(1) || layoutManager.f21644b.canScrollHorizontally(1)) {
                accessibilityNodeInfo.addAction(4096);
                accessibilityNodeInfo.setScrollable(true);
            }
            y yVar = recyclerView2.f8339o0;
            accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(layoutManager.x(gm, yVar), layoutManager.q(gm, yVar), false, 0));
        }
    }

    public final boolean c(View view, int i6, Bundle bundle) {
        int i7;
        int i8;
        int i9;
        if (super.c(view, i6, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.f21568d;
        if (!recyclerView.l() && recyclerView.getLayoutManager() != null) {
            q layoutManager = recyclerView.getLayoutManager();
            RecyclerView recyclerView2 = layoutManager.f21644b;
            Gm gm = recyclerView2.f8342r;
            if (i6 != 4096) {
                if (i6 != 8192) {
                    i7 = 0;
                    i8 = 0;
                } else {
                    if (recyclerView2.canScrollVertically(-1)) {
                        i8 = -((layoutManager.f21649g - layoutManager.u()) - layoutManager.r());
                    } else {
                        i8 = 0;
                    }
                    if (layoutManager.f21644b.canScrollHorizontally(-1)) {
                        i7 = -((layoutManager.f21648f - layoutManager.s()) - layoutManager.t());
                    }
                }
                if (!(i8 == 0 && i7 == 0)) {
                    layoutManager.f21644b.r(i7, i8);
                    return true;
                }
            } else {
                if (recyclerView2.canScrollVertically(1)) {
                    i9 = (layoutManager.f21649g - layoutManager.u()) - layoutManager.r();
                } else {
                    i9 = 0;
                }
                if (layoutManager.f21644b.canScrollHorizontally(1)) {
                    i7 = (layoutManager.f21648f - layoutManager.s()) - layoutManager.t();
                    layoutManager.f21644b.r(i7, i8);
                    return true;
                }
            }
            i7 = 0;
            layoutManager.f21644b.r(i7, i8);
            return true;
        }
        return false;
    }
}
