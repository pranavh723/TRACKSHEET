package androidx.appcompat.widget;

import N.H;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.stoopidideas.attendex.R;
import i.a;
import java.lang.reflect.Field;
import n.C2441a;
import n.C2470o0;

public class ActionBarContainer extends FrameLayout {

    /* renamed from: r  reason: collision with root package name */
    public boolean f7352r;

    /* renamed from: s  reason: collision with root package name */
    public View f7353s;

    /* renamed from: t  reason: collision with root package name */
    public View f7354t;

    /* renamed from: u  reason: collision with root package name */
    public Drawable f7355u;

    /* renamed from: v  reason: collision with root package name */
    public Drawable f7356v;

    /* renamed from: w  reason: collision with root package name */
    public Drawable f7357w;

    /* renamed from: x  reason: collision with root package name */
    public final boolean f7358x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f7359y;

    /* renamed from: z  reason: collision with root package name */
    public final int f7360z;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C2441a aVar = new C2441a(this);
        Field field = H.f3262a;
        setBackground(aVar);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f19779a);
        boolean z3 = false;
        this.f7355u = obtainStyledAttributes.getDrawable(0);
        this.f7356v = obtainStyledAttributes.getDrawable(2);
        this.f7360z = obtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f7358x = true;
            this.f7357w = obtainStyledAttributes.getDrawable(1);
        }
        obtainStyledAttributes.recycle();
        if (!this.f7358x ? this.f7355u == null && this.f7356v == null : this.f7357w == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f7355u;
        if (drawable != null && drawable.isStateful()) {
            this.f7355u.setState(getDrawableState());
        }
        Drawable drawable2 = this.f7356v;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f7356v.setState(getDrawableState());
        }
        Drawable drawable3 = this.f7357w;
        if (drawable3 != null && drawable3.isStateful()) {
            this.f7357w.setState(getDrawableState());
        }
    }

    public View getTabContainer() {
        return null;
    }

    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f7355u;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f7356v;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f7357w;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f7353s = findViewById(R.id.action_bar);
        this.f7354t = findViewById(R.id.action_context_bar);
    }

    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f7352r || super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public final void onLayout(boolean z3, int i6, int i7, int i8, int i9) {
        super.onLayout(z3, i6, i7, i8, i9);
        boolean z6 = true;
        if (this.f7358x) {
            Drawable drawable = this.f7357w;
            if (drawable != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z6 = false;
            }
        } else {
            if (this.f7355u == null) {
                z6 = false;
            } else if (this.f7353s.getVisibility() == 0) {
                this.f7355u.setBounds(this.f7353s.getLeft(), this.f7353s.getTop(), this.f7353s.getRight(), this.f7353s.getBottom());
            } else {
                View view = this.f7354t;
                if (view == null || view.getVisibility() != 0) {
                    this.f7355u.setBounds(0, 0, 0, 0);
                } else {
                    this.f7355u.setBounds(this.f7354t.getLeft(), this.f7354t.getTop(), this.f7354t.getRight(), this.f7354t.getBottom());
                }
            }
            this.f7359y = false;
        }
        if (z6) {
            invalidate();
        }
    }

    public final void onMeasure(int i6, int i7) {
        int i8;
        if (this.f7353s == null && View.MeasureSpec.getMode(i7) == Integer.MIN_VALUE && (i8 = this.f7360z) >= 0) {
            i7 = View.MeasureSpec.makeMeasureSpec(Math.min(i8, View.MeasureSpec.getSize(i7)), Integer.MIN_VALUE);
        }
        super.onMeasure(i6, i7);
        if (this.f7353s != null) {
            View.MeasureSpec.getMode(i7);
        }
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f7355u;
        if (drawable2 != null) {
            drawable2.setCallback((Drawable.Callback) null);
            unscheduleDrawable(this.f7355u);
        }
        this.f7355u = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f7353s;
            if (view != null) {
                this.f7355u.setBounds(view.getLeft(), this.f7353s.getTop(), this.f7353s.getRight(), this.f7353s.getBottom());
            }
        }
        boolean z3 = false;
        if (!this.f7358x ? this.f7355u == null && this.f7356v == null : this.f7357w == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f7357w;
        if (drawable3 != null) {
            drawable3.setCallback((Drawable.Callback) null);
            unscheduleDrawable(this.f7357w);
        }
        this.f7357w = drawable;
        boolean z3 = this.f7358x;
        boolean z6 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z3 && (drawable2 = this.f7357w) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z3 ? this.f7355u == null && this.f7356v == null : this.f7357w == null) {
            z6 = true;
        }
        setWillNotDraw(z6);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.f7356v;
        if (drawable2 != null) {
            drawable2.setCallback((Drawable.Callback) null);
            unscheduleDrawable(this.f7356v);
        }
        this.f7356v = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f7359y && this.f7356v != null) {
                throw null;
            }
        }
        boolean z3 = false;
        if (!this.f7358x ? this.f7355u == null && this.f7356v == null : this.f7357w == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
        invalidate();
        invalidateOutline();
    }

    public void setTransitioning(boolean z3) {
        int i6;
        this.f7352r = z3;
        if (z3) {
            i6 = 393216;
        } else {
            i6 = 262144;
        }
        setDescendantFocusability(i6);
    }

    public void setVisibility(int i6) {
        boolean z3;
        super.setVisibility(i6);
        if (i6 == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        Drawable drawable = this.f7355u;
        if (drawable != null) {
            drawable.setVisible(z3, false);
        }
        Drawable drawable2 = this.f7356v;
        if (drawable2 != null) {
            drawable2.setVisible(z3, false);
        }
        Drawable drawable3 = this.f7357w;
        if (drawable3 != null) {
            drawable3.setVisible(z3, false);
        }
    }

    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f7355u;
        boolean z3 = this.f7358x;
        if (drawable == drawable2 && !z3) {
            return true;
        }
        if (drawable == this.f7356v && this.f7359y) {
            return true;
        }
        if ((drawable != this.f7357w || !z3) && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i6) {
        if (i6 != 0) {
            return super.startActionModeForChild(view, callback, i6);
        }
        return null;
    }

    public void setTabContainer(C2470o0 o0Var) {
    }
}
