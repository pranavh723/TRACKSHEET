package com.google.android.gms.internal.ads;

import F1.C0117b;
import F1.u;
import L1.m;
import M1.C0153n;
import M1.C0171w0;
import M1.r;
import O4.N;
import P1.C0347p;
import P1.F;
import P1.K;
import P1.w;
import Q1.j;
import S1.a;
import S1.c;
import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import i2.C2338b;
import io.flutter.Build;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import n.C2477s;
import org.json.JSONObject;
import p2.C2573a;
import p2.C2574b;

public class Xi implements R1, C0924b3, C1846w3, M3, C2338b, c, Fu, C1531ow, C8, C0899af, C1220hr, Ri, C1263ir, Zp {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f12732r;

    /* renamed from: s  reason: collision with root package name */
    public Object f12733s;

    /* renamed from: t  reason: collision with root package name */
    public Object f12734t;

    public /* synthetic */ Xi(int i6, Object obj, Object obj2) {
        this.f12732r = i6;
        this.f12733s = obj;
        this.f12734t = obj2;
    }

    public void A(C0117b bVar) {
        int i6 = bVar.f1913a;
        C0791Oa oa = (C0791Oa) this.f12733s;
        try {
            String canonicalName = ((a) this.f12734t).getClass().getCanonicalName();
            String str = bVar.f1914b;
            String str2 = bVar.f1915c;
            j.d(canonicalName + "failed to load mediation ad: ErrorCode = " + i6 + ". ErrorMessage = " + str + ". ErrorDomain = " + str2);
            oa.J0(bVar.b());
            oa.Z0(i6, str);
            oa.w(i6);
        } catch (RemoteException e4) {
            j.g("", e4);
        }
    }

    public void C(boolean z3, Context context, Ah ah) {
        C1216hn hnVar = (C1216hn) this.f12733s;
        Object obj = ((Rm) this.f12734t).f11661b;
        try {
            ((Lq) obj).b(z3);
            if (((Q1.a) hnVar.f14438d).f5013t < ((Integer) r.f3035d.f3038c.a(H7.f9901M0)).intValue()) {
                ((Lq) obj).f10740a.d0();
            } else {
                ((Lq) obj).f10740a.j1(new C2574b(context));
            }
        } catch (Fq e4) {
            j.h("Cannot show interstitial.");
            throw new Exception(e4.getCause());
        } catch (Throwable th) {
            throw new Exception(th);
        }
    }

    public void O(int i6) {
        ((C0731Fd) this.f12733s).c(new RuntimeException(C2477s.c(i6, "onConnectionSuspended: ")));
    }

    public void R() {
        try {
            ((C0731Fd) this.f12733s).b((K9) ((C1629r6) ((f2.j) this.f12734t).f19423s).t());
        } catch (DeadObjectException e4) {
            ((C0731Fd) this.f12733s).c(e4);
        }
    }

    public Xu a() {
        Xu a6 = ((Fu) this.f12734t).a();
        C0697Ae ae = (C0697Ae) this.f12733s;
        C1747tt ttVar = new C1747tt(12, ae);
        return new C1864we(ae.f8778r, a6, ae.E, ae.f8773F, ae, ttVar);
    }

    public void c(C1128fn fnVar) {
        if (fnVar.v() == 0 && (fnVar.v() & 128) != 0) {
            fnVar.k(6);
            int o6 = fnVar.o() / 4;
            int i6 = 0;
            while (true) {
                C1013d3 d3Var = (C1013d3) this.f12734t;
                if (i6 < o6) {
                    C1054e0 e0Var = (C1054e0) this.f12733s;
                    fnVar.f(e0Var.f13975b, 0, 4);
                    e0Var.s(0);
                    int f6 = e0Var.f(16);
                    e0Var.u(3);
                    if (f6 == 0) {
                        e0Var.u(13);
                    } else {
                        int f7 = e0Var.f(13);
                        if (d3Var.f13801f.get(f7) == null) {
                            d3Var.f13801f.put(f7, new C0968c3(new PG(d3Var, f7)));
                        }
                    }
                    i6++;
                } else {
                    d3Var.f13801f.remove(0);
                    return;
                }
            }
        }
    }

