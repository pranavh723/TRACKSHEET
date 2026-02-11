package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import i.a;
import m.C2394a;
import m.C2395b;
import m.h;
import m.i;
import m.j;
import m.q;
import n.C2410A;
import n.C2457i;
import o2.C2502a;

public class ActionMenuItemView extends C2410A implements q, View.OnClickListener, C2457i {

    /* renamed from: A  reason: collision with root package name */
    public Drawable f7326A;

    /* renamed from: B  reason: collision with root package name */
    public h f7327B;

    /* renamed from: C  reason: collision with root package name */
    public C2394a f7328C;

    /* renamed from: D  reason: collision with root package name */
    public C2395b f7329D;
    public boolean E = p();

    /* renamed from: F  reason: collision with root package name */
    public boolean f7330F;

    /* renamed from: G  reason: collision with root package name */
    public final int f7331G;

    /* renamed from: H  reason: collision with root package name */
    public int f7332H;
    public final int I;

    /* renamed from: y  reason: collision with root package name */
    public j f7333y;

    /* renamed from: z  reason: collision with root package name */
    public CharSequence f7334z;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f19781c, 0, 0);
        this.f7331G = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
        this.I = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f7332H = -1;
        setSaveEnabled(false);
    }

    public final void b(j jVar) {
        int i6;
        this.f7333y = jVar;
        setIcon(jVar.getIcon());
        setTitle(jVar.getTitleCondensed());
        setId(jVar.f20476a);
        if (jVar.isVisible()) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        setVisibility(i6);
        setEnabled(jVar.isEnabled());
        if (jVar.hasSubMenu() && this.f7328C == null) {
            this.f7328C = new C2394a(this);
        }
    }

    public final boolean e() {
        return !TextUtils.isEmpty(getText());
    }

    public final boolean f() {
        if (TextUtils.isEmpty(getText()) || this.f7333y.getIcon() != null) {
            return false;
        }
        return true;
    }

    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    public j getItemData() {
        return this.f7333y;
    }

    public final void onClick(View view) {
        h hVar = this.f7327B;
        if (hVar != null) {
            hVar.a(this.f7333y);
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.E = p();
        q();
    }

    public final void onMeasure(int i6, int i7) {
        int i8;
        int i9;
        boolean isEmpty = TextUtils.isEmpty(getText());
        if (!isEmpty && (i9 = this.f7332H) >= 0) {
            super.setPadding(i9, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i6, i7);
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        int measuredWidth = getMeasuredWidth();
        int i10 = this.f7331G;
        if (mode == Integer.MIN_VALUE) {
            i8 = Math.min(size, i10);
        } else {
            i8 = i10;
        }
        if (mode != 1073741824 && i10 > 0 && measuredWidth < i8) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), i7);
        }
        if (isEmpty && this.f7326A != null) {
            super.setPadding((getMeasuredWidth() - this.f7326A.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState((Parcelable) null);
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C2394a aVar;
        if (!this.f7333y.hasSubMenu() || (aVar = this.f7328C) == null || !aVar.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public final boolean p() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i6 = configuration.screenWidthDp;
        int i7 = configuration.screenHeightDp;
        if (i6 >= 480) {
            return true;
        }
        if ((i6 < 640 || i7 < 480) && configuration.orientation != 2) {
            return false;
        }
        return true;
    }

    public final void q() {
        CharSequence charSequence;
        CharSequence charSequence2;
        boolean z3 = true;
        boolean z6 = !TextUtils.isEmpty(this.f7334z);
        if (this.f7326A != null && ((this.f7333y.f20499y & 4) != 4 || (!this.E && !this.f7330F))) {
            z3 = false;
        }
        boolean z7 = z6 & z3;
        CharSequence charSequence3 = null;
        if (z7) {
            charSequence = this.f7334z;
        } else {
            charSequence = null;
        }
        setText(charSequence);
        CharSequence charSequence4 = this.f7333y.f20491q;
        if (TextUtils.isEmpty(charSequence4)) {
            if (z7) {
                charSequence2 = null;
            } else {
                charSequence2 = this.f7333y.f20480e;
            }
            setContentDescription(charSequence2);
        } else {
            setContentDescription(charSequence4);
        }
        CharSequence charSequence5 = this.f7333y.f20492r;
        if (TextUtils.isEmpty(charSequence5)) {
            if (!z7) {
                charSequence3 = this.f7333y.f20480e;
            }
            C2502a.q(this, charSequence3);
            return;
        }
        C2502a.q(this, charSequence5);
    }

    public void setCheckable(boolean z3) {
    }

    public void setChecked(boolean z3) {
    }

    public void setExpandedFormat(boolean z3) {
        if (this.f7330F != z3) {
            this.f7330F = z3;
            j jVar = this.f7333y;
            if (jVar != null) {
                i iVar = jVar.f20488n;
                iVar.f20463k = true;
                iVar.o(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f7326A = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i6 = this.I;
            if (intrinsicWidth > i6) {
                intrinsicHeight = (int) (((float) intrinsicHeight) * (((float) i6) / ((float) intrinsicWidth)));
                intrinsicWidth = i6;
            }
            if (intrinsicHeight > i6) {
                intrinsicWidth = (int) (((float) intrinsicWidth) * (((float) i6) / ((float) intrinsicHeight)));
            } else {
                i6 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i6);
        }
        setCompoundDrawables(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        q();
    }

    public void setItemInvoker(h hVar) {
        this.f7327B = hVar;
    }

    public final void setPadding(int i6, int i7, int i8, int i9) {
        this.f7332H = i6;
        super.setPadding(i6, i7, i8, i9);
    }

    public void setPopupCallback(C2395b bVar) {
        this.f7329D = bVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.f7334z = charSequence;
        q();
    }
}
