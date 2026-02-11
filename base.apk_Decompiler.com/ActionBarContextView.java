package androidx.appcompat.widget;

import N.H;
import a.C0491a;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.stoopidideas.attendex.R;
import i.a;
import java.lang.reflect.Field;
import n.T0;

public class ActionBarContextView extends ViewGroup {

    /* renamed from: A  reason: collision with root package name */
    public final int f7361A;

    /* renamed from: B  reason: collision with root package name */
    public final int f7362B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f7363C;

    /* renamed from: r  reason: collision with root package name */
    public int f7364r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f7365s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f7366t;

    /* renamed from: u  reason: collision with root package name */
    public CharSequence f7367u;

    /* renamed from: v  reason: collision with root package name */
    public CharSequence f7368v;

    /* renamed from: w  reason: collision with root package name */
    public View f7369w;

    /* renamed from: x  reason: collision with root package name */
    public LinearLayout f7370x;

    /* renamed from: y  reason: collision with root package name */
    public TextView f7371y;

    /* renamed from: z  reason: collision with root package name */
    public TextView f7372z;

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.actionModeStyle);
        Drawable drawable;
        int resourceId;
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) && typedValue.resourceId != 0) {
            new ContextThemeWrapper(context, typedValue.resourceId);
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f19782d, R.attr.actionModeStyle, 0);
        if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawable = obtainStyledAttributes.getDrawable(0);
        } else {
            drawable = C0491a.o(context, resourceId);
        }
        Field field = H.f3262a;
        setBackground(drawable);
        this.f7361A = obtainStyledAttributes.getResourceId(5, 0);
        this.f7362B = obtainStyledAttributes.getResourceId(4, 0);
        this.f7364r = obtainStyledAttributes.getLayoutDimension(3, 0);
        obtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        obtainStyledAttributes.recycle();
    }

    public static int b(View view, int i6, int i7, int i8, boolean z3) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i9 = ((i8 - measuredHeight) / 2) + i7;
        if (z3) {
            view.layout(i6 - measuredWidth, i9, i6, measuredHeight + i9);
        } else {
            view.layout(i6, i9, i6 + measuredWidth, measuredHeight + i9);
        }
        if (z3) {
            return -measuredWidth;
        }
        return measuredWidth;
    }

    public final void a() {
        int i6;
        if (this.f7370x == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f7370x = linearLayout;
            this.f7371y = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f7372z = (TextView) this.f7370x.findViewById(R.id.action_bar_subtitle);
            int i7 = this.f7361A;
            if (i7 != 0) {
                this.f7371y.setTextAppearance(getContext(), i7);
            }
            int i8 = this.f7362B;
            if (i8 != 0) {
                this.f7372z.setTextAppearance(getContext(), i8);
            }
        }
        this.f7371y.setText(this.f7367u);
        this.f7372z.setText(this.f7368v);
        boolean isEmpty = TextUtils.isEmpty(this.f7367u);
        boolean isEmpty2 = TextUtils.isEmpty(this.f7368v);
        TextView textView = this.f7372z;
        int i9 = 8;
        if (!isEmpty2) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        textView.setVisibility(i6);
        LinearLayout linearLayout2 = this.f7370x;
        if (!isEmpty || !isEmpty2) {
            i9 = 0;
        }
        linearLayout2.setVisibility(i9);
        if (this.f7370x.getParent() == null) {
            addView(this.f7370x);
        }
    }

    /* renamed from: c */
    public final void setVisibility(int i6) {
        if (i6 != getVisibility()) {
            super.setVisibility(i6);
        }
    }

    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        return getVisibility();
    }

    public int getContentHeight() {
        return this.f7364r;
    }

    public CharSequence getSubtitle() {
        return this.f7368v;
    }

    public CharSequence getTitle() {
        return this.f7367u;
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes((AttributeSet) null, a.f19779a, R.attr.actionBarStyle, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(13, 0));
        obtainStyledAttributes.recycle();
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f7366t = false;
        }
        if (!this.f7366t) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f7366t = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f7366t = false;
        return true;
    }

    public final void onLayout(boolean z3, int i6, int i7, int i8, int i9) {
        int i10;
        boolean a6 = T0.a(this);
        if (a6) {
            i10 = (i8 - i6) - getPaddingRight();
        } else {
            i10 = getPaddingLeft();
        }
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i9 - i7) - getPaddingTop()) - getPaddingBottom();
        LinearLayout linearLayout = this.f7370x;
        if (!(linearLayout == null || this.f7369w != null || linearLayout.getVisibility() == 8)) {
            i10 += b(this.f7370x, i10, paddingTop, paddingTop2, a6);
        }
        View view = this.f7369w;
        if (view != null) {
            b(view, i10, paddingTop, paddingTop2, a6);
        }
        if (a6) {
            getPaddingLeft();
        } else {
            getPaddingRight();
        }
    }

    public final void onMeasure(int i6, int i7) {
        int i8;
        boolean z3;
        int i9;
        int i10 = 1073741824;
        if (View.MeasureSpec.getMode(i6) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        } else if (View.MeasureSpec.getMode(i7) != 0) {
            int size = View.MeasureSpec.getSize(i6);
            int i11 = this.f7364r;
            if (i11 <= 0) {
                i11 = View.MeasureSpec.getSize(i7);
            }
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
            int i12 = i11 - paddingBottom;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
            LinearLayout linearLayout = this.f7370x;
            if (linearLayout != null && this.f7369w == null) {
                if (this.f7363C) {
                    this.f7370x.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                    int measuredWidth = this.f7370x.getMeasuredWidth();
                    if (measuredWidth <= paddingLeft) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        paddingLeft -= measuredWidth;
                    }
                    LinearLayout linearLayout2 = this.f7370x;
                    if (z3) {
                        i9 = 0;
                    } else {
                        i9 = 8;
                    }
                    linearLayout2.setVisibility(i9);
                } else {
                    linearLayout.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), makeMeasureSpec);
                    paddingLeft = Math.max(0, paddingLeft - linearLayout.getMeasuredWidth());
                }
            }
            View view = this.f7369w;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                int i13 = layoutParams.width;
                if (i13 != -2) {
                    i8 = 1073741824;
                } else {
                    i8 = Integer.MIN_VALUE;
                }
                if (i13 >= 0) {
                    paddingLeft = Math.min(i13, paddingLeft);
                }
                int i14 = layoutParams.height;
                if (i14 == -2) {
                    i10 = Integer.MIN_VALUE;
                }
                if (i14 >= 0) {
                    i12 = Math.min(i14, i12);
                }
                this.f7369w.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i8), View.MeasureSpec.makeMeasureSpec(i12, i10));
            }
            if (this.f7364r <= 0) {
                int childCount = getChildCount();
                int i15 = 0;
                for (int i16 = 0; i16 < childCount; i16++) {
                    int measuredHeight = getChildAt(i16).getMeasuredHeight() + paddingBottom;
                    if (measuredHeight > i15) {
                        i15 = measuredHeight;
                    }
                }
                setMeasuredDimension(size, i15);
                return;
            }
            setMeasuredDimension(size, i11);
        } else {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f7365s = false;
        }
        if (!this.f7365s) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f7365s = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f7365s = false;
        return true;
    }

    public void setContentHeight(int i6) {
        this.f7364r = i6;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f7369w;
        if (view2 != null) {
            removeView(view2);
        }
        this.f7369w = view;
        if (!(view == null || (linearLayout = this.f7370x) == null)) {
            removeView(linearLayout);
            this.f7370x = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f7368v = charSequence;
        a();
    }

    public void setTitle(CharSequence charSequence) {
        this.f7367u = charSequence;
        a();
        H.f(this, charSequence);
    }

    public void setTitleOptional(boolean z3) {
        if (z3 != this.f7363C) {
            requestLayout();
        }
        this.f7363C = z3;
    }

    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
