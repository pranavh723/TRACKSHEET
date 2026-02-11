package com.google.android.gms.internal.ads;

import F1.x;
import M1.C0159q;
import M1.C0171w0;
import M1.C0173x0;
import M1.b1;
import M1.e1;
import Q1.e;
import Q1.j;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import p2.C2573a;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.rb  reason: case insensitive filesystem */
public final class C1641rb extends E5 implements C1422mb {

    /* renamed from: s  reason: collision with root package name */
    public static final /* synthetic */ int f16237s = 0;

    /* renamed from: r  reason: collision with root package name */
    public final RtbAdapter f16238r;

    public C1641rb(RtbAdapter rtbAdapter) {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
        this.f16238r = rtbAdapter;
    }

    public static final void d4(String str) {
        j.i("Server parameters: ".concat(String.valueOf(str)));
        try {
            new Bundle();
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                Bundle bundle = new Bundle();
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    bundle.putString(next, jSONObject.getString(next));
                }
            }
        } catch (JSONException e4) {
            j.g("", e4);
            throw new RemoteException();
        }
    }

    public static final void e4(b1 b1Var) {
        if (!b1Var.f2951w) {
            e eVar = C0159q.f3029f.f3030a;
            e.m();
        }
    }

    public static final void f4(b1 b1Var, String str) {
        String str2 = b1Var.f2940L;
        try {
            new JSONObject(str).getString("max_ad_content_rating");
        } catch (JSONException unused) {
        }
    }

    /* JADX WARNING: type inference failed for: r7v2, types: [java.lang.Object, S1.m] */
    public final void I1(String str, String str2, b1 b1Var, C2573a aVar, C1334kb kbVar, C0791Oa oa) {
        try {
            X4 x42 = new X4(10, (Object) kbVar);
            RtbAdapter rtbAdapter = this.f16238r;
            Context context = (Context) C2574b.j2(aVar);
            d4(str2);
            c4(b1Var);
            e4(b1Var);
            f4(b1Var, str2);
            rtbAdapter.loadRtbRewardedAd(new Object(), x42);
        } catch (Throwable th) {
            j.g("Adapter failed to render rewarded ad.", th);
            C7.u(aVar, th, "adapter.loadRtbRewardedAd");
            throw new RemoteException();
        }
    }

    /* JADX WARNING: type inference failed for: r7v2, types: [java.lang.Object, S1.m] */
    public final void I2(String str, String str2, b1 b1Var, C2573a aVar, C1334kb kbVar, C0791Oa oa) {
        try {
            X4 x42 = new X4(10, (Object) kbVar);
            RtbAdapter rtbAdapter = this.f16238r;
            Context context = (Context) C2574b.j2(aVar);
            d4(str2);
            c4(b1Var);
            e4(b1Var);
            f4(b1Var, str2);
            rtbAdapter.loadRtbRewardedInterstitialAd(new Object(), x42);
        } catch (Throwable th) {
            j.g("Adapter failed to render rewarded interstitial ad.", th);
            C7.u(aVar, th, "adapter.loadRtbRewardedInterstitialAd");
            throw new RemoteException();
        }
    }

    public final boolean M(C2573a aVar) {
        return false;
    }

    /* JADX WARNING: type inference failed for: r7v2, types: [S1.g, java.lang.Object] */
    public final void Q2(String str, String str2, b1 b1Var, C2573a aVar, C1072eb ebVar, C0791Oa oa, e1 e1Var) {
        try {
            C1747tt ttVar = new C1747tt(8, ebVar);
            RtbAdapter rtbAdapter = this.f16238r;
            Context context = (Context) C2574b.j2(aVar);
            d4(str2);
            c4(b1Var);
            e4(b1Var);
            f4(b1Var, str2);
            new F1.j(e1Var.f2972v, e1Var.f2968r, e1Var.f2969s);
            rtbAdapter.loadRtbBannerAd(new Object(), ttVar);
        } catch (Throwable th) {
            j.g("Adapter failed to render banner ad.", th);
            C7.u(aVar, th, "adapter.loadRtbBannerAd");
            throw new RemoteException();
        }
    }

    public final void S3(String str, String str2, b1 b1Var, C2573a aVar, C1072eb ebVar, C0791Oa oa, e1 e1Var) {
        try {
            RtbAdapter rtbAdapter = this.f16238r;
            Context context = (Context) C2574b.j2(aVar);
            d4(str2);
            c4(b1Var);
            e4(b1Var);
            f4(b1Var, str2);
            new F1.j(e1Var.f2972v, e1Var.f2968r, e1Var.f2969s);
            ebVar.q(new C0171w0(7, rtbAdapter.getClass().getSimpleName().concat(" does not support interscroller ads."), "com.google.android.gms.ads", (C0171w0) null, (IBinder) null));
        } catch (RemoteException e4) {
            j.g("", e4);
        } catch (Throwable th) {
            Throwable th2 = th;
            j.g("Adapter failed to render interscroller ad.", th2);
            C7.u(aVar, th2, "adapter.loadRtbInterscrollerAd");
            throw new RemoteException();
        }
    }

    /* JADX WARNING: type inference failed for: r7v2, types: [S1.f, java.lang.Object] */
    public final void W2(String str, String str2, b1 b1Var, C2573a aVar, C0984cb cbVar, C0791Oa oa) {
        try {
            C1747tt ttVar = new C1747tt(9, cbVar);
            RtbAdapter rtbAdapter = this.f16238r;
            Context context = (Context) C2574b.j2(aVar);
            d4(str2);
            c4(b1Var);
            e4(b1Var);
            f4(b1Var, str2);
            rtbAdapter.loadRtbAppOpenAd(new Object(), ttVar);
        } catch (Throwable th) {
            j.g("Adapter failed to render app open ad.", th);
            C7.u(aVar, th, "adapter.loadRtbAppOpenAd");
            throw new RemoteException();
        }
    }

    /* JADX WARNING: type inference failed for: r7v2, types: [java.lang.Object, S1.i] */
    public final void Z3(String str, String str2, b1 b1Var, C2573a aVar, C1160gb gbVar, C0791Oa oa) {
        try {
            X4 x42 = new X4(9, (Object) gbVar);
            RtbAdapter rtbAdapter = this.f16238r;
            Context context = (Context) C2574b.j2(aVar);
            d4(str2);
            c4(b1Var);
            e4(b1Var);
            f4(b1Var, str2);
            rtbAdapter.loadRtbInterstitialAd(new Object(), x42);
        } catch (Throwable th) {
            j.g("Adapter failed to render interstitial ad.", th);
            C7.u(aVar, th, "adapter.loadRtbInterstitialAd");
            throw new RemoteException();
        }
    }

    public final C0173x0 b() {
        return null;
    }

    /* JADX WARNING: type inference failed for: r5v1, types: [android.os.IInterface] */
    /* JADX WARNING: type inference failed for: r5v2, types: [com.google.android.gms.internal.ads.D5] */
    /* JADX WARNING: type inference failed for: r4v6, types: [com.google.android.gms.internal.ads.db] */
    /* JADX WARNING: type inference failed for: r4v7, types: [com.google.android.gms.internal.ads.eb] */
    /* JADX WARNING: type inference failed for: r21v2, types: [com.google.android.gms.internal.ads.eb] */
    /* JADX WARNING: type inference failed for: r21v3, types: [com.google.android.gms.internal.ads.gb] */
    /* JADX WARNING: type inference failed for: r21v4 */
    /* JADX WARNING: type inference failed for: r4v11, types: [com.google.android.gms.internal.ads.gb] */
    /* JADX WARNING: type inference failed for: r21v5 */
    /* JADX WARNING: type inference failed for: r4v14, types: [com.google.android.gms.internal.ads.jb] */
    /* JADX WARNING: type inference failed for: r4v15, types: [com.google.android.gms.internal.ads.kb] */
    /* JADX WARNING: type inference failed for: r21v6, types: [com.google.android.gms.internal.ads.kb] */
    /* JADX WARNING: type inference failed for: r4v18, types: [com.google.android.gms.internal.ads.hb] */
    /* JADX WARNING: type inference failed for: r4v19, types: [com.google.android.gms.internal.ads.ib] */
    /* JADX WARNING: type inference failed for: r21v7, types: [com.google.android.gms.internal.ads.ib] */
    /* JADX WARNING: type inference failed for: r4v22, types: [com.google.android.gms.internal.ads.jb] */
    /* JADX WARNING: type inference failed for: r4v23, types: [com.google.android.gms.internal.ads.kb] */
    /* JADX WARNING: type inference failed for: r21v8, types: [com.google.android.gms.internal.ads.kb] */
    /* JADX WARNING: type inference failed for: r4v26, types: [com.google.android.gms.internal.ads.db] */
    /* JADX WARNING: type inference failed for: r4v27, types: [com.google.android.gms.internal.ads.eb] */
    /* JADX WARNING: type inference failed for: r21v9, types: [com.google.android.gms.internal.ads.eb] */
    /* JADX WARNING: type inference failed for: r4v30, types: [com.google.android.gms.internal.ads.hb] */
    /* JADX WARNING: type inference failed for: r4v31, types: [com.google.android.gms.internal.ads.ib] */
    /* JADX WARNING: type inference failed for: r21v10, types: [com.google.android.gms.internal.ads.ib] */
    /* JADX WARNING: type inference failed for: r14v0, types: [com.google.android.gms.internal.ads.cb] */
    /* JADX WARNING: type inference failed for: r14v1 */
    /* JADX WARNING: type inference failed for: r4v35, types: [com.google.android.gms.internal.ads.cb] */
    /* JADX WARNING: type inference failed for: r14v2 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 9 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b4(int r25, android.os.Parcel r26, android.os.Parcel r27) {
        /*
            r24 = this;
            r0 = r25
            r1 = r26
            r2 = r27
            r3 = 1
            r4 = 0
            if (r0 == r3) goto L_0x030b
            r5 = 2
            if (r0 == r5) goto L_0x0300
            r5 = 3
            if (r0 == r5) goto L_0x02f5
            r5 = 5
            if (r0 == r5) goto L_0x02ea
            r5 = 10
            if (r0 == r5) goto L_0x02dc
            r5 = 11
            if (r0 == r5) goto L_0x02ca
            java.lang.String r5 = "com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback"
            java.lang.String r6 = "com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback"
            java.lang.String r7 = "com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback"
            r8 = 0
            switch(r0) {
                case 13: goto L_0x0278;
                case 14: goto L_0x022b;
                case 15: goto L_0x021a;
                case 16: goto L_0x01d2;
                case 17: goto L_0x01c1;
                case 18: goto L_0x0177;
                case 19: goto L_0x016d;
                case 20: goto L_0x0125;
                case 21: goto L_0x00d3;
                case 22: goto L_0x0081;
                case 23: goto L_0x0037;
                case 24: goto L_0x0026;
                default: goto L_0x0025;
            }
        L_0x0025:
            return r8
        L_0x0026:
            android.os.IBinder r0 = r1.readStrongBinder()
            p2.C2574b.L1(r0)
            com.google.android.gms.internal.ads.F5.b(r1)
            r2.writeNoException()
            r2.writeInt(r8)
            return r3
        L_0x0037:
            java.lang.String r10 = r1.readString()
            java.lang.String r11 = r1.readString()
            android.os.Parcelable$Creator<M1.b1> r0 = M1.b1.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.F5.a(r1, r0)
            r12 = r0
            M1.b1 r12 = (M1.b1) r12
            android.os.IBinder r0 = r1.readStrongBinder()
            p2.a r13 = p2.C2574b.L1(r0)
            android.os.IBinder r0 = r1.readStrongBinder()
            if (r0 != 0) goto L_0x0058
        L_0x0056:
            r14 = r4
            goto L_0x006d
        L_0x0058:
            java.lang.String r4 = "com.google.android.gms.ads.internal.mediation.client.rtb.IAppOpenCallback"
            android.os.IInterface r5 = r0.queryLocalInterface(r4)
            boolean r6 = r5 instanceof com.google.android.gms.internal.ads.C0984cb
            if (r6 == 0) goto L_0x0066
            r4 = r5
            com.google.android.gms.internal.ads.cb r4 = (com.google.android.gms.internal.ads.C0984cb) r4
            goto L_0x0056
        L_0x0066:
            com.google.android.gms.internal.ads.bb r5 = new com.google.android.gms.internal.ads.bb
            r6 = 0
            r5.<init>(r0, r4, r6)
            r14 = r5
        L_0x006d:
            android.os.IBinder r0 = r1.readStrongBinder()
            com.google.android.gms.internal.ads.Oa r15 = com.google.android.gms.internal.ads.C0784Na.c4(r0)
            com.google.android.gms.internal.ads.F5.b(r1)
            r9 = r24
            r9.W2(r10, r11, r12, r13, r14, r15)
            r2.writeNoException()
            return r3
        L_0x0081:
            java.lang.String r17 = r1.readString()
            java.lang.String r18 = r1.readString()
            android.os.Parcelable$Creator<M1.b1> r0 = M1.b1.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.F5.a(r1, r0)
            r19 = r0
            M1.b1 r19 = (M1.b1) r19
            android.os.IBinder r0 = r1.readStrongBinder()
            p2.a r20 = p2.C2574b.L1(r0)
            android.os.IBinder r0 = r1.readStrongBinder()
            if (r0 != 0) goto L_0x00a4
        L_0x00a1:
            r21 = r4
            goto L_0x00b5
        L_0x00a4:
            android.os.IInterface r4 = r0.queryLocalInterface(r7)
            boolean r5 = r4 instanceof com.google.android.gms.internal.ads.C1248ib
            if (r5 == 0) goto L_0x00af
            com.google.android.gms.internal.ads.ib r4 = (com.google.android.gms.internal.ads.C1248ib) r4
            goto L_0x00a1
        L_0x00af:
            com.google.android.gms.internal.ads.hb r4 = new com.google.android.gms.internal.ads.hb
            r4.<init>(r0)
            goto L_0x00a1
        L_0x00b5:
            android.os.IBinder r0 = r1.readStrongBinder()
            com.google.android.gms.internal.ads.Oa r22 = com.google.android.gms.internal.ads.C0784Na.c4(r0)
            android.os.Parcelable$Creator<com.google.android.gms.internal.ads.D8> r0 = com.google.android.gms.internal.ads.D8.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.F5.a(r1, r0)
            r23 = r0
            com.google.android.gms.internal.ads.D8 r23 = (com.google.android.gms.internal.ads.D8) r23
            com.google.android.gms.internal.ads.F5.b(r1)
            r16 = r24
            r16.r1(r17, r18, r19, r20, r21, r22, r23)
            r2.writeNoException()
            return r3
        L_0x00d3:
            java.lang.String r17 = r1.readString()
            java.lang.String r18 = r1.readString()
            android.os.Parcelable$Creator<M1.b1> r0 = M1.b1.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.F5.a(r1, r0)
            r19 = r0
            M1.b1 r19 = (M1.b1) r19
            android.os.IBinder r0 = r1.readStrongBinder()
            p2.a r20 = p2.C2574b.L1(r0)
            android.os.IBinder r0 = r1.readStrongBinder()
            if (r0 != 0) goto L_0x00f6
        L_0x00f3:
            r21 = r4
            goto L_0x0107
        L_0x00f6:
            android.os.IInterface r4 = r0.queryLocalInterface(r6)
            boolean r5 = r4 instanceof com.google.android.gms.internal.ads.C1072eb
            if (r5 == 0) goto L_0x0101
            com.google.android.gms.internal.ads.eb r4 = (com.google.android.gms.internal.ads.C1072eb) r4
            goto L_0x00f3
        L_0x0101:
            com.google.android.gms.internal.ads.db r4 = new com.google.android.gms.internal.ads.db
            r4.<init>(r0)
            goto L_0x00f3
        L_0x0107:
            android.os.IBinder r0 = r1.readStrongBinder()
            com.google.android.gms.internal.ads.Oa r22 = com.google.android.gms.internal.ads.C0784Na.c4(r0)
            android.os.Parcelable$Creator<M1.e1> r0 = M1.e1.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.F5.a(r1, r0)
            r23 = r0
            M1.e1 r23 = (M1.e1) r23
            com.google.android.gms.internal.ads.F5.b(r1)
            r16 = r24
            r16.S3(r17, r18, r19, r20, r21, r22, r23)
            r2.writeNoException()
            return r3
        L_0x0125:
            java.lang.String r17 = r1.readString()
            java.lang.String r18 = r1.readString()
            android.os.Parcelable$Creator<M1.b1> r0 = M1.b1.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.F5.a(r1, r0)
            r19 = r0
            M1.b1 r19 = (M1.b1) r19
            android.os.IBinder r0 = r1.readStrongBinder()
            p2.a r20 = p2.C2574b.L1(r0)
            android.os.IBinder r0 = r1.readStrongBinder()
            if (r0 != 0) goto L_0x0148
        L_0x0145:
            r21 = r4
            goto L_0x0159
        L_0x0148:
            android.os.IInterface r4 = r0.queryLocalInterface(r5)
            boolean r5 = r4 instanceof com.google.android.gms.internal.ads.C1334kb
            if (r5 == 0) goto L_0x0153
            com.google.android.gms.internal.ads.kb r4 = (com.google.android.gms.internal.ads.C1334kb) r4
            goto L_0x0145
        L_0x0153:
            com.google.android.gms.internal.ads.jb r4 = new com.google.android.gms.internal.ads.jb
            r4.<init>(r0)
            goto L_0x0145
        L_0x0159:
            android.os.IBinder r0 = r1.readStrongBinder()
            com.google.android.gms.internal.ads.Oa r22 = com.google.android.gms.internal.ads.C0784Na.c4(r0)
            com.google.android.gms.internal.ads.F5.b(r1)
            r16 = r24
            r16.I2(r17, r18, r19, r20, r21, r22)
            r2.writeNoException()
            return r3
        L_0x016d:
            r1.readString()
            com.google.android.gms.internal.ads.F5.b(r1)
            r2.writeNoException()
            return r3
        L_0x0177:
            java.lang.String r17 = r1.readString()
            java.lang.String r18 = r1.readString()
            android.os.Parcelable$Creator<M1.b1> r0 = M1.b1.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.F5.a(r1, r0)
            r19 = r0
            M1.b1 r19 = (M1.b1) r19
            android.os.IBinder r0 = r1.readStrongBinder()
            p2.a r20 = p2.C2574b.L1(r0)
            android.os.IBinder r0 = r1.readStrongBinder()
            if (r0 != 0) goto L_0x019a
        L_0x0197:
            r21 = r4
            goto L_0x01ab
        L_0x019a:
            android.os.IInterface r4 = r0.queryLocalInterface(r7)
            boolean r5 = r4 instanceof com.google.android.gms.internal.ads.C1248ib
            if (r5 == 0) goto L_0x01a5
            com.google.android.gms.internal.ads.ib r4 = (com.google.android.gms.internal.ads.C1248ib) r4
            goto L_0x0197
        L_0x01a5:
            com.google.android.gms.internal.ads.hb r4 = new com.google.android.gms.internal.ads.hb
            r4.<init>(r0)
            goto L_0x0197
        L_0x01ab:
            android.os.IBinder r0 = r1.readStrongBinder()
            com.google.android.gms.internal.ads.Oa r22 = com.google.android.gms.internal.ads.C0784Na.c4(r0)
            com.google.android.gms.internal.ads.F5.b(r1)
            r23 = 0
            r16 = r24
            r16.r1(r17, r18, r19, r20, r21, r22, r23)
            r2.writeNoException()
            return r3
        L_0x01c1:
            android.os.IBinder r0 = r1.readStrongBinder()
            p2.C2574b.L1(r0)
            com.google.android.gms.internal.ads.F5.b(r1)
            r2.writeNoException()
            r2.writeInt(r8)
            return r3
        L_0x01d2:
            java.lang.String r17 = r1.readString()
            java.lang.String r18 = r1.readString()
            android.os.Parcelable$Creator<M1.b1> r0 = M1.b1.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.F5.a(r1, r0)
            r19 = r0
            M1.b1 r19 = (M1.b1) r19
            android.os.IBinder r0 = r1.readStrongBinder()
            p2.a r20 = p2.C2574b.L1(r0)
            android.os.IBinder r0 = r1.readStrongBinder()
            if (r0 != 0) goto L_0x01f5
        L_0x01f2:
            r21 = r4
            goto L_0x0206
        L_0x01f5:
            android.os.IInterface r4 = r0.queryLocalInterface(r5)
            boolean r5 = r4 instanceof com.google.android.gms.internal.ads.C1334kb
            if (r5 == 0) goto L_0x0200
            com.google.android.gms.internal.ads.kb r4 = (com.google.android.gms.internal.ads.C1334kb) r4
            goto L_0x01f2
        L_0x0200:
            com.google.android.gms.internal.ads.jb r4 = new com.google.android.gms.internal.ads.jb
            r4.<init>(r0)
            goto L_0x01f2
        L_0x0206:
            android.os.IBinder r0 = r1.readStrongBinder()
            com.google.android.gms.internal.ads.Oa r22 = com.google.android.gms.internal.ads.C0784Na.c4(r0)
            com.google.android.gms.internal.ads.F5.b(r1)
            r16 = r24
            r16.I1(r17, r18, r19, r20, r21, r22)
            r2.writeNoException()
            return r3
        L_0x021a:
            android.os.IBinder r0 = r1.readStrongBinder()
            p2.C2574b.L1(r0)
            com.google.android.gms.internal.ads.F5.b(r1)
            r2.writeNoException()
            r2.writeInt(r8)
            return r3
        L_0x022b:
            java.lang.String r17 = r1.readString()
            java.lang.String r18 = r1.readString()
            android.os.Parcelable$Creator<M1.b1> r0 = M1.b1.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.F5.a(r1, r0)
            r19 = r0
            M1.b1 r19 = (M1.b1) r19
            android.os.IBinder r0 = r1.readStrongBinder()
            p2.a r20 = p2.C2574b.L1(r0)
            android.os.IBinder r0 = r1.readStrongBinder()
            if (r0 != 0) goto L_0x024e
        L_0x024b:
            r21 = r4
            goto L_0x0264
        L_0x024e:
            java.lang.String r4 = "com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback"
            android.os.IInterface r5 = r0.queryLocalInterface(r4)
            boolean r6 = r5 instanceof com.google.android.gms.internal.ads.C1160gb
            if (r6 == 0) goto L_0x025c
            r4 = r5
            com.google.android.gms.internal.ads.gb r4 = (com.google.android.gms.internal.ads.C1160gb) r4
            goto L_0x024b
        L_0x025c:
            com.google.android.gms.internal.ads.fb r5 = new com.google.android.gms.internal.ads.fb
            r6 = 0
            r5.<init>(r0, r4, r6)
            r21 = r5
        L_0x0264:
            android.os.IBinder r0 = r1.readStrongBinder()
            com.google.android.gms.internal.ads.Oa r22 = com.google.android.gms.internal.ads.C0784Na.c4(r0)
            com.google.android.gms.internal.ads.F5.b(r1)
            r16 = r24
            r16.Z3(r17, r18, r19, r20, r21, r22)
            r2.writeNoException()
            return r3
        L_0x0278:
            java.lang.String r17 = r1.readString()
            java.lang.String r18 = r1.readString()
            android.os.Parcelable$Creator<M1.b1> r0 = M1.b1.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.F5.a(r1, r0)
            r19 = r0
            M1.b1 r19 = (M1.b1) r19
            android.os.IBinder r0 = r1.readStrongBinder()
            p2.a r20 = p2.C2574b.L1(r0)
            android.os.IBinder r0 = r1.readStrongBinder()
            if (r0 != 0) goto L_0x029b
        L_0x0298:
            r21 = r4
            goto L_0x02ac
        L_0x029b:
            android.os.IInterface r4 = r0.queryLocalInterface(r6)
            boolean r5 = r4 instanceof com.google.android.gms.internal.ads.C1072eb
            if (r5 == 0) goto L_0x02a6
            com.google.android.gms.internal.ads.eb r4 = (com.google.android.gms.internal.ads.C1072eb) r4
            goto L_0x0298
        L_0x02a6:
            com.google.android.gms.internal.ads.db r4 = new com.google.android.gms.internal.ads.db
            r4.<init>(r0)
            goto L_0x0298
        L_0x02ac:
            android.os.IBinder r0 = r1.readStrongBinder()
            com.google.android.gms.internal.ads.Oa r22 = com.google.android.gms.internal.ads.C0784Na.c4(r0)
            android.os.Parcelable$Creator<M1.e1> r0 = M1.e1.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.F5.a(r1, r0)
            r23 = r0
            M1.e1 r23 = (M1.e1) r23
            com.google.android.gms.internal.ads.F5.b(r1)
            r16 = r24
            r16.Q2(r17, r18, r19, r20, r21, r22, r23)
            r2.writeNoException()
            return r3
        L_0x02ca:
            r1.createStringArray()
            android.os.Parcelable$Creator r0 = android.os.Bundle.CREATOR
            java.lang.Object[] r0 = r1.createTypedArray(r0)
            android.os.Bundle[] r0 = (android.os.Bundle[]) r0
            com.google.android.gms.internal.ads.F5.b(r1)
            r2.writeNoException()
            return r3
        L_0x02dc:
            android.os.IBinder r0 = r1.readStrongBinder()
            p2.C2574b.L1(r0)
            com.google.android.gms.internal.ads.F5.b(r1)
            r2.writeNoException()
            return r3
        L_0x02ea:
            M1.x0 r0 = r24.b()
            r2.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r2, r0)
            return r3
        L_0x02f5:
            com.google.android.gms.internal.ads.sb r0 = r24.f()
            r2.writeNoException()
            com.google.android.gms.internal.ads.F5.d(r2, r0)
            return r3
        L_0x0300:
            com.google.android.gms.internal.ads.sb r0 = r24.c()
            r2.writeNoException()
            com.google.android.gms.internal.ads.F5.d(r2, r0)
            return r3
        L_0x030b:
            android.os.IBinder r0 = r1.readStrongBinder()
            p2.a r17 = p2.C2574b.L1(r0)
            java.lang.String r18 = r1.readString()
            android.os.Parcelable$Creator r0 = android.os.Bundle.CREATOR
            android.os.Parcelable r5 = com.google.android.gms.internal.ads.F5.a(r1, r0)
            r19 = r5
            android.os.Bundle r19 = (android.os.Bundle) r19
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.F5.a(r1, r0)
            r20 = r0
            android.os.Bundle r20 = (android.os.Bundle) r20
            android.os.Parcelable$Creator<M1.e1> r0 = M1.e1.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.F5.a(r1, r0)
            r21 = r0
            M1.e1 r21 = (M1.e1) r21
            android.os.IBinder r0 = r1.readStrongBinder()
            if (r0 != 0) goto L_0x033c
        L_0x0339:
            r22 = r4
            goto L_0x0352
        L_0x033c:
            java.lang.String r4 = "com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback"
            android.os.IInterface r5 = r0.queryLocalInterface(r4)
            boolean r6 = r5 instanceof com.google.android.gms.internal.ads.C1510ob
            if (r6 == 0) goto L_0x034a
            r4 = r5
            com.google.android.gms.internal.ads.ob r4 = (com.google.android.gms.internal.ads.C1510ob) r4
            goto L_0x0339
        L_0x034a:
            com.google.android.gms.internal.ads.nb r5 = new com.google.android.gms.internal.ads.nb
            r6 = 0
            r5.<init>(r0, r4, r6)
            r22 = r5
        L_0x0352:
            com.google.android.gms.internal.ads.F5.b(r1)
            r16 = r24
            r16.h3(r17, r18, r19, r20, r21, r22)
            r2.writeNoException()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1641rb.b4(int, android.os.Parcel, android.os.Parcel):boolean");
    }

    public final C1685sb c() {
        x versionInfo = this.f16238r.getVersionInfo();
        return new C1685sb(versionInfo.f1962a, versionInfo.f1963b, versionInfo.f1964c);
    }

    public final void c4(b1 b1Var) {
        Bundle bundle = b1Var.f2934D;
        if (bundle == null || bundle.getBundle(this.f16238r.getClass().getName()) == null) {
            new Bundle();
        }
    }

    public final C1685sb f() {
        x sDKVersionInfo = this.f16238r.getSDKVersionInfo();
        return new C1685sb(sDKVersionInfo.f1962a, sDKVersionInfo.f1963b, sDKVersionInfo.f1964c);
    }

    public final void g2(String str, String str2, b1 b1Var, C2574b bVar, C1741tn tnVar, C0791Oa oa) {
        r1(str, str2, b1Var, bVar, tnVar, oa, (D8) null);
    }

    public final boolean h0(C2573a aVar) {
        return false;
    }

    /* JADX WARNING: type inference failed for: r4v5, types: [U1.a, java.lang.Object] */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0078, code lost:
        throw new java.lang.IllegalArgumentException("Internal Error");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x007b, code lost:
        new java.util.ArrayList().add(new B2.B(17));
        r8 = (android.content.Context) p2.C2574b.j2(r3);
        new F1.j(r7.f2972v, r7.f2968r, r7.f2969s);
        r6.collectSignals(new java.lang.Object(), r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00a1, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h3(p2.C2573a r3, java.lang.String r4, android.os.Bundle r5, android.os.Bundle r6, M1.e1 r7, com.google.android.gms.internal.ads.C1510ob r8) {
        /*
            r2 = this;
            com.google.android.gms.internal.ads.oa r5 = new com.google.android.gms.internal.ads.oa     // Catch:{ all -> 0x0079 }
            r6 = 8
            r5.<init>(r6)     // Catch:{ all -> 0x0079 }
            com.google.android.gms.ads.mediation.rtb.RtbAdapter r6 = r2.f16238r     // Catch:{ all -> 0x0079 }
            B2.B r8 = new B2.B     // Catch:{ all -> 0x0079 }
            int r0 = r4.hashCode()     // Catch:{ all -> 0x0079 }
            switch(r0) {
                case -1396342996: goto L_0x004f;
                case -1052618729: goto L_0x0045;
                case -239580146: goto L_0x003b;
                case 604727084: goto L_0x0031;
                case 1167692200: goto L_0x0027;
                case 1778294298: goto L_0x001d;
                case 1911491517: goto L_0x0013;
                default: goto L_0x0012;
            }
        L_0x0012:
            goto L_0x0059
        L_0x0013:
            java.lang.String r0 = "rewarded_interstitial"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0059
            r4 = 3
            goto L_0x005a
        L_0x001d:
            java.lang.String r0 = "app_open_ad"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0059
            r4 = 6
            goto L_0x005a
        L_0x0027:
            java.lang.String r0 = "app_open"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0059
            r4 = 5
            goto L_0x005a
        L_0x0031:
            java.lang.String r0 = "interstitial"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0059
            r4 = 1
            goto L_0x005a
        L_0x003b:
            java.lang.String r0 = "rewarded"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0059
            r4 = 2
            goto L_0x005a
        L_0x0045:
            java.lang.String r0 = "native"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0059
            r4 = 4
            goto L_0x005a
        L_0x004f:
            java.lang.String r0 = "banner"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0059
            r4 = 0
            goto L_0x005a
        L_0x0059:
            r4 = -1
        L_0x005a:
            switch(r4) {
                case 0: goto L_0x007b;
                case 1: goto L_0x007b;
                case 2: goto L_0x007b;
                case 3: goto L_0x007b;
                case 4: goto L_0x007b;
                case 5: goto L_0x007b;
                case 6: goto L_0x005e;
                default: goto L_0x005d;
            }
        L_0x005d:
            goto L_0x0071
        L_0x005e:
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.Ab     // Catch:{ all -> 0x0079 }
            M1.r r0 = M1.r.f3035d     // Catch:{ all -> 0x0079 }
            com.google.android.gms.internal.ads.F7 r0 = r0.f3038c     // Catch:{ all -> 0x0079 }
            java.lang.Object r4 = r0.a(r4)     // Catch:{ all -> 0x0079 }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ all -> 0x0079 }
            boolean r4 = r4.booleanValue()     // Catch:{ all -> 0x0079 }
            if (r4 == 0) goto L_0x0071
            goto L_0x007b
        L_0x0071:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x0079 }
            java.lang.String r5 = "Internal Error"
            r4.<init>(r5)     // Catch:{ all -> 0x0079 }
            throw r4     // Catch:{ all -> 0x0079 }
        L_0x0079:
            r4 = move-exception
            goto L_0x00a2
        L_0x007b:
            r4 = 17
            r8.<init>(r4)     // Catch:{ all -> 0x0079 }
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch:{ all -> 0x0079 }
            r4.<init>()     // Catch:{ all -> 0x0079 }
            r4.add(r8)     // Catch:{ all -> 0x0079 }
            U1.a r4 = new U1.a     // Catch:{ all -> 0x0079 }
            java.lang.Object r8 = p2.C2574b.j2(r3)     // Catch:{ all -> 0x0079 }
            android.content.Context r8 = (android.content.Context) r8     // Catch:{ all -> 0x0079 }
            int r8 = r7.f2972v     // Catch:{ all -> 0x0079 }
            int r0 = r7.f2969s     // Catch:{ all -> 0x0079 }
            java.lang.String r7 = r7.f2968r     // Catch:{ all -> 0x0079 }
            F1.j r1 = new F1.j     // Catch:{ all -> 0x0079 }
            r1.<init>(r8, r7, r0)     // Catch:{ all -> 0x0079 }
            r4.<init>()     // Catch:{ all -> 0x0079 }
            r6.collectSignals(r4, r5)     // Catch:{ all -> 0x0079 }
            return
        L_0x00a2:
            java.lang.String r5 = "Error generating signals for RTB"
            Q1.j.g(r5, r4)
            java.lang.String r5 = "adapter.collectSignals"
            com.google.android.gms.internal.ads.C7.u(r3, r4, r5)
            android.os.RemoteException r3 = new android.os.RemoteException
            r3.<init>()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1641rb.h3(p2.a, java.lang.String, android.os.Bundle, android.os.Bundle, M1.e1, com.google.android.gms.internal.ads.ob):void");
    }

    /* JADX WARNING: type inference failed for: r6v1, types: [java.lang.Object, S1.k] */
    /* JADX WARNING: type inference failed for: r8v3, types: [java.lang.Object, S1.k] */
    public final void r1(String str, String str2, b1 b1Var, C2573a aVar, C1248ib ibVar, C0791Oa oa, D8 d8) {
        RtbAdapter rtbAdapter = this.f16238r;
        try {
            Sn sn = new Sn(10, ibVar);
            Context context = (Context) C2574b.j2(aVar);
            d4(str2);
            c4(b1Var);
            e4(b1Var);
            f4(b1Var, str2);
            rtbAdapter.loadRtbNativeAdMapper(new Object(), sn);
        } catch (Throwable th) {
            j.g("Adapter failed to render native ad.", th);
            C7.u(aVar, th, "adapter.loadRtbNativeAd");
            throw new RemoteException();
        }
    }

    public final boolean v1(C2574b bVar) {
        return false;
    }

    public final void w3(String str) {
    }
}
