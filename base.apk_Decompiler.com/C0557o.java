package androidx.fragment.app;

import N.A;
import N.H;
import Z4.l;
import Z4.q;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.datastore.preferences.protobuf.b0;
import com.stoopidideas.attendex.R;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import n.C2477s;
import n5.h;
import s.e;

/* renamed from: androidx.fragment.app.o  reason: case insensitive filesystem */
public final class C0557o {

    /* renamed from: a  reason: collision with root package name */
    public final ViewGroup f8004a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f8005b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f8006c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public boolean f8007d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f8008e;

    public C0557o(ViewGroup viewGroup) {
        h.e("container", viewGroup);
        this.f8004a = viewGroup;
    }

    public static void f(e eVar, View view) {
        Field field = H.f3262a;
        String d6 = A.d(view);
        if (d6 != null) {
            eVar.put(d6, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = viewGroup.getChildAt(i6);
                if (childAt.getVisibility() == 0) {
                    f(eVar, childAt);
                }
            }
        }
    }

    public static final C0557o j(ViewGroup viewGroup, h0 h0Var) {
        h.e("container", viewGroup);
        h.e("fragmentManager", h0Var);
        h.d("fragmentManager.specialEffectsControllerFactory", h0Var.H());
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof C0557o) {
            return (C0557o) tag;
        }
        C0557o oVar = new C0557o(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, oVar);
        return oVar;
    }

    public static void m(e eVar, Collection collection) {
        Iterator it = ((b0) eVar.entrySet()).iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            h.e("entry", entry);
            Field field = H.f3262a;
            if (!l.W(collection, A.d((View) entry.getValue()))) {
                it.remove();
            }
        }
    }

    public final void a(E0 e02) {
        h.e("operation", e02);
        if (e02.f7824i) {
            int i6 = e02.f7816a;
            View requireView = e02.f7818c.requireView();
            h.d("operation.fragment.requireView()", requireView);
            C0564w.a(i6, requireView, this.f8004a);
            e02.f7824i = false;
        }
    }

    /* JADX WARNING: type inference failed for: r9v4, types: [s.e, s.j] */
    /* JADX WARNING: type inference failed for: r15v3, types: [s.e, s.j] */
    /* JADX WARNING: type inference failed for: r13v1, types: [s.e, s.j] */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x042a A[LOOP:15: B:138:0x0424->B:140:0x042a, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x0447  */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x04b3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(java.util.ArrayList r28, boolean r29) {
        /*
            r27 = this;
            r0 = r27
            r14 = r29
            r15 = 1
            java.util.Iterator r2 = r28.iterator()
        L_0x0009:
            boolean r3 = r2.hasNext()
            r4 = 2
            java.lang.String r5 = "Unknown visibility "
            r6 = 8
            r7 = 4
            r8 = 0
            java.lang.String r9 = "operation.fragment.mView"
            if (r3 == 0) goto L_0x004f
            java.lang.Object r3 = r2.next()
            r11 = r3
            androidx.fragment.app.E0 r11 = (androidx.fragment.app.E0) r11
            androidx.fragment.app.H r12 = r11.f7818c
            android.view.View r12 = r12.mView
            n5.h.d(r9, r12)
            float r13 = r12.getAlpha()
            int r13 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r13 != 0) goto L_0x0035
            int r13 = r12.getVisibility()
            if (r13 != 0) goto L_0x0035
            goto L_0x0009
        L_0x0035:
            int r12 = r12.getVisibility()
            if (r12 == 0) goto L_0x004a
            if (r12 == r7) goto L_0x0009
            if (r12 != r6) goto L_0x0040
            goto L_0x0009
        L_0x0040:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = n.C2477s.c(r12, r5)
            r1.<init>(r2)
            throw r1
        L_0x004a:
            int r11 = r11.f7816a
            if (r11 == r4) goto L_0x0009
            goto L_0x0050
        L_0x004f:
            r3 = 0
        L_0x0050:
            androidx.fragment.app.E0 r3 = (androidx.fragment.app.E0) r3
            int r2 = r28.size()
            r11 = r28
            java.util.ListIterator r2 = r11.listIterator(r2)
        L_0x005c:
            boolean r12 = r2.hasPrevious()
            if (r12 == 0) goto L_0x009e
            java.lang.Object r12 = r2.previous()
            r13 = r12
            androidx.fragment.app.E0 r13 = (androidx.fragment.app.E0) r13
            r16 = r8
            androidx.fragment.app.H r8 = r13.f7818c
            android.view.View r8 = r8.mView
            n5.h.d(r9, r8)
            float r17 = r8.getAlpha()
            int r17 = (r17 > r16 ? 1 : (r17 == r16 ? 0 : -1))
            if (r17 != 0) goto L_0x0081
            int r17 = r8.getVisibility()
            if (r17 != 0) goto L_0x0081
            goto L_0x0096
        L_0x0081:
            int r8 = r8.getVisibility()
            if (r8 == 0) goto L_0x009b
            if (r8 == r7) goto L_0x0096
            if (r8 != r6) goto L_0x008c
            goto L_0x0096
        L_0x008c:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = n.C2477s.c(r8, r5)
            r1.<init>(r2)
            throw r1
        L_0x0096:
            int r8 = r13.f7816a
            if (r8 != r4) goto L_0x009b
            goto L_0x009f
        L_0x009b:
            r8 = r16
            goto L_0x005c
        L_0x009e:
            r12 = 0
        L_0x009f:
            androidx.fragment.app.E0 r12 = (androidx.fragment.app.E0) r12
            boolean r2 = androidx.fragment.app.h0.J(r4)
            java.lang.String r5 = "FragmentManager"
            if (r2 == 0) goto L_0x00c2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r6 = "Executing operations from "
            r2.<init>(r6)
            r2.append(r3)
            java.lang.String r6 = " to "
            r2.append(r6)
            r2.append(r12)
            java.lang.String r2 = r2.toString()
            android.util.Log.v(r5, r2)
        L_0x00c2:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.lang.Object r7 = Z4.l.d0(r11)
            androidx.fragment.app.E0 r7 = (androidx.fragment.app.E0) r7
            androidx.fragment.app.H r7 = r7.f7818c
            java.util.Iterator r8 = r11.iterator()
        L_0x00d8:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L_0x00ff
            java.lang.Object r9 = r8.next()
            androidx.fragment.app.E0 r9 = (androidx.fragment.app.E0) r9
            androidx.fragment.app.H r9 = r9.f7818c
            androidx.fragment.app.E r9 = r9.mAnimationInfo
            androidx.fragment.app.E r13 = r7.mAnimationInfo
            r16 = r4
            int r4 = r13.f7799b
            r9.f7799b = r4
            int r4 = r13.f7800c
            r9.f7800c = r4
            int r4 = r13.f7801d
            r9.f7801d = r4
            int r4 = r13.f7802e
            r9.f7802e = r4
            r4 = r16
            goto L_0x00d8
        L_0x00ff:
            r16 = r4
            java.util.Iterator r4 = r11.iterator()
        L_0x0105:
            boolean r7 = r4.hasNext()
            r8 = 0
            if (r7 == 0) goto L_0x0136
            java.lang.Object r7 = r4.next()
            androidx.fragment.app.E0 r7 = (androidx.fragment.app.E0) r7
            androidx.fragment.app.f r9 = new androidx.fragment.app.f
            r9.<init>(r7, r14)
            r2.add(r9)
            androidx.fragment.app.n r9 = new androidx.fragment.app.n
            if (r14 == 0) goto L_0x0122
            if (r7 != r3) goto L_0x0125
        L_0x0120:
            r8 = r15
            goto L_0x0125
        L_0x0122:
            if (r7 != r12) goto L_0x0125
            goto L_0x0120
        L_0x0125:
            r9.<init>(r7, r14, r8)
            r6.add(r9)
            androidx.fragment.app.C0 r8 = new androidx.fragment.app.C0
            r8.<init>(r0, r7, r15)
            java.util.ArrayList r7 = r7.f7819d
            r7.add(r8)
            goto L_0x0105
        L_0x0136:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r6 = r6.iterator()
        L_0x013f:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x0156
            java.lang.Object r7 = r6.next()
            r9 = r7
            androidx.fragment.app.n r9 = (androidx.fragment.app.C0556n) r9
            boolean r9 = r9.a()
            if (r9 != 0) goto L_0x013f
            r4.add(r7)
            goto L_0x013f
        L_0x0156:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r4 = r4.iterator()
        L_0x015f:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L_0x0176
            java.lang.Object r7 = r4.next()
            r9 = r7
            androidx.fragment.app.n r9 = (androidx.fragment.app.C0556n) r9
            androidx.fragment.app.z0 r9 = r9.b()
            if (r9 == 0) goto L_0x015f
            r6.add(r7)
            goto L_0x015f
        L_0x0176:
            java.util.Iterator r4 = r6.iterator()
            r7 = 0
        L_0x017b:
            boolean r9 = r4.hasNext()
            if (r9 == 0) goto L_0x01bd
            java.lang.Object r9 = r4.next()
            androidx.fragment.app.n r9 = (androidx.fragment.app.C0556n) r9
            androidx.fragment.app.z0 r11 = r9.b()
            if (r7 == 0) goto L_0x01bb
            if (r11 != r7) goto L_0x0190
            goto L_0x01bb
        L_0x0190:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Mixing framework transitions and AndroidX transitions is not allowed. Fragment "
            r1.<init>(r2)
            androidx.fragment.app.E0 r2 = r9.f7964a
            androidx.fragment.app.H r2 = r2.f7818c
            r1.append(r2)
            java.lang.String r2 = " returned Transition "
            r1.append(r2)
            java.lang.Object r2 = r9.f7988b
            r1.append(r2)
            java.lang.String r2 = " which uses a different Transition type than other Fragments."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L_0x01bb:
            r7 = r11
            goto L_0x017b
        L_0x01bd:
            if (r7 != 0) goto L_0x01c5
            r21 = r2
            r18 = r15
            goto L_0x03d3
        L_0x01c5:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            r11 = r9
            s.e r9 = new s.e
            r9.<init>((int) r8)
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.ArrayList r17 = new java.util.ArrayList
            r17.<init>()
            r18 = r15
            s.e r15 = new s.e
            r15.<init>((int) r8)
            r19 = r13
            s.e r13 = new s.e
            r13.<init>((int) r8)
            java.util.Iterator r20 = r6.iterator()
            r21 = r2
            r2 = r6
            r6 = 0
        L_0x01f5:
            boolean r22 = r20.hasNext()
            if (r22 == 0) goto L_0x03c3
            java.lang.Object r22 = r20.next()
            r8 = r22
            androidx.fragment.app.n r8 = (androidx.fragment.app.C0556n) r8
            java.lang.Object r8 = r8.f7990d
            if (r8 == 0) goto L_0x03b9
            if (r3 == 0) goto L_0x03b9
            if (r12 == 0) goto L_0x03b9
            java.lang.Object r6 = r7.f(r8)
            java.lang.Object r6 = r7.s(r6)
            androidx.fragment.app.H r8 = r12.f7818c
            java.util.ArrayList r10 = r8.getSharedElementSourceNames()
            java.lang.String r1 = "lastIn.fragment.sharedElementSourceNames"
            n5.h.d(r1, r10)
            androidx.fragment.app.H r1 = r3.f7818c
            r23 = r2
            java.util.ArrayList r2 = r1.getSharedElementSourceNames()
            r24 = r4
            java.lang.String r4 = "firstOut.fragment.sharedElementSourceNames"
            n5.h.d(r4, r2)
            java.util.ArrayList r4 = r1.getSharedElementTargetNames()
            r25 = r7
            java.lang.String r7 = "firstOut.fragment.sharedElementTargetNames"
            n5.h.d(r7, r4)
            int r7 = r4.size()
            r26 = r11
            r11 = 0
        L_0x023f:
            if (r11 >= r7) goto L_0x025e
            r17 = r7
            java.lang.Object r7 = r4.get(r11)
            int r7 = r10.indexOf(r7)
            r19 = r4
            r4 = -1
            if (r7 == r4) goto L_0x0257
            java.lang.Object r4 = r2.get(r11)
            r10.set(r7, r4)
        L_0x0257:
            int r11 = r11 + 1
            r7 = r17
            r4 = r19
            goto L_0x023f
        L_0x025e:
            java.util.ArrayList r2 = r8.getSharedElementTargetNames()
            java.lang.String r4 = "lastIn.fragment.sharedElementTargetNames"
            n5.h.d(r4, r2)
            if (r14 != 0) goto L_0x0276
            r1.getExitTransitionCallback()
            r8.getEnterTransitionCallback()
            Y4.g r4 = new Y4.g
            r7 = 0
            r4.<init>(r7, r7)
            goto L_0x0282
        L_0x0276:
            r7 = 0
            r1.getEnterTransitionCallback()
            r8.getExitTransitionCallback()
            Y4.g r4 = new Y4.g
            r4.<init>(r7, r7)
        L_0x0282:
            java.lang.Object r11 = r4.f6963r
            if (r11 != 0) goto L_0x03b3
            java.lang.Object r4 = r4.f6964s
            if (r4 != 0) goto L_0x03ad
            int r4 = r10.size()
            r11 = 0
        L_0x028f:
            if (r11 >= r4) goto L_0x02b4
            java.lang.Object r7 = r10.get(r11)
            r17 = r4
            java.lang.String r4 = "exitingNames[i]"
            n5.h.d(r4, r7)
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r4 = r2.get(r11)
            r19 = r11
            java.lang.String r11 = "enteringNames[i]"
            n5.h.d(r11, r4)
            java.lang.String r4 = (java.lang.String) r4
            r9.put(r7, r4)
            int r11 = r19 + 1
            r4 = r17
            r7 = 0
            goto L_0x028f
        L_0x02b4:
            boolean r4 = androidx.fragment.app.h0.J(r16)
            if (r4 == 0) goto L_0x030e
            java.lang.String r4 = ">>> entering view names <<<"
            android.util.Log.v(r5, r4)
            java.util.Iterator r4 = r2.iterator()
        L_0x02c3:
            boolean r7 = r4.hasNext()
            java.lang.String r11 = "Name: "
            if (r7 == 0) goto L_0x02e5
            java.lang.Object r7 = r4.next()
            java.lang.String r7 = (java.lang.String) r7
            r17 = r4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r11)
            r4.append(r7)
            java.lang.String r4 = r4.toString()
            android.util.Log.v(r5, r4)
            r4 = r17
            goto L_0x02c3
        L_0x02e5:
            java.lang.String r4 = ">>> exiting view names <<<"
            android.util.Log.v(r5, r4)
            java.util.Iterator r4 = r10.iterator()
        L_0x02ee:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L_0x030e
            java.lang.Object r7 = r4.next()
            java.lang.String r7 = (java.lang.String) r7
            r17 = r4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r11)
            r4.append(r7)
            java.lang.String r4 = r4.toString()
            android.util.Log.v(r5, r4)
            r4 = r17
            goto L_0x02ee
        L_0x030e:
            android.view.View r1 = r1.mView
            java.lang.String r4 = "firstOut.fragment.mView"
            n5.h.d(r4, r1)
            f(r15, r1)
            r15.l(r10)
            java.util.Set r1 = r15.keySet()
            r9.l(r1)
            android.view.View r1 = r8.mView
            java.lang.String r4 = "lastIn.fragment.mView"
            n5.h.d(r4, r1)
            f(r13, r1)
            r13.l(r2)
            java.util.Collection r1 = r9.values()
            r13.l(r1)
            androidx.fragment.app.x0 r1 = androidx.fragment.app.s0.f8033a
            int r1 = r9.f21306t
            int r1 = r1 + -1
            r4 = -1
        L_0x033d:
            if (r4 >= r1) goto L_0x0350
            java.lang.Object r7 = r9.i(r1)
            java.lang.String r7 = (java.lang.String) r7
            boolean r7 = r13.containsKey(r7)
            if (r7 != 0) goto L_0x034e
            r9.g(r1)
        L_0x034e:
            int r1 = r1 + r4
            goto L_0x033d
        L_0x0350:
            java.util.Set r1 = r9.keySet()
            m(r15, r1)
            java.util.Collection r1 = r9.values()
            m(r13, r1)
            boolean r1 = r9.isEmpty()
            if (r1 == 0) goto L_0x03a0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r7 = "Ignoring shared elements transition "
            r1.<init>(r7)
            r1.append(r6)
            java.lang.String r6 = " between "
            r1.append(r6)
            r1.append(r3)
            java.lang.String r6 = " and "
            r1.append(r6)
            r1.append(r12)
            java.lang.String r6 = " as there are no matching elements in both the entering and exiting fragment. In order to run a SharedElementTransition, both fragments involved must have the element."
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            android.util.Log.i(r5, r1)
            r24.clear()
            r26.clear()
            r19 = r2
            r17 = r10
            r2 = r23
            r4 = r24
            r7 = r25
            r11 = r26
            r6 = 0
        L_0x039d:
            r8 = 0
            goto L_0x01f5
        L_0x03a0:
            r19 = r2
            r17 = r10
        L_0x03a4:
            r2 = r23
            r4 = r24
            r7 = r25
            r11 = r26
            goto L_0x039d
        L_0x03ad:
            java.lang.ClassCastException r1 = new java.lang.ClassCastException
            r1.<init>()
            throw r1
        L_0x03b3:
            java.lang.ClassCastException r1 = new java.lang.ClassCastException
            r1.<init>()
            throw r1
        L_0x03b9:
            r23 = r2
            r24 = r4
            r25 = r7
            r26 = r11
            r4 = -1
            goto L_0x03a4
        L_0x03c3:
            r23 = r2
            r24 = r4
            r25 = r7
            r26 = r11
            if (r6 != 0) goto L_0x03ea
            boolean r1 = r23.isEmpty()
            if (r1 == 0) goto L_0x03d5
        L_0x03d3:
            r15 = r5
            goto L_0x0416
        L_0x03d5:
            java.util.Iterator r1 = r23.iterator()
        L_0x03d9:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x03d3
            java.lang.Object r2 = r1.next()
            androidx.fragment.app.n r2 = (androidx.fragment.app.C0556n) r2
            java.lang.Object r2 = r2.f7988b
            if (r2 != 0) goto L_0x03ea
            goto L_0x03d9
        L_0x03ea:
            androidx.fragment.app.m r1 = new androidx.fragment.app.m
            r4 = r12
            r12 = r15
            r11 = r17
            r10 = r19
            r2 = r23
            r7 = r24
            r8 = r26
            r15 = r5
            r5 = r25
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            java.util.Iterator r2 = r2.iterator()
        L_0x0402:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0416
            java.lang.Object r3 = r2.next()
            androidx.fragment.app.n r3 = (androidx.fragment.app.C0556n) r3
            androidx.fragment.app.E0 r3 = r3.f7964a
            java.util.ArrayList r3 = r3.j
            r3.add(r1)
            goto L_0x0402
        L_0x0416:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r3 = r21.iterator()
        L_0x0424:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0438
            java.lang.Object r4 = r3.next()
            androidx.fragment.app.f r4 = (androidx.fragment.app.C0546f) r4
            androidx.fragment.app.E0 r4 = r4.f7964a
            java.util.ArrayList r4 = r4.f7825k
            Z4.q.U(r2, r4)
            goto L_0x0424
        L_0x0438:
            boolean r2 = r2.isEmpty()
            java.util.Iterator r3 = r21.iterator()
            r8 = 0
        L_0x0441:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x04a9
            java.lang.Object r4 = r3.next()
            androidx.fragment.app.f r4 = (androidx.fragment.app.C0546f) r4
            android.view.ViewGroup r5 = r0.f8004a
            android.content.Context r5 = r5.getContext()
            androidx.fragment.app.E0 r6 = r4.f7964a
            java.lang.String r7 = "context"
            n5.h.d(r7, r5)
            androidx.fragment.app.N r5 = r4.b(r5)
            if (r5 != 0) goto L_0x0461
            goto L_0x0441
        L_0x0461:
            java.lang.Cloneable r5 = r5.f7836b
            android.animation.AnimatorSet r5 = (android.animation.AnimatorSet) r5
            if (r5 != 0) goto L_0x046b
            r1.add(r4)
            goto L_0x0441
        L_0x046b:
            androidx.fragment.app.H r5 = r6.f7818c
            java.util.ArrayList r7 = r6.f7825k
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L_0x0492
            boolean r4 = androidx.fragment.app.h0.J(r16)
            if (r4 == 0) goto L_0x0441
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "Ignoring Animator set on "
            r4.<init>(r6)
            r4.append(r5)
            java.lang.String r5 = " as this Fragment was involved in a Transition."
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            android.util.Log.v(r15, r4)
            goto L_0x0441
        L_0x0492:
            int r5 = r6.f7816a
            r7 = 3
            if (r5 != r7) goto L_0x049b
            r5 = 0
            r6.f7824i = r5
            goto L_0x049c
        L_0x049b:
            r5 = 0
        L_0x049c:
            androidx.fragment.app.h r7 = new androidx.fragment.app.h
            r7.<init>(r4)
            java.util.ArrayList r4 = r6.j
            r4.add(r7)
            r8 = r18
            goto L_0x0441
        L_0x04a9:
            java.util.Iterator r1 = r1.iterator()
        L_0x04ad:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x0504
            java.lang.Object r3 = r1.next()
            androidx.fragment.app.f r3 = (androidx.fragment.app.C0546f) r3
            androidx.fragment.app.E0 r4 = r3.f7964a
            androidx.fragment.app.H r5 = r4.f7818c
            java.lang.String r6 = "Ignoring Animation set on "
            if (r2 != 0) goto L_0x04dc
            boolean r3 = androidx.fragment.app.h0.J(r16)
            if (r3 == 0) goto L_0x04ad
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r6)
            r3.append(r5)
            java.lang.String r4 = " as Animations cannot run alongside Transitions."
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            android.util.Log.v(r15, r3)
            goto L_0x04ad
        L_0x04dc:
            if (r8 == 0) goto L_0x04f9
            boolean r3 = androidx.fragment.app.h0.J(r16)
            if (r3 == 0) goto L_0x04ad
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r6)
            r3.append(r5)
            java.lang.String r4 = " as Animations cannot run alongside Animators."
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            android.util.Log.v(r15, r3)
            goto L_0x04ad
        L_0x04f9:
            androidx.fragment.app.e r5 = new androidx.fragment.app.e
            r5.<init>(r3)
            java.util.ArrayList r3 = r4.j
            r3.add(r5)
            goto L_0x04ad
        L_0x0504:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0557o.b(java.util.ArrayList, boolean):void");
    }

    public final void c(ArrayList arrayList) {
        h.e("operations", arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            q.U(arrayList2, ((E0) it.next()).f7825k);
        }
        List k0 = l.k0(l.n0(arrayList2));
        int size = k0.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((D0) k0.get(i6)).c(this.f8004a);
        }
        int size2 = arrayList.size();
        for (int i7 = 0; i7 < size2; i7++) {
            a((E0) arrayList.get(i7));
        }
        List k02 = l.k0(arrayList);
        int size3 = k02.size();
        for (int i8 = 0; i8 < size3; i8++) {
            E0 e02 = (E0) k02.get(i8);
            if (e02.f7825k.isEmpty()) {
                e02.b();
            }
        }
    }

    public final void d(int i6, int i7, p0 p0Var) {
        synchronized (this.f8005b) {
            try {
                H h6 = p0Var.f8014c;
                h.d("fragmentStateManager.fragment", h6);
                E0 g6 = g(h6);
                if (g6 == null) {
                    H h7 = p0Var.f8014c;
                    if (h7.mTransitioning) {
                        g6 = h(h7);
                    } else {
                        g6 = null;
                    }
                }
                if (g6 != null) {
                    g6.d(i6, i7);
                    return;
                }
                E0 e02 = new E0(i6, i7, p0Var);
                this.f8005b.add(e02);
                e02.f7819d.add(new C0(this, e02, 0));
                e02.f7819d.add(new C0(this, e02, 2));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01a0, code lost:
        return;
     */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x0148 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0147 A[Catch:{ all -> 0x005d }] */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0171 A[Catch:{ all -> 0x005d }] */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0178 A[Catch:{ all -> 0x005d }] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0198 A[Catch:{ all -> 0x005d }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e() {
        /*
            r10 = this;
            boolean r0 = r10.f8008e
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            android.view.ViewGroup r0 = r10.f8004a
            boolean r0 = r0.isAttachedToWindow()
            r1 = 0
            if (r0 != 0) goto L_0x0014
            r10.i()
            r10.f8007d = r1
            return
        L_0x0014:
            java.util.ArrayList r0 = r10.f8005b
            monitor-enter(r0)
            java.util.ArrayList r2 = r10.f8005b     // Catch:{ all -> 0x005d }
            boolean r2 = r2.isEmpty()     // Catch:{ all -> 0x005d }
            r3 = 2
            if (r2 == 0) goto L_0x007c
            java.util.ArrayList r1 = r10.f8006c     // Catch:{ all -> 0x005d }
            java.util.ArrayList r1 = Z4.l.l0(r1)     // Catch:{ all -> 0x005d }
            java.util.ArrayList r2 = r10.f8006c     // Catch:{ all -> 0x005d }
            r2.clear()     // Catch:{ all -> 0x005d }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x005d }
        L_0x002f:
            boolean r2 = r1.hasNext()     // Catch:{ all -> 0x005d }
            if (r2 == 0) goto L_0x019f
            java.lang.Object r2 = r1.next()     // Catch:{ all -> 0x005d }
            androidx.fragment.app.E0 r2 = (androidx.fragment.app.E0) r2     // Catch:{ all -> 0x005d }
            boolean r4 = androidx.fragment.app.h0.J(r3)     // Catch:{ all -> 0x005d }
            if (r4 == 0) goto L_0x0060
            java.lang.String r4 = "FragmentManager"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x005d }
            r5.<init>()     // Catch:{ all -> 0x005d }
            java.lang.String r6 = "SpecialEffectsController: Cancelling operation "
            r5.append(r6)     // Catch:{ all -> 0x005d }
            r5.append(r2)     // Catch:{ all -> 0x005d }
            java.lang.String r6 = " with no incoming pendingOperations"
            r5.append(r6)     // Catch:{ all -> 0x005d }
            java.lang.String r5 = r5.toString()     // Catch:{ all -> 0x005d }
            android.util.Log.v(r4, r5)     // Catch:{ all -> 0x005d }
            goto L_0x0060
        L_0x005d:
            r1 = move-exception
            goto L_0x01a1
        L_0x0060:
            android.view.ViewGroup r4 = r10.f8004a     // Catch:{ all -> 0x005d }
            r2.getClass()     // Catch:{ all -> 0x005d }
            java.lang.String r5 = "container"
            n5.h.e(r5, r4)     // Catch:{ all -> 0x005d }
            boolean r5 = r2.f7820e     // Catch:{ all -> 0x005d }
            if (r5 == 0) goto L_0x006f
            goto L_0x0072
        L_0x006f:
            r2.a(r4)     // Catch:{ all -> 0x005d }
        L_0x0072:
            boolean r4 = r2.f7821f     // Catch:{ all -> 0x005d }
            if (r4 != 0) goto L_0x002f
            java.util.ArrayList r4 = r10.f8006c     // Catch:{ all -> 0x005d }
            r4.add(r2)     // Catch:{ all -> 0x005d }
            goto L_0x002f
        L_0x007c:
            java.util.ArrayList r2 = r10.f8006c     // Catch:{ all -> 0x005d }
            java.util.ArrayList r2 = Z4.l.l0(r2)     // Catch:{ all -> 0x005d }
            java.util.ArrayList r4 = r10.f8006c     // Catch:{ all -> 0x005d }
            r4.clear()     // Catch:{ all -> 0x005d }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x005d }
        L_0x008b:
            boolean r4 = r2.hasNext()     // Catch:{ all -> 0x005d }
            r5 = 1
            if (r4 == 0) goto L_0x00d5
            java.lang.Object r4 = r2.next()     // Catch:{ all -> 0x005d }
            androidx.fragment.app.E0 r4 = (androidx.fragment.app.E0) r4     // Catch:{ all -> 0x005d }
            boolean r6 = androidx.fragment.app.h0.J(r3)     // Catch:{ all -> 0x005d }
            if (r6 == 0) goto L_0x00b4
            java.lang.String r6 = "FragmentManager"
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x005d }
            r7.<init>()     // Catch:{ all -> 0x005d }
            java.lang.String r8 = "SpecialEffectsController: Cancelling operation "
            r7.append(r8)     // Catch:{ all -> 0x005d }
            r7.append(r4)     // Catch:{ all -> 0x005d }
            java.lang.String r7 = r7.toString()     // Catch:{ all -> 0x005d }
            android.util.Log.v(r6, r7)     // Catch:{ all -> 0x005d }
        L_0x00b4:
            android.view.ViewGroup r6 = r10.f8004a     // Catch:{ all -> 0x005d }
            androidx.fragment.app.H r7 = r4.f7818c     // Catch:{ all -> 0x005d }
            boolean r7 = r7.mTransitioning     // Catch:{ all -> 0x005d }
            java.lang.String r8 = "container"
            n5.h.e(r8, r6)     // Catch:{ all -> 0x005d }
            boolean r8 = r4.f7820e     // Catch:{ all -> 0x005d }
            if (r8 == 0) goto L_0x00c4
            goto L_0x00cb
        L_0x00c4:
            if (r7 == 0) goto L_0x00c8
            r4.f7822g = r5     // Catch:{ all -> 0x005d }
        L_0x00c8:
            r4.a(r6)     // Catch:{ all -> 0x005d }
        L_0x00cb:
            boolean r5 = r4.f7821f     // Catch:{ all -> 0x005d }
            if (r5 != 0) goto L_0x008b
            java.util.ArrayList r5 = r10.f8006c     // Catch:{ all -> 0x005d }
            r5.add(r4)     // Catch:{ all -> 0x005d }
            goto L_0x008b
        L_0x00d5:
            r10.n()     // Catch:{ all -> 0x005d }
            java.util.ArrayList r2 = r10.f8005b     // Catch:{ all -> 0x005d }
            java.util.ArrayList r2 = Z4.l.l0(r2)     // Catch:{ all -> 0x005d }
            boolean r4 = r2.isEmpty()     // Catch:{ all -> 0x005d }
            if (r4 == 0) goto L_0x00e6
            monitor-exit(r0)
            return
        L_0x00e6:
            java.util.ArrayList r4 = r10.f8005b     // Catch:{ all -> 0x005d }
            r4.clear()     // Catch:{ all -> 0x005d }
            java.util.ArrayList r4 = r10.f8006c     // Catch:{ all -> 0x005d }
            r4.addAll(r2)     // Catch:{ all -> 0x005d }
            boolean r4 = androidx.fragment.app.h0.J(r3)     // Catch:{ all -> 0x005d }
            if (r4 == 0) goto L_0x00fd
            java.lang.String r4 = "FragmentManager"
            java.lang.String r6 = "SpecialEffectsController: Executing pending operations"
            android.util.Log.v(r4, r6)     // Catch:{ all -> 0x005d }
        L_0x00fd:
            boolean r4 = r10.f8007d     // Catch:{ all -> 0x005d }
            r10.b(r2, r4)     // Catch:{ all -> 0x005d }
            java.util.Iterator r4 = r2.iterator()     // Catch:{ all -> 0x005d }
            r6 = r5
            r7 = r6
        L_0x0108:
            boolean r8 = r4.hasNext()     // Catch:{ all -> 0x005d }
            if (r8 == 0) goto L_0x014a
            java.lang.Object r7 = r4.next()     // Catch:{ all -> 0x005d }
            androidx.fragment.app.E0 r7 = (androidx.fragment.app.E0) r7     // Catch:{ all -> 0x005d }
            java.util.ArrayList r8 = r7.f7825k     // Catch:{ all -> 0x005d }
            boolean r8 = r8.isEmpty()     // Catch:{ all -> 0x005d }
            if (r8 != 0) goto L_0x0140
            java.util.ArrayList r8 = r7.f7825k     // Catch:{ all -> 0x005d }
            if (r8 == 0) goto L_0x0127
            boolean r9 = r8.isEmpty()     // Catch:{ all -> 0x005d }
            if (r9 == 0) goto L_0x0127
            goto L_0x013e
        L_0x0127:
            java.util.Iterator r8 = r8.iterator()     // Catch:{ all -> 0x005d }
        L_0x012b:
            boolean r9 = r8.hasNext()     // Catch:{ all -> 0x005d }
            if (r9 == 0) goto L_0x013e
            java.lang.Object r9 = r8.next()     // Catch:{ all -> 0x005d }
            androidx.fragment.app.D0 r9 = (androidx.fragment.app.D0) r9     // Catch:{ all -> 0x005d }
            boolean r9 = r9.a()     // Catch:{ all -> 0x005d }
            if (r9 != 0) goto L_0x012b
            goto L_0x0140
        L_0x013e:
            r8 = r5
            goto L_0x0141
        L_0x0140:
            r8 = r1
        L_0x0141:
            androidx.fragment.app.H r7 = r7.f7818c     // Catch:{ all -> 0x005d }
            boolean r7 = r7.mTransitioning     // Catch:{ all -> 0x005d }
            if (r7 != 0) goto L_0x0148
            r6 = r1
        L_0x0148:
            r7 = r8
            goto L_0x0108
        L_0x014a:
            if (r7 == 0) goto L_0x016e
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch:{ all -> 0x005d }
            r4.<init>()     // Catch:{ all -> 0x005d }
            java.util.Iterator r7 = r2.iterator()     // Catch:{ all -> 0x005d }
        L_0x0155:
            boolean r8 = r7.hasNext()     // Catch:{ all -> 0x005d }
            if (r8 == 0) goto L_0x0167
            java.lang.Object r8 = r7.next()     // Catch:{ all -> 0x005d }
            androidx.fragment.app.E0 r8 = (androidx.fragment.app.E0) r8     // Catch:{ all -> 0x005d }
            java.util.ArrayList r8 = r8.f7825k     // Catch:{ all -> 0x005d }
            Z4.q.U(r4, r8)     // Catch:{ all -> 0x005d }
            goto L_0x0155
        L_0x0167:
            boolean r4 = r4.isEmpty()     // Catch:{ all -> 0x005d }
            if (r4 != 0) goto L_0x016e
            goto L_0x016f
        L_0x016e:
            r5 = r1
        L_0x016f:
            if (r6 != 0) goto L_0x0178
            r10.l(r2)     // Catch:{ all -> 0x005d }
            r10.c(r2)     // Catch:{ all -> 0x005d }
            goto L_0x0190
        L_0x0178:
            if (r5 == 0) goto L_0x0190
            r10.l(r2)     // Catch:{ all -> 0x005d }
            int r4 = r2.size()     // Catch:{ all -> 0x005d }
            r5 = r1
        L_0x0182:
            if (r5 >= r4) goto L_0x0190
            java.lang.Object r6 = r2.get(r5)     // Catch:{ all -> 0x005d }
            androidx.fragment.app.E0 r6 = (androidx.fragment.app.E0) r6     // Catch:{ all -> 0x005d }
            r10.a(r6)     // Catch:{ all -> 0x005d }
            int r5 = r5 + 1
            goto L_0x0182
        L_0x0190:
            r10.f8007d = r1     // Catch:{ all -> 0x005d }
            boolean r1 = androidx.fragment.app.h0.J(r3)     // Catch:{ all -> 0x005d }
            if (r1 == 0) goto L_0x019f
            java.lang.String r1 = "FragmentManager"
            java.lang.String r2 = "SpecialEffectsController: Finished executing pending operations"
            android.util.Log.v(r1, r2)     // Catch:{ all -> 0x005d }
        L_0x019f:
            monitor-exit(r0)
            return
        L_0x01a1:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0557o.e():void");
    }

    public final E0 g(H h6) {
        Object obj;
        Iterator it = this.f8005b.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            E0 e02 = (E0) obj;
            if (h.a(e02.f7818c, h6) && !e02.f7820e) {
                break;
            }
        }
        return (E0) obj;
    }

    public final E0 h(H h6) {
        Object obj;
        Iterator it = this.f8006c.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            E0 e02 = (E0) obj;
            if (h.a(e02.f7818c, h6) && !e02.f7820e) {
                break;
            }
        }
        return (E0) obj;
    }

    public final void i() {
        String str;
        String str2;
        if (h0.J(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean isAttachedToWindow = this.f8004a.isAttachedToWindow();
        synchronized (this.f8005b) {
            try {
                n();
                l(this.f8005b);
                Iterator it = l.l0(this.f8006c).iterator();
                while (it.hasNext()) {
                    E0 e02 = (E0) it.next();
                    if (h0.J(2)) {
                        if (isAttachedToWindow) {
                            str2 = "";
                        } else {
                            str2 = "Container " + this.f8004a + " is not attached to window. ";
                        }
                        Log.v("FragmentManager", "SpecialEffectsController: " + str2 + "Cancelling running operation " + e02);
                    }
                    e02.a(this.f8004a);
                }
                Iterator it2 = l.l0(this.f8005b).iterator();
                while (it2.hasNext()) {
                    E0 e03 = (E0) it2.next();
                    if (h0.J(2)) {
                        if (isAttachedToWindow) {
                            str = "";
                        } else {
                            str = "Container " + this.f8004a + " is not attached to window. ";
                        }
                        Log.v("FragmentManager", "SpecialEffectsController: " + str + "Cancelling pending operation " + e03);
                    }
                    e03.a(this.f8004a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k() {
        H h6;
        Object obj;
        boolean z3;
        synchronized (this.f8005b) {
            try {
                n();
                ArrayList arrayList = this.f8005b;
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                while (true) {
                    h6 = null;
                    if (!listIterator.hasPrevious()) {
                        obj = null;
                        break;
                    }
                    obj = listIterator.previous();
                    E0 e02 = (E0) obj;
                    View view = e02.f7818c.mView;
                    h.d("operation.fragment.mView", view);
                    char c2 = 4;
                    if (view.getAlpha() != 0.0f || view.getVisibility() != 0) {
                        int visibility = view.getVisibility();
                        if (visibility == 0) {
                            c2 = 2;
                        } else if (visibility != 4) {
                            if (visibility == 8) {
                                c2 = 3;
                            } else {
                                throw new IllegalArgumentException("Unknown visibility " + visibility);
                            }
                        }
                    }
                    if (e02.f7816a == 2 && c2 != 2) {
                        break;
                    }
                }
                E0 e03 = (E0) obj;
                if (e03 != null) {
                    h6 = e03.f7818c;
                }
                if (h6 != null) {
                    z3 = h6.isPostponed();
                } else {
                    z3 = false;
                }
                this.f8008e = z3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            E0 e02 = (E0) arrayList.get(i6);
            if (!e02.f7823h) {
                e02.f7823h = true;
                int i7 = e02.f7817b;
                p0 p0Var = e02.f7826l;
                if (i7 == 2) {
                    H h6 = p0Var.f8014c;
                    h.d("fragmentStateManager.fragment", h6);
                    View findFocus = h6.mView.findFocus();
                    if (findFocus != null) {
                        h6.setFocusedView(findFocus);
                        if (h0.J(2)) {
                            Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + h6);
                        }
                    }
                    View requireView = e02.f7818c.requireView();
                    h.d("this.fragment.requireView()", requireView);
                    if (requireView.getParent() == null) {
                        p0Var.b();
                        requireView.setAlpha(0.0f);
                    }
                    if (requireView.getAlpha() == 0.0f && requireView.getVisibility() == 0) {
                        requireView.setVisibility(4);
                    }
                    requireView.setAlpha(h6.getPostOnViewCreatedAlpha());
                } else if (i7 == 3) {
                    H h7 = p0Var.f8014c;
                    h.d("fragmentStateManager.fragment", h7);
                    View requireView2 = h7.requireView();
                    h.d("fragment.requireView()", requireView2);
                    if (h0.J(2)) {
                        Log.v("FragmentManager", "Clearing focus " + requireView2.findFocus() + " on view " + requireView2 + " for Fragment " + h7);
                    }
                    requireView2.clearFocus();
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            q.U(arrayList2, ((E0) it.next()).f7825k);
        }
        List k0 = l.k0(l.n0(arrayList2));
        int size2 = k0.size();
        for (int i8 = 0; i8 < size2; i8++) {
            D0 d02 = (D0) k0.get(i8);
            d02.getClass();
            ViewGroup viewGroup = this.f8004a;
            h.e("container", viewGroup);
            if (!d02.f7796a) {
                d02.e(viewGroup);
            }
            d02.f7796a = true;
        }
    }

    public final void n() {
        Iterator it = this.f8005b.iterator();
        while (it.hasNext()) {
            E0 e02 = (E0) it.next();
            int i6 = 2;
            if (e02.f7817b == 2) {
                View requireView = e02.f7818c.requireView();
                h.d("fragment.requireView()", requireView);
                int visibility = requireView.getVisibility();
                if (visibility != 0) {
                    i6 = 4;
                    if (visibility != 4) {
                        if (visibility == 8) {
                            i6 = 3;
                        } else {
                            throw new IllegalArgumentException(C2477s.c(visibility, "Unknown visibility "));
                        }
                    }
                }
                e02.d(i6, 1);
            }
        }
    }
}
