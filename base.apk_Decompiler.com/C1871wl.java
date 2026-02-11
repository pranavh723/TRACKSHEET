package com.google.android.gms.internal.ads;

import M1.C0159q;
import M1.C0171w0;
import M1.g1;
import M1.r;
import Q1.j;
import android.os.IBinder;
import android.text.TextUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.wl  reason: case insensitive filesystem */
public final class C1871wl implements C1911xh, Yh, Nh {

    /* renamed from: A  reason: collision with root package name */
    public String f17401A = "";

    /* renamed from: B  reason: collision with root package name */
    public JSONObject f17402B;

    /* renamed from: C  reason: collision with root package name */
    public JSONObject f17403C;

    /* renamed from: D  reason: collision with root package name */
    public boolean f17404D;
    public boolean E;

    /* renamed from: F  reason: collision with root package name */
    public boolean f17405F;

    /* renamed from: r  reason: collision with root package name */
    public final Cl f17406r;

    /* renamed from: s  reason: collision with root package name */
    public final String f17407s;

    /* renamed from: t  reason: collision with root package name */
    public final String f17408t;

    /* renamed from: u  reason: collision with root package name */
    public int f17409u;

    /* renamed from: v  reason: collision with root package name */
    public C1827vl f17410v;

    /* renamed from: w  reason: collision with root package name */
    public C1647rh f17411w;

    /* renamed from: x  reason: collision with root package name */
    public C0171w0 f17412x;

    /* renamed from: y  reason: collision with root package name */
    public String f17413y = "";

    /* renamed from: z  reason: collision with root package name */
    public String f17414z = "";

    public C1871wl(Cl cl, Dq dq, String str) {
        this.f17406r = cl;
        this.f17408t = str;
        this.f17407s = dq.f9376f;
        this.f17409u = 0;
        this.f17410v = C1827vl.f17268r;
    }

