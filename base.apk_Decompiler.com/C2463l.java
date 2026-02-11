package n;

import M1.A0;
import P5.d;
import Q3.A;
import Q3.L;
import S3.B;
import V4.i;
import W1.l;
import Y0.V;
import Z.b;
import a.C0491a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import com.stoopidideas.attendex.R;
import i.a;

/* renamed from: n.l  reason: case insensitive filesystem */
public abstract class C2463l extends AutoCompleteTextView {

    /* renamed from: u  reason: collision with root package name */
    public static final int[] f20748u = {16843126};

    /* renamed from: r  reason: collision with root package name */
    public final L f20749r;

    /* renamed from: s  reason: collision with root package name */
    public final A0 f20750s;

    /* renamed from: t  reason: collision with root package name */
    public final l f20751t;

    /* JADX INFO: finally extract failed */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2463l(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.autoCompleteTextViewStyle);
        C2419E0.a(context);
        C2417D0.a(getContext(), this);
        V x6 = V.x(getContext(), attributeSet, f20748u, R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) x6.f6798t).hasValue(0)) {
            setDropDownBackgroundDrawable(x6.p(0));
        }
        x6.z();
        L l5 = new L((View) this);
        this.f20749r = l5;
        l5.p(attributeSet, R.attr.autoCompleteTextViewStyle);
        A0 a02 = new A0(this);
        this.f20750s = a02;
        a02.d(attributeSet, R.attr.autoCompleteTextViewStyle);
        a02.b();
        l lVar = new l(this);
        this.f20751t = lVar;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, a.f19785g, R.attr.autoCompleteTextViewStyle, 0);
        try {
            boolean z3 = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
            obtainStyledAttributes.recycle();
            lVar.x(z3);
            KeyListener keyListener = getKeyListener();
            if (!(keyListener instanceof NumberKeyListener)) {
                boolean isFocusable = super.isFocusable();
                boolean isClickable = super.isClickable();
                boolean isLongClickable = super.isLongClickable();
                int inputType = super.getInputType();
                KeyListener s6 = lVar.s(keyListener);
                if (s6 != keyListener) {
                    super.setKeyListener(s6);
                    super.setRawInputType(inputType);
                    super.setFocusable(isFocusable);
                    super.setClickable(isClickable);
                    super.setLongClickable(isLongClickable);
                }
            }
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        L l5 = this.f20749r;
        if (l5 != null) {
            l5.m();
        }
        A0 a02 = this.f20750s;
        if (a02 != null) {
            a02.b();
        }
    }

    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return d.G(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        B b6;
        L l5 = this.f20749r;
        if (l5 == null || (b6 = (B) l5.f5172e) == null) {
            return null;
        }
        return (ColorStateList) b6.f5493c;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        B b6;
        L l5 = this.f20749r;
        if (l5 == null || (b6 = (B) l5.f5172e) == null) {
            return null;
        }
        return (PorterDuff.Mode) b6.f5494d;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        B b6 = (B) this.f20750s.f2855k;
        if (b6 != null) {
            return (ColorStateList) b6.f5493c;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        B b6 = (B) this.f20750s.f2855k;
        if (b6 != null) {
            return (PorterDuff.Mode) b6.f5494d;
        }
        return null;
    }

    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (onCreateInputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            }
        }
        A a6 = (A) this.f20751t.f6343s;
        if (onCreateInputConnection == null) {
            a6.getClass();
            return null;
        }
        i iVar = (i) a6.f5106s;
        iVar.getClass();
        if (onCreateInputConnection instanceof b) {
            return onCreateInputConnection;
        }
        return new b((C2463l) iVar.f6147s, onCreateInputConnection, editorInfo);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        L l5 = this.f20749r;
        if (l5 != null) {
            l5.q();
        }
    }

    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        L l5 = this.f20749r;
        if (l5 != null) {
            l5.r(i6);
        }
    }

    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        A0 a02 = this.f20750s;
        if (a02 != null) {
            a02.b();
        }
    }

    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        A0 a02 = this.f20750s;
        if (a02 != null) {
            a02.b();
        }
    }

    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(d.I(callback, this));
    }

    public void setDropDownBackgroundResource(int i6) {
        setDropDownBackgroundDrawable(C0491a.o(getContext(), i6));
    }

    public void setEmojiCompatEnabled(boolean z3) {
        this.f20751t.x(z3);
    }

    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f20751t.s(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        L l5 = this.f20749r;
        if (l5 != null) {
            l5.u(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        L l5 = this.f20749r;
        if (l5 != null) {
            l5.v(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        A0 a02 = this.f20750s;
        a02.i(colorStateList);
        a02.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        A0 a02 = this.f20750s;
        a02.j(mode);
        a02.b();
    }

    public final void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        A0 a02 = this.f20750s;
        if (a02 != null) {
            a02.e(context, i6);
        }
    }
}
