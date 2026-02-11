package o4;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import c5.C0686c;
import c5.C0691h;
import com.google.android.gms.internal.measurement.D0;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import n5.h;
import v0.C2736f;
import v0.C2745o;
import v0.C2746p;
import x5.C2928s;
import x5.C2930u;
import x5.C2931v;

/* renamed from: o4.a0  reason: case insensitive filesystem */
public final class C2533a0 implements ServiceConnection {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f21000r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Object f21001s;

    public /* synthetic */ C2533a0(int i6, Object obj) {
        this.f21000r = i6;
        this.f21001s = obj;
    }

    /* JADX WARNING: type inference failed for: r4v13, types: [v0.e, java.lang.Object] */
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C2736f fVar;
        Object obj = this.f21001s;
        switch (this.f21000r) {
            case 0:
                StringBuilder sb = new StringBuilder("Connected to SessionLifecycleService. Queue size ");
                D0 d02 = (D0) obj;
                sb.append(((LinkedBlockingDeque) d02.f18114t).size());
                Log.d("SessionLifecycleClient", sb.toString());
                d02.f18113s = new Messenger(iBinder);
                ArrayList arrayList = new ArrayList();
                ((LinkedBlockingDeque) d02.f18114t).drainTo(arrayList);
                C2931v.p(C2931v.b((C0691h) d02.f18112r), (C2928s) null, (C2930u) null, new C2531Z(d02, arrayList, (C0686c) null), 3);
                return;
            default:
                h.e(Constants.NAME, componentName);
                h.e("service", iBinder);
                int i6 = C2746p.f22051s;
                IInterface queryLocalInterface = iBinder.queryLocalInterface(C2736f.f22016p);
                if (queryLocalInterface == null || !(queryLocalInterface instanceof C2736f)) {
                    ? obj2 = new Object();
                    obj2.f22015r = iBinder;
                    fVar = obj2;
                } else {
                    fVar = (C2736f) queryLocalInterface;
                }
                C2745o oVar = (C2745o) obj;
                oVar.f22047g = fVar;
                try {
                    oVar.f22046f = fVar.X3(oVar.j, oVar.f22041a);
                    return;
                } catch (RemoteException e4) {
                    Log.w("ROOM", "Cannot register multi-instance invalidation callback", e4);
                    return;
                }
        }
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.f21000r) {
            case 0:
                Log.d("SessionLifecycleClient", "Disconnected from SessionLifecycleService");
                D0 d02 = (D0) this.f21001s;
                d02.f18113s = null;
                d02.getClass();
                return;
            default:
                h.e(Constants.NAME, componentName);
                ((C2745o) this.f21001s).f22047g = null;
                return;
        }
    }
}
