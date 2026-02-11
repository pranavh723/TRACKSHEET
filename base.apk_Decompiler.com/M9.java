package com.google.android.gms.internal.ads;

import L1.m;
import M1.C0153n;
import M1.e1;
import M1.r;
import N2.c;
import P1.s;
import P1.u;
import Q1.j;
import android.net.Uri;
import android.os.Parcel;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class M9 implements C1093ew {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10798a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f10799b;

    public /* synthetic */ M9(int i6, Object obj) {
        this.f10798a = i6;
        this.f10799b = obj;
    }

    private final c a(Object obj) {
        C1395ls lsVar = (C1395ls) this.f10799b;
        Exception exc = (Exception) obj;
        synchronized (lsVar) {
            lsVar.f15128b = true;
            throw exc;
        }
    }

    public final c k(Object obj) {
        Xv C02;
        RC rc;
        Io io2;
        Uq uq;
        Rp rp;
        switch (this.f10798a) {
            case 0:
                K9 k9 = (K9) obj;
                C0731Fd fd = new C0731Fd();
                L9 l9 = new L9(fd);
                Parcel R6 = k9.R();
                F5.c(R6, (I9) this.f10799b);
                F5.e(R6, l9);
                k9.p3(R6, 2);
                return fd;
            case 1:
                C0835Uc uc = (C0835Uc) this.f10799b;
                Map map = (Map) obj;
                if (map != null) {
                    try {
                        for (String str : map.keySet()) {
                            JSONArray optJSONArray = new JSONObject((String) map.get(str)).optJSONArray("matches");
                            if (optJSONArray != null) {
                                synchronized (uc.f12181h) {
                                    int length = optJSONArray.length();
                                    synchronized (uc.f12181h) {
                                        rc = (RC) uc.f12175b.get(str);
                                    }
                                    if (rc == null) {
                                        I7.l("Cannot find the corresponding resource object for " + str);
                                    } else {
                                        boolean z3 = false;
                                        for (int i6 = 0; i6 < length; i6++) {
                                            String string = optJSONArray.getJSONObject(i6).getString("threat_type");
                                            rc.d();
                                            SC.z((SC) rc.f17338s, string);
                                        }
                                        boolean z6 = uc.f12179f;
                                        if (length > 0) {
                                            z3 = true;
                                        }
                                        uc.f12179f = z3 | z6;
                                    }
                                }
                            }
                        }
                    } catch (JSONException e4) {
                        if (((Boolean) C1631r8.f16228a.p()).booleanValue()) {
                            j.e("Failed to get SafeBrowsing metadata", e4);
                        }
                        return C7.o0(new Exception("Safebrowsing report transmission failed."));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (uc.f12179f) {
                    synchronized (uc.f12181h) {
                        C1855wC wCVar = uc.f12174a;
                        wCVar.d();
                        ZC.K((ZC) wCVar.f17338s, 10);
                    }
                }
                boolean z7 = uc.f12179f;
                if ((!z7 || !uc.f12180g.f12413x) && ((!uc.f12183k || !uc.f12180g.f12412w) && (z7 || !uc.f12180g.f12410u))) {
                    return C1662rw.f16339s;
                }
                synchronized (uc.f12181h) {
                    for (RC b6 : uc.f12175b.values()) {
                        C1855wC wCVar2 = uc.f12174a;
                        wCVar2.d();
                        ZC.C((ZC) wCVar2.f17338s, (SC) b6.b());
                    }
                    C1855wC wCVar3 = uc.f12174a;
                    ArrayList arrayList = uc.f12176c;
                    wCVar3.d();
                    ZC.A((ZC) wCVar3.f17338s, arrayList);
                    C1855wC wCVar4 = uc.f12174a;
                    ArrayList arrayList2 = uc.f12177d;
                    wCVar4.d();
                    ZC.B((ZC) wCVar4.f17338s, arrayList2);
                    if (((Boolean) C1631r8.f16228a.p()).booleanValue()) {
                        StringBuilder sb = new StringBuilder("Sending SB report\n  url: " + ((ZC) uc.f12174a.f17338s).y() + "\n  clickUrl: " + ((ZC) uc.f12174a.f17338s).x() + "\n  resources: \n");
                        for (SC sc : Collections.unmodifiableList(((ZC) uc.f12174a.f17338s).z())) {
                            sb.append("    [");
                            sb.append(sc.w());
                            sb.append("] ");
                            sb.append(sc.y());
                        }
                        I7.l(sb.toString());
                    }
                    byte[] d6 = ((ZC) uc.f12174a.b()).d();
                    String str2 = uc.f12180g.f12408s;
                    new u(uc.f12178e);
                    s a6 = u.a(1, str2, (HashMap) null, d6);
                    if (((Boolean) C1631r8.f16228a.p()).booleanValue()) {
                        a6.f9630r.a(new C1097f(2), C0724Ed.f9481a);
                    }
                    C02 = C7.C0(a6, new C1537p1(3), C0724Ed.f9487g);
                }
                return C02;
            case 2:
                D7 d7 = H7.U9;
                Uri.Builder builder = (Uri.Builder) this.f10799b;
                builder.appendQueryParameter((String) r.f3035d.f3038c.a(d7), "12");
                return C7.t0(builder.toString());
            case 3:
                ((C0153n) this.f10799b).t((Throwable) obj);
                return C1662rw.f16339s;
            case 4:
                return ((C0995cm) this.f10799b).a((C1423mc) obj);
            case 5:
                if (obj != null) {
                    return (Xv) this.f10799b;
                }
                return C7.o0(new Ll(1, "Retrieve required value in native ad response failed."));
            case 6:
                C0949bk bkVar = (C0949bk) this.f10799b;
                C0767Ke a7 = bkVar.f13539c.a(e1.c(), (C1700sq) null, (C1788uq) null);
                C1761u6 u6Var = new C1761u6((Object) a7);
                bkVar.a(a7);
                a7.I().f12919y = new X4(20, (Object) u6Var);
                a7.loadUrl((String) r.f3035d.f3038c.a(H7.f9911N3));
                return u6Var;
            case 7:
                C1171gm gmVar = (C1171gm) obj;
                return C7.t0(new C1964yq(new C1262iq(1, ((Sl) this.f10799b).f11882c), C0986cd.q(new InputStreamReader(gmVar.f14298a), gmVar.f14299b)));
            case 8:
                String str3 = (String) obj;
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                String str4 = (String) this.f10799b;
                try {
                    jSONObject3.put("headers", new JSONObject());
                    jSONObject3.put("body", str3);
                    jSONObject2.put("base_url", "");
                    jSONObject2.put("signals", new JSONObject(str4));
                    jSONObject.put("request", jSONObject2);
                    jSONObject.put("response", jSONObject3);
                    jSONObject.put("flags", new JSONObject());
                    return C7.t0(jSONObject);
                } catch (JSONException e6) {
                    throw new JSONException("Preloaded loader: ".concat(String.valueOf(e6.getCause())));
                }
            case 9:
                return ((L1.c) this.f10799b).a((JSONObject) obj);
            case 10:
                return C7.t0(new C1964yq(new C1262iq(1, ((Ul) this.f10799b).f12288d), C0986cd.q(new StringReader(((JSONObject) obj).toString()), (C1423mc) null)));
            case 11:
                Throwable th2 = (Throwable) obj;
                if (((Boolean) r.f3035d.f3038c.a(H7.f10064l2)).booleanValue()) {
                    C1655rp rpVar = ((C1042dp) this.f10799b).f13933a;
                    m.f2706B.f2714g.h("OptionalSignalTimeout:" + rpVar.a(), th2);
                }
                return C1662rw.f16339s;
            case 12:
                Throwable th3 = (Throwable) obj;
                ((C1963yp) this.f10799b).f17895c.a(new Tl(6, (Object) th3));
                if (th3 instanceof SecurityException) {
                    io2 = new Io("", 2, 2);
                } else if (th3 instanceof IllegalStateException) {
                    io2 = new Io("", 3, 2);
                } else if (th3 instanceof IllegalArgumentException) {
                    io2 = new Io("", 4, 2);
                } else if (th3 instanceof TimeoutException) {
                    io2 = new Io("", 5, 2);
                } else {
                    io2 = new Io("", 0, 2);
                }
                return C7.t0(io2);
            case 13:
                Throwable th4 = (Throwable) obj;
                return C7.t0(new C1918xo((String) ((C1786uo) this.f10799b).f17073c, 4));
            case 14:
                C1000cr crVar = (C1000cr) obj;
                if (crVar == null || (uq = crVar.f13734a) == null || (rp = crVar.f13735b) == null) {
                    throw new Ll(1, "Empty prefetch");
                }
                Y6 w6 = C1017d7.w();
                W6 z8 = X6.z();
                z8.d();
                X6.w((X6) z8.f17338s);
                C0883a7 x6 = C0883a7.x();
                z8.d();
                X6.x((X6) z8.f17338s, x6);
                w6.d();
                C1017d7.x((C1017d7) w6.f17338s, (X6) z8.b());
                uq.f12301a.e().f12442f.n0((C1017d7) w6.b());
                return ((C1498o6) this.f10799b).p(uq, rp.f11671b);
            case 15:
                return a(obj);
            default:
                return C7.t0(((C1220hr) this.f10799b).k(obj));
        }
    }

    public /* synthetic */ M9(C1395ls lsVar, Sn sn) {
        this.f10798a = 15;
        this.f10799b = lsVar;
    }
}
