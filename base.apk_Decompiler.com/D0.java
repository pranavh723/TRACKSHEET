package B2;

import A.d;
import G2.r;
import K2.b;
import K2.c;
import K2.e;
import M4.C0181d;
import V4.i;
import V4.l;
import V4.m;
import V4.n;
import V4.o;
import V4.t;
import W1.C0430d;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.internal.ads.C0950bl;
import com.google.android.gms.internal.ads.C0986cd;
import com.google.firebase.messaging.u;
import e2.C2241a;
import e2.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import w2.w;

public final class D0 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f607r;

    /* renamed from: s  reason: collision with root package name */
    public Object f608s;

    /* renamed from: t  reason: collision with root package name */
    public Object f609t;

    /* renamed from: u  reason: collision with root package name */
    public Object f610u;

    public /* synthetic */ D0() {
        this.f607r = 10;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v40, resolved type: javax.net.ssl.SSLSocket} */
    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, U5.v] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:58:0x0154=Splitter:B:58:0x0154, B:54:0x0137=Splitter:B:54:0x0137} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void a() {
        /*
            r7 = this;
            java.lang.String r0 = "Unsupported SocketAddress implementation "
            java.lang.Object r1 = r7.f610u     // Catch:{ InterruptedException -> 0x000a }
            java.util.concurrent.CountDownLatch r1 = (java.util.concurrent.CountDownLatch) r1     // Catch:{ InterruptedException -> 0x000a }
            r1.await()     // Catch:{ InterruptedException -> 0x000a }
            goto L_0x0011
        L_0x000a:
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r1.interrupt()
        L_0x0011:
            P4.l r1 = new P4.l
            r1.<init>()
            U5.p r2 = new U5.p
            r2.<init>(r1)
            java.lang.Object r1 = r7.f609t     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            P4.m r1 = (P4.m) r1     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            M4.x r3 = r1.f4879N     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            if (r3 != 0) goto L_0x0043
            javax.net.SocketFactory r0 = r1.f4868A     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            java.net.InetSocketAddress r1 = r1.f4881a     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            java.net.InetAddress r1 = r1.getAddress()     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            java.lang.Object r3 = r7.f609t     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            P4.m r3 = (P4.m) r3     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            java.net.InetSocketAddress r3 = r3.f4881a     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            int r3 = r3.getPort()     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            java.net.Socket r0 = r0.createSocket(r1, r3)     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            goto L_0x0051
        L_0x003a:
            r0 = move-exception
            goto L_0x0175
        L_0x003d:
            r0 = move-exception
            goto L_0x0137
        L_0x0040:
            r0 = move-exception
            goto L_0x0154
        L_0x0043:
            java.net.InetSocketAddress r4 = r3.f3230r     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            if (r4 == 0) goto L_0x0113
            java.net.InetSocketAddress r0 = r3.f3231s     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            java.lang.String r5 = r3.f3232t     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            java.lang.String r3 = r3.f3233u     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            java.net.Socket r0 = P4.m.h(r1, r0, r4, r5, r3)     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
        L_0x0051:
            java.lang.Object r1 = r7.f609t     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            P4.m r1 = (P4.m) r1     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            javax.net.ssl.SSLSocketFactory r3 = r1.f4869B     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            if (r3 == 0) goto L_0x0080
            java.lang.String r1 = r1.f4882b     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            java.net.URI r4 = O4.C0260c0.a(r1)     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            java.lang.String r5 = r4.getHost()     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            if (r5 == 0) goto L_0x0069
            java.lang.String r1 = r4.getHost()     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
        L_0x0069:
            java.lang.Object r4 = r7.f609t     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            P4.m r4 = (P4.m) r4     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            int r4 = r4.l()     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            java.lang.Object r5 = r7.f609t     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            P4.m r5 = (P4.m) r5     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            Q4.b r5 = r5.E     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            javax.net.ssl.SSLSocket r0 = P4.s.a(r3, r0, r1, r4, r5)     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            javax.net.ssl.SSLSession r1 = r0.getSession()     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            goto L_0x0081
        L_0x0080:
            r1 = 0
        L_0x0081:
            r3 = 1
            r0.setTcpNoDelay(r3)     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            U5.d r3 = P5.d.D(r0)     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            U5.p r4 = new U5.p     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            r4.<init>(r3)     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            java.lang.Object r2 = r7.f608s     // Catch:{ l0 -> 0x00cc, Exception -> 0x00c9, all -> 0x00c5 }
            P4.c r2 = (P4.c) r2     // Catch:{ l0 -> 0x00cc, Exception -> 0x00c9, all -> 0x00c5 }
            U5.c r3 = P5.d.C(r0)     // Catch:{ l0 -> 0x00cc, Exception -> 0x00c9, all -> 0x00c5 }
            r2.a(r3, r0)     // Catch:{ l0 -> 0x00cc, Exception -> 0x00c9, all -> 0x00c5 }
            java.lang.Object r2 = r7.f609t     // Catch:{ l0 -> 0x00cc, Exception -> 0x00c9, all -> 0x00c5 }
            P4.m r2 = (P4.m) r2     // Catch:{ l0 -> 0x00cc, Exception -> 0x00c9, all -> 0x00c5 }
            M4.b r3 = r2.f4900u     // Catch:{ l0 -> 0x00cc, Exception -> 0x00c9, all -> 0x00c5 }
            r3.getClass()     // Catch:{ l0 -> 0x00cc, Exception -> 0x00c9, all -> 0x00c5 }
            A.j r5 = new A.j     // Catch:{ l0 -> 0x00cc, Exception -> 0x00c9, all -> 0x00c5 }
            r5.<init>((M4.C0179b) r3)     // Catch:{ l0 -> 0x00cc, Exception -> 0x00c9, all -> 0x00c5 }
            M4.a r3 = M4.C0181d.f3124a     // Catch:{ l0 -> 0x00cc, Exception -> 0x00c9, all -> 0x00c5 }
            java.net.SocketAddress r6 = r0.getRemoteSocketAddress()     // Catch:{ l0 -> 0x00cc, Exception -> 0x00c9, all -> 0x00c5 }
            r5.R(r3, r6)     // Catch:{ l0 -> 0x00cc, Exception -> 0x00c9, all -> 0x00c5 }
            M4.a r3 = M4.C0181d.f3125b     // Catch:{ l0 -> 0x00cc, Exception -> 0x00c9, all -> 0x00c5 }
            java.net.SocketAddress r0 = r0.getLocalSocketAddress()     // Catch:{ l0 -> 0x00cc, Exception -> 0x00c9, all -> 0x00c5 }
            r5.R(r3, r0)     // Catch:{ l0 -> 0x00cc, Exception -> 0x00c9, all -> 0x00c5 }
            M4.a r0 = M4.C0181d.f3126c     // Catch:{ l0 -> 0x00cc, Exception -> 0x00c9, all -> 0x00c5 }
            r5.R(r0, r1)     // Catch:{ l0 -> 0x00cc, Exception -> 0x00c9, all -> 0x00c5 }
            M4.a r0 = O4.X1.f3997a     // Catch:{ l0 -> 0x00cc, Exception -> 0x00c9, all -> 0x00c5 }
            if (r1 != 0) goto L_0x00d0
            M4.g0 r3 = M4.g0.f3136r     // Catch:{ l0 -> 0x00cc, Exception -> 0x00c9, all -> 0x00c5 }
            goto L_0x00d2
        L_0x00c5:
            r0 = move-exception
            r2 = r4
            goto L_0x0175
        L_0x00c9:
            r0 = move-exception
            r2 = r4
            goto L_0x0137
        L_0x00cc:
            r0 = move-exception
            r2 = r4
            goto L_0x0154
        L_0x00d0:
            M4.g0 r3 = M4.g0.f3137s     // Catch:{ l0 -> 0x00cc, Exception -> 0x00c9, all -> 0x00c5 }
        L_0x00d2:
            r5.R(r0, r3)     // Catch:{ l0 -> 0x00cc, Exception -> 0x00c9, all -> 0x00c5 }
            M4.b r0 = r5.g()     // Catch:{ l0 -> 0x00cc, Exception -> 0x00c9, all -> 0x00c5 }
            r2.f4900u = r0     // Catch:{ l0 -> 0x00cc, Exception -> 0x00c9, all -> 0x00c5 }
            java.lang.Object r0 = r7.f609t
            P4.m r0 = (P4.m) r0
            B2.w1 r2 = new B2.w1
            R4.i r3 = r0.f4887g
            r3.getClass()
            R4.g r3 = new R4.g
            r3.<init>(r4)
            r2.<init>(r0, r3)
            r0.f4899t = r2
            java.lang.Object r0 = r7.f609t
            P4.m r0 = (P4.m) r0
            java.lang.Object r0 = r0.f4890k
            monitor-enter(r0)
            java.lang.Object r2 = r7.f609t     // Catch:{ all -> 0x010d }
            P4.m r2 = (P4.m) r2     // Catch:{ all -> 0x010d }
            r2.getClass()     // Catch:{ all -> 0x010d }
            if (r1 == 0) goto L_0x010f
            java.lang.Object r2 = r7.f609t     // Catch:{ all -> 0x010d }
            P4.m r2 = (P4.m) r2     // Catch:{ all -> 0x010d }
            M4.h r3 = new M4.h     // Catch:{ all -> 0x010d }
            r3.<init>((javax.net.ssl.SSLSession) r1)     // Catch:{ all -> 0x010d }
            r2.getClass()     // Catch:{ all -> 0x010d }
            goto L_0x010f
        L_0x010d:
            r1 = move-exception
            goto L_0x0111
        L_0x010f:
            monitor-exit(r0)     // Catch:{ all -> 0x010d }
            goto L_0x0174
        L_0x0111:
            monitor-exit(r0)     // Catch:{ all -> 0x010d }
            throw r1
        L_0x0113:
            M4.k0 r1 = M4.k0.f3178m     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            r3.<init>(r0)     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            java.lang.Object r0 = r7.f609t     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            P4.m r0 = (P4.m) r0     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            M4.x r0 = r0.f4879N     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            java.net.InetSocketAddress r0 = r0.f3230r     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            java.lang.Class r0 = r0.getClass()     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            r3.append(r0)     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            java.lang.String r0 = r3.toString()     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            M4.k0 r0 = r1.g(r0)     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            M4.l0 r1 = new M4.l0     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            r1.<init>(r0)     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
            throw r1     // Catch:{ l0 -> 0x0040, Exception -> 0x003d }
        L_0x0137:
            java.lang.Object r1 = r7.f609t     // Catch:{ all -> 0x003a }
            P4.m r1 = (P4.m) r1     // Catch:{ all -> 0x003a }
            r1.p(r0)     // Catch:{ all -> 0x003a }
            java.lang.Object r0 = r7.f609t
            P4.m r0 = (P4.m) r0
            B2.w1 r1 = new B2.w1
            R4.i r3 = r0.f4887g
            r3.getClass()
            R4.g r3 = new R4.g
            r3.<init>(r2)
            r1.<init>(r0, r3)
        L_0x0151:
            r0.f4899t = r1
            goto L_0x0174
        L_0x0154:
            java.lang.Object r1 = r7.f609t     // Catch:{ all -> 0x003a }
            P4.m r1 = (P4.m) r1     // Catch:{ all -> 0x003a }
            R4.a r3 = R4.a.INTERNAL_ERROR     // Catch:{ all -> 0x003a }
            M4.k0 r0 = r0.f3187r     // Catch:{ all -> 0x003a }
            r4 = 0
            r1.s(r4, r3, r0)     // Catch:{ all -> 0x003a }
            java.lang.Object r0 = r7.f609t
            P4.m r0 = (P4.m) r0
            B2.w1 r1 = new B2.w1
            R4.i r3 = r0.f4887g
            r3.getClass()
            R4.g r3 = new R4.g
            r3.<init>(r2)
            r1.<init>(r0, r3)
            goto L_0x0151
        L_0x0174:
            return
        L_0x0175:
            java.lang.Object r1 = r7.f609t
            P4.m r1 = (P4.m) r1
            B2.w1 r3 = new B2.w1
            R4.i r4 = r1.f4887g
            r4.getClass()
            R4.g r4 = new R4.g
            r4.<init>(r2)
            r3.<init>(r1, r4)
            r1.f4899t = r3
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.D0.a():void");
    }

    private final void b() {
        int i6;
        c cVar;
        t tVar = (t) this.f609t;
        tVar.f6193l = Long.valueOf(tVar.f6191i.d());
        for (l lVar : ((t) this.f609t).f6188f.f6164r.values()) {
            i iVar = lVar.f6160c;
            ((AtomicLong) iVar.f6147s).set(0);
            ((AtomicLong) iVar.f6148t).set(0);
            i iVar2 = lVar.f6159b;
            lVar.f6159b = lVar.f6160c;
            lVar.f6160c = iVar2;
        }
        o oVar = (o) this.f610u;
        C0181d dVar = (C0181d) this.f608s;
        c cVar2 = e.f2566s;
        b bVar = new b();
        if (oVar.f6172e != null) {
            bVar.a(new n(oVar, dVar, 1));
        }
        if (oVar.f6173f != null) {
            bVar.a(new n(oVar, dVar, 0));
        }
        bVar.f2558c = true;
        c l5 = e.k(bVar.f2557b, (Object[]) bVar.f2559d).listIterator(0);
        while (l5.hasNext()) {
            n nVar = (n) l5.next();
            t tVar2 = (t) this.f609t;
            m mVar = tVar2.f6188f;
            long longValue = tVar2.f6193l.longValue();
            switch (nVar.f6165a) {
                case 0:
                    cVar = l5;
                    o oVar2 = nVar.f6166b;
                    ArrayList h6 = t.h(mVar, ((Integer) oVar2.f6173f.f18911v).intValue());
                    int size = h6.size();
                    u uVar = oVar2.f6173f;
                    if (size >= ((Integer) uVar.f18910u).intValue() && h6.size() != 0) {
                        Iterator it = h6.iterator();
                        while (it.hasNext()) {
                            l lVar2 = (l) it.next();
                            if (mVar.a() >= ((double) oVar2.f6171d.intValue())) {
                                break;
                            } else if (lVar2.c() >= ((long) ((Integer) uVar.f18911v).intValue())) {
                                if (((double) ((AtomicLong) lVar2.f6160c.f6148t).get()) / ((double) lVar2.c()) > ((double) ((Integer) uVar.f18908s).intValue()) / 100.0d) {
                                    nVar.f6167c.n(1, "FailurePercentage algorithm detected outlier: {0}, failureRate={1}", lVar2, Double.valueOf(((double) ((AtomicLong) lVar2.f6160c.f6148t).get()) / ((double) lVar2.c())));
                                    if (new Random().nextInt(100) < ((Integer) uVar.f18909t).intValue()) {
                                        lVar2.b(longValue);
                                    }
                                }
                            }
                        }
                        break;
                    }
                default:
                    o oVar3 = nVar.f6166b;
                    ArrayList h7 = t.h(mVar, ((Integer) oVar3.f6172e.f13674v).intValue());
                    int size2 = h7.size();
                    C0986cd cdVar = oVar3.f6172e;
                    if (size2 >= ((Integer) cdVar.f13673u).intValue() && h7.size() != 0) {
                        ArrayList arrayList = new ArrayList();
                        Iterator it2 = h7.iterator();
                        while (it2.hasNext()) {
                            l lVar3 = (l) it2.next();
                            arrayList.add(Double.valueOf(((double) ((AtomicLong) lVar3.f6160c.f6147s).get()) / ((double) lVar3.c())));
                        }
                        Iterator it3 = arrayList.iterator();
                        double d6 = 0.0d;
                        double d7 = 0.0d;
                        while (it3.hasNext()) {
                            d7 = ((Double) it3.next()).doubleValue() + d7;
                        }
                        double size3 = d7 / ((double) arrayList.size());
                        Iterator it4 = arrayList.iterator();
                        while (it4.hasNext()) {
                            double doubleValue = ((Double) it4.next()).doubleValue() - size3;
                            d6 = (doubleValue * doubleValue) + d6;
                        }
                        double sqrt = Math.sqrt(d6 / ((double) arrayList.size()));
                        double intValue = size3 - (((double) (((float) ((Integer) cdVar.f13671s).intValue()) / 1000.0f)) * sqrt);
                        Iterator it5 = h7.iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                l lVar4 = (l) it5.next();
                                cVar = l5;
                                if (mVar.a() >= ((double) oVar3.f6171d.intValue())) {
                                    break;
                                } else {
                                    double d8 = sqrt;
                                    if (((double) ((AtomicLong) lVar4.f6160c.f6147s).get()) / ((double) lVar4.c()) < intValue) {
                                        nVar.f6167c.n(1, "SuccessRate algorithm detected outlier: {0}. Parameters: successRate={1}, mean={2}, stdev={3}, requiredSuccessRate={4}", lVar4, Double.valueOf(((double) ((AtomicLong) lVar4.f6160c.f6147s).get()) / ((double) lVar4.c())), Double.valueOf(size3), Double.valueOf(d8), Double.valueOf(intValue));
                                        if (new Random().nextInt(100) < ((Integer) cdVar.f13672t).intValue()) {
                                            lVar4.b(longValue);
                                        }
                                    }
                                    sqrt = d8;
                                    l5 = cVar;
                                }
                            }
                        }
                    }
                    cVar = l5;
                    break;
            }
            l5 = cVar;
        }
        t tVar3 = (t) this.f609t;
        m mVar2 = tVar3.f6188f;
        Long l6 = tVar3.f6193l;
        for (l lVar5 : mVar2.f6164r.values()) {
            if (!lVar5.d()) {
                int i7 = lVar5.f6162e;
                if (i7 == 0) {
                    i6 = 0;
                } else {
                    i6 = i7 - 1;
                }
                lVar5.f6162e = i6;
            }
            if (lVar5.d()) {
                if (l6.longValue() > Math.min(lVar5.f6158a.f6169b.longValue() * ((long) lVar5.f6162e), Math.max(lVar5.f6158a.f6169b.longValue(), lVar5.f6158a.f6170c.longValue())) + lVar5.f6161d.longValue()) {
                    lVar5.e();
                }
            }
        }
    }

    private final void c() {
        C0950bl blVar = (C0950bl) this.f610u;
        blVar.getClass();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(blVar.f13545a);
        String str = (String) this.f608s;
        if (!TextUtils.isEmpty("action") && !TextUtils.isEmpty(str)) {
            concurrentHashMap.put("action", str);
        }
        int i6 = 0;
        while (true) {
            Pair[] pairArr = (Pair[]) this.f609t;
            if (i6 < pairArr.length) {
                Pair pair = pairArr[i6];
                String str2 = (String) pair.first;
                String str3 = (String) pair.second;
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                    concurrentHashMap.put(str2, str3);
                }
                i6++;
            } else {
                blVar.b(concurrentHashMap, false);
                return;
            }
        }
    }

    private final void d() {
        r rVar;
        int i6;
        C2241a aVar = (C2241a) this.f608s;
        Intent intent = aVar.f19334r;
        String stringExtra = intent.getStringExtra("google.message_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("message_id");
        }
        Integer num = null;
        if (TextUtils.isEmpty(stringExtra)) {
            rVar = W5.b.p((Object) null);
        } else {
            Bundle bundle = new Bundle();
            Intent intent2 = aVar.f19334r;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = aVar.f19334r;
            if (intent3.hasExtra("google.product_id")) {
                num = Integer.valueOf(intent3.getIntExtra("google.product_id", 0));
            }
            if (num != null) {
                bundle.putInt("google.product_id", num.intValue());
            }
            bundle.putBoolean("supports_message_handled", true);
            e2.m g6 = e2.m.g((Context) this.f610u);
            synchronized (g6) {
                i6 = g6.f19369a;
                g6.f19369a = i6 + 1;
            }
            rVar = g6.h(new e2.l(i6, 2, bundle, 0));
        }
        rVar.c(h.f19351s, new G2.l((CountDownLatch) this.f609t));
    }

    private final void e() {
        JSONObject jSONObject;
        String str = (String) this.f610u;
        if (TextUtils.isEmpty(str)) {
            Log.d("UserMessagingPlatform", "Error on action: empty action name");
            return;
        }
        String lowerCase = str.toLowerCase();
        String str2 = (String) this.f608s;
        if (TextUtils.isEmpty(str2)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(str2);
            } catch (JSONException unused) {
                Log.d("UserMessagingPlatform", "Action[" + lowerCase + "]: failed to parse args: " + str2);
                return;
            }
        }
        String obj = jSONObject.toString();
        Log.d("UserMessagingPlatform", "Action[" + lowerCase + "]: " + obj);
        int i6 = 0;
        while (true) {
            w[] wVarArr = (w[]) this.f609t;
            if (i6 < wVarArr.length) {
                w wVar = wVarArr[i6];
                FutureTask futureTask = new FutureTask(new C0430d(wVar, lowerCase, jSONObject, 3));
                wVar.a().execute(futureTask);
                try {
                    if (!((Boolean) futureTask.get()).booleanValue()) {
                        i6++;
                    } else {
                        return;
                    }
                } catch (ExecutionException e4) {
                    Log.d("UserMessagingPlatform", d.k("Failed to run Action[", lowerCase, "]: "), e4.getCause());
                } catch (InterruptedException e6) {
                    Log.d("UserMessagingPlatform", "Thread interrupted for Action[" + lowerCase + "]: ", e6);
                }
            } else {
                return;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v0, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v1, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v3, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v24, resolved type: B2.b2} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v4, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v6, resolved type: android.database.Cursor} */
    /* JADX WARNING: type inference failed for: r19v5, types: [B2.b2] */
    /* JADX WARNING: Code restructure failed: missing block: B:159:0x04b9, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x04ba, code lost:
        r20 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x04bd, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x04be, code lost:
        r20 = r11;
        r1 = r12;
        r21 = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:166:0x04cf, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:167:0x04d0, code lost:
        r1 = r5;
        r21 = 4;
        r20 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:272:?, code lost:
        return;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x04b9 A[ExcHandler: all (th java.lang.Throwable), Splitter:B:142:0x0460] */
    /* JADX WARNING: Removed duplicated region for block: B:175:0x04f7  */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x04fd  */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x050e  */
    /* JADX WARNING: Removed duplicated region for block: B:205:0x0620  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r32 = this;
            r1 = r32
            int r0 = r1.f607r
            switch(r0) {
                case 0: goto L_0x079c;
                case 1: goto L_0x065e;
                case 2: goto L_0x0647;
                case 3: goto L_0x0624;
                case 4: goto L_0x03f9;
                case 5: goto L_0x0337;
                case 6: goto L_0x0294;
                case 7: goto L_0x0258;
                case 8: goto L_0x023b;
                case 9: goto L_0x01c4;
                case 10: goto L_0x01a7;
                case 11: goto L_0x019b;
                case 12: goto L_0x0185;
                case 13: goto L_0x0173;
                case 14: goto L_0x0161;
                case 15: goto L_0x012d;
                case 16: goto L_0x00f9;
                case 17: goto L_0x00f5;
                case 18: goto L_0x00f1;
                case 19: goto L_0x00b3;
                case 20: goto L_0x0052;
                case 21: goto L_0x004e;
                case 22: goto L_0x0036;
                case 23: goto L_0x0032;
                case 24: goto L_0x002e;
                default: goto L_0x0007;
            }
        L_0x0007:
            java.lang.Object r0 = r1.f608s
            H2.f r0 = (H2.f) r0
            P4.f r2 = new P4.f
            r3 = 18
            r2.<init>((int) r3, (java.lang.Object) r0)
            java.lang.Object r0 = r1.f610u
            w2.b r0 = (w2.C2770b) r0
            java.lang.Object r3 = r0.f22182s
            android.os.Handler r3 = (android.os.Handler) r3
            r3.post(r2)
            java.lang.Object r2 = r1.f609t
            A.h r2 = (A.h) r2
            int r2 = r2.f91b
            r3 = 2
            if (r2 == r3) goto L_0x002d
            java.lang.Object r0 = r0.f22185v
            w2.k r0 = (w2.C2779k) r0
            r0.b()
        L_0x002d:
            return
        L_0x002e:
            r1.e()
            return
        L_0x0032:
            r1.d()
            return
        L_0x0036:
            com.google.android.gms.internal.ads.Vb r0 = new com.google.android.gms.internal.ads.Vb
            java.lang.Object r2 = r1.f608s
            F1.i r2 = (F1.i) r2
            java.lang.Object r3 = r1.f610u
            android.content.Context r3 = (android.content.Context) r3
            M1.B0 r2 = r2.f1929a
            r4 = 0
            r0.<init>(r4, r3, r2)
            java.lang.Object r2 = r1.f609t
            Y1.a r2 = (Y1.a) r2
            r0.j(r2)
            return
        L_0x004e:
            r1.c()
            return
        L_0x0052:
            java.lang.Object r0 = r1.f608s
            boolean r2 = r0 instanceof android.webkit.WebView
            java.lang.Object r3 = r1.f610u
            W1.D r3 = (W1.D) r3
            r4 = 0
            if (r2 != 0) goto L_0x005e
            goto L_0x0074
        L_0x005e:
            android.content.Context r2 = r3.f6233c
            L1.m r2 = L1.m.f2706B
            B2.C r2 = r2.f2712e
            r2.getClass()
            android.webkit.CookieManager r2 = B2.C.o()
            if (r2 != 0) goto L_0x006e
            goto L_0x0074
        L_0x006e:
            android.webkit.WebView r0 = (android.webkit.WebView) r0
            boolean r4 = r2.acceptThirdPartyCookies(r0)
        L_0x0074:
            java.util.HashMap r0 = r3.f6231a
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r4)
            java.lang.Object r0 = r0.get(r2)
            W1.F r0 = (W1.F) r0
            java.lang.Object r4 = r1.f609t
            android.util.Pair r4 = (android.util.Pair) r4
            if (r0 == 0) goto L_0x009d
            L1.m r5 = L1.m.f2706B
            m2.a r5 = r5.j
            r5.getClass()
            long r5 = java.lang.System.currentTimeMillis()
            long r7 = r0.f6244c
            int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r5 > 0) goto L_0x0098
            goto L_0x009d
        L_0x0098:
            r2 = 1
            r3.d(r0, r4, r2)
            goto L_0x00b2
        L_0x009d:
            java.util.HashMap r0 = r3.f6232b
            java.lang.Object r3 = r0.get(r2)
            java.util.List r3 = (java.util.List) r3
            if (r3 != 0) goto L_0x00af
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r0.put(r2, r3)
        L_0x00af:
            r3.add(r4)
        L_0x00b2:
            return
        L_0x00b3:
            L1.m r0 = L1.m.f2706B
            B2.C r0 = r0.f2712e
            java.lang.Object r2 = r1.f610u
            W1.a r2 = (W1.C0427a) r2
            r0.getClass()
            android.webkit.CookieManager r0 = B2.C.o()
            if (r0 == 0) goto L_0x00cb
            android.webkit.WebView r3 = r2.f6270b
            boolean r0 = r0.acceptThirdPartyCookies(r3)
            goto L_0x00cc
        L_0x00cb:
            r0 = 0
        L_0x00cc:
            java.lang.Object r3 = r1.f608s
            android.os.Bundle r3 = (android.os.Bundle) r3
            java.lang.String r4 = "accept_3p_cookie"
            r3.putBoolean(r4, r0)
            F1.h r0 = new F1.h
            r0.<init>()
            java.lang.Class<com.google.ads.mediation.admob.AdMobAdapter> r4 = com.google.ads.mediation.admob.AdMobAdapter.class
            F1.a r0 = r0.a(r3, r4)
            F1.h r0 = (F1.h) r0
            F1.i r3 = new F1.i
            r3.<init>(r0)
            java.lang.Object r0 = r1.f609t
            W1.w r0 = (W1.w) r0
            android.content.Context r2 = r2.f6269a
            W1.l.o(r2, r3, r0)
            return
        L_0x00f1:
            r1.b()
            return
        L_0x00f5:
            r1.a()
            return
        L_0x00f9:
            java.lang.Object r0 = r1.f609t
            O4.I0 r0 = (O4.I0) r0
            O4.Q0 r2 = r0.f3739e
            O4.I0 r3 = r2.f3839A
            if (r0 == r3) goto L_0x0104
            goto L_0x012c
        L_0x0104:
            java.lang.Object r3 = r1.f610u
            M4.K r3 = (M4.K) r3
            r2.f3840B = r3
            O4.K r2 = r2.f3845H
            r2.i(r3)
            M4.k r2 = M4.C0188k.f3168v
            java.lang.Object r4 = r1.f608s
            M4.k r4 = (M4.C0188k) r4
            if (r4 == r2) goto L_0x012c
            O4.Q0 r2 = r0.f3739e
            O4.m r2 = r2.f3854R
            java.lang.String r5 = "Entering {0} state with picker: {1}"
            java.lang.Object[] r3 = new java.lang.Object[]{r4, r3}
            r6 = 2
            r2.n(r6, r5, r3)
            O4.Q0 r0 = r0.f3739e
            f2.j r0 = r0.f3884u
            r0.c(r4)
        L_0x012c:
            return
        L_0x012d:
            java.lang.Object r0 = r1.f609t
            O4.Q0 r0 = (O4.Q0) r0
            f2.j r2 = r0.f3884u
            java.lang.Object r3 = r1.f610u
            W3.p r3 = (W3.p) r3
            java.util.concurrent.Executor r0 = r0.f3874k
            java.lang.Object r4 = r1.f608s
            M4.k r4 = (M4.C0188k) r4
            r2.getClass()
            java.lang.String r5 = "executor"
            w4.C2801C.i(r5, r0)
            java.lang.String r5 = "source"
            w4.C2801C.i(r5, r4)
            O4.B r5 = new O4.B
            r5.<init>(r3, r0)
            java.lang.Object r6 = r2.f19423s
            M4.k r6 = (M4.C0188k) r6
            if (r6 == r4) goto L_0x0159
            r0.execute(r3)
            goto L_0x0160
        L_0x0159:
            java.lang.Object r0 = r2.f19422r
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r5)
        L_0x0160:
            return
        L_0x0161:
            java.lang.Object r0 = r1.f609t
            O4.H r0 = (O4.H) r0
            M4.w r0 = r0.f3723a
            java.lang.Object r2 = r1.f610u
            M4.k0 r2 = (M4.k0) r2
            java.lang.Object r3 = r1.f608s
            M4.Z r3 = (M4.Z) r3
            r0.g(r2, r3)
            return
        L_0x0173:
            java.lang.Object r0 = r1.f609t
            O4.M0 r0 = (O4.M0) r0
            M4.e r0 = r0.f3784f
            java.lang.Object r2 = r1.f610u
            M4.w r2 = (M4.C0199w) r2
            java.lang.Object r3 = r1.f608s
            M4.Z r3 = (M4.Z) r3
            r0.e(r2, r3)
            return
        L_0x0185:
            java.lang.Object r0 = r1.f610u
            M4.b0 r0 = (M4.b0) r0
            java.lang.Object r0 = r0.f3110v
            com.google.android.gms.internal.ads.Ke r0 = (com.google.android.gms.internal.ads.C0767Ke) r0
            if (r0 == 0) goto L_0x019a
            java.lang.Object r2 = r1.f608s
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r1.f609t
            java.util.HashMap r3 = (java.util.HashMap) r3
            r0.a(r2, r3)
        L_0x019a:
            return
        L_0x019b:
            java.lang.Object r0 = r1.f609t
            M4.p0 r0 = (M4.p0) r0
            java.lang.Object r2 = r1.f610u
            M4.o0 r2 = (M4.o0) r2
            r0.execute(r2)
            return
        L_0x01a7:
            java.lang.Object r0 = r1.f610u     // Catch:{ Exception -> 0x01b0 }
            K.d r0 = (K.d) r0     // Catch:{ Exception -> 0x01b0 }
            java.lang.Object r0 = r0.call()     // Catch:{ Exception -> 0x01b0 }
            goto L_0x01b1
        L_0x01b0:
            r0 = 0
        L_0x01b1:
            B2.p r2 = new B2.p
            java.lang.Object r3 = r1.f608s
            K.e r3 = (K.e) r3
            r4 = 27
            r2.<init>((int) r4, (java.lang.Object) r3, (java.lang.Object) r0)
            java.lang.Object r0 = r1.f609t
            android.os.Handler r0 = (android.os.Handler) r0
            r0.post(r2)
            return
        L_0x01c4:
            java.lang.Object r0 = r1.f609t
            B3.c r0 = (B3.c) r0
            java.lang.Object r2 = r1.f610u
            u3.a r2 = (u3.C2686a) r2
            java.lang.Object r3 = r1.f608s
            G2.j r3 = (G2.j) r3
            r0.b(r2, r3)
            u3.i r3 = r0.f1438i
            java.lang.Object r3 = r3.f21745t
            java.util.concurrent.atomic.AtomicInteger r3 = (java.util.concurrent.atomic.AtomicInteger) r3
            r4 = 0
            r3.set(r4)
            double r3 = r0.f1430a
            r5 = 4678479150791524352(0x40ed4c0000000000, double:60000.0)
            double r5 = r5 / r3
            int r3 = r0.a()
            double r3 = (double) r3
            double r7 = r0.f1431b
            double r3 = java.lang.Math.pow(r7, r3)
            double r3 = r3 * r5
            r5 = 4704985352480227328(0x414b774000000000, double:3600000.0)
            double r3 = java.lang.Math.min(r5, r3)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r5 = "Delay for: "
            r0.<init>(r5)
            java.util.Locale r5 = java.util.Locale.US
            r6 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r6 = r3 / r6
            java.lang.Double r6 = java.lang.Double.valueOf(r6)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.String r7 = "%.2f"
            java.lang.String r5 = java.lang.String.format(r5, r7, r6)
            r0.append(r5)
            java.lang.String r5 = " s for report: "
            r0.append(r5)
            java.lang.String r2 = r2.f21721b
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "FirebaseCrashlytics"
            r5 = 3
            boolean r5 = android.util.Log.isLoggable(r2, r5)
            if (r5 == 0) goto L_0x0236
            r5 = 0
            android.util.Log.d(r2, r0, r5)
        L_0x0236:
            long r2 = (long) r3
            java.lang.Thread.sleep(r2)     // Catch:{ InterruptedException -> 0x023a }
        L_0x023a:
            return
        L_0x023b:
            java.lang.Object r0 = r1.f610u
            i4.c r0 = (i4.c) r0
            java.lang.Object r2 = r1.f608s
            B2.Z r2 = (B2.Z) r2
            java.lang.String r3 = "AppMeasurementJobService processed last upload request."
            B2.X r2 = r2.f906F
            r2.f(r3)
            java.lang.Object r0 = r0.f19947s
            android.app.Service r0 = (android.app.Service) r0
            B2.F1 r0 = (B2.F1) r0
            java.lang.Object r2 = r1.f609t
            android.app.job.JobParameters r2 = (android.app.job.JobParameters) r2
            r0.c(r2)
            return
        L_0x0258:
            java.lang.Object r0 = r1.f608s
            B2.h2 r0 = (B2.h2) r0
            java.lang.Object r2 = r1.f609t
            B2.d r2 = (B2.C0022d) r2
            java.lang.Object r3 = r1.f610u
            B2.C1 r3 = (B2.C1) r3
            B2.K r4 = r3.f589v
            java.lang.Object r5 = r3.f768s
            B2.z0 r5 = (B2.C0088z0) r5
            if (r4 != 0) goto L_0x0279
            B2.Z r0 = r5.f1414w
            B2.C0088z0.l(r0)
            java.lang.String r2 = "[sgtm] Discarding data. Failed to update batch upload status."
            B2.X r0 = r0.f910x
            r0.f(r2)
            goto L_0x0293
        L_0x0279:
            r4.g3(r0, r2)     // Catch:{ RemoteException -> 0x0280 }
            r3.E()     // Catch:{ RemoteException -> 0x0280 }
            goto L_0x0293
        L_0x0280:
            r0 = move-exception
            B2.Z r3 = r5.f1414w
            B2.C0088z0.l(r3)
            long r4 = r2.f1013r
            java.lang.Long r2 = java.lang.Long.valueOf(r4)
            B2.X r3 = r3.f910x
            java.lang.String r4 = "[sgtm] Failed to update batch upload status, rowId, exception"
            r3.h(r2, r0, r4)
        L_0x0293:
            return
        L_0x0294:
            java.lang.String r2 = "Failed to get app instance id"
            java.lang.Object r0 = r1.f610u
            r3 = r0
            com.google.android.gms.internal.measurement.L r3 = (com.google.android.gms.internal.measurement.L) r3
            java.lang.Object r0 = r1.f609t
            r4 = r0
            B2.C1 r4 = (B2.C1) r4
            r5 = 0
            java.lang.Object r0 = r4.f768s     // Catch:{ RemoteException -> 0x02dd }
            B2.z0 r0 = (B2.C0088z0) r0     // Catch:{ RemoteException -> 0x02dd }
            B2.l0 r6 = r0.f1413v     // Catch:{ RemoteException -> 0x02dd }
            B2.C0088z0.j(r6)     // Catch:{ RemoteException -> 0x02dd }
            B2.P0 r6 = r6.y()     // Catch:{ RemoteException -> 0x02dd }
            B2.O0 r7 = B2.O0.ANALYTICS_STORAGE     // Catch:{ RemoteException -> 0x02dd }
            boolean r6 = r6.i(r7)     // Catch:{ RemoteException -> 0x02dd }
            java.lang.Object r7 = r4.f768s
            B2.z0 r7 = (B2.C0088z0) r7
            B2.l0 r8 = r0.f1413v
            B2.Z r9 = r0.f1414w
            if (r6 != 0) goto L_0x02df
            B2.C0088z0.l(r9)     // Catch:{ RemoteException -> 0x02dd }
            B2.X r6 = r9.f904C     // Catch:{ RemoteException -> 0x02dd }
            java.lang.String r9 = "Analytics storage consent denied; will not get app instance id"
            r6.f(r9)     // Catch:{ RemoteException -> 0x02dd }
            B2.g1 r6 = r7.f1394D     // Catch:{ RemoteException -> 0x02dd }
            B2.C0088z0.k(r6)     // Catch:{ RemoteException -> 0x02dd }
            java.util.concurrent.atomic.AtomicReference r6 = r6.f1110y     // Catch:{ RemoteException -> 0x02dd }
            r6.set(r5)     // Catch:{ RemoteException -> 0x02dd }
            B2.C0088z0.j(r8)     // Catch:{ RemoteException -> 0x02dd }
            B2.k0 r6 = r8.f1225y     // Catch:{ RemoteException -> 0x02dd }
            r6.l(r5)     // Catch:{ RemoteException -> 0x02dd }
            goto L_0x02eb
        L_0x02db:
            r0 = move-exception
            goto L_0x032a
        L_0x02dd:
            r0 = move-exception
            goto L_0x0314
        L_0x02df:
            B2.K r6 = r4.f589v     // Catch:{ RemoteException -> 0x02dd }
            if (r6 != 0) goto L_0x02f4
            B2.C0088z0.l(r9)     // Catch:{ RemoteException -> 0x02dd }
            B2.X r6 = r9.f910x     // Catch:{ RemoteException -> 0x02dd }
            r6.f(r2)     // Catch:{ RemoteException -> 0x02dd }
        L_0x02eb:
            B2.f2 r0 = r0.f1417z
        L_0x02ed:
            B2.C0088z0.j(r0)
            r0.Y(r5, r3)
            goto L_0x0329
        L_0x02f4:
            java.lang.Object r0 = r1.f608s     // Catch:{ RemoteException -> 0x02dd }
            B2.h2 r0 = (B2.h2) r0     // Catch:{ RemoteException -> 0x02dd }
            java.lang.String r5 = r6.z3(r0)     // Catch:{ RemoteException -> 0x02dd }
            if (r5 == 0) goto L_0x0310
            B2.g1 r0 = r7.f1394D     // Catch:{ RemoteException -> 0x02dd }
            B2.C0088z0.k(r0)     // Catch:{ RemoteException -> 0x02dd }
            java.util.concurrent.atomic.AtomicReference r0 = r0.f1110y     // Catch:{ RemoteException -> 0x02dd }
            r0.set(r5)     // Catch:{ RemoteException -> 0x02dd }
            B2.C0088z0.j(r8)     // Catch:{ RemoteException -> 0x02dd }
            B2.k0 r0 = r8.f1225y     // Catch:{ RemoteException -> 0x02dd }
            r0.l(r5)     // Catch:{ RemoteException -> 0x02dd }
        L_0x0310:
            r4.E()     // Catch:{ RemoteException -> 0x02dd }
            goto L_0x0322
        L_0x0314:
            java.lang.Object r6 = r4.f768s     // Catch:{ all -> 0x02db }
            B2.z0 r6 = (B2.C0088z0) r6     // Catch:{ all -> 0x02db }
            B2.Z r6 = r6.f1414w     // Catch:{ all -> 0x02db }
            B2.C0088z0.l(r6)     // Catch:{ all -> 0x02db }
            B2.X r6 = r6.f910x     // Catch:{ all -> 0x02db }
            r6.g(r2, r0)     // Catch:{ all -> 0x02db }
        L_0x0322:
            java.lang.Object r0 = r4.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            B2.f2 r0 = r0.f1417z
            goto L_0x02ed
        L_0x0329:
            return
        L_0x032a:
            java.lang.Object r2 = r4.f768s
            B2.z0 r2 = (B2.C0088z0) r2
            B2.f2 r2 = r2.f1417z
            B2.C0088z0.j(r2)
            r2.Y(r5, r3)
            throw r0
        L_0x0337:
            java.lang.Object r0 = r1.f610u
            r2 = r0
            java.util.concurrent.atomic.AtomicReference r2 = (java.util.concurrent.atomic.AtomicReference) r2
            monitor-enter(r2)
            java.lang.Object r0 = r1.f609t     // Catch:{ RemoteException -> 0x0388 }
            B2.C1 r0 = (B2.C1) r0     // Catch:{ RemoteException -> 0x0388 }
            java.lang.Object r3 = r0.f768s     // Catch:{ RemoteException -> 0x0388 }
            B2.z0 r3 = (B2.C0088z0) r3     // Catch:{ RemoteException -> 0x0388 }
            B2.l0 r4 = r3.f1413v     // Catch:{ RemoteException -> 0x0388 }
            B2.C0088z0.j(r4)     // Catch:{ RemoteException -> 0x0388 }
            B2.P0 r4 = r4.y()     // Catch:{ RemoteException -> 0x0388 }
            B2.O0 r5 = B2.O0.ANALYTICS_STORAGE     // Catch:{ RemoteException -> 0x0388 }
            boolean r4 = r4.i(r5)     // Catch:{ RemoteException -> 0x0388 }
            if (r4 != 0) goto L_0x038a
            B2.Z r4 = r3.f1414w     // Catch:{ RemoteException -> 0x0388 }
            B2.C0088z0.l(r4)     // Catch:{ RemoteException -> 0x0388 }
            B2.X r4 = r4.f904C     // Catch:{ RemoteException -> 0x0388 }
            java.lang.String r5 = "Analytics storage consent denied; will not get app instance id"
            r4.f(r5)     // Catch:{ RemoteException -> 0x0388 }
            java.lang.Object r0 = r0.f768s     // Catch:{ RemoteException -> 0x0388 }
            B2.z0 r0 = (B2.C0088z0) r0     // Catch:{ RemoteException -> 0x0388 }
            B2.g1 r0 = r0.f1394D     // Catch:{ RemoteException -> 0x0388 }
            B2.C0088z0.k(r0)     // Catch:{ RemoteException -> 0x0388 }
            java.util.concurrent.atomic.AtomicReference r0 = r0.f1110y     // Catch:{ RemoteException -> 0x0388 }
            r4 = 0
            r0.set(r4)     // Catch:{ RemoteException -> 0x0388 }
            B2.l0 r0 = r3.f1413v     // Catch:{ RemoteException -> 0x0388 }
            B2.C0088z0.j(r0)     // Catch:{ RemoteException -> 0x0388 }
            B2.k0 r0 = r0.f1225y     // Catch:{ RemoteException -> 0x0388 }
            r0.l(r4)     // Catch:{ RemoteException -> 0x0388 }
            r2.set(r4)     // Catch:{ RemoteException -> 0x0388 }
            r2.notify()     // Catch:{ all -> 0x0383 }
        L_0x0381:
            monitor-exit(r2)     // Catch:{ all -> 0x0383 }
            goto L_0x03ee
        L_0x0383:
            r0 = move-exception
            goto L_0x03f7
        L_0x0386:
            r0 = move-exception
            goto L_0x03ef
        L_0x0388:
            r0 = move-exception
            goto L_0x03d4
        L_0x038a:
            B2.K r4 = r0.f589v     // Catch:{ RemoteException -> 0x0388 }
            if (r4 != 0) goto L_0x039e
            B2.Z r0 = r3.f1414w     // Catch:{ RemoteException -> 0x0388 }
            B2.C0088z0.l(r0)     // Catch:{ RemoteException -> 0x0388 }
            B2.X r0 = r0.f910x     // Catch:{ RemoteException -> 0x0388 }
            java.lang.String r3 = "Failed to get app instance id"
            r0.f(r3)     // Catch:{ RemoteException -> 0x0388 }
            r2.notify()     // Catch:{ all -> 0x0383 }
            goto L_0x0381
        L_0x039e:
            java.lang.Object r5 = r1.f608s     // Catch:{ RemoteException -> 0x0388 }
            B2.h2 r5 = (B2.h2) r5     // Catch:{ RemoteException -> 0x0388 }
            java.lang.String r4 = r4.z3(r5)     // Catch:{ RemoteException -> 0x0388 }
            r2.set(r4)     // Catch:{ RemoteException -> 0x0388 }
            java.lang.Object r4 = r2.get()     // Catch:{ RemoteException -> 0x0388 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ RemoteException -> 0x0388 }
            if (r4 == 0) goto L_0x03c9
            java.lang.Object r5 = r0.f768s     // Catch:{ RemoteException -> 0x0388 }
            B2.z0 r5 = (B2.C0088z0) r5     // Catch:{ RemoteException -> 0x0388 }
            B2.g1 r5 = r5.f1394D     // Catch:{ RemoteException -> 0x0388 }
            B2.C0088z0.k(r5)     // Catch:{ RemoteException -> 0x0388 }
            java.util.concurrent.atomic.AtomicReference r5 = r5.f1110y     // Catch:{ RemoteException -> 0x0388 }
            r5.set(r4)     // Catch:{ RemoteException -> 0x0388 }
            B2.l0 r3 = r3.f1413v     // Catch:{ RemoteException -> 0x0388 }
            B2.C0088z0.j(r3)     // Catch:{ RemoteException -> 0x0388 }
            B2.k0 r3 = r3.f1225y     // Catch:{ RemoteException -> 0x0388 }
            r3.l(r4)     // Catch:{ RemoteException -> 0x0388 }
        L_0x03c9:
            r0.E()     // Catch:{ RemoteException -> 0x0388 }
            java.lang.Object r0 = r1.f610u     // Catch:{ all -> 0x0383 }
            java.util.concurrent.atomic.AtomicReference r0 = (java.util.concurrent.atomic.AtomicReference) r0     // Catch:{ all -> 0x0383 }
        L_0x03d0:
            r0.notify()     // Catch:{ all -> 0x0383 }
            goto L_0x03ed
        L_0x03d4:
            java.lang.Object r3 = r1.f609t     // Catch:{ all -> 0x0386 }
            B2.C1 r3 = (B2.C1) r3     // Catch:{ all -> 0x0386 }
            java.lang.Object r3 = r3.f768s     // Catch:{ all -> 0x0386 }
            B2.z0 r3 = (B2.C0088z0) r3     // Catch:{ all -> 0x0386 }
            B2.Z r3 = r3.f1414w     // Catch:{ all -> 0x0386 }
            B2.C0088z0.l(r3)     // Catch:{ all -> 0x0386 }
            B2.X r3 = r3.f910x     // Catch:{ all -> 0x0386 }
            java.lang.String r4 = "Failed to get app instance id"
            r3.g(r4, r0)     // Catch:{ all -> 0x0386 }
            java.lang.Object r0 = r1.f610u     // Catch:{ all -> 0x0383 }
            java.util.concurrent.atomic.AtomicReference r0 = (java.util.concurrent.atomic.AtomicReference) r0     // Catch:{ all -> 0x0383 }
            goto L_0x03d0
        L_0x03ed:
            monitor-exit(r2)     // Catch:{ all -> 0x0383 }
        L_0x03ee:
            return
        L_0x03ef:
            java.lang.Object r3 = r1.f610u     // Catch:{ all -> 0x0383 }
            java.util.concurrent.atomic.AtomicReference r3 = (java.util.concurrent.atomic.AtomicReference) r3     // Catch:{ all -> 0x0383 }
            r3.notify()     // Catch:{ all -> 0x0383 }
            throw r0     // Catch:{ all -> 0x0383 }
        L_0x03f7:
            monitor-exit(r2)     // Catch:{ all -> 0x0383 }
            throw r0
        L_0x03f9:
            java.lang.Object r0 = r1.f609t
            B2.I0 r0 = (B2.I0) r0
            B2.Z1 r2 = r0.f761r
            r2.A()
            java.lang.Object r0 = r1.f608s
            B2.h2 r0 = (B2.h2) r0
            java.lang.String r3 = r0.f1142r
            i2.y.h(r3)
            B2.v0 r0 = r2.c()
            r0.r()
            r2.k0()
            B2.o r4 = r2.f948t
            B2.Z1.S(r4)
            java.lang.Object r0 = r1.f610u
            r5 = r0
            B2.d r5 = (B2.C0022d) r5
            long r6 = r5.f1013r
            r4.r()
            r4.s()
            r8 = 4
            r9 = 3
            r10 = 1
            r19 = 0
            android.database.sqlite.SQLiteDatabase r20 = r4.i0()     // Catch:{ SQLiteException -> 0x04db, all -> 0x04d8 }
            java.lang.String r21 = "upload_queue"
            java.lang.String r22 = "rowId"
            java.lang.String r23 = "app_id"
            java.lang.String r24 = "measurement_batch"
            java.lang.String r25 = "upload_uri"
            java.lang.String r26 = "upload_headers"
            java.lang.String r27 = "upload_type"
            java.lang.String r28 = "retry_count"
            java.lang.String r29 = "creation_timestamp"
            java.lang.String r30 = "associated_row_id"
            java.lang.String r31 = "last_upload_timestamp"
            java.lang.String[] r22 = new java.lang.String[]{r22, r23, r24, r25, r26, r27, r28, r29, r30, r31}     // Catch:{ SQLiteException -> 0x04db, all -> 0x04d8 }
            java.lang.String r23 = "rowId=?"
            java.lang.String r0 = java.lang.String.valueOf(r6)     // Catch:{ SQLiteException -> 0x04db, all -> 0x04d8 }
            java.lang.String[] r24 = new java.lang.String[]{r0}     // Catch:{ SQLiteException -> 0x04db, all -> 0x04d8 }
            java.lang.String r28 = "1"
            r26 = 0
            r27 = 0
            r25 = 0
            android.database.Cursor r11 = r20.query(r21, r22, r23, r24, r25, r26, r27, r28)     // Catch:{ SQLiteException -> 0x04db, all -> 0x04d8 }
            boolean r0 = r11.moveToFirst()     // Catch:{ SQLiteException -> 0x04cf, all -> 0x04b9 }
            if (r0 != 0) goto L_0x046b
            r1 = r5
            r21 = r8
            goto L_0x04f5
        L_0x046b:
            r12 = r5
            java.lang.String r5 = r11.getString(r10)     // Catch:{ SQLiteException -> 0x04c4, all -> 0x04b9 }
            i2.y.h(r5)     // Catch:{ SQLiteException -> 0x04c4, all -> 0x04b9 }
            r0 = 2
            byte[] r0 = r11.getBlob(r0)     // Catch:{ SQLiteException -> 0x04c4, all -> 0x04b9 }
            r13 = r9
            java.lang.String r9 = r11.getString(r13)     // Catch:{ SQLiteException -> 0x04c4, all -> 0x04b9 }
            r14 = r10
            java.lang.String r10 = r11.getString(r8)     // Catch:{ SQLiteException -> 0x04c4, all -> 0x04b9 }
            r15 = 5
            int r15 = r11.getInt(r15)     // Catch:{ SQLiteException -> 0x04c4, all -> 0x04b9 }
            r8 = 6
            int r8 = r11.getInt(r8)     // Catch:{ SQLiteException -> 0x04bd, all -> 0x04b9 }
            r13 = 7
            long r20 = r11.getLong(r13)     // Catch:{ SQLiteException -> 0x04bd, all -> 0x04b9 }
            r13 = 8
            long r22 = r11.getLong(r13)     // Catch:{ SQLiteException -> 0x04bd, all -> 0x04b9 }
            r13 = 9
            long r24 = r11.getLong(r13)     // Catch:{ SQLiteException -> 0x04bd, all -> 0x04b9 }
            r1 = r12
            r13 = r20
            r17 = r24
            r21 = 4
            r12 = r8
            r20 = r11
            r11 = r15
            r15 = r22
            r8 = r0
            B2.b2 r19 = r4.U(r5, r6, r8, r9, r10, r11, r12, r13, r15, r17)     // Catch:{ SQLiteException -> 0x04b7, all -> 0x04b5 }
            r20.close()
        L_0x04b2:
            r0 = r19
            goto L_0x04fb
        L_0x04b5:
            r0 = move-exception
            goto L_0x04cb
        L_0x04b7:
            r0 = move-exception
            goto L_0x04d5
        L_0x04b9:
            r0 = move-exception
            r20 = r11
            goto L_0x04cb
        L_0x04bd:
            r0 = move-exception
            r20 = r11
            r1 = r12
            r21 = 4
            goto L_0x04d5
        L_0x04c4:
            r0 = move-exception
            r21 = r8
            r20 = r11
            r1 = r12
            goto L_0x04d5
        L_0x04cb:
            r19 = r20
            goto L_0x061e
        L_0x04cf:
            r0 = move-exception
            r1 = r5
            r21 = r8
            r20 = r11
        L_0x04d5:
            r11 = r20
            goto L_0x04e1
        L_0x04d8:
            r0 = move-exception
            goto L_0x061e
        L_0x04db:
            r0 = move-exception
            r1 = r5
            r21 = r8
            r11 = r19
        L_0x04e1:
            java.lang.Object r4 = r4.f768s     // Catch:{ all -> 0x061b }
            B2.z0 r4 = (B2.C0088z0) r4     // Catch:{ all -> 0x061b }
            B2.Z r4 = r4.f1414w     // Catch:{ all -> 0x061b }
            B2.C0088z0.l(r4)     // Catch:{ all -> 0x061b }
            B2.X r4 = r4.f910x     // Catch:{ all -> 0x061b }
            java.lang.String r5 = "Error to querying MeasurementBatch from upload_queue. rowId"
            java.lang.Long r8 = java.lang.Long.valueOf(r6)     // Catch:{ all -> 0x061b }
            r4.h(r8, r0, r5)     // Catch:{ all -> 0x061b }
        L_0x04f5:
            if (r11 == 0) goto L_0x04b2
            r11.close()
            goto L_0x04b2
        L_0x04fb:
            if (r0 != 0) goto L_0x050e
            B2.Z r0 = r2.a()
            java.lang.Long r1 = java.lang.Long.valueOf(r6)
            java.lang.String r2 = "[sgtm] Queued batch doesn't exist. appId, rowId"
            B2.X r0 = r0.f902A
            r0.h(r3, r1, r2)
            goto L_0x061a
        L_0x050e:
            java.util.HashMap r4 = r2.f940V
            java.lang.String r0 = r0.f982c
            int r5 = r1.f1014s
            r14 = 1
            if (r5 != r14) goto L_0x05c2
            boolean r5 = r4.containsKey(r0)
            if (r5 == 0) goto L_0x0520
            r4.remove(r0)
        L_0x0520:
            B2.o r0 = r2.f948t
            B2.Z1.S(r0)
            java.lang.Long r4 = java.lang.Long.valueOf(r6)
            r0.y(r4)
            B2.Z r0 = r2.a()
            java.lang.String r5 = "[sgtm] queued batch deleted after successful client upload. appId, rowId"
            B2.X r0 = r0.f906F
            r0.h(r3, r4, r5)
            long r4 = r1.f1015t
            r0 = 0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x061a
            B2.o r0 = r2.f948t
            B2.Z1.S(r0)
            r0.r()
            r0.s()
            java.lang.Long r1 = java.lang.Long.valueOf(r4)
            android.content.ContentValues r6 = new android.content.ContentValues
            r6.<init>()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r14)
            java.lang.String r8 = "upload_type"
            r6.put(r8, r7)
            java.lang.Object r7 = r0.f768s
            B2.z0 r7 = (B2.C0088z0) r7
            m2.a r8 = r7.f1392B
            B2.Z r7 = r7.f1414w
            r8.getClass()
            long r8 = java.lang.System.currentTimeMillis()
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            java.lang.String r9 = "creation_timestamp"
            r6.put(r9, r8)
            android.database.sqlite.SQLiteDatabase r0 = r0.i0()     // Catch:{ SQLiteException -> 0x059e }
            java.lang.String r8 = "upload_queue"
            java.lang.String r9 = "rowid=? AND app_id=? AND upload_type=?"
            java.lang.String r10 = java.lang.String.valueOf(r4)     // Catch:{ SQLiteException -> 0x059e }
            java.lang.String r11 = java.lang.String.valueOf(r21)     // Catch:{ SQLiteException -> 0x059e }
            java.lang.String[] r10 = new java.lang.String[]{r10, r3, r11}     // Catch:{ SQLiteException -> 0x059e }
            int r0 = r0.update(r8, r6, r9, r10)     // Catch:{ SQLiteException -> 0x059e }
            long r8 = (long) r0     // Catch:{ SQLiteException -> 0x059e }
            r10 = 1
            int r0 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r0 == 0) goto L_0x05a0
            B2.C0088z0.l(r7)     // Catch:{ SQLiteException -> 0x059e }
            B2.X r0 = r7.f902A     // Catch:{ SQLiteException -> 0x059e }
            java.lang.String r6 = "Google Signal pending batch not updated. appId, rowId"
            r0.h(r3, r1, r6)     // Catch:{ SQLiteException -> 0x059e }
            goto L_0x05a0
        L_0x059e:
            r0 = move-exception
            goto L_0x05b3
        L_0x05a0:
            B2.Z r0 = r2.a()
            java.lang.Long r1 = java.lang.Long.valueOf(r4)
            java.lang.String r4 = "[sgtm] queued Google Signal batch updated. appId, signalRowId"
            B2.X r0 = r0.f906F
            r0.h(r3, r1, r4)
            r2.t(r3)
            goto L_0x061a
        L_0x05b3:
            B2.C0088z0.l(r7)
            java.lang.Long r1 = java.lang.Long.valueOf(r4)
            java.lang.String r2 = "Failed to update google Signal pending batch. appid, rowId"
            B2.X r4 = r7.f910x
            r4.i(r2, r3, r1, r0)
            throw r0
        L_0x05c2:
            r13 = 3
            if (r5 != r13) goto L_0x0601
            java.lang.Object r5 = r4.get(r0)
            B2.Y1 r5 = (B2.Y1) r5
            if (r5 != 0) goto L_0x05d6
            B2.Y1 r5 = new B2.Y1
            r5.<init>(r2)
            r4.put(r0, r5)
            goto L_0x05e1
        L_0x05d6:
            int r4 = r5.f900b
            int r4 = r4 + r14
            r5.f900b = r4
            long r6 = r5.a()
            r5.f901c = r6
        L_0x05e1:
            m2.a r4 = r2.e()
            r4.getClass()
            long r6 = java.lang.System.currentTimeMillis()
            long r4 = r5.f901c
            long r4 = r4 - r6
            B2.Z r6 = r2.a()
            r7 = 1000(0x3e8, double:4.94E-321)
            long r4 = r4 / r7
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            java.lang.String r5 = "[sgtm] Putting sGTM server in backoff mode. appId, destination, nextRetryInSeconds"
            B2.X r6 = r6.f906F
            r6.i(r5, r3, r0, r4)
        L_0x0601:
            B2.o r0 = r2.f948t
            B2.Z1.S(r0)
            long r4 = r1.f1013r
            java.lang.Long r1 = java.lang.Long.valueOf(r4)
            r0.D(r1)
            B2.Z r0 = r2.a()
            java.lang.String r2 = "[sgtm] increased batch retry count after failed client upload. appId, rowId"
            B2.X r0 = r0.f906F
            r0.h(r3, r1, r2)
        L_0x061a:
            return
        L_0x061b:
            r0 = move-exception
            r19 = r11
        L_0x061e:
            if (r19 == 0) goto L_0x0623
            r19.close()
        L_0x0623:
            throw r0
        L_0x0624:
            java.lang.Object r0 = r1.f609t
            B2.I0 r0 = (B2.I0) r0
            B2.Z1 r2 = r0.f761r
            r2.A()
            java.lang.Object r2 = r1.f610u
            B2.c2 r2 = (B2.c2) r2
            java.lang.Object r3 = r2.b()
            java.lang.Object r4 = r1.f608s
            B2.h2 r4 = (B2.h2) r4
            B2.Z1 r0 = r0.f761r
            if (r3 != 0) goto L_0x0643
            java.lang.String r2 = r2.f1007s
            r0.V(r2, r4)
            goto L_0x0646
        L_0x0643:
            r0.U(r2, r4)
        L_0x0646:
            return
        L_0x0647:
            java.lang.Object r0 = r1.f609t
            B2.I0 r0 = (B2.I0) r0
            B2.Z1 r2 = r0.f761r
            r2.A()
            java.lang.Object r2 = r1.f610u
            B2.x r2 = (B2.C0081x) r2
            java.lang.Object r3 = r1.f608s
            java.lang.String r3 = (java.lang.String) r3
            B2.Z1 r0 = r0.f761r
            r0.h(r2, r3)
            return
        L_0x065e:
            java.lang.Object r0 = r1.f609t
            B2.I0 r0 = (B2.I0) r0
            r0.getClass()
            java.lang.Object r2 = r1.f610u
            B2.x r2 = (B2.C0081x) r2
            java.lang.String r3 = r2.f1377r
            java.lang.String r4 = "_cmp"
            boolean r3 = r4.equals(r3)
            B2.Z1 r0 = r0.f761r
            if (r3 == 0) goto L_0x06b3
            B2.w r6 = r2.f1378s
            if (r6 == 0) goto L_0x06b3
            android.os.Bundle r3 = r6.f1368r
            int r4 = r3.size()
            if (r4 != 0) goto L_0x0682
            goto L_0x06b3
        L_0x0682:
            java.lang.String r4 = "_cis"
            java.lang.String r3 = r3.getString(r4)
            java.lang.String r4 = "referrer broadcast"
            boolean r4 = r4.equals(r3)
            if (r4 != 0) goto L_0x0698
            java.lang.String r4 = "referrer API"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L_0x06b3
        L_0x0698:
            B2.Z r3 = r0.a()
            java.lang.String r4 = r2.toString()
            java.lang.String r5 = "Event has been filtered "
            B2.X r3 = r3.f905D
            r3.g(r5, r4)
            B2.x r4 = new B2.x
            java.lang.String r7 = r2.f1379t
            long r8 = r2.f1380u
            java.lang.String r5 = "_cmpx"
            r4.<init>(r5, r6, r7, r8)
            r2 = r4
        L_0x06b3:
            java.lang.String r3 = r2.f1377r
            B2.r0 r4 = r0.f946r
            B2.d0 r5 = r0.f952x
            B2.Z1.S(r4)
            java.lang.Object r6 = r1.f608s
            B2.h2 r6 = (B2.h2) r6
            java.lang.String r7 = r6.f1142r
            boolean r8 = android.text.TextUtils.isEmpty(r7)
            if (r8 == 0) goto L_0x06ca
            r4 = 0
            goto L_0x06d2
        L_0x06ca:
            B2.o0 r4 = r4.f1296B
            java.lang.Object r4 = r4.b(r7)
            com.google.android.gms.internal.measurement.D r4 = (com.google.android.gms.internal.measurement.D) r4
        L_0x06d2:
            if (r4 == 0) goto L_0x0788
            Y0.V r7 = r4.f18110c     // Catch:{ P -> 0x0769 }
            B2.Z1.S(r5)     // Catch:{ P -> 0x0769 }
            B2.w r8 = r2.f1378s     // Catch:{ P -> 0x0769 }
            android.os.Bundle r8 = r8.g()     // Catch:{ P -> 0x0769 }
            r9 = 1
            java.util.HashMap r8 = B2.C0023d0.h0(r8, r9)     // Catch:{ P -> 0x0769 }
            java.lang.String[] r9 = B2.Q0.f827c     // Catch:{ P -> 0x0769 }
            java.lang.String[] r10 = B2.Q0.f825a     // Catch:{ P -> 0x0769 }
            java.lang.String r9 = B2.Q0.g(r3, r9, r10)     // Catch:{ P -> 0x0769 }
            if (r9 == 0) goto L_0x06ef
            goto L_0x06f0
        L_0x06ef:
            r9 = r3
        L_0x06f0:
            com.google.android.gms.internal.measurement.b r10 = new com.google.android.gms.internal.measurement.b     // Catch:{ P -> 0x0769 }
            long r11 = r2.f1380u     // Catch:{ P -> 0x0769 }
            r10.<init>(r9, r11, r8)     // Catch:{ P -> 0x0769 }
            boolean r4 = r4.a(r10)     // Catch:{ P -> 0x0769 }
            if (r4 != 0) goto L_0x06ff
            goto L_0x0776
        L_0x06ff:
            java.lang.Object r4 = r7.f6798t
            com.google.android.gms.internal.measurement.b r4 = (com.google.android.gms.internal.measurement.C2023b) r4
            java.lang.Object r8 = r7.f6797s
            com.google.android.gms.internal.measurement.b r8 = (com.google.android.gms.internal.measurement.C2023b) r8
            boolean r4 = r4.equals(r8)
            if (r4 != 0) goto L_0x072a
            B2.Z r2 = r0.a()
            java.lang.String r4 = "EES edited event"
            B2.X r2 = r2.f906F
            r2.g(r4, r3)
            B2.Z1.S(r5)
            java.lang.Object r2 = r7.f6798t
            com.google.android.gms.internal.measurement.b r2 = (com.google.android.gms.internal.measurement.C2023b) r2
            B2.x r2 = B2.C0023d0.v(r2)
            r0.A()
            r0.j(r2, r6)
            goto L_0x0730
        L_0x072a:
            r0.A()
            r0.j(r2, r6)
        L_0x0730:
            java.lang.Object r2 = r7.f6799u
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L_0x079b
            java.lang.Object r2 = r7.f6799u
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.util.Iterator r2 = r2.iterator()
        L_0x0742:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x079b
            java.lang.Object r3 = r2.next()
            com.google.android.gms.internal.measurement.b r3 = (com.google.android.gms.internal.measurement.C2023b) r3
            B2.Z r4 = r0.a()
            java.lang.String r7 = r3.f18320a
            java.lang.String r8 = "EES logging created event"
            B2.X r4 = r4.f906F
            r4.g(r8, r7)
            B2.Z1.S(r5)
            B2.x r3 = B2.C0023d0.v(r3)
            r0.A()
            r0.j(r3, r6)
            goto L_0x0742
        L_0x0769:
            B2.Z r4 = r0.a()
            java.lang.String r5 = r6.f1143s
            java.lang.String r7 = "EES error. appId, eventName"
            B2.X r4 = r4.f910x
            r4.h(r5, r3, r7)
        L_0x0776:
            B2.Z r4 = r0.a()
            java.lang.String r5 = "EES was not applied to event"
            B2.X r4 = r4.f906F
            r4.g(r5, r3)
            r0.A()
            r0.j(r2, r6)
            goto L_0x079b
        L_0x0788:
            B2.Z r3 = r0.a()
            B2.X r3 = r3.f906F
            java.lang.String r4 = r6.f1142r
            java.lang.String r5 = "EES not loaded for"
            r3.g(r5, r4)
            r0.A()
            r0.j(r2, r6)
        L_0x079b:
            return
        L_0x079c:
            java.lang.Object r0 = r1.f609t
            B2.I0 r0 = (B2.I0) r0
            B2.Z1 r2 = r0.f761r
            r2.A()
            java.lang.Object r2 = r1.f610u
            B2.f r2 = (B2.C0028f) r2
            B2.c2 r3 = r2.f1032t
            java.lang.Object r3 = r3.b()
            java.lang.Object r4 = r1.f608s
            B2.h2 r4 = (B2.h2) r4
            B2.Z1 r0 = r0.f761r
            if (r3 != 0) goto L_0x07bb
            r0.Y(r2, r4)
            goto L_0x07be
        L_0x07bb:
            r0.X(r2, r4)
        L_0x07be:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.D0.run():void");
    }

    public String toString() {
        switch (this.f607r) {
            case 11:
                return ((Runnable) this.f608s).toString() + "(scheduled in SynchronizationContext)";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ D0(int i6, Object obj, Object obj2, Object obj3, boolean z3) {
        this.f607r = i6;
        this.f609t = obj;
        this.f610u = obj2;
        this.f608s = obj3;
    }

    public /* synthetic */ D0(Object obj, h2 h2Var, Object obj2, int i6) {
        this.f607r = i6;
        this.f609t = obj;
        this.f608s = h2Var;
        this.f610u = obj2;
    }

    public /* synthetic */ D0(Object obj, Object obj2, Object obj3, int i6) {
        this.f607r = i6;
        this.f610u = obj;
        this.f608s = obj2;
        this.f609t = obj3;
    }

    public D0(I0 i02, C0028f fVar, h2 h2Var) {
        this.f607r = 0;
        this.f610u = fVar;
        this.f608s = h2Var;
        Objects.requireNonNull(i02);
        this.f609t = i02;
    }

    public D0(I0 i02, C0081x xVar, h2 h2Var) {
        this.f607r = 1;
        this.f610u = xVar;
        this.f608s = h2Var;
        Objects.requireNonNull(i02);
        this.f609t = i02;
    }

    public D0(I0 i02, C0081x xVar, String str) {
        this.f607r = 2;
        this.f610u = xVar;
        this.f608s = str;
        Objects.requireNonNull(i02);
        this.f609t = i02;
    }

    public D0(I0 i02, c2 c2Var, h2 h2Var) {
        this.f607r = 3;
        this.f610u = c2Var;
        this.f608s = h2Var;
        Objects.requireNonNull(i02);
        this.f609t = i02;
    }

    public D0(C1 c12, AtomicReference atomicReference, h2 h2Var) {
        this.f607r = 5;
        this.f610u = atomicReference;
        this.f608s = h2Var;
        Objects.requireNonNull(c12);
        this.f609t = c12;
    }
}
