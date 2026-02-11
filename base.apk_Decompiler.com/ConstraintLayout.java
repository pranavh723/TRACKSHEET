package androidx.constraintlayout.widget;

import A.c;
import A.e;
import A.f;
import A.g;
import A.j;
import A.q;
import A.r;
import A.s;
import A.u;
import A.v;
import Y0.V;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import io.flutter.Build;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import v.C2715c;
import x.C2846b;
import x.C2848d;
import x.C2849e;
import x.C2850f;

public class ConstraintLayout extends ViewGroup {
    public static v I;

    /* renamed from: A  reason: collision with root package name */
    public q f7549A;

    /* renamed from: B  reason: collision with root package name */
    public j f7550B;

    /* renamed from: C  reason: collision with root package name */
    public final int f7551C;

    /* renamed from: D  reason: collision with root package name */
    public HashMap f7552D;
    public final SparseArray E;

    /* renamed from: F  reason: collision with root package name */
    public final g f7553F;

    /* renamed from: G  reason: collision with root package name */
    public int f7554G;

    /* renamed from: H  reason: collision with root package name */
    public int f7555H;

    /* renamed from: r  reason: collision with root package name */
    public final SparseArray f7556r;

    /* renamed from: s  reason: collision with root package name */
    public final ArrayList f7557s = new ArrayList(4);

    /* renamed from: t  reason: collision with root package name */
    public final C2849e f7558t;

    /* renamed from: u  reason: collision with root package name */
    public int f7559u;

    /* renamed from: v  reason: collision with root package name */
    public int f7560v;

    /* renamed from: w  reason: collision with root package name */
    public int f7561w;

    /* renamed from: x  reason: collision with root package name */
    public int f7562x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f7563y;

