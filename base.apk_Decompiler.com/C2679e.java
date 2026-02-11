package u0;

import J0.i;
import N.H;
import P4.f;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* renamed from: u0.e  reason: case insensitive filesystem */
public final class C2679e {

    /* renamed from: x  reason: collision with root package name */
    public static final int[] f21595x = {16842919};

    /* renamed from: y  reason: collision with root package name */
    public static final int[] f21596y = new int[0];

    /* renamed from: a  reason: collision with root package name */
    public final int f21597a;

    /* renamed from: b  reason: collision with root package name */
    public final StateListDrawable f21598b;

    /* renamed from: c  reason: collision with root package name */
    public final Drawable f21599c;

    /* renamed from: d  reason: collision with root package name */
    public final int f21600d;

    /* renamed from: e  reason: collision with root package name */
    public final int f21601e;

    /* renamed from: f  reason: collision with root package name */
    public final StateListDrawable f21602f;

    /* renamed from: g  reason: collision with root package name */
    public final Drawable f21603g;

    /* renamed from: h  reason: collision with root package name */
    public final int f21604h;

    /* renamed from: i  reason: collision with root package name */
    public final int f21605i;
    public float j;

    /* renamed from: k  reason: collision with root package name */
    public float f21606k;

    /* renamed from: l  reason: collision with root package name */
    public int f21607l = 0;

    /* renamed from: m  reason: collision with root package name */
    public int f21608m = 0;

    /* renamed from: n  reason: collision with root package name */
    public final RecyclerView f21609n;

    /* renamed from: o  reason: collision with root package name */
    public final boolean f21610o = false;

    /* renamed from: p  reason: collision with root package name */
    public final boolean f21611p = false;

    /* renamed from: q  reason: collision with root package name */
    public int f21612q = 0;

    /* renamed from: r  reason: collision with root package name */
    public int f21613r = 0;

    /* renamed from: s  reason: collision with root package name */
    public final int[] f21614s = new int[2];

    /* renamed from: t  reason: collision with root package name */
    public final int[] f21615t = new int[2];

    /* renamed from: u  reason: collision with root package name */
    public final ValueAnimator f21616u;

    /* renamed from: v  reason: collision with root package name */
    public int f21617v;

    /* renamed from: w  reason: collision with root package name */
    public final f f21618w;

