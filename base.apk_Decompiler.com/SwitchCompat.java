package androidx.appcompat.widget;

import J0.C0121c;
import N.C0224w;
import N.H;
import P5.d;
import X.j;
import Z.h;
import a.C0491a;
import android.animation.ObjectAnimator;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.view.ActionMode;
import android.view.VelocityTracker;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import com.stoopidideas.attendex.R;
import java.lang.reflect.Field;
import k.C2376a;
import n.C2415C0;
import n.C2428M;
import n.C2467n;
import n.T0;
import x3.u0;

public class SwitchCompat extends CompoundButton {

    /* renamed from: l0  reason: collision with root package name */
    public static final C0121c f7460l0 = new C0121c(7, Float.class, "thumbPos");

    /* renamed from: m0  reason: collision with root package name */
    public static final int[] f7461m0 = {16842912};

    /* renamed from: A  reason: collision with root package name */
    public boolean f7462A = false;

    /* renamed from: B  reason: collision with root package name */
    public int f7463B;

    /* renamed from: C  reason: collision with root package name */
    public int f7464C;

    /* renamed from: D  reason: collision with root package name */
    public int f7465D;
    public boolean E;

    /* renamed from: F  reason: collision with root package name */
    public CharSequence f7466F;

    /* renamed from: G  reason: collision with root package name */
    public CharSequence f7467G;

    /* renamed from: H  reason: collision with root package name */
    public CharSequence f7468H;
    public CharSequence I;

    /* renamed from: J  reason: collision with root package name */
    public boolean f7469J;

    /* renamed from: K  reason: collision with root package name */
    public int f7470K;

    /* renamed from: L  reason: collision with root package name */
    public final int f7471L;

    /* renamed from: M  reason: collision with root package name */
    public float f7472M;

    /* renamed from: N  reason: collision with root package name */
    public float f7473N;

    /* renamed from: O  reason: collision with root package name */
    public final VelocityTracker f7474O = VelocityTracker.obtain();

    /* renamed from: P  reason: collision with root package name */
    public final int f7475P;

    /* renamed from: Q  reason: collision with root package name */
    public float f7476Q;

    /* renamed from: R  reason: collision with root package name */
    public int f7477R;

    /* renamed from: S  reason: collision with root package name */
    public int f7478S;

    /* renamed from: T  reason: collision with root package name */
    public int f7479T;
    public int U;

    /* renamed from: V  reason: collision with root package name */
    public int f7480V;

    /* renamed from: W  reason: collision with root package name */
    public int f7481W;

    /* renamed from: a0  reason: collision with root package name */
    public int f7482a0;

    /* renamed from: b0  reason: collision with root package name */
    public boolean f7483b0;

    /* renamed from: c0  reason: collision with root package name */
    public final TextPaint f7484c0;

    /* renamed from: d0  reason: collision with root package name */
    public final ColorStateList f7485d0;

    /* renamed from: e0  reason: collision with root package name */
    public StaticLayout f7486e0;

    /* renamed from: f0  reason: collision with root package name */
    public StaticLayout f7487f0;

    /* renamed from: g0  reason: collision with root package name */
    public final C2376a f7488g0;

    /* renamed from: h0  reason: collision with root package name */
    public ObjectAnimator f7489h0;

    /* renamed from: i0  reason: collision with root package name */
    public C2467n f7490i0;

    /* renamed from: j0  reason: collision with root package name */
    public h f7491j0;
    public final Rect k0;

    /* renamed from: r  reason: collision with root package name */
    public Drawable f7492r;

    /* renamed from: s  reason: collision with root package name */
    public ColorStateList f7493s = null;

    /* renamed from: t  reason: collision with root package name */
    public PorterDuff.Mode f7494t = null;

    /* renamed from: u  reason: collision with root package name */
    public boolean f7495u = false;

    /* renamed from: v  reason: collision with root package name */
    public boolean f7496v = false;

    /* renamed from: w  reason: collision with root package name */
    public Drawable f7497w;

    /* renamed from: x  reason: collision with root package name */
    public ColorStateList f7498x = null;

    /* renamed from: y  reason: collision with root package name */
    public PorterDuff.Mode f7499y = null;

    /* renamed from: z  reason: collision with root package name */
    public boolean f7500z = false;

