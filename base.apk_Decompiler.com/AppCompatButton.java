package androidx.appcompat.widget;

import M1.A0;
import P5.d;
import Q3.L;
import S3.B;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.TextView;
import com.stoopidideas.attendex.R;
import n.C2417D0;
import n.C2419E0;
import n.C2423H;
import n.C2467n;
import n.T0;
import x3.u0;

public class AppCompatButton extends Button {

    /* renamed from: r  reason: collision with root package name */
    public final L f7406r;

    /* renamed from: s  reason: collision with root package name */
    public final A0 f7407s;

    /* renamed from: t  reason: collision with root package name */
    public C2467n f7408t;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AppCompatButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyle);
        C2419E0.a(context);
        C2417D0.a(getContext(), this);
        L l5 = new L((View) this);
        this.f7406r = l5;
        l5.p(attributeSet, R.attr.buttonStyle);
        A0 a02 = new A0(this);
        this.f7407s = a02;
        a02.d(attributeSet, R.attr.buttonStyle);
        a02.b();
        getEmojiTextViewHelper().a(attributeSet, R.attr.buttonStyle);
    }

    private C2467n getEmojiTextViewHelper() {
        if (this.f7408t == null) {
            this.f7408t = new C2467n(this);
        }
        return this.f7408t;
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        L l5 = this.f7406r;
        if (l5 != null) {
            l5.m();
        }
        A0 a02 = this.f7407s;
        if (a02 != null) {
            a02.b();
        }
    }

    public int getAutoSizeMaxTextSize() {
        if (T0.f20666a) {
            return super.getAutoSizeMaxTextSize();
        }
        A0 a02 = this.f7407s;
        if (a02 != null) {
            return Math.round(((C2423H) a02.f2856l).f20591e);
        }
        return -1;
    }

    public int getAutoSizeMinTextSize() {
        if (T0.f20666a) {
            return super.getAutoSizeMinTextSize();
        }
        A0 a02 = this.f7407s;
        if (a02 != null) {
            return Math.round(((C2423H) a02.f2856l).f20590d);
        }
        return -1;
    }

    public int getAutoSizeStepGranularity() {
        if (T0.f20666a) {
            return super.getAutoSizeStepGranularity();
        }
        A0 a02 = this.f7407s;
        if (a02 != null) {
            return Math.round(((C2423H) a02.f2856l).f20589c);
        }
        return -1;
    }

    public int[] getAutoSizeTextAvailableSizes() {
        if (T0.f20666a) {
            return super.getAutoSizeTextAvailableSizes();
        }
        A0 a02 = this.f7407s;
        if (a02 != null) {
            return ((C2423H) a02.f2856l).f20592f;
        }
        return new int[0];
    }

    public int getAutoSizeTextType() {
        if (!T0.f20666a) {
            A0 a02 = this.f7407s;
            if (a02 != null) {
                return ((C2423H) a02.f2856l).f20587a;
            }
            return 0;
        } else if (super.getAutoSizeTextType() == 1) {
            return 1;
        } else {
            return 0;
        }
    }

    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return d.G(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        B b6;
        L l5 = this.f7406r;
        if (l5 == null || (b6 = (B) l5.f5172e) == null) {
            return null;
        }
        return (ColorStateList) b6.f5493c;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        B b6;
        L l5 = this.f7406r;
        if (l5 == null || (b6 = (B) l5.f5172e) == null) {
            return null;
        }
        return (PorterDuff.Mode) b6.f5494d;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        B b6 = (B) this.f7407s.f2855k;
        if (b6 != null) {
            return (ColorStateList) b6.f5493c;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        B b6 = (B) this.f7407s.f2855k;
        if (b6 != null) {
            return (PorterDuff.Mode) b6.f5494d;
        }
        return null;
    }

    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    public final void onLayout(boolean z3, int i6, int i7, int i8, int i9) {
        super.onLayout(z3, i6, i7, i8, i9);
        A0 a02 = this.f7407s;
        if (a02 != null && !T0.f20666a) {
            ((C2423H) a02.f2856l).a();
        }
    }

    public final void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        super.onTextChanged(charSequence, i6, i7, i8);
        A0 a02 = this.f7407s;
        if (a02 != null && !T0.f20666a) {
            C2423H h6 = (C2423H) a02.f2856l;
            if (h6.f20587a != 0) {
                h6.a();
            }
        }
    }

    public void setAllCaps(boolean z3) {
        super.setAllCaps(z3);
        ((u0) getEmojiTextViewHelper().f20764b.f6343s).z(z3);
    }

    public final void setAutoSizeTextTypeUniformWithConfiguration(int i6, int i7, int i8, int i9) {
        if (T0.f20666a) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i6, i7, i8, i9);
            return;
        }
        A0 a02 = this.f7407s;
        if (a02 != null) {
            a02.f(i6, i7, i8, i9);
        }
    }

    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i6) {
        if (T0.f20666a) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i6);
            return;
        }
        A0 a02 = this.f7407s;
        if (a02 != null) {
            a02.g(iArr, i6);
        }
    }

    public void setAutoSizeTextTypeWithDefaults(int i6) {
        if (T0.f20666a) {
            super.setAutoSizeTextTypeWithDefaults(i6);
            return;
        }
        A0 a02 = this.f7407s;
        if (a02 != null) {
            a02.h(i6);
        }
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        L l5 = this.f7406r;
        if (l5 != null) {
            l5.q();
        }
    }

    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        L l5 = this.f7406r;
        if (l5 != null) {
            l5.r(i6);
        }
    }

    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(d.I(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z3) {
        ((u0) getEmojiTextViewHelper().f20764b.f6343s).A(z3);
    }

    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((u0) getEmojiTextViewHelper().f20764b.f6343s).k(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z3) {
        A0 a02 = this.f7407s;
        if (a02 != null) {
            ((TextView) a02.f2849d).setAllCaps(z3);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        L l5 = this.f7406r;
        if (l5 != null) {
            l5.u(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        L l5 = this.f7406r;
        if (l5 != null) {
            l5.v(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        A0 a02 = this.f7407s;
        a02.i(colorStateList);
        a02.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        A0 a02 = this.f7407s;
        a02.j(mode);
        a02.b();
    }

    public final void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        A0 a02 = this.f7407s;
        if (a02 != null) {
            a02.e(context, i6);
        }
    }

    public final void setTextSize(int i6, float f6) {
        boolean z3 = T0.f20666a;
        if (z3) {
            super.setTextSize(i6, f6);
            return;
        }
        A0 a02 = this.f7407s;
        if (a02 != null && !z3) {
            C2423H h6 = (C2423H) a02.f2856l;
            if (h6.f20587a == 0) {
                h6.f(f6, i6);
            }
        }
    }
}
