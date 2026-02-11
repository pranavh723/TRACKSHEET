package P1;

import L1.m;
import com.google.android.gms.internal.ads.C0710Cd;

/* renamed from: P1.e  reason: case insensitive filesystem */
public final /* synthetic */ class C0336e implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f4538r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0341j f4539s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C0710Cd f4540t;

    public /* synthetic */ C0336e(C0341j jVar, C0710Cd cd, int i6) {
        this.f4538r = i6;
        this.f4539s = jVar;
        this.f4540t = cd;
    }

    public final void run() {
        switch (this.f4538r) {
            case 0:
                m mVar = m.f2706B;
                C0344m mVar2 = mVar.f2720n;
                C0341j jVar = this.f4539s;
                if (!mVar2.m(jVar.f4555a, jVar.f4558d, jVar.f4559e)) {
                    String str = jVar.f4558d;
                    String str2 = jVar.f4559e;
                    mVar.f2720n.i(jVar.f4555a, str, str2);
                    return;
                }
                this.f4540t.execute(new C0333b(jVar, 4));
                return;
            default:
                m mVar3 = m.f2706B;
                C0344m mVar4 = mVar3.f2720n;
                C0341j jVar2 = this.f4539s;
                if (!mVar4.m(jVar2.f4555a, jVar2.f4558d, jVar2.f4559e)) {
                    String str3 = jVar2.f4558d;
                    String str4 = jVar2.f4559e;
                    mVar3.f2720n.i(jVar2.f4555a, str3, str4);
                    return;
                }
                this.f4540t.execute(new C0333b(jVar2, 3));
                return;
        }
    }
}