    /* JADX WARNING: type inference failed for: r14v11, types: [java.lang.Object, k.a] */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x010e, code lost:
        r4 = a.C0491a.m(r1, (r4 = r15.getResourceId(3, 0)));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SwitchCompat(android.content.Context r14, android.util.AttributeSet r15) {
        /*
            r13 = this;
            r5 = 2130903605(0x7f030235, float:1.7414033E38)
            r13.<init>(r14, r15, r5)
            r6 = 0
            r13.f7493s = r6
            r13.f7494t = r6
            r7 = 0
            r13.f7495u = r7
            r13.f7496v = r7
            r13.f7498x = r6
            r13.f7499y = r6
            r13.f7500z = r7
            r13.f7462A = r7
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r13.f7474O = r0
            r8 = 1
            r13.f7483b0 = r8
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r13.k0 = r0
            android.content.Context r0 = r13.getContext()
            n.C2417D0.a(r0, r13)
            android.text.TextPaint r9 = new android.text.TextPaint
            r9.<init>(r8)
            r13.f7484c0 = r9
            android.content.res.Resources r0 = r13.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.density
            r9.density = r0
            int[] r2 = i.a.f19795r
            Y0.V r10 = Y0.V.x(r14, r15, r2, r5)
            java.lang.Object r0 = r10.f6798t
            r4 = r0
            android.content.res.TypedArray r4 = (android.content.res.TypedArray) r4
            r0 = r13
            r1 = r14
            r3 = r15
            N.H.d(r0, r1, r2, r3, r4, r5)
            r14 = 2
            android.graphics.drawable.Drawable r15 = r10.p(r14)
            r0.f7492r = r15
            if (r15 == 0) goto L_0x005f
            r15.setCallback(r13)
        L_0x005f:
            r15 = 11
            android.graphics.drawable.Drawable r15 = r10.p(r15)
            r0.f7497w = r15
            if (r15 == 0) goto L_0x006c
            r15.setCallback(r13)
        L_0x006c:
            java.lang.Object r15 = r10.f6798t
            android.content.res.TypedArray r15 = (android.content.res.TypedArray) r15
            java.lang.CharSequence r2 = r15.getText(r7)
            r13.setTextOnInternal(r2)
            java.lang.CharSequence r2 = r15.getText(r8)
            r13.setTextOffInternal(r2)
            r2 = 3
            boolean r4 = r15.getBoolean(r2, r8)
            r0.f7469J = r4
            r4 = 8
            int r4 = r15.getDimensionPixelSize(r4, r7)
            r0.f7463B = r4
            r4 = 5
            int r4 = r15.getDimensionPixelSize(r4, r7)
            r0.f7464C = r4
            r4 = 6
            int r4 = r15.getDimensionPixelSize(r4, r7)
            r0.f7465D = r4
            r4 = 4
            boolean r4 = r15.getBoolean(r4, r7)
            r0.E = r4
            r4 = 9
            android.content.res.ColorStateList r4 = r10.o(r4)
            if (r4 == 0) goto L_0x00ae
            r0.f7493s = r4
            r0.f7495u = r8
        L_0x00ae:
            r4 = 10
            r11 = -1
            int r4 = r15.getInt(r4, r11)
            android.graphics.PorterDuff$Mode r4 = n.C2428M.c(r4, r6)
            android.graphics.PorterDuff$Mode r12 = r0.f7494t
            if (r12 == r4) goto L_0x00c1
            r0.f7494t = r4
            r0.f7496v = r8
        L_0x00c1:
            boolean r4 = r0.f7495u
            if (r4 != 0) goto L_0x00c9
            boolean r4 = r0.f7496v
            if (r4 == 0) goto L_0x00cc
        L_0x00c9:
            r13.a()
        L_0x00cc:
            r4 = 12
            android.content.res.ColorStateList r4 = r10.o(r4)
            if (r4 == 0) goto L_0x00d8
            r0.f7498x = r4
            r0.f7500z = r8
        L_0x00d8:
            r4 = 13
            int r4 = r15.getInt(r4, r11)
            android.graphics.PorterDuff$Mode r4 = n.C2428M.c(r4, r6)
            android.graphics.PorterDuff$Mode r12 = r0.f7499y
            if (r12 == r4) goto L_0x00ea
            r0.f7499y = r4
            r0.f7462A = r8
        L_0x00ea:
            boolean r4 = r0.f7500z
            if (r4 != 0) goto L_0x00f2
            boolean r4 = r0.f7462A
            if (r4 == 0) goto L_0x00f5
        L_0x00f2:
            r13.b()
        L_0x00f5:
            r4 = 7
            int r15 = r15.getResourceId(r4, r7)
            if (r15 == 0) goto L_0x01b6
            int[] r4 = i.a.f19796s
            android.content.res.TypedArray r15 = r1.obtainStyledAttributes(r15, r4)
            boolean r4 = r15.hasValue(r2)
            if (r4 == 0) goto L_0x0115
            int r4 = r15.getResourceId(r2, r7)
            if (r4 == 0) goto L_0x0115
            android.content.res.ColorStateList r4 = a.C0491a.m(r1, r4)
            if (r4 == 0) goto L_0x0115
            goto L_0x0119
        L_0x0115:
            android.content.res.ColorStateList r4 = r15.getColorStateList(r2)
        L_0x0119:
            if (r4 == 0) goto L_0x011e
            r0.f7485d0 = r4
            goto L_0x0124
        L_0x011e:
            android.content.res.ColorStateList r4 = r13.getTextColors()
            r0.f7485d0 = r4
        L_0x0124:
            int r4 = r15.getDimensionPixelSize(r7, r7)
            if (r4 == 0) goto L_0x0139
            float r4 = (float) r4
            float r12 = r9.getTextSize()
            int r12 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r12 == 0) goto L_0x0139
            r9.setTextSize(r4)
            r13.requestLayout()
        L_0x0139:
            int r4 = r15.getInt(r8, r11)
            int r11 = r15.getInt(r14, r11)
            if (r4 == r8) goto L_0x014f
            if (r4 == r14) goto L_0x014c
            if (r4 == r2) goto L_0x0149
            r2 = r6
            goto L_0x0151
        L_0x0149:
            android.graphics.Typeface r2 = android.graphics.Typeface.MONOSPACE
            goto L_0x0151
        L_0x014c:
            android.graphics.Typeface r2 = android.graphics.Typeface.SERIF
            goto L_0x0151
        L_0x014f:
            android.graphics.Typeface r2 = android.graphics.Typeface.SANS_SERIF
        L_0x0151:
            r4 = 0
            if (r11 <= 0) goto L_0x017e
            if (r2 != 0) goto L_0x015b
            android.graphics.Typeface r2 = android.graphics.Typeface.defaultFromStyle(r11)
            goto L_0x015f
        L_0x015b:
            android.graphics.Typeface r2 = android.graphics.Typeface.create(r2, r11)
        L_0x015f:
            r13.setSwitchTypeface(r2)
            if (r2 == 0) goto L_0x0169
            int r2 = r2.getStyle()
            goto L_0x016a
        L_0x0169:
            r2 = r7
        L_0x016a:
            int r2 = ~r2
            r2 = r2 & r11
            r11 = r2 & 1
            if (r11 == 0) goto L_0x0171
            goto L_0x0172
        L_0x0171:
            r8 = r7
        L_0x0172:
            r9.setFakeBoldText(r8)
            r14 = r14 & r2
            if (r14 == 0) goto L_0x017a
            r4 = -1098907648(0xffffffffbe800000, float:-0.25)
        L_0x017a:
            r9.setTextSkewX(r4)
            goto L_0x0187
        L_0x017e:
            r9.setFakeBoldText(r7)
            r9.setTextSkewX(r4)
            r13.setSwitchTypeface(r2)
        L_0x0187:
            r14 = 14
            boolean r14 = r15.getBoolean(r14, r7)
            if (r14 == 0) goto L_0x01a7
            k.a r14 = new k.a
            android.content.Context r2 = r13.getContext()
            r14.<init>()
            android.content.res.Resources r2 = r2.getResources()
            android.content.res.Configuration r2 = r2.getConfiguration()
            java.util.Locale r2 = r2.locale
            r14.f20258a = r2
            r0.f7488g0 = r14
            goto L_0x01a9
        L_0x01a7:
            r0.f7488g0 = r6
        L_0x01a9:
            java.lang.CharSequence r14 = r0.f7466F
            r13.setTextOnInternal(r14)
            java.lang.CharSequence r14 = r0.f7468H
            r13.setTextOffInternal(r14)
            r15.recycle()
        L_0x01b6:
            M1.A0 r14 = new M1.A0
            r14.<init>(r13)
            r14.d(r3, r5)
            r10.z()
            android.view.ViewConfiguration r14 = android.view.ViewConfiguration.get(r1)
            int r15 = r14.getScaledTouchSlop()
            r0.f7471L = r15
            int r14 = r14.getScaledMinimumFlingVelocity()
            r0.f7475P = r14
            n.n r14 = r13.getEmojiTextViewHelper()
            r14.a(r3, r5)
            r13.refreshDrawableState()
            boolean r14 = r13.isChecked()
            r13.setChecked(r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SwitchCompat.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private C2467n getEmojiTextViewHelper() {
        if (this.f7490i0 == null) {
            this.f7490i0 = new C2467n(this);
        }
        return this.f7490i0;
    }

    private boolean getTargetCheckedState() {
        if (this.f7476Q > 0.5f) {
            return true;
        }
        return false;
    }

    private int getThumbOffset() {
        float f6;
        if (T0.a(this)) {
            f6 = 1.0f - this.f7476Q;
        } else {
            f6 = this.f7476Q;
        }
        return (int) ((f6 * ((float) getThumbScrollRange())) + 0.5f);
    }

    private int getThumbScrollRange() {
        Rect rect;
        Drawable drawable = this.f7497w;
        if (drawable == null) {
            return 0;
        }
        Rect rect2 = this.k0;
        drawable.getPadding(rect2);
        Drawable drawable2 = this.f7492r;
        if (drawable2 != null) {
            rect = C2428M.b(drawable2);
        } else {
            rect = C2428M.f20612c;
        }
        return ((((this.f7477R - this.f7479T) - rect2.left) - rect2.right) - rect.left) - rect.right;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f7468H = charSequence;
        C2467n emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod E6 = ((u0) emojiTextViewHelper.f20764b.f6343s).E(this.f7488g0);
        if (E6 != null) {
            charSequence = E6.getTransformation(charSequence, this);
        }
        this.I = charSequence;
        this.f7487f0 = null;
        if (this.f7469J) {
            d();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f7466F = charSequence;
        C2467n emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod E6 = ((u0) emojiTextViewHelper.f20764b.f6343s).E(this.f7488g0);
        if (E6 != null) {
            charSequence = E6.getTransformation(charSequence, this);
        }
        this.f7467G = charSequence;
        this.f7486e0 = null;
        if (this.f7469J) {
            d();
        }
    }

    public final void a() {
        Drawable drawable = this.f7492r;
        if (drawable == null) {
            return;
        }
        if (this.f7495u || this.f7496v) {
            Drawable mutate = drawable.mutate();
            this.f7492r = mutate;
            if (this.f7495u) {
                mutate.setTintList(this.f7493s);
            }
            if (this.f7496v) {
                this.f7492r.setTintMode(this.f7494t);
            }
            if (this.f7492r.isStateful()) {
                this.f7492r.setState(getDrawableState());
            }
        }
    }

    public final void b() {
        Drawable drawable = this.f7497w;
        if (drawable == null) {
            return;
        }
        if (this.f7500z || this.f7462A) {
            Drawable mutate = drawable.mutate();
            this.f7497w = mutate;
            if (this.f7500z) {
                mutate.setTintList(this.f7498x);
            }
            if (this.f7462A) {
                this.f7497w.setTintMode(this.f7499y);
            }
            if (this.f7497w.isStateful()) {
                this.f7497w.setState(getDrawableState());
            }
        }
    }

    public final void c() {
        setTextOnInternal(this.f7466F);
        setTextOffInternal(this.f7468H);
        requestLayout();
    }

    public final void d() {
        if (this.f7491j0 == null && ((u0) this.f7490i0.f20764b.f6343s).s() && j.j != null) {
            j a6 = j.a();
            int b6 = a6.b();
            if (b6 == 3 || b6 == 0) {
                h hVar = new h(this);
                this.f7491j0 = hVar;
                a6.f(hVar);
            }
        }
    }

    public final void draw(Canvas canvas) {
        Rect rect;
        int i6;
        int i7;
        int i8 = this.U;
        int i9 = this.f7480V;
        int i10 = this.f7481W;
        int i11 = this.f7482a0;
        int thumbOffset = getThumbOffset() + i8;
        Drawable drawable = this.f7492r;
        if (drawable != null) {
            rect = C2428M.b(drawable);
        } else {
            rect = C2428M.f20612c;
        }
        Drawable drawable2 = this.f7497w;
        Rect rect2 = this.k0;
        if (drawable2 != null) {
            drawable2.getPadding(rect2);
            int i12 = rect2.left;
            thumbOffset += i12;
            if (rect != null) {
                int i13 = rect.left;
                if (i13 > i12) {
                    i8 += i13 - i12;
                }
                int i14 = rect.top;
                int i15 = rect2.top;
                if (i14 > i15) {
                    i6 = (i14 - i15) + i9;
                } else {
                    i6 = i9;
                }
                int i16 = rect.right;
                int i17 = rect2.right;
                if (i16 > i17) {
                    i10 -= i16 - i17;
                }
                int i18 = rect.bottom;
                int i19 = rect2.bottom;
                if (i18 > i19) {
                    i7 = i11 - (i18 - i19);
                    this.f7497w.setBounds(i8, i6, i10, i7);
                }
            } else {
                i6 = i9;
            }
            i7 = i11;
            this.f7497w.setBounds(i8, i6, i10, i7);
        }
        Drawable drawable3 = this.f7492r;
        if (drawable3 != null) {
            drawable3.getPadding(rect2);
            int i20 = thumbOffset - rect2.left;
            int i21 = thumbOffset + this.f7479T + rect2.right;
            this.f7492r.setBounds(i20, i9, i21, i11);
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspotBounds(i20, i9, i21, i11);
            }
        }
        super.draw(canvas);
    }

    public final void drawableHotspotChanged(float f6, float f7) {
        super.drawableHotspotChanged(f6, f7);
        Drawable drawable = this.f7492r;
        if (drawable != null) {
            drawable.setHotspot(f6, f7);
        }
        Drawable drawable2 = this.f7497w;
        if (drawable2 != null) {
            drawable2.setHotspot(f6, f7);
        }
    }

    public final void drawableStateChanged() {
        boolean z3;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f7492r;
        if (drawable == null || !drawable.isStateful()) {
            z3 = false;
        } else {
            z3 = drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f7497w;
        if (drawable2 != null && drawable2.isStateful()) {
            z3 |= drawable2.setState(drawableState);
        }
        if (z3) {
            invalidate();
        }
    }

    public int getCompoundPaddingLeft() {
        if (!T0.a(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f7477R;
        if (!TextUtils.isEmpty(getText())) {
            return compoundPaddingLeft + this.f7465D;
        }
        return compoundPaddingLeft;
    }

    public int getCompoundPaddingRight() {
        if (T0.a(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f7477R;
        if (!TextUtils.isEmpty(getText())) {
            return compoundPaddingRight + this.f7465D;
        }
        return compoundPaddingRight;
    }

    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return d.G(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f7469J;
    }

    public boolean getSplitTrack() {
        return this.E;
    }

    public int getSwitchMinWidth() {
        return this.f7464C;
    }

    public int getSwitchPadding() {
        return this.f7465D;
    }

    public CharSequence getTextOff() {
        return this.f7468H;
    }

    public CharSequence getTextOn() {
        return this.f7466F;
    }

    public Drawable getThumbDrawable() {
        return this.f7492r;
    }

    public final float getThumbPosition() {
        return this.f7476Q;
    }

    public int getThumbTextPadding() {
        return this.f7463B;
    }

    public ColorStateList getThumbTintList() {
        return this.f7493s;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f7494t;
    }

    public Drawable getTrackDrawable() {
        return this.f7497w;
    }

    public ColorStateList getTrackTintList() {
        return this.f7498x;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f7499y;
    }

    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f7492r;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f7497w;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f7489h0;
        if (objectAnimator != null && objectAnimator.isStarted()) {
            this.f7489h0.end();
            this.f7489h0 = null;
        }
    }

    public final int[] onCreateDrawableState(int i6) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i6 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f7461m0);
        }
        return onCreateDrawableState;
    }

    public final void onDraw(Canvas canvas) {
        StaticLayout staticLayout;
        int i6;
        super.onDraw(canvas);
        Drawable drawable = this.f7497w;
        Rect rect = this.k0;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i7 = this.f7480V;
        int i8 = this.f7482a0;
        int i9 = i7 + rect.top;
        int i10 = i8 - rect.bottom;
        Drawable drawable2 = this.f7492r;
        if (drawable != null) {
            if (!this.E || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect b6 = C2428M.b(drawable2);
                drawable2.copyBounds(rect);
                rect.left += b6.left;
                rect.right -= b6.right;
                int save = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(save);
            }
        }
        int save2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        if (getTargetCheckedState()) {
            staticLayout = this.f7486e0;
        } else {
            staticLayout = this.f7487f0;
        }
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f7485d0;
            TextPaint textPaint = this.f7484c0;
            if (colorStateList != null) {
                textPaint.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            textPaint.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                i6 = bounds.left + bounds.right;
            } else {
                i6 = getWidth();
            }
            canvas.translate((float) ((i6 / 2) - (staticLayout.getWidth() / 2)), (float) (((i9 + i10) / 2) - (staticLayout.getHeight() / 2)));
            staticLayout.draw(canvas);
        }
        canvas.restoreToCount(save2);
    }

    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            if (isChecked()) {
                charSequence = this.f7466F;
            } else {
                charSequence = this.f7468H;
            }
            if (!TextUtils.isEmpty(charSequence)) {
                CharSequence text = accessibilityNodeInfo.getText();
                if (TextUtils.isEmpty(text)) {
                    accessibilityNodeInfo.setText(charSequence);
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(text);
                sb.append(' ');
                sb.append(charSequence);
                accessibilityNodeInfo.setText(sb);
            }
        }
    }

    public final void onLayout(boolean z3, int i6, int i7, int i8, int i9) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        super.onLayout(z3, i6, i7, i8, i9);
        int i15 = 0;
        if (this.f7492r != null) {
            Drawable drawable = this.f7497w;
            Rect rect = this.k0;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect b6 = C2428M.b(this.f7492r);
            i10 = Math.max(0, b6.left - rect.left);
            i15 = Math.max(0, b6.right - rect.right);
        } else {
            i10 = 0;
        }
        if (T0.a(this)) {
            i12 = getPaddingLeft() + i10;
            i11 = ((this.f7477R + i12) - i10) - i15;
        } else {
            i11 = (getWidth() - getPaddingRight()) - i15;
            i12 = (i11 - this.f7477R) + i10 + i15;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int paddingTop = getPaddingTop();
            int i16 = this.f7478S;
            int height = (((getHeight() + paddingTop) - getPaddingBottom()) / 2) - (i16 / 2);
            int i17 = height;
            i13 = i16 + height;
            i14 = i17;
        } else if (gravity != 80) {
            i14 = getPaddingTop();
            i13 = this.f7478S + i14;
        } else {
            i13 = getHeight() - getPaddingBottom();
            i14 = i13 - this.f7478S;
        }
        this.U = i12;
        this.f7480V = i14;
        this.f7482a0 = i13;
        this.f7481W = i11;
    }

    public final void onMeasure(int i6, int i7) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14 = 0;
        if (this.f7469J) {
            StaticLayout staticLayout = this.f7486e0;
            TextPaint textPaint = this.f7484c0;
            if (staticLayout == null) {
                CharSequence charSequence = this.f7467G;
                if (charSequence != null) {
                    i13 = (int) Math.ceil((double) Layout.getDesiredWidth(charSequence, textPaint));
                } else {
                    i13 = 0;
                }
                this.f7486e0 = new StaticLayout(charSequence, textPaint, i13, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            if (this.f7487f0 == null) {
                CharSequence charSequence2 = this.I;
                if (charSequence2 != null) {
                    i12 = (int) Math.ceil((double) Layout.getDesiredWidth(charSequence2, textPaint));
                } else {
                    i12 = 0;
                }
                this.f7487f0 = new StaticLayout(charSequence2, textPaint, i12, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
        }
        Drawable drawable = this.f7492r;
        Rect rect = this.k0;
        if (drawable != null) {
            drawable.getPadding(rect);
            i9 = (this.f7492r.getIntrinsicWidth() - rect.left) - rect.right;
            i8 = this.f7492r.getIntrinsicHeight();
        } else {
            i9 = 0;
            i8 = 0;
        }
        if (this.f7469J) {
            i10 = (this.f7463B * 2) + Math.max(this.f7486e0.getWidth(), this.f7487f0.getWidth());
        } else {
            i10 = 0;
        }
        this.f7479T = Math.max(i10, i9);
        Drawable drawable2 = this.f7497w;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            i14 = this.f7497w.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int i15 = rect.left;
        int i16 = rect.right;
        Drawable drawable3 = this.f7492r;
        if (drawable3 != null) {
            Rect b6 = C2428M.b(drawable3);
            i15 = Math.max(i15, b6.left);
            i16 = Math.max(i16, b6.right);
        }
        if (this.f7483b0) {
            i11 = Math.max(this.f7464C, (this.f7479T * 2) + i15 + i16);
        } else {
            i11 = this.f7464C;
        }
        int max = Math.max(i14, i8);
        this.f7477R = i11;
        this.f7478S = max;
        super.onMeasure(i6, i7);
        if (getMeasuredHeight() < max) {
            setMeasuredDimension(getMeasuredWidthAndState(), max);
        }
    }

    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        CharSequence charSequence;
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        if (isChecked()) {
            charSequence = this.f7466F;
        } else {
            charSequence = this.f7468H;
        }
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0015, code lost:
        if (r1 != 3) goto L_0x0140;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            r9 = this;
            android.view.VelocityTracker r0 = r9.f7474O
            r0.addMovement(r10)
            int r1 = r10.getActionMasked()
            int r2 = r9.f7471L
            r3 = 1
            if (r1 == 0) goto L_0x00f4
            r4 = 3
            r5 = 0
            r6 = 2
            if (r1 == r3) goto L_0x008c
            if (r1 == r6) goto L_0x0019
            if (r1 == r4) goto L_0x008c
            goto L_0x0140
        L_0x0019:
            int r0 = r9.f7470K
            if (r0 == r3) goto L_0x005d
            if (r0 == r6) goto L_0x0021
            goto L_0x0140
        L_0x0021:
            float r10 = r10.getX()
            int r0 = r9.getThumbScrollRange()
            float r1 = r9.f7472M
            float r1 = r10 - r1
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r0 == 0) goto L_0x0034
            float r0 = (float) r0
            float r1 = r1 / r0
            goto L_0x003d
        L_0x0034:
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 <= 0) goto L_0x003a
            r1 = r2
            goto L_0x003d
        L_0x003a:
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r1 = r0
        L_0x003d:
            boolean r0 = n.T0.a(r9)
            if (r0 == 0) goto L_0x0044
            float r1 = -r1
        L_0x0044:
            float r0 = r9.f7476Q
            float r1 = r1 + r0
            int r4 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r4 >= 0) goto L_0x004c
            goto L_0x0053
        L_0x004c:
            int r4 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r4 <= 0) goto L_0x0052
            r5 = r2
            goto L_0x0053
        L_0x0052:
            r5 = r1
        L_0x0053:
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 == 0) goto L_0x005c
            r9.f7472M = r10
            r9.setThumbPosition(r5)
        L_0x005c:
            return r3
        L_0x005d:
            float r0 = r10.getX()
            float r1 = r10.getY()
            float r4 = r9.f7472M
            float r4 = r0 - r4
            float r4 = java.lang.Math.abs(r4)
            float r2 = (float) r2
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 > 0) goto L_0x007e
            float r4 = r9.f7473N
            float r4 = r1 - r4
            float r4 = java.lang.Math.abs(r4)
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x0140
        L_0x007e:
            r9.f7470K = r6
            android.view.ViewParent r10 = r9.getParent()
            r10.requestDisallowInterceptTouchEvent(r3)
            r9.f7472M = r0
            r9.f7473N = r1
            return r3
        L_0x008c:
            int r1 = r9.f7470K
            r2 = 0
            if (r1 != r6) goto L_0x00ee
            r9.f7470K = r2
            int r1 = r10.getAction()
            if (r1 != r3) goto L_0x00a1
            boolean r1 = r9.isEnabled()
            if (r1 == 0) goto L_0x00a1
            r1 = r3
            goto L_0x00a2
        L_0x00a1:
            r1 = r2
        L_0x00a2:
            boolean r6 = r9.isChecked()
            if (r1 == 0) goto L_0x00d4
            r1 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r1)
            float r0 = r0.getXVelocity()
            float r1 = java.lang.Math.abs(r0)
            int r7 = r9.f7475P
            float r7 = (float) r7
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 <= 0) goto L_0x00cf
            boolean r1 = n.T0.a(r9)
            if (r1 == 0) goto L_0x00ca
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L_0x00c8
        L_0x00c6:
            r0 = r3
            goto L_0x00d5
        L_0x00c8:
            r0 = r2
            goto L_0x00d5
        L_0x00ca:
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 <= 0) goto L_0x00c8
            goto L_0x00c6
        L_0x00cf:
            boolean r0 = r9.getTargetCheckedState()
            goto L_0x00d5
        L_0x00d4:
            r0 = r6
        L_0x00d5:
            if (r0 == r6) goto L_0x00da
            r9.playSoundEffect(r2)
        L_0x00da:
            r9.setChecked(r0)
            android.view.MotionEvent r0 = android.view.MotionEvent.obtain(r10)
            r0.setAction(r4)
            super.onTouchEvent(r0)
            r0.recycle()
            super.onTouchEvent(r10)
            return r3
        L_0x00ee:
            r9.f7470K = r2
            r0.clear()
            goto L_0x0140
        L_0x00f4:
            float r0 = r10.getX()
            float r1 = r10.getY()
            boolean r4 = r9.isEnabled()
            if (r4 == 0) goto L_0x0140
            android.graphics.drawable.Drawable r4 = r9.f7492r
            if (r4 != 0) goto L_0x0107
            goto L_0x0140
        L_0x0107:
            int r4 = r9.getThumbOffset()
            android.graphics.drawable.Drawable r5 = r9.f7492r
            android.graphics.Rect r6 = r9.k0
            r5.getPadding(r6)
            int r5 = r9.f7480V
            int r5 = r5 - r2
            int r7 = r9.U
            int r7 = r7 + r4
            int r7 = r7 - r2
            int r4 = r9.f7479T
            int r4 = r4 + r7
            int r8 = r6.left
            int r4 = r4 + r8
            int r6 = r6.right
            int r4 = r4 + r6
            int r4 = r4 + r2
            int r6 = r9.f7482a0
            int r6 = r6 + r2
            float r2 = (float) r7
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x0140
            float r2 = (float) r4
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 >= 0) goto L_0x0140
            float r2 = (float) r5
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x0140
            float r2 = (float) r6
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 >= 0) goto L_0x0140
            r9.f7470K = r3
            r9.f7472M = r0
            r9.f7473N = r1
        L_0x0140:
            boolean r10 = super.onTouchEvent(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SwitchCompat.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAllCaps(boolean z3) {
        super.setAllCaps(z3);
        ((u0) getEmojiTextViewHelper().f20764b.f6343s).z(z3);
    }

    public void setChecked(boolean z3) {
        super.setChecked(z3);
        boolean isChecked = isChecked();
        Class<CharSequence> cls = CharSequence.class;
        if (isChecked) {
            if (Build.VERSION.SDK_INT >= 30) {
                CharSequence charSequence = this.f7466F;
                if (charSequence == null) {
                    charSequence = getResources().getString(R.string.abc_capital_on);
                }
                CharSequence charSequence2 = charSequence;
                Field field = H.f3262a;
                new C0224w(R.id.tag_state_description, cls, 64, 30, 1).f(this, charSequence2);
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            CharSequence charSequence3 = this.f7468H;
            if (charSequence3 == null) {
                charSequence3 = getResources().getString(R.string.abc_capital_off);
            }
            CharSequence charSequence4 = charSequence3;
            Field field2 = H.f3262a;
            new C0224w(R.id.tag_state_description, cls, 64, 30, 1).f(this, charSequence4);
        }
        float f6 = 0.0f;
        if (getWindowToken() != null) {
            Field field3 = H.f3262a;
            if (isLaidOut()) {
                if (isChecked) {
                    f6 = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f7460l0, new float[]{f6});
                this.f7489h0 = ofFloat;
                ofFloat.setDuration(250);
                C2415C0.a(this.f7489h0, true);
                this.f7489h0.start();
                return;
            }
        }
        ObjectAnimator objectAnimator = this.f7489h0;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        if (isChecked) {
            f6 = 1.0f;
        }
        setThumbPosition(f6);
    }

    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(d.I(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z3) {
        ((u0) getEmojiTextViewHelper().f20764b.f6343s).A(z3);
        setTextOnInternal(this.f7466F);
        setTextOffInternal(this.f7468H);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z3) {
        this.f7483b0 = z3;
        invalidate();
    }

    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((u0) getEmojiTextViewHelper().f20764b.f6343s).k(inputFilterArr));
    }

    public void setShowText(boolean z3) {
        if (this.f7469J != z3) {
            this.f7469J = z3;
            requestLayout();
            if (z3) {
                d();
            }
        }
    }

    public void setSplitTrack(boolean z3) {
        this.E = z3;
        invalidate();
    }

    public void setSwitchMinWidth(int i6) {
        this.f7464C = i6;
        requestLayout();
    }

    public void setSwitchPadding(int i6) {
        this.f7465D = i6;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.f7484c0;
        if ((textPaint.getTypeface() != null && !textPaint.getTypeface().equals(typeface)) || (textPaint.getTypeface() == null && typeface != null)) {
            textPaint.setTypeface(typeface);
            requestLayout();
            invalidate();
        }
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (!isChecked() && Build.VERSION.SDK_INT >= 30) {
            CharSequence charSequence2 = this.f7468H;
            if (charSequence2 == null) {
                charSequence2 = getResources().getString(R.string.abc_capital_off);
            }
            Field field = H.f3262a;
            new C0224w(R.id.tag_state_description, CharSequence.class, 64, 30, 1).f(this, charSequence2);
        }
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked() && Build.VERSION.SDK_INT >= 30) {
            CharSequence charSequence2 = this.f7466F;
            if (charSequence2 == null) {
                charSequence2 = getResources().getString(R.string.abc_capital_on);
            }
            Field field = H.f3262a;
            new C0224w(R.id.tag_state_description, CharSequence.class, 64, 30, 1).f(this, charSequence2);
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f7492r;
        if (drawable2 != null) {
            drawable2.setCallback((Drawable.Callback) null);
        }
        this.f7492r = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f6) {
        this.f7476Q = f6;
        invalidate();
    }

    public void setThumbResource(int i6) {
        setThumbDrawable(C0491a.o(getContext(), i6));
    }

    public void setThumbTextPadding(int i6) {
        this.f7463B = i6;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f7493s = colorStateList;
        this.f7495u = true;
        a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f7494t = mode;
        this.f7496v = true;
        a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f7497w;
        if (drawable2 != null) {
            drawable2.setCallback((Drawable.Callback) null);
        }
        this.f7497w = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i6) {
        setTrackDrawable(C0491a.o(getContext(), i6));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f7498x = colorStateList;
        this.f7500z = true;
        b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f7499y = mode;
        this.f7462A = true;
        b();
    }

    public final void toggle() {
        setChecked(!isChecked());
    }

    public final boolean verifyDrawable(Drawable drawable) {
        if (super.verifyDrawable(drawable) || drawable == this.f7492r || drawable == this.f7497w) {
            return true;
        }
        return false;
    }
}
