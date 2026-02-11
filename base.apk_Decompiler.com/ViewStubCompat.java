package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import i.a;
import java.lang.ref.WeakReference;
import n.S0;

public final class ViewStubCompat extends View {

    /* renamed from: r  reason: collision with root package name */
    public int f7540r = 0;

    /* renamed from: s  reason: collision with root package name */
    public int f7541s;

    /* renamed from: t  reason: collision with root package name */
    public WeakReference f7542t;

    /* renamed from: u  reason: collision with root package name */
    public LayoutInflater f7543u;

    public ViewStubCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f19799v, 0, 0);
        this.f7541s = obtainStyledAttributes.getResourceId(2, -1);
        this.f7540r = obtainStyledAttributes.getResourceId(1, 0);
        setId(obtainStyledAttributes.getResourceId(0, -1));
        obtainStyledAttributes.recycle();
        setVisibility(8);
        setWillNotDraw(true);
    }

    public final void dispatchDraw(Canvas canvas) {
    }

    public final void draw(Canvas canvas) {
    }

    public int getInflatedId() {
        return this.f7541s;
    }

    public LayoutInflater getLayoutInflater() {
        return this.f7543u;
    }

    public int getLayoutResource() {
        return this.f7540r;
    }

    public final void onMeasure(int i6, int i7) {
        setMeasuredDimension(0, 0);
    }

    public void setInflatedId(int i6) {
        this.f7541s = i6;
    }

    public void setLayoutInflater(LayoutInflater layoutInflater) {
        this.f7543u = layoutInflater;
    }

    public void setLayoutResource(int i6) {
        this.f7540r = i6;
    }

    public void setVisibility(int i6) {
        WeakReference weakReference = this.f7542t;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            if (view != null) {
                view.setVisibility(i6);
                return;
            }
            throw new IllegalStateException("setVisibility called on un-referenced view");
        }
        super.setVisibility(i6);
        if (i6 == 0 || i6 == 4) {
            ViewParent parent = getParent();
            if (!(parent instanceof ViewGroup)) {
                throw new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
            } else if (this.f7540r != 0) {
                ViewGroup viewGroup = (ViewGroup) parent;
                LayoutInflater layoutInflater = this.f7543u;
                if (layoutInflater == null) {
                    layoutInflater = LayoutInflater.from(getContext());
                }
                View inflate = layoutInflater.inflate(this.f7540r, viewGroup, false);
                int i7 = this.f7541s;
                if (i7 != -1) {
                    inflate.setId(i7);
                }
                int indexOfChild = viewGroup.indexOfChild(this);
                viewGroup.removeViewInLayout(this);
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                if (layoutParams != null) {
                    viewGroup.addView(inflate, indexOfChild, layoutParams);
                } else {
                    viewGroup.addView(inflate, indexOfChild);
                }
                this.f7542t = new WeakReference(inflate);
            } else {
                throw new IllegalArgumentException("ViewStub must have a valid layoutResource");
            }
        }
    }

    public void setOnInflateListener(S0 s02) {
    }
}
