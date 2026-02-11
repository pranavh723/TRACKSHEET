package com.google.android.gms.internal.ads;

import G2.d;
import G2.i;
import M1.r;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.regex.Matcher;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.mq  reason: case insensitive filesystem */
public final class C1437mq implements C1435mo, C1385li, d, WA, C0959bu, C1343kk, JG {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f15304r;

    /* renamed from: s  reason: collision with root package name */
    public final Object f15305s;

    public /* synthetic */ C1437mq(int i6, Object obj) {
        this.f15304r = i6;
        this.f15305s = obj;
    }

    public Object a() {
        switch (this.f15304r) {
            case 9:
                return (X4) this.f15305s;
            default:
                return (MG) this.f15305s;
        }
    }

    public C0960bv b(int i6, C0707Ca ca, int[] iArr) {
        Ku ku = Mu.f10874s;
        I7.j(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i7 = 0;
        int i8 = 0;
        while (i7 < ca.f9127a) {
            int i9 = i6;
            C0707Ca ca2 = ca;
            DG dg = new DG(i9, ca2, i7, (GG) this.f15305s, iArr[i7]);
            int length = objArr.length;
            int i10 = i8 + 1;
            int d6 = Gu.d(length, i10);
            if (d6 > length) {
                objArr = Arrays.copyOf(objArr, d6);
            }
            objArr[i8] = dg;
            i7++;
            i8 = i10;
            i6 = i9;
            ca = ca2;
        }
        return Mu.n(i8, objArr);
    }

    public void c(C1283jB jBVar) {
        if (jBVar.l()) {
            int binarySearch = Arrays.binarySearch(C1022dC.f13857y, jBVar.h());
            if (binarySearch < 0) {
                binarySearch = (-(binarySearch + 1)) - 1;
            }
            ArrayDeque arrayDeque = (ArrayDeque) this.f15305s;
            int y2 = C1022dC.y(binarySearch + 1);
            if (arrayDeque.isEmpty() || ((C1283jB) arrayDeque.peek()).h() >= y2) {
                arrayDeque.push(jBVar);
                return;
            }
            int y6 = C1022dC.y(binarySearch);
            C1283jB jBVar2 = (C1283jB) arrayDeque.pop();
            while (!arrayDeque.isEmpty() && ((C1283jB) arrayDeque.peek()).h() < y6) {
                jBVar2 = new C1022dC((C1283jB) arrayDeque.pop(), jBVar2);
            }
            C1022dC dCVar = new C1022dC(jBVar2, jBVar);
            while (!arrayDeque.isEmpty()) {
                int binarySearch2 = Arrays.binarySearch(C1022dC.f13857y, dCVar.f13858t);
                if (binarySearch2 < 0) {
                    binarySearch2 = (-(binarySearch2 + 1)) - 1;
                }
                if (((C1283jB) arrayDeque.peek()).h() >= C1022dC.y(binarySearch2 + 1)) {
                    break;
                }
                dCVar = new C1022dC((C1283jB) arrayDeque.pop(), dCVar);
            }
            arrayDeque.push(dCVar);
        } else if (jBVar instanceof C1022dC) {
            C1022dC dCVar2 = (C1022dC) jBVar;
            c(dCVar2.f13859u);
            c(dCVar2.f13860v);
        } else {
            throw new IllegalArgumentException("Has a new type of ByteString been created? Found ".concat(String.valueOf(jBVar.getClass())));
        }
    }

    public void d(i iVar) {
        boolean k5 = iVar.k();
        C1791ut utVar = (C1791ut) this.f15305s;
        if (k5) {
            utVar.cancel(false);
        } else if (iVar.m()) {
            utVar.f(iVar.i());
        } else {
            Exception h6 = iVar.h();
            if (h6 != null) {
                utVar.g(h6);
                return;
            }
            throw new IllegalStateException();
        }
    }

    public Object e(String str) {
        String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"};
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < 3; i6++) {
            Provider provider = Security.getProvider(strArr[i6]);
            if (provider != null) {
                arrayList.add(provider);
            }
        }
        Iterator it = arrayList.iterator();
        Exception exc = null;
        while (it.hasNext()) {
            try {
                return ((C1578pz) this.f15305s).j(str, (Provider) it.next());
            } catch (Exception e4) {
                if (exc == null) {
                    exc = e4;
                }
            }
        }
        throw new GeneralSecurityException("No good Provider found.", exc);
    }

    public int f() {
        int optInt = ((JSONObject) this.f15305s).optInt("media_type", -1);
        if (optInt == 0) {
            return 2;
        }
        if (optInt != 1) {
            return 3;
        }
        return 1;
    }

    public void k(Object obj) {
        switch (this.f15304r) {
            case 2:
                C1306jr jrVar = (C1306jr) this.f15305s;
                ((C1482nr) obj).A((C1350kr) jrVar.f14727r, jrVar.f14728s);
                return;
            case 12:
                ((C1857wE) obj).b((DD) this.f15305s);
                return;
            default:
                ((C1857wE) obj).c((WG) this.f15305s);
                return;
        }
    }

    public void u(C0776Lg lg) {
        C1826vk vkVar = (C1826vk) lg;
        synchronized (((C1481nq) this.f15305s)) {
            try {
                ((C1481nq) this.f15305s).f15451A = vkVar;
                if (((Boolean) r.f3035d.f3038c.a(H7.f9833B3)).booleanValue()) {
                    vkVar.f17266s.f8901a = ((C1481nq) this.f15305s).f15456v;
                }
                ((C1481nq) this.f15305s).f15451A.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public /* synthetic */ C1437mq(C1813vE vEVar, DD dd) {
        this.f15304r = 12;
        this.f15305s = dd;
    }

    public /* synthetic */ C1437mq(C1813vE vEVar, WG wg, C1944yD yDVar) {
        this.f15304r = 13;
        this.f15305s = wg;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m31a() {
        synchronized (((C1481nq) this.f15305s)) {
            ((C1481nq) this.f15305s).f15451A = null;
        }
    }

    public C1437mq(Matcher matcher) {
        this.f15304r = 5;
        matcher.getClass();
        this.f15305s = matcher;
    }

    public /* synthetic */ C1437mq() {
        this.f15304r = 8;
        this.f15305s = new ArrayDeque();
    }
}
