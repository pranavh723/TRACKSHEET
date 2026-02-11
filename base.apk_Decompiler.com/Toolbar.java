package androidx.appcompat.widget;

import N.C0208f;
import N.C0212j;
import N.C0213k;
import N.H;
import P4.f;
import Q3.A;
import S.c;
import W1.l;
import Y0.V;
import a.C0491a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.fragment.app.Z;
import com.stoopidideas.attendex.R;
import i.a;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import l.d;
import m.i;
import m.j;
import n.C2410A;
import n.C2425J;
import n.C2449e;
import n.C2455h;
import n.C2468n0;
import n.C2469o;
import n.C2471p;
import n.G0;
import n.I0;
import n.J0;
import n.K0;
import n.L0;
import n.M0;
import n.T0;
import o2.C2502a;

public class Toolbar extends ViewGroup implements C0208f {

    /* renamed from: A  reason: collision with root package name */
    public Context f7501A;

    /* renamed from: B  reason: collision with root package name */
    public int f7502B;

    /* renamed from: C  reason: collision with root package name */
    public int f7503C;

    /* renamed from: D  reason: collision with root package name */
    public int f7504D;
    public final int E;

    /* renamed from: F  reason: collision with root package name */
    public final int f7505F;

    /* renamed from: G  reason: collision with root package name */
    public int f7506G;

    /* renamed from: H  reason: collision with root package name */
    public int f7507H;
    public int I;

    /* renamed from: J  reason: collision with root package name */
    public int f7508J;

    /* renamed from: K  reason: collision with root package name */
    public C2468n0 f7509K;

    /* renamed from: L  reason: collision with root package name */
    public int f7510L;

    /* renamed from: M  reason: collision with root package name */
    public int f7511M;

    /* renamed from: N  reason: collision with root package name */
    public final int f7512N = 8388627;

    /* renamed from: O  reason: collision with root package name */
    public CharSequence f7513O;

    /* renamed from: P  reason: collision with root package name */
    public CharSequence f7514P;

    /* renamed from: Q  reason: collision with root package name */
    public ColorStateList f7515Q;

    /* renamed from: R  reason: collision with root package name */
    public ColorStateList f7516R;

    /* renamed from: S  reason: collision with root package name */
    public boolean f7517S;

    /* renamed from: T  reason: collision with root package name */
    public boolean f7518T;
    public final ArrayList U = new ArrayList();

    /* renamed from: V  reason: collision with root package name */
    public final ArrayList f7519V = new ArrayList();

    /* renamed from: W  reason: collision with root package name */
    public final int[] f7520W = new int[2];

    /* renamed from: a0  reason: collision with root package name */
    public final C0212j f7521a0 = new C0212j(new G0(this, 1));

    /* renamed from: b0  reason: collision with root package name */
    public ArrayList f7522b0 = new ArrayList();

    /* renamed from: c0  reason: collision with root package name */
    public final l f7523c0 = new l(13, (Object) this);

    /* renamed from: d0  reason: collision with root package name */
    public M0 f7524d0;

    /* renamed from: e0  reason: collision with root package name */
    public I0 f7525e0;

    /* renamed from: f0  reason: collision with root package name */
    public boolean f7526f0;

    /* renamed from: g0  reason: collision with root package name */
    public OnBackInvokedCallback f7527g0;

    /* renamed from: h0  reason: collision with root package name */
    public OnBackInvokedDispatcher f7528h0;

    /* renamed from: i0  reason: collision with root package name */
    public boolean f7529i0;

    /* renamed from: j0  reason: collision with root package name */
    public final f f7530j0 = new f(11, (Object) this);

    /* renamed from: r  reason: collision with root package name */
    public ActionMenuView f7531r;

    /* renamed from: s  reason: collision with root package name */
    public C2410A f7532s;

    /* renamed from: t  reason: collision with root package name */
    public C2410A f7533t;

    /* renamed from: u  reason: collision with root package name */
    public C2469o f7534u;

    /* renamed from: v  reason: collision with root package name */
    public C2471p f7535v;

    /* renamed from: w  reason: collision with root package name */
    public final Drawable f7536w;

    /* renamed from: x  reason: collision with root package name */
    public final CharSequence f7537x;

    /* renamed from: y  reason: collision with root package name */
    public C2469o f7538y;

    /* renamed from: z  reason: collision with root package name */
    public View f7539z;

