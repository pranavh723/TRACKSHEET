package B2;

import android.content.BroadcastReceiver;

public final class i2 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1167a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1168b;

    public /* synthetic */ i2(int i6, Object obj) {
        this.f1167a = i6;
        this.f1168b = obj;
    }

    /* JADX WARNING: Removed duplicated region for block: B:104:0x0245  */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x026f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onReceive(android.content.Context r7, android.content.Intent r8) {
        /*
            r6 = this;
            int r0 = r6.f1167a
            switch(r0) {
                case 0: goto L_0x01f6;
                case 1: goto L_0x01a1;
                case 2: goto L_0x017d;
                case 3: goto L_0x0175;
                case 4: goto L_0x016c;
                case 5: goto L_0x015b;
                case 6: goto L_0x0140;
                case 7: goto L_0x0126;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.String r0 = "context"
            n5.h.e(r0, r7)
            java.lang.String r7 = "intent"
            n5.h.e(r7, r8)
            java.lang.Object r7 = r6.f1168b
            e1.a r7 = (e1.C2240a) r7
            int r0 = r7.f19318g
            switch(r0) {
                case 0: goto L_0x00cc;
                case 1: goto L_0x0073;
                default: goto L_0x0018;
            }
        L_0x0018:
            java.lang.String r0 = r8.getAction()
            if (r0 != 0) goto L_0x0020
            goto L_0x0125
        L_0x0020:
            Y0.A r0 = Y0.A.e()
            java.lang.String r1 = e1.i.f19333a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Received "
            r2.<init>(r3)
            java.lang.String r3 = r8.getAction()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r0.a(r1, r2)
            java.lang.String r8 = r8.getAction()
            if (r8 == 0) goto L_0x0125
            int r0 = r8.hashCode()
            r1 = -1181163412(0xffffffffb998e06c, float:-2.9158907E-4)
            if (r0 == r1) goto L_0x0062
            r1 = -730838620(0xffffffffd47049a4, float:-4.12811054E12)
            if (r0 == r1) goto L_0x0051
            goto L_0x0125
        L_0x0051:
            java.lang.String r0 = "android.intent.action.DEVICE_STORAGE_OK"
            boolean r8 = r8.equals(r0)
            if (r8 != 0) goto L_0x005b
            goto L_0x0125
        L_0x005b:
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            r7.b(r8)
            goto L_0x0125
        L_0x0062:
            java.lang.String r0 = "android.intent.action.DEVICE_STORAGE_LOW"
            boolean r8 = r8.equals(r0)
            if (r8 != 0) goto L_0x006c
            goto L_0x0125
        L_0x006c:
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r7.b(r8)
            goto L_0x0125
        L_0x0073:
            java.lang.String r0 = r8.getAction()
            if (r0 != 0) goto L_0x007b
            goto L_0x0125
        L_0x007b:
            Y0.A r0 = Y0.A.e()
            java.lang.String r1 = e1.c.f19320a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Received "
            r2.<init>(r3)
            java.lang.String r3 = r8.getAction()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r0.a(r1, r2)
            java.lang.String r8 = r8.getAction()
            if (r8 == 0) goto L_0x0125
            int r0 = r8.hashCode()
            r1 = -1980154005(0xffffffff89f93f6b, float:-6.0004207E-33)
            if (r0 == r1) goto L_0x00bd
            r1 = 490310653(0x1d398bfd, float:2.4556918E-21)
            if (r0 == r1) goto L_0x00ac
            goto L_0x0125
        L_0x00ac:
            java.lang.String r0 = "android.intent.action.BATTERY_LOW"
            boolean r8 = r8.equals(r0)
            if (r8 != 0) goto L_0x00b6
            goto L_0x0125
        L_0x00b6:
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r7.b(r8)
            goto L_0x0125
        L_0x00bd:
            java.lang.String r0 = "android.intent.action.BATTERY_OKAY"
            boolean r8 = r8.equals(r0)
            if (r8 != 0) goto L_0x00c6
            goto L_0x0125
        L_0x00c6:
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            r7.b(r8)
            goto L_0x0125
        L_0x00cc:
            java.lang.String r8 = r8.getAction()
            if (r8 != 0) goto L_0x00d3
            goto L_0x0125
        L_0x00d3:
            Y0.A r0 = Y0.A.e()
            java.lang.String r1 = e1.b.f19319a
            java.lang.String r2 = "Received "
            java.lang.String r2 = r2.concat(r8)
            r0.a(r1, r2)
            int r0 = r8.hashCode()
            switch(r0) {
                case -1886648615: goto L_0x0117;
                case -54942926: goto L_0x0108;
                case 948344062: goto L_0x00f9;
                case 1019184907: goto L_0x00ea;
                default: goto L_0x00e9;
            }
        L_0x00e9:
            goto L_0x0125
        L_0x00ea:
            java.lang.String r0 = "android.intent.action.ACTION_POWER_CONNECTED"
            boolean r8 = r8.equals(r0)
            if (r8 != 0) goto L_0x00f3
            goto L_0x0125
        L_0x00f3:
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            r7.b(r8)
            goto L_0x0125
        L_0x00f9:
            java.lang.String r0 = "android.os.action.CHARGING"
            boolean r8 = r8.equals(r0)
            if (r8 != 0) goto L_0x0102
            goto L_0x0125
        L_0x0102:
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            r7.b(r8)
            goto L_0x0125
        L_0x0108:
            java.lang.String r0 = "android.os.action.DISCHARGING"
            boolean r8 = r8.equals(r0)
            if (r8 != 0) goto L_0x0111
            goto L_0x0125
        L_0x0111:
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r7.b(r8)
            goto L_0x0125
        L_0x0117:
            java.lang.String r0 = "android.intent.action.ACTION_POWER_DISCONNECTED"
            boolean r8 = r8.equals(r0)
            if (r8 != 0) goto L_0x0120
            goto L_0x0125
        L_0x0120:
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r7.b(r8)
        L_0x0125:
            return
        L_0x0126:
            boolean r0 = r6.isInitialStickyBroadcast()
            if (r0 != 0) goto L_0x013f
            java.lang.Object r0 = r6.f1168b
            com.google.android.gms.internal.ads.Yb r0 = (com.google.android.gms.internal.ads.C0862Yb) r0
            java.lang.Object r1 = r0.f12880z
            com.google.android.gms.internal.ads.ym r1 = (com.google.android.gms.internal.ads.C1960ym) r1
            java.lang.Object r2 = r0.f12879y
            com.google.android.gms.internal.ads.iq r2 = (com.google.android.gms.internal.ads.C1262iq) r2
            com.google.android.gms.internal.ads.IE r7 = com.google.android.gms.internal.ads.IE.c(r7, r8, r1, r2)
            r0.i(r7)
        L_0x013f:
            return
        L_0x0140:
            java.lang.String r7 = "android.media.AUDIO_BECOMING_NOISY"
            java.lang.String r8 = r8.getAction()
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L_0x015a
            com.google.android.gms.internal.ads.f r7 = new com.google.android.gms.internal.ads.f
            r8 = 10
            r7.<init>(r8)
            java.lang.Object r8 = r6.f1168b
            com.google.android.gms.internal.ads.Yn r8 = (com.google.android.gms.internal.ads.Yn) r8
            r8.b(r7)
        L_0x015a:
            return
        L_0x015b:
            java.lang.Object r8 = r6.f1168b
            com.google.android.gms.internal.ads.Jm r8 = (com.google.android.gms.internal.ads.Jm) r8
            java.util.concurrent.Executor r8 = r8.f10447a
            com.google.android.gms.internal.ads.pw r0 = new com.google.android.gms.internal.ads.pw
            r1 = 29
            r0.<init>(r1, r6, r7)
            r8.execute(r0)
            return
        L_0x016c:
            r7 = 3
            java.lang.Object r8 = r6.f1168b
            com.google.android.gms.internal.ads.M5 r8 = (com.google.android.gms.internal.ads.M5) r8
            r8.c(r7)
            return
        L_0x0175:
            java.lang.Object r7 = r6.f1168b
            com.google.android.gms.internal.ads.l5 r7 = (com.google.android.gms.internal.ads.C1365l5) r7
            r7.c()
            return
        L_0x017d:
            java.lang.String r7 = r8.getAction()
            java.lang.String r0 = "android.intent.action.USER_PRESENT"
            boolean r7 = java.util.Objects.equals(r7, r0)
            java.lang.Object r0 = r6.f1168b
            P1.K r0 = (P1.K) r0
            if (r7 == 0) goto L_0x0191
            r7 = 1
            r0.f4525e = r7
            goto L_0x01a0
        L_0x0191:
            java.lang.String r7 = r8.getAction()
            java.lang.String r8 = "android.intent.action.SCREEN_OFF"
            boolean r7 = r8.equals(r7)
            if (r7 == 0) goto L_0x01a0
            r7 = 0
            r0.f4525e = r7
        L_0x01a0:
            return
        L_0x01a1:
            java.lang.Object r0 = r6.f1168b
            E0.b r0 = (E0.b) r0
            monitor-enter(r0)
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ all -> 0x01dd }
            r1.<init>()     // Catch:{ all -> 0x01dd }
            java.lang.Object r2 = r0.f1766v     // Catch:{ all -> 0x01dd }
            java.util.WeakHashMap r2 = (java.util.WeakHashMap) r2     // Catch:{ all -> 0x01dd }
            java.util.Set r2 = r2.entrySet()     // Catch:{ all -> 0x01dd }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x01dd }
        L_0x01b7:
            boolean r3 = r2.hasNext()     // Catch:{ all -> 0x01dd }
            if (r3 == 0) goto L_0x01df
            java.lang.Object r3 = r2.next()     // Catch:{ all -> 0x01dd }
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3     // Catch:{ all -> 0x01dd }
            java.lang.Object r4 = r3.getValue()     // Catch:{ all -> 0x01dd }
            android.content.IntentFilter r4 = (android.content.IntentFilter) r4     // Catch:{ all -> 0x01dd }
            java.lang.String r5 = r8.getAction()     // Catch:{ all -> 0x01dd }
            boolean r4 = r4.hasAction(r5)     // Catch:{ all -> 0x01dd }
            if (r4 == 0) goto L_0x01b7
            java.lang.Object r3 = r3.getKey()     // Catch:{ all -> 0x01dd }
            android.content.BroadcastReceiver r3 = (android.content.BroadcastReceiver) r3     // Catch:{ all -> 0x01dd }
            r1.add(r3)     // Catch:{ all -> 0x01dd }
            goto L_0x01b7
        L_0x01dd:
            r7 = move-exception
            goto L_0x01f4
        L_0x01df:
            int r2 = r1.size()     // Catch:{ all -> 0x01dd }
            r3 = 0
        L_0x01e4:
            if (r3 >= r2) goto L_0x01f2
            java.lang.Object r4 = r1.get(r3)     // Catch:{ all -> 0x01dd }
            android.content.BroadcastReceiver r4 = (android.content.BroadcastReceiver) r4     // Catch:{ all -> 0x01dd }
            r4.onReceive(r7, r8)     // Catch:{ all -> 0x01dd }
            int r3 = r3 + 1
            goto L_0x01e4
        L_0x01f2:
            monitor-exit(r0)
            return
        L_0x01f4:
            monitor-exit(r0)     // Catch:{ all -> 0x01dd }
            throw r7
        L_0x01f6:
            java.lang.Object r7 = r6.f1168b
            B2.z0 r7 = (B2.C0088z0) r7
            if (r8 != 0) goto L_0x020a
            B2.Z r7 = r7.f1414w
            B2.C0088z0.l(r7)
            java.lang.String r8 = "App receiver called with null intent"
            B2.X r7 = r7.f902A
            r7.f(r8)
            goto L_0x0298
        L_0x020a:
            java.lang.String r8 = r8.getAction()
            if (r8 != 0) goto L_0x021e
            B2.Z r7 = r7.f1414w
            B2.C0088z0.l(r7)
            java.lang.String r8 = "App receiver called with null action"
            B2.X r7 = r7.f902A
            r7.f(r8)
            goto L_0x0298
        L_0x021e:
            int r0 = r8.hashCode()
            r1 = -1928239649(0xffffffff8d1165df, float:-4.4804198E-31)
            r2 = 1
            if (r0 == r1) goto L_0x0238
            r1 = 1279883384(0x4c497878, float:5.2814304E7)
            if (r0 == r1) goto L_0x022e
            goto L_0x0242
        L_0x022e:
            java.lang.String r0 = "com.google.android.gms.measurement.BATCHES_AVAILABLE"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L_0x0242
            r8 = r2
            goto L_0x0243
        L_0x0238:
            java.lang.String r0 = "com.google.android.gms.measurement.TRIGGERS_AVAILABLE"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L_0x0242
            r8 = 0
            goto L_0x0243
        L_0x0242:
            r8 = -1
        L_0x0243:
            if (r8 == 0) goto L_0x026f
            if (r8 == r2) goto L_0x0254
            B2.Z r7 = r7.f1414w
            B2.C0088z0.l(r7)
            java.lang.String r8 = "App receiver called with unknown action"
            B2.X r7 = r7.f902A
            r7.f(r8)
            goto L_0x0298
        L_0x0254:
            B2.Z r8 = r7.f1414w
            B2.C0088z0.l(r8)
            java.lang.String r0 = "[sgtm] App Receiver notified batches are available"
            B2.X r8 = r8.f906F
            r8.f(r0)
            B2.v0 r7 = r7.f1415x
            B2.C0088z0.l(r7)
            B2.e0 r8 = new B2.e0
            r0 = 5
            r8.<init>((int) r0, (java.lang.Object) r6)
            r7.A(r8)
            goto L_0x0298
        L_0x026f:
            com.google.android.gms.internal.measurement.O3.a()
            B2.h r8 = r7.f1412u
            r0 = 0
            B2.G r1 = B2.H.f677Q0
            boolean r8 = r8.B(r0, r1)
            if (r8 != 0) goto L_0x027e
            goto L_0x0298
        L_0x027e:
            B2.Z r8 = r7.f1414w
            B2.C0088z0.l(r8)
            java.lang.String r0 = "App receiver notified triggers are available"
            B2.X r8 = r8.f906F
            r8.f(r0)
            B2.v0 r8 = r7.f1415x
            B2.C0088z0.l(r8)
            B2.e0 r0 = new B2.e0
            r1 = 6
            r0.<init>((int) r1, (java.lang.Object) r7)
            r8.A(r0)
        L_0x0298:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.i2.onReceive(android.content.Context, android.content.Intent):void");
    }

    public /* synthetic */ i2(int i6, Object obj, boolean z3) {
        this.f1167a = i6;
        this.f1168b = obj;
    }
}
