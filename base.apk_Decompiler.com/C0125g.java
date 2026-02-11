package J0;

import N.H;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import java.lang.reflect.Field;
import java.util.HashMap;

/* renamed from: J0.g  reason: case insensitive filesystem */
public final class C0125g extends t {

    /* renamed from: M  reason: collision with root package name */
    public static final String[] f2421M = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* renamed from: N  reason: collision with root package name */
    public static final C0121c f2422N;

    /* renamed from: O  reason: collision with root package name */
    public static final C0121c f2423O;

    /* renamed from: P  reason: collision with root package name */
    public static final C0121c f2424P;

    /* renamed from: Q  reason: collision with root package name */
    public static final C0121c f2425Q;

    /* renamed from: R  reason: collision with root package name */
    public static final C0121c f2426R;

    /* JADX WARNING: type inference failed for: r0v2, types: [J0.b, android.util.Property] */
    static {
        Class<PointF> cls = PointF.class;
        new Property(cls, "boundsOrigin").f2410a = new Rect();
        f2422N = new C0121c(0, cls, "topLeft");
        f2423O = new C0121c(1, cls, "bottomRight");
        f2424P = new C0121c(2, cls, "bottomRight");
        f2425Q = new C0121c(3, cls, "topLeft");
        f2426R = new C0121c(4, cls, "position");
    }

    public static void H(A a6) {
        View view = a6.f2385b;
        Field field = H.f3262a;
        if (view.isLaidOut() || view.getWidth() != 0 || view.getHeight() != 0) {
            HashMap hashMap = a6.f2384a;
            hashMap.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            hashMap.put("android:changeBounds:parent", a6.f2385b.getParent());
        }
    }

    public final void e(A a6) {
        H(a6);
    }

