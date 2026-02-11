package androidx.appcompat.widget;

import G.b;
import J0.q;
import N.A;
import N.C0215m;
import N.C0216n;
import N.C0217o;
import N.C0227z;
import N.H;
import N.K;
import N.L;
import N.M;
import N.N;
import N.O;
import N.P;
import N.Y;
import N.b0;
import a.C0491a;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import com.stoopidideas.attendex.R;
import java.lang.reflect.Field;
import n.C2425J;
import n.C2443b;
import n.C2445c;
import n.C2447d;
import n.M0;

public class ActionBarOverlayLayout extends ViewGroup implements C0215m, C0216n {

    /* renamed from: P  reason: collision with root package name */
    public static final int[] f7373P = {R.attr.actionBarSize, 16842841};

    /* renamed from: A  reason: collision with root package name */
    public boolean f7374A;

    /* renamed from: B  reason: collision with root package name */
    public int f7375B;

    /* renamed from: C  reason: collision with root package name */
    public final Rect f7376C = new Rect();

    /* renamed from: D  reason: collision with root package name */
    public final Rect f7377D = new Rect();
    public final Rect E = new Rect();

    /* renamed from: F  reason: collision with root package name */
    public b0 f7378F;

    /* renamed from: G  reason: collision with root package name */
    public b0 f7379G;

    /* renamed from: H  reason: collision with root package name */
    public b0 f7380H;
    public b0 I;

    /* renamed from: J  reason: collision with root package name */
    public OverScroller f7381J;

    /* renamed from: K  reason: collision with root package name */
    public ViewPropertyAnimator f7382K;

    /* renamed from: L  reason: collision with root package name */
    public final q f7383L;

    /* renamed from: M  reason: collision with root package name */
    public final C2443b f7384M;

    /* renamed from: N  reason: collision with root package name */
    public final C2443b f7385N;

    /* renamed from: O  reason: collision with root package name */
    public final C0217o f7386O;

    /* renamed from: r  reason: collision with root package name */
    public int f7387r;

    /* renamed from: s  reason: collision with root package name */
    public ContentFrameLayout f7388s;

    /* renamed from: t  reason: collision with root package name */
    public ActionBarContainer f7389t;

    /* renamed from: u  reason: collision with root package name */
    public C2425J f7390u;

    /* renamed from: v  reason: collision with root package name */
    public Drawable f7391v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f7392w;

