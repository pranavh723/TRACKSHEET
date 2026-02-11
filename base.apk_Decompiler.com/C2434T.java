package n;

import P4.f;
import Q.d;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.stoopidideas.attendex.R;
import java.lang.reflect.InvocationTargetException;

/* renamed from: n.T  reason: case insensitive filesystem */
public abstract class C2434T extends ListView {

    /* renamed from: A  reason: collision with root package name */
    public boolean f20654A;

    /* renamed from: B  reason: collision with root package name */
    public d f20655B;

    /* renamed from: C  reason: collision with root package name */
    public f f20656C;

    /* renamed from: r  reason: collision with root package name */
    public final Rect f20657r = new Rect();

    /* renamed from: s  reason: collision with root package name */
    public int f20658s = 0;

    /* renamed from: t  reason: collision with root package name */
    public int f20659t = 0;

    /* renamed from: u  reason: collision with root package name */
    public int f20660u = 0;

    /* renamed from: v  reason: collision with root package name */
    public int f20661v = 0;

    /* renamed from: w  reason: collision with root package name */
    public int f20662w;

    /* renamed from: x  reason: collision with root package name */
    public C2432Q f20663x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f20664y;

    /* renamed from: z  reason: collision with root package name */
    public final boolean f20665z;

    public C2434T(Context context, boolean z3) {
        super(context, (AttributeSet) null, R.attr.dropDownListViewStyle);
        this.f20665z = z3;
        setCacheColorHint(0);
    }

