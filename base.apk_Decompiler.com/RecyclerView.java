package androidx.recyclerview.widget;

import J.g;
import M.b;
import N.A;
import N.C0214l;
import N.H;
import P4.f;
import S.c;
import Y0.V;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import com.google.android.gms.internal.ads.C0920b;
import com.google.android.gms.internal.ads.Gm;
import java.lang.reflect.Field;
import java.util.ArrayList;
import n5.h;
import p1.C2570a;
import p1.C2572c;
import u0.C2669A;
import u0.C2671C;
import u0.C2679e;
import u0.C2681g;
import u0.l;
import u0.m;
import u0.n;
import u0.o;
import u0.p;
import u0.q;
import u0.r;
import u0.s;
import u0.t;
import u0.u;
import u0.v;
import u0.w;
import u0.x;
import u0.y;
import u0.z;

public class RecyclerView extends ViewGroup {

    /* renamed from: A0  reason: collision with root package name */
    public static final Class[] f8303A0;

    /* renamed from: B0  reason: collision with root package name */
    public static final l f8304B0 = new Object();

    /* renamed from: y0  reason: collision with root package name */
    public static final int[] f8305y0 = {16843830};

    /* renamed from: z0  reason: collision with root package name */
    public static final int[] f8306z0 = {16842987};

    /* renamed from: A  reason: collision with root package name */
    public final ArrayList f8307A;

    /* renamed from: B  reason: collision with root package name */
    public final ArrayList f8308B;

    /* renamed from: C  reason: collision with root package name */
    public C2679e f8309C;

    /* renamed from: D  reason: collision with root package name */
    public boolean f8310D;
    public boolean E;

    /* renamed from: F  reason: collision with root package name */
    public boolean f8311F;

    /* renamed from: G  reason: collision with root package name */
    public int f8312G;

    /* renamed from: H  reason: collision with root package name */
    public boolean f8313H;
    public boolean I;

    /* renamed from: J  reason: collision with root package name */
    public int f8314J;

    /* renamed from: K  reason: collision with root package name */
    public final AccessibilityManager f8315K;

    /* renamed from: L  reason: collision with root package name */
    public boolean f8316L;

    /* renamed from: M  reason: collision with root package name */
    public boolean f8317M;

    /* renamed from: N  reason: collision with root package name */
    public int f8318N;

    /* renamed from: O  reason: collision with root package name */
    public final int f8319O;

    /* renamed from: P  reason: collision with root package name */
    public o f8320P;

    /* renamed from: Q  reason: collision with root package name */
    public EdgeEffect f8321Q;

    /* renamed from: R  reason: collision with root package name */
    public EdgeEffect f8322R;

    /* renamed from: S  reason: collision with root package name */
    public EdgeEffect f8323S;

    /* renamed from: T  reason: collision with root package name */
    public EdgeEffect f8324T;
    public p U;

    /* renamed from: V  reason: collision with root package name */
    public int f8325V;

    /* renamed from: W  reason: collision with root package name */
    public int f8326W;

    /* renamed from: a0  reason: collision with root package name */
    public VelocityTracker f8327a0;

    /* renamed from: b0  reason: collision with root package name */
    public int f8328b0;

    /* renamed from: c0  reason: collision with root package name */
    public int f8329c0;

    /* renamed from: d0  reason: collision with root package name */
    public int f8330d0;

    /* renamed from: e0  reason: collision with root package name */
    public int f8331e0;

    /* renamed from: f0  reason: collision with root package name */
    public int f8332f0;

    /* renamed from: g0  reason: collision with root package name */
    public final int f8333g0;

    /* renamed from: h0  reason: collision with root package name */
    public final int f8334h0;

    /* renamed from: i0  reason: collision with root package name */
    public final float f8335i0;

    /* renamed from: j0  reason: collision with root package name */
    public final float f8336j0;
    public boolean k0;

    /* renamed from: l0  reason: collision with root package name */
    public final C2669A f8337l0;

    /* renamed from: m0  reason: collision with root package name */
    public C2681g f8338m0;
    public final C0920b n0;

    /* renamed from: o0  reason: collision with root package name */
    public final y f8339o0;

    /* renamed from: p0  reason: collision with root package name */
    public ArrayList f8340p0;

    /* renamed from: q0  reason: collision with root package name */
    public final C2572c f8341q0;

    /* renamed from: r  reason: collision with root package name */
    public final Gm f8342r = new Gm(this);

    /* renamed from: r0  reason: collision with root package name */
    public C2671C f8343r0;

    /* renamed from: s  reason: collision with root package name */
    public x f8344s;

    /* renamed from: s0  reason: collision with root package name */
    public C0214l f8345s0;

    /* renamed from: t  reason: collision with root package name */
    public final V f8346t;

    /* renamed from: t0  reason: collision with root package name */
    public final int[] f8347t0;

    /* renamed from: u  reason: collision with root package name */
    public final V f8348u;

    /* renamed from: u0  reason: collision with root package name */
    public final int[] f8349u0;

    /* renamed from: v  reason: collision with root package name */
    public final C2570a f8350v = new C2570a();

    /* renamed from: v0  reason: collision with root package name */
    public final int[] f8351v0;

    /* renamed from: w  reason: collision with root package name */
    public boolean f8352w;

    /* renamed from: w0  reason: collision with root package name */
    public final ArrayList f8353w0;

    /* renamed from: x  reason: collision with root package name */
    public final Rect f8354x = new Rect();

    /* renamed from: x0  reason: collision with root package name */
    public final f f8355x0;

    /* renamed from: y  reason: collision with root package name */
    public final Rect f8356y = new Rect();

    /* renamed from: z  reason: collision with root package name */
    public q f8357z;

    /* JADX WARNING: type inference failed for: r0v6, types: [java.lang.Object, u0.l] */
    static {
        Class cls = Integer.TYPE;
        f8303A0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
    }

