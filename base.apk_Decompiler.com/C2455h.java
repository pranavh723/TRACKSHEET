package n;

import N2.b;
import W1.l;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.stoopidideas.attendex.R;
import java.util.ArrayList;
import m.i;
import m.j;
import m.k;
import m.o;
import m.p;
import m.q;
import m.t;

/* renamed from: n.h  reason: case insensitive filesystem */
public final class C2455h implements p {

    /* renamed from: A  reason: collision with root package name */
    public boolean f20717A;

    /* renamed from: B  reason: collision with root package name */
    public boolean f20718B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f20719C;

    /* renamed from: D  reason: collision with root package name */
    public int f20720D;
    public int E;

    /* renamed from: F  reason: collision with root package name */
    public int f20721F;

    /* renamed from: G  reason: collision with root package name */
    public boolean f20722G;

    /* renamed from: H  reason: collision with root package name */
    public final SparseBooleanArray f20723H = new SparseBooleanArray();
    public C2449e I;

    /* renamed from: J  reason: collision with root package name */
    public C2449e f20724J;

    /* renamed from: K  reason: collision with root package name */
    public b f20725K;

    /* renamed from: L  reason: collision with root package name */
    public C2451f f20726L;

    /* renamed from: M  reason: collision with root package name */
    public final l f20727M = new l(11, (Object) this);

    /* renamed from: r  reason: collision with root package name */
    public final Context f20728r;

    /* renamed from: s  reason: collision with root package name */
    public Context f20729s;

    /* renamed from: t  reason: collision with root package name */
    public i f20730t;

    /* renamed from: u  reason: collision with root package name */
    public final LayoutInflater f20731u;

    /* renamed from: v  reason: collision with root package name */
    public o f20732v;

    /* renamed from: w  reason: collision with root package name */
    public final int f20733w = R.layout.abc_action_menu_item_layout;

    /* renamed from: x  reason: collision with root package name */
    public ActionMenuView f20734x;

    /* renamed from: y  reason: collision with root package name */
    public C2453g f20735y;

    /* renamed from: z  reason: collision with root package name */
    public Drawable f20736z;

    public C2455h(Context context) {
        this.f20728r = context;
        this.f20731u = LayoutInflater.from(context);
    }

