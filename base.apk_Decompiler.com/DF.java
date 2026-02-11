package com.google.android.gms.internal.ads;

import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class DF {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f9325a = new ArrayList(1);

    /* renamed from: b  reason: collision with root package name */
    public final HashSet f9326b = new HashSet(1);

    /* renamed from: c  reason: collision with root package name */
    public final C1157gF f9327c = new C1157gF(new CopyOnWriteArrayList(), (WF) null);

    /* renamed from: d  reason: collision with root package name */
    public final C1157gF f9328d = new C1157gF(new CopyOnWriteArrayList(), (WF) null);

    /* renamed from: e  reason: collision with root package name */
    public Looper f9329e;

    /* renamed from: f  reason: collision with root package name */
    public C1597qa f9330f;

    /* renamed from: g  reason: collision with root package name */
    public GE f9331g;

    public abstract void a(VF vf);

    public abstract VF b(WF wf, TG tg, long j);

    public abstract B3 c();

    public final void e(XF xf) {
        HashSet hashSet = this.f9326b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(xf);
        if (!isEmpty && hashSet.isEmpty()) {
            f();
        }
    }

    public void f() {
    }

    public final void g(XF xf) {
        this.f9329e.getClass();
        HashSet hashSet = this.f9326b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(xf);
        if (isEmpty) {
            h();
        }
    }

    public void h() {
    }

    public final void i(XF xf, VG vg, GE ge) {
        Looper myLooper = Looper.myLooper();
        Looper looper = this.f9329e;
        boolean z3 = true;
        if (!(looper == null || looper == myLooper)) {
            z3 = false;
        }
        C7.V(z3);
        this.f9331g = ge;
        C1597qa qaVar = this.f9330f;
        this.f9325a.add(xf);
        if (this.f9329e == null) {
            this.f9329e = myLooper;
            this.f9326b.add(xf);
            j(vg);
        } else if (qaVar != null) {
            g(xf);
            xf.a(this, qaVar);
        }
    }

    public abstract void j(VG vg);

    public final void k(C1597qa qaVar) {
        this.f9330f = qaVar;
        ArrayList arrayList = this.f9325a;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((XF) arrayList.get(i6)).a(this, qaVar);
        }
    }

    public final void l(XF xf) {
        ArrayList arrayList = this.f9325a;
        arrayList.remove(xf);
        if (arrayList.isEmpty()) {
            this.f9329e = null;
            this.f9330f = null;
            this.f9331g = null;
            this.f9326b.clear();
            m();
            return;
        }
        e(xf);
    }

    public abstract void m();

    public final void n(C1201hF hFVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f9328d.f14275b;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C1113fF fFVar = (C1113fF) it.next();
            if (fFVar.f14131a == hFVar) {
                copyOnWriteArrayList.remove(fFVar);
            }
        }
    }

    public final void o(C0937bG bGVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f9327c.f14275b;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ZF zf = (ZF) it.next();
            if (zf.f13059b == bGVar) {
                copyOnWriteArrayList.remove(zf);
            }
        }
    }

    public abstract void p(B3 b32);

    public abstract void r();

    public void d() {
    }

    public void q() {
    }
}
