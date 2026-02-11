package n;

import N.H;
import Y0.V;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import i.a;

/* renamed from: n.X  reason: case insensitive filesystem */
public abstract class C2438X extends ViewGroup {

    /* renamed from: A  reason: collision with root package name */
    public int[] f20669A;

    /* renamed from: B  reason: collision with root package name */
    public Drawable f20670B;

    /* renamed from: C  reason: collision with root package name */
    public int f20671C;

    /* renamed from: D  reason: collision with root package name */
    public int f20672D;
    public int E;

    /* renamed from: F  reason: collision with root package name */
    public int f20673F;

    /* renamed from: r  reason: collision with root package name */
    public boolean f20674r = true;

    /* renamed from: s  reason: collision with root package name */
    public int f20675s = -1;

    /* renamed from: t  reason: collision with root package name */
    public int f20676t = 0;

    /* renamed from: u  reason: collision with root package name */
    public int f20677u;

    /* renamed from: v  reason: collision with root package name */
    public int f20678v = 8388659;

    /* renamed from: w  reason: collision with root package name */
    public int f20679w;

    /* renamed from: x  reason: collision with root package name */
    public float f20680x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f20681y;

    /* renamed from: z  reason: collision with root package name */
    public int[] f20682z;

    public C2438X(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        int[] iArr = a.j;
        V x6 = V.x(context, attributeSet, iArr, i6);
        H.d(this, context, iArr, attributeSet, (TypedArray) x6.f6798t, i6);
        TypedArray typedArray = (TypedArray) x6.f6798t;
        int i7 = typedArray.getInt(1, -1);
        if (i7 >= 0) {
            setOrientation(i7);
        }
        int i8 = typedArray.getInt(0, -1);
        if (i8 >= 0) {
            setGravity(i8);
        }
        boolean z3 = typedArray.getBoolean(2, true);
        if (!z3) {
            setBaselineAligned(z3);
        }
        this.f20680x = typedArray.getFloat(4, -1.0f);
        this.f20675s = typedArray.getInt(3, -1);
        this.f20681y = typedArray.getBoolean(7, false);
        setDividerDrawable(x6.p(5));
        this.E = typedArray.getInt(8, 0);
        this.f20673F = typedArray.getDimensionPixelSize(6, 0);
        x6.z();
    }

    public final void b(Canvas canvas, int i6) {
        this.f20670B.setBounds(getPaddingLeft() + this.f20673F, i6, (getWidth() - getPaddingRight()) - this.f20673F, this.f20672D + i6);
        this.f20670B.draw(canvas);
    }