    public final void a() {
        ActionMenuView actionMenuView;
        int i6;
        j jVar;
        ActionMenuView actionMenuView2 = this.f20734x;
        ArrayList arrayList = null;
        boolean z3 = false;
        if (actionMenuView2 != null) {
            i iVar = this.f20730t;
            if (iVar != null) {
                iVar.i();
                ArrayList k5 = this.f20730t.k();
                int size = k5.size();
                i6 = 0;
                for (int i7 = 0; i7 < size; i7++) {
                    j jVar2 = (j) k5.get(i7);
                    if ((jVar2.f20498x & 32) == 32) {
                        View childAt = actionMenuView2.getChildAt(i6);
                        if (childAt instanceof q) {
                            jVar = ((q) childAt).getItemData();
                        } else {
                            jVar = null;
                        }
                        View c2 = c(jVar2, childAt, actionMenuView2);
                        if (jVar2 != jVar) {
                            c2.setPressed(false);
                            c2.jumpDrawablesToCurrentState();
                        }
                        if (c2 != childAt) {
                            ViewGroup viewGroup = (ViewGroup) c2.getParent();
                            if (viewGroup != null) {
                                viewGroup.removeView(c2);
                            }
                            this.f20734x.addView(c2, i6);
                        }
                        i6++;
                    }
                }
            } else {
                i6 = 0;
            }
            while (i6 < actionMenuView2.getChildCount()) {
                if (actionMenuView2.getChildAt(i6) == this.f20735y) {
                    i6++;
                } else {
                    actionMenuView2.removeViewAt(i6);
                }
            }
        }
        this.f20734x.requestLayout();
        i iVar2 = this.f20730t;
        if (iVar2 != null) {
            iVar2.i();
            ArrayList arrayList2 = iVar2.f20462i;
            int size2 = arrayList2.size();
            for (int i8 = 0; i8 < size2; i8++) {
                ((j) arrayList2.get(i8)).getClass();
            }
        }
        i iVar3 = this.f20730t;
        if (iVar3 != null) {
            iVar3.i();
            arrayList = iVar3.j;
        }
        if (this.f20718B && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z3 = !((j) arrayList.get(0)).f20475B;
            } else if (size3 > 0) {
                z3 = true;
            }
        }
        if (z3) {
            if (this.f20735y == null) {
                this.f20735y = new C2453g(this, this.f20728r);
            }
            ViewGroup viewGroup2 = (ViewGroup) this.f20735y.getParent();
            if (viewGroup2 != this.f20734x) {
                if (viewGroup2 != null) {
                    viewGroup2.removeView(this.f20735y);
                }
                ActionMenuView actionMenuView3 = this.f20734x;
                C2453g gVar = this.f20735y;
                actionMenuView3.getClass();
                C2459j h6 = ActionMenuView.h();
                h6.f20740a = true;
                actionMenuView3.addView(gVar, h6);
            }
        } else {
            C2453g gVar2 = this.f20735y;
            if (gVar2 != null && gVar2.getParent() == (actionMenuView = this.f20734x)) {
                actionMenuView.removeView(this.f20735y);
            }
        }
        this.f20734x.setOverflowReserved(this.f20718B);
    }

    public final void b(i iVar, boolean z3) {
        h();
        C2449e eVar = this.f20724J;
        if (eVar != null && eVar.b()) {
            eVar.f20511i.dismiss();
        }
        o oVar = this.f20732v;
        if (oVar != null) {
            oVar.b(iVar, z3);
        }
    }

    public final View c(j jVar, View view, ActionMenuView actionMenuView) {
        View view2;
        q qVar;
        View view3 = jVar.f20500z;
        if (view3 != null) {
            view2 = view3;
        } else {
            view2 = null;
        }
        int i6 = 8;
        if (view2 == null || !((jVar.f20499y & 8) == 0 || view3 == null)) {
            if (view instanceof q) {
                qVar = (q) view;
            } else {
                qVar = (q) this.f20731u.inflate(this.f20733w, actionMenuView, false);
            }
            qVar.b(jVar);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) qVar;
            actionMenuItemView.setItemInvoker(this.f20734x);
            if (this.f20726L == null) {
                this.f20726L = new C2451f(this);
            }
            actionMenuItemView.setPopupCallback(this.f20726L);
            view2 = (View) qVar;
        }
        if (!jVar.f20475B) {
            i6 = 0;
        }
        view2.setVisibility(i6);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        actionMenuView.getClass();
        if (!(layoutParams instanceof C2459j)) {
            view2.setLayoutParams(ActionMenuView.i(layoutParams));
        }
        return view2;
    }

    public final boolean d(j jVar) {
        return false;
    }

    public final void e(Context context, i iVar) {
        this.f20729s = context;
        LayoutInflater.from(context);
        this.f20730t = iVar;
        Resources resources = context.getResources();
        if (!this.f20719C) {
            this.f20718B = true;
        }
        int i6 = 2;
        this.f20720D = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i7 = configuration.screenWidthDp;
        int i8 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i7 > 600 || ((i7 > 960 && i8 > 720) || (i7 > 720 && i8 > 960))) {
            i6 = 5;
        } else if (i7 >= 500 || ((i7 > 640 && i8 > 480) || (i7 > 480 && i8 > 640))) {
            i6 = 4;
        } else if (i7 >= 360) {
            i6 = 3;
        }
        this.f20721F = i6;
        int i9 = this.f20720D;
        if (this.f20718B) {
            if (this.f20735y == null) {
                C2453g gVar = new C2453g(this, this.f20728r);
                this.f20735y = gVar;
                if (this.f20717A) {
                    gVar.setImageDrawable(this.f20736z);
                    this.f20736z = null;
                    this.f20717A = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f20735y.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i9 -= this.f20735y.getMeasuredWidth();
        } else {
            this.f20735y = null;
        }
        this.E = i9;
        float f6 = resources.getDisplayMetrics().density;
    }

    public final boolean f() {
        int i6;
        ArrayList arrayList;
        int i7;
        boolean z3;
        boolean z6;
        boolean z7;
        boolean z8;
        C2455h hVar = this;
        i iVar = hVar.f20730t;
        if (iVar != null) {
            arrayList = iVar.k();
            i6 = arrayList.size();
        } else {
            i6 = 0;
            arrayList = null;
        }
        int i8 = hVar.f20721F;
        int i9 = hVar.E;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ActionMenuView actionMenuView = hVar.f20734x;
        int i10 = 0;
        boolean z9 = false;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i7 = 2;
            z3 = true;
            if (i10 >= i6) {
                break;
            }
            j jVar = (j) arrayList.get(i10);
            int i13 = jVar.f20499y;
            if ((i13 & 2) == 2) {
                i11++;
            } else if ((i13 & 1) == 1) {
                i12++;
            } else {
                z9 = true;
            }
            if (hVar.f20722G && jVar.f20475B) {
                i8 = 0;
            }
            i10++;
        }
        if (hVar.f20718B && (z9 || i12 + i11 > i8)) {
            i8--;
        }
        int i14 = i8 - i11;
        SparseBooleanArray sparseBooleanArray = hVar.f20723H;
        sparseBooleanArray.clear();
        int i15 = 0;
        int i16 = 0;
        while (i15 < i6) {
            j jVar2 = (j) arrayList.get(i15);
            int i17 = jVar2.f20499y;
            if ((i17 & 2) == i7) {
                z6 = z3;
            } else {
                z6 = false;
            }
            int i18 = jVar2.f20477b;
            if (z6) {
                View c2 = hVar.c(jVar2, (View) null, actionMenuView);
                c2.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredWidth = c2.getMeasuredWidth();
                i9 -= measuredWidth;
                if (i16 == 0) {
                    i16 = measuredWidth;
                }
                if (i18 != 0) {
                    sparseBooleanArray.put(i18, z3);
                }
                jVar2.d(z3);
            } else if ((i17 & true) == z3) {
                boolean z10 = sparseBooleanArray.get(i18);
                if ((i14 > 0 || z10) && i9 > 0) {
                    z7 = z3;
                } else {
                    z7 = false;
                }
                if (z7) {
                    View c6 = hVar.c(jVar2, (View) null, actionMenuView);
                    c6.measure(makeMeasureSpec, makeMeasureSpec);
                    int measuredWidth2 = c6.getMeasuredWidth();
                    i9 -= measuredWidth2;
                    if (i16 == 0) {
                        i16 = measuredWidth2;
                    }
                    if (i9 + i16 > 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z7 &= z8;
                }
                if (z7 && i18 != 0) {
                    sparseBooleanArray.put(i18, true);
                } else if (z10) {
                    sparseBooleanArray.put(i18, false);
                    int i19 = 0;
                    while (i19 < i15) {
                        j jVar3 = (j) arrayList.get(i19);
                        if (jVar3.f20477b == i18) {
                            if ((jVar3.f20498x & 32) == 32) {
                                i14++;
                            }
                            jVar3.d(false);
                        }
                        i19++;
                    }
                }
                if (z7) {
                    i14--;
                }
                jVar2.d(z7);
            } else {
                jVar2.d(false);
                i15++;
                i7 = 2;
                hVar = this;
                z3 = true;
            }
            i15++;
            i7 = 2;
            hVar = this;
            z3 = true;
        }
        return z3;
    }

    public final boolean g(t tVar) {
        boolean z3;
        if (tVar.hasVisibleItems()) {
            t tVar2 = tVar;
            while (true) {
                i iVar = tVar2.f20530w;
                if (iVar == this.f20730t) {
                    break;
                }
                tVar2 = iVar;
            }
            ActionMenuView actionMenuView = this.f20734x;
            View view = null;
            if (actionMenuView != null) {
                int childCount = actionMenuView.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 >= childCount) {
                        break;
                    }
                    View childAt = actionMenuView.getChildAt(i6);
                    if ((childAt instanceof q) && ((q) childAt).getItemData() == tVar2.f20531x) {
                        view = childAt;
                        break;
                    }
                    i6++;
                }
            }
            if (view != null) {
                tVar.f20531x.getClass();
                int size = tVar.f20459f.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size) {
                        z3 = false;
                        break;
                    }
                    MenuItem item = tVar.getItem(i7);
                    if (item.isVisible() && item.getIcon() != null) {
                        z3 = true;
                        break;
                    }
                    i7++;
                }
                C2449e eVar = new C2449e(this, this.f20729s, tVar, view);
                this.f20724J = eVar;
                eVar.f20509g = z3;
                k kVar = eVar.f20511i;
                if (kVar != null) {
                    kVar.n(z3);
                }
                C2449e eVar2 = this.f20724J;
                if (!eVar2.b()) {
                    if (eVar2.f20507e != null) {
                        eVar2.d(0, 0, false, false);
                    } else {
                        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                    }
                }
                o oVar = this.f20732v;
                if (oVar != null) {
                    oVar.i(tVar);
                }
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        ActionMenuView actionMenuView;
        b bVar = this.f20725K;
        if (bVar == null || (actionMenuView = this.f20734x) == null) {
            C2449e eVar = this.I;
            if (eVar == null) {
                return false;
            }
            if (eVar.b()) {
                eVar.f20511i.dismiss();
            }
            return true;
        }
        actionMenuView.removeCallbacks(bVar);
        this.f20725K = null;
        return true;
    }

    public final void i(o oVar) {
        throw null;
    }

    public final boolean j(j jVar) {
        return false;
    }

    public final boolean k() {
        i iVar;
        if (!this.f20718B) {
            return false;
        }
        C2449e eVar = this.I;
        if ((eVar != null && eVar.b()) || (iVar = this.f20730t) == null || this.f20734x == null || this.f20725K != null) {
            return false;
        }
        iVar.i();
        if (iVar.j.isEmpty()) {
            return false;
        }
        b bVar = new b(this, new C2449e(this, this.f20729s, this.f20730t, (View) this.f20735y), 15, false);
        this.f20725K = bVar;
        this.f20734x.post(bVar);
        return true;
    }
}
