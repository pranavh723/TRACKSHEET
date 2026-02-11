package n;

import G.e;
import L.a;
import M1.A0;
import P5.d;
import Q3.A;
import Q3.L;
import S3.B;
import V4.i;
import a.C0491a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v4.media.session.b;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import x3.u0;

/* renamed from: n.A  reason: case insensitive filesystem */
public class C2410A extends TextView {

    /* renamed from: r  reason: collision with root package name */
    public final L f20548r;

    /* renamed from: s  reason: collision with root package name */
    public final A0 f20549s;

    /* renamed from: t  reason: collision with root package name */
    public final i f20550t;

    /* renamed from: u  reason: collision with root package name */
    public C2467n f20551u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f20552v;

    /* renamed from: w  reason: collision with root package name */
    public A f20553w;

    /* renamed from: x  reason: collision with root package name */
    public Future f20554x;

    public C2410A(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842884);
    }

    private C2467n getEmojiTextViewHelper() {
        if (this.f20551u == null) {
            this.f20551u = new C2467n(this);
        }
        return this.f20551u;
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        L l5 = this.f20548r;
        if (l5 != null) {
            l5.m();
        }
        A0 a02 = this.f20549s;
        if (a02 != null) {
            a02.b();
        }
    }

    public int getAutoSizeMaxTextSize() {
        if (T0.f20666a) {
            return super.getAutoSizeMaxTextSize();
        }
        A0 a02 = this.f20549s;
        if (a02 != null) {
            return Math.round(((C2423H) a02.f2856l).f20591e);
        }
        return -1;
    }

    public int getAutoSizeMinTextSize() {
        if (T0.f20666a) {
            return super.getAutoSizeMinTextSize();
        }
        A0 a02 = this.f20549s;
        if (a02 != null) {
            return Math.round(((C2423H) a02.f2856l).f20590d);
        }
        return -1;
    }

    public int getAutoSizeStepGranularity() {
        if (T0.f20666a) {
            return super.getAutoSizeStepGranularity();
        }
        A0 a02 = this.f20549s;
        if (a02 != null) {
            return Math.round(((C2423H) a02.f2856l).f20589c);
        }
        return -1;
    }

    public int[] getAutoSizeTextAvailableSizes() {
        if (T0.f20666a) {
            return super.getAutoSizeTextAvailableSizes();
        }
        A0 a02 = this.f20549s;
        if (a02 != null) {
            return ((C2423H) a02.f2856l).f20592f;
        }
        return new int[0];
    }

    public int getAutoSizeTextType() {
        if (!T0.f20666a) {
            A0 a02 = this.f20549s;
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

    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public C2485y getSuperCaller() {
        if (this.f20553w == null) {
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 28) {
                this.f20553w = new C2486z(this);
            } else if (i6 >= 26) {
                this.f20553w = new A(16, (Object) this);
            }
        }
        return this.f20553w;
    }

    public ColorStateList getSupportBackgroundTintList() {
        B b6;
        L l5 = this.f20548r;
        if (l5 == null || (b6 = (B) l5.f5172e) == null) {
            return null;
        }
        return (ColorStateList) b6.f5493c;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        B b6;
        L l5 = this.f20548r;
        if (l5 == null || (b6 = (B) l5.f5172e) == null) {
            return null;
        }
        return (PorterDuff.Mode) b6.f5494d;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        B b6 = (B) this.f20549s.f2855k;
        if (b6 != null) {
            return (ColorStateList) b6.f5493c;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        B b6 = (B) this.f20549s.f2855k;
        if (b6 != null) {
            return (PorterDuff.Mode) b6.f5494d;
        }
        return null;
    }

    public CharSequence getText() {
        o();
        return super.getText();
    }

    public TextClassifier getTextClassifier() {
        i iVar;
        if (Build.VERSION.SDK_INT >= 28 || (iVar = this.f20550t) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) iVar.f6148t;
        if (textClassifier == null) {
            return C2475r.a((C2410A) iVar.f6147s);
        }
        return textClassifier;
    }

    public a getTextMetricsParamsCompat() {
        return d.s(this);
    }

    public final void o() {
        Future future = this.f20554x;
        if (future != null) {
            try {
                this.f20554x = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                } else if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                } else {
                    d.s(this);
                    throw null;
                }
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i6;
        int i7;
        CharSequence charSequence;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f20549s.getClass();
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 30 && onCreateInputConnection != null) {
            CharSequence text = getText();
            if (i8 >= 30) {
                H.a.f(editorInfo, text);
            } else {
                text.getClass();
                if (i8 >= 30) {
                    H.a.f(editorInfo, text);
                } else {
                    int i9 = editorInfo.initialSelStart;
                    int i10 = editorInfo.initialSelEnd;
                    if (i9 > i10) {
                        i6 = i10;
                    } else {
                        i6 = i9;
                    }
                    if (i9 <= i10) {
                        i9 = i10;
                    }
                    int length = text.length();
                    if (i6 < 0 || i9 > length) {
                        b.I(editorInfo, (CharSequence) null, 0, 0);
                    } else {
                        int i11 = editorInfo.inputType & 4095;
                        if (i11 == 129 || i11 == 225 || i11 == 18) {
                            b.I(editorInfo, (CharSequence) null, 0, 0);
                        } else if (length <= 2048) {
                            b.I(editorInfo, text, i6, i9);
                        } else {
                            int i12 = i9 - i6;
                            if (i12 > 1024) {
                                i7 = 0;
                            } else {
                                i7 = i12;
                            }
                            int i13 = 2048 - i7;
                            int min = Math.min(text.length() - i9, i13 - Math.min(i6, (int) (((double) i13) * 0.8d)));
                            int min2 = Math.min(i6, i13 - min);
                            int i14 = i6 - min2;
                            if (Character.isLowSurrogate(text.charAt(i14))) {
                                i14++;
                                min2--;
                            }
                            if (Character.isHighSurrogate(text.charAt((i9 + min) - 1))) {
                                min--;
                            }
                            int i15 = min2 + i7;
                            int i16 = i15 + min;
                            if (i7 != i12) {
                                charSequence = TextUtils.concat(new CharSequence[]{text.subSequence(i14, i14 + min2), text.subSequence(i9, min + i9)});
                            } else {
                                charSequence = text.subSequence(i14, i16 + i14);
                            }
                            b.I(editorInfo, charSequence, min2, i15);
                        }
                    }
                }
            }
        }
        if (onCreateInputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            }
        }
        return onCreateInputConnection;
    }

    public final void onLayout(boolean z3, int i6, int i7, int i8, int i9) {
        super.onLayout(z3, i6, i7, i8, i9);
        A0 a02 = this.f20549s;
        if (a02 != null && !T0.f20666a) {
            ((C2423H) a02.f2856l).a();
        }
    }

    public void onMeasure(int i6, int i7) {
        o();
        super.onMeasure(i6, i7);
    }

    public final void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        super.onTextChanged(charSequence, i6, i7, i8);
        A0 a02 = this.f20549s;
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
        A0 a02 = this.f20549s;
        if (a02 != null) {
            a02.f(i6, i7, i8, i9);
        }
    }

    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i6) {
        if (T0.f20666a) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i6);
            return;
        }
        A0 a02 = this.f20549s;
        if (a02 != null) {
            a02.g(iArr, i6);
        }
    }

    public void setAutoSizeTextTypeWithDefaults(int i6) {
        if (T0.f20666a) {
            super.setAutoSizeTextTypeWithDefaults(i6);
            return;
        }
        A0 a02 = this.f20549s;
        if (a02 != null) {
            a02.h(i6);
        }
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        L l5 = this.f20548r;
        if (l5 != null) {
            l5.q();
        }
    }

    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        L l5 = this.f20548r;
        if (l5 != null) {
            l5.r(i6);
        }
    }

    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        A0 a02 = this.f20549s;
        if (a02 != null) {
            a02.b();
        }
    }

    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        A0 a02 = this.f20549s;
        if (a02 != null) {
            a02.b();
        }
    }

    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        A0 a02 = this.f20549s;
        if (a02 != null) {
            a02.b();
        }
    }

    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        A0 a02 = this.f20549s;
        if (a02 != null) {
            a02.b();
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

    public void setFirstBaselineToTopHeight(int i6) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().s(i6);
        } else {
            d.z(this, i6);
        }
    }

    public void setLastBaselineToBottomHeight(int i6) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().f(i6);
        } else {
            d.A(this, i6);
        }
    }

    public void setLineHeight(int i6) {
        if (i6 >= 0) {
            int fontMetricsInt = getPaint().getFontMetricsInt((Paint.FontMetricsInt) null);
            if (i6 != fontMetricsInt) {
                setLineSpacing((float) (i6 - fontMetricsInt), 1.0f);
                return;
            }
            return;
        }
        throw new IllegalArgumentException();
    }

    public void setPrecomputedText(L.b bVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        d.s(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        L l5 = this.f20548r;
        if (l5 != null) {
            l5.u(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        L l5 = this.f20548r;
        if (l5 != null) {
            l5.v(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        A0 a02 = this.f20549s;
        a02.i(colorStateList);
        a02.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        A0 a02 = this.f20549s;
        a02.j(mode);
        a02.b();
    }

    public final void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        A0 a02 = this.f20549s;
        if (a02 != null) {
            a02.e(context, i6);
        }
    }

    public void setTextClassifier(TextClassifier textClassifier) {
        i iVar;
        if (Build.VERSION.SDK_INT >= 28 || (iVar = this.f20550t) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            iVar.f6148t = textClassifier;
        }
    }

    public void setTextFuture(Future<L.b> future) {
        this.f20554x = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(a aVar) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = aVar.f2640b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i6 = 1;
        if (!(textDirectionHeuristic2 == textDirectionHeuristic3 || textDirectionHeuristic2 == (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR))) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i6 = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i6 = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i6 = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i6 = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i6 = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i6 = 7;
            }
        }
        setTextDirection(i6);
        getPaint().set(aVar.f2639a);
        setBreakStrategy(aVar.f2641c);
        setHyphenationFrequency(aVar.f2642d);
    }

    public final void setTextSize(int i6, float f6) {
        boolean z3 = T0.f20666a;
        if (z3) {
            super.setTextSize(i6, f6);
            return;
        }
        A0 a02 = this.f20549s;
        if (a02 != null && !z3) {
            C2423H h6 = (C2423H) a02.f2856l;
            if (h6.f20587a == 0) {
                h6.f(f6, i6);
            }
        }
    }

    public final void setTypeface(Typeface typeface, int i6) {
        Typeface typeface2;
        if (!this.f20552v) {
            if (typeface == null || i6 <= 0) {
                typeface2 = null;
            } else {
                Context context = getContext();
                d dVar = e.f2086a;
                if (context != null) {
                    typeface2 = Typeface.create(typeface, i6);
                } else {
                    throw new IllegalArgumentException("Context cannot be null");
                }
            }
            this.f20552v = true;
            if (typeface2 != null) {
                typeface = typeface2;
            }
            try {
                super.setTypeface(typeface, i6);
            } finally {
                this.f20552v = false;
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2410A(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        C2419E0.a(context);
        this.f20552v = false;
        this.f20553w = null;
        C2417D0.a(getContext(), this);
        L l5 = new L((View) this);
        this.f20548r = l5;
        l5.p(attributeSet, i6);
        A0 a02 = new A0(this);
        this.f20549s = a02;
        a02.d(attributeSet, i6);
        a02.b();
        i iVar = new i(23, false);
        iVar.f6147s = this;
        this.f20550t = iVar;
        getEmojiTextViewHelper().a(attributeSet, i6);
    }

    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i6, int i7, int i8, int i9) {
        Context context = getContext();
        Drawable drawable = null;
        Drawable o6 = i6 != 0 ? C0491a.o(context, i6) : null;
        Drawable o7 = i7 != 0 ? C0491a.o(context, i7) : null;
        Drawable o8 = i8 != 0 ? C0491a.o(context, i8) : null;
        if (i9 != 0) {
            drawable = C0491a.o(context, i9);
        }
        setCompoundDrawablesRelativeWithIntrinsicBounds(o6, o7, o8, drawable);
        A0 a02 = this.f20549s;
        if (a02 != null) {
            a02.b();
        }
    }

    public final void setCompoundDrawablesWithIntrinsicBounds(int i6, int i7, int i8, int i9) {
        Context context = getContext();
        Drawable drawable = null;
        Drawable o6 = i6 != 0 ? C0491a.o(context, i6) : null;
        Drawable o7 = i7 != 0 ? C0491a.o(context, i7) : null;
        Drawable o8 = i8 != 0 ? C0491a.o(context, i8) : null;
        if (i9 != 0) {
            drawable = C0491a.o(context, i9);
        }
        setCompoundDrawablesWithIntrinsicBounds(o6, o7, o8, drawable);
        A0 a02 = this.f20549s;
        if (a02 != null) {
            a02.b();
        }
    }
}
