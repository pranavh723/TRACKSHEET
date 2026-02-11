package n;

import L1.i;
import N.H;
import R.b;
import a.C0491a;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import i.a;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import m.k;
import m.r;

/* renamed from: n.d0  reason: case insensitive filesystem */
public abstract class C2448d0 implements r {

    /* renamed from: N  reason: collision with root package name */
    public static final Method f20691N;

    /* renamed from: O  reason: collision with root package name */
    public static final Method f20692O;

    /* renamed from: A  reason: collision with root package name */
    public int f20693A = 0;

    /* renamed from: B  reason: collision with root package name */
    public b f20694B;

    /* renamed from: C  reason: collision with root package name */
    public View f20695C;

    /* renamed from: D  reason: collision with root package name */
    public k f20696D;
    public final C2444b0 E = new C2444b0(this, 1);

    /* renamed from: F  reason: collision with root package name */
    public final i f20697F = new i(1, this);

    /* renamed from: G  reason: collision with root package name */
    public final C2446c0 f20698G = new C2446c0(this);

    /* renamed from: H  reason: collision with root package name */
    public final C2444b0 f20699H = new C2444b0(this, 0);
    public final Handler I;

    /* renamed from: J  reason: collision with root package name */
    public final Rect f20700J = new Rect();

    /* renamed from: K  reason: collision with root package name */
    public Rect f20701K;

    /* renamed from: L  reason: collision with root package name */
    public boolean f20702L;

    /* renamed from: M  reason: collision with root package name */
    public final C2473q f20703M;

    /* renamed from: r  reason: collision with root package name */
    public final Context f20704r;

    /* renamed from: s  reason: collision with root package name */
    public ListAdapter f20705s;

    /* renamed from: t  reason: collision with root package name */
    public C2458i0 f20706t;

    /* renamed from: u  reason: collision with root package name */
    public int f20707u = -2;

    /* renamed from: v  reason: collision with root package name */
    public int f20708v;

    /* renamed from: w  reason: collision with root package name */
    public int f20709w;

    /* renamed from: x  reason: collision with root package name */
    public boolean f20710x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f20711y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f20712z;