    public C2679e(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i6, int i7, int i8) {
        boolean z3;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        this.f21616u = ofFloat;
        this.f21617v = 0;
        f fVar = new f(13, (Object) this);
        this.f21618w = fVar;
        Object obj = new Object();
        this.f21598b = stateListDrawable;
        this.f21599c = drawable;
        this.f21602f = stateListDrawable2;
        this.f21603g = drawable2;
        this.f21600d = Math.max(i6, stateListDrawable.getIntrinsicWidth());
        this.f21601e = Math.max(i6, drawable.getIntrinsicWidth());
        this.f21604h = Math.max(i6, stateListDrawable2.getIntrinsicWidth());
        this.f21605i = Math.max(i6, drawable2.getIntrinsicWidth());
        this.f21597a = i8;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        ofFloat.addListener(new i(this));
        ofFloat.addUpdateListener(new C2678d(this));
        RecyclerView recyclerView2 = this.f21609n;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                q qVar = recyclerView2.f8357z;
                if (qVar != null) {
                    qVar.a("Cannot remove item decoration during a scroll  or layout");
                }
                ArrayList arrayList = recyclerView2.f8307A;
                arrayList.remove(this);
                if (arrayList.isEmpty()) {
                    if (recyclerView2.getOverScrollMode() == 2) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    recyclerView2.setWillNotDraw(z3);
                }
                recyclerView2.m();
                recyclerView2.requestLayout();
                RecyclerView recyclerView3 = this.f21609n;
                recyclerView3.f8308B.remove(this);
                if (recyclerView3.f8309C == this) {
                    recyclerView3.f8309C = null;
                }
                ArrayList arrayList2 = this.f21609n.f8340p0;
                if (arrayList2 != null) {
                    arrayList2.remove(obj);
                }
                this.f21609n.removeCallbacks(fVar);
            }
            this.f21609n = recyclerView;
            q qVar2 = recyclerView.f8357z;
            if (qVar2 != null) {
                qVar2.a("Cannot add item decoration during a scroll  or layout");
            }
            ArrayList arrayList3 = recyclerView.f8307A;
            if (arrayList3.isEmpty()) {
                recyclerView.setWillNotDraw(false);
            }
            arrayList3.add(this);
            recyclerView.m();
            recyclerView.requestLayout();
            this.f21609n.f8308B.add(this);
            RecyclerView recyclerView4 = this.f21609n;
            if (recyclerView4.f8340p0 == null) {
                recyclerView4.f8340p0 = new ArrayList();
            }
            recyclerView4.f8340p0.add(obj);
        }
    }

    public static int d(float f6, float f7, int[] iArr, int i6, int i7, int i8) {
        int i9 = iArr[1] - iArr[0];
        if (i9 != 0) {
            int i10 = i6 - i8;
            int i11 = (int) (((f7 - f6) / ((float) i9)) * ((float) i10));
            int i12 = i7 + i11;
            if (i12 >= i10 || i12 < 0) {
                return 0;
            }
            return i11;
        }
        return 0;
    }

    public final boolean a(float f6, float f7) {
        if (f7 < ((float) (this.f21608m - this.f21604h)) || f6 < ((float) (0 - (0 / 2))) || f6 > ((float) ((0 / 2) + 0))) {
            return false;
        }
        return true;
    }

    public final boolean b(float f6, float f7) {
        boolean z3;
        RecyclerView recyclerView = this.f21609n;
        Field field = H.f3262a;
        if (recyclerView.getLayoutDirection() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i6 = this.f21600d;
        if (!z3 ? f6 >= ((float) (this.f21607l - i6)) : f6 <= ((float) (i6 / 2))) {
            int i7 = 0 / 2;
            if (f7 < ((float) (0 - i7)) || f7 > ((float) (i7 + 0))) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean c(MotionEvent motionEvent) {
        int i6 = this.f21612q;
        if (i6 == 1) {
            boolean b6 = b(motionEvent.getX(), motionEvent.getY());
            boolean a6 = a(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (!b6 && !a6) {
                return false;
            }
            if (a6) {
                this.f21613r = 1;
                this.f21606k = (float) ((int) motionEvent.getX());
            } else if (b6) {
                this.f21613r = 2;
                this.j = (float) ((int) motionEvent.getY());
            }
            e(2);
            return true;
        } else if (i6 == 2) {
            return true;
        } else {
            return false;
        }
    }

    public final void e(int i6) {
        f fVar = this.f21618w;
        StateListDrawable stateListDrawable = this.f21598b;
        if (i6 == 2 && this.f21612q != 2) {
            stateListDrawable.setState(f21595x);
            this.f21609n.removeCallbacks(fVar);
        }
        if (i6 == 0) {
            this.f21609n.invalidate();
        } else {
            f();
        }
        if (this.f21612q == 2 && i6 != 2) {
            stateListDrawable.setState(f21596y);
            this.f21609n.removeCallbacks(fVar);
            this.f21609n.postDelayed(fVar, (long) 1200);
        } else if (i6 == 1) {
            this.f21609n.removeCallbacks(fVar);
            this.f21609n.postDelayed(fVar, (long) 1500);
        }
        this.f21612q = i6;
    }

    public final void f() {
        int i6 = this.f21617v;
        ValueAnimator valueAnimator = this.f21616u;
        if (i6 != 0) {
            if (i6 == 3) {
                valueAnimator.cancel();
            } else {
                return;
            }
        }
        this.f21617v = 1;
        valueAnimator.setFloatValues(new float[]{((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f});
        valueAnimator.setDuration(500);
        valueAnimator.setStartDelay(0);
        valueAnimator.start();
    }
}
