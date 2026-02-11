package androidx.lifecycle;

import A.d;
import A5.K;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import n5.h;
import o.C2499b;
import p.C2566a;
import p.C2567b;
import p.c;

/* renamed from: androidx.lifecycle.w  reason: case insensitive filesystem */
public final class C0614w extends C0608p {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f8259a = true;

    /* renamed from: b  reason: collision with root package name */
    public C2566a f8260b = new C2566a();

    /* renamed from: c  reason: collision with root package name */
    public C0607o f8261c;

    /* renamed from: d  reason: collision with root package name */
    public final WeakReference f8262d;

    /* renamed from: e  reason: collision with root package name */
    public int f8263e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f8264f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f8265g;

    /* renamed from: h  reason: collision with root package name */
    public final ArrayList f8266h;

    /* renamed from: i  reason: collision with root package name */
    public final K f8267i;

    public C0614w(C0612u uVar) {
        new AtomicReference();
        C0607o oVar = C0607o.f8251s;
        this.f8261c = oVar;
        this.f8266h = new ArrayList();
        this.f8262d = new WeakReference(uVar);
        this.f8267i = new K(oVar);
    }

    /* JADX WARNING: type inference failed for: r2v3, types: [androidx.lifecycle.v, java.lang.Object] */
    public final void a(C0611t tVar) {
        C0610s sVar;
        C0612u uVar;
        C0606n nVar;
        ArrayList arrayList = this.f8266h;
        boolean z3 = false;
        h.e("observer", tVar);
        d("addObserver");
        C0607o oVar = this.f8261c;
        C0607o oVar2 = C0607o.f8250r;
        if (oVar != oVar2) {
            oVar2 = C0607o.f8251s;
        }
        ? obj = new Object();
        HashMap hashMap = C0616y.f8269a;
        boolean z6 = tVar instanceof C0610s;
        boolean z7 = tVar instanceof DefaultLifecycleObserver;
        if (z6 && z7) {
            sVar = new C0599g((DefaultLifecycleObserver) tVar, (C0610s) tVar);
        } else if (z7) {
            sVar = new C0599g((DefaultLifecycleObserver) tVar, (C0610s) null);
        } else if (z6) {
            sVar = (C0610s) tVar;
        } else {
            Class<?> cls = tVar.getClass();
            if (C0616y.b(cls) == 2) {
                Object obj2 = C0616y.f8270b.get(cls);
                h.b(obj2);
                List list = (List) obj2;
                if (list.size() != 1) {
                    int size = list.size();
                    C0601i[] iVarArr = new C0601i[size];
                    if (size <= 0) {
                        sVar = new C0597e(0, iVarArr);
                    } else {
                        C0616y.a((Constructor) list.get(0), tVar);
                        throw null;
                    }
                } else {
                    C0616y.a((Constructor) list.get(0), tVar);
                    throw null;
                }
            } else {
                sVar = new C0599g(tVar);
            }
        }
        obj.f8258b = sVar;
        obj.f8257a = oVar2;
        if (((C0613v) this.f8260b.c(tVar, obj)) == null && (uVar = (C0612u) this.f8262d.get()) != null) {
            if (this.f8263e != 0 || this.f8264f) {
                z3 = true;
            }
            C0607o c2 = c(tVar);
            this.f8263e++;
            while (obj.f8257a.compareTo(c2) < 0 && this.f8260b.f21105v.containsKey(tVar)) {
                arrayList.add(obj.f8257a);
                C0604l lVar = C0606n.Companion;
                C0607o oVar3 = obj.f8257a;
                lVar.getClass();
                h.e("state", oVar3);
                int ordinal = oVar3.ordinal();
                if (ordinal == 1) {
                    nVar = C0606n.ON_CREATE;
                } else if (ordinal == 2) {
                    nVar = C0606n.ON_START;
                } else if (ordinal != 3) {
                    nVar = null;
                } else {
                    nVar = C0606n.ON_RESUME;
                }
                if (nVar != null) {
                    obj.a(uVar, nVar);
                    arrayList.remove(arrayList.size() - 1);
                    c2 = c(tVar);
                } else {
                    throw new IllegalStateException("no event up from " + obj.f8257a);
                }
            }
            if (!z3) {
                h();
            }
            this.f8263e--;
        }
    }

