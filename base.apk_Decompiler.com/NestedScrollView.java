package androidx.core.widget;

import N.A;
import N.C0204b;
import N.C0205c;
import N.C0214l;
import N.C0216n;
import N.C0217o;
import N.C0220s;
import N.H;
import P.b;
import Q.e;
import Q.f;
import Q.g;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import com.stoopidideas.attendex.R;
import i4.c;
import java.lang.reflect.Field;
import java.util.ArrayList;
import x3.u0;

public class NestedScrollView extends FrameLayout implements C0216n {

    /* renamed from: T  reason: collision with root package name */
    public static final float f7581T = ((float) (Math.log(0.78d) / Math.log(0.9d)));
    public static final e U = new C0204b();

    /* renamed from: V  reason: collision with root package name */
    public static final int[] f7582V = {16843130};

    /* renamed from: A  reason: collision with root package name */
    public boolean f7583A = false;

    /* renamed from: B  reason: collision with root package name */
    public View f7584B = null;

    /* renamed from: C  reason: collision with root package name */
    public boolean f7585C = false;

    /* renamed from: D  reason: collision with root package name */
    public VelocityTracker f7586D;
    public boolean E;

    /* renamed from: F  reason: collision with root package name */
    public boolean f7587F = true;

    /* renamed from: G  reason: collision with root package name */
    public final int f7588G;

    /* renamed from: H  reason: collision with root package name */
    public final int f7589H;
    public final int I;

    /* renamed from: J  reason: collision with root package name */
    public int f7590J = -1;

    /* renamed from: K  reason: collision with root package name */
    public final int[] f7591K = new int[2];

    /* renamed from: L  reason: collision with root package name */
    public final int[] f7592L = new int[2];

    /* renamed from: M  reason: collision with root package name */
    public int f7593M;

    /* renamed from: N  reason: collision with root package name */
    public int f7594N;

    /* renamed from: O  reason: collision with root package name */
    public g f7595O;

    /* renamed from: P  reason: collision with root package name */
    public final C0217o f7596P;

    /* renamed from: Q  reason: collision with root package name */
    public final C0214l f7597Q;

    /* renamed from: R  reason: collision with root package name */
    public float f7598R;

    /* renamed from: S  reason: collision with root package name */
    public final C0205c f7599S = new C0205c(getContext(), new c(23, (Object) this));

    /* renamed from: r  reason: collision with root package name */
    public final float f7600r;

    /* renamed from: s  reason: collision with root package name */
    public long f7601s;

    /* renamed from: t  reason: collision with root package name */
    public final Rect f7602t = new Rect();

    /* renamed from: u  reason: collision with root package name */
    public final OverScroller f7603u;

    /* renamed from: v  reason: collision with root package name */
    public final EdgeEffect f7604v;

    /* renamed from: w  reason: collision with root package name */
    public final EdgeEffect f7605w;

    /* renamed from: x  reason: collision with root package name */
    public C0220s f7606x;

