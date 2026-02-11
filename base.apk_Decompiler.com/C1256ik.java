package com.google.android.gms.internal.ads;

import M1.C0142h0;
import M1.C0156o0;
import M1.C0165t0;
import M1.C0173x0;
import M1.K0;
import M1.r;
import Q1.j;
import android.os.Bundle;
import android.os.RemoteException;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p2.C2573a;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.ik  reason: case insensitive filesystem */
public final class C1256ik extends E5 implements C1281j9 {

    /* renamed from: r  reason: collision with root package name */
    public final String f14582r;

    /* renamed from: s  reason: collision with root package name */
    public final C1386lj f14583s;

    /* renamed from: t  reason: collision with root package name */
    public final C1562pj f14584t;

    /* renamed from: u  reason: collision with root package name */
    public final Yk f14585u;

    public C1256ik(String str, C1386lj ljVar, C1562pj pjVar, Yk yk) {
        super("com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd");
        this.f14582r = str;
        this.f14583s = ljVar;
        this.f14584t = pjVar;
        this.f14585u = yk;
    }

    public final String B() {
        String c2;
        C1562pj pjVar = this.f14584t;
        synchronized (pjVar) {
            c2 = pjVar.c("price");
        }
        return c2;
    }

    public final void R2(C0156o0 o0Var) {
        try {
            if (!o0Var.c()) {
                this.f14585u.b();
            }
        } catch (RemoteException e4) {
            j.e("Error in making CSI ping for reporting paid event callback", e4);
        }
        C1386lj ljVar = this.f14583s;
        synchronized (ljVar) {
            ljVar.f15083D.f14600r.set(o0Var);
        }
    }

    public final String a() {
        return this.f14584t.q();
    }

