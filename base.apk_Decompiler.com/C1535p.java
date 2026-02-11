package com.google.android.gms.internal.ads;

import P3.d;
import W3.g;
import android.os.SystemClock;
import androidx.datastore.preferences.protobuf.C0521k;
import java.util.ArrayDeque;
import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.ads.p  reason: case insensitive filesystem */
public final class C1535p {

    /* renamed from: a  reason: collision with root package name */
    public final C1359l f15729a;

    /* renamed from: b  reason: collision with root package name */
    public final C1315k f15730b = new C1315k(0);

    /* renamed from: c  reason: collision with root package name */
    public final g f15731c = new g();

    /* renamed from: d  reason: collision with root package name */
    public final g f15732d = new g();

    /* renamed from: e  reason: collision with root package name */
    public final C0521k f15733e;

    /* renamed from: f  reason: collision with root package name */
    public long f15734f;

    /* renamed from: g  reason: collision with root package name */
    public C1207he f15735g;

    /* renamed from: h  reason: collision with root package name */
    public long f15736h;

    /* renamed from: i  reason: collision with root package name */
    public final Xr f15737i;

    public C1535p(Xr xr, C1359l lVar) {
        this.f15737i = xr;
        this.f15729a = lVar;
        C0521k kVar = new C0521k(1);
        int i6 = 16;
        if (Integer.bitCount(16) != 1) {
            int highestOneBit = Integer.highestOneBit(15);
            i6 = highestOneBit + highestOneBit;
        }
        kVar.f7729b = 0;
        kVar.f7730c = 0;
        kVar.f7732e = new long[i6];
        kVar.f7731d = i6 - 1;
        this.f15733e = kVar;
        this.f15734f = -9223372036854775807L;
        this.f15735g = C1207he.f14409d;
    }

    public final void a(long j, long j5) {
        int a6;
        do {
            C0521k kVar = this.f15733e;
            int i6 = kVar.f7730c;
            if (i6 != 0) {
                if (i6 != 0) {
                    long j6 = ((long[]) kVar.f7732e)[kVar.f7729b];
                    Long l5 = (Long) this.f15732d.h(j6);
                    C1359l lVar = this.f15729a;
                    if (!(l5 == null || l5.longValue() == this.f15736h)) {
                        this.f15736h = l5.longValue();
                        lVar.f(2);
                    }
                    a6 = this.f15729a.a(j6, j, j5, this.f15736h, false, this.f15730b);
                    Xr xr = this.f15737i;
                    d dVar = (d) xr.f12764s;
                    if (a6 == 0 || a6 == 1) {
                        C1207he heVar = (C1207he) this.f15731c.h(kVar.K0());
                        if (heVar != null && !heVar.equals(C1207he.f14409d) && !heVar.equals(this.f15735g)) {
                            this.f15735g = heVar;
                            C1947yG yGVar = new C1947yG();
                            yGVar.f17748s = heVar.f14410a;
                            yGVar.f17749t = heVar.f14411b;
                            yGVar.d("video/raw");
                            xr.f12763r = new WG(yGVar);
                        }
                        int i7 = lVar.f14936d;
                        lVar.f14936d = 3;
                        lVar.f14942k.getClass();
                        lVar.f14938f = So.t(SystemClock.elapsedRealtime());
                        if (((WG) xr.f12763r) == null) {
                            new WG(new C1947yG());
                        }
                        ((An) dVar.f4762t).getClass();
                        System.nanoTime();
                        ((ND) dVar.f4766x).getClass();
                        A.d.o(((ArrayDeque) dVar.f4764v).remove());
                        throw null;
                    } else if (a6 == 2 || a6 == 3) {
                        kVar.K0();
                        A.d.o(((ArrayDeque) dVar.f4764v).remove());
                        throw null;
                    }
                } else {
                    throw new NoSuchElementException();
                }
            } else {
                return;
            }
        } while (a6 == 4);
    }
}