    public final void c(Canvas canvas, int i6) {
        this.f20670B.setBounds(i6, getPaddingTop() + this.f20673F, this.f20671C + i6, (getHeight() - getPaddingBottom()) - this.f20673F);
        this.f20670B.draw(canvas);
    }

    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C2437W;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [n.W, android.widget.LinearLayout$LayoutParams] */
    /* JADX WARNING: type inference failed for: r0v3, types: [n.W, android.widget.LinearLayout$LayoutParams] */
    /* renamed from: d */
    public C2437W generateDefaultLayoutParams() {
        int i6 = this.f20677u;
        if (i6 == 0) {
            return new LinearLayout.LayoutParams(-2, -2);
        }
        if (i6 == 1) {
            return new LinearLayout.LayoutParams(-1, -2);
        }
        return null;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [n.W, android.widget.LinearLayout$LayoutParams] */
    /* renamed from: e */
    public C2437W generateLayoutParams(AttributeSet attributeSet) {
        return new LinearLayout.LayoutParams(getContext(), attributeSet);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [n.W, android.widget.LinearLayout$LayoutParams] */
    /* renamed from: f */
    public C2437W generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LinearLayout.LayoutParams(layoutParams);
    }

    public final boolean g(int i6) {
        if (i6 == 0) {
            if ((this.E & 1) != 0) {
                return true;
            }
            return false;
        } else if (i6 != getChildCount()) {
            if ((this.E & 2) != 0) {
                for (int i7 = i6 - 1; i7 >= 0; i7--) {
                    if (getChildAt(i7).getVisibility() != 8) {
                        return true;
                    }
                }
            }
            return false;
        } else if ((this.E & 4) != 0) {
            return true;
        } else {
            return false;
        }
    }

    public int getBaseline() {
        int i6;
        if (this.f20675s < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i7 = this.f20675s;
        if (childCount > i7) {
            View childAt = getChildAt(i7);
            int baseline = childAt.getBaseline();
            if (baseline != -1) {
                int i8 = this.f20676t;
                if (this.f20677u == 1 && (i6 = this.f20678v & 112) != 48) {
                    if (i6 == 16) {
                        i8 += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f20679w) / 2;
                    } else if (i6 == 80) {
                        i8 = ((getBottom() - getTop()) - getPaddingBottom()) - this.f20679w;
                    }
                }
                return i8 + ((C2437W) childAt.getLayoutParams()).topMargin + baseline;
            } else if (this.f20675s == 0) {
                return -1;
            } else {
                throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
            }
        } else {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
    }

    public int getBaselineAlignedChildIndex() {
        return this.f20675s;
    }

    public Drawable getDividerDrawable() {
        return this.f20670B;
    }

    public int getDividerPadding() {
        return this.f20673F;
    }

    public int getDividerWidth() {
        return this.f20671C;
    }

    public int getGravity() {
        return this.f20678v;
    }

    public int getOrientation() {
        return this.f20677u;
    }

    public int getShowDividers() {
        return this.E;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f20680x;
    }

    public final void onDraw(Canvas canvas) {
        int i6;
        int left;
        int i7;
        int i8;
        int i9;
        if (this.f20670B != null) {
            int i10 = 0;
            if (this.f20677u == 1) {
                int virtualChildCount = getVirtualChildCount();
                while (i10 < virtualChildCount) {
                    View childAt = getChildAt(i10);
                    if (!(childAt == null || childAt.getVisibility() == 8 || !g(i10))) {
                        b(canvas, (childAt.getTop() - ((C2437W) childAt.getLayoutParams()).topMargin) - this.f20672D);
                    }
                    i10++;
                }
                if (g(virtualChildCount)) {
                    View childAt2 = getChildAt(virtualChildCount - 1);
                    if (childAt2 == null) {
                        i9 = (getHeight() - getPaddingBottom()) - this.f20672D;
                    } else {
                        i9 = childAt2.getBottom() + ((C2437W) childAt2.getLayoutParams()).bottomMargin;
                    }
                    b(canvas, i9);
                    return;
                }
                return;
            }
            int virtualChildCount2 = getVirtualChildCount();
            boolean a6 = T0.a(this);
            while (i10 < virtualChildCount2) {
                View childAt3 = getChildAt(i10);
                if (!(childAt3 == null || childAt3.getVisibility() == 8 || !g(i10))) {
                    C2437W w6 = (C2437W) childAt3.getLayoutParams();
                    if (a6) {
                        i8 = childAt3.getRight() + w6.rightMargin;
                    } else {
                        i8 = (childAt3.getLeft() - w6.leftMargin) - this.f20671C;
                    }
                    c(canvas, i8);
                }
                i10++;
            }
            if (g(virtualChildCount2)) {
                View childAt4 = getChildAt(virtualChildCount2 - 1);
                if (childAt4 != null) {
                    C2437W w7 = (C2437W) childAt4.getLayoutParams();
                    if (a6) {
                        left = childAt4.getLeft() - w7.leftMargin;
                        i7 = this.f20671C;
                    } else {
                        i6 = childAt4.getRight() + w7.rightMargin;
                        c(canvas, i6);
                    }
                } else if (a6) {
                    i6 = getPaddingLeft();
                    c(canvas, i6);
                } else {
                    left = getWidth() - getPaddingRight();
                    i7 = this.f20671C;
                }
                i6 = left - i7;
                c(canvas, i6);
            }
        }
    }

    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0156  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x015f  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x018d  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x01a0  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x01a5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onLayout(boolean r23, int r24, int r25, int r26, int r27) {
        /*
            r22 = this;
            r0 = r22
            int r1 = r0.f20677u
            r2 = 5
            r3 = 8
            r5 = 80
            r6 = 2
            r7 = 16
            r8 = 8388615(0x800007, float:1.1754953E-38)
            r9 = 1
            if (r1 != r9) goto L_0x00b6
            int r1 = r0.getPaddingLeft()
            int r10 = r26 - r24
            int r11 = r0.getPaddingRight()
            int r11 = r10 - r11
            int r10 = r10 - r1
            int r12 = r0.getPaddingRight()
            int r10 = r10 - r12
            int r12 = r0.getVirtualChildCount()
            int r13 = r0.f20678v
            r14 = r13 & 112(0x70, float:1.57E-43)
            r8 = r8 & r13
            if (r14 == r7) goto L_0x0042
            if (r14 == r5) goto L_0x0036
            int r5 = r0.getPaddingTop()
            goto L_0x004d
        L_0x0036:
            int r5 = r0.getPaddingTop()
            int r5 = r5 + r27
            int r5 = r5 - r25
            int r7 = r0.f20679w
            int r5 = r5 - r7
            goto L_0x004d
        L_0x0042:
            int r5 = r0.getPaddingTop()
            int r7 = r27 - r25
            int r13 = r0.f20679w
            int r7 = r7 - r13
            int r7 = r7 / r6
            int r5 = r5 + r7
        L_0x004d:
            r4 = 0
        L_0x004e:
            if (r4 >= r12) goto L_0x01c8
            android.view.View r7 = r0.getChildAt(r4)
            if (r7 != 0) goto L_0x0059
        L_0x0056:
            r23 = r6
            goto L_0x00b0
        L_0x0059:
            int r13 = r7.getVisibility()
            if (r13 == r3) goto L_0x0056
            int r13 = r7.getMeasuredWidth()
            int r14 = r7.getMeasuredHeight()
            android.view.ViewGroup$LayoutParams r15 = r7.getLayoutParams()
            n.W r15 = (n.C2437W) r15
            r23 = r6
            int r6 = r15.gravity
            if (r6 >= 0) goto L_0x0074
            r6 = r8
        L_0x0074:
            java.lang.reflect.Field r16 = N.H.f3262a
            int r3 = r0.getLayoutDirection()
            int r3 = android.view.Gravity.getAbsoluteGravity(r6, r3)
            r3 = r3 & 7
            if (r3 == r9) goto L_0x008e
            if (r3 == r2) goto L_0x0088
            int r3 = r15.leftMargin
            int r3 = r3 + r1
            goto L_0x0099
        L_0x0088:
            int r3 = r11 - r13
            int r6 = r15.rightMargin
        L_0x008c:
            int r3 = r3 - r6
            goto L_0x0099
        L_0x008e:
            int r3 = r10 - r13
            int r3 = r3 / 2
            int r3 = r3 + r1
            int r6 = r15.leftMargin
            int r3 = r3 + r6
            int r6 = r15.rightMargin
            goto L_0x008c
        L_0x0099:
            boolean r6 = r0.g(r4)
            if (r6 == 0) goto L_0x00a2
            int r6 = r0.f20672D
            int r5 = r5 + r6
        L_0x00a2:
            int r6 = r15.topMargin
            int r5 = r5 + r6
            int r13 = r13 + r3
            int r6 = r5 + r14
            r7.layout(r3, r5, r13, r6)
            int r3 = r15.bottomMargin
            int r14 = r14 + r3
            int r14 = r14 + r5
            r5 = r14
        L_0x00b0:
            int r4 = r4 + r9
            r6 = r23
            r3 = 8
            goto L_0x004e
        L_0x00b6:
            r23 = r6
            boolean r1 = n.T0.a(r0)
            int r3 = r0.getPaddingTop()
            int r6 = r27 - r25
            int r10 = r0.getPaddingBottom()
            int r10 = r6 - r10
            int r6 = r6 - r3
            int r11 = r0.getPaddingBottom()
            int r6 = r6 - r11
            int r11 = r0.getVirtualChildCount()
            int r12 = r0.f20678v
            r8 = r8 & r12
            r12 = r12 & 112(0x70, float:1.57E-43)
            boolean r13 = r0.f20674r
            int[] r14 = r0.f20682z
            int[] r15 = r0.f20669A
            java.lang.reflect.Field r17 = N.H.f3262a
            int r4 = r0.getLayoutDirection()
            int r4 = android.view.Gravity.getAbsoluteGravity(r8, r4)
            if (r4 == r9) goto L_0x00fc
            if (r4 == r2) goto L_0x00f0
            int r2 = r0.getPaddingLeft()
            goto L_0x0108
        L_0x00f0:
            int r2 = r0.getPaddingLeft()
            int r2 = r2 + r26
            int r2 = r2 - r24
            int r4 = r0.f20679w
            int r2 = r2 - r4
            goto L_0x0108
        L_0x00fc:
            int r2 = r0.getPaddingLeft()
            int r4 = r26 - r24
            int r8 = r0.f20679w
            int r4 = r4 - r8
            int r4 = r4 / 2
            int r2 = r2 + r4
        L_0x0108:
            if (r1 == 0) goto L_0x010e
            int r1 = r11 + -1
            r8 = -1
            goto L_0x0110
        L_0x010e:
            r8 = r9
            r1 = 0
        L_0x0110:
            r17 = r9
            r9 = 0
        L_0x0113:
            if (r9 >= r11) goto L_0x01c8
            int r18 = r8 * r9
            int r5 = r18 + r1
            android.view.View r7 = r0.getChildAt(r5)
            if (r7 != 0) goto L_0x0125
            r25 = r1
        L_0x0121:
            r19 = r3
            goto L_0x01bc
        L_0x0125:
            int r4 = r7.getVisibility()
            r25 = r1
            r1 = 8
            if (r4 == r1) goto L_0x01b8
            int r4 = r7.getMeasuredWidth()
            int r16 = r7.getMeasuredHeight()
            android.view.ViewGroup$LayoutParams r19 = r7.getLayoutParams()
            r1 = r19
            n.W r1 = (n.C2437W) r1
            r27 = r2
            if (r13 == 0) goto L_0x014f
            int r2 = r1.height
            r19 = r3
            r3 = -1
            if (r2 == r3) goto L_0x0151
            int r3 = r7.getBaseline()
            goto L_0x0152
        L_0x014f:
            r19 = r3
        L_0x0151:
            r3 = -1
        L_0x0152:
            int r2 = r1.gravity
            if (r2 >= 0) goto L_0x0157
            r2 = r12
        L_0x0157:
            r2 = r2 & 112(0x70, float:1.57E-43)
            r20 = r4
            r4 = 16
            if (r2 == r4) goto L_0x018d
            r4 = 48
            if (r2 == r4) goto L_0x017f
            r4 = 80
            if (r2 == r4) goto L_0x016b
            r2 = r19
            r4 = -1
            goto L_0x019a
        L_0x016b:
            int r2 = r10 - r16
            int r4 = r1.bottomMargin
            int r2 = r2 - r4
            r4 = -1
            if (r3 == r4) goto L_0x019a
            int r21 = r7.getMeasuredHeight()
            int r21 = r21 - r3
            r3 = r15[r23]
            int r3 = r3 - r21
        L_0x017d:
            int r2 = r2 - r3
            goto L_0x019a
        L_0x017f:
            r4 = -1
            int r2 = r1.topMargin
            int r2 = r19 + r2
            if (r3 == r4) goto L_0x019a
            r21 = r14[r17]
            int r21 = r21 - r3
            int r2 = r21 + r2
            goto L_0x019a
        L_0x018d:
            r4 = -1
            int r2 = r6 - r16
            int r2 = r2 / 2
            int r2 = r2 + r19
            int r3 = r1.topMargin
            int r2 = r2 + r3
            int r3 = r1.bottomMargin
            goto L_0x017d
        L_0x019a:
            boolean r3 = r0.g(r5)
            if (r3 == 0) goto L_0x01a5
            int r3 = r0.f20671C
            int r3 = r27 + r3
            goto L_0x01a7
        L_0x01a5:
            r3 = r27
        L_0x01a7:
            int r5 = r1.leftMargin
            int r3 = r3 + r5
            int r5 = r3 + r20
            int r4 = r2 + r16
            r7.layout(r3, r2, r5, r4)
            int r1 = r1.rightMargin
            int r4 = r20 + r1
            int r4 = r4 + r3
            r2 = r4
            goto L_0x01bc
        L_0x01b8:
            r27 = r2
            goto L_0x0121
        L_0x01bc:
            int r9 = r9 + 1
            r1 = r25
            r3 = r19
            r5 = 80
            r7 = 16
            goto L_0x0113
        L_0x01c8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n.C2438X.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:216:0x04df  */
    /* JADX WARNING: Removed duplicated region for block: B:217:0x04e4  */
    /* JADX WARNING: Removed duplicated region for block: B:220:0x04f9  */
    /* JADX WARNING: Removed duplicated region for block: B:226:0x0527  */
    /* JADX WARNING: Removed duplicated region for block: B:231:0x0534  */
    /* JADX WARNING: Removed duplicated region for block: B:232:0x0537  */
    /* JADX WARNING: Removed duplicated region for block: B:235:0x053e  */
    /* JADX WARNING: Removed duplicated region for block: B:238:0x0548  */
    /* JADX WARNING: Removed duplicated region for block: B:342:0x077b  */
    /* JADX WARNING: Removed duplicated region for block: B:346:0x079d  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x013f  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0148  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onMeasure(int r39, int r40) {
        /*
            r38 = this;
            r0 = r38
            int r1 = r0.f20677u
            r7 = -2
            r8 = 1073741824(0x40000000, float:2.0)
            r9 = 8
            r13 = 0
            r14 = 1
            if (r1 != r14) goto L_0x0350
            r0.f20679w = r13
            int r15 = r0.getVirtualChildCount()
            int r1 = android.view.View.MeasureSpec.getMode(r39)
            int r2 = android.view.View.MeasureSpec.getMode(r40)
            int r3 = r0.f20675s
            boolean r4 = r0.f20681y
            r5 = r13
            r6 = r5
            r12 = r6
            r19 = r12
            r22 = r19
            r23 = r22
            r20 = r14
            r24 = r20
            r16 = 0
            r17 = 16777215(0xffffff, float:2.3509886E-38)
            r18 = 0
            r14 = r23
        L_0x0035:
            if (r5 >= r15) goto L_0x0162
            r25 = r1
            android.view.View r1 = r0.getChildAt(r5)
            if (r1 != 0) goto L_0x0051
            int r1 = r0.f20679w
            r0.f20679w = r1
        L_0x0043:
            r29 = r2
            r7 = r3
            r28 = r4
            r11 = r5
            r10 = r25
            r2 = r39
            r4 = r40
            goto L_0x0153
        L_0x0051:
            int r10 = r1.getVisibility()
            if (r10 != r9) goto L_0x0058
            goto L_0x0043
        L_0x0058:
            boolean r10 = r0.g(r5)
            if (r10 == 0) goto L_0x0065
            int r10 = r0.f20679w
            int r9 = r0.f20672D
            int r10 = r10 + r9
            r0.f20679w = r10
        L_0x0065:
            android.view.ViewGroup$LayoutParams r9 = r1.getLayoutParams()
            n.W r9 = (n.C2437W) r9
            float r10 = r9.weight
            float r16 = r16 + r10
            if (r2 != r8) goto L_0x0098
            int r8 = r9.height
            if (r8 != 0) goto L_0x0098
            int r8 = (r10 > r18 ? 1 : (r10 == r18 ? 0 : -1))
            if (r8 <= 0) goto L_0x0098
            int r8 = r0.f20679w
            int r10 = r9.topMargin
            int r10 = r10 + r8
            int r11 = r9.bottomMargin
            int r10 = r10 + r11
            int r8 = java.lang.Math.max(r8, r10)
            r0.f20679w = r8
            r30 = r1
            r29 = r2
            r7 = r3
            r28 = r4
            r11 = r5
            r19 = r20
            r10 = r25
            r2 = r39
            r4 = r40
            goto L_0x00e6
        L_0x0098:
            int r8 = r9.height
            if (r8 != 0) goto L_0x00a4
            int r8 = (r10 > r18 ? 1 : (r10 == r18 ? 0 : -1))
            if (r8 <= 0) goto L_0x00a4
            r9.height = r7
            r8 = 0
            goto L_0x00a6
        L_0x00a4:
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
        L_0x00a6:
            int r10 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r10 != 0) goto L_0x00b1
            int r10 = r0.f20679w
            r11 = r10
            r10 = r5
            r5 = r11
        L_0x00af:
            r11 = r3
            goto L_0x00b4
        L_0x00b1:
            r10 = r5
            r5 = 0
            goto L_0x00af
        L_0x00b4:
            r3 = 0
            r29 = r2
            r28 = r4
            r7 = r11
            r2 = r39
            r4 = r40
            r11 = r10
            r10 = r25
            r0.measureChildWithMargins(r1, r2, r3, r4, r5)
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r8 == r3) goto L_0x00ca
            r9.height = r8
        L_0x00ca:
            int r3 = r1.getMeasuredHeight()
            int r5 = r0.f20679w
            int r8 = r5 + r3
            r30 = r1
            int r1 = r9.topMargin
            int r8 = r8 + r1
            int r1 = r9.bottomMargin
            int r8 = r8 + r1
            int r1 = java.lang.Math.max(r5, r8)
            r0.f20679w = r1
            if (r28 == 0) goto L_0x00e6
            int r14 = java.lang.Math.max(r3, r14)
        L_0x00e6:
            if (r7 < 0) goto L_0x00f0
            int r5 = r11 + 1
            if (r7 != r5) goto L_0x00f0
            int r1 = r0.f20679w
            r0.f20676t = r1
        L_0x00f0:
            if (r11 >= r7) goto L_0x00f8
            float r1 = r9.weight
            int r1 = (r1 > r18 ? 1 : (r1 == r18 ? 0 : -1))
            if (r1 > 0) goto L_0x00fb
        L_0x00f8:
            r1 = 1073741824(0x40000000, float:2.0)
            goto L_0x0103
        L_0x00fb:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex."
            r1.<init>(r2)
            throw r1
        L_0x0103:
            if (r10 == r1) goto L_0x010f
            int r1 = r9.width
            r3 = -1
            if (r1 != r3) goto L_0x010f
            r1 = r20
            r23 = r1
            goto L_0x0110
        L_0x010f:
            r1 = 0
        L_0x0110:
            int r3 = r9.leftMargin
            int r5 = r9.rightMargin
            int r3 = r3 + r5
            int r5 = r30.getMeasuredWidth()
            int r5 = r5 + r3
            int r8 = java.lang.Math.max(r13, r5)
            int r13 = r30.getMeasuredState()
            r30 = r1
            r1 = r22
            int r1 = android.view.View.combineMeasuredStates(r1, r13)
            if (r24 == 0) goto L_0x0136
            int r13 = r9.width
            r22 = r1
            r1 = -1
            if (r13 != r1) goto L_0x0138
            r1 = r20
            goto L_0x0139
        L_0x0136:
            r22 = r1
        L_0x0138:
            r1 = 0
        L_0x0139:
            float r9 = r9.weight
            int r9 = (r9 > r18 ? 1 : (r9 == r18 ? 0 : -1))
            if (r9 <= 0) goto L_0x0148
            if (r30 == 0) goto L_0x0142
            goto L_0x0143
        L_0x0142:
            r3 = r5
        L_0x0143:
            int r12 = java.lang.Math.max(r12, r3)
            goto L_0x0150
        L_0x0148:
            if (r30 == 0) goto L_0x014b
            goto L_0x014c
        L_0x014b:
            r3 = r5
        L_0x014c:
            int r6 = java.lang.Math.max(r6, r3)
        L_0x0150:
            r24 = r1
            r13 = r8
        L_0x0153:
            int r5 = r11 + 1
            r3 = r7
            r1 = r10
            r4 = r28
            r2 = r29
            r7 = -2
            r8 = 1073741824(0x40000000, float:2.0)
            r9 = 8
            goto L_0x0035
        L_0x0162:
            r10 = r1
            r29 = r2
            r28 = r4
            r1 = r22
            r2 = r39
            r4 = r40
            int r3 = r0.f20679w
            if (r3 <= 0) goto L_0x017e
            boolean r3 = r0.g(r15)
            if (r3 == 0) goto L_0x017e
            int r3 = r0.f20679w
            int r5 = r0.f20672D
            int r3 = r3 + r5
            r0.f20679w = r3
        L_0x017e:
            r5 = r29
            if (r28 == 0) goto L_0x01bb
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r5 == r3) goto L_0x0188
            if (r5 != 0) goto L_0x01bb
        L_0x0188:
            r3 = 0
            r0.f20679w = r3
            r3 = 0
        L_0x018c:
            if (r3 >= r15) goto L_0x01bb
            android.view.View r7 = r0.getChildAt(r3)
            if (r7 != 0) goto L_0x0199
            int r7 = r0.f20679w
            r0.f20679w = r7
            goto L_0x01b8
        L_0x0199:
            int r8 = r7.getVisibility()
            r9 = 8
            if (r8 != r9) goto L_0x01a2
            goto L_0x01b8
        L_0x01a2:
            android.view.ViewGroup$LayoutParams r7 = r7.getLayoutParams()
            n.W r7 = (n.C2437W) r7
            int r8 = r0.f20679w
            int r9 = r8 + r14
            int r11 = r7.topMargin
            int r9 = r9 + r11
            int r7 = r7.bottomMargin
            int r9 = r9 + r7
            int r7 = java.lang.Math.max(r8, r9)
            r0.f20679w = r7
        L_0x01b8:
            int r3 = r3 + 1
            goto L_0x018c
        L_0x01bb:
            int r3 = r0.f20679w
            int r7 = r0.getPaddingTop()
            int r8 = r0.getPaddingBottom()
            int r8 = r8 + r7
            int r8 = r8 + r3
            r0.f20679w = r8
            int r3 = r0.getSuggestedMinimumHeight()
            int r3 = java.lang.Math.max(r8, r3)
            r7 = 0
            int r3 = android.view.View.resolveSizeAndState(r3, r4, r7)
            r7 = r3 & r17
            int r8 = r0.f20679w
            int r7 = r7 - r8
            if (r19 != 0) goto L_0x0220
            if (r7 == 0) goto L_0x01e4
            int r8 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r8 <= 0) goto L_0x01e4
            goto L_0x0220
        L_0x01e4:
            int r6 = java.lang.Math.max(r6, r12)
            if (r28 == 0) goto L_0x02f4
            r7 = 1073741824(0x40000000, float:2.0)
            if (r5 == r7) goto L_0x02f4
            r5 = 0
        L_0x01ef:
            if (r5 >= r15) goto L_0x02f4
            android.view.View r7 = r0.getChildAt(r5)
            if (r7 == 0) goto L_0x021d
            int r8 = r7.getVisibility()
            r9 = 8
            if (r8 != r9) goto L_0x0200
            goto L_0x021d
        L_0x0200:
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            n.W r8 = (n.C2437W) r8
            float r8 = r8.weight
            int r8 = (r8 > r18 ? 1 : (r8 == r18 ? 0 : -1))
            if (r8 <= 0) goto L_0x021d
            int r8 = r7.getMeasuredWidth()
            r9 = 1073741824(0x40000000, float:2.0)
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r9)
            int r11 = android.view.View.MeasureSpec.makeMeasureSpec(r14, r9)
            r7.measure(r8, r11)
        L_0x021d:
            int r5 = r5 + 1
            goto L_0x01ef
        L_0x0220:
            float r8 = r0.f20680x
            int r9 = (r8 > r18 ? 1 : (r8 == r18 ? 0 : -1))
            if (r9 <= 0) goto L_0x0228
            r16 = r8
        L_0x0228:
            r8 = 0
            r0.f20679w = r8
            r8 = r1
            r1 = 0
        L_0x022d:
            if (r1 >= r15) goto L_0x02e5
            android.view.View r9 = r0.getChildAt(r1)
            int r11 = r9.getVisibility()
            r12 = 8
            if (r11 != r12) goto L_0x023f
            r17 = r1
            goto L_0x02e1
        L_0x023f:
            android.view.ViewGroup$LayoutParams r11 = r9.getLayoutParams()
            n.W r11 = (n.C2437W) r11
            float r12 = r11.weight
            int r14 = (r12 > r18 ? 1 : (r12 == r18 ? 0 : -1))
            if (r14 <= 0) goto L_0x029f
            float r14 = (float) r7
            float r14 = r14 * r12
            float r14 = r14 / r16
            int r14 = (int) r14
            float r16 = r16 - r12
            int r7 = r7 - r14
            int r12 = r0.getPaddingLeft()
            int r17 = r0.getPaddingRight()
            int r17 = r17 + r12
            int r12 = r11.leftMargin
            int r17 = r17 + r12
            int r12 = r11.rightMargin
            int r12 = r17 + r12
            r17 = r1
            int r1 = r11.width
            int r1 = android.view.ViewGroup.getChildMeasureSpec(r2, r12, r1)
            int r12 = r11.height
            if (r12 != 0) goto L_0x0282
            r12 = 1073741824(0x40000000, float:2.0)
            if (r5 == r12) goto L_0x0276
            goto L_0x0284
        L_0x0276:
            if (r14 <= 0) goto L_0x0279
            goto L_0x027a
        L_0x0279:
            r14 = 0
        L_0x027a:
            int r14 = android.view.View.MeasureSpec.makeMeasureSpec(r14, r12)
            r9.measure(r1, r14)
            goto L_0x0294
        L_0x0282:
            r12 = 1073741824(0x40000000, float:2.0)
        L_0x0284:
            int r19 = r9.getMeasuredHeight()
            int r14 = r19 + r14
            if (r14 >= 0) goto L_0x028d
            r14 = 0
        L_0x028d:
            int r14 = android.view.View.MeasureSpec.makeMeasureSpec(r14, r12)
            r9.measure(r1, r14)
        L_0x0294:
            int r1 = r9.getMeasuredState()
            r1 = r1 & -256(0xffffffffffffff00, float:NaN)
            int r8 = android.view.View.combineMeasuredStates(r8, r1)
            goto L_0x02a1
        L_0x029f:
            r17 = r1
        L_0x02a1:
            int r1 = r11.leftMargin
            int r12 = r11.rightMargin
            int r1 = r1 + r12
            int r12 = r9.getMeasuredWidth()
            int r12 = r12 + r1
            int r13 = java.lang.Math.max(r13, r12)
            r14 = 1073741824(0x40000000, float:2.0)
            if (r10 == r14) goto L_0x02bd
            int r14 = r11.width
            r19 = r1
            r1 = -1
            if (r14 != r1) goto L_0x02be
            r12 = r19
            goto L_0x02be
        L_0x02bd:
            r1 = -1
        L_0x02be:
            int r6 = java.lang.Math.max(r6, r12)
            if (r24 == 0) goto L_0x02cb
            int r12 = r11.width
            if (r12 != r1) goto L_0x02cb
            r1 = r20
            goto L_0x02cc
        L_0x02cb:
            r1 = 0
        L_0x02cc:
            int r12 = r0.f20679w
            int r9 = r9.getMeasuredHeight()
            int r9 = r9 + r12
            int r14 = r11.topMargin
            int r9 = r9 + r14
            int r11 = r11.bottomMargin
            int r9 = r9 + r11
            int r9 = java.lang.Math.max(r12, r9)
            r0.f20679w = r9
            r24 = r1
        L_0x02e1:
            int r1 = r17 + 1
            goto L_0x022d
        L_0x02e5:
            int r1 = r0.f20679w
            int r5 = r0.getPaddingTop()
            int r7 = r0.getPaddingBottom()
            int r7 = r7 + r5
            int r7 = r7 + r1
            r0.f20679w = r7
            r1 = r8
        L_0x02f4:
            if (r24 != 0) goto L_0x02fb
            r14 = 1073741824(0x40000000, float:2.0)
            if (r10 == r14) goto L_0x02fb
            goto L_0x02fc
        L_0x02fb:
            r6 = r13
        L_0x02fc:
            int r5 = r0.getPaddingLeft()
            int r7 = r0.getPaddingRight()
            int r7 = r7 + r5
            int r7 = r7 + r6
            int r5 = r0.getSuggestedMinimumWidth()
            int r5 = java.lang.Math.max(r7, r5)
            int r1 = android.view.View.resolveSizeAndState(r5, r2, r1)
            r0.setMeasuredDimension(r1, r3)
            if (r23 == 0) goto L_0x0866
            int r1 = r0.getMeasuredWidth()
            r14 = 1073741824(0x40000000, float:2.0)
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r14)
            r13 = 0
        L_0x0322:
            if (r13 >= r15) goto L_0x0866
            android.view.View r1 = r0.getChildAt(r13)
            int r3 = r1.getVisibility()
            r9 = 8
            if (r3 == r9) goto L_0x034b
            android.view.ViewGroup$LayoutParams r3 = r1.getLayoutParams()
            r6 = r3
            n.W r6 = (n.C2437W) r6
            int r3 = r6.width
            r5 = -1
            if (r3 != r5) goto L_0x034b
            int r7 = r6.height
            int r3 = r1.getMeasuredHeight()
            r6.height = r3
            r3 = 0
            r5 = 0
            r0.measureChildWithMargins(r1, r2, r3, r4, r5)
            r6.height = r7
        L_0x034b:
            int r13 = r13 + 1
            r4 = r40
            goto L_0x0322
        L_0x0350:
            r2 = r39
            r3 = r13
            r20 = r14
            r17 = 16777215(0xffffff, float:2.3509886E-38)
            r18 = 0
            r0.f20679w = r3
            int r6 = r0.getVirtualChildCount()
            int r7 = android.view.View.MeasureSpec.getMode(r2)
            int r8 = android.view.View.MeasureSpec.getMode(r40)
            int[] r1 = r0.f20682z
            r9 = 4
            if (r1 == 0) goto L_0x0371
            int[] r1 = r0.f20669A
            if (r1 != 0) goto L_0x0379
        L_0x0371:
            int[] r1 = new int[r9]
            r0.f20682z = r1
            int[] r1 = new int[r9]
            r0.f20669A = r1
        L_0x0379:
            int[] r10 = r0.f20682z
            int[] r11 = r0.f20669A
            r12 = 3
            r26 = -1
            r10[r12] = r26
            r13 = 2
            r10[r13] = r26
            r10[r20] = r26
            r21 = 0
            r10[r21] = r26
            r11[r12] = r26
            r11[r13] = r26
            r11[r20] = r26
            r11[r21] = r26
            boolean r14 = r0.f20674r
            boolean r15 = r0.f20681y
            r1 = 1073741824(0x40000000, float:2.0)
            if (r7 != r1) goto L_0x039e
            r16 = r20
            goto L_0x03a0
        L_0x039e:
            r16 = 0
        L_0x03a0:
            r23 = r9
            r24 = r12
            r28 = r18
            r29 = r20
            r1 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r9 = 0
            r12 = 0
            r19 = 0
            r22 = 0
        L_0x03b2:
            if (r1 >= r6) goto L_0x0568
            r30 = r13
            android.view.View r13 = r0.getChildAt(r1)
            if (r13 != 0) goto L_0x03cf
            int r13 = r0.f20679w
            r0.f20679w = r13
            r33 = r1
            r1 = r4
            r31 = r10
            r32 = r11
            r34 = r14
            r35 = r15
            r4 = r40
            goto L_0x0558
        L_0x03cf:
            int r2 = r13.getVisibility()
            r31 = r3
            r3 = 8
            if (r2 != r3) goto L_0x03ec
            r2 = r39
            r33 = r1
            r1 = r4
            r32 = r11
            r34 = r14
            r35 = r15
            r3 = r31
            r4 = r40
            r31 = r10
            goto L_0x0558
        L_0x03ec:
            boolean r2 = r0.g(r1)
            if (r2 == 0) goto L_0x03f9
            int r2 = r0.f20679w
            int r3 = r0.f20671C
            int r2 = r2 + r3
            r0.f20679w = r2
        L_0x03f9:
            android.view.ViewGroup$LayoutParams r2 = r13.getLayoutParams()
            n.W r2 = (n.C2437W) r2
            float r3 = r2.weight
            float r28 = r28 + r3
            r32 = r1
            r1 = 1073741824(0x40000000, float:2.0)
            if (r7 != r1) goto L_0x046e
            int r1 = r2.width
            if (r1 != 0) goto L_0x046e
            int r1 = (r3 > r18 ? 1 : (r3 == r18 ? 0 : -1))
            if (r1 <= 0) goto L_0x046e
            if (r16 == 0) goto L_0x0421
            int r1 = r0.f20679w
            int r3 = r2.leftMargin
            r33 = r1
            int r1 = r2.rightMargin
            int r3 = r3 + r1
            int r3 = r3 + r33
            r0.f20679w = r3
            goto L_0x0432
        L_0x0421:
            int r1 = r0.f20679w
            int r3 = r2.leftMargin
            int r3 = r3 + r1
            r33 = r3
            int r3 = r2.rightMargin
            int r3 = r33 + r3
            int r1 = java.lang.Math.max(r1, r3)
            r0.f20679w = r1
        L_0x0432:
            if (r14 == 0) goto L_0x0453
            r3 = 0
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r3)
            r13.measure(r1, r1)
            r36 = r13
            r34 = r14
            r35 = r15
            r13 = r31
            r33 = r32
            r14 = r2
            r31 = r10
            r32 = r11
            r2 = r39
            r10 = r4
            r11 = r5
            r4 = r40
            goto L_0x04d6
        L_0x0453:
            r36 = r13
            r34 = r14
            r35 = r15
            r22 = r20
            r13 = r31
            r33 = r32
            r1 = 1073741824(0x40000000, float:2.0)
            r14 = r2
            r31 = r10
            r32 = r11
            r2 = r39
            r10 = r4
            r11 = r5
            r4 = r40
            goto L_0x04d8
        L_0x046e:
            int r1 = r2.width
            if (r1 != 0) goto L_0x047b
            int r1 = (r3 > r18 ? 1 : (r3 == r18 ? 0 : -1))
            if (r1 <= 0) goto L_0x047b
            r1 = -2
            r2.width = r1
            r1 = 0
            goto L_0x047d
        L_0x047b:
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
        L_0x047d:
            int r3 = (r28 > r18 ? 1 : (r28 == r18 ? 0 : -1))
            if (r3 != 0) goto L_0x0486
            int r3 = r0.f20679w
        L_0x0483:
            r33 = r5
            goto L_0x0488
        L_0x0486:
            r3 = 0
            goto L_0x0483
        L_0x0488:
            r5 = 0
            r34 = r32
            r32 = r11
            r11 = r33
            r33 = r34
            r34 = r14
            r35 = r15
            r15 = r1
            r14 = r2
            r1 = r13
            r13 = r31
            r2 = r39
            r31 = r10
            r10 = r4
            r4 = r40
            r0.measureChildWithMargins(r1, r2, r3, r4, r5)
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r15 == r3) goto L_0x04aa
            r14.width = r15
        L_0x04aa:
            int r3 = r1.getMeasuredWidth()
            if (r16 == 0) goto L_0x04be
            int r5 = r0.f20679w
            int r15 = r14.leftMargin
            int r15 = r15 + r3
            r36 = r1
            int r1 = r14.rightMargin
            int r15 = r15 + r1
            int r15 = r15 + r5
            r0.f20679w = r15
            goto L_0x04d0
        L_0x04be:
            r36 = r1
            int r1 = r0.f20679w
            int r5 = r1 + r3
            int r15 = r14.leftMargin
            int r5 = r5 + r15
            int r15 = r14.rightMargin
            int r5 = r5 + r15
            int r1 = java.lang.Math.max(r1, r5)
            r0.f20679w = r1
        L_0x04d0:
            if (r35 == 0) goto L_0x04d6
            int r9 = java.lang.Math.max(r3, r9)
        L_0x04d6:
            r1 = 1073741824(0x40000000, float:2.0)
        L_0x04d8:
            if (r8 == r1) goto L_0x04e4
            int r1 = r14.height
            r3 = -1
            if (r1 != r3) goto L_0x04e4
            r1 = r20
            r19 = r1
            goto L_0x04e5
        L_0x04e4:
            r1 = 0
        L_0x04e5:
            int r3 = r14.topMargin
            int r5 = r14.bottomMargin
            int r3 = r3 + r5
            int r5 = r36.getMeasuredHeight()
            int r5 = r5 + r3
            int r15 = r36.getMeasuredState()
            int r12 = android.view.View.combineMeasuredStates(r12, r15)
            if (r34 == 0) goto L_0x0527
            int r15 = r36.getBaseline()
            r36 = r1
            r1 = -1
            if (r15 == r1) goto L_0x0529
            int r1 = r14.gravity
            if (r1 >= 0) goto L_0x0508
            int r1 = r0.f20678v
        L_0x0508:
            r1 = r1 & 112(0x70, float:1.57E-43)
            int r1 = r1 >> 4
            r25 = -2
            r1 = r1 & -2
            int r1 = r1 >> 1
            r37 = r1
            r1 = r31[r37]
            int r1 = java.lang.Math.max(r1, r15)
            r31[r37] = r1
            r1 = r32[r37]
            int r15 = r5 - r15
            int r1 = java.lang.Math.max(r1, r15)
            r32[r37] = r1
            goto L_0x0529
        L_0x0527:
            r36 = r1
        L_0x0529:
            int r1 = java.lang.Math.max(r13, r5)
            if (r29 == 0) goto L_0x0537
            int r13 = r14.height
            r15 = -1
            if (r13 != r15) goto L_0x0537
            r13 = r20
            goto L_0x0538
        L_0x0537:
            r13 = 0
        L_0x0538:
            float r14 = r14.weight
            int r14 = (r14 > r18 ? 1 : (r14 == r18 ? 0 : -1))
            if (r14 <= 0) goto L_0x0548
            if (r36 == 0) goto L_0x0541
            goto L_0x0542
        L_0x0541:
            r3 = r5
        L_0x0542:
            int r5 = java.lang.Math.max(r11, r3)
            r3 = r10
            goto L_0x0551
        L_0x0548:
            if (r36 == 0) goto L_0x054b
            goto L_0x054c
        L_0x054b:
            r3 = r5
        L_0x054c:
            int r3 = java.lang.Math.max(r10, r3)
            r5 = r11
        L_0x0551:
            r29 = r3
            r3 = r1
            r1 = r29
            r29 = r13
        L_0x0558:
            int r10 = r33 + 1
            r4 = r1
            r1 = r10
            r13 = r30
            r10 = r31
            r11 = r32
            r14 = r34
            r15 = r35
            goto L_0x03b2
        L_0x0568:
            r31 = r10
            r32 = r11
            r30 = r13
            r34 = r14
            r35 = r15
            r13 = r3
            r10 = r4
            r11 = r5
            r4 = r40
            int r1 = r0.f20679w
            if (r1 <= 0) goto L_0x0588
            boolean r1 = r0.g(r6)
            if (r1 == 0) goto L_0x0588
            int r1 = r0.f20679w
            int r3 = r0.f20671C
            int r1 = r1 + r3
            r0.f20679w = r1
        L_0x0588:
            r1 = r31[r20]
            r3 = -1
            if (r1 != r3) goto L_0x059e
            r21 = 0
            r5 = r31[r21]
            if (r5 != r3) goto L_0x059e
            r5 = r31[r30]
            if (r5 != r3) goto L_0x059e
            r5 = r31[r24]
            if (r5 == r3) goto L_0x059c
            goto L_0x059e
        L_0x059c:
            r3 = r13
            goto L_0x05cb
        L_0x059e:
            r3 = r31[r24]
            r21 = 0
            r5 = r31[r21]
            r14 = r31[r30]
            int r1 = java.lang.Math.max(r1, r14)
            int r1 = java.lang.Math.max(r5, r1)
            int r1 = java.lang.Math.max(r3, r1)
            r3 = r32[r24]
            r5 = r32[r21]
            r14 = r32[r20]
            r15 = r32[r30]
            int r14 = java.lang.Math.max(r14, r15)
            int r5 = java.lang.Math.max(r5, r14)
            int r3 = java.lang.Math.max(r3, r5)
            int r3 = r3 + r1
            int r3 = java.lang.Math.max(r13, r3)
        L_0x05cb:
            if (r35 == 0) goto L_0x0614
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r7 == r1) goto L_0x05d3
            if (r7 != 0) goto L_0x0614
        L_0x05d3:
            r1 = 0
            r0.f20679w = r1
            r1 = 0
        L_0x05d7:
            if (r1 >= r6) goto L_0x0614
            android.view.View r5 = r0.getChildAt(r1)
            if (r5 != 0) goto L_0x05e4
            int r5 = r0.f20679w
            r0.f20679w = r5
            goto L_0x0611
        L_0x05e4:
            int r13 = r5.getVisibility()
            r14 = 8
            if (r13 != r14) goto L_0x05ed
            goto L_0x0611
        L_0x05ed:
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            n.W r5 = (n.C2437W) r5
            if (r16 == 0) goto L_0x0601
            int r13 = r0.f20679w
            int r14 = r5.leftMargin
            int r14 = r14 + r9
            int r5 = r5.rightMargin
            int r14 = r14 + r5
            int r14 = r14 + r13
            r0.f20679w = r14
            goto L_0x0611
        L_0x0601:
            int r13 = r0.f20679w
            int r14 = r13 + r9
            int r15 = r5.leftMargin
            int r14 = r14 + r15
            int r5 = r5.rightMargin
            int r14 = r14 + r5
            int r5 = java.lang.Math.max(r13, r14)
            r0.f20679w = r5
        L_0x0611:
            int r1 = r1 + 1
            goto L_0x05d7
        L_0x0614:
            int r1 = r0.f20679w
            int r5 = r0.getPaddingLeft()
            int r13 = r0.getPaddingRight()
            int r13 = r13 + r5
            int r13 = r13 + r1
            r0.f20679w = r13
            int r1 = r0.getSuggestedMinimumWidth()
            int r1 = java.lang.Math.max(r13, r1)
            r5 = 0
            int r1 = android.view.View.resolveSizeAndState(r1, r2, r5)
            r5 = r1 & r17
            int r13 = r0.f20679w
            int r5 = r5 - r13
            if (r22 != 0) goto L_0x0681
            if (r5 == 0) goto L_0x063d
            int r14 = (r28 > r18 ? 1 : (r28 == r18 ? 0 : -1))
            if (r14 <= 0) goto L_0x063d
            goto L_0x0681
        L_0x063d:
            int r5 = java.lang.Math.max(r10, r11)
            if (r35 == 0) goto L_0x0679
            r14 = 1073741824(0x40000000, float:2.0)
            if (r7 == r14) goto L_0x0679
            r7 = 0
        L_0x0648:
            if (r7 >= r6) goto L_0x0679
            android.view.View r10 = r0.getChildAt(r7)
            if (r10 == 0) goto L_0x0676
            int r11 = r10.getVisibility()
            r14 = 8
            if (r11 != r14) goto L_0x0659
            goto L_0x0676
        L_0x0659:
            android.view.ViewGroup$LayoutParams r11 = r10.getLayoutParams()
            n.W r11 = (n.C2437W) r11
            float r11 = r11.weight
            int r11 = (r11 > r18 ? 1 : (r11 == r18 ? 0 : -1))
            if (r11 <= 0) goto L_0x0676
            r14 = 1073741824(0x40000000, float:2.0)
            int r11 = android.view.View.MeasureSpec.makeMeasureSpec(r9, r14)
            int r15 = r10.getMeasuredHeight()
            int r15 = android.view.View.MeasureSpec.makeMeasureSpec(r15, r14)
            r10.measure(r11, r15)
        L_0x0676:
            int r7 = r7 + 1
            goto L_0x0648
        L_0x0679:
            r22 = r1
            r17 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r21 = 0
            goto L_0x0800
        L_0x0681:
            float r3 = r0.f20680x
            int r9 = (r3 > r18 ? 1 : (r3 == r18 ? 0 : -1))
            if (r9 <= 0) goto L_0x0689
            r28 = r3
        L_0x0689:
            r26 = -1
            r31[r24] = r26
            r31[r30] = r26
            r31[r20] = r26
            r3 = 0
            r31[r3] = r26
            r32[r24] = r26
            r32[r30] = r26
            r32[r20] = r26
            r32[r3] = r26
            r0.f20679w = r3
            r3 = -1
            r9 = 0
        L_0x06a0:
            if (r9 >= r6) goto L_0x07a8
            android.view.View r11 = r0.getChildAt(r9)
            if (r11 == 0) goto L_0x06b0
            int r14 = r11.getVisibility()
            r15 = 8
            if (r14 != r15) goto L_0x06b8
        L_0x06b0:
            r22 = r1
            r17 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r25 = -2
            goto L_0x07a2
        L_0x06b8:
            android.view.ViewGroup$LayoutParams r14 = r11.getLayoutParams()
            n.W r14 = (n.C2437W) r14
            float r15 = r14.weight
            int r17 = (r15 > r18 ? 1 : (r15 == r18 ? 0 : -1))
            if (r17 <= 0) goto L_0x071a
            r17 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            float r13 = (float) r5
            float r13 = r13 * r15
            float r13 = r13 / r28
            int r13 = (int) r13
            float r28 = r28 - r15
            int r5 = r5 - r13
            int r15 = r0.getPaddingTop()
            int r22 = r0.getPaddingBottom()
            int r22 = r22 + r15
            int r15 = r14.topMargin
            int r22 = r22 + r15
            int r15 = r14.bottomMargin
            int r15 = r22 + r15
            r22 = r1
            int r1 = r14.height
            int r1 = android.view.ViewGroup.getChildMeasureSpec(r4, r15, r1)
            int r15 = r14.width
            if (r15 != 0) goto L_0x06fd
            r15 = 1073741824(0x40000000, float:2.0)
            if (r7 == r15) goto L_0x06f1
            goto L_0x06ff
        L_0x06f1:
            if (r13 <= 0) goto L_0x06f4
            goto L_0x06f5
        L_0x06f4:
            r13 = 0
        L_0x06f5:
            int r13 = android.view.View.MeasureSpec.makeMeasureSpec(r13, r15)
            r11.measure(r13, r1)
            goto L_0x070f
        L_0x06fd:
            r15 = 1073741824(0x40000000, float:2.0)
        L_0x06ff:
            int r27 = r11.getMeasuredWidth()
            int r13 = r27 + r13
            if (r13 >= 0) goto L_0x0708
            r13 = 0
        L_0x0708:
            int r13 = android.view.View.MeasureSpec.makeMeasureSpec(r13, r15)
            r11.measure(r13, r1)
        L_0x070f:
            int r1 = r11.getMeasuredState()
            r1 = r1 & r17
            int r12 = android.view.View.combineMeasuredStates(r12, r1)
            goto L_0x071e
        L_0x071a:
            r22 = r1
            r17 = -16777216(0xffffffffff000000, float:-1.7014118E38)
        L_0x071e:
            if (r16 == 0) goto L_0x0732
            int r1 = r0.f20679w
            int r13 = r11.getMeasuredWidth()
            int r15 = r14.leftMargin
            int r13 = r13 + r15
            int r15 = r14.rightMargin
            int r13 = r13 + r15
            int r13 = r13 + r1
            r0.f20679w = r13
        L_0x072f:
            r1 = 1073741824(0x40000000, float:2.0)
            goto L_0x0746
        L_0x0732:
            int r1 = r0.f20679w
            int r13 = r11.getMeasuredWidth()
            int r13 = r13 + r1
            int r15 = r14.leftMargin
            int r13 = r13 + r15
            int r15 = r14.rightMargin
            int r13 = r13 + r15
            int r1 = java.lang.Math.max(r1, r13)
            r0.f20679w = r1
            goto L_0x072f
        L_0x0746:
            if (r8 == r1) goto L_0x0750
            int r1 = r14.height
            r15 = -1
            if (r1 != r15) goto L_0x0750
            r1 = r20
            goto L_0x0751
        L_0x0750:
            r1 = 0
        L_0x0751:
            int r13 = r14.topMargin
            int r15 = r14.bottomMargin
            int r13 = r13 + r15
            int r15 = r11.getMeasuredHeight()
            int r15 = r15 + r13
            int r3 = java.lang.Math.max(r3, r15)
            if (r1 == 0) goto L_0x0762
            goto L_0x0763
        L_0x0762:
            r13 = r15
        L_0x0763:
            int r1 = java.lang.Math.max(r10, r13)
            if (r29 == 0) goto L_0x0771
            int r10 = r14.height
            r13 = -1
            if (r10 != r13) goto L_0x0772
            r10 = r20
            goto L_0x0773
        L_0x0771:
            r13 = -1
        L_0x0772:
            r10 = 0
        L_0x0773:
            if (r34 == 0) goto L_0x079d
            int r11 = r11.getBaseline()
            if (r11 == r13) goto L_0x079d
            int r13 = r14.gravity
            if (r13 >= 0) goto L_0x0781
            int r13 = r0.f20678v
        L_0x0781:
            r13 = r13 & 112(0x70, float:1.57E-43)
            int r13 = r13 >> 4
            r25 = -2
            r13 = r13 & -2
            int r13 = r13 >> 1
            r14 = r31[r13]
            int r14 = java.lang.Math.max(r14, r11)
            r31[r13] = r14
            r14 = r32[r13]
            int r15 = r15 - r11
            int r11 = java.lang.Math.max(r14, r15)
            r32[r13] = r11
            goto L_0x079f
        L_0x079d:
            r25 = -2
        L_0x079f:
            r29 = r10
            r10 = r1
        L_0x07a2:
            int r9 = r9 + 1
            r1 = r22
            goto L_0x06a0
        L_0x07a8:
            r22 = r1
            r17 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            int r1 = r0.f20679w
            int r5 = r0.getPaddingLeft()
            int r7 = r0.getPaddingRight()
            int r7 = r7 + r5
            int r7 = r7 + r1
            r0.f20679w = r7
            r1 = r31[r20]
            r15 = -1
            if (r1 != r15) goto L_0x07d1
            r21 = 0
            r5 = r31[r21]
            if (r5 != r15) goto L_0x07d1
            r5 = r31[r30]
            if (r5 != r15) goto L_0x07d1
            r5 = r31[r24]
            if (r5 == r15) goto L_0x07ce
            goto L_0x07d1
        L_0x07ce:
            r21 = 0
            goto L_0x07ff
        L_0x07d1:
            r5 = r31[r24]
            r21 = 0
            r7 = r31[r21]
            r9 = r31[r30]
            int r1 = java.lang.Math.max(r1, r9)
            int r1 = java.lang.Math.max(r7, r1)
            int r1 = java.lang.Math.max(r5, r1)
            r5 = r32[r24]
            r7 = r32[r21]
            r9 = r32[r20]
            r11 = r32[r30]
            int r9 = java.lang.Math.max(r9, r11)
            int r7 = java.lang.Math.max(r7, r9)
            int r5 = java.lang.Math.max(r5, r7)
            int r5 = r5 + r1
            int r1 = java.lang.Math.max(r3, r5)
            r3 = r1
        L_0x07ff:
            r5 = r10
        L_0x0800:
            if (r29 != 0) goto L_0x0807
            r14 = 1073741824(0x40000000, float:2.0)
            if (r8 == r14) goto L_0x0807
            r3 = r5
        L_0x0807:
            int r1 = r0.getPaddingTop()
            int r5 = r0.getPaddingBottom()
            int r5 = r5 + r1
            int r5 = r5 + r3
            int r1 = r0.getSuggestedMinimumHeight()
            int r1 = java.lang.Math.max(r5, r1)
            r3 = r12 & r17
            r3 = r22 | r3
            int r5 = r12 << 16
            int r1 = android.view.View.resolveSizeAndState(r1, r4, r5)
            r0.setMeasuredDimension(r3, r1)
            if (r19 == 0) goto L_0x0866
            int r1 = r0.getMeasuredHeight()
            r14 = 1073741824(0x40000000, float:2.0)
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r14)
            r13 = r21
        L_0x0834:
            if (r13 >= r6) goto L_0x0866
            android.view.View r1 = r0.getChildAt(r13)
            int r3 = r1.getVisibility()
            r9 = 8
            if (r3 == r9) goto L_0x085e
            android.view.ViewGroup$LayoutParams r3 = r1.getLayoutParams()
            r7 = r3
            n.W r7 = (n.C2437W) r7
            int r3 = r7.height
            r15 = -1
            if (r3 != r15) goto L_0x085f
            int r8 = r7.width
            int r3 = r1.getMeasuredWidth()
            r7.width = r3
            r3 = 0
            r5 = 0
            r0.measureChildWithMargins(r1, r2, r3, r4, r5)
            r7.width = r8
            goto L_0x085f
        L_0x085e:
            r15 = -1
        L_0x085f:
            int r13 = r13 + 1
            r0 = r38
            r2 = r39
            goto L_0x0834
        L_0x0866:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n.C2438X.onMeasure(int, int):void");
    }

    public void setBaselineAligned(boolean z3) {
        this.f20674r = z3;
    }

    public void setBaselineAlignedChildIndex(int i6) {
        if (i6 < 0 || i6 >= getChildCount()) {
            throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
        }
        this.f20675s = i6;
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable != this.f20670B) {
            this.f20670B = drawable;
            boolean z3 = false;
            if (drawable != null) {
                this.f20671C = drawable.getIntrinsicWidth();
                this.f20672D = drawable.getIntrinsicHeight();
            } else {
                this.f20671C = 0;
                this.f20672D = 0;
            }
            if (drawable == null) {
                z3 = true;
            }
            setWillNotDraw(z3);
            requestLayout();
        }
    }

    public void setDividerPadding(int i6) {
        this.f20673F = i6;
    }

    public void setGravity(int i6) {
        if (this.f20678v != i6) {
            if ((8388615 & i6) == 0) {
                i6 |= 8388611;
            }
            if ((i6 & 112) == 0) {
                i6 |= 48;
            }
            this.f20678v = i6;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i6) {
        int i7 = i6 & 8388615;
        int i8 = this.f20678v;
        if ((8388615 & i8) != i7) {
            this.f20678v = i7 | (-8388616 & i8);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z3) {
        this.f20681y = z3;
    }

    public void setOrientation(int i6) {
        if (this.f20677u != i6) {
            this.f20677u = i6;
            requestLayout();
        }
    }

    public void setShowDividers(int i6) {
        if (i6 != this.E) {
            requestLayout();
        }
        this.E = i6;
    }

    public void setVerticalGravity(int i6) {
        int i7 = i6 & 112;
        int i8 = this.f20678v;
        if ((i8 & 112) != i7) {
            this.f20678v = i7 | (i8 & -113);
            requestLayout();
        }
    }

    public void setWeightSum(float f6) {
        this.f20680x = Math.max(0.0f, f6);
    }

    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
