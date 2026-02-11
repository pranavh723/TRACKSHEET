package com.google.android.gms.internal.ads;

import L1.m;
import M1.C0171w0;
import M1.g1;
import M1.r;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

public final class Tm {

    /* renamed from: a  reason: collision with root package name */
    public final List f12011a = Collections.synchronizedList(new ArrayList());

    /* renamed from: b  reason: collision with root package name */
    public final Map f12012b = Collections.synchronizedMap(new HashMap());

    /* renamed from: c  reason: collision with root package name */
    public final String f12013c;

    /* renamed from: d  reason: collision with root package name */
    public C1788uq f12014d = null;

    /* renamed from: e  reason: collision with root package name */
    public C1700sq f12015e = null;

    /* renamed from: f  reason: collision with root package name */
    public g1 f12016f = null;

    public Tm(String str) {
        this.f12013c = str;
    }

    public static String b(C1700sq sqVar) {
        if (((Boolean) r.f3035d.f3038c.a(H7.f9847D3)).booleanValue()) {
            return sqVar.f16623p0;
        }
        return sqVar.f16636w;
    }

    public final void a(C1700sq sqVar) {
        String b6 = b(sqVar);
        Map map = this.f12012b;
        Object obj = map.get(b6);
        List list = this.f12011a;
        int indexOf = list.indexOf(obj);
        if (indexOf < 0 || indexOf >= map.size()) {
            indexOf = list.indexOf(this.f12016f);
        }
        if (indexOf >= 0 && indexOf < map.size()) {
            this.f12016f = (g1) list.get(indexOf);
            while (true) {
                indexOf++;
                if (indexOf < list.size()) {
                    g1 g1Var = (g1) list.get(indexOf);
                    g1Var.f2989s = 0;
                    g1Var.f2990t = null;
                } else {
                    return;
                }
            }
        }
    }

    public final synchronized void c(C1700sq sqVar, int i6) {
        try {
            Map map = this.f12012b;
            String b6 = b(sqVar);
            if (!map.containsKey(b6)) {
                Bundle bundle = new Bundle();
                Iterator<String> keys = sqVar.f16634v.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    try {
                        bundle.putString(next, sqVar.f16634v.getString(next));
                    } catch (JSONException unused) {
                    }
                }
                g1 g1Var = new g1(sqVar.E, 0, (C0171w0) null, bundle, sqVar.f16576F, sqVar.f16577G, sqVar.f16578H, sqVar.I);
                this.f12011a.add(i6, g1Var);
                this.f12012b.put(b6, g1Var);
            }
        } catch (IndexOutOfBoundsException e4) {
            m.f2706B.f2714g.h("AdapterResponseInfoCollector.addAdapterResponseInfoEntryAtLocation", e4);
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final void d(C1700sq sqVar, long j, C0171w0 w0Var, boolean z3) {
        String b6 = b(sqVar);
        Map map = this.f12012b;
        if (map.containsKey(b6)) {
            if (this.f12015e == null) {
                this.f12015e = sqVar;
            }
            g1 g1Var = (g1) map.get(b6);
            g1Var.f2989s = j;
            g1Var.f2990t = w0Var;
            if (((Boolean) r.f3035d.f3038c.a(H7.w6)).booleanValue() && z3) {
                this.f12016f = g1Var;
            }
        }
    }
}
