package Z0;

import P5.d;
import Y0.A;
import Y0.C;
import Y0.C0459b;
import Y0.C0466i;
import androidx.work.impl.WorkDatabase;
import g1.r;
import g1.t;
import g1.w;
import java.util.Iterator;
import java.util.List;

/* renamed from: Z0.h  reason: case insensitive filesystem */
public abstract class C0486h {

    /* renamed from: a  reason: collision with root package name */
    public static final String f7058a = A.g("Schedulers");

    public static void a(w wVar, C c2, List list) {
        if (list.size() > 0) {
            c2.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                wVar.g(((r) it.next()).f19569a, currentTimeMillis);
            }
        }
    }

    /* JADX INFO: finally extract failed */
    public static void b(C0459b bVar, WorkDatabase workDatabase, List list) {
        if (list != null && list.size() != 0) {
            w w6 = workDatabase.w();
            workDatabase.b();
            try {
                w6.getClass();
                List list2 = (List) d.x(w6.f19602a, true, false, new C0466i(8));
                a(w6, bVar.f6806d, list2);
                List list3 = (List) d.x(w6.f19602a, true, false, new t(bVar.f6812k));
                a(w6, bVar.f6806d, list3);
                list3.addAll(list2);
                List list4 = (List) d.x(w6.f19602a, true, false, new C0466i(11));
                workDatabase.p();
                workDatabase.f();
                if (list3.size() > 0) {
                    r[] rVarArr = (r[]) list3.toArray(new r[list3.size()]);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C0484f fVar = (C0484f) it.next();
                        if (fVar.d()) {
                            fVar.b(rVarArr);
                        }
                    }
                }
                if (list4.size() > 0) {
                    r[] rVarArr2 = (r[]) list4.toArray(new r[list4.size()]);
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        C0484f fVar2 = (C0484f) it2.next();
                        if (!fVar2.d()) {
                            fVar2.b(rVarArr2);
                        }
                    }
                }
            } catch (Throwable th) {
                workDatabase.f();
                throw th;
            }
        }
    }
}