    static {
        Class<PopupWindow> cls = PopupWindow.class;
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f20691N = cls.getDeclaredMethod("setClipToScreenEnabled", new Class[]{Boolean.TYPE});
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f20692O = cls.getDeclaredMethod("setEpicenterBounds", new Class[]{Rect.class});
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    /* JADX WARNING: type inference failed for: r1v8, types: [n.q, android.widget.PopupWindow] */
    public C2448d0(Context context, int i6) {
        Drawable drawable;
        int resourceId;
        this.f20704r = context;
        this.I = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, a.f19788k, i6, 0);
        this.f20708v = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f20709w = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f20710x = true;
        }
        obtainStyledAttributes.recycle();
        ? popupWindow = new PopupWindow(context, (AttributeSet) null, i6, 0);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes((AttributeSet) null, a.f19792o, i6, 0);
        if (obtainStyledAttributes2.hasValue(2)) {
            popupWindow.setOverlapAnchor(obtainStyledAttributes2.getBoolean(2, false));
        }
        if (!obtainStyledAttributes2.hasValue(0) || (resourceId = obtainStyledAttributes2.getResourceId(0, 0)) == 0) {
            drawable = obtainStyledAttributes2.getDrawable(0);
        } else {
            drawable = C0491a.o(context, resourceId);
        }
        popupWindow.setBackgroundDrawable(drawable);
        obtainStyledAttributes2.recycle();
        this.f20703M = popupWindow;
        popupWindow.setInputMethodMode(1);
    }

    public final void a(ListAdapter listAdapter) {
        b bVar = this.f20694B;
        if (bVar == null) {
            this.f20694B = new b(1, this);
        } else {
            ListAdapter listAdapter2 = this.f20705s;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(bVar);
            }
        }
        this.f20705s = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f20694B);
        }
        C2458i0 i0Var = this.f20706t;
        if (i0Var != null) {
            i0Var.setAdapter(this.f20705s);
        }
    }

    public final ListView c() {
        return this.f20706t;
    }

    public final void dismiss() {
        C2473q qVar = this.f20703M;
        qVar.dismiss();
        qVar.setContentView((View) null);
        this.f20706t = null;
        this.I.removeCallbacks(this.E);
    }

    public final boolean h() {
        return this.f20703M.isShowing();
    }

    public final void show() {
        int i6;
        boolean z3;
        int i7;
        C2458i0 i0Var;
        int i8;
        int i9;
        int i10 = 0;
        C2458i0 i0Var2 = this.f20706t;
        C2473q qVar = this.f20703M;
        Context context = this.f20704r;
        if (i0Var2 == null) {
            C2458i0 i0Var3 = new C2458i0(context, !this.f20702L);
            i0Var3.setHoverListener((C2460j0) this);
            this.f20706t = i0Var3;
            i0Var3.setAdapter(this.f20705s);
            this.f20706t.setOnItemClickListener(this.f20696D);
            this.f20706t.setFocusable(true);
            this.f20706t.setFocusableInTouchMode(true);
            this.f20706t.setOnItemSelectedListener(new C2439Y(0, this));
            this.f20706t.setOnScrollListener(this.f20698G);
            qVar.setContentView(this.f20706t);
        } else {
            ViewGroup viewGroup = (ViewGroup) qVar.getContentView();
        }
        Drawable background = qVar.getBackground();
        Rect rect = this.f20700J;
        if (background != null) {
            background.getPadding(rect);
            int i11 = rect.top;
            i6 = rect.bottom + i11;
            if (!this.f20710x) {
                this.f20709w = -i11;
            }
        } else {
            rect.setEmpty();
            i6 = 0;
        }
        if (qVar.getInputMethodMode() == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        int a6 = C2440Z.a(qVar, this.f20695C, this.f20709w, z3);
        int i12 = this.f20707u;
        if (i12 == -2) {
            i7 = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
        } else if (i12 != -1) {
            i7 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
        } else {
            i7 = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
        }
        int a7 = this.f20706t.a(i7, a6);
        if (a7 > 0) {
            i10 = this.f20706t.getPaddingBottom() + this.f20706t.getPaddingTop() + i6;
        }
        int i13 = a7 + i10;
        this.f20703M.getInputMethodMode();
        qVar.setWindowLayoutType(1002);
        if (qVar.isShowing()) {
            View view = this.f20695C;
            Field field = H.f3262a;
            if (view.isAttachedToWindow()) {
                int i14 = this.f20707u;
                if (i14 == -1) {
                    i14 = -1;
                } else if (i14 == -2) {
                    i14 = this.f20695C.getWidth();
                }
                qVar.setOutsideTouchable(true);
                View view2 = this.f20695C;
                int i15 = this.f20708v;
                int i16 = this.f20709w;
                if (i14 < 0) {
                    i8 = -1;
                } else {
                    i8 = i14;
                }
                if (i13 < 0) {
                    i9 = -1;
                } else {
                    i9 = i13;
                }
                qVar.update(view2, i15, i16, i8, i9);
                return;
            }
            return;
        }
        int i17 = this.f20707u;
        if (i17 == -1) {
            i17 = -1;
        } else if (i17 == -2) {
            i17 = this.f20695C.getWidth();
        }
        qVar.setWidth(i17);
        qVar.setHeight(i13);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f20691N;
            if (method != null) {
                try {
                    method.invoke(qVar, new Object[]{Boolean.TRUE});
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            C2442a0.b(qVar, true);
        }
        qVar.setOutsideTouchable(true);
        qVar.setTouchInterceptor(this.f20697F);
        if (this.f20712z) {
            qVar.setOverlapAnchor(this.f20711y);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = f20692O;
            if (method2 != null) {
                try {
                    method2.invoke(qVar, new Object[]{this.f20701K});
                } catch (Exception e4) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e4);
                }
            }
        } else {
            C2442a0.a(qVar, this.f20701K);
        }
        qVar.showAsDropDown(this.f20695C, this.f20708v, this.f20709w, this.f20693A);
        this.f20706t.setSelection(-1);
        if ((!this.f20702L || this.f20706t.isInTouchMode()) && (i0Var = this.f20706t) != null) {
            i0Var.setListSelectionHidden(true);
            i0Var.requestLayout();
        }
        if (!this.f20702L) {
            this.I.post(this.f20699H);
        }
    }
}
