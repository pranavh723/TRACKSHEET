package com.google.android.gms.internal.ads;

import Q1.j;
import android.os.Parcel;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import p2.C2573a;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.vj  reason: case insensitive filesystem */
public final class C1825vj extends E5 implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Ij {

    /* renamed from: r  reason: collision with root package name */
    public final WeakReference f17252r;

    /* renamed from: s  reason: collision with root package name */
    public final HashMap f17253s = new HashMap();

    /* renamed from: t  reason: collision with root package name */
    public final HashMap f17254t = new HashMap();

    /* renamed from: u  reason: collision with root package name */
    public final HashMap f17255u = new HashMap();

    /* renamed from: v  reason: collision with root package name */
    public C1386lj f17256v;

    /* renamed from: w  reason: collision with root package name */
    public final M5 f17257w;

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0038, code lost:
        r1 = r1.getViewTreeObserver();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C1825vj(android.view.View r5, java.util.HashMap r6, java.util.HashMap r7) {
        /*
            r4 = this;
            java.lang.String r0 = "com.google.android.gms.ads.internal.formats.client.INativeAdViewHolderDelegate"
            r4.<init>(r0)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r4.f17253s = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r4.f17254t = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r4.f17255u = r0
            r5.setOnTouchListener(r4)
            r5.setOnClickListener(r4)
            L1.m r0 = L1.m.f2706B
            com.google.android.gms.internal.ads.oa r0 = r0.f2707A
            com.google.android.gms.internal.ads.Id r0 = new com.google.android.gms.internal.ads.Id
            r0.<init>(r5, r4)
            java.lang.Object r1 = r0.f15191r
            java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1
            java.lang.Object r1 = r1.get()
            android.view.View r1 = (android.view.View) r1
            r2 = 0
            if (r1 != 0) goto L_0x0038
        L_0x0036:
            r1 = r2
            goto L_0x0045
        L_0x0038:
            android.view.ViewTreeObserver r1 = r1.getViewTreeObserver()
            if (r1 == 0) goto L_0x0036
            boolean r3 = r1.isAlive()
            if (r3 != 0) goto L_0x0045
            goto L_0x0036
        L_0x0045:
            if (r1 == 0) goto L_0x004a
            r0.m1(r1)
        L_0x004a:
            com.google.android.gms.internal.ads.Jd r0 = new com.google.android.gms.internal.ads.Jd
            r0.<init>(r5, r4)
            java.lang.Object r1 = r0.f15191r
            java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1
            java.lang.Object r1 = r1.get()
            android.view.View r1 = (android.view.View) r1
            if (r1 != 0) goto L_0x005c
            goto L_0x006a
        L_0x005c:
            android.view.ViewTreeObserver r1 = r1.getViewTreeObserver()
            if (r1 == 0) goto L_0x006a
            boolean r3 = r1.isAlive()
            if (r3 != 0) goto L_0x0069
            goto L_0x006a
        L_0x0069:
            r2 = r1
        L_0x006a:
            if (r2 == 0) goto L_0x006f
            r0.m1(r2)
        L_0x006f:
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r5)
            r4.f17252r = r0
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L_0x007e:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x00bd
            java.lang.Object r0 = r6.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto L_0x007e
            java.util.HashMap r2 = r4.f17253s
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r3.<init>(r0)
            r2.put(r1, r3)
            java.lang.String r2 = "1098"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L_0x007e
            java.lang.String r2 = "3011"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L_0x007e
            r0.setOnTouchListener(r4)
            r1 = 1
            r0.setClickable(r1)
            r0.setOnClickListener(r4)
            goto L_0x007e
        L_0x00bd:
            java.util.HashMap r6 = r4.f17255u
            java.util.HashMap r0 = r4.f17253s
            r6.putAll(r0)
            java.util.Set r6 = r7.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L_0x00cc:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x00f8
            java.lang.Object r7 = r6.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r0 = r7.getValue()
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto L_0x00cc
            java.util.HashMap r1 = r4.f17254t
            java.lang.Object r7 = r7.getKey()
            java.lang.String r7 = (java.lang.String) r7
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            r2.<init>(r0)
            r1.put(r7, r2)
            r0.setOnTouchListener(r4)
            r7 = 0
            r0.setClickable(r7)
            goto L_0x00cc
        L_0x00f8:
            java.util.HashMap r6 = r4.f17255u
            java.util.HashMap r7 = r4.f17254t
            r6.putAll(r7)
            android.content.Context r6 = r5.getContext()
            com.google.android.gms.internal.ads.M5 r7 = new com.google.android.gms.internal.ads.M5
            r7.<init>(r6, r5)
            r4.f17257w = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1825vj.<init>(android.view.View, java.util.HashMap, java.util.HashMap):void");
    }

    public final synchronized View N(String str) {
        WeakReference weakReference = (WeakReference) this.f17255u.get(str);
        if (weakReference == null) {
            return null;
        }
        return (View) weakReference.get();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0035, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void O(android.view.View r3, java.lang.String r4) {
        /*
            r2 = this;
            monitor-enter(r2)
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference     // Catch:{ all -> 0x0032 }
            r0.<init>(r3)     // Catch:{ all -> 0x0032 }
            java.util.HashMap r1 = r2.f17255u     // Catch:{ all -> 0x0032 }
            r1.put(r4, r0)     // Catch:{ all -> 0x0032 }
            java.lang.String r0 = "1098"
            boolean r0 = r0.equals(r4)     // Catch:{ all -> 0x0032 }
            if (r0 != 0) goto L_0x0034
            java.lang.String r0 = "3011"
            boolean r0 = r0.equals(r4)     // Catch:{ all -> 0x0032 }
            if (r0 == 0) goto L_0x001c
            goto L_0x0034
        L_0x001c:
            java.util.HashMap r0 = r2.f17253s     // Catch:{ all -> 0x0032 }
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference     // Catch:{ all -> 0x0032 }
            r1.<init>(r3)     // Catch:{ all -> 0x0032 }
            r0.put(r4, r1)     // Catch:{ all -> 0x0032 }
            r4 = 1
            r3.setClickable(r4)     // Catch:{ all -> 0x0032 }
            r3.setOnClickListener(r2)     // Catch:{ all -> 0x0032 }
            r3.setOnTouchListener(r2)     // Catch:{ all -> 0x0032 }
            monitor-exit(r2)
            return
        L_0x0032:
            r3 = move-exception
            goto L_0x0036
        L_0x0034:
            monitor-exit(r2)
            return
        L_0x0036:
            monitor-exit(r2)     // Catch:{ all -> 0x0032 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1825vj.O(android.view.View, java.lang.String):void");
    }

    public final synchronized JSONObject a() {
        return null;
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 == 1) {
            C2573a L12 = C2574b.L1(parcel.readStrongBinder());
            F5.b(parcel);
            synchronized (this) {
                Object j22 = C2574b.j2(L12);
                if (!(j22 instanceof C1386lj)) {
                    j.i("Not an instance of InternalNativeAd. This is most likely a transient error");
                } else {
                    C1386lj ljVar = this.f17256v;
                    if (ljVar != null) {
                        ljVar.g(this);
                    }
                    C1386lj ljVar2 = (C1386lj) j22;
                    if (ljVar2.f15088n.d()) {
                        this.f17256v = ljVar2;
                        ljVar2.f(this);
                        this.f17256v.e(c());
                    } else {
                        j.f("Your account must be enabled to use this feature. Talk to your account manager to request this feature for your account.");
                    }
                }
            }
        } else if (i6 == 2) {
            synchronized (this) {
                C1386lj ljVar3 = this.f17256v;
                if (ljVar3 != null) {
                    ljVar3.g(this);
                    this.f17256v = null;
                }
            }
        } else if (i6 != 3) {
            return false;
        } else {
            C2573a L13 = C2574b.L1(parcel.readStrongBinder());
            F5.b(parcel);
            synchronized (this) {
                try {
                    if (this.f17256v != null) {
                        Object j23 = C2574b.j2(L13);
                        if (!(j23 instanceof View)) {
                            j.i("Calling NativeAdViewHolderNonagonDelegate.setClickConfirmingView with wrong wrapped object");
                        }
                        C1386lj ljVar4 = this.f17256v;
                        View view = (View) j23;
                        synchronized (ljVar4) {
                            ljVar4.f15086l.e(view);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        parcel2.writeNoException();
        return true;
    }

    public final View c() {
        return (View) this.f17252r.get();
    }

    public final M5 d() {
        return this.f17257w;
    }

    public final FrameLayout g() {
        return null;
    }

    public final synchronized C2573a i() {
        return null;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockFinish
        jadx.core.utils.exceptions.JadxRuntimeException: Dominance frontier not set for block: B:4:0x0005
        	at jadx.core.dex.nodes.BlockNode.lock(BlockNode.java:75)
        	at jadx.core.utils.ImmutableList.forEach(ImmutableList.java:108)
        	at jadx.core.dex.nodes.MethodNode.finishBasicBlocks(MethodNode.java:472)
        	at jadx.core.dex.visitors.blocksmaker.BlockFinish.visit(BlockFinish.java:27)
        */
    public final synchronized java.lang.String k() {
        /*
            r1 = this;
            monitor-enter(r1)
            java.lang.String r0 = "1007"
            monitor-exit(r1)
            return r0
        L_0x0005:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0005 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1825vj.k():java.lang.String");
    }

    public final synchronized Map l() {
        return this.f17255u;
    }

    public final synchronized Map m() {
        return this.f17253s;
    }

    public final synchronized Map n() {
        return this.f17254t;
    }

    /* JADX INFO: finally extract failed */
    public final synchronized void onClick(View view) {
        try {
            C1386lj ljVar = this.f17256v;
            if (ljVar != null) {
                ljVar.c(view, c(), l(), m(), true);
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final synchronized void onGlobalLayout() {
        C1386lj ljVar = this.f17256v;
        if (ljVar != null) {
            ljVar.b(c(), l(), m(), C1386lj.h(c()));
        }
    }

    public final synchronized void onScrollChanged() {
        C1386lj ljVar = this.f17256v;
        if (ljVar != null) {
            ljVar.b(c(), l(), m(), C1386lj.h(c()));
        }
    }

    public final synchronized boolean onTouch(View view, MotionEvent motionEvent) {
        C1386lj ljVar = this.f17256v;
        if (ljVar != null) {
            View c2 = c();
            synchronized (ljVar) {
                ljVar.f15086l.f(c2, motionEvent);
            }
        }
        return false;
    }

    public final synchronized JSONObject s() {
        JSONObject s6;
        C1386lj ljVar = this.f17256v;
        if (ljVar == null) {
            return null;
        }
        View c2 = c();
        Map l5 = l();
        Map m6 = m();
        synchronized (ljVar) {
            s6 = ljVar.f15086l.s(c2, l5, m6, ljVar.j());
        }
        return s6;
    }
}
