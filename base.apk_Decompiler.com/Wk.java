package com.google.android.gms.internal.ads;

import L1.e;
import L1.m;
import M1.b1;
import M1.r;
import Q1.j;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.E1;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

public final class Wk {

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap f12631a;

    /* renamed from: b  reason: collision with root package name */
    public final C1995zd f12632b;

    /* renamed from: c  reason: collision with root package name */
    public final Dq f12633c;

    /* renamed from: d  reason: collision with root package name */
    public final Bundle f12634d = new Bundle();

    public Wk(Context context, C0950bl blVar, C1995zd zdVar, Dq dq, String str, String str2, e eVar) {
        String str3;
        blVar.getClass();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(blVar.f13545a);
        this.f12631a = concurrentHashMap;
        this.f12632b = zdVar;
        this.f12633c = dq;
        concurrentHashMap.put("ad_format", str2.toUpperCase(Locale.ROOT));
        D7 d7 = H7.l9;
        r rVar = r.f3035d;
        ActivityManager.MemoryInfo memoryInfo = null;
        String str4 = "1";
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            int i6 = eVar.f2666F;
            int i7 = i6 - 1;
            if (i6 != 0) {
                if (i7 == 0) {
                    str3 = str4;
                } else if (i7 != 1) {
                    str3 = "na";
                } else {
                    str3 = "2";
                }
                concurrentHashMap.put("asv", str3);
            } else {
                throw null;
            }
        }
        D7 d72 = H7.f10026f2;
        F7 f7 = rVar.f3038c;
        if (((Boolean) f7.a(d72)).booleanValue()) {
            Runtime runtime = Runtime.getRuntime();
            a("rt_f", String.valueOf(runtime.freeMemory()));
            a("rt_m", String.valueOf(runtime.maxMemory()));
            a("rt_t", String.valueOf(runtime.totalMemory()));
            a("wv_c", String.valueOf(m.f2706B.f2714g.j.get()));
            if (((Boolean) f7.a(H7.f10058k2)).booleanValue()) {
                ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                if (activityManager != null) {
                    memoryInfo = new ActivityManager.MemoryInfo();
                    try {
                        activityManager.getMemoryInfo(memoryInfo);
                    } catch (NullPointerException unused) {
                        j.i("Error retrieving the memory information.");
                    }
                }
                if (memoryInfo != null) {
                    a("mem_avl", String.valueOf(memoryInfo.availMem));
                    a("mem_tt", String.valueOf(memoryInfo.totalMem));
                    a("low_m", true != memoryInfo.lowMemory ? "0" : str4);
                }
            }
        }
        if (((Boolean) f7.a(H7.F6)).booleanValue()) {
            int X5 = E1.X(dq) - 1;
            if (X5 != 0) {
                if (X5 == 1) {
                    concurrentHashMap.put("request_id", str);
                    concurrentHashMap.put("se", "query_g");
                } else if (X5 == 2) {
                    concurrentHashMap.put("se", "r_adinfo");
                } else if (X5 != 3) {
                    concurrentHashMap.put("se", "r_both");
                } else {
                    concurrentHashMap.put("se", "r_adstring");
                }
                concurrentHashMap.put("scar", "true");
                b1 b1Var = dq.f9374d;
                a("ragent", b1Var.f2936G);
                a("rtype", E1.S(E1.U(b1Var)));
                return;
            }
            concurrentHashMap.put("request_id", str);
            concurrentHashMap.put("scar", "false");
        }
    }

    public final void a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.f12631a.put(str, str2);
        }
    }

    public final void b(Bundle bundle) {
        if (bundle != null) {
            if (bundle.containsKey("cnt")) {
                a("network_coarse", Integer.toString(bundle.getInt("cnt")));
            }
            if (bundle.containsKey("gnt")) {
                a("network_fine", Integer.toString(bundle.getInt("gnt")));
            }
        }
    }
}