    public static JSONObject b(C0171w0 w0Var) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("errorDomain", w0Var.f3042t);
        jSONObject2.put("errorCode", w0Var.f3040r);
        jSONObject2.put("errorDescription", w0Var.f3041s);
        C0171w0 w0Var2 = w0Var.f3043u;
        if (w0Var2 == null) {
            jSONObject = null;
        } else {
            jSONObject = b(w0Var2);
        }
        jSONObject2.put("underlyingError", jSONObject);
        return jSONObject2;
    }

    public final void E(C1964yq yqVar) {
        if (this.f17406r.f()) {
            int i6 = 0;
            if (!((List) yqVar.f17901b.f13671s).isEmpty()) {
                this.f17409u = ((C1700sq) ((List) yqVar.f17901b.f13671s).get(0)).f16597b;
            }
            if (!TextUtils.isEmpty(((C1788uq) yqVar.f17901b.f13672t).f17086l)) {
                this.f17413y = ((C1788uq) yqVar.f17901b.f13672t).f17086l;
            }
            if (!TextUtils.isEmpty(((C1788uq) yqVar.f17901b.f13672t).f17087m)) {
                this.f17414z = ((C1788uq) yqVar.f17901b.f13672t).f17087m;
            }
            if (((C1788uq) yqVar.f17901b.f13672t).f17090p.length() > 0) {
                this.f17403C = ((C1788uq) yqVar.f17901b.f13672t).f17090p;
            }
            D7 d7 = H7.a9;
            r rVar = r.f3035d;
            if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
                if (this.f17406r.f9214w < ((Long) rVar.f3038c.a(H7.b9)).longValue()) {
                    if (!TextUtils.isEmpty(((C1788uq) yqVar.f17901b.f13672t).f17088n)) {
                        this.f17401A = ((C1788uq) yqVar.f17901b.f13672t).f17088n;
                    }
                    if (((C1788uq) yqVar.f17901b.f13672t).f17089o.length() > 0) {
                        this.f17402B = ((C1788uq) yqVar.f17901b.f13672t).f17089o;
                    }
                    Cl cl = this.f17406r;
                    JSONObject jSONObject = this.f17402B;
                    if (jSONObject != null) {
                        i6 = jSONObject.toString().length();
                    }
                    if (!TextUtils.isEmpty(this.f17401A)) {
                        i6 += this.f17401A.length();
                    }
                    long j = (long) i6;
                    synchronized (cl) {
                        cl.f9214w += j;
                    }
                    return;
                }
                this.f17405F = true;
            }
        }
    }

    public final void E0(C1423mc mcVar) {
        if (!((Boolean) r.f3035d.f3038c.a(H7.e9)).booleanValue()) {
            Cl cl = this.f17406r;
            if (cl.f()) {
                cl.b(this.f17407s, this);
            }
        }
    }

    public final void N0(C0776Lg lg) {
        Cl cl = this.f17406r;
        if (cl.f()) {
            this.f17411w = lg.f10699f;
            this.f17410v = C1827vl.f17269s;
            if (((Boolean) r.f3035d.f3038c.a(H7.e9)).booleanValue()) {
                cl.b(this.f17407s, this);
            }
        }
    }

    public final void O(C0171w0 w0Var) {
        Cl cl = this.f17406r;
        if (cl.f()) {
            this.f17410v = C1827vl.f17270t;
            this.f17412x = w0Var;
            if (((Boolean) r.f3035d.f3038c.a(H7.e9)).booleanValue()) {
                cl.b(this.f17407s, this);
            }
        }
    }

    public final JSONObject a() {
        JSONObject jSONObject;
        IBinder iBinder;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("state", this.f17410v);
        jSONObject2.put("format", C1700sq.a(this.f17409u));
        if (((Boolean) r.f3035d.f3038c.a(H7.e9)).booleanValue()) {
            jSONObject2.put("isOutOfContext", this.f17404D);
            if (this.f17404D) {
                jSONObject2.put("shown", this.E);
            }
        }
        C1647rh rhVar = this.f17411w;
        if (rhVar != null) {
            jSONObject = c(rhVar);
        } else {
            C0171w0 w0Var = this.f17412x;
            JSONObject jSONObject3 = null;
            if (!(w0Var == null || (iBinder = w0Var.f3044v) == null)) {
                C1647rh rhVar2 = (C1647rh) iBinder;
                jSONObject3 = c(rhVar2);
                if (rhVar2.f16268v.isEmpty()) {
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(b(this.f17412x));
                    jSONObject3.put("errors", jSONArray);
                }
            }
            jSONObject = jSONObject3;
        }
        jSONObject2.put("responseInfo", jSONObject);
        return jSONObject2;
    }

    public final JSONObject c(C1647rh rhVar) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("winningAdapterClassName", rhVar.f16264r);
        jSONObject2.put("responseSecsSinceEpoch", rhVar.f16269w);
        jSONObject2.put("responseId", rhVar.f16265s);
        D7 d7 = H7.X8;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            String str = rhVar.f16270x;
            if (!TextUtils.isEmpty(str)) {
                j.d("Bidding data: ".concat(String.valueOf(str)));
                jSONObject2.put("biddingData", new JSONObject(str));
            }
        }
        if (!TextUtils.isEmpty(this.f17413y)) {
            jSONObject2.put("adRequestUrl", this.f17413y);
        }
        if (!TextUtils.isEmpty(this.f17414z)) {
            jSONObject2.put("postBody", this.f17414z);
        }
        if (!TextUtils.isEmpty(this.f17401A)) {
            jSONObject2.put("adResponseBody", this.f17401A);
        }
        JSONObject jSONObject3 = this.f17402B;
        if (jSONObject3 != null) {
            jSONObject2.put("adResponseHeaders", jSONObject3);
        }
        JSONObject jSONObject4 = this.f17403C;
        if (jSONObject4 != null) {
            jSONObject2.put("transactionExtras", jSONObject4);
        }
        if (((Boolean) rVar.f3038c.a(H7.a9)).booleanValue()) {
            jSONObject2.put("hasExceededMemoryLimit", this.f17405F);
        }
        JSONArray jSONArray = new JSONArray();
        for (g1 g1Var : rhVar.f16268v) {
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("adapterClassName", g1Var.f2988r);
            jSONObject5.put("latencyMillis", g1Var.f2989s);
            if (((Boolean) r.f3035d.f3038c.a(H7.Y8)).booleanValue()) {
                jSONObject5.put("credentials", C0159q.f3029f.f3030a.i(g1Var.f2991u));
            }
            C0171w0 w0Var = g1Var.f2990t;
            if (w0Var == null) {
                jSONObject = null;
            } else {
                jSONObject = b(w0Var);
            }
            jSONObject5.put("error", jSONObject);
            jSONArray.put(jSONObject5);
        }
        jSONObject2.put("adNetworks", jSONArray);
        return jSONObject2;
    }
}
