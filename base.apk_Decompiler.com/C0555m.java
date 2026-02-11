package androidx.fragment.app;

import J.c;
import N.J;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import e.a;
import java.util.ArrayList;
import java.util.Iterator;
import n5.h;
import s.e;

/* renamed from: androidx.fragment.app.m  reason: case insensitive filesystem */
public final class C0555m extends D0 {

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f7975c;

    /* renamed from: d  reason: collision with root package name */
    public final E0 f7976d;

    /* renamed from: e  reason: collision with root package name */
    public final E0 f7977e;

    /* renamed from: f  reason: collision with root package name */
    public final z0 f7978f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f7979g;

    /* renamed from: h  reason: collision with root package name */
    public final ArrayList f7980h;

    /* renamed from: i  reason: collision with root package name */
    public final ArrayList f7981i;
    public final e j;

    /* renamed from: k  reason: collision with root package name */
    public final ArrayList f7982k;

    /* renamed from: l  reason: collision with root package name */
    public final ArrayList f7983l;

    /* renamed from: m  reason: collision with root package name */
    public final e f7984m;

    /* renamed from: n  reason: collision with root package name */
    public final e f7985n;

    /* renamed from: o  reason: collision with root package name */
    public final boolean f7986o;

    /* renamed from: p  reason: collision with root package name */
    public final c f7987p = new Object();

