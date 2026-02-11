package O4;

import M4.C0181d;
import M4.C0188k;
import M4.C0189l;
import M4.C0199w;
import M4.I;
import M4.L;
import java.net.SocketAddress;
import java.util.HashMap;
import java.util.List;

/* renamed from: O4.g1  reason: case insensitive filesystem */
public final /* synthetic */ class C0273g1 implements L {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0288l1 f4131a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0199w f4132b;

    public /* synthetic */ C0273g1(C0288l1 l1Var, C0199w wVar) {
        this.f4131a = l1Var;
        this.f4132b = wVar;
    }

    public final void a(C0189l lVar) {
        C0199w wVar;
        int i6;
        int i7;
        C0288l1 l1Var = this.f4131a;
        l1Var.getClass();
        C0188k kVar = lVar.f3185a;
        HashMap hashMap = l1Var.f4180g;
        C0199w wVar2 = this.f4132b;
        C0285k1 k1Var = (C0285k1) hashMap.get((SocketAddress) wVar2.a().f3226a.get(0));
        if (k1Var != null && (wVar = k1Var.f4168a) == wVar2 && kVar != C0188k.f3168v) {
            C0188k kVar2 = C0188k.f3167u;
            C0181d dVar = l1Var.f4179f;
            if (kVar == kVar2) {
                dVar.q();
            }
            C0285k1.a(k1Var, kVar);
            C0188k kVar3 = l1Var.f4184l;
            C0188k kVar4 = C0188k.f3166t;
            C0188k kVar5 = C0188k.f3164r;
            if (kVar3 == kVar4 || l1Var.f4185m == kVar4) {
                if (kVar != kVar5) {
                    if (kVar == kVar2) {
                        l1Var.e();
                        return;
                    }
                } else {
                    return;
                }
            }
            int ordinal = kVar.ordinal();
            if (ordinal == 0) {
                l1Var.f4184l = kVar5;
                l1Var.i(kVar5, new C0279i1(I.f3066e));
            } else if (ordinal == 1) {
                l1Var.g();
                for (C0285k1 k1Var2 : hashMap.values()) {
                    if (!k1Var2.f4168a.equals(wVar)) {
                        k1Var2.f4168a.n();
                    }
                }
                hashMap.clear();
                C0188k kVar6 = C0188k.f3165s;
                C0285k1.a(k1Var, kVar6);
                hashMap.put((SocketAddress) wVar.a().f3226a.get(0), k1Var);
                l1Var.f4181h.e((SocketAddress) wVar2.a().f3226a.get(0));
                l1Var.f4184l = kVar6;
                l1Var.j(k1Var);
            } else if (ordinal == 2) {
                if (l1Var.f4181h.c() && ((C0285k1) hashMap.get(l1Var.f4181h.a())).f4168a == wVar2 && l1Var.f4181h.b()) {
                    l1Var.g();
                    l1Var.e();
                }
                C0296o0 o0Var = l1Var.f4181h;
                if (o0Var != null && !o0Var.c()) {
                    int size = hashMap.size();
                    List list = l1Var.f4181h.f4199a;
                    if (list != null) {
                        i6 = list.size();
                    } else {
                        i6 = 0;
                    }
                    if (size >= i6) {
                        for (C0285k1 k1Var3 : hashMap.values()) {
                            if (!k1Var3.f4171d) {
                                return;
                            }
                        }
                        l1Var.f4184l = kVar4;
                        l1Var.i(kVar4, new C0279i1(I.a(lVar.f3186b)));
                        int i8 = l1Var.f4182i + 1;
                        l1Var.f4182i = i8;
                        List list2 = l1Var.f4181h.f4199a;
                        if (list2 != null) {
                            i7 = list2.size();
                        } else {
                            i7 = 0;
                        }
                        if (i8 >= i7 || l1Var.j) {
                            l1Var.j = false;
                            l1Var.f4182i = 0;
                            dVar.q();
                        }
                    }
                }
            } else if (ordinal == 3) {
                C0296o0 o0Var2 = l1Var.f4181h;
                o0Var2.f4200b = 0;
                o0Var2.f4201c = 0;
                l1Var.f4184l = kVar2;
                l1Var.i(kVar2, new C0282j1(l1Var, l1Var));
            } else {
                throw new IllegalArgumentException("Unsupported state:" + kVar);
            }
        }
    }
}
