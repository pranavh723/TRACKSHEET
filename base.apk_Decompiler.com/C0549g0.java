package androidx.fragment.app;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* renamed from: androidx.fragment.app.g0  reason: case insensitive filesystem */
public final class C0549g0 implements C0545e0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h0 f7913a;

    public C0549g0(h0 h0Var) {
        this.f7913a = h0Var;
    }

    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        h0 h0Var = this.f7913a;
        ArrayList arrayList3 = h0Var.f7932d;
        C0536a aVar = (C0536a) arrayList3.get(arrayList3.size() - 1);
        h0Var.f7936h = aVar;
        Iterator it = aVar.f7860a.iterator();
        while (it.hasNext()) {
            H h6 = ((r0) it.next()).f8024b;
            if (h6 != null) {
                h6.mTransitioning = true;
            }
        }
        boolean Q6 = h0Var.Q(arrayList, arrayList2, -1, 0);
        if (!h0Var.f7940m.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(h0.E((C0536a) it2.next()));
            }
            Iterator it3 = h0Var.f7940m.iterator();
            while (it3.hasNext()) {
                if (it3.next() == null) {
                    Iterator it4 = linkedHashSet.iterator();
                    if (it4.hasNext()) {
                        H h7 = (H) it4.next();
                        throw null;
                    }
                } else {
                    throw new ClassCastException();
                }
            }
        }
        return Q6;
    }
}
