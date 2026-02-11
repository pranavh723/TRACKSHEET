package com.google.android.gms.internal.ads;

import L1.m;
import Q1.j;
import i2.y;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.Df  reason: case insensitive filesystem */
public final /* synthetic */ class C0719Df implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f9338r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0740Gf f9339s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Runnable f9340t;

    public /* synthetic */ C0719Df(C0740Gf gf, Runnable runnable, int i6) {
        this.f9338r = i6;
        this.f9339s = gf;
        this.f9340t = runnable;
    }

    public final void run() {
        Runnable runnable = this.f9340t;
        C0740Gf gf = this.f9339s;
        switch (this.f9338r) {
            case 0:
                int i6 = C0740Gf.f9746H;
                y.d("Adapters must be initialized on the main thread.");
                HashMap hashMap = m.f2706B.f2714g.d().n().f17212c;
                if (!hashMap.isEmpty()) {
                    if (runnable != null) {
                        try {
                            runnable.run();
                        } catch (Throwable th) {
                            j.j("Could not initialize rewarded ads.", th);
                            return;
                        }
                    }
                    if (((C0756Ja) ((AtomicReference) gf.f9755t.f10561a.f10600u).get()) != null) {
                        HashMap hashMap2 = new HashMap();
                        for (C0735Ga ga : hashMap.values()) {
                            for (C0728Fa fa : ga.f9742a) {
                                String str = fa.f9628b;
                                for (String str2 : fa.f9627a) {
                                    if (!hashMap2.containsKey(str2)) {
                                        hashMap2.put(str2, new ArrayList());
                                    }
                                    if (str != null) {
                                        ((List) hashMap2.get(str2)).add(str);
                                    }
                                }
                            }
                        }
                        JSONObject jSONObject = new JSONObject();
                        for (Map.Entry entry : hashMap2.entrySet()) {
                            String str3 = (String) entry.getKey();
                            try {
                                Rm a6 = gf.f9756u.a(str3, jSONObject);
                                if (a6 != null) {
                                    Lq lq = (Lq) a6.f11661b;
                                    boolean a7 = lq.a();
                                    C0770La la = lq.f10740a;
                                    if (!a7) {
                                        if (la.G()) {
                                            la.a4(new C2574b(gf.f9753r), (C1390ln) a6.f11662c, (List) entry.getValue());
                                            j.d("Initialized rewarded video mediation adapter " + str3);
                                        }
                                    }
                                }
                            } catch (Fq e4) {
                                j.j("Failed to initialize rewarded video mediation adapter \"" + str3 + "\"", e4);
                            } catch (Throwable th2) {
                                throw new Exception(th2);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                C0724Ed.f9486f.execute(new C0719Df(gf, runnable, 0));
                return;
        }
    }
}
