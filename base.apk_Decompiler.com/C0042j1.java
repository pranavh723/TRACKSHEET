package B2;

import android.app.Service;
import android.content.Intent;
import com.google.android.gms.internal.measurement.U;
import i4.c;
import java.io.IOException;

/* renamed from: B2.j1  reason: case insensitive filesystem */
public final /* synthetic */ class C0042j1 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f1175r = 0;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ int f1176s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Object f1177t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ Object f1178u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ Cloneable f1179v;

    /* JADX WARNING: type inference failed for: r4v0, types: [java.lang.Cloneable, byte[]] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ C0042j1(B2.C0020c0 r1, int r2, java.io.IOException r3, byte[] r4, java.util.Map r5) {
        /*
            r0 = this;
            r5 = 0
            r0.f1175r = r5
            r0.<init>()
            r0.f1177t = r1
            r0.f1176s = r2
            r0.f1178u = r3
            r0.f1179v = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0042j1.<init>(B2.c0, int, java.io.IOException, byte[], java.util.Map):void");
    }

    public final void run() {
        switch (this.f1175r) {
            case 0:
                ((C0039i1) ((C0020c0) this.f1177t).f998v).j(this.f1176s, (IOException) this.f1178u, (byte[]) this.f1179v);
                return;
            default:
                Service service = (Service) ((c) this.f1177t).f19947s;
                F1 f12 = (F1) service;
                int i6 = this.f1176s;
                if (f12.a(i6)) {
                    ((Z) this.f1178u).f906F.g("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i6));
                    Z z3 = C0088z0.r(service, (U) null, (Long) null).f1414w;
                    C0088z0.l(z3);
                    z3.f906F.f("Completed wakeful intent.");
                    f12.b((Intent) this.f1179v);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ C0042j1(c cVar, int i6, Z z3, Intent intent) {
        this.f1177t = cVar;
        this.f1176s = i6;
        this.f1178u = z3;
        this.f1179v = intent;
    }
}