    /* renamed from: z  reason: collision with root package name */
    public int f7564z;

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, x.e, x.d] */
    /* JADX WARNING: type inference failed for: r2v2, types: [u3.u, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r6v3, types: [java.lang.Object, y.b] */
    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        SparseArray sparseArray = new SparseArray();
        this.f7556r = sparseArray;
        ? dVar = new C2848d();
        dVar.f22483p0 = new ArrayList();
        dVar.f22484q0 = new V((C2849e) dVar);
        ? obj = new Object();
        obj.f21816a = true;
        obj.f21817b = true;
        obj.f21820e = new ArrayList();
        new ArrayList();
        obj.f21821f = null;
        obj.f21822g = new Object();
        obj.f21823h = new ArrayList();
        obj.f21818c = dVar;
        obj.f21819d = dVar;
        dVar.f22485r0 = obj;
        dVar.f22487t0 = null;
        dVar.f22488u0 = false;
        dVar.f22489v0 = new C2715c();
        dVar.f22492y0 = 0;
        dVar.f22493z0 = 0;
        dVar.f22472A0 = new C2846b[4];
        dVar.f22473B0 = new C2846b[4];
        dVar.f22474C0 = 257;
        dVar.f22475D0 = false;
        dVar.f22476E0 = false;
        dVar.f22477F0 = null;
        dVar.f22478G0 = null;
        dVar.f22479H0 = null;
        dVar.f22480I0 = null;
        dVar.f22481J0 = new HashSet();
        dVar.f22482K0 = new Object();
        this.f7558t = dVar;
        this.f7559u = 0;
        this.f7560v = 0;
        this.f7561w = Integer.MAX_VALUE;
        this.f7562x = Integer.MAX_VALUE;
        this.f7563y = true;
        this.f7564z = 257;
        this.f7549A = null;
        this.f7550B = null;
        this.f7551C = -1;
        this.f7552D = new HashMap();
        this.E = new SparseArray();
        g gVar = new g(this, this);
        this.f7553F = gVar;
        this.f7554G = 0;
        this.f7555H = 0;
        dVar.f22443e0 = this;
        dVar.f22487t0 = gVar;
        obj.f21821f = gVar;
        sparseArray.put(getId(), this);
        this.f7549A = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, u.f214b, 0, 0);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == 16) {
                    this.f7559u = obtainStyledAttributes.getDimensionPixelOffset(index, this.f7559u);
                } else if (index == 17) {
                    this.f7560v = obtainStyledAttributes.getDimensionPixelOffset(index, this.f7560v);
                } else if (index == 14) {
                    this.f7561w = obtainStyledAttributes.getDimensionPixelOffset(index, this.f7561w);
                } else if (index == 15) {
                    this.f7562x = obtainStyledAttributes.getDimensionPixelOffset(index, this.f7562x);
                } else if (index == 113) {
                    this.f7564z = obtainStyledAttributes.getInt(index, this.f7564z);
                } else if (index == 56) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            i(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f7550B = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        q qVar = new q();
                        this.f7549A = qVar;
                        qVar.d(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f7549A = null;
                    }
                    this.f7551C = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        dVar.f22474C0 = this.f7564z;
        C2715c.f21876p = dVar.S(512);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.ViewGroup$MarginLayoutParams, A.f] */
    public static f g() {
        ? marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.f43a = -1;
        marginLayoutParams.f45b = -1;
        marginLayoutParams.f47c = -1.0f;
        marginLayoutParams.f49d = true;
        marginLayoutParams.f51e = -1;
        marginLayoutParams.f53f = -1;
        marginLayoutParams.f55g = -1;
        marginLayoutParams.f57h = -1;
        marginLayoutParams.f59i = -1;
        marginLayoutParams.j = -1;
        marginLayoutParams.f62k = -1;
        marginLayoutParams.f63l = -1;
        marginLayoutParams.f65m = -1;
        marginLayoutParams.f67n = -1;
        marginLayoutParams.f68o = -1;
        marginLayoutParams.f70p = -1;
        marginLayoutParams.f72q = 0;
        marginLayoutParams.f73r = 0.0f;
        marginLayoutParams.f74s = -1;
        marginLayoutParams.f75t = -1;
        marginLayoutParams.f76u = -1;
        marginLayoutParams.f77v = -1;
        marginLayoutParams.f78w = Integer.MIN_VALUE;
        marginLayoutParams.f79x = Integer.MIN_VALUE;
        marginLayoutParams.f80y = Integer.MIN_VALUE;
        marginLayoutParams.f81z = Integer.MIN_VALUE;
        marginLayoutParams.f20A = Integer.MIN_VALUE;
        marginLayoutParams.f21B = Integer.MIN_VALUE;
        marginLayoutParams.f22C = Integer.MIN_VALUE;
        marginLayoutParams.f23D = 0;
        marginLayoutParams.E = 0.5f;
        marginLayoutParams.f24F = 0.5f;
        marginLayoutParams.f25G = null;
        marginLayoutParams.f26H = -1.0f;
        marginLayoutParams.I = -1.0f;
        marginLayoutParams.f27J = 0;
        marginLayoutParams.f28K = 0;
        marginLayoutParams.f29L = 0;
        marginLayoutParams.f30M = 0;
        marginLayoutParams.f31N = 0;
        marginLayoutParams.f32O = 0;
        marginLayoutParams.f33P = 0;
        marginLayoutParams.f34Q = 0;
        marginLayoutParams.f35R = 1.0f;
        marginLayoutParams.f36S = 1.0f;
        marginLayoutParams.f37T = -1;
        marginLayoutParams.U = -1;
        marginLayoutParams.f38V = -1;
        marginLayoutParams.f39W = false;
        marginLayoutParams.f40X = false;
        marginLayoutParams.f41Y = null;
        marginLayoutParams.f42Z = 0;
        marginLayoutParams.f44a0 = true;
        marginLayoutParams.f46b0 = true;
        marginLayoutParams.f48c0 = false;
        marginLayoutParams.f50d0 = false;
        marginLayoutParams.f52e0 = false;
        marginLayoutParams.f54f0 = -1;
        marginLayoutParams.f56g0 = -1;
        marginLayoutParams.f58h0 = -1;
        marginLayoutParams.f60i0 = -1;
        marginLayoutParams.f61j0 = Integer.MIN_VALUE;
        marginLayoutParams.k0 = Integer.MIN_VALUE;
        marginLayoutParams.f64l0 = 0.5f;
        marginLayoutParams.f71p0 = new C2848d();
        return marginLayoutParams;
    }

    private int getPaddingWidth() {
        int max = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int max2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        if (max2 > 0) {
            return max2;
        }
        return max;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [A.v, java.lang.Object] */
    public static v getSharedValues() {
        if (I == null) {
            ? obj = new Object();
            new SparseIntArray();
            new HashMap();
            I = obj;
        }
        return I;
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof f;
    }

    public final void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.f7557s;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                ((c) arrayList.get(i6)).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = (float) getWidth();
            float height = (float) getHeight();
            int childCount = getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                if (!(childAt.getVisibility() == 8 || (tag = childAt.getTag()) == null || !(tag instanceof String))) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i8 = (int) ((((float) parseInt) / 1080.0f) * width);
                        int i9 = (int) ((((float) parseInt2) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f6 = (float) i8;
                        float f7 = (float) i9;
                        float f8 = (float) (i8 + ((int) ((((float) parseInt3) / 1080.0f) * width)));
                        Canvas canvas2 = canvas;
                        canvas2.drawLine(f6, f7, f8, f7, paint);
                        float f9 = f6;
                        float parseInt4 = (float) (i9 + ((int) ((((float) Integer.parseInt(split[3])) / 1920.0f) * height)));
                        float f10 = f8;
                        canvas2.drawLine(f10, f7, f8, parseInt4, paint);
                        float f11 = f7;
                        float f12 = parseInt4;
                        float f13 = f9;
                        canvas2.drawLine(f10, f12, f13, parseInt4, paint);
                        float f14 = f10;
                        float f15 = f13;
                        float f16 = f11;
                        canvas2.drawLine(f15, f12, f13, f16, paint);
                        float f17 = f16;
                        float f18 = f12;
                        float f19 = f17;
                        paint.setColor(-16711936);
                        float f20 = f14;
                        canvas2.drawLine(f15, f19, f20, f18, paint);
                        canvas2.drawLine(f15, f18, f20, f19, paint);
                    }
                }
            }
        }
    }

    public final void forceLayout() {
        this.f7563y = true;
        super.forceLayout();
    }

    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return g();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, A.f, java.lang.Object] */
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ? marginLayoutParams = new ViewGroup.MarginLayoutParams(context, attributeSet);
        marginLayoutParams.f43a = -1;
        marginLayoutParams.f45b = -1;
        marginLayoutParams.f47c = -1.0f;
        marginLayoutParams.f49d = true;
        marginLayoutParams.f51e = -1;
        marginLayoutParams.f53f = -1;
        marginLayoutParams.f55g = -1;
        marginLayoutParams.f57h = -1;
        marginLayoutParams.f59i = -1;
        marginLayoutParams.j = -1;
        marginLayoutParams.f62k = -1;
        marginLayoutParams.f63l = -1;
        marginLayoutParams.f65m = -1;
        marginLayoutParams.f67n = -1;
        marginLayoutParams.f68o = -1;
        marginLayoutParams.f70p = -1;
        marginLayoutParams.f72q = 0;
        marginLayoutParams.f73r = 0.0f;
        marginLayoutParams.f74s = -1;
        marginLayoutParams.f75t = -1;
        marginLayoutParams.f76u = -1;
        marginLayoutParams.f77v = -1;
        marginLayoutParams.f78w = Integer.MIN_VALUE;
        marginLayoutParams.f79x = Integer.MIN_VALUE;
        marginLayoutParams.f80y = Integer.MIN_VALUE;
        marginLayoutParams.f81z = Integer.MIN_VALUE;
        marginLayoutParams.f20A = Integer.MIN_VALUE;
        marginLayoutParams.f21B = Integer.MIN_VALUE;
        marginLayoutParams.f22C = Integer.MIN_VALUE;
        marginLayoutParams.f23D = 0;
        marginLayoutParams.E = 0.5f;
        marginLayoutParams.f24F = 0.5f;
        marginLayoutParams.f25G = null;
        marginLayoutParams.f26H = -1.0f;
        marginLayoutParams.I = -1.0f;
        marginLayoutParams.f27J = 0;
        marginLayoutParams.f28K = 0;
        marginLayoutParams.f29L = 0;
        marginLayoutParams.f30M = 0;
        marginLayoutParams.f31N = 0;
        marginLayoutParams.f32O = 0;
        marginLayoutParams.f33P = 0;
        marginLayoutParams.f34Q = 0;
        marginLayoutParams.f35R = 1.0f;
        marginLayoutParams.f36S = 1.0f;
        marginLayoutParams.f37T = -1;
        marginLayoutParams.U = -1;
        marginLayoutParams.f38V = -1;
        marginLayoutParams.f39W = false;
        marginLayoutParams.f40X = false;
        marginLayoutParams.f41Y = null;
        marginLayoutParams.f42Z = 0;
        marginLayoutParams.f44a0 = true;
        marginLayoutParams.f46b0 = true;
        marginLayoutParams.f48c0 = false;
        marginLayoutParams.f50d0 = false;
        marginLayoutParams.f52e0 = false;
        marginLayoutParams.f54f0 = -1;
        marginLayoutParams.f56g0 = -1;
        marginLayoutParams.f58h0 = -1;
        marginLayoutParams.f60i0 = -1;
        marginLayoutParams.f61j0 = Integer.MIN_VALUE;
        marginLayoutParams.k0 = Integer.MIN_VALUE;
        marginLayoutParams.f64l0 = 0.5f;
        marginLayoutParams.f71p0 = new C2848d();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u.f214b);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = obtainStyledAttributes.getIndex(i6);
            int i7 = e.f19a.get(index);
            switch (i7) {
                case 1:
                    marginLayoutParams.f38V = obtainStyledAttributes.getInt(index, marginLayoutParams.f38V);
                    break;
                case 2:
                    int resourceId = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f70p);
                    marginLayoutParams.f70p = resourceId;
                    if (resourceId != -1) {
                        break;
                    } else {
                        marginLayoutParams.f70p = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 3:
                    marginLayoutParams.f72q = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.f72q);
                    break;
                case 4:
                    float f6 = obtainStyledAttributes.getFloat(index, marginLayoutParams.f73r) % 360.0f;
                    marginLayoutParams.f73r = f6;
                    if (f6 >= 0.0f) {
                        break;
                    } else {
                        marginLayoutParams.f73r = (360.0f - f6) % 360.0f;
                        break;
                    }
                case 5:
                    marginLayoutParams.f43a = obtainStyledAttributes.getDimensionPixelOffset(index, marginLayoutParams.f43a);
                    break;
                case 6:
                    marginLayoutParams.f45b = obtainStyledAttributes.getDimensionPixelOffset(index, marginLayoutParams.f45b);
                    break;
                case 7:
                    marginLayoutParams.f47c = obtainStyledAttributes.getFloat(index, marginLayoutParams.f47c);
                    break;
                case 8:
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f51e);
                    marginLayoutParams.f51e = resourceId2;
                    if (resourceId2 != -1) {
                        break;
                    } else {
                        marginLayoutParams.f51e = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 9:
                    int resourceId3 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f53f);
                    marginLayoutParams.f53f = resourceId3;
                    if (resourceId3 != -1) {
                        break;
                    } else {
                        marginLayoutParams.f53f = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 10:
                    int resourceId4 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f55g);
                    marginLayoutParams.f55g = resourceId4;
                    if (resourceId4 != -1) {
                        break;
                    } else {
                        marginLayoutParams.f55g = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 11:
                    int resourceId5 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f57h);
                    marginLayoutParams.f57h = resourceId5;
                    if (resourceId5 != -1) {
                        break;
                    } else {
                        marginLayoutParams.f57h = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 12:
                    int resourceId6 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f59i);
                    marginLayoutParams.f59i = resourceId6;
                    if (resourceId6 != -1) {
                        break;
                    } else {
                        marginLayoutParams.f59i = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 13:
                    int resourceId7 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.j);
                    marginLayoutParams.j = resourceId7;
                    if (resourceId7 != -1) {
                        break;
                    } else {
                        marginLayoutParams.j = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 14:
                    int resourceId8 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f62k);
                    marginLayoutParams.f62k = resourceId8;
                    if (resourceId8 != -1) {
                        break;
                    } else {
                        marginLayoutParams.f62k = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 15:
                    int resourceId9 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f63l);
                    marginLayoutParams.f63l = resourceId9;
                    if (resourceId9 != -1) {
                        break;
                    } else {
                        marginLayoutParams.f63l = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 16:
                    int resourceId10 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f65m);
                    marginLayoutParams.f65m = resourceId10;
                    if (resourceId10 != -1) {
                        break;
                    } else {
                        marginLayoutParams.f65m = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 17:
                    int resourceId11 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f74s);
                    marginLayoutParams.f74s = resourceId11;
                    if (resourceId11 != -1) {
                        break;
                    } else {
                        marginLayoutParams.f74s = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 18:
                    int resourceId12 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f75t);
                    marginLayoutParams.f75t = resourceId12;
                    if (resourceId12 != -1) {
                        break;
                    } else {
                        marginLayoutParams.f75t = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 19:
                    int resourceId13 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f76u);
                    marginLayoutParams.f76u = resourceId13;
                    if (resourceId13 != -1) {
                        break;
                    } else {
                        marginLayoutParams.f76u = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 20:
                    int resourceId14 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f77v);
                    marginLayoutParams.f77v = resourceId14;
                    if (resourceId14 != -1) {
                        break;
                    } else {
                        marginLayoutParams.f77v = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 21:
                    marginLayoutParams.f78w = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.f78w);
                    break;
                case Build.API_LEVELS.API_22 /*22*/:
                    marginLayoutParams.f79x = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.f79x);
                    break;
                case Build.API_LEVELS.API_23 /*23*/:
                    marginLayoutParams.f80y = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.f80y);
                    break;
                case 24:
                    marginLayoutParams.f81z = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.f81z);
                    break;
                case Build.API_LEVELS.API_25 /*25*/:
                    marginLayoutParams.f20A = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.f20A);
                    break;
                case Build.API_LEVELS.API_26 /*26*/:
                    marginLayoutParams.f21B = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.f21B);
                    break;
                case Build.API_LEVELS.API_27 /*27*/:
                    marginLayoutParams.f39W = obtainStyledAttributes.getBoolean(index, marginLayoutParams.f39W);
                    break;
                case Build.API_LEVELS.API_28 /*28*/:
                    marginLayoutParams.f40X = obtainStyledAttributes.getBoolean(index, marginLayoutParams.f40X);
                    break;
                case Build.API_LEVELS.API_29 /*29*/:
                    marginLayoutParams.E = obtainStyledAttributes.getFloat(index, marginLayoutParams.E);
                    break;
                case Build.API_LEVELS.API_30 /*30*/:
                    marginLayoutParams.f24F = obtainStyledAttributes.getFloat(index, marginLayoutParams.f24F);
                    break;
                case Build.API_LEVELS.API_31 /*31*/:
                    int i8 = obtainStyledAttributes.getInt(index, 0);
                    marginLayoutParams.f29L = i8;
                    if (i8 != 1) {
                        break;
                    } else {
                        Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        break;
                    }
                case Build.API_LEVELS.API_32 /*32*/:
                    int i9 = obtainStyledAttributes.getInt(index, 0);
                    marginLayoutParams.f30M = i9;
                    if (i9 != 1) {
                        break;
                    } else {
                        Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        break;
                    }
                case Build.API_LEVELS.API_33 /*33*/:
                    try {
                        marginLayoutParams.f31N = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.f31N);
                        break;
                    } catch (Exception unused) {
                        if (obtainStyledAttributes.getInt(index, marginLayoutParams.f31N) != -2) {
                            break;
                        } else {
                            marginLayoutParams.f31N = -2;
                            break;
                        }
                    }
                case Build.API_LEVELS.API_34 /*34*/:
                    try {
                        marginLayoutParams.f33P = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.f33P);
                        break;
                    } catch (Exception unused2) {
                        if (obtainStyledAttributes.getInt(index, marginLayoutParams.f33P) != -2) {
                            break;
                        } else {
                            marginLayoutParams.f33P = -2;
                            break;
                        }
                    }
                case Build.API_LEVELS.API_35 /*35*/:
                    marginLayoutParams.f35R = Math.max(0.0f, obtainStyledAttributes.getFloat(index, marginLayoutParams.f35R));
                    marginLayoutParams.f29L = 2;
                    break;
                case Build.API_LEVELS.API_36 /*36*/:
                    try {
                        marginLayoutParams.f32O = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.f32O);
                        break;
                    } catch (Exception unused3) {
                        if (obtainStyledAttributes.getInt(index, marginLayoutParams.f32O) != -2) {
                            break;
                        } else {
                            marginLayoutParams.f32O = -2;
                            break;
                        }
                    }
                case 37:
                    try {
                        marginLayoutParams.f34Q = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.f34Q);
                        break;
                    } catch (Exception unused4) {
                        if (obtainStyledAttributes.getInt(index, marginLayoutParams.f34Q) != -2) {
                            break;
                        } else {
                            marginLayoutParams.f34Q = -2;
                            break;
                        }
                    }
                case 38:
                    marginLayoutParams.f36S = Math.max(0.0f, obtainStyledAttributes.getFloat(index, marginLayoutParams.f36S));
                    marginLayoutParams.f30M = 2;
                    break;
                default:
                    switch (i7) {
                        case 44:
                            q.g(marginLayoutParams, obtainStyledAttributes.getString(index));
                            break;
                        case 45:
                            marginLayoutParams.f26H = obtainStyledAttributes.getFloat(index, marginLayoutParams.f26H);
                            break;
                        case 46:
                            marginLayoutParams.I = obtainStyledAttributes.getFloat(index, marginLayoutParams.I);
                            break;
                        case 47:
                            marginLayoutParams.f27J = obtainStyledAttributes.getInt(index, 0);
                            break;
                        case 48:
                            marginLayoutParams.f28K = obtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            marginLayoutParams.f37T = obtainStyledAttributes.getDimensionPixelOffset(index, marginLayoutParams.f37T);
                            break;
                        case 50:
                            marginLayoutParams.U = obtainStyledAttributes.getDimensionPixelOffset(index, marginLayoutParams.U);
                            break;
                        case 51:
                            marginLayoutParams.f41Y = obtainStyledAttributes.getString(index);
                            break;
                        case 52:
                            int resourceId15 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f67n);
                            marginLayoutParams.f67n = resourceId15;
                            if (resourceId15 != -1) {
                                break;
                            } else {
                                marginLayoutParams.f67n = obtainStyledAttributes.getInt(index, -1);
                                break;
                            }
                        case 53:
                            int resourceId16 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.f68o);
                            marginLayoutParams.f68o = resourceId16;
                            if (resourceId16 != -1) {
                                break;
                            } else {
                                marginLayoutParams.f68o = obtainStyledAttributes.getInt(index, -1);
                                break;
                            }
                        case 54:
                            marginLayoutParams.f23D = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.f23D);
                            break;
                        case 55:
                            marginLayoutParams.f22C = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.f22C);
                            break;
                        default:
                            switch (i7) {
                                case 64:
                                    q.f(marginLayoutParams, obtainStyledAttributes, index, 0);
                                    break;
                                case 65:
                                    q.f(marginLayoutParams, obtainStyledAttributes, index, 1);
                                    break;
                                case 66:
                                    marginLayoutParams.f42Z = obtainStyledAttributes.getInt(index, marginLayoutParams.f42Z);
                                    break;
                                case 67:
                                    marginLayoutParams.f49d = obtainStyledAttributes.getBoolean(index, marginLayoutParams.f49d);
                                    break;
                            }
                    }
            }
        }
        obtainStyledAttributes.recycle();
        marginLayoutParams.a();
        return marginLayoutParams;
    }

    public int getMaxHeight() {
        return this.f7562x;
    }

    public int getMaxWidth() {
        return this.f7561w;
    }

    public int getMinHeight() {
        return this.f7560v;
    }

    public int getMinWidth() {
        return this.f7559u;
    }

    public int getOptimizationLevel() {
        return this.f7558t.f22474C0;
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        C2849e eVar = this.f7558t;
        if (eVar.j == null) {
            int id2 = getId();
            if (id2 != -1) {
                eVar.j = getContext().getResources().getResourceEntryName(id2);
            } else {
                eVar.j = "parent";
            }
        }
        if (eVar.f22447g0 == null) {
            eVar.f22447g0 = eVar.j;
            Log.v("ConstraintLayout", " setDebugName " + eVar.f22447g0);
        }
        Iterator it = eVar.f22483p0.iterator();
        while (it.hasNext()) {
            C2848d dVar = (C2848d) it.next();
            View view = dVar.f22443e0;
            if (view != null) {
                if (dVar.j == null && (id = view.getId()) != -1) {
                    dVar.j = getContext().getResources().getResourceEntryName(id);
                }
                if (dVar.f22447g0 == null) {
                    dVar.f22447g0 = dVar.j;
                    Log.v("ConstraintLayout", " setDebugName " + dVar.f22447g0);
                }
            }
        }
        eVar.l(sb);
        return sb.toString();
    }

    public final C2848d h(View view) {
        if (view == this) {
            return this.f7558t;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof f) {
            return ((f) view.getLayoutParams()).f71p0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof f) {
            return ((f) view.getLayoutParams()).f71p0;
        }
        return null;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(int r10) {
        /*
            r9 = this;
            A.j r0 = new A.j
            android.content.Context r1 = r9.getContext()
            r2 = 0
            r3 = 0
            r0.<init>((int) r2, (boolean) r3)
            android.util.SparseArray r2 = new android.util.SparseArray
            r2.<init>()
            r0.f99s = r2
            android.util.SparseArray r2 = new android.util.SparseArray
            r2.<init>()
            r0.f100t = r2
            android.content.res.Resources r2 = r1.getResources()
            android.content.res.XmlResourceParser r10 = r2.getXml(r10)
            int r2 = r10.getEventType()     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0048 }
            r3 = 0
        L_0x0026:
            r4 = 1
            if (r2 == r4) goto L_0x00ad
            if (r2 == 0) goto L_0x009e
            r5 = 2
            if (r2 == r5) goto L_0x0030
            goto L_0x00a1
        L_0x0030:
            java.lang.String r2 = r10.getName()     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0048 }
            int r6 = r2.hashCode()     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0048 }
            r7 = 4
            r8 = 3
            switch(r6) {
                case -1349929691: goto L_0x006a;
                case 80204913: goto L_0x0060;
                case 1382829617: goto L_0x0057;
                case 1657696882: goto L_0x004d;
                case 1901439077: goto L_0x003e;
                default: goto L_0x003d;
            }     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0048 }
        L_0x003d:
            goto L_0x0074
        L_0x003e:
            java.lang.String r4 = "Variant"
            boolean r2 = r2.equals(r4)     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0048 }
            if (r2 == 0) goto L_0x0074
            r4 = r8
            goto L_0x0075
        L_0x0048:
            r10 = move-exception
            goto L_0x00a6
        L_0x004a:
            r10 = move-exception
            goto L_0x00aa
        L_0x004d:
            java.lang.String r4 = "layoutDescription"
            boolean r2 = r2.equals(r4)     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0048 }
            if (r2 == 0) goto L_0x0074
            r4 = 0
            goto L_0x0075
        L_0x0057:
            java.lang.String r6 = "StateSet"
            boolean r2 = r2.equals(r6)     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0048 }
            if (r2 == 0) goto L_0x0074
            goto L_0x0075
        L_0x0060:
            java.lang.String r4 = "State"
            boolean r2 = r2.equals(r4)     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0048 }
            if (r2 == 0) goto L_0x0074
            r4 = r5
            goto L_0x0075
        L_0x006a:
            java.lang.String r4 = "ConstraintSet"
            boolean r2 = r2.equals(r4)     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0048 }
            if (r2 == 0) goto L_0x0074
            r4 = r7
            goto L_0x0075
        L_0x0074:
            r4 = -1
        L_0x0075:
            if (r4 == r5) goto L_0x008f
            if (r4 == r8) goto L_0x0080
            if (r4 == r7) goto L_0x007c
            goto L_0x00a1
        L_0x007c:
            r0.N(r1, r10)     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0048 }
            goto L_0x00a1
        L_0x0080:
            A.i r2 = new A.i     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0048 }
            r2.<init>(r1, r10)     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0048 }
            if (r3 == 0) goto L_0x00a1
            java.lang.Object r4 = r3.f92c     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0048 }
            java.util.ArrayList r4 = (java.util.ArrayList) r4     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0048 }
            r4.add(r2)     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0048 }
            goto L_0x00a1
        L_0x008f:
            A.h r3 = new A.h     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0048 }
            r3.<init>(r1, r10)     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0048 }
            java.lang.Object r2 = r0.f99s     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0048 }
            android.util.SparseArray r2 = (android.util.SparseArray) r2     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0048 }
            int r4 = r3.f90a     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0048 }
            r2.put(r4, r3)     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0048 }
            goto L_0x00a1
        L_0x009e:
            r10.getName()     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0048 }
        L_0x00a1:
            int r2 = r10.next()     // Catch:{ XmlPullParserException -> 0x004a, IOException -> 0x0048 }
            goto L_0x0026
        L_0x00a6:
            r10.printStackTrace()
            goto L_0x00ad
        L_0x00aa:
            r10.printStackTrace()
        L_0x00ad:
            r9.f7550B = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.i(int):void");
    }

    public final void j(C2848d dVar, f fVar, SparseArray sparseArray, int i6, int i7) {
        View view = (View) this.f7556r.get(i6);
        C2848d dVar2 = (C2848d) sparseArray.get(i6);
        if (dVar2 != null && view != null && (view.getLayoutParams() instanceof f)) {
            fVar.f48c0 = true;
            if (i7 == 6) {
                f fVar2 = (f) view.getLayoutParams();
                fVar2.f48c0 = true;
                fVar2.f71p0.E = true;
            }
            dVar.g(6).a(dVar2.g(i7), fVar.f23D, fVar.f22C);
            dVar.E = true;
            dVar.g(3).g();
            dVar.g(5).g();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v14, resolved type: android.view.View} */
    /* JADX WARNING: type inference failed for: r7v28, types: [A.a, A.c, android.view.View] */
    /* JADX WARNING: type inference failed for: r8v14, types: [x.a, x.d] */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x01e9, code lost:
        r28 = r11;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:270:0x06f8  */
    /* JADX WARNING: Removed duplicated region for block: B:275:0x0710  */
    /* JADX WARNING: Removed duplicated region for block: B:282:0x072e  */
    /* JADX WARNING: Removed duplicated region for block: B:288:0x0750  */
    /* JADX WARNING: Removed duplicated region for block: B:296:0x077a  */
    /* JADX WARNING: Removed duplicated region for block: B:300:0x0796  */
    /* JADX WARNING: Removed duplicated region for block: B:307:0x07b7  */
    /* JADX WARNING: Removed duplicated region for block: B:309:0x07c0  */
    /* JADX WARNING: Removed duplicated region for block: B:318:0x07e2  */
    /* JADX WARNING: Removed duplicated region for block: B:321:0x07ea  */
    /* JADX WARNING: Removed duplicated region for block: B:397:0x0914  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean k() {
        /*
            r32 = this;
            r1 = r32
            int r0 = r1.getChildCount()
            r2 = 0
        L_0x0007:
            r8 = 1
            if (r2 >= r0) goto L_0x0019
            android.view.View r3 = r1.getChildAt(r2)
            boolean r3 = r3.isLayoutRequested()
            if (r3 == 0) goto L_0x0016
            r9 = r8
            goto L_0x001a
        L_0x0016:
            int r2 = r2 + 1
            goto L_0x0007
        L_0x0019:
            r9 = 0
        L_0x001a:
            if (r9 == 0) goto L_0x098d
            boolean r10 = r1.isInEditMode()
            int r11 = r1.getChildCount()
            r0 = 0
        L_0x0025:
            if (r0 >= r11) goto L_0x0038
            android.view.View r2 = r1.getChildAt(r0)
            x.d r2 = r1.h(r2)
            if (r2 != 0) goto L_0x0032
            goto L_0x0035
        L_0x0032:
            r2.A()
        L_0x0035:
            int r0 = r0 + 1
            goto L_0x0025
        L_0x0038:
            x.e r12 = r1.f7558t
            r13 = -1
            if (r10 == 0) goto L_0x00c0
            r0 = 0
        L_0x003e:
            if (r0 >= r11) goto L_0x00c0
            android.view.View r3 = r1.getChildAt(r0)
            android.content.res.Resources r4 = r1.getResources()     // Catch:{ NotFoundException -> 0x00bc }
            int r5 = r3.getId()     // Catch:{ NotFoundException -> 0x00bc }
            java.lang.String r4 = r4.getResourceName(r5)     // Catch:{ NotFoundException -> 0x00bc }
            int r5 = r3.getId()     // Catch:{ NotFoundException -> 0x00bc }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ NotFoundException -> 0x00bc }
            if (r4 == 0) goto L_0x007a
            java.util.HashMap r6 = r1.f7552D     // Catch:{ NotFoundException -> 0x00bc }
            if (r6 != 0) goto L_0x0065
            java.util.HashMap r6 = new java.util.HashMap     // Catch:{ NotFoundException -> 0x00bc }
            r6.<init>()     // Catch:{ NotFoundException -> 0x00bc }
            r1.f7552D = r6     // Catch:{ NotFoundException -> 0x00bc }
        L_0x0065:
            java.lang.String r6 = "/"
            int r6 = r4.indexOf(r6)     // Catch:{ NotFoundException -> 0x00bc }
            if (r6 == r13) goto L_0x0074
            int r6 = r6 + 1
            java.lang.String r6 = r4.substring(r6)     // Catch:{ NotFoundException -> 0x00bc }
            goto L_0x0075
        L_0x0074:
            r6 = r4
        L_0x0075:
            java.util.HashMap r14 = r1.f7552D     // Catch:{ NotFoundException -> 0x00bc }
            r14.put(r6, r5)     // Catch:{ NotFoundException -> 0x00bc }
        L_0x007a:
            r5 = 47
            int r5 = r4.indexOf(r5)     // Catch:{ NotFoundException -> 0x00bc }
            if (r5 == r13) goto L_0x0088
            int r5 = r5 + 1
            java.lang.String r4 = r4.substring(r5)     // Catch:{ NotFoundException -> 0x00bc }
        L_0x0088:
            int r3 = r3.getId()     // Catch:{ NotFoundException -> 0x00bc }
            if (r3 != 0) goto L_0x0090
        L_0x008e:
            r3 = r12
            goto L_0x00ba
        L_0x0090:
            android.util.SparseArray r5 = r1.f7556r     // Catch:{ NotFoundException -> 0x00bc }
            java.lang.Object r5 = r5.get(r3)     // Catch:{ NotFoundException -> 0x00bc }
            android.view.View r5 = (android.view.View) r5     // Catch:{ NotFoundException -> 0x00bc }
            if (r5 != 0) goto L_0x00ab
            android.view.View r5 = r1.findViewById(r3)     // Catch:{ NotFoundException -> 0x00bc }
            if (r5 == 0) goto L_0x00ab
            if (r5 == r1) goto L_0x00ab
            android.view.ViewParent r3 = r5.getParent()     // Catch:{ NotFoundException -> 0x00bc }
            if (r3 != r1) goto L_0x00ab
            r1.onViewAdded(r5)     // Catch:{ NotFoundException -> 0x00bc }
        L_0x00ab:
            if (r5 != r1) goto L_0x00ae
            goto L_0x008e
        L_0x00ae:
            if (r5 != 0) goto L_0x00b2
            r3 = 0
            goto L_0x00ba
        L_0x00b2:
            android.view.ViewGroup$LayoutParams r3 = r5.getLayoutParams()     // Catch:{ NotFoundException -> 0x00bc }
            A.f r3 = (A.f) r3     // Catch:{ NotFoundException -> 0x00bc }
            x.d r3 = r3.f71p0     // Catch:{ NotFoundException -> 0x00bc }
        L_0x00ba:
            r3.f22447g0 = r4     // Catch:{ NotFoundException -> 0x00bc }
        L_0x00bc:
            int r0 = r0 + 1
            goto L_0x003e
        L_0x00c0:
            int r0 = r1.f7551C
            if (r0 == r13) goto L_0x00d1
            r0 = 0
        L_0x00c5:
            if (r0 >= r11) goto L_0x00d1
            android.view.View r3 = r1.getChildAt(r0)
            r3.getId()
            int r0 = r0 + 1
            goto L_0x00c5
        L_0x00d1:
            A.q r3 = r1.f7549A
            if (r3 == 0) goto L_0x04e5
            int r4 = r1.getChildCount()
            java.util.HashSet r5 = new java.util.HashSet
            java.util.HashMap r6 = r3.f211c
            java.util.Set r0 = r6.keySet()
            r5.<init>(r0)
            r15 = 0
        L_0x00e5:
            if (r15 >= r4) goto L_0x041d
            android.view.View r2 = r1.getChildAt(r15)
            int r0 = r2.getId()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            boolean r7 = r6.containsKey(r7)
            java.lang.String r14 = "ConstraintSet"
            if (r7 != 0) goto L_0x012d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r7 = "id unknown "
            r0.<init>(r7)
            android.content.Context r7 = r2.getContext()     // Catch:{ Exception -> 0x0113 }
            android.content.res.Resources r7 = r7.getResources()     // Catch:{ Exception -> 0x0113 }
            int r2 = r2.getId()     // Catch:{ Exception -> 0x0113 }
            java.lang.String r2 = r7.getResourceEntryName(r2)     // Catch:{ Exception -> 0x0113 }
            goto L_0x0115
        L_0x0113:
            java.lang.String r2 = "UNKNOWN"
        L_0x0115:
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            android.util.Log.w(r14, r0)
        L_0x011f:
            r19 = r3
            r20 = r5
            r21 = r9
            r23 = r10
            r28 = r11
            r25 = r15
            goto L_0x040d
        L_0x012d:
            boolean r7 = r3.f210b
            if (r7 == 0) goto L_0x013c
            if (r0 == r13) goto L_0x0134
            goto L_0x013c
        L_0x0134:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r2 = "All children of ConstraintLayout must have ids to use ConstraintSet"
            r0.<init>(r2)
            throw r0
        L_0x013c:
            if (r0 != r13) goto L_0x013f
        L_0x013e:
            goto L_0x011f
        L_0x013f:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            boolean r7 = r6.containsKey(r7)
            if (r7 == 0) goto L_0x03f0
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            r5.remove(r7)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            java.lang.Object r7 = r6.get(r7)
            A.l r7 = (A.l) r7
            if (r7 != 0) goto L_0x015d
            goto L_0x013e
        L_0x015d:
            boolean r14 = r2 instanceof A.a
            if (r14 == 0) goto L_0x018f
            A.m r14 = r7.f115d
            r14.f157h0 = r8
            r8 = r2
            A.a r8 = (A.a) r8
            r8.setId(r0)
            int r0 = r14.f153f0
            r8.setType(r0)
            int r0 = r14.f155g0
            r8.setMargin(r0)
            boolean r0 = r14.n0
            r8.setAllowsGoneWidget(r0)
            int[] r0 = r14.f159i0
            if (r0 == 0) goto L_0x0182
            r8.setReferencedIds(r0)
            goto L_0x018f
        L_0x0182:
            java.lang.String r0 = r14.f160j0
            if (r0 == 0) goto L_0x018f
            int[] r0 = A.q.b(r8, r0)
            r14.f159i0 = r0
            r8.setReferencedIds(r0)
        L_0x018f:
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            r8 = r0
            A.f r8 = (A.f) r8
            r8.a()
            r7.a(r8)
            java.util.HashMap r14 = r7.f117f
            java.lang.String r13 = "\" not found on "
            r19 = r3
            java.lang.String r3 = " Custom Attribute \""
            r20 = r5
            java.lang.String r5 = "TransitionLayout"
            r21 = r9
            java.lang.Class r9 = r2.getClass()
            java.util.Set r0 = r14.keySet()
            java.util.Iterator r22 = r0.iterator()
        L_0x01b6:
            boolean r0 = r22.hasNext()
            if (r0 == 0) goto L_0x0335
            java.lang.Object r0 = r22.next()
            r23 = r10
            r10 = r0
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r0 = r14.get(r10)
            A.b r0 = (A.b) r0
            r24 = r14
            boolean r14 = r0.f5a
            if (r14 != 0) goto L_0x01da
            java.lang.String r14 = "set"
            java.lang.String r14 = A.d.j(r14, r10)
        L_0x01d7:
            r25 = r15
            goto L_0x01dc
        L_0x01da:
            r14 = r10
            goto L_0x01d7
        L_0x01dc:
            int r15 = r0.f6b     // Catch:{ NoSuchMethodException -> 0x020d, IllegalAccessException -> 0x0208, InvocationTargetException -> 0x0203 }
            int r15 = v.C2717e.d(r15)     // Catch:{ NoSuchMethodException -> 0x020d, IllegalAccessException -> 0x0208, InvocationTargetException -> 0x0203 }
            java.lang.Class r26 = java.lang.Float.TYPE
            java.lang.Class r27 = java.lang.Integer.TYPE
            switch(r15) {
                case 0: goto L_0x02ac;
                case 1: goto L_0x0293;
                case 2: goto L_0x027a;
                case 3: goto L_0x0254;
                case 4: goto L_0x0240;
                case 5: goto L_0x0228;
                case 6: goto L_0x0212;
                case 7: goto L_0x01ed;
                default: goto L_0x01e9;
            }
        L_0x01e9:
            r28 = r11
            goto L_0x032b
        L_0x01ed:
            java.lang.Class[] r15 = new java.lang.Class[]{r27}     // Catch:{ NoSuchMethodException -> 0x020d, IllegalAccessException -> 0x0208, InvocationTargetException -> 0x0203 }
            java.lang.reflect.Method r15 = r9.getMethod(r14, r15)     // Catch:{ NoSuchMethodException -> 0x020d, IllegalAccessException -> 0x0208, InvocationTargetException -> 0x0203 }
            int r0 = r0.f7c     // Catch:{ NoSuchMethodException -> 0x020d, IllegalAccessException -> 0x0208, InvocationTargetException -> 0x0203 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ NoSuchMethodException -> 0x020d, IllegalAccessException -> 0x0208, InvocationTargetException -> 0x0203 }
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch:{ NoSuchMethodException -> 0x020d, IllegalAccessException -> 0x0208, InvocationTargetException -> 0x0203 }
            r15.invoke(r2, r0)     // Catch:{ NoSuchMethodException -> 0x020d, IllegalAccessException -> 0x0208, InvocationTargetException -> 0x0203 }
            goto L_0x01e9
        L_0x0203:
            r0 = move-exception
            r28 = r11
            goto L_0x02c4
        L_0x0208:
            r0 = move-exception
            r28 = r11
            goto L_0x02da
        L_0x020d:
            r0 = move-exception
            r28 = r11
            goto L_0x02f0
        L_0x0212:
            java.lang.Class[] r15 = new java.lang.Class[]{r26}     // Catch:{ NoSuchMethodException -> 0x020d, IllegalAccessException -> 0x0208, InvocationTargetException -> 0x0203 }
            java.lang.reflect.Method r15 = r9.getMethod(r14, r15)     // Catch:{ NoSuchMethodException -> 0x020d, IllegalAccessException -> 0x0208, InvocationTargetException -> 0x0203 }
            float r0 = r0.f8d     // Catch:{ NoSuchMethodException -> 0x020d, IllegalAccessException -> 0x0208, InvocationTargetException -> 0x0203 }
            java.lang.Float r0 = java.lang.Float.valueOf(r0)     // Catch:{ NoSuchMethodException -> 0x020d, IllegalAccessException -> 0x0208, InvocationTargetException -> 0x0203 }
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch:{ NoSuchMethodException -> 0x020d, IllegalAccessException -> 0x0208, InvocationTargetException -> 0x0203 }
            r15.invoke(r2, r0)     // Catch:{ NoSuchMethodException -> 0x020d, IllegalAccessException -> 0x0208, InvocationTargetException -> 0x0203 }
            goto L_0x01e9
        L_0x0228:
            java.lang.Class r15 = java.lang.Boolean.TYPE     // Catch:{ NoSuchMethodException -> 0x020d, IllegalAccessException -> 0x0208, InvocationTargetException -> 0x0203 }
            java.lang.Class[] r15 = new java.lang.Class[]{r15}     // Catch:{ NoSuchMethodException -> 0x020d, IllegalAccessException -> 0x0208, InvocationTargetException -> 0x0203 }
            java.lang.reflect.Method r15 = r9.getMethod(r14, r15)     // Catch:{ NoSuchMethodException -> 0x020d, IllegalAccessException -> 0x0208, InvocationTargetException -> 0x0203 }
            boolean r0 = r0.f10f     // Catch:{ NoSuchMethodException -> 0x020d, IllegalAccessException -> 0x0208, InvocationTargetException -> 0x0203 }
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch:{ NoSuchMethodException -> 0x020d, IllegalAccessException -> 0x0208, InvocationTargetException -> 0x0203 }
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch:{ NoSuchMethodException -> 0x020d, IllegalAccessException -> 0x0208, InvocationTargetException -> 0x0203 }
            r15.invoke(r2, r0)     // Catch:{ NoSuchMethodException -> 0x020d, IllegalAccessException -> 0x0208, InvocationTargetException -> 0x0203 }
            goto L_0x01e9
        L_0x0240:
            java.lang.Class<java.lang.CharSequence> r15 = java.lang.CharSequence.class
            java.lang.Class[] r15 = new java.lang.Class[]{r15}     // Catch:{ NoSuchMethodException -> 0x020d, IllegalAccessException -> 0x0208, InvocationTargetException -> 0x0203 }
            java.lang.reflect.Method r15 = r9.getMethod(r14, r15)     // Catch:{ NoSuchMethodException -> 0x020d, IllegalAccessException -> 0x0208, InvocationTargetException -> 0x0203 }
            java.lang.String r0 = r0.f9e     // Catch:{ NoSuchMethodException -> 0x020d, IllegalAccessException -> 0x0208, InvocationTargetException -> 0x0203 }
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch:{ NoSuchMethodException -> 0x020d, IllegalAccessException -> 0x0208, InvocationTargetException -> 0x0203 }
            r15.invoke(r2, r0)     // Catch:{ NoSuchMethodException -> 0x020d, IllegalAccessException -> 0x0208, InvocationTargetException -> 0x0203 }
            goto L_0x01e9
        L_0x0254:
            java.lang.Class<android.graphics.drawable.Drawable> r15 = android.graphics.drawable.Drawable.class
            java.lang.Class[] r15 = new java.lang.Class[]{r15}     // Catch:{ NoSuchMethodException -> 0x020d, IllegalAccessException -> 0x0208, InvocationTargetException -> 0x0203 }
            java.lang.reflect.Method r15 = r9.getMethod(r14, r15)     // Catch:{ NoSuchMethodException -> 0x020d, IllegalAccessException -> 0x0208, InvocationTargetException -> 0x0203 }
            r28 = r11
            android.graphics.drawable.ColorDrawable r11 = new android.graphics.drawable.ColorDrawable     // Catch:{ NoSuchMethodException -> 0x0277, IllegalAccessException -> 0x0275, InvocationTargetException -> 0x0273 }
            r11.<init>()     // Catch:{ NoSuchMethodException -> 0x0277, IllegalAccessException -> 0x0275, InvocationTargetException -> 0x0273 }
            int r0 = r0.f11g     // Catch:{ NoSuchMethodException -> 0x0277, IllegalAccessException -> 0x0275, InvocationTargetException -> 0x0273 }
            r11.setColor(r0)     // Catch:{ NoSuchMethodException -> 0x0277, IllegalAccessException -> 0x0275, InvocationTargetException -> 0x0273 }
            java.lang.Object[] r0 = new java.lang.Object[]{r11}     // Catch:{ NoSuchMethodException -> 0x0277, IllegalAccessException -> 0x0275, InvocationTargetException -> 0x0273 }
            r15.invoke(r2, r0)     // Catch:{ NoSuchMethodException -> 0x0277, IllegalAccessException -> 0x0275, InvocationTargetException -> 0x0273 }
            goto L_0x032b
        L_0x0273:
            r0 = move-exception
            goto L_0x02c4
        L_0x0275:
            r0 = move-exception
            goto L_0x02da
        L_0x0277:
            r0 = move-exception
            goto L_0x02f0
        L_0x027a:
            r28 = r11
            java.lang.Class[] r11 = new java.lang.Class[]{r27}     // Catch:{ NoSuchMethodException -> 0x0277, IllegalAccessException -> 0x0275, InvocationTargetException -> 0x0273 }
            java.lang.reflect.Method r11 = r9.getMethod(r14, r11)     // Catch:{ NoSuchMethodException -> 0x0277, IllegalAccessException -> 0x0275, InvocationTargetException -> 0x0273 }
            int r0 = r0.f11g     // Catch:{ NoSuchMethodException -> 0x0277, IllegalAccessException -> 0x0275, InvocationTargetException -> 0x0273 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ NoSuchMethodException -> 0x0277, IllegalAccessException -> 0x0275, InvocationTargetException -> 0x0273 }
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch:{ NoSuchMethodException -> 0x0277, IllegalAccessException -> 0x0275, InvocationTargetException -> 0x0273 }
            r11.invoke(r2, r0)     // Catch:{ NoSuchMethodException -> 0x0277, IllegalAccessException -> 0x0275, InvocationTargetException -> 0x0273 }
            goto L_0x032b
        L_0x0293:
            r28 = r11
            java.lang.Class[] r11 = new java.lang.Class[]{r26}     // Catch:{ NoSuchMethodException -> 0x0277, IllegalAccessException -> 0x0275, InvocationTargetException -> 0x0273 }
            java.lang.reflect.Method r11 = r9.getMethod(r14, r11)     // Catch:{ NoSuchMethodException -> 0x0277, IllegalAccessException -> 0x0275, InvocationTargetException -> 0x0273 }
            float r0 = r0.f8d     // Catch:{ NoSuchMethodException -> 0x0277, IllegalAccessException -> 0x0275, InvocationTargetException -> 0x0273 }
            java.lang.Float r0 = java.lang.Float.valueOf(r0)     // Catch:{ NoSuchMethodException -> 0x0277, IllegalAccessException -> 0x0275, InvocationTargetException -> 0x0273 }
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch:{ NoSuchMethodException -> 0x0277, IllegalAccessException -> 0x0275, InvocationTargetException -> 0x0273 }
            r11.invoke(r2, r0)     // Catch:{ NoSuchMethodException -> 0x0277, IllegalAccessException -> 0x0275, InvocationTargetException -> 0x0273 }
            goto L_0x032b
        L_0x02ac:
            r28 = r11
            java.lang.Class[] r11 = new java.lang.Class[]{r27}     // Catch:{ NoSuchMethodException -> 0x0277, IllegalAccessException -> 0x0275, InvocationTargetException -> 0x0273 }
            java.lang.reflect.Method r11 = r9.getMethod(r14, r11)     // Catch:{ NoSuchMethodException -> 0x0277, IllegalAccessException -> 0x0275, InvocationTargetException -> 0x0273 }
            int r0 = r0.f7c     // Catch:{ NoSuchMethodException -> 0x0277, IllegalAccessException -> 0x0275, InvocationTargetException -> 0x0273 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ NoSuchMethodException -> 0x0277, IllegalAccessException -> 0x0275, InvocationTargetException -> 0x0273 }
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch:{ NoSuchMethodException -> 0x0277, IllegalAccessException -> 0x0275, InvocationTargetException -> 0x0273 }
            r11.invoke(r2, r0)     // Catch:{ NoSuchMethodException -> 0x0277, IllegalAccessException -> 0x0275, InvocationTargetException -> 0x0273 }
            goto L_0x032b
        L_0x02c4:
            java.lang.StringBuilder r10 = androidx.fragment.app.C0564w.n(r3, r10, r13)
            java.lang.String r11 = r9.getName()
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            android.util.Log.e(r5, r10)
            r0.printStackTrace()
            goto L_0x032b
        L_0x02da:
            java.lang.StringBuilder r10 = androidx.fragment.app.C0564w.n(r3, r10, r13)
            java.lang.String r11 = r9.getName()
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            android.util.Log.e(r5, r10)
            r0.printStackTrace()
            goto L_0x032b
        L_0x02f0:
            java.lang.String r0 = r0.getMessage()
            android.util.Log.e(r5, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r3)
            r0.append(r10)
            r0.append(r13)
            java.lang.String r10 = r9.getName()
            r0.append(r10)
            java.lang.String r0 = r0.toString()
            android.util.Log.e(r5, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r10 = r9.getName()
            r0.append(r10)
            java.lang.String r10 = " must have a method "
            r0.append(r10)
            r0.append(r14)
            java.lang.String r0 = r0.toString()
            android.util.Log.e(r5, r0)
        L_0x032b:
            r10 = r23
            r14 = r24
            r15 = r25
            r11 = r28
            goto L_0x01b6
        L_0x0335:
            r23 = r10
            r28 = r11
            r25 = r15
            r2.setLayoutParams(r8)
            A.o r0 = r7.f113b
            int r3 = r0.f190b
            if (r3 != 0) goto L_0x0349
            int r3 = r0.f189a
            r2.setVisibility(r3)
        L_0x0349:
            float r0 = r0.f191c
            r2.setAlpha(r0)
            A.p r0 = r7.f116e
            float r3 = r0.f194a
            r2.setRotation(r3)
            float r3 = r0.f195b
            r2.setRotationX(r3)
            float r3 = r0.f196c
            r2.setRotationY(r3)
            float r3 = r0.f197d
            r2.setScaleX(r3)
            float r3 = r0.f198e
            r2.setScaleY(r3)
            int r3 = r0.f201h
            r5 = -1
            if (r3 == r5) goto L_0x03bd
            android.view.ViewParent r3 = r2.getParent()
            android.view.View r3 = (android.view.View) r3
            int r5 = r0.f201h
            android.view.View r3 = r3.findViewById(r5)
            if (r3 == 0) goto L_0x03d7
            int r5 = r3.getTop()
            int r7 = r3.getBottom()
            int r7 = r7 + r5
            float r5 = (float) r7
            r7 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 / r7
            int r8 = r3.getLeft()
            int r3 = r3.getRight()
            int r3 = r3 + r8
            float r3 = (float) r3
            float r3 = r3 / r7
            int r7 = r2.getRight()
            int r8 = r2.getLeft()
            int r7 = r7 - r8
            if (r7 <= 0) goto L_0x03d7
            int r7 = r2.getBottom()
            int r8 = r2.getTop()
            int r7 = r7 - r8
            if (r7 <= 0) goto L_0x03d7
            int r7 = r2.getLeft()
            float r7 = (float) r7
            float r3 = r3 - r7
            int r7 = r2.getTop()
            float r7 = (float) r7
            float r5 = r5 - r7
            r2.setPivotX(r3)
            r2.setPivotY(r5)
            goto L_0x03d7
        L_0x03bd:
            float r3 = r0.f199f
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L_0x03ca
            float r3 = r0.f199f
            r2.setPivotX(r3)
        L_0x03ca:
            float r3 = r0.f200g
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L_0x03d7
            float r3 = r0.f200g
            r2.setPivotY(r3)
        L_0x03d7:
            float r3 = r0.f202i
            r2.setTranslationX(r3)
            float r3 = r0.j
            r2.setTranslationY(r3)
            float r3 = r0.f203k
            r2.setTranslationZ(r3)
            boolean r3 = r0.f204l
            if (r3 == 0) goto L_0x040d
            float r0 = r0.f205m
            r2.setElevation(r0)
            goto L_0x040d
        L_0x03f0:
            r19 = r3
            r20 = r5
            r21 = r9
            r23 = r10
            r28 = r11
            r25 = r15
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "WARNING NO CONSTRAINTS for view "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            android.util.Log.v(r14, r0)
        L_0x040d:
            int r15 = r25 + 1
            r3 = r19
            r5 = r20
            r9 = r21
            r10 = r23
            r11 = r28
            r8 = 1
            r13 = -1
            goto L_0x00e5
        L_0x041d:
            r20 = r5
            r21 = r9
            r23 = r10
            r28 = r11
            java.util.Iterator r0 = r20.iterator()
        L_0x0429:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x04d2
            java.lang.Object r2 = r0.next()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Object r3 = r6.get(r2)
            A.l r3 = (A.l) r3
            if (r3 != 0) goto L_0x043e
            goto L_0x0429
        L_0x043e:
            A.m r5 = r3.f115d
            int r7 = r5.f157h0
            r8 = 1
            if (r7 != r8) goto L_0x04b2
            A.a r7 = new A.a
            android.content.Context r8 = r1.getContext()
            r7.<init>(r8)
            r9 = 32
            int[] r9 = new int[r9]
            r7.f12r = r9
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            r7.f18x = r9
            r7.f14t = r8
            x.a r8 = new x.a
            r8.<init>()
            r9 = 4
            x.d[] r10 = new x.C2848d[r9]
            r8.f22380p0 = r10
            r9 = 0
            r8.f22381q0 = r9
            r8.f22382r0 = r9
            r10 = 1
            r8.f22383s0 = r10
            r8.f22384t0 = r9
            r8.f22385u0 = r9
            r7.f2A = r8
            r7.f15u = r8
            r7.e()
            r8 = 8
            r7.setVisibility(r8)
            int r8 = r2.intValue()
            r7.setId(r8)
            int[] r8 = r5.f159i0
            if (r8 == 0) goto L_0x048e
            r7.setReferencedIds(r8)
            goto L_0x049b
        L_0x048e:
            java.lang.String r8 = r5.f160j0
            if (r8 == 0) goto L_0x049b
            int[] r8 = A.q.b(r7, r8)
            r5.f159i0 = r8
            r7.setReferencedIds(r8)
        L_0x049b:
            int r8 = r5.f153f0
            r7.setType(r8)
            int r8 = r5.f155g0
            r7.setMargin(r8)
            A.f r8 = g()
            r7.e()
            r3.a(r8)
            r1.addView(r7, r8)
        L_0x04b2:
            boolean r5 = r5.f142a
            if (r5 == 0) goto L_0x0429
            A.s r5 = new A.s
            android.content.Context r7 = r1.getContext()
            r5.<init>(r7)
            int r2 = r2.intValue()
            r5.setId(r2)
            A.f r2 = g()
            r3.a(r2)
            r1.addView(r5, r2)
            goto L_0x0429
        L_0x04d2:
            r0 = 0
        L_0x04d3:
            if (r0 >= r4) goto L_0x04eb
            android.view.View r2 = r1.getChildAt(r0)
            boolean r3 = r2 instanceof A.c
            if (r3 == 0) goto L_0x04e2
            A.c r2 = (A.c) r2
            r2.getClass()
        L_0x04e2:
            int r0 = r0 + 1
            goto L_0x04d3
        L_0x04e5:
            r21 = r9
            r23 = r10
            r28 = r11
        L_0x04eb:
            java.util.ArrayList r0 = r12.f22483p0
            r0.clear()
            java.util.ArrayList r0 = r1.f7557s
            int r2 = r0.size()
            r7 = 2
            if (r2 <= 0) goto L_0x0593
            r3 = 0
        L_0x04fa:
            if (r3 >= r2) goto L_0x0593
            java.lang.Object r4 = r0.get(r3)
            A.c r4 = (A.c) r4
            boolean r5 = r4.isInEditMode()
            if (r5 == 0) goto L_0x050d
            java.lang.String r5 = r4.f16v
            r4.setIds(r5)
        L_0x050d:
            x.a r5 = r4.f15u
            if (r5 != 0) goto L_0x0514
            r6 = 0
            goto L_0x058f
        L_0x0514:
            r9 = 0
            r5.f22381q0 = r9
            x.d[] r5 = r5.f22380p0
            r6 = 0
            java.util.Arrays.fill(r5, r6)
            r5 = 0
        L_0x051e:
            int r8 = r4.f13s
            if (r5 >= r8) goto L_0x058a
            int[] r8 = r4.f12r
            r8 = r8[r5]
            android.util.SparseArray r9 = r1.f7556r
            java.lang.Object r9 = r9.get(r8)
            android.view.View r9 = (android.view.View) r9
            if (r9 != 0) goto L_0x0556
            java.util.HashMap r10 = r4.f18x
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Object r8 = r10.get(r8)
            java.lang.String r8 = (java.lang.String) r8
            int r11 = r4.d(r1, r8)
            if (r11 == 0) goto L_0x0556
            int[] r9 = r4.f12r
            r9[r5] = r11
            java.lang.Integer r9 = java.lang.Integer.valueOf(r11)
            r10.put(r9, r8)
            android.util.SparseArray r8 = r1.f7556r
            java.lang.Object r8 = r8.get(r11)
            r9 = r8
            android.view.View r9 = (android.view.View) r9
        L_0x0556:
            if (r9 == 0) goto L_0x0587
            x.a r8 = r4.f15u
            x.d r9 = r1.h(r9)
            r8.getClass()
            if (r9 == r8) goto L_0x0587
            if (r9 != 0) goto L_0x0566
            goto L_0x0587
        L_0x0566:
            int r10 = r8.f22381q0
            r18 = 1
            int r10 = r10 + 1
            x.d[] r11 = r8.f22380p0
            int r13 = r11.length
            if (r10 <= r13) goto L_0x057b
            int r10 = r11.length
            int r10 = r10 * r7
            java.lang.Object[] r10 = java.util.Arrays.copyOf(r11, r10)
            x.d[] r10 = (x.C2848d[]) r10
            r8.f22380p0 = r10
        L_0x057b:
            x.d[] r10 = r8.f22380p0
            int r11 = r8.f22381q0
            r10[r11] = r9
            r18 = 1
            int r11 = r11 + 1
            r8.f22381q0 = r11
        L_0x0587:
            int r5 = r5 + 1
            goto L_0x051e
        L_0x058a:
            x.a r4 = r4.f15u
            r4.getClass()
        L_0x058f:
            int r3 = r3 + 1
            goto L_0x04fa
        L_0x0593:
            r8 = r28
            r0 = 0
        L_0x0596:
            if (r0 >= r8) goto L_0x059e
            r1.getChildAt(r0)
            int r0 = r0 + 1
            goto L_0x0596
        L_0x059e:
            android.util.SparseArray r4 = r1.E
            r4.clear()
            r9 = 0
            r4.put(r9, r12)
            int r0 = r1.getId()
            r4.put(r0, r12)
            r0 = 0
        L_0x05af:
            if (r0 >= r8) goto L_0x05c3
            android.view.View r2 = r1.getChildAt(r0)
            x.d r3 = r1.h(r2)
            int r2 = r2.getId()
            r4.put(r2, r3)
            int r0 = r0 + 1
            goto L_0x05af
        L_0x05c3:
            r9 = 0
        L_0x05c4:
            if (r9 >= r8) goto L_0x098f
            android.view.View r0 = r1.getChildAt(r9)
            x.d r2 = r1.h(r0)
            if (r2 != 0) goto L_0x05d9
        L_0x05d0:
            r0 = r7
            r1 = 4
            r13 = -1
        L_0x05d3:
            r17 = 0
            r18 = 1
            goto L_0x0986
        L_0x05d9:
            android.view.ViewGroup$LayoutParams r3 = r0.getLayoutParams()
            A.f r3 = (A.f) r3
            java.util.ArrayList r5 = r12.f22483p0
            r5.add(r2)
            x.d r5 = r2.f22427S
            if (r5 == 0) goto L_0x05f2
            x.e r5 = (x.C2849e) r5
            java.util.ArrayList r5 = r5.f22483p0
            r5.remove(r2)
            r2.A()
        L_0x05f2:
            r2.f22427S = r12
            r3.a()
            int r5 = r0.getVisibility()
            r2.f22445f0 = r5
            r2.f22443e0 = r0
            boolean r5 = r0 instanceof A.c
            if (r5 == 0) goto L_0x0634
            A.c r0 = (A.c) r0
            boolean r5 = r12.f22488u0
            A.a r0 = (A.a) r0
            int r6 = r0.f3y
            r0.f4z = r6
            r10 = 6
            r11 = 5
            if (r5 == 0) goto L_0x061e
            if (r6 != r11) goto L_0x0617
            r5 = 1
            r0.f4z = r5
            goto L_0x0629
        L_0x0617:
            r5 = 1
            if (r6 != r10) goto L_0x0629
            r13 = 0
            r0.f4z = r13
            goto L_0x0629
        L_0x061e:
            r5 = 1
            r13 = 0
            if (r6 != r11) goto L_0x0625
            r0.f4z = r13
            goto L_0x0629
        L_0x0625:
            if (r6 != r10) goto L_0x0629
            r0.f4z = r5
        L_0x0629:
            boolean r5 = r2 instanceof x.C2845a
            if (r5 == 0) goto L_0x0634
            r5 = r2
            x.a r5 = (x.C2845a) r5
            int r0 = r0.f4z
            r5.f22382r0 = r0
        L_0x0634:
            boolean r0 = r3.f50d0
            if (r0 == 0) goto L_0x066c
            x.f r2 = (x.C2850f) r2
            int r0 = r3.f66m0
            int r5 = r3.n0
            float r3 = r3.f69o0
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r10 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r10 == 0) goto L_0x0650
            if (r10 <= 0) goto L_0x05d0
            r2.f22494p0 = r3
            r3 = -1
            r2.f22495q0 = r3
            r2.f22496r0 = r3
            goto L_0x065b
        L_0x0650:
            r3 = -1
            if (r0 == r3) goto L_0x0660
            if (r0 <= r3) goto L_0x065b
            r2.f22494p0 = r6
            r2.f22495q0 = r0
            r2.f22496r0 = r3
        L_0x065b:
            r13 = r3
            r0 = r7
            r1 = 4
            goto L_0x05d3
        L_0x0660:
            if (r5 == r3) goto L_0x065b
            if (r5 <= r3) goto L_0x065b
            r2.f22494p0 = r6
            r2.f22495q0 = r3
            r2.f22496r0 = r5
            goto L_0x05d0
        L_0x066c:
            int r0 = r3.f54f0
            int r5 = r3.f56g0
            int r6 = r3.f58h0
            int r10 = r3.f60i0
            int r11 = r3.f61j0
            int r13 = r3.k0
            float r14 = r3.f64l0
            int r15 = r3.f70p
            r16 = 4
            r19 = 2
            r20 = 5
            r22 = 3
            r7 = -1
            r30 = 0
            if (r15 == r7) goto L_0x06b0
            java.lang.Object r0 = r4.get(r15)
            r29 = r0
            x.d r29 = (x.C2848d) r29
            if (r29 == 0) goto L_0x06a6
            float r0 = r3.f73r
            int r5 = r3.f72q
            r25 = 7
            r28 = 0
            r26 = r25
            r24 = r2
            r27 = r5
            r24.t(r25, r26, r27, r28, r29)
            r2.f22414D = r0
        L_0x06a6:
            r10 = r16
            r0 = r19
            r6 = r20
            r11 = r22
            goto L_0x07ec
        L_0x06b0:
            if (r0 == r7) goto L_0x06d5
            java.lang.Object r0 = r4.get(r0)
            r29 = r0
            x.d r29 = (x.C2848d) r29
            if (r29 == 0) goto L_0x06cc
            int r0 = r3.leftMargin
            r26 = r19
            r27 = r0
            r24 = r2
            r28 = r11
            r25 = r19
            r24.t(r25, r26, r27, r28, r29)
            goto L_0x06d0
        L_0x06cc:
            r24 = r2
            r25 = r19
        L_0x06d0:
            r26 = r25
            r25 = r16
            goto L_0x06f6
        L_0x06d5:
            r24 = r2
            r28 = r11
            r25 = r19
            if (r5 == r7) goto L_0x06d0
            java.lang.Object r0 = r4.get(r5)
            r29 = r0
            x.d r29 = (x.C2848d) r29
            if (r29 == 0) goto L_0x06d0
            int r0 = r3.leftMargin
            r27 = r0
            r26 = r16
            r24.t(r25, r26, r27, r28, r29)
            r31 = r26
            r26 = r25
            r25 = r31
        L_0x06f6:
            if (r6 == r7) goto L_0x0710
            java.lang.Object r0 = r4.get(r6)
            r29 = r0
            x.d r29 = (x.C2848d) r29
            if (r29 == 0) goto L_0x070b
            int r0 = r3.rightMargin
            r27 = r0
            r28 = r13
            r24.t(r25, r26, r27, r28, r29)
        L_0x070b:
            r0 = r26
        L_0x070d:
            r10 = r25
            goto L_0x072a
        L_0x0710:
            r28 = r13
            r0 = r26
            if (r10 == r7) goto L_0x070d
            java.lang.Object r2 = r4.get(r10)
            r29 = r2
            x.d r29 = (x.C2848d) r29
            if (r29 == 0) goto L_0x070d
            int r2 = r3.rightMargin
            r26 = r25
            r27 = r2
            r24.t(r25, r26, r27, r28, r29)
            goto L_0x070d
        L_0x072a:
            int r2 = r3.f59i
            if (r2 == r7) goto L_0x0750
            java.lang.Object r2 = r4.get(r2)
            r29 = r2
            x.d r29 = (x.C2848d) r29
            if (r29 == 0) goto L_0x0748
            int r2 = r3.topMargin
            int r5 = r3.f79x
            r26 = r22
            r27 = r2
            r28 = r5
            r25 = r22
            r24.t(r25, r26, r27, r28, r29)
            goto L_0x074a
        L_0x0748:
            r25 = r22
        L_0x074a:
            r6 = r25
            r7 = -1
        L_0x074d:
            r25 = r20
            goto L_0x0776
        L_0x0750:
            r25 = r22
            int r2 = r3.j
            r7 = -1
            if (r2 == r7) goto L_0x0773
            java.lang.Object r2 = r4.get(r2)
            r29 = r2
            x.d r29 = (x.C2848d) r29
            if (r29 == 0) goto L_0x0773
            int r2 = r3.topMargin
            int r5 = r3.f79x
            r27 = r2
            r28 = r5
            r26 = r20
            r24.t(r25, r26, r27, r28, r29)
            r6 = r25
            r25 = r26
            goto L_0x0776
        L_0x0773:
            r6 = r25
            goto L_0x074d
        L_0x0776:
            int r2 = r3.f62k
            if (r2 == r7) goto L_0x0796
            java.lang.Object r2 = r4.get(r2)
            r29 = r2
            x.d r29 = (x.C2848d) r29
            if (r29 == 0) goto L_0x0794
            int r2 = r3.bottomMargin
            int r5 = r3.f81z
            r27 = r2
            r28 = r5
            r26 = r6
            r24.t(r25, r26, r27, r28, r29)
            r11 = r26
            goto L_0x07b2
        L_0x0794:
            r11 = r6
            goto L_0x07b2
        L_0x0796:
            r11 = r6
            int r2 = r3.f63l
            if (r2 == r7) goto L_0x07b2
            java.lang.Object r2 = r4.get(r2)
            r29 = r2
            x.d r29 = (x.C2848d) r29
            if (r29 == 0) goto L_0x07b2
            int r2 = r3.bottomMargin
            int r5 = r3.f81z
            r26 = r25
            r27 = r2
            r28 = r5
            r24.t(r25, r26, r27, r28, r29)
        L_0x07b2:
            int r5 = r3.f65m
            r7 = -1
            if (r5 == r7) goto L_0x07c0
            r6 = 6
            r2 = r24
            r1.j(r2, r3, r4, r5, r6)
        L_0x07bd:
            r6 = r25
            goto L_0x07de
        L_0x07c0:
            int r5 = r3.f67n
            if (r5 == r7) goto L_0x07cd
            r1 = r32
            r6 = r11
            r2 = r24
            r1.j(r2, r3, r4, r5, r6)
            goto L_0x07bd
        L_0x07cd:
            int r5 = r3.f68o
            if (r5 == r7) goto L_0x07db
            r1 = r32
            r2 = r24
            r6 = r25
            r1.j(r2, r3, r4, r5, r6)
            goto L_0x07de
        L_0x07db:
            r2 = r24
            goto L_0x07bd
        L_0x07de:
            int r1 = (r14 > r30 ? 1 : (r14 == r30 ? 0 : -1))
            if (r1 < 0) goto L_0x07e4
            r2.f22439c0 = r14
        L_0x07e4:
            float r1 = r3.f24F
            int r5 = (r1 > r30 ? 1 : (r1 == r30 ? 0 : -1))
            if (r5 < 0) goto L_0x07ec
            r2.f22441d0 = r1
        L_0x07ec:
            if (r23 == 0) goto L_0x07fd
            int r1 = r3.f37T
            r7 = -1
            if (r1 != r7) goto L_0x07f7
            int r5 = r3.U
            if (r5 == r7) goto L_0x07fd
        L_0x07f7:
            int r5 = r3.U
            r2.f22431X = r1
            r2.f22432Y = r5
        L_0x07fd:
            boolean r1 = r3.f44a0
            r5 = 3
            r7 = -2
            if (r1 != 0) goto L_0x082d
            int r1 = r3.width
            r13 = -1
            if (r1 != r13) goto L_0x0825
            boolean r1 = r3.f39W
            if (r1 == 0) goto L_0x0810
            r2.I(r5)
            goto L_0x0814
        L_0x0810:
            r1 = 4
            r2.I(r1)
        L_0x0814:
            x.c r0 = r2.g(r0)
            int r1 = r3.leftMargin
            r0.f22408g = r1
            x.c r0 = r2.g(r10)
            int r1 = r3.rightMargin
            r0.f22408g = r1
            goto L_0x083e
        L_0x0825:
            r2.I(r5)
            r13 = 0
            r2.K(r13)
            goto L_0x083e
        L_0x082d:
            r10 = 1
            r2.I(r10)
            int r0 = r3.width
            r2.K(r0)
            int r0 = r3.width
            if (r0 != r7) goto L_0x083e
            r0 = 2
            r2.I(r0)
        L_0x083e:
            boolean r0 = r3.f46b0
            if (r0 != 0) goto L_0x086e
            int r0 = r3.height
            r13 = -1
            if (r0 != r13) goto L_0x0865
            boolean r0 = r3.f40X
            if (r0 == 0) goto L_0x0850
            r2.J(r5)
            r1 = 4
            goto L_0x0854
        L_0x0850:
            r1 = 4
            r2.J(r1)
        L_0x0854:
            x.c r0 = r2.g(r11)
            int r7 = r3.topMargin
            r0.f22408g = r7
            x.c r0 = r2.g(r6)
            int r6 = r3.bottomMargin
            r0.f22408g = r6
            goto L_0x0881
        L_0x0865:
            r1 = 4
            r2.J(r5)
            r6 = 0
            r2.H(r6)
            goto L_0x0881
        L_0x086e:
            r1 = 4
            r10 = 1
            r13 = -1
            r2.J(r10)
            int r0 = r3.height
            r2.H(r0)
            int r0 = r3.height
            if (r0 != r7) goto L_0x0881
            r0 = 2
            r2.J(r0)
        L_0x0881:
            java.lang.String r0 = r3.f25G
            if (r0 == 0) goto L_0x088b
            int r6 = r0.length()
            if (r6 != 0) goto L_0x088f
        L_0x088b:
            r0 = r30
            goto L_0x0919
        L_0x088f:
            int r6 = r0.length()
            r7 = 44
            int r7 = r0.indexOf(r7)
            if (r7 <= 0) goto L_0x08bc
            int r10 = r6 + -1
            if (r7 >= r10) goto L_0x08bc
            r10 = 0
            java.lang.String r11 = r0.substring(r10, r7)
            java.lang.String r10 = "W"
            boolean r10 = r11.equalsIgnoreCase(r10)
            if (r10 == 0) goto L_0x08ae
            r10 = 0
            goto L_0x08b9
        L_0x08ae:
            java.lang.String r10 = "H"
            boolean r10 = r11.equalsIgnoreCase(r10)
            if (r10 == 0) goto L_0x08b8
            r10 = 1
            goto L_0x08b9
        L_0x08b8:
            r10 = r13
        L_0x08b9:
            int r7 = r7 + 1
            goto L_0x08be
        L_0x08bc:
            r10 = r13
            r7 = 0
        L_0x08be:
            r11 = 58
            int r11 = r0.indexOf(r11)
            if (r11 < 0) goto L_0x08ff
            int r6 = r6 + -1
            if (r11 >= r6) goto L_0x08ff
            java.lang.String r6 = r0.substring(r7, r11)
            int r11 = r11 + 1
            java.lang.String r0 = r0.substring(r11)
            int r7 = r6.length()
            if (r7 <= 0) goto L_0x090e
            int r7 = r0.length()
            if (r7 <= 0) goto L_0x090e
            float r6 = java.lang.Float.parseFloat(r6)     // Catch:{ NumberFormatException -> 0x090e }
            float r0 = java.lang.Float.parseFloat(r0)     // Catch:{ NumberFormatException -> 0x090e }
            int r7 = (r6 > r30 ? 1 : (r6 == r30 ? 0 : -1))
            if (r7 <= 0) goto L_0x090e
            int r7 = (r0 > r30 ? 1 : (r0 == r30 ? 0 : -1))
            if (r7 <= 0) goto L_0x090e
            r7 = 1
            if (r10 != r7) goto L_0x08f9
            float r0 = r0 / r6
            float r0 = java.lang.Math.abs(r0)     // Catch:{ NumberFormatException -> 0x090e }
            goto L_0x0910
        L_0x08f9:
            float r6 = r6 / r0
            float r0 = java.lang.Math.abs(r6)     // Catch:{ NumberFormatException -> 0x090e }
            goto L_0x0910
        L_0x08ff:
            java.lang.String r0 = r0.substring(r7)
            int r6 = r0.length()
            if (r6 <= 0) goto L_0x090e
            float r0 = java.lang.Float.parseFloat(r0)     // Catch:{ NumberFormatException -> 0x090e }
            goto L_0x0910
        L_0x090e:
            r0 = r30
        L_0x0910:
            int r6 = (r0 > r30 ? 1 : (r0 == r30 ? 0 : -1))
            if (r6 <= 0) goto L_0x091b
            r2.f22429V = r0
            r2.f22430W = r10
            goto L_0x091b
        L_0x0919:
            r2.f22429V = r0
        L_0x091b:
            float r0 = r3.f26H
            float[] r6 = r2.f22452j0
            r17 = 0
            r6[r17] = r0
            float r0 = r3.I
            r18 = 1
            r6[r18] = r0
            int r0 = r3.f27J
            r2.f22449h0 = r0
            int r0 = r3.f28K
            r2.f22451i0 = r0
            int r0 = r3.f42Z
            if (r0 < 0) goto L_0x0939
            if (r0 > r5) goto L_0x0939
            r2.f22462q = r0
        L_0x0939:
            int r0 = r3.f29L
            int r5 = r3.f31N
            int r6 = r3.f33P
            float r7 = r3.f35R
            r2.f22463r = r0
            r2.f22466u = r5
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r6 != r5) goto L_0x094c
            r6 = r17
        L_0x094c:
            r2.f22467v = r6
            r2.f22468w = r7
            r30 = 0
            int r6 = (r7 > r30 ? 1 : (r7 == r30 ? 0 : -1))
            r10 = 1065353216(0x3f800000, float:1.0)
            if (r6 <= 0) goto L_0x0961
            int r6 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r6 >= 0) goto L_0x0961
            if (r0 != 0) goto L_0x0961
            r0 = 2
            r2.f22463r = r0
        L_0x0961:
            int r0 = r3.f30M
            int r6 = r3.f32O
            int r7 = r3.f34Q
            float r3 = r3.f36S
            r2.f22464s = r0
            r2.f22469x = r6
            if (r7 != r5) goto L_0x0971
            r7 = r17
        L_0x0971:
            r2.f22470y = r7
            r2.f22471z = r3
            r30 = 0
            int r5 = (r3 > r30 ? 1 : (r3 == r30 ? 0 : -1))
            if (r5 <= 0) goto L_0x0985
            int r3 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r3 >= 0) goto L_0x0985
            if (r0 != 0) goto L_0x0985
            r0 = 2
            r2.f22464s = r0
            goto L_0x0986
        L_0x0985:
            r0 = 2
        L_0x0986:
            int r9 = r9 + 1
            r1 = r32
            r7 = r0
            goto L_0x05c4
        L_0x098d:
            r21 = r9
        L_0x098f:
            return r21
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.k():boolean");
    }

    public final void onLayout(boolean z3, int i6, int i7, int i8, int i9) {
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            f fVar = (f) childAt.getLayoutParams();
            C2848d dVar = fVar.f71p0;
            if (childAt.getVisibility() != 8 || fVar.f50d0 || fVar.f52e0 || isInEditMode) {
                int p6 = dVar.p();
                int q6 = dVar.q();
                childAt.layout(p6, q6, dVar.o() + p6, dVar.i() + q6);
            }
        }
        ArrayList arrayList = this.f7557s;
        int size = arrayList.size();
        if (size > 0) {
            for (int i11 = 0; i11 < size; i11++) {
                ((c) arrayList.get(i11)).getClass();
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:114:0x0242 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x024d  */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x036d  */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x036f  */
    /* JADX WARNING: Removed duplicated region for block: B:180:0x03b2  */
    /* JADX WARNING: Removed duplicated region for block: B:188:0x03cf  */
    /* JADX WARNING: Removed duplicated region for block: B:229:0x04a3  */
    /* JADX WARNING: Removed duplicated region for block: B:235:0x04b0  */
    /* JADX WARNING: Removed duplicated region for block: B:298:0x0582  */
    /* JADX WARNING: Removed duplicated region for block: B:300:0x0587  */
    /* JADX WARNING: Removed duplicated region for block: B:363:0x06f6  */
    /* JADX WARNING: Removed duplicated region for block: B:365:0x06f9  */
    /* JADX WARNING: Removed duplicated region for block: B:385:0x03fe A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0117  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0142  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0197  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x019a  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x01a2  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x01a5  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x01d1  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x01d3  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x01d8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onMeasure(int r30, int r31) {
        /*
            r29 = this;
            r0 = r29
            r1 = r30
            r2 = r31
            int r3 = r0.f7554G
            if (r3 != r1) goto L_0x000c
            int r3 = r0.f7555H
        L_0x000c:
            boolean r3 = r0.f7563y
            r4 = 0
            r5 = 1
            if (r3 != 0) goto L_0x0029
            int r3 = r0.getChildCount()
            r6 = r4
        L_0x0017:
            if (r6 >= r3) goto L_0x0029
            android.view.View r7 = r0.getChildAt(r6)
            boolean r7 = r7.isLayoutRequested()
            if (r7 == 0) goto L_0x0026
            r0.f7563y = r5
            goto L_0x0029
        L_0x0026:
            int r6 = r6 + 1
            goto L_0x0017
        L_0x0029:
            r0.f7554G = r1
            r0.f7555H = r2
            android.content.Context r3 = r0.getContext()
            android.content.pm.ApplicationInfo r3 = r3.getApplicationInfo()
            int r3 = r3.flags
            r6 = 4194304(0x400000, float:5.877472E-39)
            r3 = r3 & r6
            if (r3 == 0) goto L_0x0044
            int r3 = r0.getLayoutDirection()
            if (r5 != r3) goto L_0x0044
            r3 = r5
            goto L_0x0045
        L_0x0044:
            r3 = r4
        L_0x0045:
            x.e r7 = r0.f7558t
            r7.f22488u0 = r3
            boolean r3 = r0.f7563y
            if (r3 == 0) goto L_0x005a
            r0.f7563y = r4
            boolean r3 = r0.k()
            if (r3 == 0) goto L_0x005a
            Y0.V r3 = r7.f22484q0
            r3.F(r7)
        L_0x005a:
            int r3 = r0.f7564z
            int r8 = android.view.View.MeasureSpec.getMode(r1)
            int r9 = android.view.View.MeasureSpec.getSize(r1)
            int r10 = android.view.View.MeasureSpec.getMode(r2)
            int r11 = android.view.View.MeasureSpec.getSize(r2)
            int r12 = r0.getPaddingTop()
            int r12 = java.lang.Math.max(r4, r12)
            int r13 = r0.getPaddingBottom()
            int r13 = java.lang.Math.max(r4, r13)
            int r14 = r12 + r13
            int r15 = r0.getPaddingWidth()
            r16 = r6
            A.g r6 = r0.f7553F
            r6.f83b = r12
            r6.f84c = r13
            r6.f85d = r15
            r6.f86e = r14
            r6.f87f = r1
            r6.f88g = r2
            int r13 = r0.getPaddingStart()
            int r13 = java.lang.Math.max(r4, r13)
            int r5 = r0.getPaddingEnd()
            int r5 = java.lang.Math.max(r4, r5)
            if (r13 > 0) goto L_0x00b0
            if (r5 <= 0) goto L_0x00a7
            goto L_0x00b0
        L_0x00a7:
            int r5 = r0.getPaddingLeft()
            int r13 = java.lang.Math.max(r4, r5)
            goto L_0x00c9
        L_0x00b0:
            android.content.Context r18 = r0.getContext()
            android.content.pm.ApplicationInfo r4 = r18.getApplicationInfo()
            int r4 = r4.flags
            r4 = r4 & r16
            if (r4 == 0) goto L_0x00c9
            int r4 = r0.getLayoutDirection()
            r16 = r5
            r5 = 1
            if (r5 != r4) goto L_0x00c9
            r13 = r16
        L_0x00c9:
            int r9 = r9 - r15
            int r11 = r11 - r14
            int r4 = r6.f86e
            int r5 = r6.f85d
            int r6 = r0.getChildCount()
            r15 = 1073741824(0x40000000, float:2.0)
            r14 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r8 == r14) goto L_0x0105
            if (r8 == 0) goto L_0x00ef
            if (r8 == r15) goto L_0x00e3
            r20 = r4
            r4 = r14
            r14 = 1
            r15 = 0
            goto L_0x0115
        L_0x00e3:
            int r15 = r0.f7561w
            int r15 = r15 - r5
            int r15 = java.lang.Math.min(r15, r9)
            r20 = r4
            r4 = r14
            r14 = 1
            goto L_0x0115
        L_0x00ef:
            if (r6 != 0) goto L_0x0100
            int r15 = r0.f7559u
            r14 = 0
            int r19 = java.lang.Math.max(r14, r15)
            r20 = r4
            r15 = r19
        L_0x00fc:
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r14 = 2
            goto L_0x0115
        L_0x0100:
            r14 = 0
            r20 = r4
            r15 = r14
            goto L_0x00fc
        L_0x0105:
            r14 = 0
            if (r6 != 0) goto L_0x0111
            int r15 = r0.f7559u
            int r15 = java.lang.Math.max(r14, r15)
            r20 = r4
            goto L_0x00fc
        L_0x0111:
            r20 = r4
            r15 = r9
            goto L_0x00fc
        L_0x0115:
            if (r10 == r4) goto L_0x0142
            if (r10 == 0) goto L_0x012f
            r4 = 1073741824(0x40000000, float:2.0)
            if (r10 == r4) goto L_0x0122
            r21 = r5
            r4 = 1
            r6 = 0
            goto L_0x0150
        L_0x0122:
            int r4 = r0.f7562x
            int r4 = r4 - r20
            int r4 = java.lang.Math.min(r4, r11)
            r6 = r4
            r21 = r5
            r4 = 1
            goto L_0x0150
        L_0x012f:
            if (r6 != 0) goto L_0x013e
            int r4 = r0.f7560v
            r6 = 0
            int r19 = java.lang.Math.max(r6, r4)
            r21 = r5
            r6 = r19
        L_0x013c:
            r4 = 2
            goto L_0x0150
        L_0x013e:
            r6 = 0
        L_0x013f:
            r21 = r5
            goto L_0x013c
        L_0x0142:
            r4 = 0
            if (r6 != 0) goto L_0x014c
            int r6 = r0.f7560v
            int r6 = java.lang.Math.max(r4, r6)
            goto L_0x013f
        L_0x014c:
            r21 = r5
            r6 = r11
            goto L_0x013c
        L_0x0150:
            int r5 = r7.o()
            u3.u r2 = r7.f22485r0
            if (r15 != r5) goto L_0x015e
            int r5 = r7.i()
            if (r6 == r5) goto L_0x0160
        L_0x015e:
            r5 = 1
            goto L_0x0162
        L_0x0160:
            r5 = 0
            goto L_0x0165
        L_0x0162:
            r2.f21817b = r5
            goto L_0x0160
        L_0x0165:
            r7.f22431X = r5
            r7.f22432Y = r5
            r19 = r5
            int r5 = r0.f7561w
            int r5 = r5 - r21
            r22 = r5
            int[] r5 = r7.f22413C
            r5[r19] = r22
            r22 = r5
            int r5 = r0.f7562x
            int r5 = r5 - r20
            r17 = 1
            r22[r17] = r5
            r5 = r19
            r7.f22435a0 = r5
            r7.f22437b0 = r5
            r7.I(r14)
            r7.K(r15)
            r7.J(r4)
            r7.H(r6)
            int r4 = r0.f7559u
            int r4 = r4 - r21
            if (r4 >= 0) goto L_0x019a
            r7.f22435a0 = r5
            goto L_0x019c
        L_0x019a:
            r7.f22435a0 = r4
        L_0x019c:
            int r4 = r0.f7560v
            int r4 = r4 - r20
            if (r4 >= 0) goto L_0x01a5
            r7.f22437b0 = r5
            goto L_0x01a7
        L_0x01a5:
            r7.f22437b0 = r4
        L_0x01a7:
            r7.f22490w0 = r13
            r7.f22491x0 = r12
            Y0.V r4 = r7.f22484q0
            r4.getClass()
            A.g r5 = r7.f22487t0
            java.util.ArrayList r6 = r7.f22483p0
            int r6 = r6.size()
            int r12 = r7.o()
            int r13 = r7.i()
            r14 = 128(0x80, float:1.794E-43)
            boolean r14 = x.C2851g.c(r3, r14)
            r15 = 64
            if (r14 != 0) goto L_0x01d3
            boolean r3 = x.C2851g.c(r3, r15)
            if (r3 == 0) goto L_0x01d1
            goto L_0x01d3
        L_0x01d1:
            r3 = 0
            goto L_0x01d4
        L_0x01d3:
            r3 = 1
        L_0x01d4:
            r21 = 0
            if (r3 == 0) goto L_0x023a
            r15 = 0
        L_0x01d9:
            if (r15 >= r6) goto L_0x023a
            r24 = r3
            java.util.ArrayList r3 = r7.f22483p0
            java.lang.Object r3 = r3.get(r15)
            x.d r3 = (x.C2848d) r3
            r25 = r6
            int[] r6 = r3.f22460o0
            r26 = r6
            r19 = 0
            r6 = r26[r19]
            r27 = r15
            r15 = 3
            if (r6 != r15) goto L_0x01f9
            r28 = 1
        L_0x01f6:
            r17 = 1
            goto L_0x01fc
        L_0x01f9:
            r28 = 0
            goto L_0x01f6
        L_0x01fc:
            r6 = r26[r17]
            if (r6 != r15) goto L_0x0202
            r6 = 1
            goto L_0x0203
        L_0x0202:
            r6 = 0
        L_0x0203:
            if (r28 == 0) goto L_0x020f
            if (r6 == 0) goto L_0x020f
            float r6 = r3.f22429V
            int r6 = (r6 > r21 ? 1 : (r6 == r21 ? 0 : -1))
            if (r6 <= 0) goto L_0x020f
            r6 = 1
            goto L_0x0210
        L_0x020f:
            r6 = 0
        L_0x0210:
            boolean r15 = r3.v()
            if (r15 == 0) goto L_0x021d
            if (r6 == 0) goto L_0x021d
        L_0x0218:
            r3 = 1073741824(0x40000000, float:2.0)
            r24 = 0
            goto L_0x0240
        L_0x021d:
            boolean r15 = r3.w()
            if (r15 == 0) goto L_0x0226
            if (r6 == 0) goto L_0x0226
            goto L_0x0218
        L_0x0226:
            boolean r6 = r3.v()
            if (r6 != 0) goto L_0x0218
            boolean r3 = r3.w()
            if (r3 == 0) goto L_0x0233
            goto L_0x0218
        L_0x0233:
            int r15 = r27 + 1
            r3 = r24
            r6 = r25
            goto L_0x01d9
        L_0x023a:
            r24 = r3
            r25 = r6
            r3 = 1073741824(0x40000000, float:2.0)
        L_0x0240:
            if (r8 != r3) goto L_0x0244
            if (r10 == r3) goto L_0x0246
        L_0x0244:
            if (r14 == 0) goto L_0x0248
        L_0x0246:
            r3 = 1
            goto L_0x0249
        L_0x0248:
            r3 = 0
        L_0x0249:
            r3 = r24 & r3
            if (r3 == 0) goto L_0x04a3
            r19 = 0
            r15 = r22[r19]
            int r9 = java.lang.Math.min(r15, r9)
            r15 = 1
            r6 = r22[r15]
            int r6 = java.lang.Math.min(r6, r11)
            r11 = 1073741824(0x40000000, float:2.0)
            if (r8 != r11) goto L_0x026f
            int r11 = r7.o()
            if (r11 == r9) goto L_0x026d
            r7.K(r9)
            u3.u r9 = r7.f22485r0
            r9.f21816a = r15
        L_0x026d:
            r11 = 1073741824(0x40000000, float:2.0)
        L_0x026f:
            if (r10 != r11) goto L_0x027e
            int r9 = r7.i()
            if (r9 == r6) goto L_0x027e
            r7.H(r6)
            u3.u r6 = r7.f22485r0
            r6.f21816a = r15
        L_0x027e:
            if (r8 != r11) goto L_0x040a
            if (r10 != r11) goto L_0x040a
            boolean r6 = r2.f21816a
            java.lang.Object r9 = r2.f21818c
            x.e r9 = (x.C2849e) r9
            if (r6 != 0) goto L_0x0291
            boolean r6 = r2.f21817b
            if (r6 == 0) goto L_0x028f
            goto L_0x0291
        L_0x028f:
            r15 = 0
            goto L_0x02c6
        L_0x0291:
            java.util.ArrayList r6 = r9.f22483p0
            java.util.Iterator r6 = r6.iterator()
        L_0x0297:
            boolean r11 = r6.hasNext()
            if (r11 == 0) goto L_0x02b4
            java.lang.Object r11 = r6.next()
            x.d r11 = (x.C2848d) r11
            r11.f()
            r15 = 0
            r11.f22434a = r15
            y.j r15 = r11.f22440d
            r15.n()
            y.l r11 = r11.f22442e
            r11.m()
            goto L_0x0297
        L_0x02b4:
            r9.f()
            r15 = 0
            r9.f22434a = r15
            y.j r6 = r9.f22440d
            r6.n()
            y.l r6 = r9.f22442e
            r6.m()
            r2.f21817b = r15
        L_0x02c6:
            java.lang.Object r6 = r2.f21819d
            x.e r6 = (x.C2849e) r6
            r2.b(r6)
            r9.f22431X = r15
            r9.f22432Y = r15
            int r6 = r9.h(r15)
            r15 = 1
            int r11 = r9.h(r15)
            boolean r15 = r2.f21816a
            if (r15 == 0) goto L_0x02e1
            r2.c()
        L_0x02e1:
            int r15 = r9.p()
            r22 = r3
            int r3 = r9.q()
            y.j r1 = r9.f22440d
            y.e r1 = r1.f23114h
            r1.d(r15)
            y.l r1 = r9.f22442e
            y.e r1 = r1.f23114h
            r1.d(r3)
            r2.j()
            java.lang.Object r1 = r2.f21820e
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r26 = r1
            r1 = 2
            if (r6 == r1) goto L_0x030c
            if (r11 != r1) goto L_0x0308
            goto L_0x030c
        L_0x0308:
            r27 = r3
        L_0x030a:
            r1 = 1
            goto L_0x0361
        L_0x030c:
            if (r14 == 0) goto L_0x0325
            java.util.Iterator r1 = r26.iterator()
        L_0x0312:
            boolean r27 = r1.hasNext()
            if (r27 == 0) goto L_0x0325
            java.lang.Object r27 = r1.next()
            y.n r27 = (y.n) r27
            boolean r27 = r27.k()
            if (r27 != 0) goto L_0x0312
            r14 = 0
        L_0x0325:
            if (r14 == 0) goto L_0x0344
            r1 = 2
            if (r6 != r1) goto L_0x0344
            r1 = 1
            r9.I(r1)
            r27 = r3
            r1 = 0
            int r3 = r2.d(r9, r1)
            r9.K(r3)
            y.j r1 = r9.f22440d
            y.f r1 = r1.f23111e
            int r3 = r9.o()
            r1.d(r3)
            goto L_0x0346
        L_0x0344:
            r27 = r3
        L_0x0346:
            if (r14 == 0) goto L_0x030a
            r1 = 2
            if (r11 != r1) goto L_0x030a
            r1 = 1
            r9.J(r1)
            int r3 = r2.d(r9, r1)
            r9.H(r3)
            y.l r3 = r9.f22442e
            y.f r3 = r3.f23111e
            int r14 = r9.i()
            r3.d(r14)
        L_0x0361:
            int[] r3 = r9.f22460o0
            r19 = 0
            r14 = r3[r19]
            if (r14 == r1) goto L_0x036f
            r1 = 4
            if (r14 != r1) goto L_0x036d
            goto L_0x036f
        L_0x036d:
            r1 = 0
            goto L_0x03a8
        L_0x036f:
            int r1 = r9.o()
            int r1 = r1 + r15
            y.j r14 = r9.f22440d
            y.e r14 = r14.f23115i
            r14.d(r1)
            y.j r14 = r9.f22440d
            y.f r14 = r14.f23111e
            int r1 = r1 - r15
            r14.d(r1)
            r2.j()
            r15 = 1
            r1 = r3[r15]
            if (r1 == r15) goto L_0x038e
            r3 = 4
            if (r1 != r3) goto L_0x03a4
        L_0x038e:
            int r1 = r9.i()
            int r1 = r1 + r27
            y.l r3 = r9.f22442e
            y.e r3 = r3.f23115i
            r3.d(r1)
            y.l r3 = r9.f22442e
            y.f r3 = r3.f23111e
            int r1 = r1 - r27
            r3.d(r1)
        L_0x03a4:
            r2.j()
            r1 = 1
        L_0x03a8:
            java.util.Iterator r2 = r26.iterator()
        L_0x03ac:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x03c5
            java.lang.Object r3 = r2.next()
            y.n r3 = (y.n) r3
            x.d r14 = r3.f23108b
            if (r14 != r9) goto L_0x03c1
            boolean r14 = r3.f23113g
            if (r14 != 0) goto L_0x03c1
            goto L_0x03ac
        L_0x03c1:
            r3.e()
            goto L_0x03ac
        L_0x03c5:
            java.util.Iterator r2 = r26.iterator()
        L_0x03c9:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x03fe
            java.lang.Object r3 = r2.next()
            y.n r3 = (y.n) r3
            if (r1 != 0) goto L_0x03dc
            x.d r14 = r3.f23108b
            if (r14 != r9) goto L_0x03dc
            goto L_0x03c9
        L_0x03dc:
            y.e r14 = r3.f23114h
            boolean r14 = r14.j
            if (r14 != 0) goto L_0x03e4
        L_0x03e2:
            r1 = 0
            goto L_0x03ff
        L_0x03e4:
            y.e r14 = r3.f23115i
            boolean r14 = r14.j
            if (r14 != 0) goto L_0x03ef
            boolean r14 = r3 instanceof y.h
            if (r14 != 0) goto L_0x03ef
            goto L_0x03e2
        L_0x03ef:
            y.f r14 = r3.f23111e
            boolean r14 = r14.j
            if (r14 != 0) goto L_0x03c9
            boolean r14 = r3 instanceof y.c
            if (r14 != 0) goto L_0x03c9
            boolean r3 = r3 instanceof y.h
            if (r3 != 0) goto L_0x03c9
            goto L_0x03e2
        L_0x03fe:
            r1 = 1
        L_0x03ff:
            r9.I(r6)
            r9.J(r11)
            r2 = 2
            r11 = 1073741824(0x40000000, float:2.0)
            goto L_0x0493
        L_0x040a:
            r22 = r3
            boolean r1 = r2.f21816a
            java.lang.Object r3 = r2.f21818c
            x.e r3 = (x.C2849e) r3
            if (r1 == 0) goto L_0x0463
            java.util.ArrayList r1 = r3.f22483p0
            java.util.Iterator r1 = r1.iterator()
        L_0x041a:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L_0x0443
            java.lang.Object r6 = r1.next()
            x.d r6 = (x.C2848d) r6
            r6.f()
            r15 = 0
            r6.f22434a = r15
            y.j r9 = r6.f22440d
            y.f r11 = r9.f23111e
            r11.j = r15
            r9.f23113g = r15
            r9.n()
            y.l r6 = r6.f22442e
            y.f r9 = r6.f23111e
            r9.j = r15
            r6.f23113g = r15
            r6.m()
            goto L_0x041a
        L_0x0443:
            r15 = 0
            r3.f()
            r3.f22434a = r15
            y.j r1 = r3.f22440d
            y.f r6 = r1.f23111e
            r6.j = r15
            r1.f23113g = r15
            r1.n()
            y.l r1 = r3.f22442e
            y.f r6 = r1.f23111e
            r6.j = r15
            r1.f23113g = r15
            r1.m()
            r2.c()
            goto L_0x0464
        L_0x0463:
            r15 = 0
        L_0x0464:
            java.lang.Object r1 = r2.f21819d
            x.e r1 = (x.C2849e) r1
            r2.b(r1)
            r3.f22431X = r15
            r3.f22432Y = r15
            y.j r1 = r3.f22440d
            y.e r1 = r1.f23114h
            r1.d(r15)
            y.l r1 = r3.f22442e
            y.e r1 = r1.f23114h
            r1.d(r15)
            r11 = 1073741824(0x40000000, float:2.0)
            if (r8 != r11) goto L_0x0487
            boolean r1 = r7.P(r15, r14)
            r2 = 1
            goto L_0x0489
        L_0x0487:
            r1 = 1
            r2 = 0
        L_0x0489:
            if (r10 != r11) goto L_0x0493
            r15 = 1
            boolean r3 = r7.P(r15, r14)
            r1 = r1 & r3
            int r2 = r2 + 1
        L_0x0493:
            if (r1 == 0) goto L_0x04a7
            if (r8 != r11) goto L_0x0499
            r3 = 1
            goto L_0x049a
        L_0x0499:
            r3 = 0
        L_0x049a:
            if (r10 != r11) goto L_0x049e
            r6 = 1
            goto L_0x049f
        L_0x049e:
            r6 = 0
        L_0x049f:
            r7.L(r3, r6)
            goto L_0x04a7
        L_0x04a3:
            r22 = r3
            r1 = 0
            r2 = 0
        L_0x04a7:
            if (r1 == 0) goto L_0x04ac
            r1 = 2
            if (r2 == r1) goto L_0x06c0
        L_0x04ac:
            int r1 = r7.f22474C0
            if (r25 <= 0) goto L_0x0574
            java.util.ArrayList r2 = r7.f22483p0
            int r2 = r2.size()
            r3 = 64
            boolean r3 = r7.S(r3)
            A.g r6 = r7.f22487t0
            r8 = 0
        L_0x04bf:
            if (r8 >= r2) goto L_0x054e
            java.util.ArrayList r9 = r7.f22483p0
            java.lang.Object r9 = r9.get(r8)
            x.d r9 = (x.C2848d) r9
            boolean r10 = r9 instanceof x.C2850f
            if (r10 == 0) goto L_0x04d2
        L_0x04cd:
            r18 = r2
            r14 = 3
            goto L_0x0548
        L_0x04d2:
            boolean r10 = r9 instanceof x.C2845a
            if (r10 == 0) goto L_0x04d7
            goto L_0x04cd
        L_0x04d7:
            r9.getClass()
            if (r3 == 0) goto L_0x04f1
            y.j r10 = r9.f22440d
            if (r10 == 0) goto L_0x04f1
            y.l r11 = r9.f22442e
            if (r11 == 0) goto L_0x04f1
            y.f r10 = r10.f23111e
            boolean r10 = r10.j
            if (r10 == 0) goto L_0x04f1
            y.f r10 = r11.f23111e
            boolean r10 = r10.j
            if (r10 == 0) goto L_0x04f1
            goto L_0x04cd
        L_0x04f1:
            r15 = 0
            int r10 = r9.h(r15)
            r15 = 1
            int r11 = r9.h(r15)
            r14 = 3
            r18 = r2
            if (r10 != r14) goto L_0x050c
            int r2 = r9.f22463r
            if (r2 == r15) goto L_0x050c
            if (r11 != r14) goto L_0x050c
            int r2 = r9.f22464s
            if (r2 == r15) goto L_0x050c
            r2 = r15
            goto L_0x050d
        L_0x050c:
            r2 = 0
        L_0x050d:
            if (r2 != 0) goto L_0x0540
            boolean r14 = r7.S(r15)
            if (r14 == 0) goto L_0x0540
            r14 = 3
            if (r10 != r14) goto L_0x0525
            int r15 = r9.f22463r
            if (r15 != 0) goto L_0x0525
            if (r11 == r14) goto L_0x0525
            boolean r15 = r9.v()
            if (r15 != 0) goto L_0x0525
            r2 = 1
        L_0x0525:
            if (r11 != r14) goto L_0x0534
            int r15 = r9.f22464s
            if (r15 != 0) goto L_0x0534
            if (r10 == r14) goto L_0x0534
            boolean r15 = r9.v()
            if (r15 != 0) goto L_0x0534
            r2 = 1
        L_0x0534:
            if (r10 == r14) goto L_0x0538
            if (r11 != r14) goto L_0x0541
        L_0x0538:
            float r10 = r9.f22429V
            int r10 = (r10 > r21 ? 1 : (r10 == r21 ? 0 : -1))
            if (r10 <= 0) goto L_0x0541
            r2 = 1
            goto L_0x0541
        L_0x0540:
            r14 = 3
        L_0x0541:
            if (r2 == 0) goto L_0x0544
            goto L_0x0548
        L_0x0544:
            r15 = 0
            r4.v(r15, r6, r9)
        L_0x0548:
            int r8 = r8 + 1
            r2 = r18
            goto L_0x04bf
        L_0x054e:
            androidx.constraintlayout.widget.ConstraintLayout r2 = r6.f82a
            int r3 = r2.getChildCount()
            r6 = 0
        L_0x0555:
            if (r6 >= r3) goto L_0x055d
            r2.getChildAt(r6)
            int r6 = r6 + 1
            goto L_0x0555
        L_0x055d:
            java.util.ArrayList r2 = r2.f7557s
            int r3 = r2.size()
            if (r3 <= 0) goto L_0x0574
            r6 = 0
        L_0x0566:
            if (r6 >= r3) goto L_0x0574
            java.lang.Object r8 = r2.get(r6)
            A.c r8 = (A.c) r8
            r8.getClass()
            int r6 = r6 + 1
            goto L_0x0566
        L_0x0574:
            r4.F(r7)
            java.lang.Object r2 = r4.f6797s
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            int r3 = r2.size()
            r15 = 0
            if (r25 <= 0) goto L_0x0585
            r4.E(r7, r15, r12, r13)
        L_0x0585:
            if (r3 <= 0) goto L_0x06b6
            int[] r6 = r7.f22460o0
            r8 = r6[r15]
            r9 = 2
            if (r8 != r9) goto L_0x0592
            r8 = 1
        L_0x058f:
            r17 = 1
            goto L_0x0594
        L_0x0592:
            r8 = 0
            goto L_0x058f
        L_0x0594:
            r6 = r6[r17]
            if (r6 != r9) goto L_0x059a
            r6 = 1
            goto L_0x059b
        L_0x059a:
            r6 = 0
        L_0x059b:
            int r9 = r7.o()
            java.lang.Object r10 = r4.f6799u
            x.e r10 = (x.C2849e) r10
            int r11 = r10.f22435a0
            int r9 = java.lang.Math.max(r9, r11)
            int r11 = r7.i()
            int r10 = r10.f22437b0
            int r10 = java.lang.Math.max(r11, r10)
            r14 = 0
        L_0x05b4:
            if (r14 >= r3) goto L_0x05bf
            java.lang.Object r11 = r2.get(r14)
            x.d r11 = (x.C2848d) r11
            int r14 = r14 + 1
            goto L_0x05b4
        L_0x05bf:
            r14 = 0
        L_0x05c0:
            r11 = 2
            if (r14 >= r11) goto L_0x06b6
            r15 = r10
            r11 = 0
            r10 = r9
            r9 = 0
        L_0x05c7:
            if (r11 >= r3) goto L_0x0694
            java.lang.Object r18 = r2.get(r11)
            r20 = r2
            r2 = r18
            x.d r2 = (x.C2848d) r2
            r18 = r3
            boolean r3 = r2 instanceof x.C2845a
            if (r3 == 0) goto L_0x05dc
        L_0x05d9:
            r21 = r6
            goto L_0x05fc
        L_0x05dc:
            boolean r3 = r2 instanceof x.C2850f
            if (r3 == 0) goto L_0x05e1
            goto L_0x05d9
        L_0x05e1:
            int r3 = r2.f22445f0
            r21 = r6
            r6 = 8
            if (r3 != r6) goto L_0x05ea
            goto L_0x05fc
        L_0x05ea:
            if (r22 == 0) goto L_0x0603
            y.j r3 = r2.f22440d
            y.f r3 = r3.f23111e
            boolean r3 = r3.j
            if (r3 == 0) goto L_0x0603
            y.l r3 = r2.f22442e
            y.f r3 = r3.f23111e
            boolean r3 = r3.j
            if (r3 == 0) goto L_0x0603
        L_0x05fc:
            r26 = r5
            r23 = r8
            r5 = 4
            goto L_0x0686
        L_0x0603:
            int r3 = r2.o()
            int r6 = r2.i()
            r23 = r8
            int r8 = r2.f22433Z
            r25 = r9
            r9 = 1
            if (r14 != r9) goto L_0x0615
            r9 = 2
        L_0x0615:
            boolean r9 = r4.v(r9, r5, r2)
            r9 = r25 | r9
            r26 = r5
            int r5 = r2.o()
            r25 = r9
            int r9 = r2.i()
            if (r5 == r3) goto L_0x0652
            r2.K(r5)
            if (r23 == 0) goto L_0x064e
            int r3 = r2.p()
            int r5 = r2.f22428T
            int r3 = r3 + r5
            if (r3 <= r10) goto L_0x064e
            int r3 = r2.p()
            int r5 = r2.f22428T
            int r3 = r3 + r5
            r5 = 4
            x.c r24 = r2.g(r5)
            int r24 = r24.d()
            int r3 = r24 + r3
            int r10 = java.lang.Math.max(r10, r3)
            goto L_0x064f
        L_0x064e:
            r5 = 4
        L_0x064f:
            r25 = 1
            goto L_0x0653
        L_0x0652:
            r5 = 4
        L_0x0653:
            if (r9 == r6) goto L_0x067a
            r2.H(r9)
            if (r21 == 0) goto L_0x0678
            int r3 = r2.q()
            int r6 = r2.U
            int r3 = r3 + r6
            if (r3 <= r15) goto L_0x0678
            int r3 = r2.q()
            int r6 = r2.U
            int r3 = r3 + r6
            r6 = 5
            x.c r6 = r2.g(r6)
            int r6 = r6.d()
            int r6 = r6 + r3
            int r15 = java.lang.Math.max(r15, r6)
        L_0x0678:
            r25 = 1
        L_0x067a:
            boolean r3 = r2.E
            if (r3 == 0) goto L_0x0684
            int r2 = r2.f22433Z
            if (r8 == r2) goto L_0x0684
            r9 = 1
            goto L_0x0686
        L_0x0684:
            r9 = r25
        L_0x0686:
            int r11 = r11 + 1
            r3 = r18
            r2 = r20
            r6 = r21
            r8 = r23
            r5 = r26
            goto L_0x05c7
        L_0x0694:
            r20 = r2
            r18 = r3
            r26 = r5
            r21 = r6
            r23 = r8
            r25 = r9
            r5 = 4
            if (r25 == 0) goto L_0x06b6
            int r14 = r14 + 1
            r4.E(r7, r14, r12, r13)
            r9 = r10
            r10 = r15
            r3 = r18
            r2 = r20
            r6 = r21
            r8 = r23
            r5 = r26
            goto L_0x05c0
        L_0x06b6:
            r7.f22474C0 = r1
            r1 = 512(0x200, float:7.175E-43)
            boolean r1 = r7.S(r1)
            v.C2715c.f21876p = r1
        L_0x06c0:
            int r1 = r7.o()
            int r2 = r7.i()
            boolean r3 = r7.f22475D0
            boolean r4 = r7.f22476E0
            A.g r5 = r0.f7553F
            int r6 = r5.f86e
            int r5 = r5.f85d
            int r1 = r1 + r5
            int r2 = r2 + r6
            r5 = r30
            r15 = 0
            int r1 = android.view.View.resolveSizeAndState(r1, r5, r15)
            r5 = r31
            int r2 = android.view.View.resolveSizeAndState(r2, r5, r15)
            r5 = 16777215(0xffffff, float:2.3509886E-38)
            r1 = r1 & r5
            r2 = r2 & r5
            int r5 = r0.f7561w
            int r1 = java.lang.Math.min(r5, r1)
            int r5 = r0.f7562x
            int r2 = java.lang.Math.min(r5, r2)
            r5 = 16777216(0x1000000, float:2.3509887E-38)
            if (r3 == 0) goto L_0x06f7
            r1 = r1 | r5
        L_0x06f7:
            if (r4 == 0) goto L_0x06fa
            r2 = r2 | r5
        L_0x06fa:
            r0.setMeasuredDimension(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.onMeasure(int, int):void");
    }

    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        C2848d h6 = h(view);
        if ((view instanceof s) && !(h6 instanceof C2850f)) {
            f fVar = (f) view.getLayoutParams();
            C2850f fVar2 = new C2850f();
            fVar.f71p0 = fVar2;
            fVar.f50d0 = true;
            fVar2.O(fVar.f38V);
        }
        if (view instanceof c) {
            c cVar = (c) view;
            cVar.e();
            ((f) view.getLayoutParams()).f52e0 = true;
            ArrayList arrayList = this.f7557s;
            if (!arrayList.contains(cVar)) {
                arrayList.add(cVar);
            }
        }
        this.f7556r.put(view.getId(), view);
        this.f7563y = true;
    }

    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f7556r.remove(view.getId());
        C2848d h6 = h(view);
        this.f7558t.f22483p0.remove(h6);
        h6.A();
        this.f7557s.remove(view);
        this.f7563y = true;
    }

    public final void requestLayout() {
        this.f7563y = true;
        super.requestLayout();
    }

    public void setConstraintSet(q qVar) {
        this.f7549A = qVar;
    }

    public void setId(int i6) {
        SparseArray sparseArray = this.f7556r;
        sparseArray.remove(getId());
        super.setId(i6);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i6) {
        if (i6 != this.f7562x) {
            this.f7562x = i6;
            requestLayout();
        }
    }

    public void setMaxWidth(int i6) {
        if (i6 != this.f7561w) {
            this.f7561w = i6;
            requestLayout();
        }
    }

    public void setMinHeight(int i6) {
        if (i6 != this.f7560v) {
            this.f7560v = i6;
            requestLayout();
        }
    }

    public void setMinWidth(int i6) {
        if (i6 != this.f7559u) {
            this.f7559u = i6;
            requestLayout();
        }
    }

    public void setOnConstraintsChanged(r rVar) {
        j jVar = this.f7550B;
        if (jVar != null) {
            jVar.getClass();
        }
    }

    public void setOptimizationLevel(int i6) {
        this.f7564z = i6;
        C2849e eVar = this.f7558t;
        eVar.f22474C0 = i6;
        C2715c.f21876p = eVar.S(512);
    }

    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, A.f] */
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        ? marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        marginLayoutParams.f43a = -1;
        marginLayoutParams.f45b = -1;
        marginLayoutParams.f47c = -1.0f;
        marginLayoutParams.f49d = true;
        marginLayoutParams.f51e = -1;
        marginLayoutParams.f53f = -1;
        marginLayoutParams.f55g = -1;
        marginLayoutParams.f57h = -1;
        marginLayoutParams.f59i = -1;
        marginLayoutParams.j = -1;
        marginLayoutParams.f62k = -1;
        marginLayoutParams.f63l = -1;
        marginLayoutParams.f65m = -1;
        marginLayoutParams.f67n = -1;
        marginLayoutParams.f68o = -1;
        marginLayoutParams.f70p = -1;
        marginLayoutParams.f72q = 0;
        marginLayoutParams.f73r = 0.0f;
        marginLayoutParams.f74s = -1;
        marginLayoutParams.f75t = -1;
        marginLayoutParams.f76u = -1;
        marginLayoutParams.f77v = -1;
        marginLayoutParams.f78w = Integer.MIN_VALUE;
        marginLayoutParams.f79x = Integer.MIN_VALUE;
        marginLayoutParams.f80y = Integer.MIN_VALUE;
        marginLayoutParams.f81z = Integer.MIN_VALUE;
        marginLayoutParams.f20A = Integer.MIN_VALUE;
        marginLayoutParams.f21B = Integer.MIN_VALUE;
        marginLayoutParams.f22C = Integer.MIN_VALUE;
        marginLayoutParams.f23D = 0;
        marginLayoutParams.E = 0.5f;
        marginLayoutParams.f24F = 0.5f;
        marginLayoutParams.f25G = null;
        marginLayoutParams.f26H = -1.0f;
        marginLayoutParams.I = -1.0f;
        marginLayoutParams.f27J = 0;
        marginLayoutParams.f28K = 0;
        marginLayoutParams.f29L = 0;
        marginLayoutParams.f30M = 0;
        marginLayoutParams.f31N = 0;
        marginLayoutParams.f32O = 0;
        marginLayoutParams.f33P = 0;
        marginLayoutParams.f34Q = 0;
        marginLayoutParams.f35R = 1.0f;
        marginLayoutParams.f36S = 1.0f;
        marginLayoutParams.f37T = -1;
        marginLayoutParams.U = -1;
        marginLayoutParams.f38V = -1;
        marginLayoutParams.f39W = false;
        marginLayoutParams.f40X = false;
        marginLayoutParams.f41Y = null;
        marginLayoutParams.f42Z = 0;
        marginLayoutParams.f44a0 = true;
        marginLayoutParams.f46b0 = true;
        marginLayoutParams.f48c0 = false;
        marginLayoutParams.f50d0 = false;
        marginLayoutParams.f52e0 = false;
        marginLayoutParams.f54f0 = -1;
        marginLayoutParams.f56g0 = -1;
        marginLayoutParams.f58h0 = -1;
        marginLayoutParams.f60i0 = -1;
        marginLayoutParams.f61j0 = Integer.MIN_VALUE;
        marginLayoutParams.k0 = Integer.MIN_VALUE;
        marginLayoutParams.f64l0 = 0.5f;
        marginLayoutParams.f71p0 = new C2848d();
        return marginLayoutParams;
    }
}
