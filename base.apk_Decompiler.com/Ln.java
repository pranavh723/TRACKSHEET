package com.google.android.gms.internal.ads;

import M1.r;
import Q1.j;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

public final class Ln implements Qm {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10722a;

    /* renamed from: b  reason: collision with root package name */
    public final Kk f10723b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f10724c;

    public Ln(Vn vn, Kk kk) {
        this.f10722a = 1;
        this.f10724c = vn;
        this.f10723b = kk;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [com.google.android.gms.internal.ads.Jh, com.google.android.gms.internal.ads.yc] */
    /* JADX WARNING: type inference failed for: r0v11, types: [com.google.android.gms.internal.ads.Na, com.google.android.gms.internal.ads.Jh] */
    public final Rm a(String str, JSONObject jSONObject) {
        Rm rm;
        C1422mb mbVar;
        switch (this.f10722a) {
            case 0:
                synchronized (this) {
                    try {
                        rm = (Rm) ((HashMap) this.f10724c).get(str);
                        if (rm == null) {
                            rm = new Rm(this.f10723b.b(str, jSONObject), new C1950yc(), str);
                            ((HashMap) this.f10724c).put(str, rm);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return rm;
            default:
                if (((Boolean) r.f3035d.f3038c.a(H7.f9864G1)).booleanValue()) {
                    try {
                        mbVar = this.f10723b.a(str);
                    } catch (RemoteException e4) {
                        j.g("Coundn't create RTB adapter: ", e4);
                    }
                } else {
                    ConcurrentHashMap concurrentHashMap = ((Vn) this.f10724c).f12470a;
                    if (concurrentHashMap.containsKey(str)) {
                        mbVar = (C1422mb) concurrentHashMap.get(str);
                    }
                    mbVar = null;
                }
                if (mbVar == null) {
                    return null;
                }
                return new Rm(mbVar, new C0784Na(), str);
        }
    }

    public Ln(Kk kk) {
        this.f10722a = 0;
        this.f10724c = new HashMap();
        this.f10723b = kk;
    }
}
