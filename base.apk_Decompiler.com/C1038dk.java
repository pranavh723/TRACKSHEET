package com.google.android.gms.internal.ads;

import L1.m;
import M1.C0173x0;
import Q1.j;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import i2.y;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;
import p2.C2573a;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.dk  reason: case insensitive filesystem */
public final class C1038dk extends E5 implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, X9 {

    /* renamed from: r  reason: collision with root package name */
    public View f13912r;

    /* renamed from: s  reason: collision with root package name */
    public C0173x0 f13913s;

    /* renamed from: t  reason: collision with root package name */
    public C1386lj f13914t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f13915u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f13916v;

    /* JADX WARNING: type inference failed for: r3v2, types: [M1.x0] */
    /* JADX WARNING: type inference failed for: r1v1, types: [android.os.IInterface] */
    /* JADX WARNING: type inference failed for: r3v5, types: [com.google.android.gms.internal.ads.D5] */
    /* JADX WARNING: type inference failed for: r8v1, types: [com.google.android.gms.internal.ads.Z9, com.google.android.gms.internal.ads.E5] */
    /* JADX WARNING: type inference failed for: r3v9, types: [com.google.android.gms.internal.ads.J8] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b4(int r7, android.os.Parcel r8, android.os.Parcel r9) {
        /*
            r6 = this;
            java.lang.String r0 = "getVideoController: Instream ad should not be used after destroyed"
            java.lang.String r1 = "#008 Must be called on the main UI thread."
            r2 = 1
            r3 = 0
            r4 = 3
            if (r7 == r4) goto L_0x009c
            r4 = 4
            if (r7 == r4) goto L_0x0081
            java.lang.String r4 = "com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback"
            r5 = 5
            if (r7 == r5) goto L_0x0056
            r5 = 6
            if (r7 == r5) goto L_0x003c
            r8 = 7
            if (r7 == r8) goto L_0x0019
            r7 = 0
            return r7
        L_0x0019:
            i2.y.d(r1)
            boolean r7 = r6.f13915u
            if (r7 == 0) goto L_0x0024
            Q1.j.f(r0)
            goto L_0x0034
        L_0x0024:
            com.google.android.gms.internal.ads.lj r7 = r6.f13914t
            if (r7 == 0) goto L_0x0034
            com.google.android.gms.internal.ads.nj r7 = r7.f15082C
            if (r7 == 0) goto L_0x0034
            monitor-enter(r7)
            com.google.android.gms.internal.ads.J8 r3 = r7.f15420a     // Catch:{ all -> 0x0031 }
            monitor-exit(r7)
            goto L_0x0034
        L_0x0031:
            r8 = move-exception
            monitor-exit(r7)     // Catch:{ all -> 0x0031 }
            throw r8
        L_0x0034:
            r9.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r9, r3)
            goto L_0x00af
        L_0x003c:
            android.os.IBinder r7 = r8.readStrongBinder()
            p2.a r7 = p2.C2574b.L1(r7)
            com.google.android.gms.internal.ads.F5.b(r8)
            i2.y.d(r1)
            com.google.android.gms.internal.ads.ck r8 = new com.google.android.gms.internal.ads.ck
            r8.<init>(r4)
            r6.c4(r7, r8)
            r9.writeNoException()
            goto L_0x00af
        L_0x0056:
            android.os.IBinder r7 = r8.readStrongBinder()
            p2.a r7 = p2.C2574b.L1(r7)
            android.os.IBinder r0 = r8.readStrongBinder()
            if (r0 != 0) goto L_0x0065
            goto L_0x0077
        L_0x0065:
            android.os.IInterface r1 = r0.queryLocalInterface(r4)
            boolean r3 = r1 instanceof com.google.android.gms.internal.ads.Z9
            if (r3 == 0) goto L_0x0071
            r3 = r1
            com.google.android.gms.internal.ads.Z9 r3 = (com.google.android.gms.internal.ads.Z9) r3
            goto L_0x0077
        L_0x0071:
            com.google.android.gms.internal.ads.Y9 r3 = new com.google.android.gms.internal.ads.Y9
            r1 = 0
            r3.<init>(r0, r4, r1)
        L_0x0077:
            com.google.android.gms.internal.ads.F5.b(r8)
            r6.c4(r7, r3)
            r9.writeNoException()
            goto L_0x00af
        L_0x0081:
            java.lang.String r7 = "#008 Must be called on the main UI thread."
            i2.y.d(r7)
            r6.e4()
            com.google.android.gms.internal.ads.lj r7 = r6.f13914t
            if (r7 == 0) goto L_0x0090
            r7.q()
        L_0x0090:
            r6.f13914t = r3
            r6.f13912r = r3
            r6.f13913s = r3
            r6.f13915u = r2
            r9.writeNoException()
            goto L_0x00af
        L_0x009c:
            i2.y.d(r1)
            boolean r7 = r6.f13915u
            if (r7 == 0) goto L_0x00a7
            Q1.j.f(r0)
            goto L_0x00a9
        L_0x00a7:
            M1.x0 r3 = r6.f13913s
        L_0x00a9:
            r9.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r9, r3)
        L_0x00af:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1038dk.b4(int, android.os.Parcel, android.os.Parcel):boolean");
    }

    public final void c4(C2573a aVar, Z9 z9) {
        String str;
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        y.d("#008 Must be called on the main UI thread.");
        if (this.f13915u) {
            j.f("Instream ad can not be shown after destroy().");
            try {
                z9.y(2);
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            }
        } else {
            View view = this.f13912r;
            if (view == null || this.f13913s == null) {
                if (view == null) {
                    str = "can not get video view.";
                } else {
                    str = "can not get video controller.";
                }
                j.f("Instream internal error: ".concat(str));
                try {
                    z9.y(0);
                } catch (RemoteException e6) {
                    j.k("#007 Could not call remote method.", e6);
                }
            } else if (this.f13916v) {
                j.f("Instream ad should not be used again.");
                try {
                    z9.y(1);
                } catch (RemoteException e7) {
                    j.k("#007 Could not call remote method.", e7);
                }
            } else {
                this.f13916v = true;
                e4();
                ((ViewGroup) C2574b.j2(aVar)).addView(this.f13912r, new ViewGroup.LayoutParams(-1, -1));
                C1509oa oaVar = m.f2706B.f2707A;
                C0752Id id = new C0752Id(this.f13912r, this);
                View view2 = (View) ((WeakReference) id.f15191r).get();
                ViewTreeObserver viewTreeObserver3 = null;
                if (view2 == null || (viewTreeObserver = view2.getViewTreeObserver()) == null || !viewTreeObserver.isAlive()) {
                    viewTreeObserver = null;
                }
                if (viewTreeObserver != null) {
                    id.m1(viewTreeObserver);
                }
                C0759Jd jd = new C0759Jd(this.f13912r, this);
                View view3 = (View) ((WeakReference) jd.f15191r).get();
                if (!(view3 == null || (viewTreeObserver2 = view3.getViewTreeObserver()) == null || !viewTreeObserver2.isAlive())) {
                    viewTreeObserver3 = viewTreeObserver2;
                }
                if (viewTreeObserver3 != null) {
                    jd.m1(viewTreeObserver3);
                }
                d4();
                try {
                    z9.c();
                } catch (RemoteException e8) {
                    j.k("#007 Could not call remote method.", e8);
                }
            }
        }
    }

    public final void d4() {
        View view;
        C1386lj ljVar = this.f13914t;
        if (ljVar != null && (view = this.f13912r) != null) {
            Map map = Collections.EMPTY_MAP;
            ljVar.b(view, map, map, C1386lj.h(view));
        }
    }

    public final void e4() {
        View view = this.f13912r;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f13912r);
            }
        }
    }

    public final void onGlobalLayout() {
        d4();
    }

    public final void onScrollChanged() {
        d4();
    }
}