    /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, J.c] */
    public C0555m(ArrayList arrayList, E0 e02, E0 e03, z0 z0Var, Object obj, ArrayList arrayList2, ArrayList arrayList3, e eVar, ArrayList arrayList4, ArrayList arrayList5, e eVar2, e eVar3, boolean z3) {
        this.f7975c = arrayList;
        this.f7976d = e02;
        this.f7977e = e03;
        this.f7978f = z0Var;
        this.f7979g = obj;
        this.f7980h = arrayList2;
        this.f7981i = arrayList3;
        this.j = eVar;
        this.f7982k = arrayList4;
        this.f7983l = arrayList5;
        this.f7984m = eVar2;
        this.f7985n = eVar3;
        this.f7986o = z3;
    }

    public static void f(View view, ArrayList arrayList) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int i6 = J.f3266a;
            if (!viewGroup.isTransitionGroup()) {
                int childCount = viewGroup.getChildCount();
                for (int i7 = 0; i7 < childCount; i7++) {
                    View childAt = viewGroup.getChildAt(i7);
                    if (childAt.getVisibility() == 0) {
                        f(childAt, arrayList);
                    }
                }
            } else if (!arrayList.contains(view)) {
                arrayList.add(view);
            }
        } else if (!arrayList.contains(view)) {
            arrayList.add(view);
        }
    }

    public final boolean a() {
        this.f7978f.i();
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001b, code lost:
        if (r0 == null) goto L_0x0031;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:?, code lost:
        ((J0.t) r0.f3354r).d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0025, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0026, code lost:
        monitor-enter(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r3.f2378b = false;
        r3.notifyAll();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x002d, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0031, code lost:
        monitor-enter(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        r3.f2378b = false;
        r3.notifyAll();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0037, code lost:
        monitor-exit(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0038, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(android.view.ViewGroup r3) {
        /*
            r2 = this;
            java.lang.String r0 = "container"
            n5.h.e(r0, r3)
            J.c r3 = r2.f7987p
            monitor-enter(r3)
            boolean r0 = r3.f2377a     // Catch:{ all -> 0x000e }
            if (r0 == 0) goto L_0x0010
            monitor-exit(r3)     // Catch:{ all -> 0x000e }
            return
        L_0x000e:
            r0 = move-exception
            goto L_0x003c
        L_0x0010:
            r0 = 1
            r3.f2377a = r0     // Catch:{ all -> 0x000e }
            r3.f2378b = r0     // Catch:{ all -> 0x000e }
            java.lang.Object r0 = r3.f2379c     // Catch:{ all -> 0x000e }
            N0.h r0 = (N0.h) r0     // Catch:{ all -> 0x000e }
            monitor-exit(r3)     // Catch:{ all -> 0x000e }
            r1 = 0
            if (r0 == 0) goto L_0x0031
            java.lang.Object r0 = r0.f3354r     // Catch:{ all -> 0x0025 }
            J0.t r0 = (J0.t) r0     // Catch:{ all -> 0x0025 }
            r0.d()     // Catch:{ all -> 0x0025 }
            goto L_0x0031
        L_0x0025:
            r0 = move-exception
            monitor-enter(r3)
            r3.f2378b = r1     // Catch:{ all -> 0x002e }
            r3.notifyAll()     // Catch:{ all -> 0x002e }
            monitor-exit(r3)     // Catch:{ all -> 0x002e }
            throw r0
        L_0x002e:
            r0 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x002e }
            throw r0
        L_0x0031:
            monitor-enter(r3)
            r3.f2378b = r1     // Catch:{ all -> 0x0039 }
            r3.notifyAll()     // Catch:{ all -> 0x0039 }
            monitor-exit(r3)     // Catch:{ all -> 0x0039 }
            return
        L_0x0039:
            r0 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x0039 }
            throw r0
        L_0x003c:
            monitor-exit(r3)     // Catch:{ all -> 0x000e }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0555m.b(android.view.ViewGroup):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:56:0x01e2  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0229  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0271  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0285  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(android.view.ViewGroup r35) {
        /*
            r34 = this;
            r0 = r34
            r1 = r35
            java.lang.String r2 = "View: "
            s.e r3 = r0.j
            java.lang.Object r4 = r0.f7979g
            androidx.fragment.app.z0 r7 = r0.f7978f
            java.lang.String r9 = "container"
            n5.h.e(r9, r1)
            boolean r9 = r1.isLaidOut()
            java.util.ArrayList r10 = r0.f7975c
            java.lang.String r11 = "FragmentManager"
            r12 = 2
            if (r9 != 0) goto L_0x0056
            java.util.Iterator r2 = r10.iterator()
        L_0x0020:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0053
            java.lang.Object r3 = r2.next()
            androidx.fragment.app.n r3 = (androidx.fragment.app.C0556n) r3
            androidx.fragment.app.E0 r4 = r3.f7964a
            boolean r5 = androidx.fragment.app.h0.J(r12)
            if (r5 == 0) goto L_0x004d
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "SpecialEffectsController: Container "
            r5.<init>(r6)
            r5.append(r1)
            java.lang.String r6 = " has not been laid out. Completing operation "
            r5.append(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            android.util.Log.v(r11, r4)
        L_0x004d:
            androidx.fragment.app.E0 r3 = r3.f7964a
            r3.c(r0)
            goto L_0x0020
        L_0x0053:
            r10 = r0
            goto L_0x0472
        L_0x0056:
            androidx.fragment.app.E0 r9 = r0.f7977e
            androidx.fragment.app.E0 r13 = r0.f7976d
            android.view.View r14 = new android.view.View
            android.content.Context r15 = r1.getContext()
            r14.<init>(r15)
            android.graphics.Rect r15 = new android.graphics.Rect
            r15.<init>()
            java.util.Iterator r16 = r10.iterator()
            r6 = 0
            r17 = 0
        L_0x006f:
            boolean r18 = r16.hasNext()
            java.util.ArrayList r12 = r0.f7981i
            java.util.ArrayList r8 = r0.f7980h
            androidx.fragment.app.z0 r5 = r0.f7978f
            if (r18 == 0) goto L_0x0138
            java.lang.Object r18 = r16.next()
            r27 = r10
            r10 = r18
            androidx.fragment.app.n r10 = (androidx.fragment.app.C0556n) r10
            java.lang.Object r10 = r10.f7990d
            if (r10 == 0) goto L_0x0133
            if (r13 == 0) goto L_0x0133
            if (r9 == 0) goto L_0x0133
            boolean r10 = r3.isEmpty()
            if (r10 != 0) goto L_0x0133
            if (r4 == 0) goto L_0x0133
            s.e r10 = r0.f7984m
            androidx.fragment.app.x0 r18 = androidx.fragment.app.s0.f8033a
            r18 = r3
            java.lang.String r3 = "inFragment"
            r28 = r7
            androidx.fragment.app.H r7 = r9.f7818c
            n5.h.e(r3, r7)
            java.lang.String r3 = "outFragment"
            r19 = r7
            androidx.fragment.app.H r7 = r13.f7818c
            n5.h.e(r3, r7)
            boolean r3 = r0.f7986o
            if (r3 == 0) goto L_0x00b5
            r7.getEnterTransitionCallback()
            goto L_0x00b8
        L_0x00b5:
            r19.getEnterTransitionCallback()
        L_0x00b8:
            Q3.b r3 = new Q3.b
            r7 = 10
            r3.<init>(r9, r13, r0, r7)
            N.C0218p.a(r1, r3)
            java.util.Collection r3 = r10.values()
            r8.addAll(r3)
            java.util.ArrayList r3 = r0.f7983l
            boolean r7 = r3.isEmpty()
            if (r7 != 0) goto L_0x00e7
            r7 = 0
            java.lang.Object r3 = r3.get(r7)
            java.lang.String r6 = "exitingNames[0]"
            n5.h.d(r6, r3)
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r3 = r10.get(r3)
            android.view.View r3 = (android.view.View) r3
            r5.o(r4, r3)
            r6 = r3
        L_0x00e7:
            s.e r3 = r0.f7985n
            java.util.Collection r7 = r3.values()
            r12.addAll(r7)
            java.util.ArrayList r7 = r0.f7982k
            boolean r10 = r7.isEmpty()
            if (r10 != 0) goto L_0x0116
            r10 = 0
            java.lang.Object r7 = r7.get(r10)
            java.lang.String r10 = "enteringNames[0]"
            n5.h.d(r10, r7)
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r3 = r3.get(r7)
            android.view.View r3 = (android.view.View) r3
            if (r3 == 0) goto L_0x0116
            androidx.fragment.app.l r7 = new androidx.fragment.app.l
            r7.<init>(r5, r3, r15)
            N.C0218p.a(r1, r7)
            r17 = 1
        L_0x0116:
            r5.q(r4, r14, r8)
            r21 = 0
            r22 = 0
            java.lang.Object r3 = r0.f7979g
            r23 = r3
            r20 = r3
            r19 = r5
            r24 = r12
            r19.m(r20, r21, r22, r23, r24)
        L_0x012a:
            r3 = r18
            r10 = r27
            r7 = r28
            r12 = 2
            goto L_0x006f
        L_0x0133:
            r18 = r3
            r28 = r7
            goto L_0x012a
        L_0x0138:
            r18 = r3
            r28 = r7
            r27 = r10
            r3 = r12
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r10 = r27.iterator()
            r16 = r3
            r3 = 0
            r12 = 0
        L_0x014c:
            boolean r19 = r10.hasNext()
            if (r19 == 0) goto L_0x02a8
            java.lang.Object r19 = r10.next()
            r29 = r8
            r8 = r19
            androidx.fragment.app.n r8 = (androidx.fragment.app.C0556n) r8
            r30 = r10
            androidx.fragment.app.E0 r10 = r8.f7964a
            java.lang.Object r0 = r8.f7988b
            java.lang.Object r0 = r5.f(r0)
            r31 = r4
            if (r0 == 0) goto L_0x029b
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r32 = r3
            androidx.fragment.app.H r3 = r10.f7818c
            android.view.View r3 = r3.mView
            r33 = r12
            java.lang.String r12 = "operation.fragment.mView"
            n5.h.d(r12, r3)
            f(r3, r4)
            if (r31 == 0) goto L_0x0196
            if (r10 == r13) goto L_0x0185
            if (r10 != r9) goto L_0x0196
        L_0x0185:
            if (r10 != r13) goto L_0x018f
            java.util.Set r3 = Z4.l.n0(r29)
            r4.removeAll(r3)
            goto L_0x0196
        L_0x018f:
            java.util.Set r3 = Z4.l.n0(r16)
            r4.removeAll(r3)
        L_0x0196:
            boolean r3 = r4.isEmpty()
            if (r3 == 0) goto L_0x01a3
            r5.a(r0, r14)
            r3 = r4
        L_0x01a0:
            r19 = r14
            goto L_0x01db
        L_0x01a3:
            r5.b(r0, r4)
            r24 = 0
            r23 = 0
            r21 = r0
            r20 = r0
            r22 = r4
            r19 = r5
            r19.m(r20, r21, r22, r23, r24)
            r3 = r22
            int r4 = r10.f7816a
            r12 = 3
            if (r4 != r12) goto L_0x01a0
            r4 = 0
            r10.f7824i = r4
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r3)
            androidx.fragment.app.H r12 = r10.f7818c
            r19 = r14
            android.view.View r14 = r12.mView
            r4.remove(r14)
            android.view.View r12 = r12.mView
            r5.l(r0, r12, r4)
            androidx.fragment.app.v r4 = new androidx.fragment.app.v
            r12 = 1
            r4.<init>(r12, r3)
            N.C0218p.a(r1, r4)
        L_0x01db:
            int r4 = r10.f7816a
            java.lang.String r10 = "transitioningViews"
            r12 = 2
            if (r4 != r12) goto L_0x0229
            r7.addAll(r3)
            if (r17 == 0) goto L_0x01ea
            r5.n(r0, r15)
        L_0x01ea:
            boolean r4 = androidx.fragment.app.h0.J(r12)
            if (r4 == 0) goto L_0x026d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r12 = "Entering Transition: "
            r4.<init>(r12)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            android.util.Log.v(r11, r4)
            java.lang.String r4 = ">>>>> EnteringViews <<<<<"
            android.util.Log.v(r11, r4)
            java.util.Iterator r3 = r3.iterator()
        L_0x020a:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x026d
            java.lang.Object r4 = r3.next()
            n5.h.d(r10, r4)
            android.view.View r4 = (android.view.View) r4
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>(r2)
            r12.append(r4)
            java.lang.String r4 = r12.toString()
            android.util.Log.v(r11, r4)
            goto L_0x020a
        L_0x0229:
            r5.o(r0, r6)
            r25 = 2
            boolean r4 = androidx.fragment.app.h0.J(r25)
            if (r4 == 0) goto L_0x026d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r12 = "Exiting Transition: "
            r4.<init>(r12)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            android.util.Log.v(r11, r4)
            java.lang.String r4 = ">>>>> ExitingViews <<<<<"
            android.util.Log.v(r11, r4)
            java.util.Iterator r3 = r3.iterator()
        L_0x024e:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x026d
            java.lang.Object r4 = r3.next()
            n5.h.d(r10, r4)
            android.view.View r4 = (android.view.View) r4
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>(r2)
            r12.append(r4)
            java.lang.String r4 = r12.toString()
            android.util.Log.v(r11, r4)
            goto L_0x024e
        L_0x026d:
            boolean r3 = r8.f7989c
            if (r3 == 0) goto L_0x0285
            r3 = r33
            java.lang.Object r12 = r5.k(r3, r0)
            r0 = r34
            r14 = r19
            r8 = r29
            r10 = r30
            r4 = r31
            r3 = r32
            goto L_0x014c
        L_0x0285:
            r4 = r32
            r3 = r33
            java.lang.Object r0 = r5.k(r4, r0)
            r12 = r3
            r14 = r19
            r8 = r29
            r10 = r30
            r4 = r31
            r3 = r0
            r0 = r34
            goto L_0x014c
        L_0x029b:
            r4 = r3
            r3 = r12
            r0 = r34
            r3 = r4
            r8 = r29
            r10 = r30
            r4 = r31
            goto L_0x014c
        L_0x02a8:
            r0 = r4
            r4 = r3
            r3 = r12
            java.lang.Object r3 = r5.j(r3, r4, r0)
            r25 = 2
            boolean r4 = androidx.fragment.app.h0.J(r25)
            if (r4 == 0) goto L_0x02c8
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Final merged transition: "
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r4 = r4.toString()
            android.util.Log.v(r11, r4)
        L_0x02c8:
            Y4.g r4 = new Y4.g
            r4.<init>(r7, r3)
            java.lang.Object r3 = r4.f6963r
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            java.util.ArrayList r5 = new java.util.ArrayList
            int r6 = Z4.m.T(r27)
            r5.<init>(r6)
            java.util.Iterator r6 = r27.iterator()
        L_0x02de:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x02f0
            java.lang.Object r7 = r6.next()
            androidx.fragment.app.n r7 = (androidx.fragment.app.C0556n) r7
            androidx.fragment.app.E0 r7 = r7.f7964a
            r5.add(r7)
            goto L_0x02de
        L_0x02f0:
            java.util.Iterator r5 = r5.iterator()
        L_0x02f4:
            boolean r6 = r5.hasNext()
            java.lang.Object r7 = r4.f6964s
            if (r6 == 0) goto L_0x0313
            java.lang.Object r6 = r5.next()
            androidx.fragment.app.E0 r6 = (androidx.fragment.app.E0) r6
            androidx.fragment.app.H r8 = r6.f7818c
            androidx.fragment.app.l r8 = new androidx.fragment.app.l
            r10 = r34
            r8.<init>(r6, r10)
            J.c r6 = r10.f7987p
            r12 = r28
            r12.p(r7, r6, r8)
            goto L_0x02f4
        L_0x0313:
            r10 = r34
            r12 = r28
            L5.i r4 = new L5.i
            r5 = 1
            r4.<init>(r10, r1, r7, r5)
            r5 = 4
            androidx.fragment.app.s0.a(r5, r3)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.ArrayList r6 = r10.f7981i
            int r7 = r6.size()
            r8 = 0
        L_0x032d:
            if (r8 >= r7) goto L_0x0347
            java.lang.Object r14 = r6.get(r8)
            android.view.View r14 = (android.view.View) r14
            java.lang.reflect.Field r15 = N.H.f3262a
            java.lang.String r15 = N.A.d(r14)
            r5.add(r15)
            r15 = 0
            N.A.g(r14, r15)
            r26 = 1
            int r8 = r8 + 1
            goto L_0x032d
        L_0x0347:
            r25 = 2
            boolean r7 = androidx.fragment.app.h0.J(r25)
            java.util.ArrayList r8 = r10.f7980h
            if (r7 == 0) goto L_0x03ca
            java.lang.String r7 = ">>>>> Beginning transition <<<<<"
            android.util.Log.v(r11, r7)
            java.lang.String r7 = ">>>>> SharedElementFirstOutViews <<<<<"
            android.util.Log.v(r11, r7)
            java.util.Iterator r7 = r8.iterator()
        L_0x035f:
            boolean r14 = r7.hasNext()
            java.lang.String r15 = " Name: "
            if (r14 == 0) goto L_0x0392
            java.lang.Object r14 = r7.next()
            r16 = r4
            java.lang.String r4 = "sharedElementFirstOutViews"
            n5.h.d(r4, r14)
            android.view.View r14 = (android.view.View) r14
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r2)
            r4.append(r14)
            r4.append(r15)
            java.lang.reflect.Field r15 = N.H.f3262a
            java.lang.String r14 = N.A.d(r14)
            r4.append(r14)
            java.lang.String r4 = r4.toString()
            android.util.Log.v(r11, r4)
            r4 = r16
            goto L_0x035f
        L_0x0392:
            r16 = r4
            java.lang.String r4 = ">>>>> SharedElementLastInViews <<<<<"
            android.util.Log.v(r11, r4)
            java.util.Iterator r4 = r6.iterator()
        L_0x039d:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L_0x03cc
            java.lang.Object r7 = r4.next()
            java.lang.String r14 = "sharedElementLastInViews"
            n5.h.d(r14, r7)
            android.view.View r7 = (android.view.View) r7
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>(r2)
            r14.append(r7)
            r14.append(r15)
            java.lang.reflect.Field r17 = N.H.f3262a
            java.lang.String r7 = N.A.d(r7)
            r14.append(r7)
            java.lang.String r7 = r14.toString()
            android.util.Log.v(r11, r7)
            goto L_0x039d
        L_0x03ca:
            r16 = r4
        L_0x03cc:
            r16.a()
            int r2 = r6.size()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r7 = 0
        L_0x03d9:
            if (r7 >= r2) goto L_0x0432
            java.lang.Object r14 = r8.get(r7)
            android.view.View r14 = (android.view.View) r14
            java.lang.reflect.Field r15 = N.H.f3262a
            java.lang.String r15 = N.A.d(r14)
            r4.add(r15)
            if (r15 != 0) goto L_0x03f7
            r20 = r2
            r24 = r4
            r16 = r7
            r14 = r18
        L_0x03f4:
            r26 = 1
            goto L_0x0429
        L_0x03f7:
            r24 = r4
            r4 = 0
            N.A.g(r14, r4)
            r14 = r18
            java.lang.Object r16 = r14.get(r15)
            r4 = r16
            java.lang.String r4 = (java.lang.String) r4
            r16 = r7
            r7 = 0
        L_0x040a:
            r20 = r2
            if (r7 >= r2) goto L_0x03f4
            java.lang.Object r2 = r5.get(r7)
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L_0x0422
            java.lang.Object r2 = r6.get(r7)
            android.view.View r2 = (android.view.View) r2
            N.A.g(r2, r15)
            goto L_0x03f4
        L_0x0422:
            r26 = 1
            int r7 = r7 + 1
            r2 = r20
            goto L_0x040a
        L_0x0429:
            int r7 = r16 + 1
            r18 = r14
            r2 = r20
            r4 = r24
            goto L_0x03d9
        L_0x0432:
            r20 = r2
            r24 = r4
            androidx.fragment.app.y0 r19 = new androidx.fragment.app.y0
            r22 = r5
            r21 = r6
            r23 = r8
            r19.<init>(r20, r21, r22, r23, r24)
            r5 = r19
            r2 = r21
            r4 = r23
            N.C0218p.a(r1, r5)
            r7 = 0
            androidx.fragment.app.s0.a(r7, r3)
            r12.r(r0, r4, r2)
            r25 = 2
            boolean r0 = androidx.fragment.app.h0.J(r25)
            if (r0 == 0) goto L_0x0472
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Completed executing operations from "
            r0.<init>(r1)
            r0.append(r13)
            java.lang.String r1 = " to "
            r0.append(r1)
            r0.append(r9)
            java.lang.String r0 = r0.toString()
            android.util.Log.v(r11, r0)
        L_0x0472:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0555m.c(android.view.ViewGroup):void");
    }

    public final void d(a aVar, ViewGroup viewGroup) {
        h.e("container", viewGroup);
    }

    public final void e(ViewGroup viewGroup) {
        boolean z3;
        Object obj;
        h.e("container", viewGroup);
        boolean isLaidOut = viewGroup.isLaidOut();
        ArrayList arrayList = this.f7975c;
        if (!isLaidOut) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                E0 e02 = ((C0556n) it.next()).f7964a;
                if (h0.J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Container " + viewGroup + " has not been laid out. Skipping onStart for operation " + e02);
                }
            }
            return;
        }
        ArrayList arrayList2 = this.f7975c;
        if (!arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (!((C0556n) it2.next()).f7964a.f7818c.mTransitioning) {
                        z3 = false;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        z3 = true;
        if (z3 && (obj = this.f7979g) != null) {
            a();
            Log.i("FragmentManager", "Ignoring shared elements transition " + obj + " between " + this.f7976d + " and " + this.f7977e + " as neither fragment has set a Transition. In order to run a SharedElementTransition, you must also set either an enter or exit transition on a fragment involved in the transaction. The sharedElementTransition will run after the back gesture has been committed.");
        }
        a();
    }
}