    public /* bridge */ /* synthetic */ N2.c d(C0841Vb vb, Yp yp) {
        return q(vb, yp, (C1472nh) null);
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.Ij, com.google.android.gms.internal.ads.E5] */
    public JSONObject e() {
        return ((E5) this.f12733s).s();
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(12:61|62|63|64|(3:65|66|(1:68)(1:172))|71|72|73|74|75|76|77) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:74:0x0155 */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x01ce  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x01dd  */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x027f A[LOOP:0: B:1:0x0010->B:149:0x027f, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x029d A[EDGE_INSN: B:150:0x029d->B:151:? ?: BREAK  , SYNTHETIC, Splitter:B:150:0x029d] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.android.gms.internal.ads.C1978z3 f(com.google.android.gms.internal.ads.C3 r20) {
        /*
            r19 = this;
            r1 = r19
            r2 = r20
            N.o r3 = r2.f9080C
            java.lang.String r4 = "]"
            java.lang.String r5 = "Error occurred when closing InputStream"
            java.util.Comparator r6 = java.lang.String.CASE_INSENSITIVE_ORDER
            long r7 = android.os.SystemClock.elapsedRealtime()
        L_0x0010:
            r10 = 1
            com.google.android.gms.internal.ads.r3 r0 = r2.f9078A     // Catch:{ IOException -> 0x0018 }
            if (r0 != 0) goto L_0x001b
            java.util.Map r0 = java.util.Collections.EMPTY_MAP     // Catch:{ IOException -> 0x0018 }
            goto L_0x0052
        L_0x0018:
            r0 = move-exception
            goto L_0x01c8
        L_0x001b:
            java.util.HashMap r11 = new java.util.HashMap     // Catch:{ IOException -> 0x0018 }
            r11.<init>()     // Catch:{ IOException -> 0x0018 }
            java.lang.String r12 = r0.f16212b     // Catch:{ IOException -> 0x0018 }
            if (r12 == 0) goto L_0x0029
            java.lang.String r13 = "If-None-Match"
            r11.put(r13, r12)     // Catch:{ IOException -> 0x0018 }
        L_0x0029:
            long r12 = r0.f16214d     // Catch:{ IOException -> 0x0018 }
            r14 = 0
            int r0 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r0 <= 0) goto L_0x0051
            java.lang.String r0 = "If-Modified-Since"
            java.lang.String r14 = "EEE, dd MMM yyyy HH:mm:ss 'GMT'"
            java.text.SimpleDateFormat r15 = new java.text.SimpleDateFormat     // Catch:{ IOException -> 0x0018 }
            java.util.Locale r9 = java.util.Locale.US     // Catch:{ IOException -> 0x0018 }
            r15.<init>(r14, r9)     // Catch:{ IOException -> 0x0018 }
            java.lang.String r9 = "GMT"
            java.util.TimeZone r9 = j$.util.DesugarTimeZone.getTimeZone(r9)     // Catch:{ IOException -> 0x0018 }
            r15.setTimeZone(r9)     // Catch:{ IOException -> 0x0018 }
            java.util.Date r9 = new java.util.Date     // Catch:{ IOException -> 0x0018 }
            r9.<init>(r12)     // Catch:{ IOException -> 0x0018 }
            java.lang.String r9 = r15.format(r9)     // Catch:{ IOException -> 0x0018 }
            r11.put(r0, r9)     // Catch:{ IOException -> 0x0018 }
        L_0x0051:
            r0 = r11
        L_0x0052:
            java.lang.Object r9 = r1.f12733s     // Catch:{ IOException -> 0x0018 }
            com.google.android.gms.internal.ads.t1 r9 = (com.google.android.gms.internal.ads.C1712t1) r9     // Catch:{ IOException -> 0x0018 }
            r9.getClass()     // Catch:{ IOException -> 0x0018 }
            W3.g r9 = com.google.android.gms.internal.ads.C1712t1.m(r2, r0)     // Catch:{ IOException -> 0x0018 }
            int r0 = r9.f6453b     // Catch:{ IOException -> 0x007a }
            java.lang.Object r11 = r9.f6455d     // Catch:{ IOException -> 0x007a }
            java.util.ArrayList r11 = (java.util.ArrayList) r11     // Catch:{ IOException -> 0x007a }
            java.util.List r11 = java.util.Collections.unmodifiableList(r11)     // Catch:{ IOException -> 0x007a }
            r12 = 304(0x130, float:4.26E-43)
            if (r0 != r12) goto L_0x0121
            android.os.SystemClock.elapsedRealtime()     // Catch:{ IOException -> 0x007a }
            com.google.android.gms.internal.ads.r3 r0 = r2.f9078A     // Catch:{ IOException -> 0x007a }
            if (r0 != 0) goto L_0x0081
            com.google.android.gms.internal.ads.z3 r0 = new com.google.android.gms.internal.ads.z3     // Catch:{ IOException -> 0x007d }
            r13 = 0
            r0.<init>(r12, r13, r10, r11)     // Catch:{ IOException -> 0x007a }
            goto L_0x0120
        L_0x007a:
            r0 = move-exception
            goto L_0x01c5
        L_0x007d:
            r0 = move-exception
            r13 = 0
            goto L_0x01c5
        L_0x0081:
            r13 = 0
            java.util.TreeSet r14 = new java.util.TreeSet     // Catch:{ IOException -> 0x007a }
            r14.<init>(r6)     // Catch:{ IOException -> 0x007a }
            boolean r15 = r11.isEmpty()     // Catch:{ IOException -> 0x007a }
            if (r15 != 0) goto L_0x00a6
            java.util.Iterator r15 = r11.iterator()     // Catch:{ IOException -> 0x007a }
        L_0x0091:
            boolean r16 = r15.hasNext()     // Catch:{ IOException -> 0x007a }
            if (r16 == 0) goto L_0x00a6
            java.lang.Object r16 = r15.next()     // Catch:{ IOException -> 0x007a }
            r13 = r16
            com.google.android.gms.internal.ads.v3 r13 = (com.google.android.gms.internal.ads.C1802v3) r13     // Catch:{ IOException -> 0x007a }
            java.lang.String r13 = r13.f17154a     // Catch:{ IOException -> 0x007a }
            r14.add(r13)     // Catch:{ IOException -> 0x007a }
            r13 = 0
            goto L_0x0091
        L_0x00a6:
            java.util.ArrayList r13 = new java.util.ArrayList     // Catch:{ IOException -> 0x007a }
            r13.<init>(r11)     // Catch:{ IOException -> 0x007a }
            java.util.List r11 = r0.f16218h     // Catch:{ IOException -> 0x007a }
            if (r11 == 0) goto L_0x00d4
            boolean r11 = r11.isEmpty()     // Catch:{ IOException -> 0x007a }
            if (r11 != 0) goto L_0x0115
            java.util.List r11 = r0.f16218h     // Catch:{ IOException -> 0x007a }
            java.util.Iterator r11 = r11.iterator()     // Catch:{ IOException -> 0x007a }
        L_0x00bb:
            boolean r15 = r11.hasNext()     // Catch:{ IOException -> 0x007a }
            if (r15 == 0) goto L_0x0115
            java.lang.Object r15 = r11.next()     // Catch:{ IOException -> 0x007a }
            com.google.android.gms.internal.ads.v3 r15 = (com.google.android.gms.internal.ads.C1802v3) r15     // Catch:{ IOException -> 0x007a }
            java.lang.String r10 = r15.f17154a     // Catch:{ IOException -> 0x007a }
            boolean r10 = r14.contains(r10)     // Catch:{ IOException -> 0x007a }
            if (r10 != 0) goto L_0x00d2
            r13.add(r15)     // Catch:{ IOException -> 0x007a }
        L_0x00d2:
            r10 = 1
            goto L_0x00bb
        L_0x00d4:
            java.util.Map r10 = r0.f16217g     // Catch:{ IOException -> 0x007a }
            boolean r10 = r10.isEmpty()     // Catch:{ IOException -> 0x007a }
            if (r10 != 0) goto L_0x0115
            java.util.Map r10 = r0.f16217g     // Catch:{ IOException -> 0x007a }
            java.util.Set r10 = r10.entrySet()     // Catch:{ IOException -> 0x007a }
            java.util.Iterator r10 = r10.iterator()     // Catch:{ IOException -> 0x007a }
        L_0x00e6:
            boolean r11 = r10.hasNext()     // Catch:{ IOException -> 0x007a }
            if (r11 == 0) goto L_0x0115
            java.lang.Object r11 = r10.next()     // Catch:{ IOException -> 0x007a }
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11     // Catch:{ IOException -> 0x007a }
            java.lang.Object r15 = r11.getKey()     // Catch:{ IOException -> 0x007a }
            boolean r15 = r14.contains(r15)     // Catch:{ IOException -> 0x007a }
            if (r15 != 0) goto L_0x00e6
            com.google.android.gms.internal.ads.v3 r15 = new com.google.android.gms.internal.ads.v3     // Catch:{ IOException -> 0x007a }
            java.lang.Object r18 = r11.getKey()     // Catch:{ IOException -> 0x007a }
            r12 = r18
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ IOException -> 0x007a }
            java.lang.Object r11 = r11.getValue()     // Catch:{ IOException -> 0x007a }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ IOException -> 0x007a }
            r15.<init>(r12, r11)     // Catch:{ IOException -> 0x007a }
            r13.add(r15)     // Catch:{ IOException -> 0x007a }
            r12 = 304(0x130, float:4.26E-43)
            goto L_0x00e6
        L_0x0115:
            com.google.android.gms.internal.ads.z3 r10 = new com.google.android.gms.internal.ads.z3     // Catch:{ IOException -> 0x007a }
            byte[] r0 = r0.f16211a     // Catch:{ IOException -> 0x007a }
            r11 = 1
            r12 = 304(0x130, float:4.26E-43)
            r10.<init>(r12, r0, r11, r13)     // Catch:{ IOException -> 0x007a }
            r0 = r10
        L_0x0120:
            return r0
        L_0x0121:
            java.lang.Object r10 = r9.f6456e     // Catch:{ IOException -> 0x007a }
            com.google.android.gms.internal.ads.P3 r10 = (com.google.android.gms.internal.ads.P3) r10     // Catch:{ IOException -> 0x007a }
            if (r10 == 0) goto L_0x0128
            goto L_0x0129
        L_0x0128:
            r10 = 0
        L_0x0129:
            if (r10 == 0) goto L_0x0175
            int r13 = r9.f6454c     // Catch:{ IOException -> 0x007a }
            java.lang.Object r14 = r1.f12734t     // Catch:{ IOException -> 0x007a }
            com.google.android.gms.internal.ads.J3 r14 = (com.google.android.gms.internal.ads.J3) r14     // Catch:{ IOException -> 0x007a }
            com.google.android.gms.internal.ads.Q3 r15 = new com.google.android.gms.internal.ads.Q3     // Catch:{ IOException -> 0x007a }
            r15.<init>(r14, r13)     // Catch:{ IOException -> 0x007a }
            r13 = 1024(0x400, float:1.435E-42)
            byte[] r13 = r14.j(r13)     // Catch:{ all -> 0x0162 }
        L_0x013c:
            int r12 = r10.read(r13)     // Catch:{ all -> 0x014a }
            r1 = -1
            if (r12 == r1) goto L_0x014c
            r1 = 0
            r15.write(r13, r1, r12)     // Catch:{ all -> 0x014a }
            r1 = r19
            goto L_0x013c
        L_0x014a:
            r0 = move-exception
            goto L_0x0164
        L_0x014c:
            r1 = 0
            byte[] r12 = r15.toByteArray()     // Catch:{ all -> 0x014a }
            r10.close()     // Catch:{ IOException -> 0x0155 }
            goto L_0x015a
        L_0x0155:
            java.lang.Object[] r10 = new java.lang.Object[r1]     // Catch:{ IOException -> 0x007a }
            com.google.android.gms.internal.ads.I3.c(r5, r10)     // Catch:{ IOException -> 0x007a }
        L_0x015a:
            r14.g(r13)     // Catch:{ IOException -> 0x007a }
            r15.close()     // Catch:{ IOException -> 0x007a }
            r10 = r12
            goto L_0x0178
        L_0x0162:
            r0 = move-exception
            r13 = 0
        L_0x0164:
            r10.close()     // Catch:{ IOException -> 0x0168 }
            goto L_0x016e
        L_0x0168:
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch:{ IOException -> 0x007a }
            com.google.android.gms.internal.ads.I3.c(r5, r1)     // Catch:{ IOException -> 0x007a }
        L_0x016e:
            r14.g(r13)     // Catch:{ IOException -> 0x007a }
            r15.close()     // Catch:{ IOException -> 0x007a }
            throw r0     // Catch:{ IOException -> 0x007a }
        L_0x0175:
            r1 = 0
            byte[] r10 = new byte[r1]     // Catch:{ IOException -> 0x007a }
        L_0x0178:
            long r12 = android.os.SystemClock.elapsedRealtime()     // Catch:{ IOException -> 0x0195 }
            long r12 = r12 - r7
            boolean r1 = com.google.android.gms.internal.ads.I3.f10252a     // Catch:{ IOException -> 0x0195 }
            if (r1 != 0) goto L_0x0187
            r14 = 3000(0xbb8, double:1.482E-320)
            int r1 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r1 <= 0) goto L_0x01aa
        L_0x0187:
            java.lang.String r1 = "HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]"
            java.lang.Long r12 = java.lang.Long.valueOf(r12)     // Catch:{ IOException -> 0x0195 }
            if (r10 == 0) goto L_0x0197
            int r13 = r10.length     // Catch:{ IOException -> 0x0195 }
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)     // Catch:{ IOException -> 0x0195 }
            goto L_0x0199
        L_0x0195:
            r0 = move-exception
            goto L_0x01c2
        L_0x0197:
            java.lang.String r13 = "null"
        L_0x0199:
            java.lang.Integer r14 = java.lang.Integer.valueOf(r0)     // Catch:{ IOException -> 0x0195 }
            int r15 = r3.f3328c     // Catch:{ IOException -> 0x0195 }
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)     // Catch:{ IOException -> 0x0195 }
            java.lang.Object[] r12 = new java.lang.Object[]{r2, r12, r13, r14, r15}     // Catch:{ IOException -> 0x0195 }
            com.google.android.gms.internal.ads.I3.a(r1, r12)     // Catch:{ IOException -> 0x0195 }
        L_0x01aa:
            r1 = 200(0xc8, float:2.8E-43)
            if (r0 < r1) goto L_0x01bc
            r1 = 299(0x12b, float:4.19E-43)
            if (r0 > r1) goto L_0x01bc
            com.google.android.gms.internal.ads.z3 r1 = new com.google.android.gms.internal.ads.z3     // Catch:{ IOException -> 0x0195 }
            android.os.SystemClock.elapsedRealtime()     // Catch:{ IOException -> 0x0195 }
            r12 = 0
            r1.<init>(r0, r10, r12, r11)     // Catch:{ IOException -> 0x0195 }
            return r1
        L_0x01bc:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ IOException -> 0x0195 }
            r0.<init>()     // Catch:{ IOException -> 0x0195 }
            throw r0     // Catch:{ IOException -> 0x0195 }
        L_0x01c2:
            r17 = r10
            goto L_0x01ca
        L_0x01c5:
            r17 = 0
            goto L_0x01ca
        L_0x01c8:
            r9 = 0
            goto L_0x01c5
        L_0x01ca:
            boolean r1 = r0 instanceof java.net.SocketTimeoutException
            if (r1 == 0) goto L_0x01dd
            com.google.android.gms.internal.ads.Vb r0 = new com.google.android.gms.internal.ads.Vb
            com.google.android.gms.internal.ads.y3 r1 = new com.google.android.gms.internal.ads.y3
            r1.<init>()
            java.lang.String r9 = "socket"
            r10 = 6
            r0.<init>(r10, r9, r1)
            goto L_0x0268
        L_0x01dd:
            boolean r1 = r0 instanceof java.net.MalformedURLException
            java.lang.String r10 = r2.f9083t
            if (r1 != 0) goto L_0x02c0
            if (r9 == 0) goto L_0x02ba
            int r0 = r9.f6453b
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r10}
            java.lang.String r10 = "Unexpected response code %d for %s"
            com.google.android.gms.internal.ads.I3.b(r10, r1)
            if (r17 == 0) goto L_0x025b
            java.lang.Object r1 = r9.f6455d
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.util.List r1 = java.util.Collections.unmodifiableList(r1)
            android.os.SystemClock.elapsedRealtime()
            if (r1 != 0) goto L_0x0204
            goto L_0x022a
        L_0x0204:
            boolean r9 = r1.isEmpty()
            if (r9 == 0) goto L_0x020d
            java.util.Map r9 = java.util.Collections.EMPTY_MAP
            goto L_0x022a
        L_0x020d:
            java.util.TreeMap r9 = new java.util.TreeMap
            r9.<init>(r6)
            java.util.Iterator r10 = r1.iterator()
        L_0x0216:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L_0x022a
            java.lang.Object r11 = r10.next()
            com.google.android.gms.internal.ads.v3 r11 = (com.google.android.gms.internal.ads.C1802v3) r11
            java.lang.String r12 = r11.f17154a
            java.lang.String r11 = r11.f17155b
            r9.put(r12, r11)
            goto L_0x0216
        L_0x022a:
            if (r1 != 0) goto L_0x022d
            goto L_0x0230
        L_0x022d:
            java.util.Collections.unmodifiableList(r1)
        L_0x0230:
            r1 = 401(0x191, float:5.62E-43)
            if (r0 == r1) goto L_0x024d
            r1 = 403(0x193, float:5.65E-43)
            if (r0 != r1) goto L_0x0239
            goto L_0x024d
        L_0x0239:
            r1 = 400(0x190, float:5.6E-43)
            if (r0 < r1) goto L_0x0247
            r1 = 499(0x1f3, float:6.99E-43)
            if (r0 > r1) goto L_0x0247
            com.google.android.gms.internal.ads.t3 r0 = new com.google.android.gms.internal.ads.t3
            r0.<init>()
            throw r0
        L_0x0247:
            com.google.android.gms.internal.ads.y3 r0 = new com.google.android.gms.internal.ads.y3
            r0.<init>()
            throw r0
        L_0x024d:
            com.google.android.gms.internal.ads.Vb r0 = new com.google.android.gms.internal.ads.Vb
            com.google.android.gms.internal.ads.q3 r1 = new com.google.android.gms.internal.ads.q3
            r1.<init>()
            java.lang.String r9 = "auth"
            r10 = 6
            r0.<init>(r10, r9, r1)
            goto L_0x0268
        L_0x025b:
            com.google.android.gms.internal.ads.Vb r0 = new com.google.android.gms.internal.ads.Vb
            com.google.android.gms.internal.ads.y3 r1 = new com.google.android.gms.internal.ads.y3
            r1.<init>()
            java.lang.String r9 = "network"
            r10 = 6
            r0.<init>(r10, r9, r1)
        L_0x0268:
            java.lang.Object r1 = r0.f12405s
            java.lang.String r1 = (java.lang.String) r1
            int r9 = r3.f3327b
            java.lang.Object r0 = r0.f12406t     // Catch:{ F3 -> 0x029e }
            com.google.android.gms.internal.ads.F3 r0 = (com.google.android.gms.internal.ads.F3) r0     // Catch:{ F3 -> 0x029e }
            int r10 = r3.f3328c     // Catch:{ F3 -> 0x029e }
            r11 = 1
            int r10 = r10 + r11
            r3.f3328c = r10     // Catch:{ F3 -> 0x029e }
            float r12 = (float) r9     // Catch:{ F3 -> 0x029e }
            int r12 = (int) r12     // Catch:{ F3 -> 0x029e }
            int r12 = r12 + r9
            r3.f3327b = r12     // Catch:{ F3 -> 0x029e }
            if (r10 > r11) goto L_0x029d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = "-retry [timeout="
            r0.append(r1)
            r0.append(r9)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            r2.d(r0)
            r1 = r19
            goto L_0x0010
        L_0x029d:
            throw r0     // Catch:{ F3 -> 0x029e }
        L_0x029e:
            r0 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            java.lang.String r1 = "-timeout-giveup [timeout="
            r3.append(r1)
            r3.append(r9)
            r3.append(r4)
            java.lang.String r1 = r3.toString()
            r2.d(r1)
            throw r0
        L_0x02ba:
            com.google.android.gms.internal.ads.A3 r1 = new com.google.android.gms.internal.ads.A3
            r1.<init>(r0)
            throw r1
        L_0x02c0:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = java.lang.String.valueOf(r10)
            java.lang.String r3 = "Bad URL "
            java.lang.String r2 = r3.concat(r2)
            r1.<init>(r2, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Xi.f(com.google.android.gms.internal.ads.C3):com.google.android.gms.internal.ads.z3");
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.E5, android.view.View$OnTouchListener] */
    public void g(MotionEvent motionEvent) {
        ((E5) this.f12733s).onTouch((View) null, motionEvent);
    }

    /* JADX WARNING: CFG modification limit reached, blocks count: 111 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object h() {
        /*
            r1 = this;
            monitor-enter(r1)
            java.lang.Object r0 = r1.f12734t     // Catch:{ all -> 0x0009 }
            com.google.android.gms.internal.ads.nh r0 = (com.google.android.gms.internal.ads.C1472nh) r0     // Catch:{ all -> 0x0009 }
            monitor-exit(r1)
            return r0
        L_0x0007:
            monitor-exit(r1)     // Catch:{ all -> 0x0009 }
            throw r0
        L_0x0009:
            r0 = move-exception
            goto L_0x0007
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Xi.h():java.lang.Object");
    }

    /* JADX WARNING: type inference failed for: r6v2 */
    /* JADX WARNING: type inference failed for: r6v5, types: [boolean, int] */
    /* JADX WARNING: type inference failed for: r13v7, types: [java.lang.Object, com.google.android.gms.internal.ads.u2] */
    /* JADX WARNING: type inference failed for: r6v8 */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0122, code lost:
        if (")".equals(com.google.android.gms.internal.ads.C1713t2.a(r7, r9)) == false) goto L_0x00bc;
     */
    /* JADX WARNING: Removed duplicated region for block: B:179:0x0368  */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x037d  */
    /* JADX WARNING: Removed duplicated region for block: B:194:0x03aa A[EDGE_INSN: B:235:0x03aa->B:194:0x03aa ?: BREAK  
    EDGE_INSN: B:236:0x03aa->B:194:0x03aa ?: BREAK  ] */
    /* JADX WARNING: Removed duplicated region for block: B:211:0x03f9  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0133  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void i(byte[] r20, int r21, int r22, com.google.android.gms.internal.ads.S1 r23) {
        /*
            r19 = this;
            r1 = r19
            r0 = r21
            r2 = -1
            r3 = 1
            int r4 = r0 + r22
            java.lang.Object r5 = r1.f12733s
            com.google.android.gms.internal.ads.fn r5 = (com.google.android.gms.internal.ads.C1128fn) r5
            r6 = r20
            r5.h(r4, r6)
            r5.j(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r4 = r5.f14190b     // Catch:{ X5 -> 0x040e }
            java.nio.charset.Charset r6 = java.nio.charset.StandardCharsets.UTF_8     // Catch:{ X5 -> 0x040e }
            java.lang.String r7 = r5.H(r6)     // Catch:{ X5 -> 0x040e }
            r8 = 0
            if (r7 == 0) goto L_0x0410
            java.lang.String r9 = "WEBVTT"
            boolean r7 = r7.startsWith(r9)     // Catch:{ X5 -> 0x040e }
            if (r7 == 0) goto L_0x0410
        L_0x002c:
            java.nio.charset.Charset r4 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r4 = r5.H(r4)
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 == 0) goto L_0x0408
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L_0x003d:
            r6 = 0
            r7 = r2
            r9 = r6
        L_0x0040:
            r11 = 2
            if (r7 != r2) goto L_0x0065
            int r9 = r5.f14190b
            java.nio.charset.Charset r7 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r7 = r5.H(r7)
            if (r7 != 0) goto L_0x004f
            r7 = r6
            goto L_0x0040
        L_0x004f:
            java.lang.String r12 = "STYLE"
            boolean r12 = r12.equals(r7)
            if (r12 == 0) goto L_0x0059
            r7 = r11
            goto L_0x0040
        L_0x0059:
            java.lang.String r11 = "NOTE"
            boolean r7 = r7.startsWith(r11)
            if (r7 == 0) goto L_0x0063
            r7 = r3
            goto L_0x0040
        L_0x0063:
            r7 = 3
            goto L_0x0040
        L_0x0065:
            r5.j(r9)
            if (r7 == 0) goto L_0x03fd
            if (r7 != r3) goto L_0x0079
        L_0x006c:
            java.nio.charset.Charset r6 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r6 = r5.H(r6)
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 != 0) goto L_0x003d
            goto L_0x006c
        L_0x0079:
            if (r7 != r11) goto L_0x03bf
            boolean r7 = r4.isEmpty()
            if (r7 == 0) goto L_0x03b7
            java.nio.charset.Charset r7 = java.nio.charset.StandardCharsets.UTF_8
            r5.H(r7)
            java.lang.Object r7 = r1.f12734t
            com.google.android.gms.internal.ads.t2 r7 = (com.google.android.gms.internal.ads.C1713t2) r7
            java.lang.StringBuilder r9 = r7.f16694b
            r9.setLength(r6)
            int r12 = r5.f14190b
        L_0x0091:
            java.nio.charset.Charset r13 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r13 = r5.H(r13)
            boolean r13 = android.text.TextUtils.isEmpty(r13)
            if (r13 == 0) goto L_0x03b3
            byte[] r13 = r5.f14189a
            int r14 = r5.f14190b
            com.google.android.gms.internal.ads.fn r7 = r7.f16693a
            r7.h(r14, r13)
            r7.j(r12)
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
        L_0x00ae:
            com.google.android.gms.internal.ads.C1713t2.b(r7)
            int r13 = r7.o()
            java.lang.String r14 = "{"
            r15 = 5
            java.lang.String r10 = ""
            if (r13 >= r15) goto L_0x00bf
        L_0x00bc:
            r11 = r8
            goto L_0x0125
        L_0x00bf:
            java.nio.charset.Charset r13 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r13 = r7.b(r15, r13)
            java.lang.String r15 = "::cue"
            boolean r13 = r15.equals(r13)
            if (r13 != 0) goto L_0x00ce
            goto L_0x00bc
        L_0x00ce:
            int r13 = r7.f14190b
            java.lang.String r15 = com.google.android.gms.internal.ads.C1713t2.a(r7, r9)
            if (r15 != 0) goto L_0x00d7
            goto L_0x00bc
        L_0x00d7:
            boolean r16 = r14.equals(r15)
            if (r16 == 0) goto L_0x00e2
            r7.j(r13)
            r11 = r10
            goto L_0x0125
        L_0x00e2:
            java.lang.String r13 = "("
            boolean r13 = r13.equals(r15)
            if (r13 == 0) goto L_0x0117
            int r13 = r7.f14190b
            int r15 = r7.f14191c
            r16 = r6
        L_0x00f0:
            if (r13 >= r15) goto L_0x0108
            if (r16 != 0) goto L_0x0108
            byte[] r11 = r7.f14189a
            int r16 = r13 + 1
            byte r11 = r11[r13]
            char r11 = (char) r11
            r13 = 41
            if (r11 != r13) goto L_0x0101
            r11 = r3
            goto L_0x0102
        L_0x0101:
            r11 = r6
        L_0x0102:
            r13 = r16
            r16 = r11
            r11 = 2
            goto L_0x00f0
        L_0x0108:
            int r13 = r13 + r2
            int r11 = r7.f14190b
            int r13 = r13 - r11
            java.nio.charset.Charset r11 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r11 = r7.b(r13, r11)
            java.lang.String r11 = r11.trim()
            goto L_0x0118
        L_0x0117:
            r11 = r8
        L_0x0118:
            java.lang.String r13 = com.google.android.gms.internal.ads.C1713t2.a(r7, r9)
            java.lang.String r15 = ")"
            boolean r13 = r15.equals(r13)
            if (r13 != 0) goto L_0x0125
            goto L_0x00bc
        L_0x0125:
            if (r11 == 0) goto L_0x03aa
            java.lang.String r13 = com.google.android.gms.internal.ads.C1713t2.a(r7, r9)
            boolean r13 = r14.equals(r13)
            if (r13 != 0) goto L_0x0133
            goto L_0x03aa
        L_0x0133:
            com.google.android.gms.internal.ads.u2 r13 = new com.google.android.gms.internal.ads.u2
            r13.<init>()
            r13.f16855a = r10
            r13.f16856b = r10
            java.util.Set r14 = java.util.Collections.EMPTY_SET
            r13.f16857c = r14
            r13.f16858d = r10
            r13.f16859e = r8
            r13.f16861g = r6
            r13.f16863i = r6
            r13.j = r2
            r13.f16864k = r2
            r13.f16865l = r2
            r13.f16866m = r2
            r13.f16868o = r2
            r13.f16869p = r6
            boolean r14 = r10.equals(r11)
            if (r14 == 0) goto L_0x015c
            r11 = r6
            goto L_0x01b9
        L_0x015c:
            r14 = 91
            int r14 = r11.indexOf(r14)
            if (r14 == r2) goto L_0x0181
            java.util.regex.Pattern r15 = com.google.android.gms.internal.ads.C1713t2.f16691c
            java.lang.String r8 = r11.substring(r14)
            java.util.regex.Matcher r8 = r15.matcher(r8)
            boolean r15 = r8.matches()
            if (r15 == 0) goto L_0x017d
            java.lang.String r8 = r8.group(r3)
            r8.getClass()
            r13.f16858d = r8
        L_0x017d:
            java.lang.String r11 = r11.substring(r6, r14)
        L_0x0181:
            int r8 = com.google.android.gms.internal.ads.So.f11890a
            java.lang.String r8 = "\\."
            java.lang.String[] r8 = r11.split(r8, r2)
            r11 = r8[r6]
            r14 = 35
            int r14 = r11.indexOf(r14)
            if (r14 == r2) goto L_0x01a1
            java.lang.String r15 = r11.substring(r6, r14)
            r13.f16856b = r15
            int r14 = r14 + r3
            java.lang.String r11 = r11.substring(r14)
            r13.f16855a = r11
            goto L_0x01a3
        L_0x01a1:
            r13.f16856b = r11
        L_0x01a3:
            int r11 = r8.length
            if (r11 <= r3) goto L_0x01b7
            java.lang.Object[] r8 = java.util.Arrays.copyOfRange(r8, r3, r11)
            java.lang.String[] r8 = (java.lang.String[]) r8
            java.util.HashSet r11 = new java.util.HashSet
            java.util.List r8 = java.util.Arrays.asList(r8)
            r11.<init>(r8)
            r13.f16857c = r11
        L_0x01b7:
            r11 = r6
            r8 = 0
        L_0x01b9:
            java.lang.String r14 = "}"
            if (r11 != 0) goto L_0x0397
            int r8 = r7.f14190b
            java.lang.String r11 = com.google.android.gms.internal.ads.C1713t2.a(r7, r9)
            if (r11 == 0) goto L_0x01cb
            boolean r15 = r14.equals(r11)
            if (r15 == 0) goto L_0x01cd
        L_0x01cb:
            r15 = r3
            goto L_0x01ce
        L_0x01cd:
            r15 = r6
        L_0x01ce:
            if (r15 != 0) goto L_0x01e0
            r7.j(r8)
            com.google.android.gms.internal.ads.C1713t2.b(r7)
            java.lang.String r8 = com.google.android.gms.internal.ads.C1713t2.c(r7, r9)
            boolean r16 = r10.equals(r8)
            if (r16 == 0) goto L_0x01e4
        L_0x01e0:
            r1 = 3
        L_0x01e1:
            r6 = 2
            goto L_0x038f
        L_0x01e4:
            java.lang.String r2 = com.google.android.gms.internal.ads.C1713t2.a(r7, r9)
            java.lang.String r6 = ":"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L_0x01f1
            goto L_0x01e0
        L_0x01f1:
            com.google.android.gms.internal.ads.C1713t2.b(r7)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r6 = 0
        L_0x01fa:
            java.lang.String r3 = ";"
            if (r6 != 0) goto L_0x0226
            int r1 = r7.f14190b
            r17 = r6
            java.lang.String r6 = com.google.android.gms.internal.ads.C1713t2.a(r7, r9)
            if (r6 != 0) goto L_0x020a
            r1 = 0
            goto L_0x022a
        L_0x020a:
            boolean r18 = r14.equals(r6)
            if (r18 != 0) goto L_0x021f
            boolean r3 = r3.equals(r6)
            if (r3 == 0) goto L_0x0217
            goto L_0x021f
        L_0x0217:
            r2.append(r6)
            r1 = r19
            r6 = r17
            goto L_0x01fa
        L_0x021f:
            r7.j(r1)
            r6 = 1
            r1 = r19
            goto L_0x01fa
        L_0x0226:
            java.lang.String r1 = r2.toString()
        L_0x022a:
            if (r1 == 0) goto L_0x0232
            boolean r2 = r10.equals(r1)
            if (r2 == 0) goto L_0x0235
        L_0x0232:
            r1 = 3
            r3 = 1
            goto L_0x01e1
        L_0x0235:
            int r2 = r7.f14190b
            java.lang.String r6 = com.google.android.gms.internal.ads.C1713t2.a(r7, r9)
            boolean r3 = r3.equals(r6)
            if (r3 == 0) goto L_0x0242
            goto L_0x024b
        L_0x0242:
            boolean r3 = r14.equals(r6)
            if (r3 == 0) goto L_0x0232
            r7.j(r2)
        L_0x024b:
            java.lang.String r2 = "color"
            boolean r2 = r2.equals(r8)
            if (r2 == 0) goto L_0x025e
            r2 = 1
            int r1 = com.google.android.gms.internal.ads.C1561pi.a(r1, r2)
            r13.f16860f = r1
            r13.f16861g = r2
        L_0x025c:
            r3 = r2
            goto L_0x01e0
        L_0x025e:
            r2 = 1
            java.lang.String r3 = "background-color"
            boolean r3 = r3.equals(r8)
            if (r3 == 0) goto L_0x0270
            int r1 = com.google.android.gms.internal.ads.C1561pi.a(r1, r2)
            r13.f16862h = r1
            r13.f16863i = r2
            goto L_0x025c
        L_0x0270:
            java.lang.String r3 = "ruby-position"
            boolean r3 = r3.equals(r8)
            if (r3 == 0) goto L_0x028f
            java.lang.String r3 = "over"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0283
            r13.f16868o = r2
            goto L_0x0232
        L_0x0283:
            java.lang.String r2 = "under"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x0232
            r1 = 2
            r13.f16868o = r1
            goto L_0x0232
        L_0x028f:
            java.lang.String r2 = "text-combine-upright"
            boolean r2 = r2.equals(r8)
            if (r2 == 0) goto L_0x02ad
            java.lang.String r2 = "all"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L_0x02a7
            java.lang.String r2 = "digits"
            boolean r1 = r1.startsWith(r2)
            if (r1 == 0) goto L_0x02a9
        L_0x02a7:
            r1 = 1
            goto L_0x02aa
        L_0x02a9:
            r1 = 0
        L_0x02aa:
            r13.f16869p = r1
            goto L_0x0232
        L_0x02ad:
            java.lang.String r2 = "text-decoration"
            boolean r2 = r2.equals(r8)
            if (r2 == 0) goto L_0x02c2
            java.lang.String r2 = "underline"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x0232
            r2 = 1
            r13.j = r2
            goto L_0x0232
        L_0x02c2:
            java.lang.String r2 = "font-family"
            boolean r2 = r2.equals(r8)
            if (r2 == 0) goto L_0x02d2
            java.lang.String r1 = com.google.android.gms.internal.ads.J7.l(r1)
            r13.f16859e = r1
            goto L_0x0232
        L_0x02d2:
            java.lang.String r2 = "font-weight"
            boolean r2 = r2.equals(r8)
            if (r2 == 0) goto L_0x02e7
            java.lang.String r2 = "bold"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x0232
            r2 = 1
            r13.f16864k = r2
            goto L_0x025c
        L_0x02e7:
            r2 = 1
            java.lang.String r3 = "font-style"
            boolean r3 = r3.equals(r8)
            if (r3 == 0) goto L_0x02fc
            java.lang.String r3 = "italic"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L_0x025c
            r13.f16865l = r2
            goto L_0x0232
        L_0x02fc:
            java.lang.String r2 = "font-size"
            boolean r2 = r2.equals(r8)
            if (r2 == 0) goto L_0x0232
            java.util.regex.Pattern r2 = com.google.android.gms.internal.ads.C1713t2.f16692d
            java.lang.String r3 = com.google.android.gms.internal.ads.J7.l(r1)
            java.util.regex.Matcher r2 = r2.matcher(r3)
            boolean r3 = r2.matches()
            if (r3 != 0) goto L_0x032e
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Invalid font-size: '"
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = "'."
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = "WebvttCssParser"
            com.google.android.gms.internal.ads.Ih.M(r2, r1)
            goto L_0x0232
        L_0x032e:
            r1 = 2
            java.lang.String r3 = r2.group(r1)
            r3.getClass()
            int r1 = r3.hashCode()
            r6 = 37
            if (r1 == r6) goto L_0x035b
            r6 = 3240(0xca8, float:4.54E-42)
            if (r1 == r6) goto L_0x0351
            r6 = 3592(0xe08, float:5.033E-42)
            if (r1 == r6) goto L_0x0347
            goto L_0x0365
        L_0x0347:
            java.lang.String r1 = "px"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L_0x0365
            r1 = 0
            goto L_0x0366
        L_0x0351:
            java.lang.String r1 = "em"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L_0x0365
            r1 = 1
            goto L_0x0366
        L_0x035b:
            java.lang.String r1 = "%"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L_0x0365
            r1 = 2
            goto L_0x0366
        L_0x0365:
            r1 = -1
        L_0x0366:
            if (r1 == 0) goto L_0x037d
            r3 = 1
            if (r1 == r3) goto L_0x0378
            r6 = 2
            if (r1 != r6) goto L_0x0372
            r1 = 3
            r13.f16866m = r1
            goto L_0x0382
        L_0x0372:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L_0x0378:
            r1 = 3
            r6 = 2
            r13.f16866m = r6
            goto L_0x0382
        L_0x037d:
            r1 = 3
            r3 = 1
            r6 = 2
            r13.f16866m = r3
        L_0x0382:
            java.lang.String r2 = r2.group(r3)
            r2.getClass()
            float r2 = java.lang.Float.parseFloat(r2)
            r13.f16867n = r2
        L_0x038f:
            r1 = r19
            r8 = r11
            r11 = r15
            r2 = -1
            r6 = 0
            goto L_0x01b9
        L_0x0397:
            r1 = 3
            r6 = 2
            boolean r2 = r14.equals(r8)
            if (r2 == 0) goto L_0x03a2
            r12.add(r13)
        L_0x03a2:
            r1 = r19
            r11 = r6
            r2 = -1
            r6 = 0
            r8 = 0
            goto L_0x00ae
        L_0x03aa:
            r0.addAll(r12)
        L_0x03ad:
            r1 = r19
            r2 = -1
            r8 = 0
            goto L_0x003d
        L_0x03b3:
            r1 = r19
            goto L_0x0091
        L_0x03b7:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "A style block was found after the first cue."
            r0.<init>(r1)
            throw r0
        L_0x03bf:
            java.util.regex.Pattern r1 = com.google.android.gms.internal.ads.B2.f8939a
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r2 = r5.H(r1)
            if (r2 != 0) goto L_0x03ca
            goto L_0x03ef
        L_0x03ca:
            java.util.regex.Pattern r6 = com.google.android.gms.internal.ads.B2.f8939a
            java.util.regex.Matcher r7 = r6.matcher(r2)
            boolean r8 = r7.matches()
            if (r8 != 0) goto L_0x03f1
            java.lang.String r1 = r5.H(r1)
            if (r1 == 0) goto L_0x03ef
            java.util.regex.Matcher r1 = r6.matcher(r1)
            boolean r6 = r1.matches()
            if (r6 == 0) goto L_0x03ef
            java.lang.String r2 = r2.trim()
            com.google.android.gms.internal.ads.v2 r1 = com.google.android.gms.internal.ads.B2.c(r2, r1, r5, r0)
            goto L_0x03f7
        L_0x03ef:
            r1 = 0
            goto L_0x03f7
        L_0x03f1:
            r1 = 0
            com.google.android.gms.internal.ads.v2 r2 = com.google.android.gms.internal.ads.B2.c(r1, r7, r5, r0)
            r1 = r2
        L_0x03f7:
            if (r1 == 0) goto L_0x03ad
            r4.add(r1)
            goto L_0x03ad
        L_0x03fd:
            com.google.android.gms.internal.ads.Kq r0 = new com.google.android.gms.internal.ads.Kq
            r0.<init>((java.util.ArrayList) r4)
            r1 = r23
            com.google.android.gms.internal.ads.Ih.h(r0, r1)
            return
        L_0x0408:
            r1 = r23
            r1 = r19
            goto L_0x002c
        L_0x040e:
            r0 = move-exception
            goto L_0x0427
        L_0x0410:
            r5.j(r4)     // Catch:{ X5 -> 0x040e }
            java.lang.String r0 = r5.H(r6)     // Catch:{ X5 -> 0x040e }
            java.lang.String r1 = "Expected WEBVTT. Got "
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ X5 -> 0x040e }
            java.lang.String r0 = r1.concat(r0)     // Catch:{ X5 -> 0x040e }
            r1 = 0
            com.google.android.gms.internal.ads.X5 r0 = com.google.android.gms.internal.ads.X5.a(r1, r0)     // Catch:{ X5 -> 0x040e }
            throw r0     // Catch:{ X5 -> 0x040e }
        L_0x0427:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Xi.i(byte[], int, int, com.google.android.gms.internal.ads.S1):void");
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [com.google.android.gms.internal.ads.Ij, android.view.View$OnClickListener, com.google.android.gms.internal.ads.E5] */
    public void j() {
        C0960bv bvVar = C1869wj.f17386G;
        ? r12 = (E5) this.f12733s;
        Map m6 = r12.m();
        if (m6 != null) {
            int i6 = bvVar.f13575u;
            int i7 = 0;
            while (i7 < i6) {
                Object obj = m6.get((String) bvVar.get(i7));
                i7++;
                if (obj != null) {
                    r12.onClick((ViewGroup) this.f12734t);
                    return;
                }
            }
        }
    }

    public Object k(Object obj) {
        switch (this.f12732r) {
            case 24:
                return r((C1477nm) obj);
            default:
                ContentValues contentValues = new ContentValues();
                N3 n32 = (N3) this.f12734t;
                contentValues.put(Constants.TIMESTAMP, Long.valueOf(n32.f10923a));
                contentValues.put("gws_query_id", (String) n32.f10925c);
                contentValues.put("url", (String) n32.f10926d);
                contentValues.put("event_state", Integer.valueOf(n32.f10924b - 1));
                ((SQLiteDatabase) obj).insert("offline_buffered_pings", (String) null, contentValues);
                K k5 = m.f2706B.f2710c;
                C2004zm zmVar = (C2004zm) this.f12733s;
                w a6 = K.a(zmVar.f18060r);
                if (a6 != null) {
                    try {
                        a6.zze(new C2574b(zmVar.f18060r));
                    } catch (RemoteException e4) {
                        F.n("Failed to schedule offline ping sender.", e4);
                    }
                }
                return null;
        }
    }

    public I l(Object... objArr) {
        Constructor constructor;
        synchronized (((AtomicBoolean) this.f12734t)) {
            if (!((AtomicBoolean) this.f12734t).get()) {
                try {
                    constructor = ((F) this.f12733s).a();
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.f12734t).set(true);
                } catch (Exception e4) {
                    throw new RuntimeException("Error instantiating extension", e4);
                }
            }
            constructor = null;
        }
        if (constructor == null) {
            return null;
        }
        try {
            return (I) constructor.newInstance(objArr);
        } catch (Exception e6) {
            throw new IllegalStateException("Unexpected error creating extractor", e6);
        }
    }

    public void m(String str, int i6, String str2, boolean z3) {
        switch (this.f12732r) {
            case 19:
                HashMap hashMap = new HashMap();
                hashMap.put("messageType", "validatorHtmlLoaded");
                hashMap.put("id", (String) ((Map) this.f12734t).get("id"));
                ((Hj) this.f12733s).f10193b.b(hashMap);
                return;
            default:
                C0731Fd fd = (C0731Fd) this.f12734t;
                if (z3) {
                    if (((Boolean) r.f3035d.f3038c.a(H7.f10040h2)).booleanValue()) {
                        m.f2706B.j.getClass();
                        ((Bundle) this.f12733s).putLong("rendering-webview-load-html-end", System.currentTimeMillis());
                    }
                    fd.b((Object) null);
                    return;
                }
                fd.c(new Exception("Ad Web View failed to load. Error code: " + i6 + ", Description: " + str + ", Failing URL: " + str2));
                return;
        }
    }

    public void p(Object obj) {
        switch (this.f12732r) {
            case 14:
                C0989cg cgVar = (C0989cg) this.f12734t;
                Gq gq = cgVar.f13706y;
                List e4 = cgVar.e();
                String str = (String) this.f12733s;
                gq.a(cgVar.f13705x.c(cgVar.f13703v, cgVar.f13704w, false, str, (String) obj, e4));
                return;
            case 16:
                C0724Ed.f9486f.execute(new O4(22, (Object) (N) this.f12734t));
                ((C0153n) this.f12733s).p((C0776Lg) obj);
                return;
            case 20:
                ((C0767Ke) obj).l0((String) this.f12733s, (C1852w9) this.f12734t);
                return;
            case Build.API_LEVELS.API_22 /*22*/:
                ((C1871wl) obj).f17404D = true;
                ((Jl) this.f12734t).f10443u.b((String) this.f12733s);
                return;
            default:
                String str2 = (String) obj;
                try {
                    C1335kc kcVar = (C1335kc) this.f12734t;
                    Parcel R6 = kcVar.R();
                    R6.writeString(str2);
                    F5.c(R6, (C1030dc) this.f12733s);
                    kcVar.U2(R6, 1);
                    return;
                } catch (RemoteException e6) {
                    F.n("Service can't call client", e6);
                    return;
                }
        }
    }

    public synchronized N2.c q(C0841Vb vb, Yp yp, C1472nh nhVar) {
        C1423mc mcVar;
        this.f12734t = nhVar;
        if (nhVar == null || (mcVar = (C1423mc) vb.f12405s) == null) {
            return ((C1528ot) this.f12733s).o(vb, yp, nhVar);
        }
        C0846Vg e4 = nhVar.e();
        return e4.a(e4.c(C7.t0(mcVar)));
    }

    /* JADX WARNING: type inference failed for: r13v0, types: [java.lang.Object, com.google.android.gms.internal.ads.om] */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x029c, code lost:
        return r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:?, code lost:
        r1 = new java.io.InputStreamReader(r14.getInputStream());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:?, code lost:
        r0 = L1.m.f2706B.f2710c;
        r0 = new java.lang.StringBuilder(8192);
        r2 = new char[2048];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x016c, code lost:
        r3 = r1.read(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0171, code lost:
        if (r3 == -1) goto L_0x017a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0173, code lost:
        r0.append(r2, 0, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0178, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x017a, code lost:
        r0 = r0.toString();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:?, code lost:
        m2.b.d(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0185, code lost:
        if (Q1.g.c() != false) goto L_0x0188;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0188, code lost:
        if (r0 == null) goto L_0x0198;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x018a, code lost:
        r15.d("onNetworkResponseBody", new N0.h(r0.getBytes()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0198, code lost:
        r13.f15710c = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x019e, code lost:
        if (android.text.TextUtils.isEmpty(r0) == false) goto L_0x01ba;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x01b0, code lost:
        if (((java.lang.Boolean) M1.r.f3035d.f3038c.a(com.google.android.gms.internal.ads.H7.f10084o5)).booleanValue() == false) goto L_0x01b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x01b9, code lost:
        throw new com.google.android.gms.internal.ads.Ll(3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x01ba, code lost:
        L1.m.f2706B.j.getClass();
        r13.f15711d = android.os.SystemClock.elapsedRealtime() - r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:?, code lost:
        r14.disconnect();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x01d0, code lost:
        r2 = r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.android.gms.internal.ads.C1521om r(com.google.android.gms.internal.ads.C1477nm r22) {
        /*
            r21 = this;
            r1 = r21
            r0 = r22
            java.lang.Object r2 = r1.f12734t
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = r0.f15433a
            int r4 = r0.f15434b
            java.util.HashMap r5 = r0.f15435c
            byte[] r6 = r0.f15436d
            java.lang.String r7 = r0.f15437e
            L1.m r0 = L1.m.f2706B
            m2.a r0 = r0.j
            r0.getClass()
            long r8 = android.os.SystemClock.elapsedRealtime()
            java.lang.String r10 = "Received error HTTP response code: "
            java.lang.String r11 = ""
            java.lang.String r0 = "AdRequestServiceImpl: Sending request: "
            java.lang.String r12 = "SDK version: "
            com.google.android.gms.internal.ads.om r13 = new com.google.android.gms.internal.ads.om     // Catch:{ IOException -> 0x01cd }
            r13.<init>()     // Catch:{ IOException -> 0x01cd }
            r14 = 0
            r13.f15708a = r14     // Catch:{ IOException -> 0x01cd }
            java.util.HashMap r15 = new java.util.HashMap     // Catch:{ IOException -> 0x01cd }
            r15.<init>()     // Catch:{ IOException -> 0x01cd }
            r13.f15709b = r15     // Catch:{ IOException -> 0x01cd }
            r13.f15710c = r11     // Catch:{ IOException -> 0x01cd }
            r14 = -1
            r13.f15711d = r14     // Catch:{ IOException -> 0x01cd }
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x01cd }
            r14.<init>(r12)     // Catch:{ IOException -> 0x01cd }
            r14.append(r2)     // Catch:{ IOException -> 0x01cd }
            java.lang.String r12 = r14.toString()     // Catch:{ IOException -> 0x01cd }
            Q1.j.h(r12)     // Catch:{ IOException -> 0x01cd }
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x01cd }
            r12.<init>(r0)     // Catch:{ IOException -> 0x01cd }
            r12.append(r3)     // Catch:{ IOException -> 0x01cd }
            java.lang.String r0 = r12.toString()     // Catch:{ IOException -> 0x01cd }
            Q1.j.d(r0)     // Catch:{ IOException -> 0x01cd }
            java.net.URL r0 = new java.net.URL     // Catch:{ IOException -> 0x01cd }
            r0.<init>(r3)     // Catch:{ IOException -> 0x01cd }
            java.util.HashMap r3 = new java.util.HashMap     // Catch:{ IOException -> 0x01cd }
            r3.<init>()     // Catch:{ IOException -> 0x01cd }
            r12 = 0
        L_0x0063:
            java.net.URLConnection r0 = r0.openConnection()     // Catch:{ IOException -> 0x01cd }
            r14 = r0
            java.net.HttpURLConnection r14 = (java.net.HttpURLConnection) r14     // Catch:{ IOException -> 0x01cd }
            L1.m r0 = L1.m.f2706B     // Catch:{ Ll -> 0x00a2 }
            P1.K r0 = r0.f2710c     // Catch:{ Ll -> 0x00a2 }
            java.lang.Object r15 = r1.f12733s     // Catch:{ Ll -> 0x00a2 }
            android.content.Context r15 = (android.content.Context) r15     // Catch:{ Ll -> 0x00a2 }
            r0.z(r15, r2, r14, r4)     // Catch:{ Ll -> 0x00a2 }
            java.util.Set r0 = r5.entrySet()     // Catch:{ Ll -> 0x00a2 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ Ll -> 0x00a2 }
        L_0x007d:
            boolean r15 = r0.hasNext()     // Catch:{ Ll -> 0x00a2 }
            if (r15 == 0) goto L_0x00a5
            java.lang.Object r15 = r0.next()     // Catch:{ Ll -> 0x00a2 }
            java.util.Map$Entry r15 = (java.util.Map.Entry) r15     // Catch:{ Ll -> 0x00a2 }
            java.lang.Object r16 = r15.getKey()     // Catch:{ Ll -> 0x00a2 }
            r17 = r0
            r0 = r16
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Ll -> 0x00a2 }
            java.lang.Object r15 = r15.getValue()     // Catch:{ Ll -> 0x00a2 }
            java.lang.String r15 = (java.lang.String) r15     // Catch:{ Ll -> 0x00a2 }
            r14.addRequestProperty(r0, r15)     // Catch:{ Ll -> 0x00a2 }
            r0 = r17
            goto L_0x007d
        L_0x009f:
            r0 = move-exception
            goto L_0x029e
        L_0x00a2:
            r0 = move-exception
            goto L_0x027a
        L_0x00a5:
            boolean r0 = android.text.TextUtils.isEmpty(r7)     // Catch:{ Ll -> 0x00a2 }
            if (r0 != 0) goto L_0x00b0
            java.lang.String r0 = "Content-Type"
            r14.setRequestProperty(r0, r7)     // Catch:{ Ll -> 0x00a2 }
        L_0x00b0:
            Q1.g r15 = new Q1.g     // Catch:{ Ll -> 0x00a2 }
            r15.<init>()     // Catch:{ Ll -> 0x00a2 }
            r15.a(r14, r6)     // Catch:{ all -> 0x00bb }
            r16 = r2
            goto L_0x00cc
        L_0x00bb:
            r0 = move-exception
            java.lang.String r1 = "Network request logging failed."
            Q1.j.g(r1, r0)     // Catch:{ Ll -> 0x00a2 }
            L1.m r1 = L1.m.f2706B     // Catch:{ Ll -> 0x00a2 }
            com.google.android.gms.internal.ads.xd r1 = r1.f2714g     // Catch:{ Ll -> 0x00a2 }
            r16 = r2
            java.lang.String r2 = "HttpRequestFunction.logAdRequest"
            r1.g(r2, r0)     // Catch:{ Ll -> 0x00a2 }
        L_0x00cc:
            int r0 = r6.length     // Catch:{ Ll -> 0x00a2 }
            r1 = 1
            if (r0 <= 0) goto L_0x00ee
            r14.setDoOutput(r1)     // Catch:{ Ll -> 0x00a2 }
            r14.setFixedLengthStreamingMode(r0)     // Catch:{ Ll -> 0x00a2 }
            java.io.BufferedOutputStream r2 = new java.io.BufferedOutputStream     // Catch:{ all -> 0x00e8 }
            java.io.OutputStream r0 = r14.getOutputStream()     // Catch:{ all -> 0x00e8 }
            r2.<init>(r0)     // Catch:{ all -> 0x00e8 }
            r2.write(r6)     // Catch:{ all -> 0x00e6 }
            m2.b.d(r2)     // Catch:{ Ll -> 0x00a2 }
            goto L_0x00ee
        L_0x00e6:
            r0 = move-exception
            goto L_0x00ea
        L_0x00e8:
            r0 = move-exception
            r2 = 0
        L_0x00ea:
            m2.b.d(r2)     // Catch:{ Ll -> 0x00a2 }
            throw r0     // Catch:{ Ll -> 0x00a2 }
        L_0x00ee:
            int r0 = r14.getResponseCode()     // Catch:{ Ll -> 0x00a2 }
            java.util.Map r2 = r14.getHeaderFields()     // Catch:{ Ll -> 0x00a2 }
            java.util.Set r2 = r2.entrySet()     // Catch:{ Ll -> 0x00a2 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ Ll -> 0x00a2 }
        L_0x00fe:
            boolean r18 = r2.hasNext()     // Catch:{ Ll -> 0x00a2 }
            if (r18 == 0) goto L_0x013f
            java.lang.Object r18 = r2.next()     // Catch:{ Ll -> 0x00a2 }
            java.util.Map$Entry r18 = (java.util.Map.Entry) r18     // Catch:{ Ll -> 0x00a2 }
            java.lang.Object r19 = r18.getKey()     // Catch:{ Ll -> 0x00a2 }
            r20 = r1
            r1 = r19
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ Ll -> 0x00a2 }
            java.lang.Object r18 = r18.getValue()     // Catch:{ Ll -> 0x00a2 }
            r19 = r2
            r2 = r18
            java.util.List r2 = (java.util.List) r2     // Catch:{ Ll -> 0x00a2 }
            boolean r18 = r3.containsKey(r1)     // Catch:{ Ll -> 0x00a2 }
            if (r18 == 0) goto L_0x0132
            java.lang.Object r1 = r3.get(r1)     // Catch:{ Ll -> 0x00a2 }
            java.util.List r1 = (java.util.List) r1     // Catch:{ Ll -> 0x00a2 }
            r1.addAll(r2)     // Catch:{ Ll -> 0x00a2 }
        L_0x012d:
            r2 = r19
            r1 = r20
            goto L_0x00fe
        L_0x0132:
            r18 = r4
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch:{ Ll -> 0x00a2 }
            r4.<init>(r2)     // Catch:{ Ll -> 0x00a2 }
            r3.put(r1, r4)     // Catch:{ Ll -> 0x00a2 }
            r4 = r18
            goto L_0x012d
        L_0x013f:
            r20 = r1
            r18 = r4
            r15.b(r14, r0)     // Catch:{ Ll -> 0x00a2 }
            r13.f15708a = r0     // Catch:{ Ll -> 0x00a2 }
            r13.f15709b = r3     // Catch:{ Ll -> 0x00a2 }
            r13.f15710c = r11     // Catch:{ Ll -> 0x00a2 }
            r1 = 200(0xc8, float:2.8E-43)
            r2 = 300(0x12c, float:4.2E-43)
            if (r0 < r1) goto L_0x01d8
            if (r0 >= r2) goto L_0x01d8
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch:{ all -> 0x01d2 }
            java.io.InputStream r0 = r14.getInputStream()     // Catch:{ all -> 0x01d2 }
            r1.<init>(r0)     // Catch:{ all -> 0x01d2 }
            L1.m r0 = L1.m.f2706B     // Catch:{ all -> 0x0178 }
            P1.K r0 = r0.f2710c     // Catch:{ all -> 0x0178 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0178 }
            r2 = 8192(0x2000, float:1.14794E-41)
            r0.<init>(r2)     // Catch:{ all -> 0x0178 }
            r2 = 2048(0x800, float:2.87E-42)
            char[] r2 = new char[r2]     // Catch:{ all -> 0x0178 }
        L_0x016c:
            int r3 = r1.read(r2)     // Catch:{ all -> 0x0178 }
            r4 = -1
            if (r3 == r4) goto L_0x017a
            r4 = 0
            r0.append(r2, r4, r3)     // Catch:{ all -> 0x0178 }
            goto L_0x016c
        L_0x0178:
            r0 = move-exception
            goto L_0x01d0
        L_0x017a:
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0178 }
            m2.b.d(r1)     // Catch:{ Ll -> 0x00a2 }
            boolean r1 = Q1.g.c()     // Catch:{ Ll -> 0x00a2 }
            if (r1 != 0) goto L_0x0188
            goto L_0x0198
        L_0x0188:
            if (r0 == 0) goto L_0x0198
            byte[] r1 = r0.getBytes()     // Catch:{ Ll -> 0x00a2 }
            N0.h r2 = new N0.h     // Catch:{ Ll -> 0x00a2 }
            r2.<init>(r1)     // Catch:{ Ll -> 0x00a2 }
            java.lang.String r1 = "onNetworkResponseBody"
            r15.d(r1, r2)     // Catch:{ Ll -> 0x00a2 }
        L_0x0198:
            r13.f15710c = r0     // Catch:{ Ll -> 0x00a2 }
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch:{ Ll -> 0x00a2 }
            if (r0 == 0) goto L_0x01ba
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f10084o5     // Catch:{ Ll -> 0x00a2 }
            M1.r r1 = M1.r.f3035d     // Catch:{ Ll -> 0x00a2 }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ Ll -> 0x00a2 }
            java.lang.Object r0 = r1.a(r0)     // Catch:{ Ll -> 0x00a2 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ Ll -> 0x00a2 }
            boolean r0 = r0.booleanValue()     // Catch:{ Ll -> 0x00a2 }
            if (r0 == 0) goto L_0x01b3
            goto L_0x01ba
        L_0x01b3:
            com.google.android.gms.internal.ads.Ll r0 = new com.google.android.gms.internal.ads.Ll     // Catch:{ Ll -> 0x00a2 }
            r1 = 3
            r0.<init>(r1)     // Catch:{ Ll -> 0x00a2 }
            throw r0     // Catch:{ Ll -> 0x00a2 }
        L_0x01ba:
            L1.m r0 = L1.m.f2706B     // Catch:{ Ll -> 0x00a2 }
            m2.a r0 = r0.j     // Catch:{ Ll -> 0x00a2 }
            r0.getClass()     // Catch:{ Ll -> 0x00a2 }
            long r0 = android.os.SystemClock.elapsedRealtime()     // Catch:{ Ll -> 0x00a2 }
            long r0 = r0 - r8
            r13.f15711d = r0     // Catch:{ Ll -> 0x00a2 }
        L_0x01c8:
            r14.disconnect()     // Catch:{ IOException -> 0x01cd }
            goto L_0x029c
        L_0x01cd:
            r0 = move-exception
            goto L_0x02a2
        L_0x01d0:
            r2 = r1
            goto L_0x01d4
        L_0x01d2:
            r0 = move-exception
            r2 = 0
        L_0x01d4:
            m2.b.d(r2)     // Catch:{ Ll -> 0x00a2 }
            throw r0     // Catch:{ Ll -> 0x00a2 }
        L_0x01d8:
            r4 = 0
            if (r0 < r2) goto L_0x0252
            r1 = 400(0x190, float:5.6E-43)
            if (r0 >= r1) goto L_0x0252
            java.lang.String r0 = "Location"
            java.lang.String r0 = r14.getHeaderField(r0)     // Catch:{ Ll -> 0x00a2 }
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch:{ Ll -> 0x00a2 }
            if (r1 != 0) goto L_0x0244
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.C7     // Catch:{ Ll -> 0x00a2 }
            M1.r r2 = M1.r.f3035d     // Catch:{ Ll -> 0x00a2 }
            com.google.android.gms.internal.ads.F7 r15 = r2.f3038c     // Catch:{ Ll -> 0x00a2 }
            java.lang.Object r1 = r15.a(r1)     // Catch:{ Ll -> 0x00a2 }
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch:{ Ll -> 0x00a2 }
            boolean r1 = r1.booleanValue()     // Catch:{ Ll -> 0x00a2 }
            if (r1 == 0) goto L_0x0212
            java.net.URI r1 = new java.net.URI     // Catch:{ URISyntaxException -> 0x0207 }
            r1.<init>(r0)     // Catch:{ URISyntaxException -> 0x0207 }
            java.net.URL r0 = r1.toURL()     // Catch:{ URISyntaxException -> 0x0207 }
            goto L_0x0218
        L_0x0207:
            r0 = move-exception
            com.google.android.gms.internal.ads.Ll r1 = new com.google.android.gms.internal.ads.Ll     // Catch:{ Ll -> 0x00a2 }
            java.lang.String r2 = r0.getMessage()     // Catch:{ Ll -> 0x00a2 }
            r1.<init>((java.lang.String) r2, (java.lang.Throwable) r0)     // Catch:{ Ll -> 0x00a2 }
            throw r1     // Catch:{ Ll -> 0x00a2 }
        L_0x0212:
            java.net.URL r1 = new java.net.URL     // Catch:{ Ll -> 0x00a2 }
            r1.<init>(r0)     // Catch:{ Ll -> 0x00a2 }
            r0 = r1
        L_0x0218:
            int r12 = r12 + 1
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.f9977X4     // Catch:{ Ll -> 0x00a2 }
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c     // Catch:{ Ll -> 0x00a2 }
            java.lang.Object r1 = r2.a(r1)     // Catch:{ Ll -> 0x00a2 }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ Ll -> 0x00a2 }
            int r1 = r1.intValue()     // Catch:{ Ll -> 0x00a2 }
            if (r12 > r1) goto L_0x0235
            r14.disconnect()     // Catch:{ IOException -> 0x01cd }
            r1 = r21
            r2 = r16
            r4 = r18
            goto L_0x0063
        L_0x0235:
            java.lang.String r0 = "Too many redirects."
            Q1.j.i(r0)     // Catch:{ Ll -> 0x00a2 }
            com.google.android.gms.internal.ads.Ll r0 = new com.google.android.gms.internal.ads.Ll     // Catch:{ Ll -> 0x00a2 }
            java.lang.String r1 = "Too many redirects"
            r2 = r20
            r0.<init>((int) r2, (java.lang.String) r1)     // Catch:{ Ll -> 0x00a2 }
            throw r0     // Catch:{ Ll -> 0x00a2 }
        L_0x0244:
            java.lang.String r0 = "No location header to follow redirect."
            Q1.j.i(r0)     // Catch:{ Ll -> 0x00a2 }
            com.google.android.gms.internal.ads.Ll r0 = new com.google.android.gms.internal.ads.Ll     // Catch:{ Ll -> 0x00a2 }
            java.lang.String r1 = "No location header to follow redirect"
            r2 = 1
            r0.<init>((int) r2, (java.lang.String) r1)     // Catch:{ Ll -> 0x00a2 }
            throw r0     // Catch:{ Ll -> 0x00a2 }
        L_0x0252:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Ll -> 0x00a2 }
            r1.<init>()     // Catch:{ Ll -> 0x00a2 }
            r1.append(r10)     // Catch:{ Ll -> 0x00a2 }
            r1.append(r0)     // Catch:{ Ll -> 0x00a2 }
            java.lang.String r1 = r1.toString()     // Catch:{ Ll -> 0x00a2 }
            Q1.j.i(r1)     // Catch:{ Ll -> 0x00a2 }
            com.google.android.gms.internal.ads.Ll r1 = new com.google.android.gms.internal.ads.Ll     // Catch:{ Ll -> 0x00a2 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Ll -> 0x00a2 }
            r2.<init>()     // Catch:{ Ll -> 0x00a2 }
            r2.append(r10)     // Catch:{ Ll -> 0x00a2 }
            r2.append(r0)     // Catch:{ Ll -> 0x00a2 }
            java.lang.String r0 = r2.toString()     // Catch:{ Ll -> 0x00a2 }
            r2 = 1
            r1.<init>((int) r2, (java.lang.String) r0)     // Catch:{ Ll -> 0x00a2 }
            throw r1     // Catch:{ Ll -> 0x00a2 }
        L_0x027a:
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.a8     // Catch:{ all -> 0x009f }
            M1.r r2 = M1.r.f3035d     // Catch:{ all -> 0x009f }
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c     // Catch:{ all -> 0x009f }
            java.lang.Object r1 = r2.a(r1)     // Catch:{ all -> 0x009f }
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch:{ all -> 0x009f }
            boolean r1 = r1.booleanValue()     // Catch:{ all -> 0x009f }
            if (r1 == 0) goto L_0x029d
            L1.m r0 = L1.m.f2706B     // Catch:{ all -> 0x009f }
            m2.a r0 = r0.j     // Catch:{ all -> 0x009f }
            r0.getClass()     // Catch:{ all -> 0x009f }
            long r0 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x009f }
            long r0 = r0 - r8
            r13.f15711d = r0     // Catch:{ all -> 0x009f }
            goto L_0x01c8
        L_0x029c:
            return r13
        L_0x029d:
            throw r0     // Catch:{ all -> 0x009f }
        L_0x029e:
            r14.disconnect()     // Catch:{ IOException -> 0x01cd }
            throw r0     // Catch:{ IOException -> 0x01cd }
        L_0x02a2:
            java.lang.String r1 = r0.getMessage()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = "Error while connecting to ad server: "
            java.lang.String r1 = r2.concat(r1)
            Q1.j.i(r1)
            com.google.android.gms.internal.ads.Ll r2 = new com.google.android.gms.internal.ads.Ll
            r2.<init>((java.lang.String) r1, (java.lang.Throwable) r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Xi.r(com.google.android.gms.internal.ads.nm):com.google.android.gms.internal.ads.om");
    }

    public void t(Throwable th) {
        String str;
        switch (this.f12732r) {
            case 14:
                C0989cg cgVar = (C0989cg) this.f12734t;
                Gq gq = cgVar.f13706y;
                List e4 = cgVar.e();
                gq.a(cgVar.f13705x.c(cgVar.f13703v, cgVar.f13704w, false, (String) this.f12733s, (String) null, e4));
                return;
            case 16:
                C0724Ed.f9486f.execute(new O4(22, (Object) (N) this.f12734t));
                ((C0153n) this.f12733s).t(th);
                return;
            case 20:
            case Build.API_LEVELS.API_22 /*22*/:
                return;
            default:
                try {
                    C1335kc kcVar = (C1335kc) this.f12734t;
                    C0171w0 c2 = I7.c(th);
                    if (C7.w(th.getMessage())) {
                        str = c2.f3041s;
                    } else {
                        str = th.getMessage();
                    }
                    C0347p pVar = new C0347p(str, c2.f3040r);
                    Parcel R6 = kcVar.R();
                    F5.c(R6, pVar);
                    kcVar.U2(R6, 2);
                    return;
                } catch (RemoteException e6) {
                    F.n("Service can't call client", e6);
                    return;
                }
        }
    }

    public Xi(Context context) {
        this.f12732r = 6;
        this.f12734t = context;
        this.f12733s = null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public File m23a() {
        if (((File) this.f12733s) == null) {
            this.f12733s = new File(((Context) this.f12734t).getCacheDir(), "volley");
        }
        return (File) this.f12733s;
    }

    public Xi(C1013d3 d3Var) {
        this.f12732r = 4;
        this.f12734t = d3Var;
        this.f12733s = new C1054e0(4, new byte[4]);
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.Ij, com.google.android.gms.internal.ads.E5] */
    /* renamed from: a  reason: collision with other method in class */
    public JSONObject m24a() {
        return ((E5) this.f12733s).a();
    }

    public Xi(Ij ij, ViewGroup viewGroup) {
        this.f12732r = 18;
        this.f12733s = (E5) ij;
        this.f12734t = viewGroup;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m25a() {
        P7 p7 = (P7) ((C1302jn) this.f12733s).f14716d;
        Parcel R6 = p7.R();
        F5.e(R6, (O7) this.f12734t);
        p7.U2(R6, 1);
    }

    public Xi(C1528ot otVar) {
        this.f12732r = 28;
        this.f12733s = otVar;
    }

    public /* synthetic */ Xi(Object obj, Object obj2, int i6, boolean z3) {
        this.f12732r = i6;
        this.f12733s = obj2;
        this.f12734t = obj;
    }

    public Xi(int i6) {
        this.f12732r = i6;
        switch (i6) {
            case 3:
                this.f12733s = new C1128fn();
                this.f12734t = new C1713t2();
                return;
            case 11:
                return;
            default:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.f12733s = byteArrayOutputStream;
                this.f12734t = new DataOutputStream(byteArrayOutputStream);
                return;
        }
    }

    public Xi(F f6) {
        this.f12732r = 1;
        this.f12733s = f6;
        this.f12734t = new AtomicBoolean(false);
    }

    public Xi(C1712t1 t1Var) {
        this.f12732r = 5;
        J3 j32 = new J3(0, (byte) 0);
        this.f12733s = t1Var;
        this.f12734t = j32;
    }

    public Xi(N7 n7) {
        this.f12732r = 7;
        this.f12734t = n7;
        this.f12733s = new HashMap();
    }

    public Xi(L8 l8) {
        this.f12732r = 10;
        this.f12733s = l8;
        Drawable drawable = null;
        try {
            C2573a c2 = l8.c();
            if (c2 != null) {
                drawable = (Drawable) C2574b.j2(c2);
            }
        } catch (RemoteException e4) {
            j.g("", e4);
        }
        this.f12734t = drawable;
        try {
            ((L8) this.f12733s).b();
        } catch (RemoteException e6) {
            j.g("", e6);
        }
        try {
            ((L8) this.f12733s).e();
        } catch (RemoteException e7) {
            j.g("", e7);
        }
        try {
            ((L8) this.f12733s).h();
        } catch (RemoteException e8) {
            j.g("", e8);
        }
        try {
            ((L8) this.f12733s).j();
        } catch (RemoteException e9) {
            j.g("", e9);
        }
    }

    public Xi(C1558pf pfVar, Context context, String str) {
        this.f12732r = 13;
        C1505oD a6 = C1505oD.a(context);
        C1417mD mDVar = pfVar.f15845E0;
        C1084en enVar = new C1084en(a6, mDVar, pfVar.f15847F0, 5);
        C1417mD b6 = C1417mD.b(new C1126fl(mDVar, 20));
        C1417mD b7 = C1417mD.b(C1766uB.f16896r);
        C0859Xf xf = new C0859Xf(a6, pfVar.f15875c, pfVar.f15837A, enVar, b6, b7);
        C1417mD mDVar2 = b6;
        C1417mD mDVar3 = b7;
        C1417mD b8 = C1417mD.b(xf);
        this.f12733s = C1417mD.b(new Uk(b8, mDVar2, mDVar3, 4));
        C1505oD oDVar = a6;
        this.f12734t = C1417mD.b(new C1957yj(C1505oD.b(str), b8, oDVar, mDVar2, mDVar3, pfVar.j, pfVar.f15841C, pfVar.f15914x));
    }

    public Xi(C0960bv bvVar, int[] iArr) {
        this.f12732r = 29;
        this.f12733s = Mu.p(bvVar);
        this.f12734t = iArr;
    }

    private final void n(Throwable th) {
    }

    private final void o(Throwable th) {
    }

    public void b(C1567po poVar, K k5, u uVar) {
    }
}