    public Toolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.toolbarStyle);
        Context context2 = getContext();
        int[] iArr = a.f19797t;
        V x6 = V.x(context2, attributeSet, iArr, R.attr.toolbarStyle);
        H.d(this, context, iArr, attributeSet, (TypedArray) x6.f6798t, R.attr.toolbarStyle);
        TypedArray typedArray = (TypedArray) x6.f6798t;
        this.f7503C = typedArray.getResourceId(28, 0);
        this.f7504D = typedArray.getResourceId(19, 0);
        this.f7512N = typedArray.getInteger(0, 8388627);
        this.E = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.f7508J = dimensionPixelOffset;
        this.I = dimensionPixelOffset;
        this.f7507H = dimensionPixelOffset;
        this.f7506G = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.f7506G = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.f7507H = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.I = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.f7508J = dimensionPixelOffset5;
        }
        this.f7505F = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        C2468n0 n0Var = this.f7509K;
        n0Var.f20772h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            n0Var.f20769e = dimensionPixelSize;
            n0Var.f20765a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            n0Var.f20770f = dimensionPixelSize2;
            n0Var.f20766b = dimensionPixelSize2;
        }
        if (!(dimensionPixelOffset6 == Integer.MIN_VALUE && dimensionPixelOffset7 == Integer.MIN_VALUE)) {
            n0Var.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.f7510L = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.f7511M = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f7536w = x6.p(4);
        this.f7537x = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.f7501A = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable p6 = x6.p(16);
        if (p6 != null) {
            setNavigationIcon(p6);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable p7 = x6.p(11);
        if (p7 != null) {
            setLogo(p7);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(x6.o(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(x6.o(20));
        }
        if (typedArray.hasValue(14)) {
            getMenuInflater().inflate(typedArray.getResourceId(14, 0), getMenu());
        }
        x6.z();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [n.J0, android.view.ViewGroup$MarginLayoutParams] */
    public static J0 g() {
        ? marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.f20601b = 0;
        marginLayoutParams.f20600a = 8388627;
        return marginLayoutParams;
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i6 = 0; i6 < menu.size(); i6++) {
            arrayList.add(menu.getItem(i6));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new d(getContext());
    }

    public static J0 h(ViewGroup.LayoutParams layoutParams) {
        boolean z3 = layoutParams instanceof J0;
        if (z3) {
            J0 j02 = (J0) layoutParams;
            J0 j03 = new J0(j02);
            j03.f20601b = 0;
            j03.f20601b = j02.f20601b;
            return j03;
        } else if (z3) {
            J0 j04 = new J0((J0) layoutParams);
            j04.f20601b = 0;
            return j04;
        } else if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            J0 j05 = new J0((ViewGroup.LayoutParams) marginLayoutParams);
            j05.f20601b = 0;
            j05.leftMargin = marginLayoutParams.leftMargin;
            j05.topMargin = marginLayoutParams.topMargin;
            j05.rightMargin = marginLayoutParams.rightMargin;
            j05.bottomMargin = marginLayoutParams.bottomMargin;
            return j05;
        } else {
            J0 j06 = new J0(layoutParams);
            j06.f20601b = 0;
            return j06;
        }
    }

    public static int j(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(int i6, ArrayList arrayList) {
        boolean z3;
        Field field = H.f3262a;
        if (getLayoutDirection() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i6, getLayoutDirection());
        arrayList.clear();
        if (z3) {
            for (int i7 = childCount - 1; i7 >= 0; i7--) {
                View childAt = getChildAt(i7);
                J0 j02 = (J0) childAt.getLayoutParams();
                if (j02.f20601b == 0 && r(childAt)) {
                    int i8 = j02.f20600a;
                    Field field2 = H.f3262a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i8, layoutDirection) & 7;
                    if (!(absoluteGravity2 == 1 || absoluteGravity2 == 3 || absoluteGravity2 == 5)) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt2 = getChildAt(i9);
            J0 j03 = (J0) childAt2.getLayoutParams();
            if (j03.f20601b == 0 && r(childAt2)) {
                int i10 = j03.f20600a;
                Field field3 = H.f3262a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i10, layoutDirection2) & 7;
                if (!(absoluteGravity3 == 1 || absoluteGravity3 == 3 || absoluteGravity3 == 5)) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void addMenuProvider(C0213k kVar) {
        C0212j jVar = this.f7521a0;
        jVar.f3319b.add(kVar);
        jVar.f3318a.run();
    }

    public final void b(View view, boolean z3) {
        J0 j02;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            j02 = g();
        } else if (!checkLayoutParams(layoutParams)) {
            j02 = h(layoutParams);
        } else {
            j02 = (J0) layoutParams;
        }
        j02.f20601b = 1;
        if (!z3 || this.f7539z == null) {
            addView(view, j02);
            return;
        }
        view.setLayoutParams(j02);
        this.f7519V.add(view);
    }

    public final void c() {
        if (this.f7538y == null) {
            C2469o oVar = new C2469o(getContext());
            this.f7538y = oVar;
            oVar.setImageDrawable(this.f7536w);
            this.f7538y.setContentDescription(this.f7537x);
            J0 g6 = g();
            g6.f20600a = (this.E & 112) | 8388611;
            g6.f20601b = 2;
            this.f7538y.setLayoutParams(g6);
            this.f7538y.setOnClickListener(new O1.f(1, this));
        }
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!super.checkLayoutParams(layoutParams) || !(layoutParams instanceof J0)) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [n.n0, java.lang.Object] */
    public final void d() {
        if (this.f7509K == null) {
            ? obj = new Object();
            obj.f20765a = 0;
            obj.f20766b = 0;
            obj.f20767c = Integer.MIN_VALUE;
            obj.f20768d = Integer.MIN_VALUE;
            obj.f20769e = 0;
            obj.f20770f = 0;
            obj.f20771g = false;
            obj.f20772h = false;
            this.f7509K = obj;
        }
    }

    public final void e() {
        if (this.f7531r == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), (AttributeSet) null);
            this.f7531r = actionMenuView;
            actionMenuView.setPopupTheme(this.f7502B);
            this.f7531r.setOnMenuItemClickListener(this.f7523c0);
            ActionMenuView actionMenuView2 = this.f7531r;
            A a6 = new A(17, (Object) this);
            actionMenuView2.getClass();
            actionMenuView2.f7399K = a6;
            J0 g6 = g();
            g6.f20600a = (this.E & 112) | 8388613;
            this.f7531r.setLayoutParams(g6);
            b(this.f7531r, false);
        }
        ActionMenuView actionMenuView3 = this.f7531r;
        if (actionMenuView3.f7396G == null) {
            i iVar = (i) actionMenuView3.getMenu();
            if (this.f7525e0 == null) {
                this.f7525e0 = new I0(this);
            }
            this.f7531r.setExpandedActionViewsExclusive(true);
            iVar.b(this.f7525e0, this.f7501A);
            s();
        }
    }

    public final void f() {
        if (this.f7534u == null) {
            this.f7534u = new C2469o(getContext());
            J0 g6 = g();
            g6.f20600a = (this.E & 112) | 8388611;
            this.f7534u.setLayoutParams(g6);
        }
    }

    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return g();
    }

    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return h(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        C2469o oVar = this.f7538y;
        if (oVar != null) {
            return oVar.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        C2469o oVar = this.f7538y;
        if (oVar != null) {
            return oVar.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        C2468n0 n0Var = this.f7509K;
        if (n0Var == null) {
            return 0;
        }
        if (n0Var.f20771g) {
            return n0Var.f20765a;
        }
        return n0Var.f20766b;
    }

    public int getContentInsetEndWithActions() {
        int i6 = this.f7511M;
        if (i6 != Integer.MIN_VALUE) {
            return i6;
        }
        return getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        C2468n0 n0Var = this.f7509K;
        if (n0Var != null) {
            return n0Var.f20765a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        C2468n0 n0Var = this.f7509K;
        if (n0Var != null) {
            return n0Var.f20766b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        C2468n0 n0Var = this.f7509K;
        if (n0Var == null) {
            return 0;
        }
        if (n0Var.f20771g) {
            return n0Var.f20766b;
        }
        return n0Var.f20765a;
    }

    public int getContentInsetStartWithNavigation() {
        int i6 = this.f7510L;
        if (i6 != Integer.MIN_VALUE) {
            return i6;
        }
        return getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        i iVar;
        ActionMenuView actionMenuView = this.f7531r;
        if (actionMenuView == null || (iVar = actionMenuView.f7396G) == null || !iVar.hasVisibleItems()) {
            return getContentInsetEnd();
        }
        return Math.max(getContentInsetEnd(), Math.max(this.f7511M, 0));
    }

    public int getCurrentContentInsetLeft() {
        Field field = H.f3262a;
        if (getLayoutDirection() == 1) {
            return getCurrentContentInsetEnd();
        }
        return getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        Field field = H.f3262a;
        if (getLayoutDirection() == 1) {
            return getCurrentContentInsetStart();
        }
        return getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        if (getNavigationIcon() != null) {
            return Math.max(getContentInsetStart(), Math.max(this.f7510L, 0));
        }
        return getContentInsetStart();
    }

    public Drawable getLogo() {
        C2471p pVar = this.f7535v;
        if (pVar != null) {
            return pVar.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        C2471p pVar = this.f7535v;
        if (pVar != null) {
            return pVar.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.f7531r.getMenu();
    }

    public View getNavButtonView() {
        return this.f7534u;
    }

    public CharSequence getNavigationContentDescription() {
        C2469o oVar = this.f7534u;
        if (oVar != null) {
            return oVar.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        C2469o oVar = this.f7534u;
        if (oVar != null) {
            return oVar.getDrawable();
        }
        return null;
    }

    public C2455h getOuterActionMenuPresenter() {
        return null;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.f7531r.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f7501A;
    }

    public int getPopupTheme() {
        return this.f7502B;
    }

    public CharSequence getSubtitle() {
        return this.f7514P;
    }

    public final TextView getSubtitleTextView() {
        return this.f7533t;
    }

    public CharSequence getTitle() {
        return this.f7513O;
    }

    public int getTitleMarginBottom() {
        return this.f7508J;
    }

    public int getTitleMarginEnd() {
        return this.f7507H;
    }

    public int getTitleMarginStart() {
        return this.f7506G;
    }

    public int getTitleMarginTop() {
        return this.I;
    }

    public final TextView getTitleTextView() {
        return this.f7532s;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [n.M0, java.lang.Object] */
    public C2425J getWrapper() {
        boolean z3;
        Drawable drawable;
        if (this.f7524d0 == null) {
            ? obj = new Object();
            obj.f20623l = 0;
            obj.f20613a = this;
            obj.f20620h = getTitle();
            obj.f20621i = getSubtitle();
            if (obj.f20620h != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            obj.f20619g = z3;
            obj.f20618f = getNavigationIcon();
            String str = null;
            V x6 = V.x(getContext(), (AttributeSet) null, a.f19779a, R.attr.actionBarStyle);
            obj.f20624m = x6.p(15);
            TypedArray typedArray = (TypedArray) x6.f6798t;
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                obj.f20619g = true;
                obj.f20620h = text;
                if ((obj.f20614b & 8) != 0) {
                    Toolbar toolbar = obj.f20613a;
                    toolbar.setTitle(text);
                    if (obj.f20619g) {
                        H.f(toolbar.getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                obj.f20621i = text2;
                if ((obj.f20614b & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable p6 = x6.p(20);
            if (p6 != null) {
                obj.f20617e = p6;
                obj.c();
            }
            Drawable p7 = x6.p(17);
            if (p7 != null) {
                obj.f20616d = p7;
                obj.c();
            }
            if (obj.f20618f == null && (drawable = obj.f20624m) != null) {
                obj.f20618f = drawable;
                int i6 = obj.f20614b & 4;
                Toolbar toolbar2 = obj.f20613a;
                if (i6 != 0) {
                    toolbar2.setNavigationIcon(drawable);
                } else {
                    toolbar2.setNavigationIcon((Drawable) null);
                }
            }
            obj.a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View inflate = LayoutInflater.from(getContext()).inflate(resourceId, this, false);
                View view = obj.f20615c;
                if (!(view == null || (obj.f20614b & 16) == 0)) {
                    removeView(view);
                }
                obj.f20615c = inflate;
                if (!(inflate == null || (obj.f20614b & 16) == 0)) {
                    addView(inflate);
                }
                obj.a(obj.f20614b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int max = Math.max(dimensionPixelOffset, 0);
                int max2 = Math.max(dimensionPixelOffset2, 0);
                d();
                this.f7509K.a(max, max2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.f7503C = resourceId2;
                C2410A a6 = this.f7532s;
                if (a6 != null) {
                    a6.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.f7504D = resourceId3;
                C2410A a7 = this.f7533t;
                if (a7 != null) {
                    a7.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            x6.z();
            if (R.string.abc_action_bar_up_description != obj.f20623l) {
                obj.f20623l = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i7 = obj.f20623l;
                    if (i7 != 0) {
                        str = getContext().getString(i7);
                    }
                    obj.j = str;
                    obj.b();
                }
            }
            obj.j = getNavigationContentDescription();
            setNavigationOnClickListener(new O1.f(obj));
            this.f7524d0 = obj;
        }
        return this.f7524d0;
    }

    public final int i(View view, int i6) {
        int i7;
        J0 j02 = (J0) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        if (i6 > 0) {
            i7 = (measuredHeight - i6) / 2;
        } else {
            i7 = 0;
        }
        int i8 = j02.f20600a & 112;
        if (!(i8 == 16 || i8 == 48 || i8 == 80)) {
            i8 = this.f7512N & 112;
        }
        if (i8 == 48) {
            return getPaddingTop() - i7;
        }
        if (i8 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - j02.bottomMargin) - i7;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i9 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i10 = j02.topMargin;
        if (i9 < i10) {
            i9 = i10;
        } else {
            int i11 = (((height - paddingBottom) - measuredHeight) - i9) - paddingTop;
            int i12 = j02.bottomMargin;
            if (i11 < i12) {
                i9 = Math.max(0, i9 - (i12 - i11));
            }
        }
        return paddingTop + i9;
    }

    public final void l() {
        Iterator it = this.f7522b0.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        MenuInflater menuInflater = getMenuInflater();
        Iterator it2 = this.f7521a0.f3319b.iterator();
        while (it2.hasNext()) {
            ((Z) ((C0213k) it2.next())).f7859a.k(menu, menuInflater);
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f7522b0 = currentMenuItems2;
    }

    public final boolean m(View view) {
        if (view.getParent() == this || this.f7519V.contains(view)) {
            return true;
        }
        return false;
    }

    public final int n(View view, int i6, int i7, int[] iArr) {
        J0 j02 = (J0) view.getLayoutParams();
        int i8 = j02.leftMargin - iArr[0];
        int max = Math.max(0, i8) + i6;
        iArr[0] = Math.max(0, -i8);
        int i9 = i(view, i7);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, i9, max + measuredWidth, view.getMeasuredHeight() + i9);
        return measuredWidth + j02.rightMargin + max;
    }

    public final int o(View view, int i6, int i7, int[] iArr) {
        J0 j02 = (J0) view.getLayoutParams();
        int i8 = j02.rightMargin - iArr[1];
        int max = i6 - Math.max(0, i8);
        iArr[1] = Math.max(0, -i8);
        int i9 = i(view, i7);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, i9, max, view.getMeasuredHeight() + i9);
        return max - (measuredWidth + j02.leftMargin);
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        s();
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f7530j0);
        s();
    }

    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f7518T = false;
        }
        if (!this.f7518T) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f7518T = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f7518T = false;
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:102:0x0295 A[LOOP:0: B:101:0x0293->B:102:0x0295, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x02ad A[LOOP:1: B:104:0x02ab->B:105:0x02ad, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x02cd A[LOOP:2: B:107:0x02cb->B:108:0x02cd, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x0313  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x0321 A[LOOP:3: B:115:0x031f->B:116:0x0321, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00cd  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00ea  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0101  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0106  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x011f  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x012c  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x012f  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0133  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0136  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0169  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x01a2  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x01af  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x021c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        /*
            r19 = this;
            r0 = r19
            r1 = 1
            java.lang.reflect.Field r2 = N.H.f3262a
            int r2 = r0.getLayoutDirection()
            r3 = 0
            if (r2 != r1) goto L_0x000e
            r2 = r1
            goto L_0x000f
        L_0x000e:
            r2 = r3
        L_0x000f:
            int r4 = r0.getWidth()
            int r5 = r0.getHeight()
            int r6 = r0.getPaddingLeft()
            int r7 = r0.getPaddingRight()
            int r8 = r0.getPaddingTop()
            int r9 = r0.getPaddingBottom()
            int r10 = r4 - r7
            int[] r11 = r0.f7520W
            r11[r1] = r3
            r11[r3] = r3
            int r12 = r0.getMinimumHeight()
            if (r12 < 0) goto L_0x003c
            int r13 = r24 - r22
            int r12 = java.lang.Math.min(r12, r13)
            goto L_0x003d
        L_0x003c:
            r12 = r3
        L_0x003d:
            n.o r13 = r0.f7534u
            boolean r13 = r0.r(r13)
            if (r13 == 0) goto L_0x0058
            if (r2 == 0) goto L_0x0050
            n.o r13 = r0.f7534u
            int r13 = r0.o(r13, r10, r12, r11)
            r14 = r13
            r13 = r6
            goto L_0x005a
        L_0x0050:
            n.o r13 = r0.f7534u
            int r13 = r0.n(r13, r6, r12, r11)
        L_0x0056:
            r14 = r10
            goto L_0x005a
        L_0x0058:
            r13 = r6
            goto L_0x0056
        L_0x005a:
            n.o r15 = r0.f7538y
            boolean r15 = r0.r(r15)
            if (r15 == 0) goto L_0x0071
            if (r2 == 0) goto L_0x006b
            n.o r15 = r0.f7538y
            int r14 = r0.o(r15, r14, r12, r11)
            goto L_0x0071
        L_0x006b:
            n.o r15 = r0.f7538y
            int r13 = r0.n(r15, r13, r12, r11)
        L_0x0071:
            androidx.appcompat.widget.ActionMenuView r15 = r0.f7531r
            boolean r15 = r0.r(r15)
            if (r15 == 0) goto L_0x0088
            if (r2 == 0) goto L_0x0082
            androidx.appcompat.widget.ActionMenuView r15 = r0.f7531r
            int r13 = r0.n(r15, r13, r12, r11)
            goto L_0x0088
        L_0x0082:
            androidx.appcompat.widget.ActionMenuView r15 = r0.f7531r
            int r14 = r0.o(r15, r14, r12, r11)
        L_0x0088:
            int r15 = r0.getCurrentContentInsetLeft()
            int r16 = r0.getCurrentContentInsetRight()
            r20 = r1
            int r1 = r15 - r13
            int r1 = java.lang.Math.max(r3, r1)
            r11[r3] = r1
            int r1 = r10 - r14
            int r1 = r16 - r1
            int r1 = java.lang.Math.max(r3, r1)
            r11[r20] = r1
            int r1 = java.lang.Math.max(r13, r15)
            int r10 = r10 - r16
            int r10 = java.lang.Math.min(r14, r10)
            android.view.View r13 = r0.f7539z
            boolean r13 = r0.r(r13)
            if (r13 == 0) goto L_0x00c5
            if (r2 == 0) goto L_0x00bf
            android.view.View r13 = r0.f7539z
            int r10 = r0.o(r13, r10, r12, r11)
            goto L_0x00c5
        L_0x00bf:
            android.view.View r13 = r0.f7539z
            int r1 = r0.n(r13, r1, r12, r11)
        L_0x00c5:
            n.p r13 = r0.f7535v
            boolean r13 = r0.r(r13)
            if (r13 == 0) goto L_0x00dc
            if (r2 == 0) goto L_0x00d6
            n.p r13 = r0.f7535v
            int r10 = r0.o(r13, r10, r12, r11)
            goto L_0x00dc
        L_0x00d6:
            n.p r13 = r0.f7535v
            int r1 = r0.n(r13, r1, r12, r11)
        L_0x00dc:
            n.A r13 = r0.f7532s
            boolean r13 = r0.r(r13)
            n.A r14 = r0.f7533t
            boolean r14 = r0.r(r14)
            if (r13 == 0) goto L_0x0101
            n.A r15 = r0.f7532s
            android.view.ViewGroup$LayoutParams r15 = r15.getLayoutParams()
            n.J0 r15 = (n.J0) r15
            int r3 = r15.topMargin
            r22 = r1
            n.A r1 = r0.f7532s
            int r1 = r1.getMeasuredHeight()
            int r1 = r1 + r3
            int r3 = r15.bottomMargin
            int r1 = r1 + r3
            goto L_0x0104
        L_0x0101:
            r22 = r1
            r1 = 0
        L_0x0104:
            if (r14 == 0) goto L_0x011f
            n.A r3 = r0.f7533t
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            n.J0 r3 = (n.J0) r3
            int r15 = r3.topMargin
            r23 = r1
            n.A r1 = r0.f7533t
            int r1 = r1.getMeasuredHeight()
            int r1 = r1 + r15
            int r3 = r3.bottomMargin
            int r1 = r1 + r3
            int r1 = r1 + r23
            goto L_0x0121
        L_0x011f:
            r23 = r1
        L_0x0121:
            if (r13 != 0) goto L_0x012a
            if (r14 == 0) goto L_0x0126
            goto L_0x012a
        L_0x0126:
            r1 = r22
            goto L_0x0287
        L_0x012a:
            if (r13 == 0) goto L_0x012f
            n.A r3 = r0.f7532s
            goto L_0x0131
        L_0x012f:
            n.A r3 = r0.f7533t
        L_0x0131:
            if (r14 == 0) goto L_0x0136
            n.A r15 = r0.f7533t
            goto L_0x0138
        L_0x0136:
            n.A r15 = r0.f7532s
        L_0x0138:
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            n.J0 r3 = (n.J0) r3
            android.view.ViewGroup$LayoutParams r15 = r15.getLayoutParams()
            n.J0 r15 = (n.J0) r15
            r23 = r1
            if (r13 == 0) goto L_0x0150
            n.A r1 = r0.f7532s
            int r1 = r1.getMeasuredWidth()
            if (r1 > 0) goto L_0x015a
        L_0x0150:
            if (r14 == 0) goto L_0x015d
            n.A r1 = r0.f7533t
            int r1 = r1.getMeasuredWidth()
            if (r1 <= 0) goto L_0x015d
        L_0x015a:
            r24 = r20
            goto L_0x015f
        L_0x015d:
            r24 = 0
        L_0x015f:
            int r1 = r0.f7512N
            r1 = r1 & 112(0x70, float:1.57E-43)
            r16 = r2
            r2 = 48
            if (r1 == r2) goto L_0x01a2
            r2 = 80
            if (r1 == r2) goto L_0x0198
            int r1 = r5 - r8
            int r1 = r1 - r9
            int r1 = r1 - r23
            int r1 = r1 / 2
            int r2 = r3.topMargin
            r17 = r2
            int r2 = r0.I
            int r2 = r17 + r2
            if (r1 >= r2) goto L_0x0180
            r1 = r2
            goto L_0x0196
        L_0x0180:
            int r5 = r5 - r9
            int r5 = r5 - r23
            int r5 = r5 - r1
            int r5 = r5 - r8
            int r2 = r3.bottomMargin
            int r3 = r0.f7508J
            int r2 = r2 + r3
            if (r5 >= r2) goto L_0x0196
            int r2 = r15.bottomMargin
            int r2 = r2 + r3
            int r2 = r2 - r5
            int r1 = r1 - r2
            r2 = 0
            int r1 = java.lang.Math.max(r2, r1)
        L_0x0196:
            int r8 = r8 + r1
            goto L_0x01ad
        L_0x0198:
            int r5 = r5 - r9
            int r1 = r15.bottomMargin
            int r5 = r5 - r1
            int r1 = r0.f7508J
            int r5 = r5 - r1
            int r8 = r5 - r23
            goto L_0x01ad
        L_0x01a2:
            int r1 = r0.getPaddingTop()
            int r2 = r3.topMargin
            int r1 = r1 + r2
            int r2 = r0.I
            int r8 = r1 + r2
        L_0x01ad:
            if (r16 == 0) goto L_0x021c
            if (r24 == 0) goto L_0x01b4
            int r1 = r0.f7506G
            goto L_0x01b5
        L_0x01b4:
            r1 = 0
        L_0x01b5:
            r2 = r11[r20]
            int r1 = r1 - r2
            r2 = 0
            int r3 = java.lang.Math.max(r2, r1)
            int r10 = r10 - r3
            int r1 = -r1
            int r1 = java.lang.Math.max(r2, r1)
            r11[r20] = r1
            if (r13 == 0) goto L_0x01eb
            n.A r1 = r0.f7532s
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            n.J0 r1 = (n.J0) r1
            n.A r2 = r0.f7532s
            int r2 = r2.getMeasuredWidth()
            int r2 = r10 - r2
            n.A r3 = r0.f7532s
            int r3 = r3.getMeasuredHeight()
            int r3 = r3 + r8
            n.A r5 = r0.f7532s
            r5.layout(r2, r8, r10, r3)
            int r5 = r0.f7507H
            int r2 = r2 - r5
            int r1 = r1.bottomMargin
            int r8 = r3 + r1
            goto L_0x01ec
        L_0x01eb:
            r2 = r10
        L_0x01ec:
            if (r14 == 0) goto L_0x0212
            n.A r1 = r0.f7533t
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            n.J0 r1 = (n.J0) r1
            int r1 = r1.topMargin
            int r8 = r8 + r1
            n.A r1 = r0.f7533t
            int r1 = r1.getMeasuredWidth()
            int r1 = r10 - r1
            n.A r3 = r0.f7533t
            int r3 = r3.getMeasuredHeight()
            int r3 = r3 + r8
            n.A r5 = r0.f7533t
            r5.layout(r1, r8, r10, r3)
            int r1 = r0.f7507H
            int r1 = r10 - r1
            goto L_0x0213
        L_0x0212:
            r1 = r10
        L_0x0213:
            if (r24 == 0) goto L_0x0126
            int r1 = java.lang.Math.min(r2, r1)
            r10 = r1
            goto L_0x0126
        L_0x021c:
            if (r24 == 0) goto L_0x0222
            int r1 = r0.f7506G
        L_0x0220:
            r2 = 0
            goto L_0x0224
        L_0x0222:
            r1 = 0
            goto L_0x0220
        L_0x0224:
            r3 = r11[r2]
            int r1 = r1 - r3
            int r3 = java.lang.Math.max(r2, r1)
            int r3 = r3 + r22
            int r1 = -r1
            int r1 = java.lang.Math.max(r2, r1)
            r11[r2] = r1
            if (r13 == 0) goto L_0x0259
            n.A r1 = r0.f7532s
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            n.J0 r1 = (n.J0) r1
            n.A r2 = r0.f7532s
            int r2 = r2.getMeasuredWidth()
            int r2 = r2 + r3
            n.A r5 = r0.f7532s
            int r5 = r5.getMeasuredHeight()
            int r5 = r5 + r8
            n.A r9 = r0.f7532s
            r9.layout(r3, r8, r2, r5)
            int r8 = r0.f7507H
            int r2 = r2 + r8
            int r1 = r1.bottomMargin
            int r8 = r5 + r1
            goto L_0x025a
        L_0x0259:
            r2 = r3
        L_0x025a:
            if (r14 == 0) goto L_0x027e
            n.A r1 = r0.f7533t
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            n.J0 r1 = (n.J0) r1
            int r1 = r1.topMargin
            int r8 = r8 + r1
            n.A r1 = r0.f7533t
            int r1 = r1.getMeasuredWidth()
            int r1 = r1 + r3
            n.A r5 = r0.f7533t
            int r5 = r5.getMeasuredHeight()
            int r5 = r5 + r8
            n.A r9 = r0.f7533t
            r9.layout(r3, r8, r1, r5)
            int r5 = r0.f7507H
            int r1 = r1 + r5
            goto L_0x027f
        L_0x027e:
            r1 = r3
        L_0x027f:
            if (r24 == 0) goto L_0x0286
            int r1 = java.lang.Math.max(r2, r1)
            goto L_0x0287
        L_0x0286:
            r1 = r3
        L_0x0287:
            java.util.ArrayList r2 = r0.U
            r3 = 3
            r0.a(r3, r2)
            int r3 = r2.size()
            r5 = r1
            r1 = 0
        L_0x0293:
            if (r1 >= r3) goto L_0x02a2
            java.lang.Object r8 = r2.get(r1)
            android.view.View r8 = (android.view.View) r8
            int r5 = r0.n(r8, r5, r12, r11)
            int r1 = r1 + 1
            goto L_0x0293
        L_0x02a2:
            r1 = 5
            r0.a(r1, r2)
            int r1 = r2.size()
            r3 = 0
        L_0x02ab:
            if (r3 >= r1) goto L_0x02ba
            java.lang.Object r8 = r2.get(r3)
            android.view.View r8 = (android.view.View) r8
            int r10 = r0.o(r8, r10, r12, r11)
            int r3 = r3 + 1
            goto L_0x02ab
        L_0x02ba:
            r3 = r20
            r0.a(r3, r2)
            r1 = 0
            r8 = r11[r1]
            r1 = r11[r3]
            int r3 = r2.size()
            r13 = r8
            r8 = 0
            r9 = 0
        L_0x02cb:
            if (r8 >= r3) goto L_0x0306
            java.lang.Object r14 = r2.get(r8)
            android.view.View r14 = (android.view.View) r14
            android.view.ViewGroup$LayoutParams r15 = r14.getLayoutParams()
            n.J0 r15 = (n.J0) r15
            r22 = r1
            int r1 = r15.leftMargin
            int r1 = r1 - r13
            int r13 = r15.rightMargin
            int r13 = r13 - r22
            r15 = 0
            int r16 = java.lang.Math.max(r15, r1)
            int r17 = java.lang.Math.max(r15, r13)
            int r1 = -r1
            int r1 = java.lang.Math.max(r15, r1)
            int r13 = -r13
            int r13 = java.lang.Math.max(r15, r13)
            int r14 = r14.getMeasuredWidth()
            int r14 = r14 + r16
            int r14 = r14 + r17
            int r9 = r9 + r14
            r14 = 1
            int r8 = r8 + r14
            r18 = r13
            r13 = r1
            r1 = r18
            goto L_0x02cb
        L_0x0306:
            r15 = 0
            int r4 = r4 - r6
            int r4 = r4 - r7
            int r4 = r4 / 2
            int r4 = r4 + r6
            int r1 = r9 / 2
            int r4 = r4 - r1
            int r9 = r9 + r4
            if (r4 >= r5) goto L_0x0313
            goto L_0x031a
        L_0x0313:
            if (r9 <= r10) goto L_0x0319
            int r9 = r9 - r10
            int r5 = r4 - r9
            goto L_0x031a
        L_0x0319:
            r5 = r4
        L_0x031a:
            int r1 = r2.size()
            r3 = r15
        L_0x031f:
            if (r3 >= r1) goto L_0x032e
            java.lang.Object r4 = r2.get(r3)
            android.view.View r4 = (android.view.View) r4
            int r5 = r0.n(r4, r5, r12, r11)
            r14 = 1
            int r3 = r3 + r14
            goto L_0x031f
        L_0x032e:
            r2.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    public final void onMeasure(int i6, int i7) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean a6 = T0.a(this);
        char c2 = !a6;
        int i16 = 0;
        if (r(this.f7534u)) {
            q(this.f7534u, i6, 0, i7, this.f7505F);
            i10 = j(this.f7534u) + this.f7534u.getMeasuredWidth();
            i9 = Math.max(0, k(this.f7534u) + this.f7534u.getMeasuredHeight());
            i8 = View.combineMeasuredStates(0, this.f7534u.getMeasuredState());
        } else {
            i10 = 0;
            i9 = 0;
            i8 = 0;
        }
        if (r(this.f7538y)) {
            q(this.f7538y, i6, 0, i7, this.f7505F);
            i10 = j(this.f7538y) + this.f7538y.getMeasuredWidth();
            i9 = Math.max(i9, k(this.f7538y) + this.f7538y.getMeasuredHeight());
            i8 = View.combineMeasuredStates(i8, this.f7538y.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = Math.max(currentContentInsetStart, i10);
        int max2 = Math.max(0, currentContentInsetStart - i10);
        char c6 = a6;
        int[] iArr = this.f7520W;
        iArr[c6] = max2;
        if (r(this.f7531r)) {
            q(this.f7531r, i6, max, i7, this.f7505F);
            i11 = j(this.f7531r) + this.f7531r.getMeasuredWidth();
            i9 = Math.max(i9, k(this.f7531r) + this.f7531r.getMeasuredHeight());
            i8 = View.combineMeasuredStates(i8, this.f7531r.getMeasuredState());
        } else {
            i11 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max3 = max + Math.max(currentContentInsetEnd, i11);
        iArr[c2] = Math.max(0, currentContentInsetEnd - i11);
        if (r(this.f7539z)) {
            max3 += p(this.f7539z, i6, max3, i7, 0, iArr);
            i9 = Math.max(i9, k(this.f7539z) + this.f7539z.getMeasuredHeight());
            i8 = View.combineMeasuredStates(i8, this.f7539z.getMeasuredState());
        }
        if (r(this.f7535v)) {
            max3 += p(this.f7535v, i6, max3, i7, 0, iArr);
            i9 = Math.max(i9, k(this.f7535v) + this.f7535v.getMeasuredHeight());
            i8 = View.combineMeasuredStates(i8, this.f7535v.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (((J0) childAt.getLayoutParams()).f20601b != 0 || !r(childAt)) {
                i12 = i12;
            } else {
                i12 += p(childAt, i6, i12, i7, 0, iArr);
                int max4 = Math.max(i9, k(childAt) + childAt.getMeasuredHeight());
                i8 = View.combineMeasuredStates(i8, childAt.getMeasuredState());
                i9 = max4;
            }
        }
        int i18 = i12;
        int i19 = this.I + this.f7508J;
        int i20 = this.f7506G + this.f7507H;
        if (r(this.f7532s)) {
            p(this.f7532s, i6, i18 + i20, i7, i19, iArr);
            int j = j(this.f7532s) + this.f7532s.getMeasuredWidth();
            i14 = k(this.f7532s) + this.f7532s.getMeasuredHeight();
            i13 = View.combineMeasuredStates(i8, this.f7532s.getMeasuredState());
            i15 = j;
        } else {
            i14 = 0;
            i13 = i8;
            i15 = 0;
        }
        if (r(this.f7533t)) {
            i15 = Math.max(i15, p(this.f7533t, i6, i18 + i20, i7, i19 + i14, iArr));
            i14 += k(this.f7533t) + this.f7533t.getMeasuredHeight();
            i13 = View.combineMeasuredStates(i13, this.f7533t.getMeasuredState());
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + Math.max(i9, i14);
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + i18 + i15, getSuggestedMinimumWidth()), i6, -16777216 & i13);
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i7, i13 << 16);
        if (this.f7526f0) {
            int childCount2 = getChildCount();
            int i21 = 0;
            while (true) {
                if (i21 >= childCount2) {
                    break;
                }
                View childAt2 = getChildAt(i21);
                if (r(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                    break;
                }
                i21++;
            }
        }
        i16 = resolveSizeAndState2;
        setMeasuredDimension(resolveSizeAndState, i16);
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        i iVar;
        MenuItem findItem;
        if (!(parcelable instanceof L0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        L0 l02 = (L0) parcelable;
        super.onRestoreInstanceState(l02.f5450r);
        ActionMenuView actionMenuView = this.f7531r;
        if (actionMenuView != null) {
            iVar = actionMenuView.f7396G;
        } else {
            iVar = null;
        }
        int i6 = l02.f20608t;
        if (!(i6 == 0 || this.f7525e0 == null || iVar == null || (findItem = iVar.findItem(i6)) == null)) {
            findItem.expandActionView();
        }
        if (l02.f20609u) {
            f fVar = this.f7530j0;
            removeCallbacks(fVar);
            post(fVar);
        }
    }

    public final void onRtlPropertiesChanged(int i6) {
        super.onRtlPropertiesChanged(i6);
        d();
        C2468n0 n0Var = this.f7509K;
        boolean z3 = true;
        if (i6 != 1) {
            z3 = false;
        }
        if (z3 != n0Var.f20771g) {
            n0Var.f20771g = z3;
            if (!n0Var.f20772h) {
                n0Var.f20765a = n0Var.f20769e;
                n0Var.f20766b = n0Var.f20770f;
            } else if (z3) {
                int i7 = n0Var.f20768d;
                if (i7 == Integer.MIN_VALUE) {
                    i7 = n0Var.f20769e;
                }
                n0Var.f20765a = i7;
                int i8 = n0Var.f20767c;
                if (i8 == Integer.MIN_VALUE) {
                    i8 = n0Var.f20770f;
                }
                n0Var.f20766b = i8;
            } else {
                int i9 = n0Var.f20767c;
                if (i9 == Integer.MIN_VALUE) {
                    i9 = n0Var.f20769e;
                }
                n0Var.f20765a = i9;
                int i10 = n0Var.f20768d;
                if (i10 == Integer.MIN_VALUE) {
                    i10 = n0Var.f20770f;
                }
                n0Var.f20766b = i10;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.os.Parcelable, n.L0, S.c] */
    public final Parcelable onSaveInstanceState() {
        boolean z3;
        C2455h hVar;
        C2449e eVar;
        j jVar;
        ? cVar = new c(super.onSaveInstanceState());
        I0 i02 = this.f7525e0;
        if (!(i02 == null || (jVar = i02.f20598s) == null)) {
            cVar.f20608t = jVar.f20476a;
        }
        ActionMenuView actionMenuView = this.f7531r;
        if (actionMenuView == null || (hVar = actionMenuView.f7398J) == null || (eVar = hVar.I) == null || !eVar.b()) {
            z3 = false;
        } else {
            z3 = true;
        }
        cVar.f20609u = z3;
        return cVar;
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f7517S = false;
        }
        if (!this.f7517S) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f7517S = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f7517S = false;
        return true;
    }

    public final int p(View view, int i6, int i7, int i8, int i9, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i10 = marginLayoutParams.leftMargin - iArr[0];
        int i11 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i11) + Math.max(0, i10);
        iArr[0] = Math.max(0, -i10);
        iArr[1] = Math.max(0, -i11);
        view.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingRight() + getPaddingLeft() + max + i7, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i8, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i9, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    public final void q(View view, int i6, int i7, int i8, int i9) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i6, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i7, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i8, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i9 >= 0) {
            if (mode != 0) {
                i9 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i9);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i9, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean r(View view) {
        if (view == null || view.getParent() != this || view.getVisibility() == 8) {
            return false;
        }
        return true;
    }

    public final void removeMenuProvider(C0213k kVar) {
        this.f7521a0.b(kVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x002a  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0041  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void s() {
        /*
            r4 = this;
            r0 = 0
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            if (r1 < r2) goto L_0x004f
            android.window.OnBackInvokedDispatcher r1 = n.H0.a(r4)
            n.I0 r2 = r4.f7525e0
            if (r2 == 0) goto L_0x0023
            m.j r2 = r2.f20598s
            if (r2 == 0) goto L_0x0023
            if (r1 == 0) goto L_0x0023
            java.lang.reflect.Field r2 = N.H.f3262a
            boolean r2 = r4.isAttachedToWindow()
            if (r2 == 0) goto L_0x0023
            boolean r2 = r4.f7529i0
            if (r2 == 0) goto L_0x0023
            r2 = 1
            goto L_0x0024
        L_0x0023:
            r2 = r0
        L_0x0024:
            if (r2 == 0) goto L_0x0041
            android.window.OnBackInvokedDispatcher r3 = r4.f7528h0
            if (r3 != 0) goto L_0x0041
            android.window.OnBackInvokedCallback r2 = r4.f7527g0
            if (r2 != 0) goto L_0x0039
            n.G0 r2 = new n.G0
            r2.<init>(r4, r0)
            android.window.OnBackInvokedCallback r0 = n.H0.b(r2)
            r4.f7527g0 = r0
        L_0x0039:
            android.window.OnBackInvokedCallback r0 = r4.f7527g0
            n.H0.c(r1, r0)
            r4.f7528h0 = r1
            return
        L_0x0041:
            if (r2 != 0) goto L_0x004f
            android.window.OnBackInvokedDispatcher r0 = r4.f7528h0
            if (r0 == 0) goto L_0x004f
            android.window.OnBackInvokedCallback r1 = r4.f7527g0
            n.H0.d(r0, r1)
            r0 = 0
            r4.f7528h0 = r0
        L_0x004f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.s():void");
    }

    public void setBackInvokedCallbackEnabled(boolean z3) {
        if (this.f7529i0 != z3) {
            this.f7529i0 = z3;
            s();
        }
    }

    public void setCollapseContentDescription(int i6) {
        setCollapseContentDescription(i6 != 0 ? getContext().getText(i6) : null);
    }

    public void setCollapseIcon(int i6) {
        setCollapseIcon(C0491a.o(getContext(), i6));
    }

    public void setCollapsible(boolean z3) {
        this.f7526f0 = z3;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i6) {
        if (i6 < 0) {
            i6 = Integer.MIN_VALUE;
        }
        if (i6 != this.f7511M) {
            this.f7511M = i6;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i6) {
        if (i6 < 0) {
            i6 = Integer.MIN_VALUE;
        }
        if (i6 != this.f7510L) {
            this.f7510L = i6;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i6) {
        setLogo(C0491a.o(getContext(), i6));
    }

    public void setLogoDescription(int i6) {
        setLogoDescription(getContext().getText(i6));
    }

    public void setNavigationContentDescription(int i6) {
        setNavigationContentDescription(i6 != 0 ? getContext().getText(i6) : null);
    }

    public void setNavigationIcon(int i6) {
        setNavigationIcon(C0491a.o(getContext(), i6));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        f();
        this.f7534u.setOnClickListener(onClickListener);
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.f7531r.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i6) {
        if (this.f7502B != i6) {
            this.f7502B = i6;
            if (i6 == 0) {
                this.f7501A = getContext();
            } else {
                this.f7501A = new ContextThemeWrapper(getContext(), i6);
            }
        }
    }

    public void setSubtitle(int i6) {
        setSubtitle(getContext().getText(i6));
    }

    public void setSubtitleTextColor(int i6) {
        setSubtitleTextColor(ColorStateList.valueOf(i6));
    }

    public void setTitle(int i6) {
        setTitle(getContext().getText(i6));
    }

    public void setTitleMarginBottom(int i6) {
        this.f7508J = i6;
        requestLayout();
    }

    public void setTitleMarginEnd(int i6) {
        this.f7507H = i6;
        requestLayout();
    }

    public void setTitleMarginStart(int i6) {
        this.f7506G = i6;
        requestLayout();
    }

    public void setTitleMarginTop(int i6) {
        this.I = i6;
        requestLayout();
    }

    public void setTitleTextColor(int i6) {
        setTitleTextColor(ColorStateList.valueOf(i6));
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [n.J0, android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams] */
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ? marginLayoutParams = new ViewGroup.MarginLayoutParams(context, attributeSet);
        marginLayoutParams.f20600a = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f19780b);
        marginLayoutParams.f20600a = obtainStyledAttributes.getInt(0, 0);
        obtainStyledAttributes.recycle();
        marginLayoutParams.f20601b = 0;
        return marginLayoutParams;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        C2469o oVar = this.f7538y;
        if (oVar != null) {
            oVar.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.f7538y.setImageDrawable(drawable);
            return;
        }
        C2469o oVar = this.f7538y;
        if (oVar != null) {
            oVar.setImageDrawable(this.f7536w);
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f7535v == null) {
                this.f7535v = new C2471p(getContext(), 0);
            }
            if (!m(this.f7535v)) {
                b(this.f7535v, true);
            }
        } else {
            C2471p pVar = this.f7535v;
            if (pVar != null && m(pVar)) {
                removeView(this.f7535v);
                this.f7519V.remove(this.f7535v);
            }
        }
        C2471p pVar2 = this.f7535v;
        if (pVar2 != null) {
            pVar2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f7535v == null) {
            this.f7535v = new C2471p(getContext(), 0);
        }
        C2471p pVar = this.f7535v;
        if (pVar != null) {
            pVar.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            f();
        }
        C2469o oVar = this.f7534u;
        if (oVar != null) {
            oVar.setContentDescription(charSequence);
            C2502a.q(this.f7534u, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            f();
            if (!m(this.f7534u)) {
                b(this.f7534u, true);
            }
        } else {
            C2469o oVar = this.f7534u;
            if (oVar != null && m(oVar)) {
                removeView(this.f7534u);
                this.f7519V.remove(this.f7534u);
            }
        }
        C2469o oVar2 = this.f7534u;
        if (oVar2 != null) {
            oVar2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f7533t == null) {
                Context context = getContext();
                C2410A a6 = new C2410A(context, (AttributeSet) null);
                this.f7533t = a6;
                a6.setSingleLine();
                this.f7533t.setEllipsize(TextUtils.TruncateAt.END);
                int i6 = this.f7504D;
                if (i6 != 0) {
                    this.f7533t.setTextAppearance(context, i6);
                }
                ColorStateList colorStateList = this.f7516R;
                if (colorStateList != null) {
                    this.f7533t.setTextColor(colorStateList);
                }
            }
            if (!m(this.f7533t)) {
                b(this.f7533t, true);
            }
        } else {
            C2410A a7 = this.f7533t;
            if (a7 != null && m(a7)) {
                removeView(this.f7533t);
                this.f7519V.remove(this.f7533t);
            }
        }
        C2410A a8 = this.f7533t;
        if (a8 != null) {
            a8.setText(charSequence);
        }
        this.f7514P = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f7516R = colorStateList;
        C2410A a6 = this.f7533t;
        if (a6 != null) {
            a6.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f7532s == null) {
                Context context = getContext();
                C2410A a6 = new C2410A(context, (AttributeSet) null);
                this.f7532s = a6;
                a6.setSingleLine();
                this.f7532s.setEllipsize(TextUtils.TruncateAt.END);
                int i6 = this.f7503C;
                if (i6 != 0) {
                    this.f7532s.setTextAppearance(context, i6);
                }
                ColorStateList colorStateList = this.f7515Q;
                if (colorStateList != null) {
                    this.f7532s.setTextColor(colorStateList);
                }
            }
            if (!m(this.f7532s)) {
                b(this.f7532s, true);
            }
        } else {
            C2410A a7 = this.f7532s;
            if (a7 != null && m(a7)) {
                removeView(this.f7532s);
                this.f7519V.remove(this.f7532s);
            }
        }
        C2410A a8 = this.f7532s;
        if (a8 != null) {
            a8.setText(charSequence);
        }
        this.f7513O = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f7515Q = colorStateList;
        C2410A a6 = this.f7532s;
        if (a6 != null) {
            a6.setTextColor(colorStateList);
        }
    }

    public void setOnMenuItemClickListener(K0 k0) {
    }
}
