package com.google.android.gms.internal.ads;

import M1.r;
import N.C0217o;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.TextView;

public final class V5 extends Thread {

    /* renamed from: A  reason: collision with root package name */
    public final int f12342A;

    /* renamed from: B  reason: collision with root package name */
    public final int f12343B;

    /* renamed from: C  reason: collision with root package name */
    public final int f12344C;

    /* renamed from: D  reason: collision with root package name */
    public final String f12345D;
    public final boolean E;

    /* renamed from: F  reason: collision with root package name */
    public final boolean f12346F;

    /* renamed from: r  reason: collision with root package name */
    public boolean f12347r = false;

    /* renamed from: s  reason: collision with root package name */
    public boolean f12348s = false;

    /* renamed from: t  reason: collision with root package name */
    public final Object f12349t;

    /* renamed from: u  reason: collision with root package name */
    public final J3 f12350u;

    /* renamed from: v  reason: collision with root package name */
    public final int f12351v;

    /* renamed from: w  reason: collision with root package name */
    public final int f12352w;

    /* renamed from: x  reason: collision with root package name */
    public final int f12353x;

    /* renamed from: y  reason: collision with root package name */
    public final int f12354y;

    /* renamed from: z  reason: collision with root package name */
    public final int f12355z;

    public V5() {
        J3 j32 = new J3(4, (byte) 0);
        this.f12350u = j32;
        this.f12349t = new Object();
        this.f12352w = ((Long) C0973c8.f13638d.p()).intValue();
        this.f12353x = ((Long) C0973c8.f13635a.p()).intValue();
        this.f12354y = ((Long) C0973c8.f13639e.p()).intValue();
        this.f12355z = ((Long) C0973c8.f13637c.p()).intValue();
        D7 d7 = H7.f9978Y;
        r rVar = r.f3035d;
        this.f12342A = ((Integer) rVar.f3038c.a(d7)).intValue();
        D7 d72 = H7.f9984Z;
        F7 f7 = rVar.f3038c;
        this.f12343B = ((Integer) f7.a(d72)).intValue();
        this.f12344C = ((Integer) f7.a(H7.f9991a0)).intValue();
        this.f12351v = ((Long) C0973c8.f13640f.p()).intValue();
        this.f12345D = (String) f7.a(H7.f10005c0);
        this.E = ((Boolean) f7.a(H7.f10011d0)).booleanValue();
        this.f12346F = ((Boolean) f7.a(H7.f10018e0)).booleanValue();
        ((Boolean) f7.a(H7.f10024f0)).getClass();
        setName("ContentFetchTask");
    }