    /* JADX WARNING: type inference failed for: r2v7, types: [u0.o, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v8, types: [u0.p, java.lang.Object, u0.b] */
    /* JADX WARNING: type inference failed for: r3v15, types: [java.lang.Object, com.google.android.gms.internal.ads.b] */
    /* JADX WARNING: type inference failed for: r3v16, types: [u0.y, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v17, types: [p1.c, java.lang.Object] */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public RecyclerView(android.content.Context r19, android.util.AttributeSet r20) {
        /*
            r18 = this;
            r1 = r18
            r9 = r19
            r10 = r20
            r0 = 6
            r11 = 0
            r1.<init>(r9, r10, r11)
            com.google.android.gms.internal.ads.Gm r2 = new com.google.android.gms.internal.ads.Gm
            r2.<init>(r1)
            r1.f8342r = r2
            p1.a r2 = new p1.a
            r2.<init>()
            r1.f8350v = r2
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            r1.f8354x = r2
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            r1.f8356y = r2
            android.graphics.RectF r2 = new android.graphics.RectF
            r2.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f8307A = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f8308B = r2
            r1.f8312G = r11
            r1.f8316L = r11
            r1.f8317M = r11
            r1.f8318N = r11
            r1.f8319O = r11
            u0.o r2 = new u0.o
            r2.<init>()
            r1.f8320P = r2
            u0.b r2 = new u0.b
            r2.<init>()
            r12 = 0
            r2.f21639a = r12
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.f21640b = r3
            r3 = 250(0xfa, double:1.235E-321)
            r2.f21641c = r3
            r2.f21642d = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.f21584e = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.f21585f = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.f21586g = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.f21587h = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.f21588i = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.j = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.f21589k = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.f21590l = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.f21591m = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.f21592n = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.f21593o = r3
            r1.U = r2
            r1.f8325V = r11
            r2 = -1
            r1.f8326W = r2
            r3 = 1
            r1.f8335i0 = r3
            r1.f8336j0 = r3
            r13 = 1
            r1.k0 = r13
            u0.A r3 = new u0.A
            r3.<init>(r1)
            r1.f8337l0 = r3
            com.google.android.gms.internal.ads.b r3 = new com.google.android.gms.internal.ads.b
            r3.<init>()
            r1.n0 = r3
            u0.y r3 = new u0.y
            r3.<init>()
            r3.f21655a = r11
            r3.f21656b = r11
            r3.f21657c = r11
            r3.f21658d = r11
            r3.f21659e = r11
            r1.f8339o0 = r3
            p1.c r3 = new p1.c
            r3.<init>()
            r1.f8341q0 = r3
            r14 = 2
            int[] r4 = new int[r14]
            r1.f8347t0 = r4
            int[] r4 = new int[r14]
            r1.f8349u0 = r4
            int[] r4 = new int[r14]
            r1.f8351v0 = r4
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r1.f8353w0 = r4
            P4.f r4 = new P4.f
            r5 = 14
            r4.<init>((int) r5, (java.lang.Object) r1)
            r1.f8355x0 = r4
            if (r10 == 0) goto L_0x0111
            int[] r4 = f8306z0
            android.content.res.TypedArray r4 = r9.obtainStyledAttributes(r10, r4, r11, r11)
            boolean r5 = r4.getBoolean(r11, r13)
            r1.f8352w = r5
            r4.recycle()
            goto L_0x0113
        L_0x0111:
            r1.f8352w = r13
        L_0x0113:
            r1.setScrollContainer(r13)
            r1.setFocusableInTouchMode(r13)
            android.view.ViewConfiguration r4 = android.view.ViewConfiguration.get(r9)
            int r5 = r4.getScaledTouchSlop()
            r1.f8332f0 = r5
            int r5 = android.os.Build.VERSION.SDK_INT
            r6 = 26
            if (r5 < r6) goto L_0x0130
            java.lang.reflect.Method r7 = N.I.f3265a
            float r7 = C.J.d(r4)
            goto L_0x0134
        L_0x0130:
            float r7 = N.I.a(r4, r9)
        L_0x0134:
            r1.f8335i0 = r7
            if (r5 < r6) goto L_0x013d
            float r7 = C.J.e(r4)
            goto L_0x0141
        L_0x013d:
            float r7 = N.I.a(r4, r9)
        L_0x0141:
            r1.f8336j0 = r7
            int r7 = r4.getScaledMinimumFlingVelocity()
            r1.f8333g0 = r7
            int r4 = r4.getScaledMaximumFlingVelocity()
            r1.f8334h0 = r4
            int r4 = r1.getOverScrollMode()
            if (r4 != r14) goto L_0x0157
            r4 = r13
            goto L_0x0158
        L_0x0157:
            r4 = r11
        L_0x0158:
            r1.setWillNotDraw(r4)
            u0.p r4 = r1.U
            r4.f21639a = r3
            Y0.V r3 = new Y0.V
            p1.a r4 = new p1.a
            r4.<init>(r0, r1)
            r3.<init>((p1.C2570a) r4)
            r1.f8346t = r3
            Y0.V r3 = new Y0.V
            W1.l r4 = new W1.l
            r7 = 17
            r4.<init>((int) r7, (java.lang.Object) r1)
            r3.<init>((W1.l) r4)
            r1.f8348u = r3
            java.lang.reflect.Field r3 = N.H.f3262a
            if (r5 < r6) goto L_0x0182
            int r3 = N.C.a(r1)
            goto L_0x0183
        L_0x0182:
            r3 = r11
        L_0x0183:
            if (r3 != 0) goto L_0x018c
            if (r5 < r6) goto L_0x018c
            r3 = 8
            N.C.b(r1, r3)
        L_0x018c:
            int r3 = r1.getImportantForAccessibility()
            if (r3 != 0) goto L_0x0195
            r1.setImportantForAccessibility(r13)
        L_0x0195:
            android.content.Context r3 = r1.getContext()
            java.lang.String r4 = "accessibility"
            java.lang.Object r3 = r3.getSystemService(r4)
            android.view.accessibility.AccessibilityManager r3 = (android.view.accessibility.AccessibilityManager) r3
            r1.f8315K = r3
            u0.C r3 = new u0.C
            r3.<init>(r1)
            r1.setAccessibilityDelegateCompat(r3)
            r3 = 262144(0x40000, float:3.67342E-40)
            if (r10 == 0) goto L_0x03a2
            int[] r4 = t0.C2648a.f21429a
            android.content.res.TypedArray r15 = r9.obtainStyledAttributes(r10, r4, r11, r11)
            r4 = 7
            java.lang.String r16 = r15.getString(r4)
            int r4 = r15.getInt(r13, r2)
            if (r4 != r2) goto L_0x01c3
            r1.setDescendantFocusability(r3)
        L_0x01c3:
            boolean r2 = r15.getBoolean(r14, r11)
            r3 = 4
            r4 = 3
            if (r2 == 0) goto L_0x022d
            r2 = 5
            android.graphics.drawable.Drawable r2 = r15.getDrawable(r2)
            android.graphics.drawable.StateListDrawable r2 = (android.graphics.drawable.StateListDrawable) r2
            android.graphics.drawable.Drawable r0 = r15.getDrawable(r0)
            android.graphics.drawable.Drawable r5 = r15.getDrawable(r4)
            android.graphics.drawable.StateListDrawable r5 = (android.graphics.drawable.StateListDrawable) r5
            r6 = r4
            r4 = r5
            android.graphics.drawable.Drawable r5 = r15.getDrawable(r3)
            if (r2 == 0) goto L_0x0215
            if (r0 == 0) goto L_0x0215
            if (r4 == 0) goto L_0x0215
            if (r5 == 0) goto L_0x0215
            android.content.Context r7 = r1.getContext()
            android.content.res.Resources r7 = r7.getResources()
            r8 = r3
            r3 = r0
            u0.e r0 = new u0.e
            r6 = 2131099740(0x7f06005c, float:1.7811842E38)
            int r6 = r7.getDimensionPixelSize(r6)
            r8 = 2131099742(0x7f06005e, float:1.7811846E38)
            int r8 = r7.getDimensionPixelSize(r8)
            r12 = 2131099741(0x7f06005d, float:1.7811844E38)
            int r7 = r7.getDimensionPixelOffset(r12)
            r12 = r8
            r8 = r7
            r7 = r12
            r12 = 4
            r17 = 3
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            goto L_0x0230
        L_0x0215:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Trying to set fast scroller without both required drawables."
            r2.<init>(r3)
            java.lang.String r3 = r1.h()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L_0x022d:
            r12 = r3
            r17 = r4
        L_0x0230:
            r15.recycle()
            java.lang.String r2 = ": Could not instantiate the LayoutManager: "
            if (r16 == 0) goto L_0x0394
            java.lang.String r0 = r16.trim()
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto L_0x0394
            char r3 = r0.charAt(r11)
            r4 = 46
            if (r3 != r4) goto L_0x025e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = r9.getPackageName()
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
        L_0x025c:
            r3 = r0
            goto L_0x0284
        L_0x025e:
            java.lang.String r3 = "."
            boolean r3 = r0.contains(r3)
            if (r3 == 0) goto L_0x0267
            goto L_0x025c
        L_0x0267:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.Class<androidx.recyclerview.widget.RecyclerView> r5 = androidx.recyclerview.widget.RecyclerView.class
            java.lang.Package r5 = r5.getPackage()
            java.lang.String r5 = r5.getName()
            r3.append(r5)
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            goto L_0x025c
        L_0x0284:
            boolean r0 = r1.isInEditMode()     // Catch:{ ClassNotFoundException -> 0x029e, InvocationTargetException -> 0x029b, InstantiationException -> 0x0298, IllegalAccessException -> 0x0295, ClassCastException -> 0x0293 }
            if (r0 == 0) goto L_0x02a1
            java.lang.Class r0 = r1.getClass()     // Catch:{ ClassNotFoundException -> 0x029e, InvocationTargetException -> 0x029b, InstantiationException -> 0x0298, IllegalAccessException -> 0x0295, ClassCastException -> 0x0293 }
            java.lang.ClassLoader r0 = r0.getClassLoader()     // Catch:{ ClassNotFoundException -> 0x029e, InvocationTargetException -> 0x029b, InstantiationException -> 0x0298, IllegalAccessException -> 0x0295, ClassCastException -> 0x0293 }
            goto L_0x02a5
        L_0x0293:
            r0 = move-exception
            goto L_0x0302
        L_0x0295:
            r0 = move-exception
            goto L_0x0320
        L_0x0298:
            r0 = move-exception
            goto L_0x033e
        L_0x029b:
            r0 = move-exception
            goto L_0x035a
        L_0x029e:
            r0 = move-exception
            goto L_0x0376
        L_0x02a1:
            java.lang.ClassLoader r0 = r9.getClassLoader()     // Catch:{ ClassNotFoundException -> 0x029e, InvocationTargetException -> 0x029b, InstantiationException -> 0x0298, IllegalAccessException -> 0x0295, ClassCastException -> 0x0293 }
        L_0x02a5:
            java.lang.Class r0 = r0.loadClass(r3)     // Catch:{ ClassNotFoundException -> 0x029e, InvocationTargetException -> 0x029b, InstantiationException -> 0x0298, IllegalAccessException -> 0x0295, ClassCastException -> 0x0293 }
            java.lang.Class<u0.q> r4 = u0.q.class
            java.lang.Class r4 = r0.asSubclass(r4)     // Catch:{ ClassNotFoundException -> 0x029e, InvocationTargetException -> 0x029b, InstantiationException -> 0x0298, IllegalAccessException -> 0x0295, ClassCastException -> 0x0293 }
            java.lang.Class[] r0 = f8303A0     // Catch:{ NoSuchMethodException -> 0x02c9 }
            java.lang.reflect.Constructor r0 = r4.getConstructor(r0)     // Catch:{ NoSuchMethodException -> 0x02c9 }
            java.lang.Object[] r5 = new java.lang.Object[r12]     // Catch:{ NoSuchMethodException -> 0x02c9 }
            r5[r11] = r9     // Catch:{ NoSuchMethodException -> 0x02c9 }
            r5[r13] = r10     // Catch:{ NoSuchMethodException -> 0x02c9 }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r11)     // Catch:{ NoSuchMethodException -> 0x02c9 }
            r5[r14] = r6     // Catch:{ NoSuchMethodException -> 0x02c9 }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r11)     // Catch:{ NoSuchMethodException -> 0x02c9 }
            r5[r17] = r6     // Catch:{ NoSuchMethodException -> 0x02c9 }
            r12 = r5
            goto L_0x02d2
        L_0x02c9:
            r0 = move-exception
            r5 = r0
            java.lang.Class[] r0 = new java.lang.Class[r11]     // Catch:{ NoSuchMethodException -> 0x02e0 }
            java.lang.reflect.Constructor r0 = r4.getConstructor(r0)     // Catch:{ NoSuchMethodException -> 0x02e0 }
            r12 = 0
        L_0x02d2:
            r0.setAccessible(r13)     // Catch:{ ClassNotFoundException -> 0x029e, InvocationTargetException -> 0x029b, InstantiationException -> 0x0298, IllegalAccessException -> 0x0295, ClassCastException -> 0x0293 }
            java.lang.Object r0 = r0.newInstance(r12)     // Catch:{ ClassNotFoundException -> 0x029e, InvocationTargetException -> 0x029b, InstantiationException -> 0x0298, IllegalAccessException -> 0x0295, ClassCastException -> 0x0293 }
            u0.q r0 = (u0.q) r0     // Catch:{ ClassNotFoundException -> 0x029e, InvocationTargetException -> 0x029b, InstantiationException -> 0x0298, IllegalAccessException -> 0x0295, ClassCastException -> 0x0293 }
            r1.setLayoutManager(r0)     // Catch:{ ClassNotFoundException -> 0x029e, InvocationTargetException -> 0x029b, InstantiationException -> 0x0298, IllegalAccessException -> 0x0295, ClassCastException -> 0x0293 }
            goto L_0x0394
        L_0x02e0:
            r0 = move-exception
            r0.initCause(r5)     // Catch:{ ClassNotFoundException -> 0x029e, InvocationTargetException -> 0x029b, InstantiationException -> 0x0298, IllegalAccessException -> 0x0295, ClassCastException -> 0x0293 }
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch:{ ClassNotFoundException -> 0x029e, InvocationTargetException -> 0x029b, InstantiationException -> 0x0298, IllegalAccessException -> 0x0295, ClassCastException -> 0x0293 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ ClassNotFoundException -> 0x029e, InvocationTargetException -> 0x029b, InstantiationException -> 0x0298, IllegalAccessException -> 0x0295, ClassCastException -> 0x0293 }
            r5.<init>()     // Catch:{ ClassNotFoundException -> 0x029e, InvocationTargetException -> 0x029b, InstantiationException -> 0x0298, IllegalAccessException -> 0x0295, ClassCastException -> 0x0293 }
            java.lang.String r6 = r10.getPositionDescription()     // Catch:{ ClassNotFoundException -> 0x029e, InvocationTargetException -> 0x029b, InstantiationException -> 0x0298, IllegalAccessException -> 0x0295, ClassCastException -> 0x0293 }
            r5.append(r6)     // Catch:{ ClassNotFoundException -> 0x029e, InvocationTargetException -> 0x029b, InstantiationException -> 0x0298, IllegalAccessException -> 0x0295, ClassCastException -> 0x0293 }
            java.lang.String r6 = ": Error creating LayoutManager "
            r5.append(r6)     // Catch:{ ClassNotFoundException -> 0x029e, InvocationTargetException -> 0x029b, InstantiationException -> 0x0298, IllegalAccessException -> 0x0295, ClassCastException -> 0x0293 }
            r5.append(r3)     // Catch:{ ClassNotFoundException -> 0x029e, InvocationTargetException -> 0x029b, InstantiationException -> 0x0298, IllegalAccessException -> 0x0295, ClassCastException -> 0x0293 }
            java.lang.String r5 = r5.toString()     // Catch:{ ClassNotFoundException -> 0x029e, InvocationTargetException -> 0x029b, InstantiationException -> 0x0298, IllegalAccessException -> 0x0295, ClassCastException -> 0x0293 }
            r4.<init>(r5, r0)     // Catch:{ ClassNotFoundException -> 0x029e, InvocationTargetException -> 0x029b, InstantiationException -> 0x0298, IllegalAccessException -> 0x0295, ClassCastException -> 0x0293 }
            throw r4     // Catch:{ ClassNotFoundException -> 0x029e, InvocationTargetException -> 0x029b, InstantiationException -> 0x0298, IllegalAccessException -> 0x0295, ClassCastException -> 0x0293 }
        L_0x0302:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r10.getPositionDescription()
            r4.append(r5)
            java.lang.String r5 = ": Class is not a LayoutManager "
            r4.append(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r2.<init>(r3, r0)
            throw r2
        L_0x0320:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r10.getPositionDescription()
            r4.append(r5)
            java.lang.String r5 = ": Cannot access non-public constructor "
            r4.append(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r2.<init>(r3, r0)
            throw r2
        L_0x033e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r10.getPositionDescription()
            r5.append(r6)
            r5.append(r2)
            r5.append(r3)
            java.lang.String r2 = r5.toString()
            r4.<init>(r2, r0)
            throw r4
        L_0x035a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r10.getPositionDescription()
            r5.append(r6)
            r5.append(r2)
            r5.append(r3)
            java.lang.String r2 = r5.toString()
            r4.<init>(r2, r0)
            throw r4
        L_0x0376:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r10.getPositionDescription()
            r4.append(r5)
            java.lang.String r5 = ": Unable to find LayoutManager "
            r4.append(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r2.<init>(r3, r0)
            throw r2
        L_0x0394:
            int[] r0 = f8305y0
            android.content.res.TypedArray r0 = r9.obtainStyledAttributes(r10, r0, r11, r11)
            boolean r13 = r0.getBoolean(r11, r13)
            r0.recycle()
            goto L_0x03a5
        L_0x03a2:
            r1.setDescendantFocusability(r3)
        L_0x03a5:
            r1.setNestedScrollingEnabled(r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private C0214l getScrollingChildHelper() {
        if (this.f8345s0 == null) {
            this.f8345s0 = new C0214l(this);
        }
        return this.f8345s0;
    }

    public static void j(View view) {
        if (view != null) {
            ((r) view.getLayoutParams()).getClass();
        }
    }

    public final void addFocusables(ArrayList arrayList, int i6, int i7) {
        q qVar = this.f8357z;
        if (qVar != null) {
            qVar.getClass();
        }
        super.addFocusables(arrayList, i6, i7);
    }

    public final void b(String str) {
        if (this.f8318N > 0) {
            if (str == null) {
                throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + h());
            }
            throw new IllegalStateException(str);
        } else if (this.f8319O > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + h()));
        }
    }

    public final void c(int i6, int i7) {
        boolean z3;
        EdgeEffect edgeEffect = this.f8321Q;
        if (edgeEffect == null || edgeEffect.isFinished() || i6 <= 0) {
            z3 = false;
        } else {
            this.f8321Q.onRelease();
            z3 = this.f8321Q.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f8323S;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i6 < 0) {
            this.f8323S.onRelease();
            z3 |= this.f8323S.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f8322R;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i7 > 0) {
            this.f8322R.onRelease();
            z3 |= this.f8322R.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f8324T;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i7 < 0) {
            this.f8324T.onRelease();
            z3 |= this.f8324T.isFinished();
        }
        if (z3) {
            Field field = H.f3262a;
            postInvalidateOnAnimation();
        }
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!(layoutParams instanceof r) || !this.f8357z.d((r) layoutParams)) {
            return false;
        }
        return true;
    }

    public final int computeHorizontalScrollExtent() {
        q qVar = this.f8357z;
        if (qVar != null && qVar.b()) {
            return this.f8357z.f(this.f8339o0);
        }
        return 0;
    }

    public final int computeHorizontalScrollOffset() {
        q qVar = this.f8357z;
        if (qVar != null && qVar.b()) {
            this.f8357z.g(this.f8339o0);
        }
        return 0;
    }

    public final int computeHorizontalScrollRange() {
        q qVar = this.f8357z;
        if (qVar != null && qVar.b()) {
            return this.f8357z.h(this.f8339o0);
        }
        return 0;
    }

    public final int computeVerticalScrollExtent() {
        q qVar = this.f8357z;
        if (qVar != null && qVar.c()) {
            return this.f8357z.i(this.f8339o0);
        }
        return 0;
    }

    public final int computeVerticalScrollOffset() {
        q qVar = this.f8357z;
        if (qVar != null && qVar.c()) {
            this.f8357z.j(this.f8339o0);
        }
        return 0;
    }

    public final int computeVerticalScrollRange() {
        q qVar = this.f8357z;
        if (qVar != null && qVar.c()) {
            return this.f8357z.k(this.f8339o0);
        }
        return 0;
    }

    public final void d() {
        V v6 = this.f8346t;
        if (!this.f8311F || this.f8316L) {
            int i6 = g.f2383a;
            Trace.beginSection("RV FullInvalidate");
            Log.e("RecyclerView", "No adapter attached; skipping layout");
            Trace.endSection();
        } else if (((ArrayList) v6.f6798t).size() > 0) {
            v6.getClass();
            if (((ArrayList) v6.f6798t).size() > 0) {
                int i7 = g.f2383a;
                Trace.beginSection("RV FullInvalidate");
                Log.e("RecyclerView", "No adapter attached; skipping layout");
                Trace.endSection();
            }
        }
    }

    public final boolean dispatchNestedFling(float f6, float f7, boolean z3) {
        return getScrollingChildHelper().a(f6, f7, z3);
    }

    public final boolean dispatchNestedPreFling(float f6, float f7) {
        return getScrollingChildHelper().b(f6, f7);
    }

    public final boolean dispatchNestedPreScroll(int i6, int i7, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i6, i7, 0, iArr, iArr2);
    }

    public final boolean dispatchNestedScroll(int i6, int i7, int i8, int i9, int[] iArr) {
        return getScrollingChildHelper().d(i6, i7, i8, i9, iArr, 0, (int[]) null);
    }

    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    public final void draw(Canvas canvas) {
        boolean z3;
        int i6;
        boolean z6;
        boolean z7;
        int i7;
        boolean z8 = true;
        super.draw(canvas);
        ArrayList arrayList = this.f8307A;
        int size = arrayList.size();
        boolean z9 = false;
        for (int i8 = 0; i8 < size; i8++) {
            C2679e eVar = (C2679e) arrayList.get(i8);
            if (eVar.f21607l != eVar.f21609n.getWidth() || eVar.f21608m != eVar.f21609n.getHeight()) {
                eVar.f21607l = eVar.f21609n.getWidth();
                eVar.f21608m = eVar.f21609n.getHeight();
                eVar.e(0);
            } else if (eVar.f21617v != 0) {
                if (eVar.f21610o) {
                    int i9 = eVar.f21607l;
                    int i10 = eVar.f21600d;
                    int i11 = i9 - i10;
                    int i12 = 0 - (0 / 2);
                    StateListDrawable stateListDrawable = eVar.f21598b;
                    stateListDrawable.setBounds(0, 0, i10, 0);
                    int i13 = eVar.f21608m;
                    Drawable drawable = eVar.f21599c;
                    drawable.setBounds(0, 0, eVar.f21601e, i13);
                    RecyclerView recyclerView = eVar.f21609n;
                    Field field = H.f3262a;
                    if (recyclerView.getLayoutDirection() == 1) {
                        drawable.draw(canvas);
                        canvas.translate((float) i10, (float) i12);
                        canvas.scale(-1.0f, 1.0f);
                        stateListDrawable.draw(canvas);
                        canvas.scale(1.0f, 1.0f);
                        canvas.translate((float) (-i10), (float) (-i12));
                    } else {
                        canvas.translate((float) i11, 0.0f);
                        drawable.draw(canvas);
                        canvas.translate(0.0f, (float) i12);
                        stateListDrawable.draw(canvas);
                        canvas.translate((float) (-i11), (float) (-i12));
                    }
                }
                if (eVar.f21611p) {
                    int i14 = eVar.f21608m;
                    int i15 = eVar.f21604h;
                    int i16 = i14 - i15;
                    int i17 = 0 - (0 / 2);
                    StateListDrawable stateListDrawable2 = eVar.f21602f;
                    stateListDrawable2.setBounds(0, 0, 0, i15);
                    int i18 = eVar.f21607l;
                    Drawable drawable2 = eVar.f21603g;
                    drawable2.setBounds(0, 0, i18, eVar.f21605i);
                    canvas.translate(0.0f, (float) i16);
                    drawable2.draw(canvas);
                    canvas.translate((float) i17, 0.0f);
                    stateListDrawable2.draw(canvas);
                    canvas.translate((float) (-i17), (float) (-i16));
                }
            }
        }
        EdgeEffect edgeEffect = this.f8321Q;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z3 = false;
        } else {
            int save = canvas.save();
            if (this.f8352w) {
                i7 = getPaddingBottom();
            } else {
                i7 = 0;
            }
            canvas.rotate(270.0f);
            canvas.translate((float) ((-getHeight()) + i7), 0.0f);
            EdgeEffect edgeEffect2 = this.f8321Q;
            if (edgeEffect2 == null || !edgeEffect2.draw(canvas)) {
                z3 = false;
            } else {
                z3 = true;
            }
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect3 = this.f8322R;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.f8352w) {
                canvas.translate((float) getPaddingLeft(), (float) getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f8322R;
            if (edgeEffect4 == null || !edgeEffect4.draw(canvas)) {
                z7 = false;
            } else {
                z7 = true;
            }
            z3 |= z7;
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.f8323S;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            if (this.f8352w) {
                i6 = getPaddingTop();
            } else {
                i6 = 0;
            }
            canvas.rotate(90.0f);
            canvas.translate((float) (-i6), (float) (-width));
            EdgeEffect edgeEffect6 = this.f8323S;
            if (edgeEffect6 == null || !edgeEffect6.draw(canvas)) {
                z6 = false;
            } else {
                z6 = true;
            }
            z3 |= z6;
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.f8324T;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f8352w) {
                canvas.translate((float) (getPaddingRight() + (-getWidth())), (float) (getPaddingBottom() + (-getHeight())));
            } else {
                canvas.translate((float) (-getWidth()), (float) (-getHeight()));
            }
            EdgeEffect edgeEffect8 = this.f8324T;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z9 = true;
            }
            z3 |= z9;
            canvas.restoreToCount(save4);
        }
        if (z3 || this.U == null || arrayList.size() <= 0 || !this.U.b()) {
            z8 = z3;
        }
        if (z8) {
            Field field2 = H.f3262a;
            postInvalidateOnAnimation();
        }
    }

    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void e(int i6, int i7) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        Field field = H.f3262a;
        setMeasuredDimension(q.e(i6, paddingRight, getMinimumWidth()), q.e(i7, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public final boolean f(int i6, int i7, int i8, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i6, i7, i8, iArr, iArr2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00c2, code lost:
        if (r4 > 0) goto L_0x00f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00e0, code lost:
        if (r7 > 0) goto L_0x00f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x00e3, code lost:
        if (r4 < 0) goto L_0x00f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00e6, code lost:
        if (r7 < 0) goto L_0x00f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x00ee, code lost:
        if ((r7 * r1) < 0) goto L_0x00f9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x00f6, code lost:
        if ((r7 * r1) > 0) goto L_0x00f9;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View focusSearch(android.view.View r13, int r14) {
        /*
            r12 = this;
            u0.q r0 = r12.f8357z
            r0.getClass()
            android.view.FocusFinder r0 = android.view.FocusFinder.getInstance()
            android.view.View r0 = r0.findNextFocus(r12, r13, r14)
            if (r0 == 0) goto L_0x0025
            boolean r1 = r0.hasFocusable()
            if (r1 != 0) goto L_0x0025
            android.view.View r1 = r12.getFocusedChild()
            if (r1 != 0) goto L_0x0020
            android.view.View r13 = super.focusSearch(r13, r14)
            return r13
        L_0x0020:
            r14 = 0
            r12.o(r0, r14)
            return r13
        L_0x0025:
            if (r0 == 0) goto L_0x00f9
            if (r0 != r12) goto L_0x002b
            goto L_0x00f9
        L_0x002b:
            android.view.View r1 = r12.i(r0)
            if (r1 != 0) goto L_0x0033
            goto L_0x00f9
        L_0x0033:
            if (r13 != 0) goto L_0x0037
            goto L_0x00f8
        L_0x0037:
            android.view.View r1 = r12.i(r13)
            if (r1 != 0) goto L_0x003f
            goto L_0x00f8
        L_0x003f:
            int r1 = r13.getWidth()
            int r2 = r13.getHeight()
            android.graphics.Rect r3 = r12.f8354x
            r4 = 0
            r3.set(r4, r4, r1, r2)
            int r1 = r0.getWidth()
            int r2 = r0.getHeight()
            android.graphics.Rect r5 = r12.f8356y
            r5.set(r4, r4, r1, r2)
            r12.offsetDescendantRectToMyCoords(r13, r3)
            r12.offsetDescendantRectToMyCoords(r0, r5)
            u0.q r1 = r12.f8357z
            androidx.recyclerview.widget.RecyclerView r1 = r1.f21644b
            java.lang.reflect.Field r2 = N.H.f3262a
            int r1 = r1.getLayoutDirection()
            r2 = 1
            r6 = -1
            if (r1 != r2) goto L_0x0070
            r1 = r6
            goto L_0x0071
        L_0x0070:
            r1 = r2
        L_0x0071:
            int r7 = r3.left
            int r8 = r5.left
            if (r7 < r8) goto L_0x007b
            int r9 = r3.right
            if (r9 > r8) goto L_0x0083
        L_0x007b:
            int r9 = r3.right
            int r10 = r5.right
            if (r9 >= r10) goto L_0x0083
            r7 = r2
            goto L_0x0090
        L_0x0083:
            int r9 = r3.right
            int r10 = r5.right
            if (r9 > r10) goto L_0x008b
            if (r7 < r10) goto L_0x008f
        L_0x008b:
            if (r7 <= r8) goto L_0x008f
            r7 = r6
            goto L_0x0090
        L_0x008f:
            r7 = r4
        L_0x0090:
            int r8 = r3.top
            int r9 = r5.top
            if (r8 < r9) goto L_0x009a
            int r10 = r3.bottom
            if (r10 > r9) goto L_0x00a2
        L_0x009a:
            int r10 = r3.bottom
            int r11 = r5.bottom
            if (r10 >= r11) goto L_0x00a2
            r4 = r2
            goto L_0x00ad
        L_0x00a2:
            int r3 = r3.bottom
            int r5 = r5.bottom
            if (r3 > r5) goto L_0x00aa
            if (r8 < r5) goto L_0x00ad
        L_0x00aa:
            if (r8 <= r9) goto L_0x00ad
            r4 = r6
        L_0x00ad:
            if (r14 == r2) goto L_0x00f1
            r2 = 2
            if (r14 == r2) goto L_0x00e9
            r1 = 17
            if (r14 == r1) goto L_0x00e6
            r1 = 33
            if (r14 == r1) goto L_0x00e3
            r1 = 66
            if (r14 == r1) goto L_0x00e0
            r1 = 130(0x82, float:1.82E-43)
            if (r14 != r1) goto L_0x00c5
            if (r4 <= 0) goto L_0x00f9
            goto L_0x00f8
        L_0x00c5:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid direction: "
            r0.<init>(r1)
            r0.append(r14)
            java.lang.String r14 = r12.h()
            r0.append(r14)
            java.lang.String r14 = r0.toString()
            r13.<init>(r14)
            throw r13
        L_0x00e0:
            if (r7 <= 0) goto L_0x00f9
            goto L_0x00f8
        L_0x00e3:
            if (r4 >= 0) goto L_0x00f9
            goto L_0x00f8
        L_0x00e6:
            if (r7 >= 0) goto L_0x00f9
            goto L_0x00f8
        L_0x00e9:
            if (r4 > 0) goto L_0x00f8
            if (r4 != 0) goto L_0x00f9
            int r7 = r7 * r1
            if (r7 < 0) goto L_0x00f9
            goto L_0x00f8
        L_0x00f1:
            if (r4 < 0) goto L_0x00f8
            if (r4 != 0) goto L_0x00f9
            int r7 = r7 * r1
            if (r7 > 0) goto L_0x00f9
        L_0x00f8:
            return r0
        L_0x00f9:
            android.view.View r13 = super.focusSearch(r13, r14)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.focusSearch(android.view.View, int):android.view.View");
    }

    public final boolean g(int[] iArr, int i6) {
        return getScrollingChildHelper().d(0, 0, 0, 0, iArr, i6, (int[]) null);
    }

    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        q qVar = this.f8357z;
        if (qVar != null) {
            return qVar.l();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + h());
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        q qVar = this.f8357z;
        if (qVar != null) {
            return qVar.m(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + h());
    }

    public m getAdapter() {
        return null;
    }

    public int getBaseline() {
        q qVar = this.f8357z;
        if (qVar == null) {
            return super.getBaseline();
        }
        qVar.getClass();
        return -1;
    }

    public final int getChildDrawingOrder(int i6, int i7) {
        return super.getChildDrawingOrder(i6, i7);
    }

    public boolean getClipToPadding() {
        return this.f8352w;
    }

    public C2671C getCompatAccessibilityDelegate() {
        return this.f8343r0;
    }

    public o getEdgeEffectFactory() {
        return this.f8320P;
    }

    public p getItemAnimator() {
        return this.U;
    }

    public int getItemDecorationCount() {
        return this.f8307A.size();
    }

    public q getLayoutManager() {
        return this.f8357z;
    }

    public int getMaxFlingVelocity() {
        return this.f8334h0;
    }

    public int getMinFlingVelocity() {
        return this.f8333g0;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public s getOnFlingListener() {
        return null;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.k0;
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [u0.v, java.lang.Object] */
    public v getRecycledViewPool() {
        Gm gm = this.f8342r;
        if (((v) gm.f9782e) == null) {
            ? obj = new Object();
            obj.f21652a = new SparseArray();
            obj.f21653b = 0;
            gm.f9782e = obj;
        }
        return (v) gm.f9782e;
    }

    public int getScrollState() {
        return this.f8325V;
    }

    public final String h() {
        return " " + super.toString() + ", adapter:null, layout:" + this.f8357z + ", context:" + getContext();
    }

    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    public final View i(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = (View) parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public final boolean isAttachedToWindow() {
        return this.f8310D;
    }

    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f3324d;
    }

    public final boolean k() {
        return getScrollingChildHelper().f(1);
    }

    public final boolean l() {
        if (!this.f8311F || this.f8316L || ((ArrayList) this.f8346t.f6798t).size() > 0) {
            return true;
        }
        return false;
    }

    public final void m() {
        int s6 = this.f8348u.s();
        for (int i6 = 0; i6 < s6; i6++) {
            ((r) this.f8348u.r(i6).getLayoutParams()).f21651b = true;
        }
        ArrayList arrayList = (ArrayList) this.f8342r.f9781d;
        if (arrayList.size() > 0) {
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
    }

    public final void n(MotionEvent motionEvent) {
        int i6;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f8326W) {
            if (actionIndex == 0) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            this.f8326W = motionEvent.getPointerId(i6);
            int x6 = (int) (motionEvent.getX(i6) + 0.5f);
            this.f8330d0 = x6;
            this.f8328b0 = x6;
            int y2 = (int) (motionEvent.getY(i6) + 0.5f);
            this.f8331e0 = y2;
            this.f8329c0 = y2;
        }
    }

    public final void o(View view, View view2) {
        View view3;
        boolean z3;
        if (view2 != null) {
            view3 = view2;
        } else {
            view3 = view;
        }
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.f8354x;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof r) {
            r rVar = (r) layoutParams;
            if (!rVar.f21651b) {
                int i6 = rect.left;
                Rect rect2 = rVar.f21650a;
                rect.left = i6 - rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        q qVar = this.f8357z;
        boolean z6 = !this.f8311F;
        if (view2 == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        qVar.G(this, view, this.f8354x, z6, z3);
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [u0.g, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0053, code lost:
        if (r1 >= 30.0f) goto L_0x0058;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            r0 = 0
            r5.f8318N = r0
            r1 = 1
            r5.f8310D = r1
            boolean r2 = r5.f8311F
            if (r2 == 0) goto L_0x0014
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L_0x0014
            r0 = r1
        L_0x0014:
            r5.f8311F = r0
            u0.q r0 = r5.f8357z
            if (r0 == 0) goto L_0x001c
            r0.f21647e = r1
        L_0x001c:
            java.lang.ThreadLocal r0 = u0.C2681g.f21624v
            java.lang.Object r1 = r0.get()
            u0.g r1 = (u0.C2681g) r1
            r5.f8338m0 = r1
            if (r1 != 0) goto L_0x0064
            u0.g r1 = new u0.g
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f21626r = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f21629u = r2
            r5.f8338m0 = r1
            java.lang.reflect.Field r1 = N.H.f3262a
            android.view.Display r1 = r5.getDisplay()
            boolean r2 = r5.isInEditMode()
            if (r2 != 0) goto L_0x0056
            if (r1 == 0) goto L_0x0056
            float r1 = r1.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L_0x0056
            goto L_0x0058
        L_0x0056:
            r1 = 1114636288(0x42700000, float:60.0)
        L_0x0058:
            u0.g r2 = r5.f8338m0
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.f21628t = r3
            r0.set(r2)
        L_0x0064:
            u0.g r0 = r5.f8338m0
            java.util.ArrayList r0 = r0.f21626r
            r0.add(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    public final void onDetachedFromWindow() {
        Object obj;
        super.onDetachedFromWindow();
        p pVar = this.U;
        if (pVar != null) {
            pVar.a();
        }
        setScrollState(0);
        C2669A a6 = this.f8337l0;
        a6.f21566x.removeCallbacks(a6);
        a6.f21562t.abortAnimation();
        this.f8310D = false;
        q qVar = this.f8357z;
        if (qVar != null) {
            qVar.f21647e = false;
            qVar.z(this);
        }
        this.f8353w0.clear();
        removeCallbacks(this.f8355x0);
        this.f8350v.getClass();
        do {
            b bVar = u0.H.f21583a;
            int i6 = bVar.f2839b;
            obj = null;
            if (i6 > 0) {
                int i7 = i6 - 1;
                Object[] objArr = bVar.f2838a;
                Object obj2 = objArr[i7];
                h.c("null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool", obj2);
                objArr[i7] = null;
                bVar.f2839b--;
                obj = obj2;
                continue;
            }
        } while (obj != null);
        C2681g gVar = this.f8338m0;
        if (gVar != null) {
            gVar.f21626r.remove(this);
            this.f8338m0 = null;
        }
    }

    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.f8307A;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((C2679e) arrayList.get(i6)).getClass();
        }
    }

    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f6;
        float f7;
        if (this.f8357z != null && !this.f8313H && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                if (this.f8357z.c()) {
                    f7 = -motionEvent.getAxisValue(9);
                } else {
                    f7 = 0.0f;
                }
                if (this.f8357z.b()) {
                    f6 = motionEvent.getAxisValue(10);
                    if (!(f7 == 0.0f && f6 == 0.0f)) {
                        q((int) (f6 * this.f8335i0), (int) (f7 * this.f8336j0), motionEvent);
                    }
                }
            } else {
                if ((motionEvent.getSource() & 4194304) != 0) {
                    float axisValue = motionEvent.getAxisValue(26);
                    if (this.f8357z.c()) {
                        f7 = -axisValue;
                    } else if (this.f8357z.b()) {
                        f6 = axisValue;
                        f7 = 0.0f;
                        q((int) (f6 * this.f8335i0), (int) (f7 * this.f8336j0), motionEvent);
                    }
                }
                f7 = 0.0f;
                f6 = 0.0f;
                q((int) (f6 * this.f8335i0), (int) (f7 * this.f8336j0), motionEvent);
            }
            f6 = 0.0f;
            q((int) (f6 * this.f8335i0), (int) (f7 * this.f8336j0), motionEvent);
        }
        return false;
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z3;
        if (!this.f8313H) {
            int action = motionEvent.getAction();
            if (action == 3 || action == 0) {
                this.f8309C = null;
            }
            ArrayList arrayList = this.f8308B;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                C2679e eVar = (C2679e) arrayList.get(i6);
                if (!eVar.c(motionEvent) || action == 3) {
                    i6++;
                } else {
                    this.f8309C = eVar;
                    p();
                    setScrollState(0);
                    return true;
                }
            }
            q qVar = this.f8357z;
            if (qVar != null) {
                boolean b6 = qVar.b();
                boolean c2 = this.f8357z.c();
                if (this.f8327a0 == null) {
                    this.f8327a0 = VelocityTracker.obtain();
                }
                this.f8327a0.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    if (this.I) {
                        this.I = false;
                    }
                    this.f8326W = motionEvent.getPointerId(0);
                    int x6 = (int) (motionEvent.getX() + 0.5f);
                    this.f8330d0 = x6;
                    this.f8328b0 = x6;
                    int y2 = (int) (motionEvent.getY() + 0.5f);
                    this.f8331e0 = y2;
                    this.f8329c0 = y2;
                    if (this.f8325V == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                    }
                    int[] iArr = this.f8351v0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    if (c2) {
                        b6 |= true;
                    }
                    getScrollingChildHelper().g(b6 ? 1 : 0, 0);
                } else if (actionMasked == 1) {
                    this.f8327a0.clear();
                    s(0);
                } else if (actionMasked == 2) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f8326W);
                    if (findPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f8326W + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x7 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                    int y6 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                    if (this.f8325V != 1) {
                        int i7 = x7 - this.f8328b0;
                        int i8 = y6 - this.f8329c0;
                        if (!b6 || Math.abs(i7) <= this.f8332f0) {
                            z3 = false;
                        } else {
                            this.f8330d0 = x7;
                            z3 = true;
                        }
                        if (c2 && Math.abs(i8) > this.f8332f0) {
                            this.f8331e0 = y6;
                            z3 = true;
                        }
                        if (z3) {
                            setScrollState(1);
                        }
                    }
                } else if (actionMasked == 3) {
                    p();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.f8326W = motionEvent.getPointerId(actionIndex);
                    int x8 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.f8330d0 = x8;
                    this.f8328b0 = x8;
                    int y7 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.f8331e0 = y7;
                    this.f8329c0 = y7;
                } else if (actionMasked == 6) {
                    n(motionEvent);
                }
                if (this.f8325V == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void onLayout(boolean z3, int i6, int i7, int i8, int i9) {
        int i10 = g.f2383a;
        Trace.beginSection("RV OnLayout");
        Log.e("RecyclerView", "No adapter attached; skipping layout");
        Trace.endSection();
        this.f8311F = true;
    }

    public final void onMeasure(int i6, int i7) {
        q qVar = this.f8357z;
        if (qVar == null) {
            e(i6, i7);
        } else if (qVar.y()) {
            View.MeasureSpec.getMode(i6);
            View.MeasureSpec.getMode(i7);
            this.f8357z.f21644b.e(i6, i7);
        } else if (this.E) {
            this.f8357z.f21644b.e(i6, i7);
        } else {
            y yVar = this.f8339o0;
            if (yVar.f21659e) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            yVar.getClass();
            this.f8312G++;
            this.f8357z.f21644b.e(i6, i7);
            if (this.f8312G < 1) {
                this.f8312G = 1;
            }
            this.f8312G--;
            yVar.f21657c = false;
        }
    }

    public final boolean onRequestFocusInDescendants(int i6, Rect rect) {
        if (this.f8318N > 0) {
            return false;
        }
        return super.onRequestFocusInDescendants(i6, rect);
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof x)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        x xVar = (x) parcelable;
        this.f8344s = xVar;
        super.onRestoreInstanceState(xVar.f5450r);
        q qVar = this.f8357z;
        if (qVar != null && (parcelable2 = this.f8344s.f21654t) != null) {
            qVar.B(parcelable2);
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [u0.x, android.os.Parcelable, S.c] */
    public final Parcelable onSaveInstanceState() {
        ? cVar = new c(super.onSaveInstanceState());
        x xVar = this.f8344s;
        if (xVar != null) {
            cVar.f21654t = xVar.f21654t;
            return cVar;
        }
        q qVar = this.f8357z;
        if (qVar != null) {
            cVar.f21654t = qVar.C();
            return cVar;
        }
        cVar.f21654t = null;
        return cVar;
    }

    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        if (i6 != i8 || i7 != i9) {
            this.f8324T = null;
            this.f8322R = null;
            this.f8323S = null;
            this.f8321Q = null;
        }
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float f6;
        float f7;
        boolean z3;
        int i6;
        int i7;
        int i8;
        boolean z6;
        int i9;
        int i10;
        MotionEvent motionEvent2 = motionEvent;
        int i11 = 0;
        if (!this.f8313H && !this.I) {
            int action = motionEvent2.getAction();
            C2679e eVar = this.f8309C;
            if (eVar != null) {
                if (action == 0) {
                    this.f8309C = null;
                } else {
                    if (eVar.f21612q != 0) {
                        if (motionEvent2.getAction() == 0) {
                            boolean b6 = eVar.b(motionEvent2.getX(), motionEvent2.getY());
                            boolean a6 = eVar.a(motionEvent2.getX(), motionEvent2.getY());
                            if (b6 || a6) {
                                if (a6) {
                                    eVar.f21613r = 1;
                                    eVar.f21606k = (float) ((int) motionEvent2.getX());
                                } else if (b6) {
                                    eVar.f21613r = 2;
                                    eVar.j = (float) ((int) motionEvent2.getY());
                                }
                                eVar.e(2);
                            }
                        } else if (motionEvent2.getAction() == 1 && eVar.f21612q == 2) {
                            eVar.j = 0.0f;
                            eVar.f21606k = 0.0f;
                            eVar.e(1);
                            eVar.f21613r = 0;
                        } else if (motionEvent2.getAction() == 2 && eVar.f21612q == 2) {
                            eVar.f();
                            int i12 = eVar.f21613r;
                            int i13 = eVar.f21597a;
                            if (i12 == 1) {
                                float x6 = motionEvent2.getX();
                                int[] iArr = eVar.f21615t;
                                iArr[0] = i13;
                                int i14 = eVar.f21607l - i13;
                                iArr[1] = i14;
                                float max = Math.max((float) i13, Math.min((float) i14, x6));
                                if (Math.abs(((float) 0) - max) >= 2.0f) {
                                    float f8 = eVar.f21606k;
                                    int computeHorizontalScrollRange = eVar.f21609n.computeHorizontalScrollRange();
                                    eVar.f21609n.computeHorizontalScrollOffset();
                                    int d6 = C2679e.d(f8, max, iArr, computeHorizontalScrollRange, 0, eVar.f21607l);
                                    if (d6 != 0) {
                                        eVar.f21609n.scrollBy(d6, 0);
                                    }
                                    eVar.f21606k = max;
                                }
                            }
                            if (eVar.f21613r == 2) {
                                float y2 = motionEvent2.getY();
                                int[] iArr2 = eVar.f21614s;
                                iArr2[0] = i13;
                                int i15 = eVar.f21608m - i13;
                                iArr2[1] = i15;
                                float max2 = Math.max((float) i13, Math.min((float) i15, y2));
                                if (Math.abs(((float) 0) - max2) >= 2.0f) {
                                    float f9 = eVar.j;
                                    int computeVerticalScrollRange = eVar.f21609n.computeVerticalScrollRange();
                                    eVar.f21609n.computeVerticalScrollOffset();
                                    int d7 = C2679e.d(f9, max2, iArr2, computeVerticalScrollRange, 0, eVar.f21608m);
                                    if (d7 != 0) {
                                        eVar.f21609n.scrollBy(0, d7);
                                    }
                                    eVar.j = max2;
                                }
                            }
                        }
                    }
                    if (action == 3 || action == 1) {
                        this.f8309C = null;
                    }
                    p();
                    setScrollState(0);
                    return true;
                }
            }
            if (action != 0) {
                ArrayList arrayList = this.f8308B;
                int size = arrayList.size();
                for (int i16 = 0; i16 < size; i16++) {
                    C2679e eVar2 = (C2679e) arrayList.get(i16);
                    if (eVar2.c(motionEvent2)) {
                        this.f8309C = eVar2;
                        p();
                        setScrollState(0);
                        return true;
                    }
                }
            }
            q qVar = this.f8357z;
            if (qVar != null) {
                boolean b7 = qVar.b();
                boolean c2 = this.f8357z.c();
                if (this.f8327a0 == null) {
                    this.f8327a0 = VelocityTracker.obtain();
                }
                MotionEvent obtain = MotionEvent.obtain(motionEvent2);
                int actionMasked = motionEvent2.getActionMasked();
                int actionIndex = motionEvent2.getActionIndex();
                int[] iArr3 = this.f8351v0;
                if (actionMasked == 0) {
                    iArr3[1] = 0;
                    iArr3[0] = 0;
                }
                obtain.offsetLocation((float) iArr3[0], (float) iArr3[1]);
                if (actionMasked == 0) {
                    this.f8326W = motionEvent2.getPointerId(0);
                    int x7 = (int) (motionEvent2.getX() + 0.5f);
                    this.f8330d0 = x7;
                    this.f8328b0 = x7;
                    int y6 = (int) (motionEvent2.getY() + 0.5f);
                    this.f8331e0 = y6;
                    this.f8329c0 = y6;
                    if (c2) {
                        b7 |= true;
                    }
                    getScrollingChildHelper().g(b7 ? 1 : 0, 0);
                } else if (actionMasked == 1) {
                    this.f8327a0.addMovement(obtain);
                    VelocityTracker velocityTracker = this.f8327a0;
                    int i17 = this.f8334h0;
                    velocityTracker.computeCurrentVelocity(1000, (float) i17);
                    if (b7) {
                        f6 = -this.f8327a0.getXVelocity(this.f8326W);
                    } else {
                        f6 = 0.0f;
                    }
                    if (c2) {
                        f7 = -this.f8327a0.getYVelocity(this.f8326W);
                    } else {
                        f7 = 0.0f;
                    }
                    if (!(f6 == 0.0f && f7 == 0.0f)) {
                        int i18 = (int) f6;
                        int i19 = (int) f7;
                        q qVar2 = this.f8357z;
                        if (qVar2 == null) {
                            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                        } else if (!this.f8313H) {
                            boolean b8 = qVar2.b();
                            boolean c6 = this.f8357z.c();
                            int i20 = this.f8333g0;
                            if (!b8 || Math.abs(i18) < i20) {
                                i18 = 0;
                            }
                            if (!c6 || Math.abs(i19) < i20) {
                                i19 = 0;
                            }
                            if (!(i18 == 0 && i19 == 0)) {
                                float f10 = (float) i18;
                                float f11 = (float) i19;
                                if (!dispatchNestedPreFling(f10, f11)) {
                                    if (b8 || c6) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    dispatchNestedFling(f10, f11, z3);
                                    if (z3) {
                                        if (c6) {
                                            b8 |= true;
                                        }
                                        getScrollingChildHelper().g(b8 ? 1 : 0, 1);
                                        int i21 = -i17;
                                        int max3 = Math.max(i21, Math.min(i18, i17));
                                        int max4 = Math.max(i21, Math.min(i19, i17));
                                        C2669A a7 = this.f8337l0;
                                        a7.f21566x.setScrollState(2);
                                        a7.f21561s = 0;
                                        a7.f21560r = 0;
                                        a7.f21562t.fling(0, 0, max3, max4, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                        a7.a();
                                        p();
                                        obtain.recycle();
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                    setScrollState(0);
                    p();
                    obtain.recycle();
                    return true;
                } else if (actionMasked == 2) {
                    int findPointerIndex = motionEvent2.findPointerIndex(this.f8326W);
                    if (findPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f8326W + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x8 = (int) (motionEvent2.getX(findPointerIndex) + 0.5f);
                    int y7 = (int) (motionEvent2.getY(findPointerIndex) + 0.5f);
                    int i22 = this.f8330d0 - x8;
                    int i23 = this.f8331e0 - y7;
                    boolean f12 = f(i22, i23, 0, this.f8349u0, this.f8347t0);
                    int[] iArr4 = this.f8347t0;
                    if (f12) {
                        int[] iArr5 = this.f8349u0;
                        i22 -= iArr5[0];
                        i23 -= iArr5[1];
                        obtain.offsetLocation((float) iArr4[0], (float) iArr4[1]);
                        iArr3[0] = iArr3[0] + iArr4[0];
                        iArr3[1] = iArr3[1] + iArr4[1];
                    }
                    if (this.f8325V != 1) {
                        if (!b7 || Math.abs(i7) <= (i10 = this.f8332f0)) {
                            z6 = false;
                        } else {
                            if (i7 > 0) {
                                i7 -= i10;
                            } else {
                                i7 += i10;
                            }
                            z6 = true;
                        }
                        if (c2 && Math.abs(i6) > (i9 = this.f8332f0)) {
                            if (i6 > 0) {
                                i6 -= i9;
                            } else {
                                i6 += i9;
                            }
                            z6 = true;
                        }
                        if (z6) {
                            setScrollState(1);
                        }
                    }
                    if (this.f8325V == 1) {
                        this.f8330d0 = x8 - iArr4[0];
                        this.f8331e0 = y7 - iArr4[1];
                        if (b7) {
                            i8 = i7;
                        } else {
                            i8 = 0;
                        }
                        if (c2) {
                            i11 = i6;
                        }
                        q(i8, i11, obtain);
                        C2681g gVar = this.f8338m0;
                        if (!(gVar == null || (i7 == 0 && i6 == 0))) {
                            gVar.a(this, i7, i6);
                        }
                    }
                } else if (actionMasked == 3) {
                    p();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.f8326W = motionEvent2.getPointerId(actionIndex);
                    int x9 = (int) (motionEvent2.getX(actionIndex) + 0.5f);
                    this.f8330d0 = x9;
                    this.f8328b0 = x9;
                    int y8 = (int) (motionEvent2.getY(actionIndex) + 0.5f);
                    this.f8331e0 = y8;
                    this.f8329c0 = y8;
                } else if (actionMasked == 6) {
                    n(motionEvent);
                }
                this.f8327a0.addMovement(obtain);
                obtain.recycle();
                return true;
            }
        }
        return false;
    }

    public final void p() {
        VelocityTracker velocityTracker = this.f8327a0;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean z3 = false;
        s(0);
        EdgeEffect edgeEffect = this.f8321Q;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z3 = this.f8321Q.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f8322R;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z3 |= this.f8322R.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f8323S;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z3 |= this.f8323S.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f8324T;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z3 |= this.f8324T.isFinished();
        }
        if (z3) {
            Field field = H.f3262a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x011a  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0171  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void q(int r11, int r12, android.view.MotionEvent r13) {
        /*
            r10 = this;
            r10.d()
            java.util.ArrayList r0 = r10.f8307A
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x000e
            r10.invalidate()
        L_0x000e:
            int[] r0 = r10.f8347t0
            r1 = 0
            boolean r2 = r10.g(r0, r1)
            r3 = 1
            if (r2 == 0) goto L_0x003f
            int r11 = r10.f8330d0
            r12 = r0[r1]
            int r11 = r11 - r12
            r10.f8330d0 = r11
            int r11 = r10.f8331e0
            r2 = r0[r3]
            int r11 = r11 - r2
            r10.f8331e0 = r11
            if (r13 == 0) goto L_0x002d
            float r11 = (float) r12
            float r12 = (float) r2
            r13.offsetLocation(r11, r12)
        L_0x002d:
            int[] r11 = r10.f8351v0
            r12 = r11[r1]
            r13 = r0[r1]
            int r12 = r12 + r13
            r11[r1] = r12
            r12 = r11[r3]
            r13 = r0[r3]
            int r12 = r12 + r13
            r11[r3] = r12
            goto L_0x01de
        L_0x003f:
            int r0 = r10.getOverScrollMode()
            r2 = 2
            if (r0 == r2) goto L_0x01de
            if (r13 == 0) goto L_0x01db
            int r0 = r13.getSource()
            r2 = 8194(0x2002, float:1.1482E-41)
            r0 = r0 & r2
            if (r0 != r2) goto L_0x0053
            goto L_0x01db
        L_0x0053:
            float r0 = r13.getX()
            float r2 = (float) r1
            float r13 = r13.getY()
            r4 = 0
            int r5 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r6 = 1065353216(0x3f800000, float:1.0)
            if (r5 >= 0) goto L_0x00bd
            android.widget.EdgeEffect r1 = r10.f8321Q
            if (r1 == 0) goto L_0x0068
            goto L_0x00a7
        L_0x0068:
            u0.o r1 = r10.f8320P
            r1.getClass()
            android.widget.EdgeEffect r1 = new android.widget.EdgeEffect
            android.content.Context r7 = r10.getContext()
            r1.<init>(r7)
            r10.f8321Q = r1
            boolean r7 = r10.f8352w
            if (r7 == 0) goto L_0x009c
            int r7 = r10.getMeasuredHeight()
            int r8 = r10.getPaddingTop()
            int r7 = r7 - r8
            int r8 = r10.getPaddingBottom()
            int r7 = r7 - r8
            int r8 = r10.getMeasuredWidth()
            int r9 = r10.getPaddingLeft()
            int r8 = r8 - r9
            int r9 = r10.getPaddingRight()
            int r8 = r8 - r9
            r1.setSize(r7, r8)
            goto L_0x00a7
        L_0x009c:
            int r7 = r10.getMeasuredHeight()
            int r8 = r10.getMeasuredWidth()
            r1.setSize(r7, r8)
        L_0x00a7:
            android.widget.EdgeEffect r1 = r10.f8321Q
            float r7 = -r2
            int r8 = r10.getWidth()
            float r8 = (float) r8
            float r7 = r7 / r8
            int r8 = r10.getHeight()
            float r8 = (float) r8
            float r13 = r13 / r8
            float r13 = r6 - r13
            Q.b.a(r1, r7, r13)
        L_0x00bb:
            r1 = r3
            goto L_0x0118
        L_0x00bd:
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 <= 0) goto L_0x0118
            android.widget.EdgeEffect r1 = r10.f8323S
            if (r1 == 0) goto L_0x00c6
            goto L_0x0105
        L_0x00c6:
            u0.o r1 = r10.f8320P
            r1.getClass()
            android.widget.EdgeEffect r1 = new android.widget.EdgeEffect
            android.content.Context r7 = r10.getContext()
            r1.<init>(r7)
            r10.f8323S = r1
            boolean r7 = r10.f8352w
            if (r7 == 0) goto L_0x00fa
            int r7 = r10.getMeasuredHeight()
            int r8 = r10.getPaddingTop()
            int r7 = r7 - r8
            int r8 = r10.getPaddingBottom()
            int r7 = r7 - r8
            int r8 = r10.getMeasuredWidth()
            int r9 = r10.getPaddingLeft()
            int r8 = r8 - r9
            int r9 = r10.getPaddingRight()
            int r8 = r8 - r9
            r1.setSize(r7, r8)
            goto L_0x0105
        L_0x00fa:
            int r7 = r10.getMeasuredHeight()
            int r8 = r10.getMeasuredWidth()
            r1.setSize(r7, r8)
        L_0x0105:
            android.widget.EdgeEffect r1 = r10.f8323S
            int r7 = r10.getWidth()
            float r7 = (float) r7
            float r7 = r2 / r7
            int r8 = r10.getHeight()
            float r8 = (float) r8
            float r13 = r13 / r8
            Q.b.a(r1, r7, r13)
            goto L_0x00bb
        L_0x0118:
            if (r5 >= 0) goto L_0x0171
            android.widget.EdgeEffect r13 = r10.f8322R
            if (r13 == 0) goto L_0x011f
            goto L_0x015e
        L_0x011f:
            u0.o r13 = r10.f8320P
            r13.getClass()
            android.widget.EdgeEffect r13 = new android.widget.EdgeEffect
            android.content.Context r1 = r10.getContext()
            r13.<init>(r1)
            r10.f8322R = r13
            boolean r1 = r10.f8352w
            if (r1 == 0) goto L_0x0153
            int r1 = r10.getMeasuredWidth()
            int r5 = r10.getPaddingLeft()
            int r1 = r1 - r5
            int r5 = r10.getPaddingRight()
            int r1 = r1 - r5
            int r5 = r10.getMeasuredHeight()
            int r6 = r10.getPaddingTop()
            int r5 = r5 - r6
            int r6 = r10.getPaddingBottom()
            int r5 = r5 - r6
            r13.setSize(r1, r5)
            goto L_0x015e
        L_0x0153:
            int r1 = r10.getMeasuredWidth()
            int r5 = r10.getMeasuredHeight()
            r13.setSize(r1, r5)
        L_0x015e:
            android.widget.EdgeEffect r13 = r10.f8322R
            float r1 = -r2
            int r5 = r10.getHeight()
            float r5 = (float) r5
            float r1 = r1 / r5
            int r5 = r10.getWidth()
            float r5 = (float) r5
            float r0 = r0 / r5
            Q.b.a(r13, r1, r0)
            goto L_0x01ce
        L_0x0171:
            int r13 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r13 <= 0) goto L_0x01cd
            android.widget.EdgeEffect r13 = r10.f8324T
            if (r13 == 0) goto L_0x017a
            goto L_0x01b9
        L_0x017a:
            u0.o r13 = r10.f8320P
            r13.getClass()
            android.widget.EdgeEffect r13 = new android.widget.EdgeEffect
            android.content.Context r1 = r10.getContext()
            r13.<init>(r1)
            r10.f8324T = r13
            boolean r1 = r10.f8352w
            if (r1 == 0) goto L_0x01ae
            int r1 = r10.getMeasuredWidth()
            int r5 = r10.getPaddingLeft()
            int r1 = r1 - r5
            int r5 = r10.getPaddingRight()
            int r1 = r1 - r5
            int r5 = r10.getMeasuredHeight()
            int r7 = r10.getPaddingTop()
            int r5 = r5 - r7
            int r7 = r10.getPaddingBottom()
            int r5 = r5 - r7
            r13.setSize(r1, r5)
            goto L_0x01b9
        L_0x01ae:
            int r1 = r10.getMeasuredWidth()
            int r5 = r10.getMeasuredHeight()
            r13.setSize(r1, r5)
        L_0x01b9:
            android.widget.EdgeEffect r13 = r10.f8324T
            int r1 = r10.getHeight()
            float r1 = (float) r1
            float r1 = r2 / r1
            int r5 = r10.getWidth()
            float r5 = (float) r5
            float r0 = r0 / r5
            float r6 = r6 - r0
            Q.b.a(r13, r1, r6)
            goto L_0x01ce
        L_0x01cd:
            r3 = r1
        L_0x01ce:
            if (r3 != 0) goto L_0x01d6
            int r13 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r13 != 0) goto L_0x01d6
            if (r13 == 0) goto L_0x01db
        L_0x01d6:
            java.lang.reflect.Field r13 = N.H.f3262a
            r10.postInvalidateOnAnimation()
        L_0x01db:
            r10.c(r11, r12)
        L_0x01de:
            boolean r11 = r10.awakenScrollBars()
            if (r11 != 0) goto L_0x01e7
            r10.invalidate()
        L_0x01e7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.q(int, int, android.view.MotionEvent):void");
    }

    public final void r(int i6, int i7) {
        int i8;
        int i9;
        boolean z3;
        int i10;
        int i11;
        q qVar = this.f8357z;
        if (qVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (!this.f8313H) {
            if (!qVar.b()) {
                i8 = 0;
            } else {
                i8 = i6;
            }
            if (!this.f8357z.c()) {
                i9 = 0;
            } else {
                i9 = i7;
            }
            if (i8 != 0 || i9 != 0) {
                C2669A a6 = this.f8337l0;
                a6.getClass();
                int abs = Math.abs(i8);
                int abs2 = Math.abs(i9);
                if (abs > abs2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                int sqrt = (int) Math.sqrt((double) 0);
                int sqrt2 = (int) Math.sqrt((double) ((i9 * i9) + (i8 * i8)));
                RecyclerView recyclerView = a6.f21566x;
                if (z3) {
                    i10 = recyclerView.getWidth();
                } else {
                    i10 = recyclerView.getHeight();
                }
                int i12 = i10 / 2;
                float f6 = (float) i10;
                float f7 = (float) i12;
                float sin = (((float) Math.sin((double) ((Math.min(1.0f, (((float) sqrt2) * 1.0f) / f6) - 0.5f) * 0.47123894f))) * f7) + f7;
                if (sqrt > 0) {
                    i11 = Math.round(Math.abs(sin / ((float) sqrt)) * 1000.0f) * 4;
                } else {
                    if (!z3) {
                        abs = abs2;
                    }
                    i11 = (int) (((((float) abs) / f6) + 1.0f) * 300.0f);
                }
                int min = Math.min(i11, 2000);
                l lVar = f8304B0;
                if (a6.f21563u != lVar) {
                    a6.f21563u = lVar;
                    a6.f21562t = new OverScroller(recyclerView.getContext(), lVar);
                }
                recyclerView.setScrollState(2);
                a6.f21561s = 0;
                a6.f21560r = 0;
                a6.f21562t.startScroll(0, 0, i8, i9, min);
                a6.a();
            }
        }
    }

    public final void removeDetachedView(View view, boolean z3) {
        j(view);
        view.clearAnimation();
        j(view);
        super.removeDetachedView(view, z3);
    }

    public final void requestChildFocus(View view, View view2) {
        this.f8357z.getClass();
        if (this.f8318N <= 0 && view2 != null) {
            o(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z3) {
        return this.f8357z.G(this, view, rect, z3, false);
    }

    public final void requestDisallowInterceptTouchEvent(boolean z3) {
        ArrayList arrayList = this.f8308B;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((C2679e) arrayList.get(i6)).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z3);
    }

    public final void requestLayout() {
        if (this.f8312G == 0 && !this.f8313H) {
            super.requestLayout();
        }
    }

    public final void s(int i6) {
        getScrollingChildHelper().h(i6);
    }

    public final void scrollBy(int i6, int i7) {
        q qVar = this.f8357z;
        if (qVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (!this.f8313H) {
            boolean b6 = qVar.b();
            boolean c2 = this.f8357z.c();
            if (b6 || c2) {
                if (!b6) {
                    i6 = 0;
                }
                if (!c2) {
                    i7 = 0;
                }
                q(i6, i7, (MotionEvent) null);
            }
        }
    }

    public final void scrollTo(int i6, int i7) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        int i6;
        if (this.f8318N > 0) {
            int i7 = 0;
            if (accessibilityEvent != null) {
                i6 = accessibilityEvent.getContentChangeTypes();
            } else {
                i6 = 0;
            }
            if (i6 != 0) {
                i7 = i6;
            }
            this.f8314J |= i7;
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(C2671C c2) {
        this.f8343r0 = c2;
        H.e(this, c2);
    }

    /* JADX WARNING: type inference failed for: r4v11, types: [u0.v, java.lang.Object] */
    public void setAdapter(m mVar) {
        setLayoutFrozen(false);
        p pVar = this.U;
        if (pVar != null) {
            pVar.a();
        }
        q qVar = this.f8357z;
        Gm gm = this.f8342r;
        if (qVar != null) {
            qVar.E();
            this.f8357z.F(gm);
        }
        ((ArrayList) gm.f9780c).clear();
        ArrayList arrayList = (ArrayList) gm.f9781d;
        int size = arrayList.size() - 1;
        if (size < 0) {
            arrayList.clear();
            C0920b bVar = ((RecyclerView) gm.f9783f).n0;
            bVar.getClass();
            bVar.f13335c = 0;
            V v6 = this.f8346t;
            v6.A((ArrayList) v6.f6798t);
            v6.A((ArrayList) v6.f6799u);
            ((ArrayList) gm.f9780c).clear();
            ArrayList arrayList2 = (ArrayList) gm.f9781d;
            int size2 = arrayList2.size() - 1;
            if (size2 < 0) {
                arrayList2.clear();
                RecyclerView recyclerView = (RecyclerView) gm.f9783f;
                C0920b bVar2 = recyclerView.n0;
                bVar2.getClass();
                bVar2.f13335c = 0;
                if (((v) gm.f9782e) == null) {
                    ? obj = new Object();
                    obj.f21652a = new SparseArray();
                    obj.f21653b = 0;
                    gm.f9782e = obj;
                }
                v vVar = (v) gm.f9782e;
                if (vVar.f21653b == 0) {
                    SparseArray sparseArray = vVar.f21652a;
                    if (sparseArray.size() > 0) {
                        ((u) sparseArray.valueAt(0)).getClass();
                        throw null;
                    }
                }
                this.f8339o0.f21656b = true;
                this.f8317M = this.f8317M;
                this.f8316L = true;
                int s6 = this.f8348u.s();
                for (int i6 = 0; i6 < s6; i6++) {
                    j(this.f8348u.r(i6));
                }
                m();
                int size3 = arrayList2.size();
                int i7 = 0;
                while (i7 < size3) {
                    if (arrayList2.get(i7) == null) {
                        i7++;
                    } else {
                        throw new ClassCastException();
                    }
                }
                int size4 = arrayList2.size() - 1;
                if (size4 < 0) {
                    arrayList2.clear();
                    C0920b bVar3 = recyclerView.n0;
                    bVar3.getClass();
                    bVar3.f13335c = 0;
                    requestLayout();
                    return;
                }
                arrayList2.get(size4).getClass();
                throw new ClassCastException();
            }
            arrayList2.get(size2).getClass();
            throw new ClassCastException();
        }
        arrayList.get(size).getClass();
        throw new ClassCastException();
    }

    public void setChildDrawingOrderCallback(n nVar) {
        if (nVar != null) {
            setChildrenDrawingOrderEnabled(false);
        }
    }

    public void setClipToPadding(boolean z3) {
        if (z3 != this.f8352w) {
            this.f8324T = null;
            this.f8322R = null;
            this.f8323S = null;
            this.f8321Q = null;
        }
        this.f8352w = z3;
        super.setClipToPadding(z3);
        if (this.f8311F) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(o oVar) {
        oVar.getClass();
        this.f8320P = oVar;
        this.f8324T = null;
        this.f8322R = null;
        this.f8323S = null;
        this.f8321Q = null;
    }

    public void setHasFixedSize(boolean z3) {
        this.E = z3;
    }

    public void setItemAnimator(p pVar) {
        p pVar2 = this.U;
        if (pVar2 != null) {
            pVar2.a();
            this.U.f21639a = null;
        }
        this.U = pVar;
        if (pVar != null) {
            pVar.f21639a = this.f8341q0;
        }
    }

    public void setItemViewCacheSize(int i6) {
        Gm gm = this.f8342r;
        gm.f9778a = i6;
        gm.b();
    }

    public void setLayoutFrozen(boolean z3) {
        if (z3 != this.f8313H) {
            b("Do not setLayoutFrozen in layout or scroll");
            if (!z3) {
                this.f8313H = false;
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            this.f8313H = true;
            this.I = true;
            setScrollState(0);
            C2669A a6 = this.f8337l0;
            a6.f21566x.removeCallbacks(a6);
            a6.f21562t.abortAnimation();
        }
    }

    public void setLayoutManager(q qVar) {
        W1.l lVar;
        if (qVar != this.f8357z) {
            setScrollState(0);
            C2669A a6 = this.f8337l0;
            a6.f21566x.removeCallbacks(a6);
            a6.f21562t.abortAnimation();
            q qVar2 = this.f8357z;
            Gm gm = this.f8342r;
            if (qVar2 != null) {
                p pVar = this.U;
                if (pVar != null) {
                    pVar.a();
                }
                this.f8357z.E();
                this.f8357z.F(gm);
                ((ArrayList) gm.f9780c).clear();
                ArrayList arrayList = (ArrayList) gm.f9781d;
                int size = arrayList.size() - 1;
                if (size < 0) {
                    arrayList.clear();
                    C0920b bVar = ((RecyclerView) gm.f9783f).n0;
                    bVar.getClass();
                    bVar.f13335c = 0;
                    if (this.f8310D) {
                        q qVar3 = this.f8357z;
                        qVar3.f21647e = false;
                        qVar3.z(this);
                    }
                    this.f8357z.I((RecyclerView) null);
                    this.f8357z = null;
                } else {
                    arrayList.get(size).getClass();
                    throw new ClassCastException();
                }
            } else {
                ((ArrayList) gm.f9780c).clear();
                ArrayList arrayList2 = (ArrayList) gm.f9781d;
                int size2 = arrayList2.size() - 1;
                if (size2 < 0) {
                    arrayList2.clear();
                    C0920b bVar2 = ((RecyclerView) gm.f9783f).n0;
                    bVar2.getClass();
                    bVar2.f13335c = 0;
                } else {
                    arrayList2.get(size2).getClass();
                    throw new ClassCastException();
                }
            }
            V v6 = this.f8348u;
            ((B2.V) v6.f6798t).n();
            ArrayList arrayList3 = (ArrayList) v6.f6799u;
            int size3 = arrayList3.size() - 1;
            while (true) {
                lVar = (W1.l) v6.f6797s;
                if (size3 < 0) {
                    break;
                }
                j((View) arrayList3.get(size3));
                arrayList3.remove(size3);
                size3--;
            }
            RecyclerView recyclerView = (RecyclerView) lVar.f6343s;
            int childCount = recyclerView.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = recyclerView.getChildAt(i6);
                j(childAt);
                childAt.clearAnimation();
            }
            recyclerView.removeAllViews();
            this.f8357z = qVar;
            if (qVar != null) {
                if (qVar.f21644b == null) {
                    qVar.I(this);
                    if (this.f8310D) {
                        this.f8357z.f21647e = true;
                    }
                } else {
                    throw new IllegalArgumentException("LayoutManager " + qVar + " is already attached to a RecyclerView:" + qVar.f21644b.h());
                }
            }
            gm.b();
            requestLayout();
        }
    }

    public void setNestedScrollingEnabled(boolean z3) {
        C0214l scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.f3324d) {
            Field field = H.f3262a;
            A.h(scrollingChildHelper.f3323c);
        }
        scrollingChildHelper.f3324d = z3;
    }

    public void setPreserveFocusAfterLayout(boolean z3) {
        this.k0 = z3;
    }

    public void setRecycledViewPool(v vVar) {
        Gm gm = this.f8342r;
        v vVar2 = (v) gm.f9782e;
        if (vVar2 != null) {
            vVar2.f21653b--;
        }
        gm.f9782e = vVar;
        if (vVar != null) {
            ((RecyclerView) gm.f9783f).getAdapter();
        }
    }

    public void setScrollState(int i6) {
        if (i6 != this.f8325V) {
            this.f8325V = i6;
            if (i6 != 2) {
                C2669A a6 = this.f8337l0;
                a6.f21566x.removeCallbacks(a6);
                a6.f21562t.abortAnimation();
            }
            q qVar = this.f8357z;
            if (qVar != null) {
                qVar.D(i6);
            }
            ArrayList arrayList = this.f8340p0;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((t) this.f8340p0.get(size)).getClass();
                }
            }
        }
    }

    public void setScrollingTouchSlop(int i6) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i6 != 0) {
            if (i6 != 1) {
                Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i6 + "; using default value");
            } else {
                this.f8332f0 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
        }
        this.f8332f0 = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(z zVar) {
        this.f8342r.getClass();
    }

    public final boolean startNestedScroll(int i6) {
        return getScrollingChildHelper().g(i6, 0);
    }

    public final void stopNestedScroll() {
        getScrollingChildHelper().h(0);
    }

    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        q qVar = this.f8357z;
        if (qVar != null) {
            return qVar.n(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + h());
    }

    public void setOnFlingListener(s sVar) {
    }

    @Deprecated
    public void setOnScrollListener(t tVar) {
    }

    public void setRecyclerListener(w wVar) {
    }
}
