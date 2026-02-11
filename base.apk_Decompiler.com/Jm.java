package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

public final class Jm {

    /* renamed from: f  reason: collision with root package name */
    public static Jm f10446f;

    /* renamed from: a  reason: collision with root package name */
    public final Executor f10447a;

    /* renamed from: b  reason: collision with root package name */
    public final CopyOnWriteArrayList f10448b = new CopyOnWriteArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final Object f10449c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public int f10450d = 0;

    /* renamed from: e  reason: collision with root package name */
    public boolean f10451e;

    public Jm(Context context) {
        Executor g6 = Ih.g();
        this.f10447a = g6;
        g6.execute(new C1575pw(27, this, context));
    }

    public static synchronized Jm b(Context context) {
        Jm jm;
        synchronized (Jm.class) {
            try {
                if (f10446f == null) {
                    f10446f = new Jm(context);
                }
                jm = f10446f;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return jm;
    }

    public final int a() {
        int i6;
        synchronized (this.f10449c) {
            i6 = this.f10450d;
        }
        return i6;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x003d, code lost:
        if (r5.hasNext() == false) goto L_0x0054;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x003f, code lost:
        r0 = (com.google.android.gms.internal.ads.C1040dm) r5.next();
        r0.getClass();
        r0.f13924b.execute(new com.google.android.gms.internal.ads.Tl(0, (java.lang.Object) r0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0054, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(int r5) {
        /*
            r4 = this;
            java.util.concurrent.CopyOnWriteArrayList r0 = r4.f10448b
            java.util.Iterator r1 = r0.iterator()
        L_0x0006:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x001e
            java.lang.Object r2 = r1.next()
            com.google.android.gms.internal.ads.dm r2 = (com.google.android.gms.internal.ads.C1040dm) r2
            java.lang.ref.WeakReference r3 = r2.f13923a
            java.lang.Object r3 = r3.get()
            if (r3 != 0) goto L_0x0006
            r0.remove(r2)
            goto L_0x0006
        L_0x001e:
            java.lang.Object r0 = r4.f10449c
            monitor-enter(r0)
            boolean r1 = r4.f10451e     // Catch:{ all -> 0x002b }
            if (r1 == 0) goto L_0x002d
            int r1 = r4.f10450d     // Catch:{ all -> 0x002b }
            if (r1 != r5) goto L_0x002d
            monitor-exit(r0)     // Catch:{ all -> 0x002b }
            return
        L_0x002b:
            r5 = move-exception
            goto L_0x0055
        L_0x002d:
            r1 = 1
            r4.f10451e = r1     // Catch:{ all -> 0x002b }
            r4.f10450d = r5     // Catch:{ all -> 0x002b }
            java.util.concurrent.CopyOnWriteArrayList r5 = r4.f10448b     // Catch:{ all -> 0x002b }
            java.util.Iterator r5 = r5.iterator()     // Catch:{ all -> 0x002b }
            monitor-exit(r0)     // Catch:{ all -> 0x002b }
        L_0x0039:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L_0x0054
            java.lang.Object r0 = r5.next()
            com.google.android.gms.internal.ads.dm r0 = (com.google.android.gms.internal.ads.C1040dm) r0
            r0.getClass()
            com.google.android.gms.internal.ads.Tl r1 = new com.google.android.gms.internal.ads.Tl
            r2 = 0
            r1.<init>((int) r2, (java.lang.Object) r0)
            java.util.concurrent.Executor r0 = r0.f13924b
            r0.execute(r1)
            goto L_0x0039
        L_0x0054:
            return
        L_0x0055:
            monitor-exit(r0)     // Catch:{ all -> 0x002b }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Jm.c(int):void");
    }
}
