package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.ol  reason: case insensitive filesystem */
public final /* synthetic */ class C1520ol implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f15706r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C1651rl f15707s;

    public /* synthetic */ C1520ol(C1651rl rlVar, int i6) {
        this.f15706r = i6;
        this.f15707s = rlVar;
    }

    public final void run() {
        switch (this.f15706r) {
            case 0:
                C1651rl rlVar = this.f15707s;
                synchronized (rlVar) {
                    try {
                        if (!rlVar.f16285c) {
                            m.f2706B.j.getClass();
                            rlVar.d("com.google.android.gms.ads.MobileAds", (int) (SystemClock.elapsedRealtime() - rlVar.f16286d), "Timeout.", false);
                            rlVar.f16293l.a("com.google.android.gms.ads.MobileAds", "timeout");
                            rlVar.f16296o.h("com.google.android.gms.ads.MobileAds", "timeout");
                            rlVar.f16287e.c(new Exception());
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                C1651rl rlVar2 = this.f15707s;
                C1039dl dlVar = rlVar2.f16293l;
                synchronized (dlVar) {
                    try {
                        if (((Boolean) r.f3035d.f3038c.a(H7.f10000b2)).booleanValue()) {
                            if (!dlVar.f13920d) {
                                HashMap e4 = dlVar.e();
                                e4.put("action", "init_finished");
                                dlVar.f13918b.add(e4);
                                Iterator it = dlVar.f13918b.iterator();
                                while (it.hasNext()) {
                                    dlVar.f13922f.b((Map) it.next(), false);
                                }
                                dlVar.f13920d = true;
                            }
                        }
                    } catch (Throwable th2) {
                        while (true) {
                            throw th2;
                            break;
                        }
                    }
                }
                rlVar2.f16296o.b();
                rlVar2.f16284b = true;
                return;
        }
    }
}
