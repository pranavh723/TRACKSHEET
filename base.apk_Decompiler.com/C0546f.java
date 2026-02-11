package androidx.fragment.app;

import n5.h;

/* renamed from: androidx.fragment.app.f  reason: case insensitive filesystem */
public final class C0546f extends C0553k {

    /* renamed from: b  reason: collision with root package name */
    public final boolean f7903b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f7904c;

    /* renamed from: d  reason: collision with root package name */
    public N f7905d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0546f(E0 e02, boolean z3) {
        super(e02);
        h.e("operation", e02);
        this.f7903b = z3;
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:70:0x00ed */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x00ed A[SYNTHETIC, Splitter:B:70:0x00ed] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final androidx.fragment.app.N b(android.content.Context r9) {
        /*
            r8 = this;
            boolean r0 = r8.f7904c
            if (r0 == 0) goto L_0x0007
            androidx.fragment.app.N r9 = r8.f7905d
            return r9
        L_0x0007:
            androidx.fragment.app.E0 r0 = r8.f7964a
            androidx.fragment.app.H r1 = r0.f7818c
            int r0 = r0.f7816a
            r2 = 2
            r3 = 0
            r4 = 1
            if (r0 != r2) goto L_0x0014
            r0 = r4
            goto L_0x0015
        L_0x0014:
            r0 = r3
        L_0x0015:
            int r2 = r1.getNextTransition()
            boolean r5 = r8.f7903b
            if (r5 == 0) goto L_0x0029
            if (r0 == 0) goto L_0x0024
            int r5 = r1.getPopEnterAnim()
            goto L_0x0034
        L_0x0024:
            int r5 = r1.getPopExitAnim()
            goto L_0x0034
        L_0x0029:
            if (r0 == 0) goto L_0x0030
            int r5 = r1.getEnterAnim()
            goto L_0x0034
        L_0x0030:
            int r5 = r1.getExitAnim()
        L_0x0034:
            r1.setAnimations(r3, r3, r3, r3)
            android.view.ViewGroup r3 = r1.mContainer
            r6 = 0
            if (r3 == 0) goto L_0x004a
            r7 = 2131231704(0x7f0803d8, float:1.8079497E38)
            java.lang.Object r3 = r3.getTag(r7)
            if (r3 == 0) goto L_0x004a
            android.view.ViewGroup r3 = r1.mContainer
            r3.setTag(r7, r6)
        L_0x004a:
            android.view.ViewGroup r3 = r1.mContainer
            if (r3 == 0) goto L_0x0056
            android.animation.LayoutTransition r3 = r3.getLayoutTransition()
            if (r3 == 0) goto L_0x0056
            goto L_0x0109
        L_0x0056:
            android.view.animation.Animation r3 = r1.onCreateAnimation(r2, r0, r5)
            if (r3 == 0) goto L_0x0063
            androidx.fragment.app.N r6 = new androidx.fragment.app.N
            r6.<init>((android.view.animation.Animation) r3)
            goto L_0x0109
        L_0x0063:
            android.animation.Animator r1 = r1.onCreateAnimator(r2, r0, r5)
            if (r1 == 0) goto L_0x0070
            androidx.fragment.app.N r6 = new androidx.fragment.app.N
            r6.<init>((android.animation.Animator) r1)
            goto L_0x0109
        L_0x0070:
            if (r5 != 0) goto L_0x00cc
            if (r2 == 0) goto L_0x00cc
            r1 = 4097(0x1001, float:5.741E-42)
            if (r2 == r1) goto L_0x00c2
            r1 = 8194(0x2002, float:1.1482E-41)
            if (r2 == r1) goto L_0x00b9
            r1 = 8197(0x2005, float:1.1486E-41)
            if (r2 == r1) goto L_0x00a7
            r1 = 4099(0x1003, float:5.744E-42)
            if (r2 == r1) goto L_0x009d
            r1 = 4100(0x1004, float:5.745E-42)
            if (r2 == r1) goto L_0x008b
            r0 = -1
        L_0x0089:
            r5 = r0
            goto L_0x00cc
        L_0x008b:
            if (r0 == 0) goto L_0x0095
            r0 = 16842936(0x10100b8, float:2.3694074E-38)
            int r0 = P5.d.E(r9, r0)
            goto L_0x0089
        L_0x0095:
            r0 = 16842937(0x10100b9, float:2.3694076E-38)
            int r0 = P5.d.E(r9, r0)
            goto L_0x0089
        L_0x009d:
            if (r0 == 0) goto L_0x00a3
            r0 = 2130837506(0x7f020002, float:1.7279968E38)
            goto L_0x0089
        L_0x00a3:
            r0 = 2130837507(0x7f020003, float:1.727997E38)
            goto L_0x0089
        L_0x00a7:
            if (r0 == 0) goto L_0x00b1
            r0 = 16842938(0x10100ba, float:2.369408E-38)
            int r0 = P5.d.E(r9, r0)
            goto L_0x0089
        L_0x00b1:
            r0 = 16842939(0x10100bb, float:2.3694082E-38)
            int r0 = P5.d.E(r9, r0)
            goto L_0x0089
        L_0x00b9:
            if (r0 == 0) goto L_0x00be
            r0 = 2130837504(0x7f020000, float:1.7279964E38)
            goto L_0x0089
        L_0x00be:
            r0 = 2130837505(0x7f020001, float:1.7279966E38)
            goto L_0x0089
        L_0x00c2:
            if (r0 == 0) goto L_0x00c8
            r0 = 2130837508(0x7f020004, float:1.7279972E38)
            goto L_0x0089
        L_0x00c8:
            r0 = 2130837509(0x7f020005, float:1.7279974E38)
            goto L_0x0089
        L_0x00cc:
            if (r5 == 0) goto L_0x0109
            android.content.res.Resources r0 = r9.getResources()
            java.lang.String r0 = r0.getResourceTypeName(r5)
            java.lang.String r1 = "anim"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x00ed
            android.view.animation.Animation r1 = android.view.animation.AnimationUtils.loadAnimation(r9, r5)     // Catch:{ NotFoundException -> 0x00eb, RuntimeException -> 0x00ed }
            if (r1 == 0) goto L_0x0109
            androidx.fragment.app.N r2 = new androidx.fragment.app.N     // Catch:{ NotFoundException -> 0x00eb, RuntimeException -> 0x00ed }
            r2.<init>((android.view.animation.Animation) r1)     // Catch:{ NotFoundException -> 0x00eb, RuntimeException -> 0x00ed }
        L_0x00e9:
            r6 = r2
            goto L_0x0109
        L_0x00eb:
            r9 = move-exception
            throw r9
        L_0x00ed:
            android.animation.Animator r1 = android.animation.AnimatorInflater.loadAnimator(r9, r5)     // Catch:{ RuntimeException -> 0x00f9 }
            if (r1 == 0) goto L_0x0109
            androidx.fragment.app.N r2 = new androidx.fragment.app.N     // Catch:{ RuntimeException -> 0x00f9 }
            r2.<init>((android.animation.Animator) r1)     // Catch:{ RuntimeException -> 0x00f9 }
            goto L_0x00e9
        L_0x00f9:
            r1 = move-exception
            if (r0 != 0) goto L_0x0108
            android.view.animation.Animation r9 = android.view.animation.AnimationUtils.loadAnimation(r9, r5)
            if (r9 == 0) goto L_0x0109
            androidx.fragment.app.N r6 = new androidx.fragment.app.N
            r6.<init>((android.view.animation.Animation) r9)
            goto L_0x0109
        L_0x0108:
            throw r1
        L_0x0109:
            r8.f7905d = r6
            r8.f7904c = r4
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0546f.b(android.content.Context):androidx.fragment.app.N");
    }
}
