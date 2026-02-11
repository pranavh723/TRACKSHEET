package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import io.flutter.plugins.firebase.analytics.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.ao  reason: case insensitive filesystem */
public final class C0908ao extends E5 implements C1510ob {

    /* renamed from: v  reason: collision with root package name */
    public static final /* synthetic */ int f13303v = 0;

    /* renamed from: r  reason: collision with root package name */
    public final C0731Fd f13304r;

    /* renamed from: s  reason: collision with root package name */
    public final JSONObject f13305s;

    /* renamed from: t  reason: collision with root package name */
    public final long f13306t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f13307u = false;

    public C0908ao(String str, C1422mb mbVar, C0731Fd fd, long j) {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback");
        JSONObject jSONObject = new JSONObject();
        this.f13305s = jSONObject;
        this.f13304r = fd;
        this.f13306t = j;
        try {
            jSONObject.put("adapter_version", mbVar.c().toString());
            jSONObject.put("sdk_version", mbVar.f().toString());
            jSONObject.put(Constants.NAME, str);
        } catch (RemoteException | NullPointerException | JSONException unused) {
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
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final boolean b4(int r8, android.os.Parcel r9, android.os.Parcel r10) {
        /*
            r7 = this;
            r0 = 2
            r1 = 0
            r2 = 1
            if (r8 == r2) goto L_0x0032
            if (r8 == r0) goto L_0x0022
            r3 = 3
            if (r8 == r3) goto L_0x000b
            return r1
        L_0x000b:
            android.os.Parcelable$Creator<M1.w0> r8 = M1.C0171w0.CREATOR
            android.os.Parcelable r8 = com.google.android.gms.internal.ads.F5.a(r9, r8)
            M1.w0 r8 = (M1.C0171w0) r8
            com.google.android.gms.internal.ads.F5.b(r9)
            monitor-enter(r7)
            java.lang.String r8 = r8.f3041s     // Catch:{ all -> 0x001f }
            r7.c4(r0, r8)     // Catch:{ all -> 0x001f }
            monitor-exit(r7)
            goto L_0x009e
        L_0x001f:
            r8 = move-exception
            monitor-exit(r7)     // Catch:{ all -> 0x001f }
            throw r8
        L_0x0022:
            java.lang.String r8 = r9.readString()
            com.google.android.gms.internal.ads.F5.b(r9)
            monitor-enter(r7)
            r7.c4(r0, r8)     // Catch:{ all -> 0x002f }
            monitor-exit(r7)
            goto L_0x009e
        L_0x002f:
            r8 = move-exception
            monitor-exit(r7)     // Catch:{ all -> 0x002f }
            throw r8
        L_0x0032:
            java.lang.String r8 = r9.readString()
            com.google.android.gms.internal.ads.F5.b(r9)
            monitor-enter(r7)
            boolean r9 = r7.f13307u     // Catch:{ all -> 0x004d }
            if (r9 == 0) goto L_0x0040
        L_0x003e:
            monitor-exit(r7)
            goto L_0x009e
        L_0x0040:
            if (r8 != 0) goto L_0x004f
            java.lang.String r8 = "Adapter returned null signals"
            monitor-enter(r7)     // Catch:{ all -> 0x004d }
            r7.c4(r0, r8)     // Catch:{ all -> 0x004a }
            monitor-exit(r7)     // Catch:{ all -> 0x004d }
            goto L_0x003e
        L_0x004a:
            r8 = move-exception
            monitor-exit(r7)     // Catch:{ all -> 0x004a }
            throw r8     // Catch:{ all -> 0x004d }
        L_0x004d:
            r8 = move-exception
            goto L_0x00a2
        L_0x004f:
            org.json.JSONObject r9 = r7.f13305s     // Catch:{ JSONException -> 0x0094 }
            java.lang.String r0 = "signals"
            r9.put(r0, r8)     // Catch:{ JSONException -> 0x0094 }
            com.google.android.gms.internal.ads.D7 r8 = com.google.android.gms.internal.ads.H7.f9845D1     // Catch:{ JSONException -> 0x0094 }
            M1.r r9 = M1.r.f3035d     // Catch:{ JSONException -> 0x0094 }
            com.google.android.gms.internal.ads.F7 r0 = r9.f3038c     // Catch:{ JSONException -> 0x0094 }
            java.lang.Object r8 = r0.a(r8)     // Catch:{ JSONException -> 0x0094 }
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ JSONException -> 0x0094 }
            boolean r8 = r8.booleanValue()     // Catch:{ JSONException -> 0x0094 }
            if (r8 == 0) goto L_0x007d
            org.json.JSONObject r8 = r7.f13305s     // Catch:{ JSONException -> 0x0094 }
            java.lang.String r0 = "latency"
            L1.m r3 = L1.m.f2706B     // Catch:{ JSONException -> 0x0094 }
            m2.a r3 = r3.j     // Catch:{ JSONException -> 0x0094 }
            r3.getClass()     // Catch:{ JSONException -> 0x0094 }
            long r3 = android.os.SystemClock.elapsedRealtime()     // Catch:{ JSONException -> 0x0094 }
            long r5 = r7.f13306t     // Catch:{ JSONException -> 0x0094 }
            long r3 = r3 - r5
            r8.put(r0, r3)     // Catch:{ JSONException -> 0x0094 }
        L_0x007d:
            com.google.android.gms.internal.ads.D7 r8 = com.google.android.gms.internal.ads.H7.f9838C1     // Catch:{ JSONException -> 0x0094 }
            com.google.android.gms.internal.ads.F7 r9 = r9.f3038c     // Catch:{ JSONException -> 0x0094 }
            java.lang.Object r8 = r9.a(r8)     // Catch:{ JSONException -> 0x0094 }
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ JSONException -> 0x0094 }
            boolean r8 = r8.booleanValue()     // Catch:{ JSONException -> 0x0094 }
            if (r8 == 0) goto L_0x0094
            org.json.JSONObject r8 = r7.f13305s     // Catch:{ JSONException -> 0x0094 }
            java.lang.String r9 = "signal_error_code"
            r8.put(r9, r1)     // Catch:{ JSONException -> 0x0094 }
        L_0x0094:
            com.google.android.gms.internal.ads.Fd r8 = r7.f13304r     // Catch:{ all -> 0x004d }
            org.json.JSONObject r9 = r7.f13305s     // Catch:{ all -> 0x004d }
            r8.b(r9)     // Catch:{ all -> 0x004d }
            r7.f13307u = r2     // Catch:{ all -> 0x004d }
            monitor-exit(r7)
        L_0x009e:
            r10.writeNoException()
            return r2
        L_0x00a2:
            monitor-exit(r7)     // Catch:{ all -> 0x004d }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0908ao.b4(int, android.os.Parcel, android.os.Parcel):boolean");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(9:6|7|(1:9)|12|(1:14)|15|16|17|18) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x004f */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void c4(int r7, java.lang.String r8) {
        /*
            r6 = this;
            monitor-enter(r6)
            boolean r0 = r6.f13307u     // Catch:{ all -> 0x0036 }
            if (r0 == 0) goto L_0x0007
            monitor-exit(r6)
            return
        L_0x0007:
            org.json.JSONObject r0 = r6.f13305s     // Catch:{ JSONException -> 0x004f }
            java.lang.String r1 = "signal_error"
            r0.put(r1, r8)     // Catch:{ JSONException -> 0x004f }
            com.google.android.gms.internal.ads.D7 r8 = com.google.android.gms.internal.ads.H7.f9845D1     // Catch:{ JSONException -> 0x004f }
            M1.r r0 = M1.r.f3035d     // Catch:{ JSONException -> 0x004f }
            com.google.android.gms.internal.ads.F7 r1 = r0.f3038c     // Catch:{ JSONException -> 0x004f }
            java.lang.Object r8 = r1.a(r8)     // Catch:{ JSONException -> 0x004f }
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ JSONException -> 0x004f }
            boolean r8 = r8.booleanValue()     // Catch:{ JSONException -> 0x004f }
            if (r8 == 0) goto L_0x0038
            org.json.JSONObject r8 = r6.f13305s     // Catch:{ JSONException -> 0x004f }
            java.lang.String r1 = "latency"
            L1.m r2 = L1.m.f2706B     // Catch:{ JSONException -> 0x004f }
            m2.a r2 = r2.j     // Catch:{ JSONException -> 0x004f }
            r2.getClass()     // Catch:{ JSONException -> 0x004f }
            long r2 = android.os.SystemClock.elapsedRealtime()     // Catch:{ JSONException -> 0x004f }
            long r4 = r6.f13306t     // Catch:{ JSONException -> 0x004f }
            long r2 = r2 - r4
            r8.put(r1, r2)     // Catch:{ JSONException -> 0x004f }
            goto L_0x0038
        L_0x0036:
            r7 = move-exception
            goto L_0x005b
        L_0x0038:
            com.google.android.gms.internal.ads.D7 r8 = com.google.android.gms.internal.ads.H7.f9838C1     // Catch:{ JSONException -> 0x004f }
            com.google.android.gms.internal.ads.F7 r0 = r0.f3038c     // Catch:{ JSONException -> 0x004f }
            java.lang.Object r8 = r0.a(r8)     // Catch:{ JSONException -> 0x004f }
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ JSONException -> 0x004f }
            boolean r8 = r8.booleanValue()     // Catch:{ JSONException -> 0x004f }
            if (r8 == 0) goto L_0x004f
            org.json.JSONObject r8 = r6.f13305s     // Catch:{ JSONException -> 0x004f }
            java.lang.String r0 = "signal_error_code"
            r8.put(r0, r7)     // Catch:{ JSONException -> 0x004f }
        L_0x004f:
            com.google.android.gms.internal.ads.Fd r7 = r6.f13304r     // Catch:{ all -> 0x0036 }
            org.json.JSONObject r8 = r6.f13305s     // Catch:{ all -> 0x0036 }
            r7.b(r8)     // Catch:{ all -> 0x0036 }
            r7 = 1
            r6.f13307u = r7     // Catch:{ all -> 0x0036 }
            monitor-exit(r6)
            return
        L_0x005b:
            monitor-exit(r6)     // Catch:{ all -> 0x0036 }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0908ao.c4(int, java.lang.String):void");
    }
}
