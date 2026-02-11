package com.google.android.gms.internal.ads;

import M1.C0171w0;
import android.content.Context;
import java.util.HashSet;

public final class Nq implements C1911xh {

    /* renamed from: r  reason: collision with root package name */
    public final HashSet f11158r = new HashSet();

    /* renamed from: s  reason: collision with root package name */
    public final Context f11159s;

    /* renamed from: t  reason: collision with root package name */
    public final C1995zd f11160t;

    public Nq(Context context, C1995zd zdVar) {
        this.f11159s = context;
        this.f11160t = zdVar;
    }

    public final synchronized void O(C0171w0 w0Var) {
        if (w0Var.f3040r != 3) {
            C1995zd zdVar = this.f11160t;
            HashSet hashSet = this.f11158r;
            synchronized (zdVar.f18013a) {
                zdVar.f18017e.addAll(hashSet);
            }
        }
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
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    /* JADX WARNING: CFG modification limit reached, blocks count: 193 */
    public final android.os.Bundle a() {
        /*
            r14 = this;
            com.google.android.gms.internal.ads.zd r0 = r14.f11160t
            android.content.Context r1 = r14.f11159s
            r0.getClass()
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.lang.Object r3 = r0.f18013a
            monitor-enter(r3)
            java.util.HashSet r4 = r0.f18017e     // Catch:{ all -> 0x01b7 }
            r2.addAll(r4)     // Catch:{ all -> 0x01b7 }
            java.util.HashSet r4 = r0.f18017e     // Catch:{ all -> 0x01b7 }
            r4.clear()     // Catch:{ all -> 0x01b7 }
            monitor-exit(r3)     // Catch:{ all -> 0x01b7 }
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            com.google.android.gms.internal.ads.yd r4 = r0.f18016d
            com.google.android.gms.internal.ads.Xi r5 = r0.f18015c
            monitor-enter(r5)
            java.lang.Object r6 = r5.f12734t     // Catch:{ all -> 0x01b5 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x01b5 }
            monitor-exit(r5)
            java.lang.Object r7 = r4.f17766f
            monitor-enter(r7)
            android.os.Bundle r5 = new android.os.Bundle     // Catch:{ all -> 0x0041 }
            r5.<init>()     // Catch:{ all -> 0x0041 }
            P1.H r8 = r4.f17768h     // Catch:{ all -> 0x0041 }
            boolean r8 = r8.k()     // Catch:{ all -> 0x0041 }
            if (r8 != 0) goto L_0x0044
            java.lang.String r8 = "session_id"
            java.lang.String r9 = r4.f17767g     // Catch:{ all -> 0x0041 }
            r5.putString(r8, r9)     // Catch:{ all -> 0x0041 }
            goto L_0x0044
        L_0x0041:
            r0 = move-exception
            goto L_0x01b1
        L_0x0044:
            java.lang.String r8 = "basets"
            long r9 = r4.f17762b     // Catch:{ all -> 0x0041 }
            r5.putLong(r8, r9)     // Catch:{ all -> 0x0041 }
            java.lang.String r8 = "currts"
            long r9 = r4.f17761a     // Catch:{ all -> 0x0041 }
            r5.putLong(r8, r9)     // Catch:{ all -> 0x0041 }
            java.lang.String r8 = "seq_num"
            r5.putString(r8, r6)     // Catch:{ all -> 0x0041 }
            java.lang.String r6 = "preqs"
            int r8 = r4.f17763c     // Catch:{ all -> 0x0041 }
            r5.putInt(r6, r8)     // Catch:{ all -> 0x0041 }
            java.lang.String r6 = "preqs_in_session"
            int r8 = r4.f17764d     // Catch:{ all -> 0x0041 }
            r5.putInt(r6, r8)     // Catch:{ all -> 0x0041 }
            java.lang.String r6 = "time_in_session"
            long r8 = r4.f17765e     // Catch:{ all -> 0x0041 }
            r5.putLong(r6, r8)     // Catch:{ all -> 0x0041 }
            java.lang.String r6 = "pclick"
            int r8 = r4.f17769i     // Catch:{ all -> 0x0041 }
            r5.putInt(r6, r8)     // Catch:{ all -> 0x0041 }
            java.lang.String r6 = "pimp"
            int r8 = r4.j     // Catch:{ all -> 0x0041 }
            r5.putInt(r6, r8)     // Catch:{ all -> 0x0041 }
            java.lang.String r6 = "support_transparent_background"
            int r8 = com.google.android.gms.internal.ads.C1686sc.f16444a     // Catch:{ all -> 0x0041 }
            android.content.Context r8 = r1.getApplicationContext()     // Catch:{ all -> 0x0041 }
            if (r8 != 0) goto L_0x0085
            goto L_0x0086
        L_0x0085:
            r1 = r8
        L_0x0086:
            android.content.res.Resources r8 = r1.getResources()     // Catch:{ all -> 0x0041 }
            java.lang.String r9 = "Theme.Translucent"
            java.lang.String r10 = "style"
            java.lang.String r11 = "android"
            int r8 = r8.getIdentifier(r9, r10, r11)     // Catch:{ all -> 0x0041 }
            r9 = 0
            if (r8 != 0) goto L_0x009e
            java.lang.String r1 = "Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad."
            Q1.j.h(r1)     // Catch:{ all -> 0x0041 }
        L_0x009c:
            r1 = r9
            goto L_0x00c8
        L_0x009e:
            android.content.ComponentName r10 = new android.content.ComponentName     // Catch:{ all -> 0x0041 }
            java.lang.String r11 = r1.getPackageName()     // Catch:{ all -> 0x0041 }
            java.lang.String r12 = "com.google.android.gms.ads.AdActivity"
            r10.<init>(r11, r12)     // Catch:{ all -> 0x0041 }
            android.content.pm.PackageManager r1 = r1.getPackageManager()     // Catch:{ NameNotFoundException -> 0x00bd }
            android.content.pm.ActivityInfo r1 = r1.getActivityInfo(r10, r9)     // Catch:{ NameNotFoundException -> 0x00bd }
            int r1 = r1.theme     // Catch:{ NameNotFoundException -> 0x00bd }
            if (r8 != r1) goto L_0x00b7
            r1 = 1
            goto L_0x00c8
        L_0x00b7:
            java.lang.String r1 = "Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad."
            Q1.j.h(r1)     // Catch:{ NameNotFoundException -> 0x00bd }
            goto L_0x009c
        L_0x00bd:
            java.lang.String r1 = "Fail to fetch AdActivity theme"
            Q1.j.i(r1)     // Catch:{ all -> 0x0041 }
            java.lang.String r1 = "Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad."
            Q1.j.h(r1)     // Catch:{ all -> 0x0041 }
            goto L_0x009c
        L_0x00c8:
            r5.putBoolean(r6, r1)     // Catch:{ all -> 0x0041 }
            java.lang.String r1 = "consent_form_action_identifier"
            java.lang.Object r6 = r4.f17766f     // Catch:{ all -> 0x0041 }
            monitor-enter(r6)     // Catch:{ all -> 0x0041 }
            int r4 = r4.f17770k     // Catch:{ all -> 0x01ae }
            monitor-exit(r6)     // Catch:{ all -> 0x01ae }
            r5.putInt(r1, r4)     // Catch:{ all -> 0x0041 }
            monitor-exit(r7)     // Catch:{ all -> 0x0041 }
            java.lang.String r1 = "app"
            r3.putBundle(r1, r5)
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.util.HashSet r0 = r0.f18018f
            java.util.Iterator r0 = r0.iterator()
            boolean r4 = r0.hasNext()
            if (r4 != 0) goto L_0x01a1
            java.lang.String r0 = "slots"
            r3.putBundle(r0, r1)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r1 = r2.iterator()
        L_0x00fb:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x018c
            java.lang.Object r4 = r1.next()
            com.google.android.gms.internal.ads.ud r4 = (com.google.android.gms.internal.ads.C1775ud) r4
            java.lang.Object r5 = r4.f16929d
            monitor-enter(r5)
            android.os.Bundle r6 = new android.os.Bundle     // Catch:{ all -> 0x017d }
            r6.<init>()     // Catch:{ all -> 0x017d }
            java.lang.String r7 = "seq_num"
            java.lang.String r8 = r4.f16930e     // Catch:{ all -> 0x017d }
            r6.putString(r7, r8)     // Catch:{ all -> 0x017d }
            java.lang.String r7 = "slotid"
            java.lang.String r8 = r4.f16931f     // Catch:{ all -> 0x017d }
            r6.putString(r7, r8)     // Catch:{ all -> 0x017d }
            java.lang.String r7 = "ismediation"
            r6.putBoolean(r7, r9)     // Catch:{ all -> 0x017d }
            java.lang.String r7 = "treq"
            long r10 = r4.j     // Catch:{ all -> 0x017d }
            r6.putLong(r7, r10)     // Catch:{ all -> 0x017d }
            java.lang.String r7 = "tresponse"
            long r10 = r4.f16935k     // Catch:{ all -> 0x017d }
            r6.putLong(r7, r10)     // Catch:{ all -> 0x017d }
            java.lang.String r7 = "timp"
            long r10 = r4.f16932g     // Catch:{ all -> 0x017d }
            r6.putLong(r7, r10)     // Catch:{ all -> 0x017d }
            java.lang.String r7 = "tload"
            long r10 = r4.f16933h     // Catch:{ all -> 0x017d }
            r6.putLong(r7, r10)     // Catch:{ all -> 0x017d }
            java.lang.String r7 = "pcc"
            long r10 = r4.f16934i     // Catch:{ all -> 0x017d }
            r6.putLong(r7, r10)     // Catch:{ all -> 0x017d }
            java.lang.String r7 = "tfetch"
            r10 = -1
            r6.putLong(r7, r10)     // Catch:{ all -> 0x017d }
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch:{ all -> 0x017d }
            r7.<init>()     // Catch:{ all -> 0x017d }
            java.util.LinkedList r4 = r4.f16928c     // Catch:{ all -> 0x017d }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ all -> 0x017d }
        L_0x0157:
            boolean r8 = r4.hasNext()     // Catch:{ all -> 0x017d }
            if (r8 == 0) goto L_0x017f
            java.lang.Object r8 = r4.next()     // Catch:{ all -> 0x017d }
            com.google.android.gms.internal.ads.td r8 = (com.google.android.gms.internal.ads.C1731td) r8     // Catch:{ all -> 0x017d }
            r8.getClass()     // Catch:{ all -> 0x017d }
            android.os.Bundle r10 = new android.os.Bundle     // Catch:{ all -> 0x017d }
            r10.<init>()     // Catch:{ all -> 0x017d }
            java.lang.String r11 = "topen"
            long r12 = r8.f16720a     // Catch:{ all -> 0x017d }
            r10.putLong(r11, r12)     // Catch:{ all -> 0x017d }
            java.lang.String r11 = "tclose"
            long r12 = r8.f16721b     // Catch:{ all -> 0x017d }
            r10.putLong(r11, r12)     // Catch:{ all -> 0x017d }
            r7.add(r10)     // Catch:{ all -> 0x017d }
            goto L_0x0157
        L_0x017d:
            r0 = move-exception
            goto L_0x018a
        L_0x017f:
            java.lang.String r4 = "tclick"
            r6.putParcelableArrayList(r4, r7)     // Catch:{ all -> 0x017d }
            monitor-exit(r5)     // Catch:{ all -> 0x017d }
            r0.add(r6)
            goto L_0x00fb
        L_0x018a:
            monitor-exit(r5)     // Catch:{ all -> 0x017d }
            throw r0
        L_0x018c:
            java.lang.String r1 = "ads"
            r3.putParcelableArrayList(r1, r0)
            monitor-enter(r14)
            java.util.HashSet r0 = r14.f11158r     // Catch:{ all -> 0x019e }
            r0.clear()     // Catch:{ all -> 0x019e }
            java.util.HashSet r0 = r14.f11158r     // Catch:{ all -> 0x019e }
            r0.addAll(r2)     // Catch:{ all -> 0x019e }
            monitor-exit(r14)
            return r3
        L_0x019e:
            r0 = move-exception
            monitor-exit(r14)     // Catch:{ all -> 0x019e }
            throw r0
        L_0x01a1:
            java.lang.Object r0 = r0.next()
            r0.getClass()
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
        L_0x01ae:
            r0 = move-exception
            monitor-exit(r6)     // Catch:{ all -> 0x01ae }
            throw r0     // Catch:{ all -> 0x0041 }
        L_0x01b1:
            monitor-exit(r7)     // Catch:{ all -> 0x0041 }
            throw r0
        L_0x01b3:
            monitor-exit(r5)     // Catch:{ all -> 0x01b5 }
            throw r0
        L_0x01b5:
            r0 = move-exception
            goto L_0x01b3
        L_0x01b7:
            r0 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x01b7 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Nq.a():android.os.Bundle");
    }
}
