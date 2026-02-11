package com.google.android.gms.internal.ads;

import B2.C0044k0;
import G2.e;
import java.io.IOException;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.iq  reason: case insensitive filesystem */
public final /* synthetic */ class C1262iq implements Yp, C1385li, C1531ow, e, WA, QB, C0959bu, C1343kk {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f14603r;

    /* renamed from: s  reason: collision with root package name */
    public final Object f14604s;

    public /* synthetic */ C1262iq(int i6, Object obj) {
        this.f14603r = i6;
        this.f14604s = obj;
    }

    public static C1262iq d(Ot ot) {
        return new C1262iq(5, new C1701sr(3, (Object) ot));
    }

    public Object a() {
        return (C1820ve) this.f14604s;
    }

    public C1645rf b(Xp xp) {
        return ((C1349kq) this.f14604s).b(xp);
    }

    public C0888aC c(Class cls) {
        for (int i6 = 0; i6 < 2; i6++) {
            QB qb = ((QB[]) this.f14604s)[i6];
            if (qb.f(cls)) {
                return qb.c(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    public Object e(String str) {
        return ((C1578pz) this.f14604s).j(str, (Provider) null);
    }

    public boolean f(Class cls) {
        for (int i6 = 0; i6 < 2; i6++) {
            if (((QB[]) this.f14604s)[i6].f(cls)) {
                return true;
            }
        }
        return false;
    }

    public List g(CharSequence charSequence) {
        charSequence.getClass();
        Iterator b6 = ((C0914au) this.f14604s).b(this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (true) {
            Zt zt = (Zt) b6;
            if (!zt.hasNext()) {
                return Collections.unmodifiableList(arrayList);
            }
            arrayList.add((String) zt.next());
        }
    }

    public void k(Object obj) {
        switch (this.f14603r) {
            case 2:
                C1306jr jrVar = (C1306jr) this.f14604s;
                C1350kr krVar = (C1350kr) jrVar.f14727r;
                ((C1482nr) obj).u(jrVar.f14728s);
                return;
            default:
                ((C1857wE) obj).f((IOException) this.f14604s);
                return;
        }
    }

    public void l(Exception exc) {
        if (exc instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
        ((C0044k0) ((C0986cd) this.f14604s).f13673u).m(2025, -1, exc);
    }

    public void p(Object obj) {
        Tr tr = (Tr) this.f14604s;
        synchronized (tr) {
            try {
                boolean z3 = false;
                tr.j.set(false);
                if (obj != null) {
                    Ur ur = tr.f12042i;
                    ur.f12309e = ur.f12305a;
                    ur.f12307c = 0;
                    tr.f12045m.set(true);
                    tr.l(obj);
                }
                if (obj == null) {
                    z3 = true;
                }
                tr.c(z3);
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public void t(Throwable th) {
        Tr tr = (Tr) this.f14604s;
        synchronized (tr) {
            try {
                tr.j.set(false);
                if (th instanceof Rr) {
                    if (((Rr) th).f11683r == 0) {
                        throw null;
                    }
                }
                tr.c(true);
            } catch (Throwable th2) {
                while (true) {
                    throw th2;
                }
            }
        }
    }

    public /* synthetic */ C1262iq(C1813vE vEVar, OF of, TF tf, IOException iOException, boolean z3) {
        this.f14603r = 10;
        this.f14604s = iOException;
    }
}
