package O4;

import A.j;
import B2.C0026e0;
import K2.a;
import K2.b;
import K2.c;
import K2.e;
import K2.i;
import M4.C0179b;
import M4.C0181d;
import M4.C0188k;
import M4.C0189l;
import M4.C0195s;
import M4.C0199w;
import M4.H;
import M4.I;
import M4.J;
import M4.K;
import M4.M;
import M4.k0;
import M4.o0;
import P5.m;
import V4.r;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import x3.u0;

/* renamed from: O4.l1  reason: case insensitive filesystem */
public final class C0288l1 extends M {

    /* renamed from: o  reason: collision with root package name */
    public static final Logger f4178o = Logger.getLogger(C0288l1.class.getName());

    /* renamed from: f  reason: collision with root package name */
    public final C0181d f4179f;

    /* renamed from: g  reason: collision with root package name */
    public final HashMap f4180g = new HashMap();

    /* renamed from: h  reason: collision with root package name */
    public C0296o0 f4181h;

    /* renamed from: i  reason: collision with root package name */
    public int f4182i;
    public boolean j;

    /* renamed from: k  reason: collision with root package name */
    public j f4183k;

    /* renamed from: l  reason: collision with root package name */
    public C0188k f4184l;

    /* renamed from: m  reason: collision with root package name */
    public C0188k f4185m;

    /* renamed from: n  reason: collision with root package name */
    public final boolean f4186n;

    public C0288l1(C0181d dVar) {
        boolean z3 = false;
        this.f4182i = 0;
        this.j = true;
        C0188k kVar = C0188k.f3167u;
        this.f4184l = kVar;
        this.f4185m = kVar;
        Logger logger = C0260c0.f4060a;
        String str = System.getenv("GRPC_EXPERIMENTAL_XDS_DUALSTACK_ENDPOINTS");
        str = str == null ? System.getProperty("GRPC_EXPERIMENTAL_XDS_DUALSTACK_ENDPOINTS") : str;
        if (!u0.t(str) && Boolean.parseBoolean(str)) {
            z3 = true;
        }
        this.f4186n = z3;
        this.f4179f = dVar;
    }

    /* JADX WARNING: type inference failed for: r0v10, types: [java.lang.Object, O4.o0] */
    public final k0 a(J j5) {
        Object[] objArr;
        int i6;
        C0188k kVar;
        List list;
        List list2;
        List list3;
        if (this.f4184l == C0188k.f3168v) {
            return k0.f3177l.g("Already shut down");
        }
        List<C0195s> list4 = j5.f3071a;
        boolean isEmpty = list4.isEmpty();
        C0179b bVar = j5.f3072b;
        if (isEmpty) {
            k0 g6 = k0.f3179n.g("NameResolver returned no usable address. addrs=" + list4 + ", attrs=" + bVar);
            c(g6);
            return g6;
        }
        for (C0195s sVar : list4) {
            if (sVar == null) {
                k0 g7 = k0.f3179n.g("NameResolver returned address list with null endpoint. addrs=" + list4 + ", attrs=" + bVar);
                c(g7);
                return g7;
            }
        }
        this.j = true;
        c cVar = e.f2566s;
        m.c(4, "initialCapacity");
        Object[] objArr2 = new Object[4];
        int size = list4.size();
        if (objArr2.length < size) {
            objArr2 = Arrays.copyOf(objArr2, b.c(objArr2.length, size));
        }
        if (list4 instanceof a) {
            i6 = ((a) list4).c(0, objArr);
        } else {
            int i7 = 0;
            boolean z3 = false;
            for (Object next : list4) {
                next.getClass();
                int i8 = i7 + 1;
                if (objArr.length < i8) {
                    objArr = Arrays.copyOf(objArr, b.c(objArr.length, i8));
                } else if (z3) {
                    objArr = (Object[]) objArr.clone();
                } else {
                    objArr[i7] = next;
                    i7++;
                }
                z3 = false;
                objArr[i7] = next;
                i7++;
            }
            i6 = i7;
        }
        i k5 = e.k(i6, objArr);
        C0296o0 o0Var = this.f4181h;
        C0188k kVar2 = C0188k.f3165s;
        if (o0Var == null) {
            ? obj = new Object();
            if (k5 != null) {
                list3 = k5;
            } else {
                list3 = Collections.EMPTY_LIST;
            }
            obj.f4199a = list3;
            this.f4181h = obj;
        } else if (this.f4184l == kVar2) {
            SocketAddress a6 = o0Var.a();
            C0296o0 o0Var2 = this.f4181h;
            if (k5 != null) {
                list2 = k5;
            } else {
                o0Var2.getClass();
                list2 = Collections.EMPTY_LIST;
            }
            o0Var2.f4199a = list2;
            o0Var2.f4200b = 0;
            o0Var2.f4201c = 0;
            if (this.f4181h.e(a6)) {
                return k0.f3171e;
            }
            C0296o0 o0Var3 = this.f4181h;
            o0Var3.f4200b = 0;
            o0Var3.f4201c = 0;
        } else {
            if (k5 != null) {
                list = k5;
            } else {
                list = Collections.EMPTY_LIST;
            }
            o0Var.f4199a = list;
            o0Var.f4200b = 0;
            o0Var.f4201c = 0;
        }
        HashMap hashMap = this.f4180g;
        HashSet hashSet = new HashSet(hashMap.keySet());
        HashSet hashSet2 = new HashSet();
        c l5 = k5.listIterator(0);
        while (l5.hasNext()) {
            hashSet2.addAll(((C0195s) l5.next()).f3226a);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            SocketAddress socketAddress = (SocketAddress) it.next();
            if (!hashSet2.contains(socketAddress)) {
                ((C0285k1) hashMap.remove(socketAddress)).f4168a.n();
            }
        }
        int size2 = hashSet.size();
        C0188k kVar3 = C0188k.f3164r;
        if (size2 == 0 || (kVar = this.f4184l) == kVar3 || kVar == kVar2) {
            this.f4184l = kVar3;
            i(kVar3, new C0279i1(I.f3066e));
            g();
            e();
        } else {
            C0188k kVar4 = C0188k.f3167u;
            if (kVar == kVar4) {
                i(kVar4, new C0282j1(this, this));
            } else if (kVar == C0188k.f3166t) {
                g();
                e();
            }
        }
        return k0.f3171e;
    }

