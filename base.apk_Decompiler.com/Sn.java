package com.google.android.gms.internal.ads;

import F1.C0117b;
import M1.C0171w0;
import M1.C0173x0;
import M1.e1;
import M1.f1;
import M1.r;
import Q1.j;
import Q1.m;
import S1.c;
import W1.q;
import W1.x;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import p2.C2574b;

public final class Sn implements M3, C0738Gd, c, C1531ow, C1385li, C0899af, C8, C1893x6, C1215hm, C1220hr, C0769Kg, C0944bf, C1049dw, C1435mo {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f11888r;

    /* renamed from: s  reason: collision with root package name */
    public Object f11889s;

    public /* synthetic */ Sn(int i6, Object obj) {
        this.f11888r = i6;
        this.f11889s = obj;
    }

    public void A(C0117b bVar) {
        try {
            ((C1248ib) this.f11889s).q(bVar.b());
        } catch (RemoteException e4) {
            j.g("", e4);
        }
    }

    public N2.c E(C1423mc mcVar) {
        C0906am amVar = (C0906am) this.f11889s;
        synchronized (amVar.f12933s) {
            try {
                int i6 = amVar.f13298y;
                if (i6 != 1 && i6 != 2) {
                    C1619qw o02 = C7.o0(new Ll(2));
                    return o02;
                } else if (amVar.f12934t) {
                    C0731Fd fd = amVar.f12932r;
                    return fd;
                } else {
                    amVar.f13298y = 2;
                    amVar.f12934t = true;
                    amVar.f12936v = mcVar;
                    amVar.f12937w.n();
                    C0731Fd fd2 = amVar.f12932r;
                    fd2.f9630r.a(new Zl(amVar, 0), C0724Ed.f9487g);
                    C0731Fd fd3 = amVar.f12932r;
                    return fd3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public File m15a() {
        return (File) this.f11889s;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: com.google.android.gms.internal.ads.bv} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v7, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v11, resolved type: com.google.android.gms.internal.ads.bv} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List b(com.google.android.gms.internal.ads.J3 r12) {
        /*
            r11 = this;
            r0 = 1
            com.google.android.gms.internal.ads.fn r1 = new com.google.android.gms.internal.ads.fn
            java.lang.Object r12 = r12.f10390u
            byte[] r12 = (byte[]) r12
            r1.<init>((byte[]) r12)
            java.lang.Object r12 = r11.f11889s
            com.google.android.gms.internal.ads.bv r12 = (com.google.android.gms.internal.ads.C0960bv) r12
        L_0x000e:
            int r2 = r1.o()
            if (r2 <= 0) goto L_0x0089
            int r2 = r1.v()
            int r3 = r1.v()
            int r4 = r1.f14190b
            int r4 = r4 + r3
            r3 = 134(0x86, float:1.88E-43)
            if (r2 != r3) goto L_0x0085
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            int r2 = r1.v()
            r2 = r2 & 31
            r3 = 0
            r5 = r3
        L_0x0030:
            if (r5 >= r2) goto L_0x0085
            r6 = 3
            java.nio.charset.Charset r7 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r6 = r1.b(r6, r7)
            int r7 = r1.v()
            r8 = r7 & 128(0x80, float:1.794E-43)
            if (r8 == 0) goto L_0x0043
            r8 = r0
            goto L_0x0044
        L_0x0043:
            r8 = r3
        L_0x0044:
            if (r8 == 0) goto L_0x004b
            r7 = r7 & 63
            java.lang.String r9 = "application/cea-708"
            goto L_0x004e
        L_0x004b:
            java.lang.String r9 = "application/cea-608"
            r7 = r0
        L_0x004e:
            int r10 = r1.v()
            byte r10 = (byte) r10
            r1.k(r0)
            if (r8 == 0) goto L_0x006c
            r8 = r10 & 64
            byte[] r10 = com.google.android.gms.internal.ads.C1254ii.f14577a
            if (r8 == 0) goto L_0x0063
            byte[] r8 = new byte[r0]
            r8[r3] = r0
            goto L_0x0067
        L_0x0063:
            byte[] r8 = new byte[r0]
            r8[r3] = r3
        L_0x0067:
            java.util.List r8 = java.util.Collections.singletonList(r8)
            goto L_0x006d
        L_0x006c:
            r8 = 0
        L_0x006d:
            com.google.android.gms.internal.ads.yG r10 = new com.google.android.gms.internal.ads.yG
            r10.<init>()
            r10.d(r9)
            r10.f17734d = r6
            r10.f17729G = r7
            r10.f17744o = r8
            com.google.android.gms.internal.ads.WG r6 = new com.google.android.gms.internal.ads.WG
            r6.<init>(r10)
            r12.add(r6)
            int r5 = r5 + r0
            goto L_0x0030
        L_0x0085:
            r1.j(r4)
            goto L_0x000e
        L_0x0089:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Sn.b(com.google.android.gms.internal.ads.J3):java.util.List");
    }

    public void c(C1806v7 v7Var) {
        B6 b6 = (B6) ((C1850w7) v7Var.f17338s).F().l();
        C1499o7 o7Var = (C1499o7) ((C1850w7) v7Var.f17338s).F().y().l();
        String str = ((C1788uq) ((C1964yq) this.f11889s).f17901b.f13672t).f17077b;
        o7Var.d();
        C1543p7.w((C1543p7) o7Var.f17338s, str);
        b6.d();
        C6.x((C6) b6.f17338s, (C1543p7) o7Var.b());
        v7Var.d();
        C1850w7.y((C1850w7) v7Var.f17338s, (C6) b6.b());
    }

    public JSONObject e() {
        return null;
    }

    public void j() {
        C1386lj ljVar = ((C1213hk) this.f11889s).f14434u;
        if (ljVar != null) {
            synchronized (ljVar) {
                ljVar.f15086l.Y("_videoMediaView");
            }
        }
    }

    public Object k(Object obj) {
        C2004zm.f((SQLiteDatabase) obj, (m) this.f11889s);
        return null;
    }

    public void m(String str, int i6, String str2, boolean z3) {
        ((C1761u6) this.f11889s).d();
    }

    public /* bridge */ /* synthetic */ void p(Object obj) {
        C1423mc mcVar = (C1423mc) obj;
        ((C0846Vg) this.f11889s).f12442f.o0(true);
    }

    public void t(Throwable th) {
        ((C0846Vg) this.f11889s).f12442f.o0(false);
    }

    public void u(C0776Lg lg) {
        C1826vk vkVar = (C1826vk) lg;
        synchronized (((C1613qq) this.f11889s)) {
            try {
                ((C1613qq) this.f11889s).f16159u = vkVar;
                if (((Boolean) r.f3035d.f3038c.a(H7.f9833B3)).booleanValue()) {
                    vkVar.f17266s.f8901a = ((C1613qq) this.f11889s).f16158t;
                }
                ((C1613qq) this.f11889s).f16159u.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Sn(int i6) {
        this.f11888r = i6;
        switch (i6) {
            case 12:
                this.f11889s = new AtomicBoolean(false);
                return;
            default:
                this.f11889s = Collections.EMPTY_LIST;
                return;
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public JSONObject m16a() {
        return null;
    }

    /* renamed from: k  reason: collision with other method in class */
    public void m18k(Object obj) {
        switch (this.f11888r) {
            case 15:
                ((C1955yh) obj).j((C0171w0) this.f11889s);
                return;
            case 16:
                ((Th) obj).e((f1) this.f11889s);
                return;
            default:
                ((C1211hi) obj).n0((C1017d7) this.f11889s);
                return;
        }
    }

    public C0173x0 a() {
        try {
            return ((C1422mb) ((Rm) this.f11889s).f11661b).b();
        } catch (RemoteException e4) {
            throw new Exception(e4);
        }
    }

    public Sn(H8 h8) {
        this.f11888r = 11;
        this.f11889s = new ArrayList();
        try {
            h8.f();
        } catch (RemoteException e4) {
            j.g("", e4);
        }
        try {
            for (Object next : h8.g()) {
                L8 c42 = next instanceof IBinder ? B8.c4((IBinder) next) : null;
                if (c42 != null) {
                    ((ArrayList) this.f11889s).add(new Xi(c42));
                }
            }
        } catch (RemoteException e6) {
            j.g("", e6);
        }
    }

    /* JADX WARNING: type inference failed for: r4v7, types: [com.google.android.gms.internal.ads.iw, com.google.android.gms.internal.ads.Zv, N2.c] */
    /* renamed from: a  reason: collision with other method in class */
    public N2.c m14a() {
        String str;
        Bundle bundle;
        HashMap hashMap;
        Bundle bundle2;
        C1180gv gvVar;
        C1392lp lpVar = (C1392lp) this.f11889s;
        D7 d7 = H7.Ea;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            str = lpVar.f15118e.f9376f.toLowerCase(Locale.ROOT);
        } else {
            str = lpVar.f15118e.f9376f;
        }
        if (((Boolean) rVar.f3038c.a(H7.f9857F1)).booleanValue()) {
            C1695sl slVar = lpVar.f15121h;
            synchronized (slVar) {
                bundle = new Bundle(slVar.f16551r);
            }
        } else {
            bundle = new Bundle();
        }
        Bundle bundle3 = bundle;
        ArrayList arrayList = new ArrayList();
        if (!((Boolean) rVar.f3038c.a(H7.f9915O1)).booleanValue()) {
            Iterator it = ((C1048dv) lpVar.f15116c.a(lpVar.j, str).entrySet()).iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str2 = (String) entry.getKey();
                List list = (List) entry.getValue();
                Bundle bundle4 = lpVar.f15118e.f9374d.f2934D;
                arrayList.add(lpVar.b(str2, list, bundle4 != null ? bundle4.getBundle(str2) : null, true, true));
            }
            Xn xn = lpVar.f15116c;
            synchronized (xn) {
                if (TextUtils.isEmpty(L1.m.f2706B.f2714g.d().n().f17214e)) {
                    gvVar = C1180gv.f14330x;
                } else {
                    gvVar = C1180gv.a(xn.f12751b);
                }
            }
            lpVar.c(arrayList, gvVar);
        } else {
            Xn xn2 = lpVar.f15116c;
            String str3 = lpVar.j;
            synchronized (xn2) {
                try {
                    C1180gv a6 = xn2.a(str3, str);
                    C1180gv c2 = xn2.c(str);
                    hashMap = new HashMap();
                    Iterator it2 = ((C1048dv) a6.entrySet()).iterator();
                    while (it2.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it2.next();
                        String str4 = (String) entry2.getKey();
                        if (c2.containsKey(str4)) {
                            C0953bo boVar = (C0953bo) c2.get(str4);
                            List list2 = (List) entry2.getValue();
                            boolean z3 = boVar.f13558b;
                            boolean z6 = boVar.f13559c;
                            boolean z7 = boVar.f13560d;
                            if (list2 == null || list2.isEmpty()) {
                                bundle2 = new Bundle();
                            } else {
                                bundle2 = (Bundle) list2.get(0);
                            }
                            hashMap.put(str4, new C0953bo(str4, z3, z6, z7, bundle2));
                        }
                    }
                    C1618qv h6 = c2.entrySet().h();
                    while (h6.hasNext()) {
                        Map.Entry entry3 = (Map.Entry) h6.next();
                        String str5 = (String) entry3.getKey();
                        if (!hashMap.containsKey(str5) && ((C0953bo) entry3.getValue()).f13560d) {
                            hashMap.put(str5, (C0953bo) entry3.getValue());
                        }
                    }
                } finally {
                    while (true) {
                    }
                }
            }
            lpVar.c(arrayList, hashMap);
        }
        Mu p6 = Mu.p(arrayList);
        E4 e4 = new E4(9, arrayList, bundle3);
        C0710Cd cd = lpVar.f15114a;
        ? zv = new Zv(p6, true, false);
        zv.f14613G = new C1225hw(zv, e4, cd);
        zv.w();
        return zv;
    }

    public Sn(W8 w8) {
        Context context;
        this.f11888r = 6;
        this.f11889s = w8;
        try {
            context = (Context) C2574b.j2(w8.g());
        } catch (RemoteException | NullPointerException e4) {
            j.g("", e4);
            context = null;
        }
        if (context != null) {
            try {
                ((W8) this.f11889s).M(new C2574b(new FrameLayout(context)));
            } catch (RemoteException e6) {
                j.g("", e6);
            }
        }
    }

    public Sn(C1558pf pfVar, Context context, String str, e1 e1Var) {
        this.f11888r = 13;
        C1505oD a6 = C1505oD.a(context);
        C1505oD a7 = C1505oD.a(e1Var);
        C1505oD a8 = C1505oD.a(str);
        C1417mD mDVar = pfVar.f15914x;
        C1417mD b6 = C1417mD.b(new C1126fl(mDVar, 13));
        C1417mD b7 = C1417mD.b(new C1126fl(pfVar.f15845E0, 20));
        C1417mD b8 = C1417mD.b(new x((Object) a6, pfVar.f15875c, (C1636rD) pfVar.f15837A, b6, b7, 18));
        C1417mD mDVar2 = b7;
        C1417mD mDVar3 = b6;
        this.f11889s = C1417mD.b(new q(a6, a7, a8, b8, mDVar3, mDVar2, pfVar.j, pfVar.f15841C, mDVar));
    }

    public void g(MotionEvent motionEvent) {
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m17a() {
        switch (this.f11888r) {
            case 8:
                ((C1553pa) this.f11889s).f15788d.o();
                return;
            case 9:
                ((C0731Fd) this.f11889s).c(new Exception("Cannot get Javascript Engine"));
                return;
            case 24:
                ((C0767Ke) this.f11889s).a0();
                return;
            default:
                synchronized (((C1613qq) this.f11889s)) {
                    ((C1613qq) this.f11889s).f16159u = null;
                }
                return;
        }
    }
}