    public final int a(int i6, int i7) {
        int i8;
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int i9 = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i10 = 0;
        View view = null;
        for (int i11 = 0; i11 < count; i11++) {
            int itemViewType = adapter.getItemViewType(i11);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = adapter.getView(i11, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i12 = layoutParams.height;
            if (i12 > 0) {
                i8 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
            } else {
                i8 = View.MeasureSpec.makeMeasureSpec(0, 0);
            }
            view.measure(i6, i8);
            view.forceLayout();
            if (i11 > 0) {
                i9 += dividerHeight;
            }
            i9 += view.getMeasuredHeight();
            if (i9 >= i7) {
                return i7;
            }
        }
        return i9;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0024  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0161  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0166  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x017c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(android.view.MotionEvent r18, int r19) {
        /*
            r17 = this;
            r1 = r17
            r2 = r18
            int r3 = r2.getActionMasked()
            r4 = 1
            r5 = 0
            if (r3 == r4) goto L_0x001c
            r0 = 2
            if (r3 == r0) goto L_0x001a
            r0 = 3
            if (r3 == r0) goto L_0x0016
            r0 = r4
            r4 = r5
            goto L_0x0148
        L_0x0016:
            r0 = r5
            r4 = r0
            goto L_0x0148
        L_0x001a:
            r0 = r4
            goto L_0x001d
        L_0x001c:
            r0 = r5
        L_0x001d:
            int r6 = r18.findPointerIndex(r19)
            if (r6 >= 0) goto L_0x0024
            goto L_0x0016
        L_0x0024:
            float r7 = r2.getX(r6)
            int r7 = (int) r7
            float r6 = r2.getY(r6)
            int r6 = (int) r6
            int r8 = r1.pointToPosition(r7, r6)
            r9 = -1
            if (r8 != r9) goto L_0x0037
            goto L_0x0148
        L_0x0037:
            int r0 = r1.getFirstVisiblePosition()
            int r0 = r8 - r0
            android.view.View r10 = r1.getChildAt(r0)
            float r7 = (float) r7
            float r6 = (float) r6
            r1.f20654A = r4
            n.C2429N.a(r1, r7, r6)
            boolean r0 = r1.isPressed()
            if (r0 != 0) goto L_0x0051
            r1.setPressed(r4)
        L_0x0051:
            r1.layoutChildren()
            int r0 = r1.f20662w
            if (r0 == r9) goto L_0x006e
            int r11 = r1.getFirstVisiblePosition()
            int r0 = r0 - r11
            android.view.View r0 = r1.getChildAt(r0)
            if (r0 == 0) goto L_0x006e
            if (r0 == r10) goto L_0x006e
            boolean r11 = r0.isPressed()
            if (r11 == 0) goto L_0x006e
            r0.setPressed(r5)
        L_0x006e:
            r1.f20662w = r8
            int r0 = r10.getLeft()
            float r0 = (float) r0
            float r0 = r7 - r0
            int r11 = r10.getTop()
            float r11 = (float) r11
            float r11 = r6 - r11
            n.C2429N.a(r10, r0, r11)
            boolean r0 = r10.isPressed()
            if (r0 != 0) goto L_0x008a
            r10.setPressed(r4)
        L_0x008a:
            android.graphics.drawable.Drawable r11 = r1.getSelector()
            if (r11 == 0) goto L_0x0094
            if (r8 == r9) goto L_0x0094
            r12 = r4
            goto L_0x0095
        L_0x0094:
            r12 = r5
        L_0x0095:
            if (r12 == 0) goto L_0x009a
            r11.setVisible(r5, r5)
        L_0x009a:
            int r0 = r10.getLeft()
            int r13 = r10.getTop()
            int r14 = r10.getRight()
            int r15 = r10.getBottom()
            r16 = r4
            android.graphics.Rect r4 = r1.f20657r
            r4.set(r0, r13, r14, r15)
            int r0 = r4.left
            int r13 = r1.f20658s
            int r0 = r0 - r13
            r4.left = r0
            int r0 = r4.top
            int r13 = r1.f20659t
            int r0 = r0 - r13
            r4.top = r0
            int r0 = r4.right
            int r13 = r1.f20660u
            int r0 = r0 + r13
            r4.right = r0
            int r0 = r4.bottom
            int r13 = r1.f20661v
            int r0 = r0 + r13
            r4.bottom = r0
            boolean r0 = J.a.a()
            if (r0 == 0) goto L_0x00d8
            boolean r0 = n.C2431P.a(r1)
            goto L_0x00e6
        L_0x00d8:
            java.lang.reflect.Field r0 = n.C2433S.f20653a
            if (r0 == 0) goto L_0x00e5
            boolean r0 = r0.getBoolean(r1)     // Catch:{ IllegalAccessException -> 0x00e1 }
            goto L_0x00e6
        L_0x00e1:
            r0 = move-exception
            r0.printStackTrace()
        L_0x00e5:
            r0 = r5
        L_0x00e6:
            boolean r13 = r10.isEnabled()
            if (r13 == r0) goto L_0x010d
            r0 = r0 ^ 1
            boolean r13 = J.a.a()
            if (r13 == 0) goto L_0x00f8
            n.C2431P.b(r1, r0)
            goto L_0x0108
        L_0x00f8:
            java.lang.reflect.Field r13 = n.C2433S.f20653a
            if (r13 == 0) goto L_0x0108
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch:{ IllegalAccessException -> 0x0104 }
            r13.set(r1, r0)     // Catch:{ IllegalAccessException -> 0x0104 }
            goto L_0x0108
        L_0x0104:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0108:
            if (r8 == r9) goto L_0x010d
            r1.refreshDrawableState()
        L_0x010d:
            if (r12 == 0) goto L_0x0127
            float r0 = r4.exactCenterX()
            float r4 = r4.exactCenterY()
            int r12 = r1.getVisibility()
            if (r12 != 0) goto L_0x0120
            r12 = r16
            goto L_0x0121
        L_0x0120:
            r12 = r5
        L_0x0121:
            r11.setVisible(r12, r5)
            r11.setHotspot(r0, r4)
        L_0x0127:
            android.graphics.drawable.Drawable r0 = r1.getSelector()
            if (r0 == 0) goto L_0x0132
            if (r8 == r9) goto L_0x0132
            r0.setHotspot(r7, r6)
        L_0x0132:
            n.Q r0 = r1.f20663x
            if (r0 == 0) goto L_0x0138
            r0.f20644s = r5
        L_0x0138:
            r1.refreshDrawableState()
            r4 = r16
            if (r3 != r4) goto L_0x0146
            long r3 = r1.getItemIdAtPosition(r8)
            r1.performItemClick(r10, r8, r3)
        L_0x0146:
            r4 = r5
            r0 = 1
        L_0x0148:
            if (r0 == 0) goto L_0x014c
            if (r4 == 0) goto L_0x0164
        L_0x014c:
            r1.f20654A = r5
            r1.setPressed(r5)
            r1.drawableStateChanged()
            int r3 = r1.f20662w
            int r4 = r1.getFirstVisiblePosition()
            int r3 = r3 - r4
            android.view.View r3 = r1.getChildAt(r3)
            if (r3 == 0) goto L_0x0164
            r3.setPressed(r5)
        L_0x0164:
            if (r0 == 0) goto L_0x017c
            Q.d r3 = r1.f20655B
            if (r3 != 0) goto L_0x0171
            Q.d r3 = new Q.d
            r3.<init>(r1)
            r1.f20655B = r3
        L_0x0171:
            Q.d r3 = r1.f20655B
            boolean r4 = r3.f4979G
            r4 = 1
            r3.f4979G = r4
            r3.onTouch(r1, r2)
            goto L_0x0189
        L_0x017c:
            Q.d r2 = r1.f20655B
            if (r2 == 0) goto L_0x0189
            boolean r3 = r2.f4979G
            if (r3 == 0) goto L_0x0187
            r2.h()
        L_0x0187:
            r2.f4979G = r5
        L_0x0189:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: n.C2434T.b(android.view.MotionEvent, int):boolean");
    }

    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f20657r;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    public final void drawableStateChanged() {
        if (this.f20656C == null) {
            super.drawableStateChanged();
            C2432Q q6 = this.f20663x;
            if (q6 != null) {
                q6.f20644s = true;
            }
            Drawable selector = getSelector();
            if (selector != null && this.f20654A && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
    }

    public final boolean hasFocus() {
        if (this.f20665z || super.hasFocus()) {
            return true;
        }
        return false;
    }

    public final boolean hasWindowFocus() {
        if (this.f20665z || super.hasWindowFocus()) {
            return true;
        }
        return false;
    }

    public final boolean isFocused() {
        if (this.f20665z || super.isFocused()) {
            return true;
        }
        return false;
    }

    public final boolean isInTouchMode() {
        if ((!this.f20665z || !this.f20664y) && !super.isInTouchMode()) {
            return false;
        }
        return true;
    }

    public final void onDetachedFromWindow() {
        this.f20656C = null;
        super.onDetachedFromWindow();
    }

    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f20656C == null) {
            f fVar = new f(10, (Object) this);
            this.f20656C = fVar;
            post(fVar);
        }
        boolean onHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (!(pointToPosition == -1 || pointToPosition == getSelectedItemPosition())) {
                View childAt = getChildAt(pointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    requestFocus();
                    if (i6 < 30 || !C2430O.f20628d) {
                        setSelectionFromTop(pointToPosition, childAt.getTop() - getTop());
                    } else {
                        try {
                            C2430O.f20625a.invoke(this, new Object[]{Integer.valueOf(pointToPosition), childAt, Boolean.FALSE, -1, -1});
                            C2430O.f20626b.invoke(this, new Object[]{Integer.valueOf(pointToPosition)});
                            C2430O.f20627c.invoke(this, new Object[]{Integer.valueOf(pointToPosition)});
                        } catch (IllegalAccessException e4) {
                            e4.printStackTrace();
                        } catch (InvocationTargetException e6) {
                            e6.printStackTrace();
                        }
                    }
                }
                Drawable selector = getSelector();
                if (selector != null && this.f20654A && isPressed()) {
                    selector.setState(getDrawableState());
                }
            }
            return onHoverEvent;
        }
        setSelection(-1);
        return onHoverEvent;
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f20662w = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        f fVar = this.f20656C;
        if (fVar != null) {
            C2434T t4 = (C2434T) fVar.f4815s;
            t4.f20656C = null;
            t4.removeCallbacks(fVar);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z3) {
        this.f20664y = z3;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [n.Q, android.graphics.drawable.Drawable$Callback, android.graphics.drawable.Drawable] */
    public void setSelector(Drawable drawable) {
        C2432Q q6 = null;
        if (drawable != null) {
            ? drawable2 = new Drawable();
            Drawable drawable3 = drawable2.f20643r;
            if (drawable3 != null) {
                drawable3.setCallback((Drawable.Callback) null);
            }
            drawable2.f20643r = drawable;
            drawable.setCallback(drawable2);
            drawable2.f20644s = true;
            q6 = drawable2;
        }
        this.f20663x = q6;
        super.setSelector(q6);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f20658s = rect.left;
        this.f20659t = rect.top;
        this.f20660u = rect.right;
        this.f20661v = rect.bottom;
    }
}