    public final double b() {
        double d6;
        C1562pj pjVar = this.f14584t;
        synchronized (pjVar) {
            d6 = pjVar.f15947r;
        }
        return d6;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: com.google.android.gms.internal.ads.h9} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: M1.f0} */
    /* JADX WARNING: type inference failed for: r2v0 */
    /* JADX WARNING: type inference failed for: r2v8 */
    /* JADX WARNING: type inference failed for: r2v12 */
    /* JADX WARNING: type inference failed for: r2v13 */
    /* JADX WARNING: type inference failed for: r2v14 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b4(int r6, android.os.Parcel r7, android.os.Parcel r8) {
        /*
            r5 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            switch(r6) {
                case 2: goto L_0x026c;
                case 3: goto L_0x025c;
                case 4: goto L_0x024f;
                case 5: goto L_0x023f;
                case 6: goto L_0x0232;
                case 7: goto L_0x0225;
                case 8: goto L_0x0215;
                case 9: goto L_0x0201;
                case 10: goto L_0x01ec;
                case 11: goto L_0x01de;
                case 12: goto L_0x01d4;
                case 13: goto L_0x01cc;
                case 14: goto L_0x01be;
                case 15: goto L_0x01a2;
                case 16: goto L_0x0189;
                case 17: goto L_0x016d;
                case 18: goto L_0x0161;
                case 19: goto L_0x0150;
                case 20: goto L_0x0142;
                case 21: goto L_0x011c;
                case 22: goto L_0x010b;
                case 23: goto L_0x00ff;
                case 24: goto L_0x00db;
                case 25: goto L_0x00c8;
                case 26: goto L_0x0099;
                case 27: goto L_0x0088;
                case 28: goto L_0x0063;
                case 29: goto L_0x0050;
                case 30: goto L_0x0039;
                case 31: goto L_0x002d;
                case 32: goto L_0x001a;
                case 33: goto L_0x0007;
                default: goto L_0x0006;
            }
        L_0x0006:
            return r1
        L_0x0007:
            android.os.Parcelable$Creator r6 = android.os.Bundle.CREATOR
            android.os.Parcelable r6 = com.google.android.gms.internal.ads.F5.a(r7, r6)
            android.os.Bundle r6 = (android.os.Bundle) r6
            com.google.android.gms.internal.ads.F5.b(r7)
            r5.l3(r6)
            r8.writeNoException()
            goto L_0x0278
        L_0x001a:
            android.os.IBinder r6 = r7.readStrongBinder()
            M1.o0 r6 = M1.U0.c4(r6)
            com.google.android.gms.internal.ads.F5.b(r7)
            r5.R2(r6)
            r8.writeNoException()
            goto L_0x0278
        L_0x002d:
            M1.t0 r6 = r5.f()
            r8.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r8, r6)
            goto L_0x0278
        L_0x0039:
            com.google.android.gms.internal.ads.lj r6 = r5.f14583s
            monitor-enter(r6)
            com.google.android.gms.internal.ads.sj r7 = r6.f15086l     // Catch:{ all -> 0x004d }
            boolean r7 = r7.h()     // Catch:{ all -> 0x004d }
            monitor-exit(r6)
            r8.writeNoException()
            java.lang.ClassLoader r6 = com.google.android.gms.internal.ads.F5.f9578a
            r8.writeInt(r7)
            goto L_0x0278
        L_0x004d:
            r7 = move-exception
            monitor-exit(r6)     // Catch:{ all -> 0x004d }
            throw r7
        L_0x0050:
            com.google.android.gms.internal.ads.lj r6 = r5.f14583s
            com.google.android.gms.internal.ads.nj r6 = r6.f15082C
            monitor-enter(r6)
            com.google.android.gms.internal.ads.J8 r7 = r6.f15420a     // Catch:{ all -> 0x0060 }
            monitor-exit(r6)
            r8.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r8, r7)
            goto L_0x0278
        L_0x0060:
            r7 = move-exception
            monitor-exit(r6)     // Catch:{ all -> 0x0060 }
            throw r7
        L_0x0063:
            com.google.android.gms.internal.ads.lj r6 = r5.f14583s
            monitor-enter(r6)
            com.google.android.gms.internal.ads.E5 r7 = r6.f15095u     // Catch:{ all -> 0x0071 }
            if (r7 != 0) goto L_0x0073
            java.lang.String r7 = "Ad should be associated with an ad view before calling recordCustomClickGesture()"
            Q1.j.d(r7)     // Catch:{ all -> 0x0071 }
            monitor-exit(r6)
            goto L_0x0081
        L_0x0071:
            r7 = move-exception
            goto L_0x0086
        L_0x0073:
            java.util.concurrent.Executor r1 = r6.j     // Catch:{ all -> 0x0071 }
            boolean r7 = r7 instanceof com.google.android.gms.internal.ads.C1825vj     // Catch:{ all -> 0x0071 }
            B2.W0 r2 = new B2.W0     // Catch:{ all -> 0x0071 }
            r3 = 5
            r2.<init>(r3, r6, r7)     // Catch:{ all -> 0x0071 }
            r1.execute(r2)     // Catch:{ all -> 0x0071 }
            monitor-exit(r6)
        L_0x0081:
            r8.writeNoException()
            goto L_0x0278
        L_0x0086:
            monitor-exit(r6)     // Catch:{ all -> 0x0071 }
            throw r7
        L_0x0088:
            com.google.android.gms.internal.ads.lj r6 = r5.f14583s
            monitor-enter(r6)
            com.google.android.gms.internal.ads.sj r7 = r6.f15086l     // Catch:{ all -> 0x0096 }
            r7.F()     // Catch:{ all -> 0x0096 }
            monitor-exit(r6)
            r8.writeNoException()
            goto L_0x0278
        L_0x0096:
            r7 = move-exception
            monitor-exit(r6)     // Catch:{ all -> 0x0096 }
            throw r7
        L_0x0099:
            android.os.IBinder r6 = r7.readStrongBinder()
            if (r6 != 0) goto L_0x00a0
            goto L_0x00b4
        L_0x00a0:
            java.lang.String r2 = "com.google.android.gms.ads.internal.client.IMuteThisAdListener"
            android.os.IInterface r3 = r6.queryLocalInterface(r2)
            boolean r4 = r3 instanceof M1.C0138f0
            if (r4 == 0) goto L_0x00ae
            r2 = r3
            M1.f0 r2 = (M1.C0138f0) r2
            goto L_0x00b4
        L_0x00ae:
            M1.f0 r3 = new M1.f0
            r3.<init>(r6, r2, r1)
            r2 = r3
        L_0x00b4:
            com.google.android.gms.internal.ads.F5.b(r7)
            com.google.android.gms.internal.ads.lj r6 = r5.f14583s
            monitor-enter(r6)
            com.google.android.gms.internal.ads.sj r7 = r6.f15086l     // Catch:{ all -> 0x00c5 }
            r7.l(r2)     // Catch:{ all -> 0x00c5 }
            monitor-exit(r6)
            r8.writeNoException()
            goto L_0x0278
        L_0x00c5:
            r7 = move-exception
            monitor-exit(r6)     // Catch:{ all -> 0x00c5 }
            throw r7
        L_0x00c8:
            android.os.IBinder r6 = r7.readStrongBinder()
            M1.h0 r6 = M1.K0.c4(r6)
            com.google.android.gms.internal.ads.F5.b(r7)
            r5.d4(r6)
            r8.writeNoException()
            goto L_0x0278
        L_0x00db:
            com.google.android.gms.internal.ads.pj r6 = r5.f14584t
            monitor-enter(r6)
            java.util.List r7 = r6.f15936f     // Catch:{ all -> 0x00fc }
            monitor-exit(r6)
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L_0x00f2
            monitor-enter(r6)
            M1.K0 r7 = r6.f15937g     // Catch:{ all -> 0x00ef }
            monitor-exit(r6)
            if (r7 == 0) goto L_0x00f2
            r1 = r0
            goto L_0x00f2
        L_0x00ef:
            r7 = move-exception
            monitor-exit(r6)     // Catch:{ all -> 0x00ef }
            throw r7
        L_0x00f2:
            r8.writeNoException()
            java.lang.ClassLoader r6 = com.google.android.gms.internal.ads.F5.f9578a
            r8.writeInt(r1)
            goto L_0x0278
        L_0x00fc:
            r7 = move-exception
            monitor-exit(r6)     // Catch:{ all -> 0x00fc }
            throw r7
        L_0x00ff:
            java.util.List r6 = r5.z()
            r8.writeNoException()
            r8.writeList(r6)
            goto L_0x0278
        L_0x010b:
            com.google.android.gms.internal.ads.lj r6 = r5.f14583s
            monitor-enter(r6)
            com.google.android.gms.internal.ads.sj r7 = r6.f15086l     // Catch:{ all -> 0x0119 }
            r7.d()     // Catch:{ all -> 0x0119 }
            monitor-exit(r6)
            r8.writeNoException()
            goto L_0x0278
        L_0x0119:
            r7 = move-exception
            monitor-exit(r6)     // Catch:{ all -> 0x0119 }
            throw r7
        L_0x011c:
            android.os.IBinder r6 = r7.readStrongBinder()
            if (r6 != 0) goto L_0x0123
            goto L_0x0137
        L_0x0123:
            java.lang.String r2 = "com.google.android.gms.ads.internal.formats.client.IUnconfirmedClickListener"
            android.os.IInterface r2 = r6.queryLocalInterface(r2)
            boolean r3 = r2 instanceof com.google.android.gms.internal.ads.C1195h9
            if (r3 == 0) goto L_0x0130
            com.google.android.gms.internal.ads.h9 r2 = (com.google.android.gms.internal.ads.C1195h9) r2
            goto L_0x0137
        L_0x0130:
            com.google.android.gms.internal.ads.h9 r2 = new com.google.android.gms.internal.ads.h9
            java.lang.String r3 = "com.google.android.gms.ads.internal.formats.client.IUnconfirmedClickListener"
            r2.<init>(r6, r3, r1)
        L_0x0137:
            com.google.android.gms.internal.ads.F5.b(r7)
            r5.c4(r2)
            r8.writeNoException()
            goto L_0x0278
        L_0x0142:
            com.google.android.gms.internal.ads.pj r6 = r5.f14584t
            android.os.Bundle r6 = r6.h()
            r8.writeNoException()
            com.google.android.gms.internal.ads.F5.d(r8, r6)
            goto L_0x0278
        L_0x0150:
            com.google.android.gms.internal.ads.pj r6 = r5.f14584t
            monitor-enter(r6)
            p2.a r7 = r6.f15946q     // Catch:{ all -> 0x015e }
            monitor-exit(r6)
            r8.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r8, r7)
            goto L_0x0278
        L_0x015e:
            r7 = move-exception
            monitor-exit(r6)     // Catch:{ all -> 0x015e }
            throw r7
        L_0x0161:
            p2.a r6 = r5.m()
            r8.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r8, r6)
            goto L_0x0278
        L_0x016d:
            android.os.Parcelable$Creator r6 = android.os.Bundle.CREATOR
            android.os.Parcelable r6 = com.google.android.gms.internal.ads.F5.a(r7, r6)
            android.os.Bundle r6 = (android.os.Bundle) r6
            com.google.android.gms.internal.ads.F5.b(r7)
            com.google.android.gms.internal.ads.lj r1 = r5.f14583s
            monitor-enter(r1)
            com.google.android.gms.internal.ads.sj r7 = r1.f15086l     // Catch:{ all -> 0x0186 }
            r7.r(r6)     // Catch:{ all -> 0x0186 }
            monitor-exit(r1)
            r8.writeNoException()
            goto L_0x0278
        L_0x0186:
            r6 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0186 }
            throw r6
        L_0x0189:
            android.os.Parcelable$Creator r6 = android.os.Bundle.CREATOR
            android.os.Parcelable r6 = com.google.android.gms.internal.ads.F5.a(r7, r6)
            android.os.Bundle r6 = (android.os.Bundle) r6
            com.google.android.gms.internal.ads.F5.b(r7)
            com.google.android.gms.internal.ads.lj r7 = r5.f14583s
            boolean r6 = r7.i(r6)
            r8.writeNoException()
            r8.writeInt(r6)
            goto L_0x0278
        L_0x01a2:
            android.os.Parcelable$Creator r6 = android.os.Bundle.CREATOR
            android.os.Parcelable r6 = com.google.android.gms.internal.ads.F5.a(r7, r6)
            android.os.Bundle r6 = (android.os.Bundle) r6
            com.google.android.gms.internal.ads.F5.b(r7)
            com.google.android.gms.internal.ads.lj r7 = r5.f14583s
            monitor-enter(r7)
            com.google.android.gms.internal.ads.sj r1 = r7.f15086l     // Catch:{ all -> 0x01bb }
            r1.n(r6)     // Catch:{ all -> 0x01bb }
            monitor-exit(r7)
            r8.writeNoException()
            goto L_0x0278
        L_0x01bb:
            r6 = move-exception
            monitor-exit(r7)     // Catch:{ all -> 0x01bb }
            throw r6
        L_0x01be:
            com.google.android.gms.internal.ads.pj r6 = r5.f14584t
            com.google.android.gms.internal.ads.H8 r6 = r6.j()
            r8.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r8, r6)
            goto L_0x0278
        L_0x01cc:
            r5.x()
            r8.writeNoException()
            goto L_0x0278
        L_0x01d4:
            java.lang.String r6 = r5.f14582r
            r8.writeNoException()
            r8.writeString(r6)
            goto L_0x0278
        L_0x01de:
            com.google.android.gms.internal.ads.pj r6 = r5.f14584t
            M1.x0 r6 = r6.i()
            r8.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r8, r6)
            goto L_0x0278
        L_0x01ec:
            com.google.android.gms.internal.ads.pj r6 = r5.f14584t
            monitor-enter(r6)
            java.lang.String r7 = "price"
            java.lang.String r7 = r6.c(r7)     // Catch:{ all -> 0x01fe }
            monitor-exit(r6)
            r8.writeNoException()
            r8.writeString(r7)
            goto L_0x0278
        L_0x01fe:
            r7 = move-exception
            monitor-exit(r6)     // Catch:{ all -> 0x01fe }
            throw r7
        L_0x0201:
            com.google.android.gms.internal.ads.pj r6 = r5.f14584t
            monitor-enter(r6)
            java.lang.String r7 = "store"
            java.lang.String r7 = r6.c(r7)     // Catch:{ all -> 0x0212 }
            monitor-exit(r6)
            r8.writeNoException()
            r8.writeString(r7)
            goto L_0x0278
        L_0x0212:
            r7 = move-exception
            monitor-exit(r6)     // Catch:{ all -> 0x0212 }
            throw r7
        L_0x0215:
            com.google.android.gms.internal.ads.pj r6 = r5.f14584t
            monitor-enter(r6)
            double r1 = r6.f15947r     // Catch:{ all -> 0x0222 }
            monitor-exit(r6)
            r8.writeNoException()
            r8.writeDouble(r1)
            goto L_0x0278
        L_0x0222:
            r7 = move-exception
            monitor-exit(r6)     // Catch:{ all -> 0x0222 }
            throw r7
        L_0x0225:
            com.google.android.gms.internal.ads.pj r6 = r5.f14584t
            java.lang.String r6 = r6.p()
            r8.writeNoException()
            r8.writeString(r6)
            goto L_0x0278
        L_0x0232:
            com.google.android.gms.internal.ads.pj r6 = r5.f14584t
            java.lang.String r6 = r6.r()
            r8.writeNoException()
            r8.writeString(r6)
            goto L_0x0278
        L_0x023f:
            com.google.android.gms.internal.ads.pj r6 = r5.f14584t
            monitor-enter(r6)
            com.google.android.gms.internal.ads.L8 r7 = r6.f15948s     // Catch:{ all -> 0x024c }
            monitor-exit(r6)
            r8.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r8, r7)
            goto L_0x0278
        L_0x024c:
            r7 = move-exception
            monitor-exit(r6)     // Catch:{ all -> 0x024c }
            throw r7
        L_0x024f:
            com.google.android.gms.internal.ads.pj r6 = r5.f14584t
            java.lang.String r6 = r6.q()
            r8.writeNoException()
            r8.writeString(r6)
            goto L_0x0278
        L_0x025c:
            com.google.android.gms.internal.ads.pj r6 = r5.f14584t
            monitor-enter(r6)
            java.util.List r7 = r6.f15935e     // Catch:{ all -> 0x0269 }
            monitor-exit(r6)
            r8.writeNoException()
            r8.writeList(r7)
            goto L_0x0278
        L_0x0269:
            r7 = move-exception
            monitor-exit(r6)     // Catch:{ all -> 0x0269 }
            throw r7
        L_0x026c:
            com.google.android.gms.internal.ads.pj r6 = r5.f14584t
            java.lang.String r6 = r6.b()
            r8.writeNoException()
            r8.writeString(r6)
        L_0x0278:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1256ik.b4(int, android.os.Parcel, android.os.Parcel):boolean");
    }

    public final void c4(C1195h9 h9Var) {
        C1386lj ljVar = this.f14583s;
        synchronized (ljVar) {
            ljVar.f15086l.j(h9Var);
        }
    }

    public final H8 d() {
        return this.f14584t.j();
    }

    public final void d4(C0142h0 h0Var) {
        C1386lj ljVar = this.f14583s;
        synchronized (ljVar) {
            ljVar.f15086l.q(h0Var);
        }
    }

    public final C0165t0 f() {
        if (!((Boolean) r.f3035d.f3038c.a(H7.v6)).booleanValue()) {
            return null;
        }
        return this.f14583s.f10699f;
    }

    public final C0173x0 g() {
        return this.f14584t.i();
    }

    public final L8 k() {
        L8 l8;
        C1562pj pjVar = this.f14584t;
        synchronized (pjVar) {
            l8 = pjVar.f15948s;
        }
        return l8;
    }

    public final C2573a l() {
        C2573a aVar;
        C1562pj pjVar = this.f14584t;
        synchronized (pjVar) {
            aVar = pjVar.f15946q;
        }
        return aVar;
    }

    public final void l3(Bundle bundle) {
        if (((Boolean) r.f3035d.f3038c.a(H7.Ec)).booleanValue()) {
            C1386lj ljVar = this.f14583s;
            C0767Ke m6 = ljVar.f15085k.m();
            if (m6 == null) {
                j.f("Video webview is null");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                for (String next : bundle.keySet()) {
                    jSONObject.put(next, bundle.get(next));
                }
                ljVar.j.execute(new C1209hg(m6, jSONObject));
            } catch (JSONException e4) {
                j.g("Error reading event signals", e4);
            }
        }
    }

    public final C2573a m() {
        return new C2574b(this.f14583s);
    }

    public final String n() {
        return this.f14584t.p();
    }

    public final String o() {
        return this.f14584t.b();
    }

    public final String s() {
        return this.f14584t.r();
    }

    public final String t() {
        String c2;
        C1562pj pjVar = this.f14584t;
        synchronized (pjVar) {
            c2 = pjVar.c("store");
        }
        return c2;
    }

    public final List u() {
        List list;
        C1562pj pjVar = this.f14584t;
        synchronized (pjVar) {
            list = pjVar.f15935e;
        }
        return list;
    }

    public final void x() {
        this.f14583s.q();
    }

    public final List z() {
        List list;
        K0 k0;
        List list2;
        C1562pj pjVar = this.f14584t;
        synchronized (pjVar) {
            list = pjVar.f15936f;
        }
        if (!list.isEmpty()) {
            synchronized (pjVar) {
                k0 = pjVar.f15937g;
            }
            if (k0 != null) {
                C1562pj pjVar2 = this.f14584t;
                synchronized (pjVar2) {
                    list2 = pjVar2.f15936f;
                }
                return list2;
            }
        }
        return Collections.EMPTY_LIST;
    }
}
