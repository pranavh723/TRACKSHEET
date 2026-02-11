package com.google.android.gms.internal.ads;

import A.j;
import K.h;
import L1.m;
import M1.C0159q;
import M1.r;
import N2.c;
import P1.K;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeoutException;
import m2.b;
import org.json.JSONObject;
import y0.C2940c;

/* renamed from: com.google.android.gms.internal.ads.Aa  reason: case insensitive filesystem */
public final /* synthetic */ class C0693Aa implements C1093ew {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8750a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f8751b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f8752c;

    public /* synthetic */ C0693Aa(int i6, Object obj, Object obj2) {
        this.f8750a = i6;
        this.f8751b = obj;
        this.f8752c = obj2;
    }

    /* JADX WARNING: type inference failed for: r13v1, types: [java.lang.Object, com.google.android.gms.internal.ads.rp] */
    public final c k(Object obj) {
        int i6;
        Ll ll;
        String str;
        String message;
        C1743tp tpVar;
        Uq uq = null;
        boolean z3 = false;
        switch (this.f8750a) {
            case 0:
                C1684sa saVar = (C1684sa) obj;
                saVar.b((String) this.f8751b, (C1852w9) this.f8752c);
                return C7.t0(saVar);
            case 1:
                C0731Fd fd = new C0731Fd();
                K k5 = m.f2706B.f2710c;
                String uuid = UUID.randomUUID().toString();
                C1808v9.f17177o.a(uuid, new D9(fd, 1));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", uuid);
                jSONObject.put("args", (JSONObject) this.f8752c);
                ((C0714Da) this.f8751b).getClass();
                ((C1684sa) obj).k("google.afma.activeView.handleUpdate", jSONObject);
                return fd;
            case 2:
                C0852Wf wf = (C0852Wf) this.f8751b;
                wf.f12606e.a(new C0838Uf(wf, (Throwable) obj, 0));
                D7 d7 = H7.U9;
                Uri.Builder builder = (Uri.Builder) this.f8752c;
                builder.appendQueryParameter((String) r.f3035d.f3038c.a(d7), "9");
                return C7.t0(builder.toString());
            case 3:
                C1423mc mcVar = (C1423mc) obj;
                mcVar.f15213z = (Tq) this.f8752c;
                Kq kq = ((C0846Vg) this.f8751b).f12444h;
                return kq.E(mcVar, new Sn(21, (C0906am) kq.f10599t), new C1528ot(21, (Object) kq), new Nl(mcVar, 2));
            case 4:
                C1509oa oaVar = m.f2706B.f2711d;
                Tj tj = (Tj) this.f8752c;
                j jVar = tj.f11994e;
                C0920b bVar = new C0920b(0, 0, 0);
                C0767Ke f6 = C1509oa.f(jVar, tj.f11993d, tj.f11990a, bVar, tj.f11992c, tj.f11995f, (W7) null, tj.f12001m, tj.f12004p, (C1700sq) null, (C1788uq) null, tj.f12005q, (C1747tt) null, "native-omid", false, false);
                C1761u6 u6Var = new C1761u6((Object) f6);
                f6.I().f12918x = new Sn(18, u6Var);
                f6.loadData(Base64.encodeToString(((String) this.f8751b).getBytes(), 1), "text/html", "base64");
                return u6Var;
            case 5:
                C0767Ke ke = (C0767Ke) obj;
                C0949bk bkVar = (C0949bk) this.f8751b;
                Dq dq = bkVar.f13537a;
                C1761u6 u6Var2 = new C1761u6((Object) ke);
                if (dq.f9372b != null) {
                    i6 = 0;
                    ke.S0(new C0920b(5, 0, 0));
                } else {
                    i6 = 0;
                    ke.S0(new C0920b(4, 0, 0));
                }
                ke.I().f12918x = new Wj(bkVar, ke, u6Var2, i6);
                ke.k("google.afma.nativeAds.renderVideo", (JSONObject) this.f8752c);
                return u6Var2;
            case 6:
                Exception exc = (Exception) obj;
                m.f2706B.f2714g.g("PreloadedLoader.getTypeTwoAdResponseString", exc);
                if (exc instanceof TimeoutException) {
                    ll = new Ll(1, "Timed out waiting for ad response.");
                } else if (exc instanceof En) {
                    ll = (En) exc;
                } else {
                    if (exc.getMessage() == null) {
                        message = "Fetch failed.";
                    } else {
                        message = exc.getMessage();
                    }
                    ll = new Ll(1, message);
                }
                if (ll.getMessage() == null) {
                    str = "";
                } else {
                    str = ll.getMessage();
                }
                List<String> list = (List) this.f8752c;
                if (list != null && !list.isEmpty()) {
                    String str2 = "0.6.0.0";
                    if (!TextUtils.isEmpty(str)) {
                        if (str.contains("Timed out waiting for ad response.")) {
                            str = "timeout";
                            str2 = "0.2.0.0";
                        } else if (str.contains("Received HTTP error code from ad server:")) {
                            List g6 = C1262iq.d(new Ot(':')).g(str);
                            if (g6.size() == 2) {
                                str = (String) g6.get(1);
                            }
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    for (String a6 : list) {
                        arrayList.add(Or.a(Or.a(a6, "@gw_adnetstatus@", str2), "@error_code@", str));
                    }
                    ((Ul) this.f8751b).j.c(arrayList, (C2940c) null);
                }
                return C7.o0(ll);
            case 7:
                Ll ll2 = (Ll) obj;
                return ((C1083em) ((C1636rD) this.f8751b).e()).a((C1423mc) this.f8752c);
            case 8:
                Bundle bundle = (Bundle) obj;
                C0986cd cdVar = (C0986cd) this.f8751b;
                C1558pf pfVar = (C1558pf) cdVar.f13674v;
                Context context = pfVar.f15871a.f14414b;
                I7.A(context);
                C0710Cd cd = C0724Ed.f9481a;
                I7.A(cd);
                h hVar = (h) cdVar.f13671s;
                C1423mc mcVar2 = (C1423mc) hVar.f2547t;
                I7.A(mcVar2.f15208u);
                ? obj2 = new Object();
                C1417mD mDVar = pfVar.f15877d;
                Object dpVar = new C1042dp(obj2, 0, (ScheduledExecutorService) mDVar.e());
                Context context2 = pfVar.f15871a.f14414b;
                I7.A(context2);
                Object dpVar2 = new C1042dp(new C1611qo(6, (ScheduledExecutorService) mDVar.e()), ((Long) r.f3035d.f3038c.a(H7.f10035g4)).longValue(), (ScheduledExecutorService) mDVar.e());
                C1509oa oaVar2 = new C1509oa(13);
                I7.A(context2);
                boolean z6 = mcVar2.f15203C;
                int i7 = hVar.f2546s;
                boolean z7 = mcVar2.f15202B;
                C1423mc mcVar3 = mcVar2;
                Context context3 = context2;
                h hVar2 = hVar;
                C1509oa oaVar3 = oaVar2;
                C1423mc mcVar4 = mcVar3;
                C0710Cd cd2 = cd;
                Object dpVar3 = new C1042dp(new Ap(oaVar3, context3, (ScheduledExecutorService) mDVar.e(), cd, i7, z6, z7), 0, (ScheduledExecutorService) mDVar.e());
                C1417mD mDVar2 = mDVar;
                Object dpVar4 = new C1042dp(new To(cd2, 4), 0, (ScheduledExecutorService) mDVar.e());
                I7.A(context3);
                Object to = new To(cd2, 3);
                I7.A(cd2);
                ArrayList arrayList2 = ((C1423mc) hVar2.f2547t).f15209v;
                I7.A(arrayList2);
                Object uoVar = new C1786uo(7, cd2, arrayList2);
                cdVar.getClass();
                C0710Cd cd3 = C0724Ed.f9481a;
                I7.A(cd3);
                C1423mc mcVar5 = (C1423mc) ((h) cdVar.f13671s).f2547t;
                Object obj3 = dpVar4;
                Object obj4 = dpVar2;
                String string = mcVar5.f15205r.getString("ms");
                if (string == null) {
                    string = "";
                }
                PackageInfo packageInfo = mcVar5.f15210w;
                C1655rp uoVar2 = new C1786uo(6, cd3, string);
                I7.A(mcVar4.f15208u);
                C1655rp[] rpVarArr = {uoVar2, (C1655rp) pfVar.f15856K0.e(), new C1962yo((C1907xd) pfVar.f15860O.e(), (ScheduledExecutorService) mDVar2.e(), cd2)};
                int i8 = Pu.f11444t;
                Object[] objArr = new Object[9];
                objArr[0] = dpVar;
                objArr[1] = obj4;
                objArr[2] = dpVar3;
                objArr[3] = obj3;
                objArr[4] = to;
                objArr[5] = uoVar;
                System.arraycopy(rpVarArr, 0, objArr, 6, 3);
                tpVar = new C1743tp(context, cd2, Pu.q(9, objArr), (C1745tr) ((C1417mD) cdVar.f13672t).e(), (Yk) pfVar.f15914x.e());
                return tpVar.a(C0159q.f3029f.f3030a.i(bundle), ((C1423mc) this.f8752c).f15204D, false);
            case 9:
                return ((C1743tp) this.f8751b).a(C0159q.f3029f.f3030a.i((Bundle) obj), ((C1423mc) this.f8752c).f15204D, false);
            case 10:
                JSONObject jSONObject2 = (JSONObject) obj;
                Mq mq = ((C1697sn) this.f8751b).f16559d;
                C1662rw t02 = C7.t0((C1563pk) this.f8752c);
                synchronized (mq) {
                    mq.f10866a.addFirst(t02);
                }
                if (jSONObject2.optBoolean("success")) {
                    return C7.t0(jSONObject2.getJSONObject("json").getJSONArray("ads"));
                }
                throw new Exception("process json failed");
            case 11:
                C1563pk pkVar = (C1563pk) obj;
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("isNonagon", true);
                if (((Boolean) r.f3035d.f3038c.a(H7.t8)).booleanValue() && b.i()) {
                    jSONObject3.put("skipDeepLinkValidation", true);
                }
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("response", ((C1700sq) this.f8752c).f16628s.f17436c);
                jSONObject4.put("sdk_params", jSONObject3);
                c a7 = pkVar.a("google.afma.nativeAds.preProcessJson", jSONObject4);
                C1697sn snVar = (C1697sn) this.f8751b;
                return C7.E0(a7, new C0693Aa(10, snVar, pkVar), snVar.f16557b);
            case 12:
                C1964yq yqVar = (C1964yq) obj;
                ((Uq) this.f8751b).f12302b = yqVar;
                Iterator it = ((List) yqVar.f17901b.f13671s).iterator();
                while (true) {
                    if (it.hasNext()) {
                        Iterator it2 = ((C1700sq) it.next()).f16595a.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((String) it2.next()).contains("FirstPartyRenderer")) {
                                    z3 = true;
                                }
                            }
                        }
                    } else if (z3) {
                        return ((C0846Vg) this.f8752c).a(C7.t0(yqVar));
                    }
                }
                return C1662rw.f16339s;
            default:
                Kq kq2 = (Kq) this.f8751b;
                C1472nh nhVar = (C1472nh) this.f8752c;
                Vp vp = (Vp) obj;
                Kq kq3 = (Kq) kq2.f10598s;
                Vq vq = vp.f12476b;
                C1423mc mcVar6 = vp.f12475a;
                synchronized (kq3) {
                    try {
                        Pq pq = (Pq) ((ConcurrentHashMap) kq3.f10598s).get(vq);
                        if (pq != null) {
                            C1088er erVar = pq.f11431d;
                            erVar.getClass();
                            m.f2706B.j.getClass();
                            erVar.f14049c = System.currentTimeMillis();
                            erVar.f14050d++;
                            pq.a();
                            LinkedList linkedList = pq.f11428a;
                            if (!linkedList.isEmpty()) {
                                uq = (Uq) linkedList.remove();
                                if (uq != null) {
                                    erVar.f14051e++;
                                    erVar.f14048b.f13939r = true;
                                }
                            }
                            if (uq == null) {
                                ((Rq) kq3.f10600u).f11681e++;
                            }
                            C1044dr drVar = pq.f11431d.f14048b;
                            C1044dr a8 = drVar.clone();
                            drVar.f13939r = false;
                            drVar.f13940s = 0;
                            if (uq != null) {
                                Y6 w6 = C1017d7.w();
                                W6 z8 = X6.z();
                                z8.d();
                                X6.w((X6) z8.f17338s);
                                Z6 w7 = C0883a7.w();
                                boolean z9 = a8.f13939r;
                                w7.d();
                                C0883a7.y((C0883a7) w7.f17338s, z9);
                                int i9 = a8.f13940s;
                                w7.d();
                                C0883a7.z((C0883a7) w7.f17338s, i9);
                                z8.d();
                                X6.x((X6) z8.f17338s, (C0883a7) w7.b());
                                w6.d();
                                C1017d7.x((C1017d7) w6.f17338s, (X6) z8.b());
                                uq.f12301a.e().f12442f.u0((C1017d7) w6.b());
                            }
                            kq3.C();
                        } else {
                            ((Rq) kq3.f10600u).f11680d++;
                            kq3.C();
                        }
                    } catch (Throwable th) {
                        while (true) {
                            throw th;
                            break;
                        }
                    }
                }
                if (!(uq == null || mcVar6 == null)) {
                    C0846Vg e4 = nhVar.e();
                    C1350kr krVar = C1350kr.NOTIFY_CACHE_HIT;
                    Kq kq4 = e4.f12444h;
                    C1306jr a9 = e4.f12439c.a(kq4.E(mcVar6, new C1747tt(23, kq4), new X4(23, (Object) kq4), new C0789Nf(4)), krVar).a();
                    a9.a(new C1575pw(0, a9, new C1528ot(12, (Object) e4)), e4.j);
                    a9.a(new C1575pw(0, a9, (Fi) kq2.f10600u), (C1838vw) kq2.f10599t);
                }
                return C7.t0(new Tp(vq, mcVar6, uq));
        }
    }

    public /* synthetic */ C0693Aa(Tj tj, String str) {
        this.f8750a = 4;
        this.f8752c = tj;
        this.f8751b = str;
    }
}