    public final void b(C0611t tVar) {
        h.e("observer", tVar);
        d("removeObserver");
        this.f8260b.f(tVar);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: androidx.lifecycle.o} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final androidx.lifecycle.C0607o c(androidx.lifecycle.C0611t r4) {
        /*
            r3 = this;
            p.a r0 = r3.f8260b
            java.util.HashMap r0 = r0.f21105v
            boolean r1 = r0.containsKey(r4)
            r2 = 0
            if (r1 == 0) goto L_0x0014
            java.lang.Object r4 = r0.get(r4)
            p.c r4 = (p.c) r4
            p.c r4 = r4.f21112u
            goto L_0x0015
        L_0x0014:
            r4 = r2
        L_0x0015:
            if (r4 == 0) goto L_0x0020
            java.lang.Object r4 = r4.f21110s
            androidx.lifecycle.v r4 = (androidx.lifecycle.C0613v) r4
            if (r4 == 0) goto L_0x0020
            androidx.lifecycle.o r4 = r4.f8257a
            goto L_0x0021
        L_0x0020:
            r4 = r2
        L_0x0021:
            java.util.ArrayList r0 = r3.f8266h
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L_0x0036
            int r1 = r0.size()
            int r1 = r1 + -1
            java.lang.Object r0 = r0.get(r1)
            r2 = r0
            androidx.lifecycle.o r2 = (androidx.lifecycle.C0607o) r2
        L_0x0036:
            androidx.lifecycle.o r0 = r3.f8261c
            java.lang.String r1 = "state1"
            n5.h.e(r1, r0)
            if (r4 == 0) goto L_0x0046
            int r1 = r4.compareTo(r0)
            if (r1 >= 0) goto L_0x0046
            goto L_0x0047
        L_0x0046:
            r4 = r0
        L_0x0047:
            if (r2 == 0) goto L_0x0050
            int r0 = r2.compareTo(r4)
            if (r0 >= 0) goto L_0x0050
            return r2
        L_0x0050:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.C0614w.c(androidx.lifecycle.t):androidx.lifecycle.o");
    }

    public final void d(String str) {
        if (this.f8259a) {
            C2499b.F().f20845f.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(d.k("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void e(C0606n nVar) {
        h.e("event", nVar);
        d("handleLifecycleEvent");
        f(nVar.a());
    }

    public final void f(C0607o oVar) {
        C0607o oVar2 = this.f8261c;
        if (oVar2 != oVar) {
            C0607o oVar3 = C0607o.f8251s;
            C0607o oVar4 = C0607o.f8250r;
            if (oVar2 == oVar3 && oVar == oVar4) {
                throw new IllegalStateException(("no event down from " + this.f8261c + " in component " + this.f8262d.get()).toString());
            }
            this.f8261c = oVar;
            if (this.f8264f || this.f8263e != 0) {
                this.f8265g = true;
                return;
            }
            this.f8264f = true;
            h();
            this.f8264f = false;
            if (this.f8261c == oVar4) {
                this.f8260b = new C2566a();
            }
        }
    }

    public final void g() {
        C0607o oVar = C0607o.f8252t;
        d("setCurrentState");
        f(oVar);
    }

    public final void h() {
        C0606n nVar;
        C0606n nVar2;
        C0612u uVar = (C0612u) this.f8262d.get();
        if (uVar != null) {
            while (true) {
                C2566a aVar = this.f8260b;
                if (aVar.f21119u != 0) {
                    c cVar = aVar.f21116r;
                    h.b(cVar);
                    C0607o oVar = ((C0613v) cVar.f21110s).f8257a;
                    c cVar2 = this.f8260b.f21117s;
                    h.b(cVar2);
                    C0607o oVar2 = ((C0613v) cVar2.f21110s).f8257a;
                    if (oVar == oVar2 && this.f8261c == oVar2) {
                        break;
                    }
                    this.f8265g = false;
                    C0607o oVar3 = this.f8261c;
                    c cVar3 = this.f8260b.f21116r;
                    h.b(cVar3);
                    if (oVar3.compareTo(((C0613v) cVar3.f21110s).f8257a) < 0) {
                        C2566a aVar2 = this.f8260b;
                        C2567b bVar = new C2567b(aVar2.f21117s, aVar2.f21116r, 1);
                        aVar2.f21118t.put(bVar, Boolean.FALSE);
                        while (bVar.hasNext() && !this.f8265g) {
                            Map.Entry entry = (Map.Entry) bVar.next();
                            h.d("next()", entry);
                            C0611t tVar = (C0611t) entry.getKey();
                            C0613v vVar = (C0613v) entry.getValue();
                            while (vVar.f8257a.compareTo(this.f8261c) > 0 && !this.f8265g && this.f8260b.f21105v.containsKey(tVar)) {
                                C0604l lVar = C0606n.Companion;
                                C0607o oVar4 = vVar.f8257a;
                                lVar.getClass();
                                h.e("state", oVar4);
                                int ordinal = oVar4.ordinal();
                                if (ordinal == 2) {
                                    nVar2 = C0606n.ON_DESTROY;
                                } else if (ordinal == 3) {
                                    nVar2 = C0606n.ON_STOP;
                                } else if (ordinal != 4) {
                                    nVar2 = null;
                                } else {
                                    nVar2 = C0606n.ON_PAUSE;
                                }
                                if (nVar2 != null) {
                                    this.f8266h.add(nVar2.a());
                                    vVar.a(uVar, nVar2);
                                    ArrayList arrayList = this.f8266h;
                                    arrayList.remove(arrayList.size() - 1);
                                } else {
                                    throw new IllegalStateException("no event down from " + vVar.f8257a);
                                }
                            }
                        }
                    }
                    c cVar4 = this.f8260b.f21117s;
                    if (!this.f8265g && cVar4 != null && this.f8261c.compareTo(((C0613v) cVar4.f21110s).f8257a) > 0) {
                        C2566a aVar3 = this.f8260b;
                        aVar3.getClass();
                        p.d dVar = new p.d(aVar3);
                        aVar3.f21118t.put(dVar, Boolean.FALSE);
                        while (dVar.hasNext() && !this.f8265g) {
                            Map.Entry entry2 = (Map.Entry) dVar.next();
                            C0611t tVar2 = (C0611t) entry2.getKey();
                            C0613v vVar2 = (C0613v) entry2.getValue();
                            while (vVar2.f8257a.compareTo(this.f8261c) < 0 && !this.f8265g && this.f8260b.f21105v.containsKey(tVar2)) {
                                this.f8266h.add(vVar2.f8257a);
                                C0604l lVar2 = C0606n.Companion;
                                C0607o oVar5 = vVar2.f8257a;
                                lVar2.getClass();
                                h.e("state", oVar5);
                                int ordinal2 = oVar5.ordinal();
                                if (ordinal2 == 1) {
                                    nVar = C0606n.ON_CREATE;
                                } else if (ordinal2 == 2) {
                                    nVar = C0606n.ON_START;
                                } else if (ordinal2 != 3) {
                                    nVar = null;
                                } else {
                                    nVar = C0606n.ON_RESUME;
                                }
                                if (nVar != null) {
                                    vVar2.a(uVar, nVar);
                                    ArrayList arrayList2 = this.f8266h;
                                    arrayList2.remove(arrayList2.size() - 1);
                                } else {
                                    throw new IllegalStateException("no event up from " + vVar2.f8257a);
                                }
                            }
                        }
                    }
                } else {
                    break;
                }
            }
            this.f8265g = false;
            this.f8267i.H(this.f8261c);
            return;
        }
        throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
    }
}