    public final C0217o a(View view, R5 r52) {
        if (view != null) {
            boolean globalVisibleRect = view.getGlobalVisibleRect(new Rect());
            if (!(view instanceof TextView) || (view instanceof EditText)) {
                R5 r53 = r52;
                if ((view instanceof WebView) && !(view instanceof C0767Ke)) {
                    WebView webView = (WebView) view;
                    synchronized (r53.f11602g) {
                        try {
                            r53.f11607m++;
                        } catch (Throwable th) {
                            while (true) {
                                throw th;
                            }
                        }
                    }
                    webView.post(new C1710t(this, r53, webView, globalVisibleRect));
                    return new C0217o(0, 1, 5);
                } else if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    int i6 = 0;
                    int i7 = 0;
                    for (int i8 = 0; i8 < viewGroup.getChildCount(); i8++) {
                        C0217o a6 = a(viewGroup.getChildAt(i8), r53);
                        i6 += a6.f3327b;
                        i7 += a6.f3328c;
                    }
                    return new C0217o(i6, i7, 5);
                }
            } else {
                CharSequence text = ((TextView) view).getText();
                if (!TextUtils.isEmpty(text)) {
                    r52.c(text.toString(), globalVisibleRect, view.getX(), view.getY(), (float) view.getWidth(), (float) view.getHeight());
                    return new C0217o(1, 0, 5);
                }
            }
        }
        return new C0217o(0, 0, 5);
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeEndlessLoop(RegionMaker.java:368)
        	at jadx.core.dex.visitors.regions.RegionMaker.processLoop(RegionMaker.java:172)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final void run() {
        /*
            r8 = this;
        L_0x0000:
            r0 = 1
            L1.m r1 = L1.m.f2706B     // Catch:{ all -> 0x00d5 }
            com.google.android.gms.internal.measurement.L1 r1 = r1.f2713f     // Catch:{ all -> 0x00d5 }
            java.lang.Object r2 = r1.f18173s     // Catch:{ all -> 0x00d5 }
            monitor-enter(r2)     // Catch:{ all -> 0x00d5 }
            java.lang.Object r1 = r1.f18174t     // Catch:{ all -> 0x00d7 }
            com.google.android.gms.internal.ads.S5 r1 = (com.google.android.gms.internal.ads.S5) r1     // Catch:{ all -> 0x00d7 }
            r3 = 0
            if (r1 == 0) goto L_0x0013
            android.app.Application r1 = r1.f11756s     // Catch:{ all -> 0x00d7 }
            monitor-exit(r2)     // Catch:{ all -> 0x00d7 }
            goto L_0x0015
        L_0x0013:
            monitor-exit(r2)     // Catch:{ all -> 0x00d7 }
            r1 = r3
        L_0x0015:
            if (r1 != 0) goto L_0x0019
            goto L_0x00e3
        L_0x0019:
            java.lang.String r2 = "activity"
            java.lang.Object r2 = r1.getSystemService(r2)     // Catch:{ all -> 0x00d5 }
            android.app.ActivityManager r2 = (android.app.ActivityManager) r2     // Catch:{ all -> 0x00d5 }
            java.lang.String r4 = "keyguard"
            java.lang.Object r4 = r1.getSystemService(r4)     // Catch:{ all -> 0x00d5 }
            android.app.KeyguardManager r4 = (android.app.KeyguardManager) r4     // Catch:{ all -> 0x00d5 }
            if (r2 == 0) goto L_0x00e3
            if (r4 == 0) goto L_0x00e3
            java.util.List r2 = r2.getRunningAppProcesses()     // Catch:{ all -> 0x00d5 }
            if (r2 == 0) goto L_0x00e3
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x00d5 }
        L_0x0037:
            boolean r5 = r2.hasNext()     // Catch:{ all -> 0x00d5 }
            if (r5 == 0) goto L_0x00e3
            java.lang.Object r5 = r2.next()     // Catch:{ all -> 0x00d5 }
            android.app.ActivityManager$RunningAppProcessInfo r5 = (android.app.ActivityManager.RunningAppProcessInfo) r5     // Catch:{ all -> 0x00d5 }
            int r6 = android.os.Process.myPid()     // Catch:{ all -> 0x00d5 }
            int r7 = r5.pid     // Catch:{ all -> 0x00d5 }
            if (r6 != r7) goto L_0x0037
            int r2 = r5.importance     // Catch:{ all -> 0x00d5 }
            r5 = 100
            if (r2 != r5) goto L_0x00e3
            boolean r2 = r4.inKeyguardRestrictedInputMode()     // Catch:{ all -> 0x00d5 }
            if (r2 != 0) goto L_0x00e3
            java.lang.String r2 = "power"
            java.lang.Object r1 = r1.getSystemService(r2)     // Catch:{ all -> 0x00d5 }
            android.os.PowerManager r1 = (android.os.PowerManager) r1     // Catch:{ all -> 0x00d5 }
            if (r1 == 0) goto L_0x00e3
            boolean r1 = r1.isScreenOn()     // Catch:{ all -> 0x00d5 }
            if (r1 == 0) goto L_0x00e3
            L1.m r1 = L1.m.f2706B     // Catch:{ InterruptedException -> 0x0094, Exception -> 0x0092 }
            com.google.android.gms.internal.measurement.L1 r1 = r1.f2713f     // Catch:{ InterruptedException -> 0x0094, Exception -> 0x0092 }
            java.lang.Object r2 = r1.f18173s     // Catch:{ InterruptedException -> 0x0094, Exception -> 0x0092 }
            monitor-enter(r2)     // Catch:{ InterruptedException -> 0x0094, Exception -> 0x0092 }
            java.lang.Object r1 = r1.f18174t     // Catch:{ all -> 0x0078 }
            com.google.android.gms.internal.ads.S5 r1 = (com.google.android.gms.internal.ads.S5) r1     // Catch:{ all -> 0x0078 }
            if (r1 == 0) goto L_0x007a
            android.app.Activity r1 = r1.f11755r     // Catch:{ all -> 0x0078 }
            monitor-exit(r2)     // Catch:{ all -> 0x0078 }
            goto L_0x007c
        L_0x0078:
            r0 = move-exception
            goto L_0x00d3
        L_0x007a:
            monitor-exit(r2)     // Catch:{ all -> 0x0078 }
            r1 = r3
        L_0x007c:
            if (r1 != 0) goto L_0x0097
            java.lang.String r1 = "ContentFetchThread: no activity. Sleeping."
            Q1.j.d(r1)     // Catch:{ InterruptedException -> 0x0094, Exception -> 0x0092 }
            java.lang.Object r1 = r8.f12349t     // Catch:{ InterruptedException -> 0x0094, Exception -> 0x0092 }
            monitor-enter(r1)     // Catch:{ InterruptedException -> 0x0094, Exception -> 0x0092 }
            r8.f12348s = r0     // Catch:{ all -> 0x008f }
            java.lang.String r0 = "ContentFetchThread: paused, pause = true"
            Q1.j.d(r0)     // Catch:{ all -> 0x008f }
            monitor-exit(r1)     // Catch:{ all -> 0x008f }
            goto L_0x00f3
        L_0x008f:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x008f }
            throw r0     // Catch:{ InterruptedException -> 0x0094, Exception -> 0x0092 }
        L_0x0092:
            r0 = move-exception
            goto L_0x00ff
        L_0x0094:
            r0 = move-exception
            goto L_0x010e
        L_0x0097:
            android.view.Window r0 = r1.getWindow()     // Catch:{ Exception -> 0x00b7 }
            if (r0 == 0) goto L_0x00c6
            android.view.Window r0 = r1.getWindow()     // Catch:{ Exception -> 0x00b7 }
            android.view.View r0 = r0.getDecorView()     // Catch:{ Exception -> 0x00b7 }
            if (r0 == 0) goto L_0x00c6
            android.view.Window r0 = r1.getWindow()     // Catch:{ Exception -> 0x00b7 }
            android.view.View r0 = r0.getDecorView()     // Catch:{ Exception -> 0x00b7 }
            r1 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r3 = r0.findViewById(r1)     // Catch:{ Exception -> 0x00b7 }
            goto L_0x00c6
        L_0x00b7:
            r0 = move-exception
            L1.m r1 = L1.m.f2706B     // Catch:{ InterruptedException -> 0x0094, Exception -> 0x0092 }
            com.google.android.gms.internal.ads.xd r1 = r1.f2714g     // Catch:{ InterruptedException -> 0x0094, Exception -> 0x0092 }
            java.lang.String r2 = "ContentFetchTask.extractContent"
            r1.h(r2, r0)     // Catch:{ InterruptedException -> 0x0094, Exception -> 0x0092 }
            java.lang.String r0 = "Failed getting root view of activity. Content not extracted."
            Q1.j.d(r0)     // Catch:{ InterruptedException -> 0x0094, Exception -> 0x0092 }
        L_0x00c6:
            if (r3 == 0) goto L_0x00f3
            com.google.android.gms.internal.ads.pw r0 = new com.google.android.gms.internal.ads.pw     // Catch:{ InterruptedException -> 0x0094, Exception -> 0x0092 }
            r1 = 4
            r2 = 0
            r0.<init>(r8, r3, r1, r2)     // Catch:{ InterruptedException -> 0x0094, Exception -> 0x0092 }
            r3.post(r0)     // Catch:{ InterruptedException -> 0x0094, Exception -> 0x0092 }
            goto L_0x00f3
        L_0x00d3:
            monitor-exit(r2)     // Catch:{ all -> 0x0078 }
            throw r0     // Catch:{ InterruptedException -> 0x0094, Exception -> 0x0092 }
        L_0x00d5:
            r1 = move-exception
            goto L_0x00da
        L_0x00d7:
            r1 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x00d7 }
            throw r1     // Catch:{ all -> 0x00d5 }
        L_0x00da:
            L1.m r2 = L1.m.f2706B     // Catch:{ InterruptedException -> 0x0094, Exception -> 0x0092 }
            com.google.android.gms.internal.ads.xd r2 = r2.f2714g     // Catch:{ InterruptedException -> 0x0094, Exception -> 0x0092 }
            java.lang.String r3 = "ContentFetchTask.isInForeground"
            r2.h(r3, r1)     // Catch:{ InterruptedException -> 0x0094, Exception -> 0x0092 }
        L_0x00e3:
            java.lang.String r1 = "ContentFetchTask: sleeping"
            Q1.j.d(r1)     // Catch:{ InterruptedException -> 0x0094, Exception -> 0x0092 }
            java.lang.Object r1 = r8.f12349t     // Catch:{ InterruptedException -> 0x0094, Exception -> 0x0092 }
            monitor-enter(r1)     // Catch:{ InterruptedException -> 0x0094, Exception -> 0x0092 }
            r8.f12348s = r0     // Catch:{ all -> 0x00fc }
            java.lang.String r0 = "ContentFetchThread: paused, pause = true"
            Q1.j.d(r0)     // Catch:{ all -> 0x00fc }
            monitor-exit(r1)     // Catch:{ all -> 0x00fc }
        L_0x00f3:
            int r0 = r8.f12351v     // Catch:{ InterruptedException -> 0x0094, Exception -> 0x0092 }
            int r0 = r0 * 1000
            long r0 = (long) r0     // Catch:{ InterruptedException -> 0x0094, Exception -> 0x0092 }
            java.lang.Thread.sleep(r0)     // Catch:{ InterruptedException -> 0x0094, Exception -> 0x0092 }
            goto L_0x0113
        L_0x00fc:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x00fc }
            throw r0     // Catch:{ InterruptedException -> 0x0094, Exception -> 0x0092 }
        L_0x00ff:
            java.lang.String r1 = "Error in ContentFetchTask"
            Q1.j.g(r1, r0)
            java.lang.String r1 = "ContentFetchTask.run"
            L1.m r2 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r2 = r2.f2714g
            r2.h(r1, r0)
            goto L_0x0113
        L_0x010e:
            java.lang.String r1 = "Error in ContentFetchTask"
            Q1.j.g(r1, r0)
        L_0x0113:
            java.lang.Object r0 = r8.f12349t
            monitor-enter(r0)
        L_0x0116:
            boolean r1 = r8.f12348s     // Catch:{ all -> 0x0125 }
            if (r1 == 0) goto L_0x0127
            java.lang.String r1 = "ContentFetchTask: waiting"
            Q1.j.d(r1)     // Catch:{ InterruptedException -> 0x0116 }
            java.lang.Object r1 = r8.f12349t     // Catch:{ InterruptedException -> 0x0116 }
            r1.wait()     // Catch:{ InterruptedException -> 0x0116 }
            goto L_0x0116
        L_0x0125:
            r1 = move-exception
            goto L_0x012a
        L_0x0127:
            monitor-exit(r0)     // Catch:{ all -> 0x0125 }
            goto L_0x0000
        L_0x012a:
            monitor-exit(r0)     // Catch:{ all -> 0x0125 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.V5.run():void");
    }
}