    /* renamed from: x  reason: collision with root package name */
    public boolean f7393x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f7394y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f7395z;

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        b0 b0Var = b0.f3296b;
        this.f7378F = b0Var;
        this.f7379G = b0Var;
        this.f7380H = b0Var;
        this.I = b0Var;
        this.f7383L = new q(2, this);
        this.f7384M = new C2443b(this, 0);
        this.f7385N = new C2443b(this, 1);
        i(context);
        this.f7386O = new C0217o(0);
    }

    public static boolean g(View view, Rect rect, boolean z3) {
        boolean z6;
        int i6;
        C2447d dVar = (C2447d) view.getLayoutParams();
        int i7 = dVar.leftMargin;
        int i8 = rect.left;
        if (i7 != i8) {
            dVar.leftMargin = i8;
            z6 = true;
        } else {
            z6 = false;
        }
        int i9 = dVar.topMargin;
        int i10 = rect.top;
        if (i9 != i10) {
            dVar.topMargin = i10;
            z6 = true;
        }
        int i11 = dVar.rightMargin;
        int i12 = rect.right;
        if (i11 != i12) {
            dVar.rightMargin = i12;
            z6 = true;
        }
        if (!z3 || dVar.bottomMargin == (i6 = rect.bottom)) {
            return z6;
        }
        dVar.bottomMargin = i6;
        return true;
    }

    public final void a(View view, View view2, int i6, int i7) {
        if (i7 == 0) {
            onNestedScrollAccepted(view, view2, i6);
        }
    }

    public final void b(ViewGroup viewGroup, int i6, int i7, int i8, int i9, int i10) {
        if (i10 == 0) {
            onNestedScroll(viewGroup, i6, i7, i8, i9);
        }
    }

    public final void c(View view, int i6) {
        if (i6 == 0) {
            onStopNestedScroll(view);
        }
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C2447d;
    }

    public final void draw(Canvas canvas) {
        int i6;
        super.draw(canvas);
        if (this.f7391v != null && !this.f7392w) {
            if (this.f7389t.getVisibility() == 0) {
                i6 = (int) (this.f7389t.getTranslationY() + ((float) this.f7389t.getBottom()) + 0.5f);
            } else {
                i6 = 0;
            }
            this.f7391v.setBounds(0, i6, getWidth(), this.f7391v.getIntrinsicHeight() + i6);
            this.f7391v.draw(canvas);
        }
    }

    public final void e(ViewGroup viewGroup, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
        b(viewGroup, i6, i7, i8, i9, i10);
    }

    public final boolean f(View view, View view2, int i6, int i7) {
        if (i7 != 0 || !onStartNestedScroll(view, view2, i6)) {
            return false;
        }
        return true;
    }

    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -1);
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f7389t;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    public int getNestedScrollAxes() {
        C0217o oVar = this.f7386O;
        return oVar.f3328c | oVar.f3327b;
    }

    public CharSequence getTitle() {
        j();
        return ((M0) this.f7390u).f20613a.getTitle();
    }

    public final void h() {
        removeCallbacks(this.f7384M);
        removeCallbacks(this.f7385N);
        ViewPropertyAnimator viewPropertyAnimator = this.f7382K;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void i(Context context) {
        boolean z3;
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f7373P);
        boolean z6 = false;
        this.f7387r = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.f7391v = drawable;
        if (drawable == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        setWillNotDraw(z3);
        obtainStyledAttributes.recycle();
        if (context.getApplicationInfo().targetSdkVersion < 19) {
            z6 = true;
        }
        this.f7392w = z6;
        this.f7381J = new OverScroller(context);
    }

    public final void j() {
        C2425J j;
        if (this.f7388s == null) {
            this.f7388s = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f7389t = (ActionBarContainer) findViewById(R.id.action_bar_container);
            View findViewById = findViewById(R.id.action_bar);
            if (findViewById instanceof C2425J) {
                j = (C2425J) findViewById;
            } else if (findViewById instanceof Toolbar) {
                j = ((Toolbar) findViewById).getWrapper();
            } else {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById.getClass().getSimpleName()));
            }
            this.f7390u = j;
        }
    }

    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        j();
        b0 c2 = b0.c(this, windowInsets);
        Y y2 = c2.f3297a;
        boolean g6 = g(this.f7389t, new Rect(y2.i().f2081a, y2.i().f2082b, y2.i().f2083c, y2.i().f2084d), false);
        Field field = H.f3262a;
        Rect rect = this.f7376C;
        A.a(this, c2, rect);
        b0 k5 = y2.k(rect.left, rect.top, rect.right, rect.bottom);
        this.f7378F = k5;
        boolean z3 = true;
        if (!this.f7379G.equals(k5)) {
            this.f7379G = this.f7378F;
            g6 = true;
        }
        Rect rect2 = this.f7377D;
        if (!rect2.equals(rect)) {
            rect2.set(rect);
        } else {
            z3 = g6;
        }
        if (z3) {
            requestLayout();
        }
        return y2.a().f3297a.c().f3297a.b().b();
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i(getContext());
        Field field = H.f3262a;
        C0227z.c(this);
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
    }

    public final void onLayout(boolean z3, int i6, int i7, int i8, int i9) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                C2447d dVar = (C2447d) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i11 = dVar.leftMargin + paddingLeft;
                int i12 = dVar.topMargin + paddingTop;
                childAt.layout(i11, i12, measuredWidth + i11, measuredHeight + i12);
            }
        }
    }

    public final void onMeasure(int i6, int i7) {
        boolean z3;
        int i8;
        P p6;
        j();
        int i9 = i6;
        int i10 = i7;
        measureChildWithMargins(this.f7389t, i9, 0, i10, 0);
        C2447d dVar = (C2447d) this.f7389t.getLayoutParams();
        int max = Math.max(0, this.f7389t.getMeasuredWidth() + dVar.leftMargin + dVar.rightMargin);
        int max2 = Math.max(0, this.f7389t.getMeasuredHeight() + dVar.topMargin + dVar.bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.f7389t.getMeasuredState());
        Field field = H.f3262a;
        if ((getWindowSystemUiVisibility() & 256) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            i8 = this.f7387r;
            if (this.f7394y && this.f7389t.getTabContainer() != null) {
                i8 += this.f7387r;
            }
        } else {
            i8 = this.f7389t.getVisibility() != 8 ? this.f7389t.getMeasuredHeight() : 0;
        }
        Rect rect = this.f7376C;
        Rect rect2 = this.E;
        rect2.set(rect);
        b0 b0Var = this.f7378F;
        this.f7380H = b0Var;
        if (this.f7393x || z3) {
            b a6 = b.a(b0Var.f3297a.i().f2081a, this.f7380H.f3297a.i().f2082b + i8, this.f7380H.f3297a.i().f2083c, this.f7380H.f3297a.i().f2084d);
            b0 b0Var2 = this.f7380H;
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 34) {
                p6 = new O(b0Var2);
            } else if (i11 >= 31) {
                p6 = new N(b0Var2);
            } else if (i11 >= 30) {
                p6 = new M(b0Var2);
            } else if (i11 >= 29) {
                p6 = new L(b0Var2);
            } else {
                p6 = new K(b0Var2);
            }
            p6.d(a6);
            this.f7380H = p6.b();
        } else {
            rect2.top += i8;
            rect2.bottom = rect2.bottom;
            this.f7380H = b0Var.f3297a.k(0, i8, 0, 0);
        }
        g(this.f7388s, rect2, true);
        if (!this.I.equals(this.f7380H)) {
            b0 b0Var3 = this.f7380H;
            this.I = b0Var3;
            H.a(this.f7388s, b0Var3);
        }
        measureChildWithMargins(this.f7388s, i9, 0, i10, 0);
        C2447d dVar2 = (C2447d) this.f7388s.getLayoutParams();
        int max3 = Math.max(max, this.f7388s.getMeasuredWidth() + dVar2.leftMargin + dVar2.rightMargin);
        int max4 = Math.max(max2, this.f7388s.getMeasuredHeight() + dVar2.topMargin + dVar2.bottomMargin);
        int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.f7388s.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + max3, getSuggestedMinimumWidth()), i9, combineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + max4, getSuggestedMinimumHeight()), i10, combineMeasuredStates2 << 16));
    }

    public final boolean onNestedFling(View view, float f6, float f7, boolean z3) {
        if (!this.f7395z || !z3) {
            return false;
        }
        this.f7381J.fling(0, 0, 0, (int) f7, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.f7381J.getFinalY() > this.f7389t.getHeight()) {
            h();
            this.f7385N.run();
        } else {
            h();
            this.f7384M.run();
        }
        this.f7374A = true;
        return true;
    }

    public final boolean onNestedPreFling(View view, float f6, float f7) {
        return false;
    }

    public final void onNestedPreScroll(View view, int i6, int i7, int[] iArr) {
    }

    public final void onNestedScroll(View view, int i6, int i7, int i8, int i9) {
        int i10 = this.f7375B + i7;
        this.f7375B = i10;
        setActionBarHideOffset(i10);
    }

    public final void onNestedScrollAccepted(View view, View view2, int i6) {
        this.f7386O.f3327b = i6;
        this.f7375B = getActionBarHideOffset();
        h();
    }

    public final boolean onStartNestedScroll(View view, View view2, int i6) {
        if ((i6 & 2) == 0 || this.f7389t.getVisibility() != 0) {
            return false;
        }
        return this.f7395z;
    }

    public final void onStopNestedScroll(View view) {
        if (this.f7395z && !this.f7374A) {
            if (this.f7375B <= this.f7389t.getHeight()) {
                h();
                postDelayed(this.f7384M, 600);
                return;
            }
            h();
            postDelayed(this.f7385N, 600);
        }
    }

    public final void onWindowSystemUiVisibilityChanged(int i6) {
        super.onWindowSystemUiVisibilityChanged(i6);
        j();
    }

    public final void onWindowVisibilityChanged(int i6) {
        super.onWindowVisibilityChanged(i6);
    }

    public void setActionBarHideOffset(int i6) {
        h();
        this.f7389t.setTranslationY((float) (-Math.max(0, Math.min(i6, this.f7389t.getHeight()))));
    }

    public void setActionBarVisibilityCallback(C2445c cVar) {
        if (getWindowToken() != null) {
            throw null;
        }
    }

    public void setHasNonEmbeddedTabs(boolean z3) {
        this.f7394y = z3;
    }

    public void setHideOnContentScrollEnabled(boolean z3) {
        if (z3 != this.f7395z) {
            this.f7395z = z3;
            if (!z3) {
                h();
                setActionBarHideOffset(0);
            }
        }
    }

    public void setIcon(int i6) {
        j();
        M0 m02 = (M0) this.f7390u;
        m02.f20616d = i6 != 0 ? C0491a.o(m02.f20613a.getContext(), i6) : null;
        m02.c();
    }

    public void setLogo(int i6) {
        Drawable drawable;
        j();
        M0 m02 = (M0) this.f7390u;
        if (i6 != 0) {
            drawable = C0491a.o(m02.f20613a.getContext(), i6);
        } else {
            drawable = null;
        }
        m02.f20617e = drawable;
        m02.c();
    }

    public void setOverlayMode(boolean z3) {
        boolean z6;
        this.f7393x = z3;
        if (!z3 || getContext().getApplicationInfo().targetSdkVersion >= 19) {
            z6 = false;
        } else {
            z6 = true;
        }
        this.f7392w = z6;
    }

    public void setShowingForActionMode(boolean z3) {
    }

    public void setUiOptions(int i6) {
    }

    public void setWindowCallback(Window.Callback callback) {
        j();
        ((M0) this.f7390u).f20622k = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        j();
        M0 m02 = (M0) this.f7390u;
        if (!m02.f20619g) {
            m02.f20620h = charSequence;
            if ((m02.f20614b & 8) != 0) {
                Toolbar toolbar = m02.f20613a;
                toolbar.setTitle(charSequence);
                if (m02.f20619g) {
                    H.f(toolbar.getRootView(), charSequence);
                }
            }
        }
    }

    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        j();
        M0 m02 = (M0) this.f7390u;
        m02.f20616d = drawable;
        m02.c();
    }

    public final void d(int i6, int i7, int[] iArr, int i8) {
    }
}
