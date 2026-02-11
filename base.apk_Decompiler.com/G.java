package N3;

import A1.o;
import G2.j;
import P5.d;
import Q3.I;
import Q3.K;
import Q3.u;
import W1.l;
import X3.e;
import X3.f;
import X3.m;
import Z0.C0482d;
import androidx.work.impl.WorkDatabase;
import com.google.firebase.firestore.FirebaseFirestore;
import g1.C2295b;
import g1.y;
import io.flutter.plugins.firebase.firestore.streamhandler.b;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import n5.h;
import p3.C2581e;

public final /* synthetic */ class G implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3388a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f3389b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f3390c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f3391d;

    public /* synthetic */ G(Object obj, Object obj2, Object obj3, int i6) {
        this.f3388a = i6;
        this.f3389b = obj;
        this.f3390c = obj2;
        this.f3391d = obj3;
    }

    /* JADX WARNING: type inference failed for: r2v3, types: [Q3.L, java.lang.Object] */
    public final Object call() {
        switch (this.f3388a) {
            case 0:
                FirebaseFirestore firebaseFirestore = (FirebaseFirestore) this.f3389b;
                firebaseFirestore.getClass();
                k0 k0Var = new k0((K) this.f3391d, firebaseFirestore);
                b bVar = (b) this.f3390c;
                return bVar.f20051r.lambda$onListen$1(bVar.f20052s, k0Var);
            case 1:
                u uVar = (u) this.f3389b;
                I i6 = uVar.f5270i;
                i6.getClass();
                ? obj = new Object();
                j jVar = new j();
                obj.f5173f = jVar;
                f fVar = uVar.f5265d;
                obj.f5169b = fVar;
                obj.f5170c = i6.f5142b;
                obj.f5171d = (B1.f) this.f3391d;
                obj.f5168a = ((l0) this.f3390c).f3511a;
                m mVar = new m(fVar, e.f6713y, 1000, 60000);
                obj.f5172e = mVar;
                obj.f5168a--;
                mVar.a(new o(6, obj));
                return jVar.f2110a;
            case 2:
                WorkDatabase workDatabase = ((C0482d) this.f3389b).f7046e;
                y x6 = workDatabase.x();
                x6.getClass();
                String str = (String) this.f3391d;
                h.e("id", str);
                ((ArrayList) this.f3390c).addAll((List) d.x(x6.f19606a, true, false, new C2295b(str, 18)));
                return workDatabase.w().e(str);
            default:
                return ((C2581e) this.f3389b).f21145r.submit(new io.flutter.plugins.firebase.firebaseremoteconfig.b(9, (Callable) this.f3390c, (l) this.f3391d));
        }
    }
}