    public final void c(k0 k0Var) {
        HashMap hashMap = this.f4180g;
        for (C0285k1 k1Var : hashMap.values()) {
            k1Var.f4168a.n();
        }
        hashMap.clear();
        i(C0188k.f3166t, new C0279i1(I.a(k0Var)));
    }

    public final void e() {
        C0199w wVar;
        int i6;
        C0296o0 o0Var = this.f4181h;
        if (o0Var != null && o0Var.c() && this.f4184l != C0188k.f3168v) {
            SocketAddress a6 = this.f4181h.a();
            HashMap hashMap = this.f4180g;
            boolean containsKey = hashMap.containsKey(a6);
            Logger logger = f4178o;
            if (containsKey) {
                wVar = ((C0285k1) hashMap.get(a6)).f4168a;
            } else {
                C0276h1 h1Var = new C0276h1(this);
                H c2 = H.c();
                C0195s[] sVarArr = {new C0195s(a6)};
                m.c(1, "arraySize");
                long j5 = ((long) 1) + 5 + ((long) 0);
                if (j5 > 2147483647L) {
                    i6 = Integer.MAX_VALUE;
                } else if (j5 < -2147483648L) {
                    i6 = Integer.MIN_VALUE;
                } else {
                    i6 = (int) j5;
                }
                ArrayList arrayList = new ArrayList(i6);
                Collections.addAll(arrayList, sVarArr);
                c2.d(arrayList);
                c2.a(h1Var);
                C0199w h6 = this.f4179f.h(new H(c2.f3063b, c2.f3064c, c2.f3065d));
                if (h6 != null) {
                    C0285k1 k1Var = new C0285k1(h6, h1Var);
                    h1Var.f4141b = k1Var;
                    hashMap.put(a6, k1Var);
                    C0179b c6 = h6.c();
                    if (c6.f3105a.get(M.f3076d) == null) {
                        h1Var.f4140a = C0189l.a(C0188k.f3165s);
                    }
                    h6.o(new C0273g1(this, h6));
                    wVar = h6;
                } else {
                    logger.warning("Was not able to create subchannel for " + a6);
                    throw new IllegalStateException("Can't create subchannel");
                }
            }
            int ordinal = ((C0285k1) hashMap.get(a6)).f4169b.ordinal();
            if (ordinal != 0) {
                if (ordinal == 1) {
                    logger.warning("Requesting a connection even though we have a READY subchannel");
                } else if (ordinal == 2) {
                    this.f4181h.b();
                    e();
                } else if (ordinal == 3) {
                    wVar.m();
                    C0285k1.a((C0285k1) hashMap.get(a6), C0188k.f3164r);
                    h();
                }
            } else if (this.f4186n) {
                h();
            } else {
                wVar.m();
            }
        }
    }

    public final void f() {
        Level level = Level.FINE;
        HashMap hashMap = this.f4180g;
        f4178o.log(level, "Shutting down, currently have {} subchannels created", Integer.valueOf(hashMap.size()));
        C0188k kVar = C0188k.f3168v;
        this.f4184l = kVar;
        this.f4185m = kVar;
        g();
        for (C0285k1 k1Var : hashMap.values()) {
            k1Var.f4168a.n();
        }
        hashMap.clear();
    }

    public final void g() {
        j jVar = this.f4183k;
        if (jVar != null) {
            jVar.k();
            this.f4183k = null;
        }
    }

    public final void h() {
        if (this.f4186n) {
            j jVar = this.f4183k;
            if (jVar != null) {
                o0 o0Var = (o0) jVar.f99s;
                if (!o0Var.f3201t && !o0Var.f3200s) {
                    return;
                }
            }
            C0181d dVar = this.f4179f;
            this.f4183k = dVar.l().c(new C0026e0(22, (Object) this), 250, TimeUnit.MILLISECONDS, dVar.j());
        }
    }

    public final void i(C0188k kVar, K k5) {
        if (kVar != this.f4185m || (kVar != C0188k.f3167u && kVar != C0188k.f3164r)) {
            this.f4185m = kVar;
            this.f4179f.t(kVar, k5);
        }
    }

    public final void j(C0285k1 k1Var) {
        C0188k kVar = k1Var.f4169b;
        C0188k kVar2 = C0188k.f3165s;
        if (kVar == kVar2) {
            C0189l lVar = k1Var.f4170c.f4140a;
            C0188k kVar3 = lVar.f3185a;
            if (kVar3 == kVar2) {
                i(kVar2, new D0(I.b(k1Var.f4168a, (r) null)));
                return;
            }
            C0188k kVar4 = C0188k.f3166t;
            if (kVar3 == kVar4) {
                i(kVar4, new C0279i1(I.a(lVar.f3186b)));
            } else if (this.f4185m != kVar4) {
                i(kVar3, new C0279i1(I.f3066e));
            }
        }
    }
}
