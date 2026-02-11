package androidx.appcompat.widget;

import N.H;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.stoopidideas.attendex.R;
import i.a;
import java.lang.reflect.Field;

public class ButtonBarLayout extends LinearLayout {

    /* renamed from: r  reason: collision with root package name */
    public boolean f7409r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f7410s;

    /* renamed from: t  reason: collision with root package name */
    public int f7411t = -1;

    public ButtonBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int[] iArr = a.f19787i;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        H.d(this, context, iArr, attributeSet, obtainStyledAttributes, 0);
        this.f7409r = obtainStyledAttributes.getBoolean(0, true);
        obtainStyledAttributes.recycle();
        if (getOrientation() == 1) {
            setStacked(this.f7409r);
        }
    }

    private void setStacked(boolean z3) {
        int i6;
        int i7;
        if (this.f7410s == z3) {
            return;
        }
        if (!z3 || this.f7409r) {
            this.f7410s = z3;
            setOrientation(z3 ? 1 : 0);
            if (z3) {
                i6 = 8388613;
            } else {
                i6 = 80;
            }
            setGravity(i6);
            View findViewById = findViewById(R.id.spacer);
            if (findViewById != null) {
                if (z3) {
                    i7 = 8;
                } else {
                    i7 = 4;
                }
                findViewById.setVisibility(i7);
            }
            for (int childCount = getChildCount() - 2; childCount >= 0; childCount--) {
                bringChildToFront(getChildAt(childCount));
            }
        }
    }

    public final void onMeasure(int i6, int i7) {
        boolean z3;
        int i8;
        int i9;
        int size = View.MeasureSpec.getSize(i6);
        int i10 = 0;
        if (this.f7409r) {
            if (size > this.f7411t && this.f7410s) {
                setStacked(false);
            }
            this.f7411t = size;
        }
        if (this.f7410s || View.MeasureSpec.getMode(i6) != 1073741824) {
            i8 = i6;
            z3 = false;
        } else {
            i8 = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
            z3 = true;
        }
        super.onMeasure(i8, i7);
        if (this.f7409r && !this.f7410s && (getMeasuredWidthAndState() & -16777216) == 16777216) {
            setStacked(true);
            z3 = true;
        }
        if (z3) {
            super.onMeasure(i6, i7);
        }
        int childCount = getChildCount();
        int i11 = 0;
        while (true) {
            i9 = -1;
            if (i11 >= childCount) {
                i11 = -1;
                break;
            } else if (getChildAt(i11).getVisibility() == 0) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 >= 0) {
            View childAt = getChildAt(i11);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight() + getPaddingTop() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (this.f7410s) {
                int i12 = i11 + 1;
                int childCount2 = getChildCount();
                while (true) {
                    if (i12 >= childCount2) {
                        break;
                    } else if (getChildAt(i12).getVisibility() == 0) {
                        i9 = i12;
                        break;
                    } else {
                        i12++;
                    }
                }
                if (i9 >= 0) {
                    i10 = getChildAt(i9).getPaddingTop() + ((int) (getResources().getDisplayMetrics().density * 16.0f)) + measuredHeight;
                } else {
                    i10 = measuredHeight;
                }
            } else {
                i10 = getPaddingBottom() + measuredHeight;
            }
        }
        Field field = H.f3262a;
        if (getMinimumHeight() != i10) {
            setMinimumHeight(i10);
            if (i7 == 0) {
                super.onMeasure(i6, i7);
            }
        }
    }

    public void setAllowStacking(boolean z3) {
        if (this.f7409r != z3) {
            this.f7409r = z3;
            if (!z3 && this.f7410s) {
                setStacked(false);
            }
            requestLayout();
        }
    }
}