    public final void h(A a6) {
        H(a6);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: android.animation.ObjectAnimator} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: android.animation.ObjectAnimator} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: android.animation.ObjectAnimator} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v7, resolved type: android.animation.AnimatorSet} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: android.animation.ObjectAnimator} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v12, resolved type: android.animation.ObjectAnimator} */
    /* JADX WARNING: type inference failed for: r2v8, types: [java.lang.Object, J0.f] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.animation.Animator l(android.view.ViewGroup r20, J0.A r21, J0.A r22) {
        /*
            r19 = this;
            r1 = r21
            r2 = r22
            if (r1 == 0) goto L_0x0008
            if (r2 != 0) goto L_0x000e
        L_0x0008:
            r1 = r19
            r17 = 0
            goto L_0x0142
        L_0x000e:
            java.util.HashMap r1 = r1.f2384a
            java.util.HashMap r7 = r2.f2384a
            java.lang.String r8 = "android:changeBounds:parent"
            java.lang.Object r9 = r1.get(r8)
            android.view.ViewGroup r9 = (android.view.ViewGroup) r9
            java.lang.Object r8 = r7.get(r8)
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
            if (r9 == 0) goto L_0x0008
            if (r8 != 0) goto L_0x0025
            goto L_0x0008
        L_0x0025:
            java.lang.String r8 = "android:changeBounds:bounds"
            java.lang.Object r9 = r1.get(r8)
            android.graphics.Rect r9 = (android.graphics.Rect) r9
            java.lang.Object r8 = r7.get(r8)
            android.graphics.Rect r8 = (android.graphics.Rect) r8
            int r10 = r9.left
            int r11 = r8.left
            int r12 = r9.top
            int r13 = r8.top
            int r14 = r9.right
            int r15 = r8.right
            int r9 = r9.bottom
            int r8 = r8.bottom
            r20 = 0
            int r4 = r14 - r10
            r16 = 1
            int r5 = r9 - r12
            int r6 = r15 - r11
            int r3 = r8 - r13
            java.lang.String r0 = "android:changeBounds:clip"
            java.lang.Object r1 = r1.get(r0)
            android.graphics.Rect r1 = (android.graphics.Rect) r1
            java.lang.Object r0 = r7.get(r0)
            android.graphics.Rect r0 = (android.graphics.Rect) r0
            if (r4 == 0) goto L_0x0061
            if (r5 != 0) goto L_0x0065
        L_0x0061:
            if (r6 == 0) goto L_0x0076
            if (r3 == 0) goto L_0x0076
        L_0x0065:
            if (r10 != r11) goto L_0x006d
            if (r12 == r13) goto L_0x006a
            goto L_0x006d
        L_0x006a:
            r7 = r20
            goto L_0x006f
        L_0x006d:
            r7 = r16
        L_0x006f:
            if (r14 != r15) goto L_0x0073
            if (r9 == r8) goto L_0x0078
        L_0x0073:
            int r7 = r7 + 1
            goto L_0x0078
        L_0x0076:
            r7 = r20
        L_0x0078:
            if (r1 == 0) goto L_0x0080
            boolean r18 = r1.equals(r0)
            if (r18 == 0) goto L_0x0084
        L_0x0080:
            if (r1 != 0) goto L_0x0086
            if (r0 == 0) goto L_0x0086
        L_0x0084:
            int r7 = r7 + 1
        L_0x0086:
            if (r7 <= 0) goto L_0x0008
            android.view.View r0 = r2.f2385b
            J0.B.a(r0, r10, r12, r14, r9)
            r1 = 2
            if (r7 != r1) goto L_0x00f6
            if (r4 != r6) goto L_0x00ac
            if (r5 != r3) goto L_0x00ac
            r1 = r19
            B2.C r2 = r1.I
            float r3 = (float) r10
            float r4 = (float) r12
            float r5 = (float) r11
            float r6 = (float) r13
            r2.getClass()
            android.graphics.Path r2 = B2.C.k(r3, r4, r5, r6)
            J0.c r3 = f2426R
            r4 = 0
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofObject(r0, r3, r4, r2)
            goto L_0x0126
        L_0x00ac:
            r1 = r19
            J0.f r2 = new J0.f
            r2.<init>()
            r2.f2418e = r0
            B2.C r3 = r1.I
            float r4 = (float) r10
            float r5 = (float) r12
            float r6 = (float) r11
            float r7 = (float) r13
            r3.getClass()
            android.graphics.Path r3 = B2.C.k(r4, r5, r6, r7)
            J0.c r4 = f2422N
            r5 = 0
            android.animation.ObjectAnimator r3 = android.animation.ObjectAnimator.ofObject(r2, r4, r5, r3)
            B2.C r4 = r1.I
            float r5 = (float) r14
            float r6 = (float) r9
            float r7 = (float) r15
            float r8 = (float) r8
            r4.getClass()
            android.graphics.Path r4 = B2.C.k(r5, r6, r7, r8)
            J0.c r5 = f2423O
            r6 = 0
            android.animation.ObjectAnimator r4 = android.animation.ObjectAnimator.ofObject(r2, r5, r6, r4)
            android.animation.AnimatorSet r5 = new android.animation.AnimatorSet
            r5.<init>()
            r6 = 2
            android.animation.Animator[] r6 = new android.animation.Animator[r6]
            r6[r20] = r3
            r6[r16] = r4
            r5.playTogether(r6)
            J0.d r3 = new J0.d
            r3.<init>(r2)
            r5.addListener(r3)
            r2 = r5
            goto L_0x0126
        L_0x00f6:
            r1 = r19
            if (r10 != r11) goto L_0x0112
            if (r12 == r13) goto L_0x00fd
            goto L_0x0112
        L_0x00fd:
            B2.C r2 = r1.I
            float r3 = (float) r14
            float r4 = (float) r9
            float r5 = (float) r15
            float r6 = (float) r8
            r2.getClass()
            android.graphics.Path r2 = B2.C.k(r3, r4, r5, r6)
            J0.c r3 = f2424P
            r4 = 0
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofObject(r0, r3, r4, r2)
            goto L_0x0126
        L_0x0112:
            B2.C r2 = r1.I
            float r3 = (float) r10
            float r4 = (float) r12
            float r5 = (float) r11
            float r6 = (float) r13
            r2.getClass()
            android.graphics.Path r2 = B2.C.k(r3, r4, r5, r6)
            J0.c r3 = f2425Q
            r4 = 0
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofObject(r0, r3, r4, r2)
        L_0x0126:
            android.view.ViewParent r3 = r0.getParent()
            boolean r3 = r3 instanceof android.view.ViewGroup
            if (r3 == 0) goto L_0x0141
            android.view.ViewParent r0 = r0.getParent()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r3 = r16
            com.google.android.gms.internal.measurement.M1.p(r0, r3)
            J0.e r3 = new J0.e
            r3.<init>(r0)
            r1.a(r3)
        L_0x0141:
            return r2
        L_0x0142:
            return r17
        */
        throw new UnsupportedOperationException("Method not decompiled: J0.C0125g.l(android.view.ViewGroup, J0.A, J0.A):android.animation.Animator");
    }

    public final String[] q() {
        return f2421M;
    }
}
