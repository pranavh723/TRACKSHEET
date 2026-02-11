package androidx.appcompat.widget;

import B2.D;
import Q3.A;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import m.h;
import m.i;
import m.j;
import m.k;
import n.C2437W;
import n.C2438X;
import n.C2449e;
import n.C2453g;
import n.C2455h;
import n.C2457i;
import n.C2459j;
import n.C2461k;
import n.T0;

public class ActionMenuView extends C2438X implements h {

    /* renamed from: G  reason: collision with root package name */
    public i f7396G;

    /* renamed from: H  reason: collision with root package name */
    public Context f7397H;
    public int I = 0;

    /* renamed from: J  reason: collision with root package name */
    public C2455h f7398J;

    /* renamed from: K  reason: collision with root package name */
    public A f7399K;

    /* renamed from: L  reason: collision with root package name */
    public boolean f7400L;

    /* renamed from: M  reason: collision with root package name */
    public int f7401M;

    /* renamed from: N  reason: collision with root package name */
    public final int f7402N;

    /* renamed from: O  reason: collision with root package name */
    public final int f7403O;

    /* renamed from: P  reason: collision with root package name */
    public C2461k f7404P;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setBaselineAligned(false);
        float f6 = context.getResources().getDisplayMetrics().density;
        this.f7402N = (int) (56.0f * f6);
        this.f7403O = (int) (f6 * 4.0f);
        this.f7397H = context;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.widget.LinearLayout$LayoutParams, n.j] */
    public static C2459j h() {
        ? layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.f20740a = false;
        layoutParams.gravity = 16;
        return layoutParams;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [android.widget.LinearLayout$LayoutParams] */
    /* JADX WARNING: type inference failed for: r0v3, types: [android.widget.LinearLayout$LayoutParams, n.j] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static n.C2459j i(android.view.ViewGroup.LayoutParams r1) {
        /*
            if (r1 == 0) goto L_0x0020
            boolean r0 = r1 instanceof n.C2459j
            if (r0 == 0) goto L_0x0012
            n.j r0 = new n.j
            n.j r1 = (n.C2459j) r1
            r0.<init>(r1)
            boolean r1 = r1.f20740a
            r0.f20740a = r1
            goto L_0x0017
        L_0x0012:
            n.j r0 = new n.j
            r0.<init>(r1)
        L_0x0017:
            int r1 = r0.gravity
            if (r1 > 0) goto L_0x001f
            r1 = 16
            r0.gravity = r1
        L_0x001f:
            return r0
        L_0x0020:
            n.j r1 = h()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionMenuView.i(android.view.ViewGroup$LayoutParams):n.j");
    }

    public final boolean a(j jVar) {
        return this.f7396G.p(jVar, (k) null, 0);
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C2459j;
    }

    public final /* bridge */ /* synthetic */ C2437W d() {
        return h();
    }

    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [n.W, android.widget.LinearLayout$LayoutParams] */
    public final C2437W e(AttributeSet attributeSet) {
        return new LinearLayout.LayoutParams(getContext(), attributeSet);
    }

    public final /* bridge */ /* synthetic */ C2437W f(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public Menu getMenu() {
        if (this.f7396G == null) {
            Context context = getContext();
            i iVar = new i(context);
            this.f7396G = iVar;
            iVar.f20458e = new A(15, (Object) this);
            C2455h hVar = new C2455h(context);
            this.f7398J = hVar;
            hVar.f20718B = true;
            hVar.f20719C = true;
            hVar.f20732v = new D(29);
            this.f7396G.b(hVar, this.f7397H);
            C2455h hVar2 = this.f7398J;
            hVar2.f20734x = this;
            this.f7396G = hVar2.f20730t;
        }
        return this.f7396G;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        C2455h hVar = this.f7398J;
        C2453g gVar = hVar.f20735y;
        if (gVar != null) {
            return gVar.getDrawable();
        }
        if (hVar.f20717A) {
            return hVar.f20736z;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.I;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public final boolean j(int i6) {
        boolean z3 = false;
        if (i6 == 0) {
            return false;
        }
        View childAt = getChildAt(i6 - 1);
        View childAt2 = getChildAt(i6);
        if (i6 < getChildCount() && (childAt instanceof C2457i)) {
            z3 = ((C2457i) childAt).e();
        }
        if (i6 <= 0 || !(childAt2 instanceof C2457i)) {
            return z3;
        }
        return ((C2457i) childAt2).f() | z3;
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C2455h hVar = this.f7398J;
        if (hVar != null) {
            hVar.a();
            C2449e eVar = this.f7398J.I;
            if (eVar != null && eVar.b()) {
                this.f7398J.h();
                this.f7398J.k();
            }
        }
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C2455h hVar = this.f7398J;
        if (hVar != null) {
            hVar.h();
            C2449e eVar = hVar.f20724J;
            if (eVar != null && eVar.b()) {
                eVar.f20511i.dismiss();
            }
        }
    }

    public final void onLayout(boolean z3, int i6, int i7, int i8, int i9) {
        int i10;
        int i11;
        int i12;
        if (!this.f7400L) {
            super.onLayout(z3, i6, i7, i8, i9);
            return;
        }
        int childCount = getChildCount();
        int i13 = (i9 - i7) / 2;
        int dividerWidth = getDividerWidth();
        int i14 = i8 - i6;
        int paddingRight = (i14 - getPaddingRight()) - getPaddingLeft();
        boolean a6 = T0.a(this);
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                C2459j jVar = (C2459j) childAt.getLayoutParams();
                if (jVar.f20740a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (j(i17)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (a6) {
                        i11 = getPaddingLeft() + jVar.leftMargin;
                        i12 = i11 + measuredWidth;
                    } else {
                        i12 = (getWidth() - getPaddingRight()) - jVar.rightMargin;
                        i11 = i12 - measuredWidth;
                    }
                    int i18 = i13 - (measuredHeight / 2);
                    childAt.layout(i11, i18, i12, measuredHeight + i18);
                    paddingRight -= measuredWidth;
                    i15 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + jVar.leftMargin) + jVar.rightMargin;
                    j(i17);
                    i16++;
                }
            }
        }
        if (childCount == 1 && i15 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i19 = (i14 / 2) - (measuredWidth2 / 2);
            int i20 = i13 - (measuredHeight2 / 2);
            childAt2.layout(i19, i20, measuredWidth2 + i19, measuredHeight2 + i20);
            return;
        }
        int i21 = i16 - (i15 ^ 1);
        if (i21 > 0) {
            i10 = paddingRight / i21;
        } else {
            i10 = 0;
        }
        int max = Math.max(0, i10);
        if (a6) {
            int width = getWidth() - getPaddingRight();
            for (int i22 = 0; i22 < childCount; i22++) {
                View childAt3 = getChildAt(i22);
                C2459j jVar2 = (C2459j) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !jVar2.f20740a) {
                    int i23 = width - jVar2.rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i24 = i13 - (measuredHeight3 / 2);
                    childAt3.layout(i23 - measuredWidth3, i24, i23, measuredHeight3 + i24);
                    width = i23 - ((measuredWidth3 + jVar2.leftMargin) + max);
                }
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        for (int i25 = 0; i25 < childCount; i25++) {
            View childAt4 = getChildAt(i25);
            C2459j jVar3 = (C2459j) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !jVar3.f20740a) {
                int i26 = paddingLeft + jVar3.leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i27 = i13 - (measuredHeight4 / 2);
                childAt4.layout(i26, i27, i26 + measuredWidth4, measuredHeight4 + i27);
                paddingLeft = measuredWidth4 + jVar3.rightMargin + max + i26;
            }
        }
    }

    public final void onMeasure(int i6, int i7) {
        boolean z3;
        int i8;
        boolean z6;
        int i9;
        boolean z7;
        int i10;
        int i11;
        boolean z8;
        int i12;
        boolean z9;
        int i13;
        ActionMenuItemView actionMenuItemView;
        boolean z10;
        int i14;
        boolean z11;
        i iVar;
        boolean z12 = this.f7400L;
        if (View.MeasureSpec.getMode(i6) == 1073741824) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f7400L = z3;
        if (z12 != z3) {
            this.f7401M = 0;
        }
        int size = View.MeasureSpec.getSize(i6);
        if (!(!this.f7400L || (iVar = this.f7396G) == null || size == this.f7401M)) {
            this.f7401M = size;
            iVar.o(true);
        }
        int childCount = getChildCount();
        if (!this.f7400L || childCount <= 0) {
            int i15 = i7;
            for (int i16 = 0; i16 < childCount; i16++) {
                C2459j jVar = (C2459j) getChildAt(i16).getLayoutParams();
                jVar.rightMargin = 0;
                jVar.leftMargin = 0;
            }
            super.onMeasure(i6, i7);
            return;
        }
        int mode = View.MeasureSpec.getMode(i7);
        int size2 = View.MeasureSpec.getSize(i6);
        int size3 = View.MeasureSpec.getSize(i7);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i7, paddingBottom, -2);
        int i17 = size2 - paddingRight;
        int i18 = this.f7402N;
        int i19 = i17 / i18;
        int i20 = i17 % i18;
        if (i19 == 0) {
            setMeasuredDimension(i17, 0);
            return;
        }
        int i21 = (i20 / i19) + i18;
        int childCount2 = getChildCount();
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        boolean z13 = false;
        int i26 = 0;
        long j = 0;
        while (true) {
            i8 = this.f7403O;
            if (i25 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i25);
            int i27 = size3;
            int i28 = paddingBottom;
            if (childAt.getVisibility() == 8) {
                i12 = i21;
            } else {
                boolean z14 = childAt instanceof ActionMenuItemView;
                i23++;
                if (z14) {
                    childAt.setPadding(i8, 0, i8, 0);
                }
                C2459j jVar2 = (C2459j) childAt.getLayoutParams();
                jVar2.f20745f = false;
                jVar2.f20742c = 0;
                jVar2.f20741b = 0;
                jVar2.f20743d = false;
                jVar2.leftMargin = 0;
                jVar2.rightMargin = 0;
                if (!z14 || TextUtils.isEmpty(((ActionMenuItemView) childAt).getText())) {
                    z9 = false;
                } else {
                    z9 = true;
                }
                jVar2.f20744e = z9;
                if (jVar2.f20740a) {
                    i13 = 1;
                } else {
                    i13 = i19;
                }
                boolean z15 = z14;
                C2459j jVar3 = (C2459j) childAt.getLayoutParams();
                int i29 = i19;
                i12 = i21;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - i28, View.MeasureSpec.getMode(childMeasureSpec));
                if (z15) {
                    actionMenuItemView = (ActionMenuItemView) childAt;
                } else {
                    actionMenuItemView = null;
                }
                if (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                boolean z16 = z10;
                if (i13 <= 0 || (z10 && i13 < 2)) {
                    i14 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i12 * i13, Integer.MIN_VALUE), makeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i14 = measuredWidth / i12;
                    if (measuredWidth % i12 != 0) {
                        i14++;
                    }
                    if (z16 && i14 < 2) {
                        i14 = 2;
                    }
                }
                if (jVar3.f20740a || !z16) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                jVar3.f20743d = z11;
                jVar3.f20741b = i14;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i14 * i12, 1073741824), makeMeasureSpec);
                i24 = Math.max(i24, i14);
                if (jVar2.f20743d) {
                    i26++;
                }
                if (jVar2.f20740a) {
                    z13 = true;
                }
                i19 = i29 - i14;
                i22 = Math.max(i22, childAt.getMeasuredHeight());
                if (i14 == 1) {
                    j |= (long) (1 << i25);
                }
            }
            i25++;
            size3 = i27;
            paddingBottom = i28;
            i21 = i12;
        }
        int i30 = size3;
        int i31 = i19;
        int i32 = i21;
        if (!z13 || i23 != 2) {
            z6 = false;
        } else {
            z6 = true;
        }
        int i33 = i31;
        boolean z17 = false;
        while (true) {
            if (i26 <= 0 || i33 <= 0) {
                i9 = i22;
            } else {
                int i34 = Integer.MAX_VALUE;
                long j5 = 0;
                int i35 = 0;
                int i36 = 0;
                while (i36 < childCount2) {
                    boolean z18 = z6;
                    C2459j jVar4 = (C2459j) getChildAt(i36).getLayoutParams();
                    int i37 = i22;
                    if (jVar4.f20743d) {
                        int i38 = jVar4.f20741b;
                        if (i38 < i34) {
                            j5 = 1 << i36;
                            i34 = i38;
                            i35 = 1;
                        } else if (i38 == i34) {
                            j5 |= 1 << i36;
                            i35++;
                        }
                    }
                    i36++;
                    i22 = i37;
                    z6 = z18;
                }
                boolean z19 = z6;
                i9 = i22;
                j |= j5;
                if (i35 > i33) {
                    break;
                }
                int i39 = i34 + 1;
                int i40 = 0;
                while (i40 < childCount2) {
                    View childAt2 = getChildAt(i40);
                    C2459j jVar5 = (C2459j) childAt2.getLayoutParams();
                    boolean z20 = z13;
                    long j6 = (long) (1 << i40);
                    if ((j5 & j6) != 0) {
                        if (!z19 || !jVar5.f20744e) {
                            z8 = true;
                        } else {
                            z8 = true;
                            if (i33 == 1) {
                                childAt2.setPadding(i8 + i32, 0, i8, 0);
                            }
                        }
                        jVar5.f20741b += z8 ? 1 : 0;
                        jVar5.f20745f = z8;
                        i33--;
                    } else if (jVar5.f20741b == i39) {
                        j |= j6;
                    }
                    i40++;
                    z13 = z20;
                }
                i22 = i9;
                z6 = z19;
                z17 = true;
            }
        }
        i9 = i22;
        if (z13 || i23 != 1) {
            z7 = false;
        } else {
            z7 = true;
        }
        if (i33 > 0 && j != 0 && (i33 < i23 - 1 || z7 || i24 > 1)) {
            float bitCount = (float) Long.bitCount(j);
            if (!z7) {
                if ((j & 1) != 0 && !((C2459j) getChildAt(0).getLayoutParams()).f20744e) {
                    bitCount -= 0.5f;
                }
                int i41 = childCount2 - 1;
                if ((j & ((long) (1 << i41))) != 0 && !((C2459j) getChildAt(i41).getLayoutParams()).f20744e) {
                    bitCount -= 0.5f;
                }
            }
            if (bitCount > 0.0f) {
                i11 = (int) (((float) (i33 * i32)) / bitCount);
            } else {
                i11 = 0;
            }
            boolean z21 = z17;
            for (int i42 = 0; i42 < childCount2; i42++) {
                if ((j & ((long) (1 << i42))) != 0) {
                    View childAt3 = getChildAt(i42);
                    C2459j jVar6 = (C2459j) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        jVar6.f20742c = i11;
                        jVar6.f20745f = true;
                        if (i42 == 0 && !jVar6.f20744e) {
                            jVar6.leftMargin = (-i11) / 2;
                        }
                        z21 = true;
                    } else if (jVar6.f20740a) {
                        jVar6.f20742c = i11;
                        jVar6.f20745f = true;
                        jVar6.rightMargin = (-i11) / 2;
                        z21 = true;
                    } else {
                        if (i42 != 0) {
                            jVar6.leftMargin = i11 / 2;
                        }
                        if (i42 != childCount2 - 1) {
                            jVar6.rightMargin = i11 / 2;
                        }
                    }
                }
            }
            z17 = z21;
        }
        if (z17) {
            for (int i43 = 0; i43 < childCount2; i43++) {
                View childAt4 = getChildAt(i43);
                C2459j jVar7 = (C2459j) childAt4.getLayoutParams();
                if (jVar7.f20745f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((jVar7.f20741b * i32) + jVar7.f20742c, 1073741824), childMeasureSpec);
                }
            }
        }
        if (mode != 1073741824) {
            i10 = i9;
        } else {
            i10 = i30;
        }
        setMeasuredDimension(i17, i10);
    }

    public void setExpandedActionViewsExclusive(boolean z3) {
        this.f7398J.f20722G = z3;
    }

    public void setOnMenuItemClickListener(C2461k kVar) {
        this.f7404P = kVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        C2455h hVar = this.f7398J;
        C2453g gVar = hVar.f20735y;
        if (gVar != null) {
            gVar.setImageDrawable(drawable);
            return;
        }
        hVar.f20717A = true;
        hVar.f20736z = drawable;
    }

    public void setOverflowReserved(boolean z3) {
    }

    public void setPopupTheme(int i6) {
        if (this.I != i6) {
            this.I = i6;
            if (i6 == 0) {
                this.f7397H = getContext();
            } else {
                this.f7397H = new ContextThemeWrapper(getContext(), i6);
            }
        }
    }

    public void setPresenter(C2455h hVar) {
        this.f7398J = hVar;
        hVar.f20734x = this;
        this.f7396G = hVar.f20730t;
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LinearLayout.LayoutParams(getContext(), attributeSet);
    }
}