    /* renamed from: y  reason: collision with root package name */
    public int f7607y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f7608z = true;

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.nestedScrollViewStyle);
        EdgeEffect edgeEffect;
        EdgeEffect edgeEffect2;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 31) {
            edgeEffect = Q.c.a(context, attributeSet);
        } else {
            edgeEffect = new EdgeEffect(context);
        }
        this.f7604v = edgeEffect;
        if (i6 >= 31) {
            edgeEffect2 = Q.c.a(context, attributeSet);
        } else {
            edgeEffect2 = new EdgeEffect(context);
        }
        this.f7605w = edgeEffect2;
        this.f7600r = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.f7603u = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f7588G = viewConfiguration.getScaledTouchSlop();
        this.f7589H = viewConfiguration.getScaledMinimumFlingVelocity();
        this.I = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f7582V, R.attr.nestedScrollViewStyle, 0);
        setFillViewport(obtainStyledAttributes.getBoolean(0, false));
        obtainStyledAttributes.recycle();
        this.f7596P = new C0217o(0);
        this.f7597Q = new C0214l(this);
        setNestedScrollingEnabled(true);
        H.e(this, U);
    }

    private C0220s getScrollFeedbackProvider() {
        if (this.f7606x == null) {
            this.f7606x = new C0220s(this);
        }
        return this.f7606x;
    }

    public static boolean k(View view, NestedScrollView nestedScrollView) {
        if (view == nestedScrollView) {
            return true;
        }
        ViewParent parent = view.getParent();
        if (!(parent instanceof ViewGroup) || !k((View) parent, nestedScrollView)) {
            return false;
        }
        return true;
    }

    public final void a(View view, View view2, int i6, int i7) {
        C0217o oVar = this.f7596P;
        if (i7 == 1) {
            oVar.f3328c = i6;
        } else {
            oVar.f3327b = i6;
        }
        u(2, i7);
    }

    public final void addView(View view) {
        if (getChildCount() <= 0) {
            super.addView(view);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public final void b(ViewGroup viewGroup, int i6, int i7, int i8, int i9, int i10) {
        m(i9, i10, (int[]) null);
    }

    public final void c(View view, int i6) {
        C0217o oVar = this.f7596P;
        if (i6 == 1) {
            oVar.f3328c = 0;
        } else {
            oVar.f3327b = 0;
        }
        w(i6);
    }

    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00f8  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00fc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void computeScroll() {
        /*
            r17 = this;
            r0 = r17
            android.widget.OverScroller r1 = r0.f7603u
            boolean r1 = r1.isFinished()
            if (r1 == 0) goto L_0x000b
            return
        L_0x000b:
            android.widget.OverScroller r1 = r0.f7603u
            r1.computeScrollOffset()
            android.widget.OverScroller r1 = r0.f7603u
            int r1 = r1.getCurrY()
            int r2 = r0.f7594N
            int r2 = r1 - r2
            int r3 = r0.getHeight()
            android.widget.EdgeEffect r4 = r0.f7605w
            android.widget.EdgeEffect r5 = r0.f7604v
            r6 = 1056964608(0x3f000000, float:0.5)
            r7 = 0
            r8 = 1082130432(0x40800000, float:4.0)
            if (r2 <= 0) goto L_0x004a
            float r9 = x3.u0.j(r5)
            int r9 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r9 == 0) goto L_0x004a
            int r7 = -r2
            float r7 = (float) r7
            float r7 = r7 * r8
            float r9 = (float) r3
            float r7 = r7 / r9
            int r3 = -r3
            float r3 = (float) r3
            float r3 = r3 / r8
            float r6 = x3.u0.x(r5, r7, r6)
            float r6 = r6 * r3
            int r3 = java.lang.Math.round(r6)
            if (r3 == r2) goto L_0x0047
            r5.finish()
        L_0x0047:
            int r2 = r2 - r3
        L_0x0048:
            r8 = r2
            goto L_0x0068
        L_0x004a:
            if (r2 >= 0) goto L_0x0048
            float r9 = x3.u0.j(r4)
            int r7 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r7 == 0) goto L_0x0048
            float r7 = (float) r2
            float r7 = r7 * r8
            float r3 = (float) r3
            float r7 = r7 / r3
            float r3 = r3 / r8
            float r6 = x3.u0.x(r4, r7, r6)
            float r6 = r6 * r3
            int r3 = java.lang.Math.round(r6)
            if (r3 == r2) goto L_0x0047
            r4.finish()
            goto L_0x0047
        L_0x0068:
            r0.f7594N = r1
            int[] r10 = r0.f7592L
            r1 = 1
            r2 = 0
            r10[r1] = r2
            r11 = 0
            N.l r6 = r0.f7597Q
            r7 = 0
            r9 = 1
            r6.c(r7, r8, r9, r10, r11)
            r16 = r10
            r3 = r16[r1]
            int r8 = r8 - r3
            int r3 = r0.getScrollRange()
            int r6 = android.os.Build.VERSION.SDK_INT
            r7 = 35
            if (r6 < r7) goto L_0x0094
            android.widget.OverScroller r6 = r0.f7603u
            float r6 = r6.getCurrVelocity()
            float r6 = java.lang.Math.abs(r6)
            P.b.a(r0, r6)
        L_0x0094:
            if (r8 == 0) goto L_0x00b9
            int r6 = r0.getScrollY()
            int r7 = r0.getScrollX()
            r0.o(r8, r7, r6, r3)
            int r7 = r0.getScrollY()
            int r11 = r7 - r6
            int r13 = r8 - r11
            r16[r1] = r2
            r10 = 0
            r12 = 0
            N.l r9 = r0.f7597Q
            int[] r14 = r0.f7591K
            r15 = 1
            r9.d(r10, r11, r12, r13, r14, r15, r16)
            r2 = r16[r1]
            int r8 = r13 - r2
        L_0x00b9:
            if (r8 == 0) goto L_0x00f0
            int r2 = r0.getOverScrollMode()
            if (r2 == 0) goto L_0x00c5
            if (r2 != r1) goto L_0x00e8
            if (r3 <= 0) goto L_0x00e8
        L_0x00c5:
            if (r8 >= 0) goto L_0x00d8
            boolean r2 = r5.isFinished()
            if (r2 == 0) goto L_0x00e8
            android.widget.OverScroller r2 = r0.f7603u
            float r2 = r2.getCurrVelocity()
            int r2 = (int) r2
            r5.onAbsorb(r2)
            goto L_0x00e8
        L_0x00d8:
            boolean r2 = r4.isFinished()
            if (r2 == 0) goto L_0x00e8
            android.widget.OverScroller r2 = r0.f7603u
            float r2 = r2.getCurrVelocity()
            int r2 = (int) r2
            r4.onAbsorb(r2)
        L_0x00e8:
            android.widget.OverScroller r2 = r0.f7603u
            r2.abortAnimation()
            r0.w(r1)
        L_0x00f0:
            android.widget.OverScroller r2 = r0.f7603u
            boolean r2 = r2.isFinished()
            if (r2 != 0) goto L_0x00fc
            r0.postInvalidateOnAnimation()
            return
        L_0x00fc:
            r0.w(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.computeScroll():void");
    }

    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int max = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        if (scrollY > max) {
            return (scrollY - max) + bottom;
        }
        return bottom;
    }

    public final void d(int i6, int i7, int[] iArr, int i8) {
        this.f7597Q.c(i6, i7, i8, iArr, (int[]) null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:53:0x00cb A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00cc A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r7) {
        /*
            r6 = this;
            boolean r0 = super.dispatchKeyEvent(r7)
            r1 = 1
            if (r0 != 0) goto L_0x00cc
            android.graphics.Rect r0 = r6.f7602t
            r0.setEmpty()
            int r0 = r6.getChildCount()
            r2 = 0
            r3 = 130(0x82, float:1.82E-43)
            if (r0 <= 0) goto L_0x00a1
            android.view.View r0 = r6.getChildAt(r2)
            android.view.ViewGroup$LayoutParams r4 = r0.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r4 = (android.widget.FrameLayout.LayoutParams) r4
            int r0 = r0.getHeight()
            int r5 = r4.topMargin
            int r0 = r0 + r5
            int r4 = r4.bottomMargin
            int r0 = r0 + r4
            int r4 = r6.getHeight()
            int r5 = r6.getPaddingTop()
            int r4 = r4 - r5
            int r5 = r6.getPaddingBottom()
            int r4 = r4 - r5
            if (r0 <= r4) goto L_0x00a1
            int r0 = r7.getAction()
            if (r0 != 0) goto L_0x0065
            int r0 = r7.getKeyCode()
            r4 = 19
            r5 = 33
            if (r0 == r4) goto L_0x0091
            r4 = 20
            if (r0 == r4) goto L_0x0081
            r4 = 62
            if (r0 == r4) goto L_0x0076
            r7 = 92
            if (r0 == r7) goto L_0x0071
            r7 = 93
            if (r0 == r7) goto L_0x006c
            r7 = 122(0x7a, float:1.71E-43)
            if (r0 == r7) goto L_0x0068
            r7 = 123(0x7b, float:1.72E-43)
            if (r0 == r7) goto L_0x0062
            goto L_0x0065
        L_0x0062:
            r6.p(r3)
        L_0x0065:
            r7 = r2
            goto L_0x00c8
        L_0x0068:
            r6.p(r5)
            goto L_0x0065
        L_0x006c:
            boolean r7 = r6.j(r3)
            goto L_0x00c8
        L_0x0071:
            boolean r7 = r6.j(r5)
            goto L_0x00c8
        L_0x0076:
            boolean r7 = r7.isShiftPressed()
            if (r7 == 0) goto L_0x007d
            r3 = r5
        L_0x007d:
            r6.p(r3)
            goto L_0x0065
        L_0x0081:
            boolean r7 = r7.isAltPressed()
            if (r7 == 0) goto L_0x008c
            boolean r7 = r6.j(r3)
            goto L_0x00c8
        L_0x008c:
            boolean r7 = r6.g(r3)
            goto L_0x00c8
        L_0x0091:
            boolean r7 = r7.isAltPressed()
            if (r7 == 0) goto L_0x009c
            boolean r7 = r6.j(r5)
            goto L_0x00c8
        L_0x009c:
            boolean r7 = r6.g(r5)
            goto L_0x00c8
        L_0x00a1:
            boolean r0 = r6.isFocused()
            if (r0 == 0) goto L_0x0065
            int r7 = r7.getKeyCode()
            r0 = 4
            if (r7 == r0) goto L_0x0065
            android.view.View r7 = r6.findFocus()
            if (r7 != r6) goto L_0x00b5
            r7 = 0
        L_0x00b5:
            android.view.FocusFinder r0 = android.view.FocusFinder.getInstance()
            android.view.View r7 = r0.findNextFocus(r6, r7, r3)
            if (r7 == 0) goto L_0x0065
            if (r7 == r6) goto L_0x0065
            boolean r7 = r7.requestFocus(r3)
            if (r7 == 0) goto L_0x0065
            r7 = r1
        L_0x00c8:
            if (r7 == 0) goto L_0x00cb
            goto L_0x00cc
        L_0x00cb:
            return r2
        L_0x00cc:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    public final boolean dispatchNestedFling(float f6, float f7, boolean z3) {
        return this.f7597Q.a(f6, f7, z3);
    }

    public final boolean dispatchNestedPreFling(float f6, float f7) {
        return this.f7597Q.b(f6, f7);
    }

    public final boolean dispatchNestedPreScroll(int i6, int i7, int[] iArr, int[] iArr2) {
        return this.f7597Q.c(i6, i7, 0, iArr, iArr2);
    }

    public final boolean dispatchNestedScroll(int i6, int i7, int i8, int i9, int[] iArr) {
        return this.f7597Q.d(i6, i7, i8, i9, iArr, 0, (int[]) null);
    }

    public final void draw(Canvas canvas) {
        int i6;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.f7604v;
        int i7 = 0;
        if (!edgeEffect.isFinished()) {
            int save = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int min = Math.min(0, scrollY);
            if (getClipToPadding()) {
                width -= getPaddingRight() + getPaddingLeft();
                i6 = getPaddingLeft();
            } else {
                i6 = 0;
            }
            if (getClipToPadding()) {
                height -= getPaddingBottom() + getPaddingTop();
                min += getPaddingTop();
            }
            canvas.translate((float) i6, (float) min);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect2 = this.f7605w;
        if (!edgeEffect2.isFinished()) {
            int save2 = canvas.save();
            int width2 = getWidth();
            int height2 = getHeight();
            int max = Math.max(getScrollRange(), scrollY) + height2;
            if (getClipToPadding()) {
                width2 -= getPaddingRight() + getPaddingLeft();
                i7 = getPaddingLeft();
            }
            if (getClipToPadding()) {
                height2 -= getPaddingBottom() + getPaddingTop();
                max -= getPaddingBottom();
            }
            canvas.translate((float) (i7 - width2), (float) max);
            canvas.rotate(180.0f, (float) width2, 0.0f);
            edgeEffect2.setSize(width2, height2);
            if (edgeEffect2.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(save2);
        }
    }

    public final void e(ViewGroup viewGroup, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
        m(i9, i10, iArr);
    }

    public final boolean f(View view, View view2, int i6, int i7) {
        return (i6 & 2) != 0;
    }

    public final boolean g(int i6) {
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View view = findFocus;
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i6);
        int maxScrollAmount = getMaxScrollAmount();
        if (findNextFocus == null || !l(findNextFocus, maxScrollAmount, getHeight())) {
            if (i6 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i6 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i6 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            r(maxScrollAmount, -1, (MotionEvent) null, 0, 1, true);
        } else {
            Rect rect = this.f7602t;
            findNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(findNextFocus, rect);
            r(h(rect), -1, (MotionEvent) null, 0, 1, true);
            findNextFocus.requestFocus(i6);
        }
        if (view != null && view.isFocused() && !l(view, 0, getHeight())) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return ((float) bottom) / ((float) verticalFadingEdgeLength);
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (((float) getHeight()) * 0.5f);
    }

    public int getNestedScrollAxes() {
        C0217o oVar = this.f7596P;
        return oVar.f3328c | oVar.f3327b;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return ((float) scrollY) / ((float) verticalFadingEdgeLength);
        }
        return 1.0f;
    }

    public float getVerticalScrollFactorCompat() {
        if (this.f7598R == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (context.getTheme().resolveAttribute(16842829, typedValue, true)) {
                this.f7598R = typedValue.getDimension(context.getResources().getDisplayMetrics());
            } else {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
        }
        return this.f7598R;
    }

    public final int h(Rect rect) {
        int i6;
        int i7;
        int i8;
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i9 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        if (rect.bottom < childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin) {
            i6 = i9 - verticalFadingEdgeLength;
        } else {
            i6 = i9;
        }
        int i10 = rect.bottom;
        if (i10 > i6 && rect.top > scrollY) {
            if (rect.height() > height) {
                i8 = rect.top - scrollY;
            } else {
                i8 = rect.bottom - i6;
            }
            return Math.min(i8, (childAt.getBottom() + layoutParams.bottomMargin) - i9);
        } else if (rect.top >= scrollY || i10 >= i6) {
            return 0;
        } else {
            if (rect.height() > height) {
                i7 = 0 - (i6 - rect.bottom);
            } else {
                i7 = 0 - (scrollY - rect.top);
            }
            return Math.max(i7, -getScrollY());
        }
    }

    public final boolean hasNestedScrollingParent() {
        return this.f7597Q.f(0);
    }

    public final void i(int i6) {
        if (getChildCount() > 0) {
            this.f7603u.fling(getScrollX(), getScrollY(), 0, i6, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            u(2, 1);
            this.f7594N = getScrollY();
            postInvalidateOnAnimation();
            if (Build.VERSION.SDK_INT >= 35) {
                b.a(this, Math.abs(this.f7603u.getCurrVelocity()));
            }
        }
    }

    public final boolean isNestedScrollingEnabled() {
        return this.f7597Q.f3324d;
    }

    public final boolean j(int i6) {
        boolean z3;
        int childCount;
        if (i6 == 130) {
            z3 = true;
        } else {
            z3 = false;
        }
        int height = getHeight();
        Rect rect = this.f7602t;
        rect.top = 0;
        rect.bottom = height;
        if (z3 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return q(i6, rect.top, rect.bottom);
    }

    public final boolean l(View view, int i6, int i7) {
        Rect rect = this.f7602t;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        if (rect.bottom + i6 < getScrollY() || rect.top - i6 > getScrollY() + i7) {
            return false;
        }
        return true;
    }

    public final void m(int i6, int i7, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i6);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f7597Q.d(0, scrollY2, 0, i6 - scrollY2, (int[]) null, i7, iArr);
    }

    public final void measureChild(View view, int i6, int i7) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    public final void measureChildWithMargins(View view, int i6, int i7, int i8, int i9) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i7, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    public final void n(MotionEvent motionEvent) {
        int i6;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f7590J) {
            if (actionIndex == 0) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            this.f7607y = (int) motionEvent.getY(i6);
            this.f7590J = motionEvent.getPointerId(i6);
            VelocityTracker velocityTracker = this.f7586D;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean o(int i6, int i7, int i8, int i9) {
        boolean z3;
        int i10;
        boolean z6;
        int i11;
        int overScrollMode = getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i12 = i8 + i6;
        if (i7 <= 0 && i7 >= 0) {
            i10 = i7;
            z3 = false;
        } else {
            i10 = 0;
            z3 = true;
        }
        if (i12 > i9) {
            i11 = i9;
        } else if (i12 < 0) {
            i11 = 0;
        } else {
            i11 = i12;
            z6 = false;
            if (z6 && !this.f7597Q.f(1)) {
                this.f7603u.springBack(i10, i11, 0, 0, 0, getScrollRange());
            }
            super.scrollTo(i10, i11);
            if (!z3 || z6) {
                return true;
            }
            return false;
        }
        z6 = true;
        this.f7603u.springBack(i10, i11, 0, 0, 0, getScrollRange());
        super.scrollTo(i10, i11);
        if (!z3) {
        }
        return true;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f7583A = false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00dd, code lost:
        if (r7 >= 0) goto L_0x00e8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0131, code lost:
        if (r6 >= 0) goto L_0x0138;
     */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x02c3  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x02cb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onGenericMotionEvent(android.view.MotionEvent r32) {
        /*
            r31 = this;
            r0 = r31
            r3 = r32
            int r1 = r3.getAction()
            r2 = 8
            if (r1 != r2) goto L_0x036d
            boolean r1 = r0.f7585C
            if (r1 != 0) goto L_0x036d
            int r1 = r3.getSource()
            r10 = 2
            r1 = r1 & r10
            if (r1 != r10) goto L_0x001a
            r1 = 1
            goto L_0x001b
        L_0x001a:
            r1 = 0
        L_0x001b:
            r11 = 0
            r12 = 4194304(0x400000, float:5.877472E-39)
            r13 = 26
            if (r1 == 0) goto L_0x0033
            r1 = 9
            float r2 = r3.getAxisValue(r1)
            float r4 = r3.getX()
            int r4 = (int) r4
            r30 = r2
            r2 = r1
            r1 = r30
            goto L_0x004a
        L_0x0033:
            int r1 = r3.getSource()
            r1 = r1 & r12
            if (r1 != r12) goto L_0x0047
            float r2 = r3.getAxisValue(r13)
            int r1 = r0.getWidth()
            int r4 = r1 / 2
            r1 = r2
            r2 = r13
            goto L_0x004a
        L_0x0047:
            r1 = r11
            r2 = 0
            r4 = 0
        L_0x004a:
            int r5 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r5 == 0) goto L_0x036d
            float r5 = r0.getVerticalScrollFactorCompat()
            float r5 = r5 * r1
            int r1 = (int) r5
            int r5 = r3.getSource()
            r6 = 8194(0x2002, float:1.1482E-41)
            r5 = r5 & r6
            if (r5 != r6) goto L_0x005f
            r6 = 1
            goto L_0x0060
        L_0x005f:
            r6 = 0
        L_0x0060:
            int r1 = -r1
            r5 = 1
            r0.r(r1, r2, r3, r4, r5, r6)
            if (r2 == 0) goto L_0x0343
            N.c r1 = r0.f7599S
            r1.getClass()
            int r4 = r3.getSource()
            int r5 = r3.getDeviceId()
            int r6 = r1.f3303f
            int[] r14 = r1.f3305h
            r16 = 1
            r8 = 34
            if (r6 != r4) goto L_0x008e
            int r6 = r1.f3304g
            if (r6 != r5) goto L_0x008e
            int r6 = r1.f3302e
            if (r6 == r2) goto L_0x0087
            goto L_0x008e
        L_0x0087:
            r9 = 0
            r18 = 20
            r20 = 0
            goto L_0x0142
        L_0x008e:
            android.content.Context r6 = r1.f3298a
            android.view.ViewConfiguration r10 = android.view.ViewConfiguration.get(r6)
            r18 = 20
            int r7 = r3.getDeviceId()
            int r11 = r3.getSource()
            r20 = 0
            int r9 = android.os.Build.VERSION.SDK_INT
            java.lang.String r15 = "android"
            java.lang.String r13 = "dimen"
            r12 = -1
            if (r9 < r8) goto L_0x00b0
            java.lang.reflect.Method r23 = N.I.f3265a
            int r7 = N.C0221t.f(r10, r7, r2, r11)
            goto L_0x00e8
        L_0x00b0:
            java.lang.reflect.Method r23 = N.I.f3265a
            android.view.InputDevice r7 = android.view.InputDevice.getDevice(r7)
            if (r7 == 0) goto L_0x00e5
            android.view.InputDevice$MotionRange r7 = r7.getMotionRange(r2, r11)
            if (r7 == 0) goto L_0x00e5
            android.content.res.Resources r7 = r6.getResources()
            r8 = 4194304(0x400000, float:5.877472E-39)
            if (r11 != r8) goto L_0x00d1
            r8 = 26
            if (r2 != r8) goto L_0x00d1
            java.lang.String r8 = "config_viewMinRotaryEncoderFlingVelocity"
            int r8 = r7.getIdentifier(r8, r13, r15)
            goto L_0x00d2
        L_0x00d1:
            r8 = r12
        L_0x00d2:
            java.util.Objects.requireNonNull(r10)
            if (r8 == r12) goto L_0x00e0
            if (r8 == 0) goto L_0x00e5
            int r7 = r7.getDimensionPixelSize(r8)
            if (r7 >= 0) goto L_0x00e8
            goto L_0x00e5
        L_0x00e0:
            int r7 = r10.getScaledMinimumFlingVelocity()
            goto L_0x00e8
        L_0x00e5:
            r7 = 2147483647(0x7fffffff, float:NaN)
        L_0x00e8:
            r14[r20] = r7
            int r7 = r3.getDeviceId()
            int r8 = r3.getSource()
            r11 = 34
            if (r9 < r11) goto L_0x00fb
            int r6 = N.C0221t.e(r10, r7, r2, r8)
            goto L_0x0138
        L_0x00fb:
            android.view.InputDevice r7 = android.view.InputDevice.getDevice(r7)
            if (r7 == 0) goto L_0x010a
            android.view.InputDevice$MotionRange r7 = r7.getMotionRange(r2, r8)
            if (r7 == 0) goto L_0x010a
            r7 = r16
            goto L_0x010c
        L_0x010a:
            r7 = r20
        L_0x010c:
            r9 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r7 != 0) goto L_0x0112
        L_0x0110:
            r6 = r9
            goto L_0x0138
        L_0x0112:
            android.content.res.Resources r6 = r6.getResources()
            r7 = 4194304(0x400000, float:5.877472E-39)
            if (r8 != r7) goto L_0x0125
            r8 = 26
            if (r2 != r8) goto L_0x0125
            java.lang.String r7 = "config_viewMaxRotaryEncoderFlingVelocity"
            int r7 = r6.getIdentifier(r7, r13, r15)
            goto L_0x0126
        L_0x0125:
            r7 = r12
        L_0x0126:
            java.util.Objects.requireNonNull(r10)
            if (r7 == r12) goto L_0x0134
            if (r7 == 0) goto L_0x0110
            int r6 = r6.getDimensionPixelSize(r7)
            if (r6 >= 0) goto L_0x0138
            goto L_0x0110
        L_0x0134:
            int r6 = r10.getScaledMaximumFlingVelocity()
        L_0x0138:
            r14[r16] = r6
            r1.f3303f = r4
            r1.f3304g = r5
            r1.f3302e = r2
            r9 = r16
        L_0x0142:
            r4 = r14[r20]
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 != r5) goto L_0x0154
            android.view.VelocityTracker r2 = r1.f3300c
            if (r2 == 0) goto L_0x036c
            r2.recycle()
            r2 = 0
            r1.f3300c = r2
            return r16
        L_0x0154:
            android.view.VelocityTracker r4 = r1.f3300c
            if (r4 != 0) goto L_0x015e
            android.view.VelocityTracker r4 = android.view.VelocityTracker.obtain()
            r1.f3300c = r4
        L_0x015e:
            android.view.VelocityTracker r4 = r1.f3300c
            java.util.Map r5 = N.C0222u.f3334a
            r4.addMovement(r3)
            int r5 = android.os.Build.VERSION.SDK_INT
            r11 = 34
            if (r5 < r11) goto L_0x016c
            goto L_0x01ca
        L_0x016c:
            int r5 = r3.getSource()
            r7 = 4194304(0x400000, float:5.877472E-39)
            if (r5 != r7) goto L_0x01ca
            java.util.Map r5 = N.C0222u.f3334a
            boolean r6 = r5.containsKey(r4)
            if (r6 != 0) goto L_0x0184
            N.v r6 = new N.v
            r6.<init>()
            r5.put(r4, r6)
        L_0x0184:
            java.lang.Object r5 = r5.get(r4)
            N.v r5 = (N.C0223v) r5
            r5.getClass()
            long r6 = r3.getEventTime()
            int r8 = r5.f3338d
            long[] r10 = r5.f3336b
            if (r8 == 0) goto L_0x01aa
            int r8 = r5.f3339e
            r11 = r10[r8]
            long r11 = r6 - r11
            r24 = 40
            int r8 = (r11 > r24 ? 1 : (r11 == r24 ? 0 : -1))
            if (r8 <= 0) goto L_0x01aa
            r8 = r20
            r5.f3338d = r8
            r8 = 0
            r5.f3337c = r8
        L_0x01aa:
            int r8 = r5.f3339e
            int r8 = r8 + 1
            int r8 = r8 % 20
            r5.f3339e = r8
            int r11 = r5.f3338d
            r12 = r18
            if (r11 == r12) goto L_0x01bc
            int r11 = r11 + 1
            r5.f3338d = r11
        L_0x01bc:
            r11 = 26
            float r3 = r3.getAxisValue(r11)
            float[] r11 = r5.f3335a
            r11[r8] = r3
            int r3 = r5.f3339e
            r10[r3] = r6
        L_0x01ca:
            r3 = 1000(0x3e8, float:1.401E-42)
            r5 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r4.computeCurrentVelocity(r3, r5)
            java.util.Map r6 = N.C0222u.f3334a
            java.lang.Object r6 = r6.get(r4)
            N.v r6 = (N.C0223v) r6
            if (r6 == 0) goto L_0x02dc
            int r7 = r6.f3338d
            r8 = 2
            if (r7 >= r8) goto L_0x01e9
        L_0x01e1:
            r26 = r4
            r32 = r5
            r4 = r3
            r3 = 0
            goto L_0x02b6
        L_0x01e9:
            int r8 = r6.f3339e
            r18 = 20
            int r10 = r8 + 20
            int r7 = r7 + -1
            int r10 = r10 - r7
            int r10 = r10 % 20
            long[] r7 = r6.f3336b
            r11 = r7[r8]
        L_0x01f8:
            r24 = r7[r10]
            long r26 = r11 - r24
            r28 = 100
            int r8 = (r26 > r28 ? 1 : (r26 == r28 ? 0 : -1))
            if (r8 <= 0) goto L_0x020f
            int r8 = r6.f3338d
            int r8 = r8 + -1
            r6.f3338d = r8
            int r10 = r10 + 1
            r18 = 20
            int r10 = r10 % 20
            goto L_0x01f8
        L_0x020f:
            r18 = 20
            int r8 = r6.f3338d
            r11 = 2
            if (r8 >= r11) goto L_0x0217
            goto L_0x01e1
        L_0x0217:
            float[] r12 = r6.f3335a
            if (r8 != r11) goto L_0x0234
            int r10 = r10 + 1
            int r10 = r10 % 20
            r17 = r7[r10]
            int r7 = (r24 > r17 ? 1 : (r24 == r17 ? 0 : -1))
            if (r7 != 0) goto L_0x0226
            goto L_0x01e1
        L_0x0226:
            r7 = r12[r10]
            long r10 = r17 - r24
            float r8 = (float) r10
            float r7 = r7 / r8
            r26 = r4
            r32 = r5
            r4 = r3
            r3 = r7
            goto L_0x02b6
        L_0x0234:
            r8 = 0
            r11 = 0
            r13 = 0
        L_0x0237:
            int r15 = r6.f3338d
            int r15 = r15 + -1
            r17 = 1073741824(0x40000000, float:2.0)
            r21 = 1065353216(0x3f800000, float:1.0)
            r22 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r11 >= r15) goto L_0x029a
            int r15 = r11 + r10
            r18 = 20
            int r24 = r15 % 20
            r24 = r7[r24]
            int r15 = r15 + 1
            int r15 = r15 % 20
            r26 = r7[r15]
            int r26 = (r26 > r24 ? 1 : (r26 == r24 ? 0 : -1))
            if (r26 != 0) goto L_0x025c
            r26 = r4
            r32 = r5
            r4 = r16
            goto L_0x0290
        L_0x025c:
            int r13 = r13 + 1
            r19 = 0
            int r26 = (r8 > r19 ? 1 : (r8 == r19 ? 0 : -1))
            if (r26 >= 0) goto L_0x0266
            r21 = r22
        L_0x0266:
            float r22 = java.lang.Math.abs(r8)
            r32 = r5
            float r5 = r22 * r17
            r26 = r4
            double r3 = (double) r5
            double r3 = java.lang.Math.sqrt(r3)
            float r3 = (float) r3
            float r21 = r21 * r3
            r3 = r12[r15]
            r4 = r7[r15]
            long r4 = r4 - r24
            float r4 = (float) r4
            float r3 = r3 / r4
            float r4 = r3 - r21
            float r3 = java.lang.Math.abs(r3)
            float r3 = r3 * r4
            float r3 = r3 + r8
            r4 = r16
            if (r13 != r4) goto L_0x028f
            r5 = 1056964608(0x3f000000, float:0.5)
            float r3 = r3 * r5
        L_0x028f:
            r8 = r3
        L_0x0290:
            int r11 = r11 + r4
            r5 = r32
            r16 = r4
            r4 = r26
            r3 = 1000(0x3e8, float:1.401E-42)
            goto L_0x0237
        L_0x029a:
            r26 = r4
            r32 = r5
            r19 = 0
            int r3 = (r8 > r19 ? 1 : (r8 == r19 ? 0 : -1))
            if (r3 >= 0) goto L_0x02a6
            r21 = r22
        L_0x02a6:
            float r3 = java.lang.Math.abs(r8)
            float r3 = r3 * r17
            double r3 = (double) r3
            double r3 = java.lang.Math.sqrt(r3)
            float r3 = (float) r3
            float r3 = r3 * r21
            r4 = 1000(0x3e8, float:1.401E-42)
        L_0x02b6:
            float r4 = (float) r4
            float r3 = r3 * r4
            r6.f3337c = r3
            float r4 = java.lang.Math.abs(r32)
            float r4 = -r4
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 >= 0) goto L_0x02cb
            float r3 = java.lang.Math.abs(r32)
            float r3 = -r3
            r6.f3337c = r3
            goto L_0x02de
        L_0x02cb:
            float r3 = r6.f3337c
            float r4 = java.lang.Math.abs(r32)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 <= 0) goto L_0x02de
            float r3 = java.lang.Math.abs(r32)
            r6.f3337c = r3
            goto L_0x02de
        L_0x02dc:
            r26 = r4
        L_0x02de:
            int r3 = android.os.Build.VERSION.SDK_INT
            r11 = 34
            if (r3 < r11) goto L_0x02eb
            r3 = r26
            float r2 = N.C0221t.b(r3, r2)
            goto L_0x030f
        L_0x02eb:
            r3 = r26
            if (r2 != 0) goto L_0x02f4
            float r2 = r3.getXVelocity()
            goto L_0x030f
        L_0x02f4:
            r4 = 1
            if (r2 != r4) goto L_0x02fc
            float r2 = r3.getYVelocity()
            goto L_0x030f
        L_0x02fc:
            java.util.Map r4 = N.C0222u.f3334a
            java.lang.Object r3 = r4.get(r3)
            N.v r3 = (N.C0223v) r3
            if (r3 == 0) goto L_0x030e
            r8 = 26
            if (r2 == r8) goto L_0x030b
            goto L_0x030e
        L_0x030b:
            float r2 = r3.f3337c
            goto L_0x030f
        L_0x030e:
            r2 = 0
        L_0x030f:
            i4.c r3 = r1.f3299b
            java.lang.Object r3 = r3.f19947s
            androidx.core.widget.NestedScrollView r3 = (androidx.core.widget.NestedScrollView) r3
            float r4 = r3.getVerticalScrollFactorCompat()
            float r4 = -r4
            float r2 = r2 * r4
            float r4 = java.lang.Math.signum(r2)
            if (r9 != 0) goto L_0x0331
            float r5 = r1.f3301d
            float r5 = java.lang.Math.signum(r5)
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r5 == 0) goto L_0x0336
            r19 = 0
            int r4 = (r4 > r19 ? 1 : (r4 == r19 ? 0 : -1))
            if (r4 == 0) goto L_0x0336
        L_0x0331:
            android.widget.OverScroller r4 = r3.f7603u
            r4.abortAnimation()
        L_0x0336:
            float r4 = java.lang.Math.abs(r2)
            r20 = 0
            r5 = r14[r20]
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 >= 0) goto L_0x0346
        L_0x0343:
            r16 = 1
            goto L_0x036c
        L_0x0346:
            r16 = 1
            r4 = r14[r16]
            int r5 = -r4
            float r5 = (float) r5
            float r4 = (float) r4
            float r2 = java.lang.Math.min(r2, r4)
            float r2 = java.lang.Math.max(r5, r2)
            r19 = 0
            int r4 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r4 != 0) goto L_0x035e
            r11 = r19
            goto L_0x0368
        L_0x035e:
            android.widget.OverScroller r4 = r3.f7603u
            r4.abortAnimation()
            int r4 = (int) r2
            r3.i(r4)
            r11 = r2
        L_0x0368:
            r1.f3301d = r11
            r16 = 1
        L_0x036c:
            return r16
        L_0x036d:
            r20 = 0
            return r20
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z3 = true;
        if (action == 2 && this.f7585C) {
            return true;
        }
        int i6 = action & 255;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 == 2) {
                    int i7 = this.f7590J;
                    if (i7 != -1) {
                        int findPointerIndex = motionEvent.findPointerIndex(i7);
                        if (findPointerIndex == -1) {
                            Log.e("NestedScrollView", "Invalid pointerId=" + i7 + " in onInterceptTouchEvent");
                        } else {
                            int y2 = (int) motionEvent.getY(findPointerIndex);
                            if (Math.abs(y2 - this.f7607y) > this.f7588G && (2 & getNestedScrollAxes()) == 0) {
                                this.f7585C = true;
                                this.f7607y = y2;
                                if (this.f7586D == null) {
                                    this.f7586D = VelocityTracker.obtain();
                                }
                                this.f7586D.addMovement(motionEvent);
                                this.f7593M = 0;
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                } else if (i6 != 3) {
                    if (i6 == 6) {
                        n(motionEvent);
                    }
                }
            }
            this.f7585C = false;
            this.f7590J = -1;
            VelocityTracker velocityTracker = this.f7586D;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f7586D = null;
            }
            if (this.f7603u.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            w(0);
        } else {
            int y6 = (int) motionEvent.getY();
            int x6 = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y6 >= childAt.getTop() - scrollY && y6 < childAt.getBottom() - scrollY && x6 >= childAt.getLeft() && x6 < childAt.getRight()) {
                    this.f7607y = y6;
                    this.f7590J = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker2 = this.f7586D;
                    if (velocityTracker2 == null) {
                        this.f7586D = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    this.f7586D.addMovement(motionEvent);
                    this.f7603u.computeScrollOffset();
                    if (!v(motionEvent) && this.f7603u.isFinished()) {
                        z3 = false;
                    }
                    this.f7585C = z3;
                    u(2, 0);
                }
            }
            if (!v(motionEvent) && this.f7603u.isFinished()) {
                z3 = false;
            }
            this.f7585C = z3;
            VelocityTracker velocityTracker3 = this.f7586D;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                this.f7586D = null;
            }
        }
        return this.f7585C;
    }

    public final void onLayout(boolean z3, int i6, int i7, int i8, int i9) {
        int i10;
        super.onLayout(z3, i6, i7, i8, i9);
        int i11 = 0;
        this.f7608z = false;
        View view = this.f7584B;
        if (view != null && k(view, this)) {
            View view2 = this.f7584B;
            Rect rect = this.f7602t;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int h6 = h(rect);
            if (h6 != 0) {
                scrollBy(0, h6);
            }
        }
        this.f7584B = null;
        if (!this.f7583A) {
            if (this.f7595O != null) {
                scrollTo(getScrollX(), this.f7595O.f4990r);
                this.f7595O = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                i10 = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                i10 = 0;
            }
            int paddingTop = ((i9 - i7) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < i10 && scrollY >= 0) {
                i11 = paddingTop + scrollY > i10 ? i10 - paddingTop : scrollY;
            }
            if (i11 != scrollY) {
                scrollTo(getScrollX(), i11);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f7583A = true;
    }

    public final void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        if (this.E && View.MeasureSpec.getMode(i7) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    public final boolean onNestedFling(View view, float f6, float f7, boolean z3) {
        if (z3) {
            return false;
        }
        dispatchNestedFling(0.0f, f7, true);
        i((int) f7);
        return true;
    }

    public final boolean onNestedPreFling(View view, float f6, float f7) {
        return this.f7597Q.b(f6, f7);
    }

    public final void onNestedPreScroll(View view, int i6, int i7, int[] iArr) {
        this.f7597Q.c(i6, i7, 0, iArr, (int[]) null);
    }

    public final void onNestedScroll(View view, int i6, int i7, int i8, int i9) {
        m(i9, 0, (int[]) null);
    }

    public final void onNestedScrollAccepted(View view, View view2, int i6) {
        a(view, view2, i6, 0);
    }

    public final void onOverScrolled(int i6, int i7, boolean z3, boolean z6) {
        super.scrollTo(i6, i7);
    }

    public final boolean onRequestFocusInDescendants(int i6, Rect rect) {
        View view;
        if (i6 == 2) {
            i6 = 130;
        } else if (i6 == 1) {
            i6 = 33;
        }
        if (rect == null) {
            view = FocusFinder.getInstance().findNextFocus(this, (View) null, i6);
        } else {
            view = FocusFinder.getInstance().findNextFocusFromRect(this, rect, i6);
        }
        if (view != null && l(view, 0, getHeight())) {
            return view.requestFocus(i6, rect);
        }
        return false;
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.getSuperState());
        this.f7595O = gVar;
        requestLayout();
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [android.view.View$BaseSavedState, android.os.Parcelable, Q.g] */
    public final Parcelable onSaveInstanceState() {
        ? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.f4990r = getScrollY();
        return baseSavedState;
    }

    public final void onScrollChanged(int i6, int i7, int i8, int i9) {
        super.onScrollChanged(i6, i7, i8, i9);
    }

    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        View findFocus = findFocus();
        if (findFocus != null && this != findFocus && l(findFocus, 0, i9)) {
            Rect rect = this.f7602t;
            findFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(findFocus, rect);
            int h6 = h(rect);
            if (h6 == 0) {
                return;
            }
            if (this.f7587F) {
                t(0, false, h6);
            } else {
                scrollBy(0, h6);
            }
        }
    }

    public final boolean onStartNestedScroll(View view, View view2, int i6) {
        return f(view, view2, i6, 0);
    }

    public final void onStopNestedScroll(View view) {
        c(view, 0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:46:0x0121  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0137  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x013e  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0142  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0149  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r20) {
        /*
            r19 = this;
            r0 = r19
            r3 = r20
            android.view.VelocityTracker r1 = r0.f7586D
            if (r1 != 0) goto L_0x000e
            android.view.VelocityTracker r1 = android.view.VelocityTracker.obtain()
            r0.f7586D = r1
        L_0x000e:
            int r1 = r3.getActionMasked()
            r2 = 0
            if (r1 != 0) goto L_0x0017
            r0.f7593M = r2
        L_0x0017:
            android.view.MotionEvent r7 = android.view.MotionEvent.obtain(r3)
            int r4 = r0.f7593M
            float r4 = (float) r4
            r5 = 0
            r7.offsetLocation(r5, r4)
            r8 = 1
            r4 = 2
            if (r1 == 0) goto L_0x01ef
            android.widget.EdgeEffect r6 = r0.f7605w
            android.widget.EdgeEffect r9 = r0.f7604v
            r10 = 0
            r11 = -1
            if (r1 == r8) goto L_0x0160
            if (r1 == r4) goto L_0x00a2
            r4 = 3
            if (r1 == r4) goto L_0x0060
            r2 = 5
            if (r1 == r2) goto L_0x004d
            r2 = 6
            if (r1 == r2) goto L_0x003b
            goto L_0x0223
        L_0x003b:
            r19.n(r20)
            int r1 = r0.f7590J
            int r1 = r3.findPointerIndex(r1)
            float r1 = r3.getY(r1)
            int r1 = (int) r1
            r0.f7607y = r1
            goto L_0x0223
        L_0x004d:
            int r1 = r3.getActionIndex()
            float r2 = r3.getY(r1)
            int r2 = (int) r2
            r0.f7607y = r2
            int r1 = r3.getPointerId(r1)
            r0.f7590J = r1
            goto L_0x0223
        L_0x0060:
            boolean r1 = r0.f7585C
            if (r1 == 0) goto L_0x0086
            int r1 = r0.getChildCount()
            if (r1 <= 0) goto L_0x0086
            android.widget.OverScroller r12 = r0.f7603u
            int r13 = r0.getScrollX()
            int r14 = r0.getScrollY()
            int r18 = r0.getScrollRange()
            r15 = 0
            r16 = 0
            r17 = 0
            boolean r1 = r12.springBack(r13, r14, r15, r16, r17, r18)
            if (r1 == 0) goto L_0x0086
            r0.postInvalidateOnAnimation()
        L_0x0086:
            r0.f7590J = r11
            r0.f7585C = r2
            android.view.VelocityTracker r1 = r0.f7586D
            if (r1 == 0) goto L_0x0093
            r1.recycle()
            r0.f7586D = r10
        L_0x0093:
            r0.w(r2)
            android.widget.EdgeEffect r1 = r0.f7604v
            r1.onRelease()
            android.widget.EdgeEffect r1 = r0.f7605w
            r1.onRelease()
            goto L_0x0223
        L_0x00a2:
            int r1 = r0.f7590J
            int r1 = r3.findPointerIndex(r1)
            if (r1 != r11) goto L_0x00c6
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Invalid pointerId="
            r1.<init>(r2)
            int r2 = r0.f7590J
            r1.append(r2)
            java.lang.String r2 = " in onTouchEvent"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "NestedScrollView"
            android.util.Log.e(r2, r1)
            goto L_0x0223
        L_0x00c6:
            float r2 = r3.getY(r1)
            int r10 = (int) r2
            int r2 = r0.f7607y
            int r2 = r2 - r10
            float r4 = r3.getX(r1)
            int r11 = r0.getWidth()
            float r11 = (float) r11
            float r4 = r4 / r11
            float r11 = (float) r2
            int r12 = r0.getHeight()
            float r12 = (float) r12
            float r11 = r11 / r12
            float r12 = x3.u0.j(r9)
            int r12 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r12 == 0) goto L_0x00fa
            float r6 = -r11
            float r4 = x3.u0.x(r9, r6, r4)
            float r4 = -r4
            float r6 = x3.u0.j(r9)
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 != 0) goto L_0x00f8
            r9.onRelease()
        L_0x00f8:
            r5 = r4
            goto L_0x0115
        L_0x00fa:
            float r9 = x3.u0.j(r6)
            int r9 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r9 == 0) goto L_0x0115
            r9 = 1065353216(0x3f800000, float:1.0)
            float r9 = r9 - r4
            float r4 = x3.u0.x(r6, r11, r9)
            float r9 = x3.u0.j(r6)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 != 0) goto L_0x00f8
            r6.onRelease()
            goto L_0x00f8
        L_0x0115:
            int r4 = r0.getHeight()
            float r4 = (float) r4
            float r5 = r5 * r4
            int r4 = java.lang.Math.round(r5)
            if (r4 == 0) goto L_0x0124
            r0.invalidate()
        L_0x0124:
            int r2 = r2 - r4
            boolean r4 = r0.f7585C
            if (r4 != 0) goto L_0x0145
            int r4 = java.lang.Math.abs(r2)
            int r5 = r0.f7588G
            if (r4 <= r5) goto L_0x0145
            android.view.ViewParent r4 = r0.getParent()
            if (r4 == 0) goto L_0x013a
            r4.requestDisallowInterceptTouchEvent(r8)
        L_0x013a:
            r0.f7585C = r8
            if (r2 <= 0) goto L_0x0142
            int r4 = r0.f7588G
            int r2 = r2 - r4
            goto L_0x0145
        L_0x0142:
            int r4 = r0.f7588G
            int r2 = r2 + r4
        L_0x0145:
            boolean r4 = r0.f7585C
            if (r4 == 0) goto L_0x0223
            float r1 = r3.getX(r1)
            int r4 = (int) r1
            r6 = 0
            r1 = r2
            r2 = 1
            r5 = 0
            int r1 = r0.r(r1, r2, r3, r4, r5, r6)
            int r10 = r10 - r1
            r0.f7607y = r10
            int r2 = r0.f7593M
            int r2 = r2 + r1
            r0.f7593M = r2
            goto L_0x0223
        L_0x0160:
            android.view.VelocityTracker r1 = r0.f7586D
            int r3 = r0.I
            float r3 = (float) r3
            r4 = 1000(0x3e8, float:1.401E-42)
            r1.computeCurrentVelocity(r4, r3)
            int r3 = r0.f7590J
            float r1 = r1.getYVelocity(r3)
            int r1 = (int) r1
            int r3 = java.lang.Math.abs(r1)
            int r4 = r0.f7589H
            if (r3 < r4) goto L_0x01b8
            float r3 = x3.u0.j(r9)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L_0x0190
            boolean r3 = r0.s(r9, r1)
            if (r3 == 0) goto L_0x018b
            r9.onAbsorb(r1)
            goto L_0x01d4
        L_0x018b:
            int r1 = -r1
            r0.i(r1)
            goto L_0x01d4
        L_0x0190:
            float r3 = x3.u0.j(r6)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L_0x01a7
            int r1 = -r1
            boolean r3 = r0.s(r6, r1)
            if (r3 == 0) goto L_0x01a3
            r6.onAbsorb(r1)
            goto L_0x01d4
        L_0x01a3:
            r0.i(r1)
            goto L_0x01d4
        L_0x01a7:
            int r1 = -r1
            float r3 = (float) r1
            N.l r4 = r0.f7597Q
            boolean r4 = r4.b(r5, r3)
            if (r4 != 0) goto L_0x01d4
            r0.dispatchNestedFling(r5, r3, r8)
            r0.i(r1)
            goto L_0x01d4
        L_0x01b8:
            android.widget.OverScroller r12 = r0.f7603u
            int r13 = r0.getScrollX()
            int r14 = r0.getScrollY()
            int r18 = r0.getScrollRange()
            r15 = 0
            r16 = 0
            r17 = 0
            boolean r1 = r12.springBack(r13, r14, r15, r16, r17, r18)
            if (r1 == 0) goto L_0x01d4
            r0.postInvalidateOnAnimation()
        L_0x01d4:
            r0.f7590J = r11
            r0.f7585C = r2
            android.view.VelocityTracker r1 = r0.f7586D
            if (r1 == 0) goto L_0x01e1
            r1.recycle()
            r0.f7586D = r10
        L_0x01e1:
            r0.w(r2)
            android.widget.EdgeEffect r1 = r0.f7604v
            r1.onRelease()
            android.widget.EdgeEffect r1 = r0.f7605w
            r1.onRelease()
            goto L_0x0223
        L_0x01ef:
            int r1 = r0.getChildCount()
            if (r1 != 0) goto L_0x01f6
            return r2
        L_0x01f6:
            boolean r1 = r0.f7585C
            if (r1 == 0) goto L_0x0203
            android.view.ViewParent r1 = r0.getParent()
            if (r1 == 0) goto L_0x0203
            r1.requestDisallowInterceptTouchEvent(r8)
        L_0x0203:
            android.widget.OverScroller r1 = r0.f7603u
            boolean r1 = r1.isFinished()
            if (r1 != 0) goto L_0x0213
            android.widget.OverScroller r1 = r0.f7603u
            r1.abortAnimation()
            r0.w(r8)
        L_0x0213:
            float r1 = r3.getY()
            int r1 = (int) r1
            int r3 = r3.getPointerId(r2)
            r0.f7607y = r1
            r0.f7590J = r3
            r0.u(r4, r2)
        L_0x0223:
            android.view.VelocityTracker r1 = r0.f7586D
            if (r1 == 0) goto L_0x022a
            r1.addMovement(r7)
        L_0x022a:
            r7.recycle()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p(int i6) {
        boolean z3;
        if (i6 == 130) {
            z3 = true;
        } else {
            z3 = false;
        }
        int height = getHeight();
        Rect rect = this.f7602t;
        if (z3) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            int scrollY = getScrollY() - height;
            rect.top = scrollY;
            if (scrollY < 0) {
                rect.top = 0;
            }
        }
        int i7 = rect.top;
        int i8 = height + i7;
        rect.bottom = i8;
        q(i6, i7, i8);
    }

    public final boolean q(int i6, int i7, int i8) {
        boolean z3;
        View view;
        boolean z6;
        int i9;
        boolean z7;
        boolean z8;
        int i10 = i6;
        int i11 = i7;
        int i12 = i8;
        int height = getHeight();
        int scrollY = getScrollY();
        int i13 = height + scrollY;
        if (i10 == 33) {
            z3 = true;
        } else {
            z3 = false;
        }
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view2 = null;
        boolean z9 = false;
        for (int i14 = 0; i14 < size; i14++) {
            View view3 = focusables.get(i14);
            int top = view3.getTop();
            int bottom = view3.getBottom();
            if (i11 < bottom && top < i12) {
                if (i11 >= top || bottom >= i12) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                if (view2 == null) {
                    view2 = view3;
                    z9 = z7;
                } else {
                    if ((!z3 || top >= view2.getTop()) && (z3 || bottom <= view2.getBottom())) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    if (z9) {
                        if (z7) {
                            if (!z8) {
                            }
                        }
                    } else if (z7) {
                        view2 = view3;
                        z9 = true;
                    } else if (!z8) {
                    }
                    view2 = view3;
                }
            }
        }
        if (view2 == null) {
            view = this;
        } else {
            view = view2;
        }
        if (i11 < scrollY || i12 > i13) {
            if (z3) {
                i9 = i11 - scrollY;
            } else {
                i9 = i12 - i13;
            }
            r(i9, -1, (MotionEvent) null, 0, 1, true);
            z6 = true;
        } else {
            z6 = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i10);
        }
        return z6;
    }

    /* JADX WARNING: Removed duplicated region for block: B:48:0x0113  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0116  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0127  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int r(int r21, int r22, android.view.MotionEvent r23, int r24, int r25, boolean r26) {
        /*
            r20 = this;
            r0 = r20
            r1 = r22
            r2 = r24
            r9 = r25
            r11 = 1
            if (r9 != r11) goto L_0x000f
            r3 = 2
            r0.u(r3, r9)
        L_0x000f:
            int[] r7 = r0.f7592L
            int[] r8 = r0.f7591K
            N.l r3 = r0.f7597Q
            r4 = 0
            r5 = r21
            r6 = r9
            boolean r3 = r3.c(r4, r5, r6, r7, r8)
            r12 = 0
            int[] r10 = r0.f7592L
            int[] r13 = r0.f7591K
            if (r3 == 0) goto L_0x002d
            r3 = r10[r11]
            int r3 = r21 - r3
            r4 = r13[r11]
            r14 = r3
            r15 = r4
            goto L_0x0030
        L_0x002d:
            r14 = r21
            r15 = r12
        L_0x0030:
            int r3 = r0.getScrollY()
            int r4 = r0.getScrollRange()
            int r5 = r0.getOverScrollMode()
            if (r5 == 0) goto L_0x0046
            if (r5 != r11) goto L_0x004b
            int r5 = r0.getScrollRange()
            if (r5 <= 0) goto L_0x004b
        L_0x0046:
            if (r26 != 0) goto L_0x004b
            r16 = r11
            goto L_0x004d
        L_0x004b:
            r16 = r12
        L_0x004d:
            boolean r5 = r0.o(r14, r12, r3, r4)
            if (r5 == 0) goto L_0x005e
            N.l r5 = r0.f7597Q
            boolean r5 = r5.f(r9)
            if (r5 != 0) goto L_0x005e
            r17 = r11
            goto L_0x0060
        L_0x005e:
            r17 = r12
        L_0x0060:
            int r5 = r0.getScrollY()
            int r5 = r5 - r3
            if (r23 == 0) goto L_0x007a
            if (r5 == 0) goto L_0x007a
            N.s r6 = r0.getScrollFeedbackProvider()
            int r7 = r23.getDeviceId()
            int r8 = r23.getSource()
            N.r r6 = r6.f3333a
            r6.k(r7, r8, r1, r5)
        L_0x007a:
            int r7 = r14 - r5
            r10[r11] = r12
            r6 = r4
            r4 = 0
            r8 = r6
            r6 = 0
            r18 = r3
            N.l r3 = r0.f7597Q
            r19 = r8
            int[] r8 = r0.f7591K
            r12 = r19
            r3.d(r4, r5, r6, r7, r8, r9, r10)
            r3 = r13[r11]
            int r15 = r15 + r3
            r3 = r10[r11]
            int r14 = r14 - r3
            int r3 = r18 + r14
            android.widget.EdgeEffect r4 = r0.f7605w
            android.widget.EdgeEffect r5 = r0.f7604v
            if (r3 >= 0) goto L_0x00cf
            if (r16 == 0) goto L_0x00cd
            int r3 = -r14
            float r3 = (float) r3
            int r6 = r0.getHeight()
            float r6 = (float) r6
            float r3 = r3 / r6
            float r2 = (float) r2
            int r6 = r0.getWidth()
            float r6 = (float) r6
            float r2 = r2 / r6
            x3.u0.x(r5, r3, r2)
            if (r23 == 0) goto L_0x00c4
            N.s r2 = r0.getScrollFeedbackProvider()
            int r3 = r23.getDeviceId()
            int r6 = r23.getSource()
            N.r r2 = r2.f3333a
            r2.c(r3, r6, r1, r11)
        L_0x00c4:
            boolean r1 = r4.isFinished()
            if (r1 != 0) goto L_0x00cd
            r4.onRelease()
        L_0x00cd:
            r7 = 0
            goto L_0x0106
        L_0x00cf:
            if (r3 <= r12) goto L_0x00cd
            if (r16 == 0) goto L_0x00cd
            float r3 = (float) r14
            int r6 = r0.getHeight()
            float r6 = (float) r6
            float r3 = r3 / r6
            float r2 = (float) r2
            int r6 = r0.getWidth()
            float r6 = (float) r6
            float r2 = r2 / r6
            r6 = 1065353216(0x3f800000, float:1.0)
            float r6 = r6 - r2
            x3.u0.x(r4, r3, r6)
            if (r23 == 0) goto L_0x00fc
            N.s r2 = r0.getScrollFeedbackProvider()
            int r3 = r23.getDeviceId()
            int r6 = r23.getSource()
            N.r r2 = r2.f3333a
            r7 = 0
            r2.c(r3, r6, r1, r7)
            goto L_0x00fd
        L_0x00fc:
            r7 = 0
        L_0x00fd:
            boolean r1 = r5.isFinished()
            if (r1 != 0) goto L_0x0106
            r5.onRelease()
        L_0x0106:
            boolean r1 = r5.isFinished()
            if (r1 == 0) goto L_0x0116
            boolean r1 = r4.isFinished()
            if (r1 != 0) goto L_0x0113
            goto L_0x0116
        L_0x0113:
            r12 = r17
            goto L_0x011a
        L_0x0116:
            r0.postInvalidateOnAnimation()
            r12 = r7
        L_0x011a:
            if (r12 == 0) goto L_0x0125
            if (r9 != 0) goto L_0x0125
            android.view.VelocityTracker r1 = r0.f7586D
            if (r1 == 0) goto L_0x0125
            r1.clear()
        L_0x0125:
            if (r9 != r11) goto L_0x0130
            r0.w(r9)
            r5.onRelease()
            r4.onRelease()
        L_0x0130:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.r(int, int, android.view.MotionEvent, int, int, boolean):int");
    }

    public final void requestChildFocus(View view, View view2) {
        if (!this.f7608z) {
            Rect rect = this.f7602t;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int h6 = h(rect);
            if (h6 != 0) {
                scrollBy(0, h6);
            }
        } else {
            this.f7584B = view2;
        }
        super.requestChildFocus(view, view2);
    }

    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z3) {
        boolean z6;
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int h6 = h(rect);
        if (h6 != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            if (z3) {
                scrollBy(0, h6);
                return z6;
            }
            t(0, false, h6);
        }
        return z6;
    }

    public final void requestDisallowInterceptTouchEvent(boolean z3) {
        VelocityTracker velocityTracker;
        if (z3 && (velocityTracker = this.f7586D) != null) {
            velocityTracker.recycle();
            this.f7586D = null;
        }
        super.requestDisallowInterceptTouchEvent(z3);
    }

    public final void requestLayout() {
        this.f7608z = true;
        super.requestLayout();
    }

    public final boolean s(EdgeEffect edgeEffect, int i6) {
        if (i6 > 0) {
            return true;
        }
        float j = u0.j(edgeEffect) * ((float) getHeight());
        float f6 = this.f7600r * 0.015f;
        double log = Math.log((double) ((((float) Math.abs(-i6)) * 0.35f) / f6));
        double d6 = (double) f7581T;
        if (((float) (Math.exp((d6 / (d6 - 1.0d)) * log) * ((double) f6))) < j) {
            return true;
        }
        return false;
    }

    public final void scrollTo(int i6, int i7) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i6 < 0) {
                i6 = 0;
            } else if (width + i6 > width2) {
                i6 = width2 - width;
            }
            if (height >= height2 || i7 < 0) {
                i7 = 0;
            } else if (height + i7 > height2) {
                i7 = height2 - height;
            }
            if (i6 != getScrollX() || i7 != getScrollY()) {
                super.scrollTo(i6, i7);
            }
        }
    }

    public void setFillViewport(boolean z3) {
        if (z3 != this.E) {
            this.E = z3;
            requestLayout();
        }
    }

    public void setNestedScrollingEnabled(boolean z3) {
        C0214l lVar = this.f7597Q;
        if (lVar.f3324d) {
            Field field = H.f3262a;
            A.h(lVar.f3323c);
        }
        lVar.f3324d = z3;
    }

    public void setSmoothScrollingEnabled(boolean z3) {
        this.f7587F = z3;
    }

    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    public final boolean startNestedScroll(int i6) {
        return this.f7597Q.g(i6, 0);
    }

    public final void stopNestedScroll() {
        w(0);
    }

    public final void t(int i6, boolean z3, int i7) {
        if (getChildCount() != 0) {
            if (AnimationUtils.currentAnimationTimeMillis() - this.f7601s > 250) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int scrollY = getScrollY();
                OverScroller overScroller = this.f7603u;
                int scrollX = getScrollX();
                overScroller.startScroll(scrollX, scrollY, 0, Math.max(0, Math.min(i7 + scrollY, Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom())))) - scrollY, 250);
                if (z3) {
                    u(2, 1);
                } else {
                    w(1);
                }
                this.f7594N = getScrollY();
                postInvalidateOnAnimation();
            } else {
                if (!this.f7603u.isFinished()) {
                    this.f7603u.abortAnimation();
                    w(1);
                }
                scrollBy(i6, i7);
            }
            this.f7601s = AnimationUtils.currentAnimationTimeMillis();
        }
    }

    public final void u(int i6, int i7) {
        this.f7597Q.g(2, i7);
    }

    public final boolean v(MotionEvent motionEvent) {
        boolean z3;
        EdgeEffect edgeEffect = this.f7604v;
        if (u0.j(edgeEffect) != 0.0f) {
            u0.x(edgeEffect, 0.0f, motionEvent.getX() / ((float) getWidth()));
            z3 = true;
        } else {
            z3 = false;
        }
        EdgeEffect edgeEffect2 = this.f7605w;
        if (u0.j(edgeEffect2) == 0.0f) {
            return z3;
        }
        u0.x(edgeEffect2, 0.0f, 1.0f - (motionEvent.getX() / ((float) getWidth())));
        return true;
    }

    public final void w(int i6) {
        this.f7597Q.h(i6);
    }

    public final void addView(View view, int i6) {
        if (getChildCount() <= 0) {
            super.addView(view, i6);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public final void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i6, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public void setOnScrollChangeListener(f fVar) {
    }
}
