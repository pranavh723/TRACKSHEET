package h1;

import Y4.l;
import Z0.C0486h;
import Z0.v;
import androidx.work.impl.WorkDatabase;
import m5.C2402a;
import n5.h;

/* renamed from: h1.b  reason: case insensitive filesystem */
public final /* synthetic */ class C2320b implements C2402a {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f19645r = 0;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ String f19646s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ v f19647t;

    public /* synthetic */ C2320b(v vVar, String str) {
        this.f19647t = vVar;
        this.f19646s = str;
    }

    public final Object a() {
        switch (this.f19645r) {
            case 0:
                v vVar = this.f19647t;
                WorkDatabase workDatabase = vVar.f7094c;
                h.d("getWorkDatabase(...)", workDatabase);
                workDatabase.o(new c(workDatabase, this.f19646s, vVar, 1));
                C0486h.b(vVar.f7093b, vVar.f7094c, vVar.f7096e);
                return l.f6971a;
            default:
                String str = this.f19646s;
                v vVar2 = this.f19647t;
                WorkDatabase workDatabase2 = vVar2.f7094c;
                h.d("getWorkDatabase(...)", workDatabase2);
                workDatabase2.o(new c(workDatabase2, str, vVar2, 0));
                C0486h.b(vVar2.f7093b, vVar2.f7094c, vVar2.f7096e);
                return l.f6971a;
        }
    }

    public /* synthetic */ C2320b(String str, v vVar) {
        this.f19646s = str;
        this.f19647t = vVar;
    }
}
