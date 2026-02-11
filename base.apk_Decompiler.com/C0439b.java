package W3;

import H2.a;
import P5.m;
import android.content.Intent;
import android.content.IntentSender;
import com.google.android.gms.internal.ads.C1141g;
import com.google.protobuf.C2179a;
import e.k;
import g.C2283b;
import g.C2286e;
import h.C2315a;
import java.io.Serializable;
import n5.h;
import s0.C2633b;

/* renamed from: W3.b  reason: case insensitive filesystem */
public final /* synthetic */ class C0439b implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f6429r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ int f6430s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Object f6431t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ Object f6432u;

    public /* synthetic */ C0439b(int i6, int i7, Object obj, Object obj2) {
        this.f6429r = i7;
        this.f6431t = obj;
        this.f6430s = i6;
        this.f6432u = obj2;
    }

    public final void run() {
        C2283b bVar;
        switch (this.f6429r) {
            case 0:
                boolean y2 = m.y();
                int i6 = this.f6430s;
                C2179a aVar = (C2179a) this.f6432u;
                C0440c cVar = (C0440c) ((a) this.f6431t).f2153d;
                if (y2) {
                    m.t(1, cVar.getClass().getSimpleName(), "(%x) Stream received (%s): %s", Integer.valueOf(System.identityHashCode(cVar)), Integer.valueOf(i6), aVar);
                }
                if (i6 == 1) {
                    cVar.e(aVar);
                    return;
                } else {
                    cVar.f(aVar);
                    return;
                }
            case 1:
                Object obj = ((C2315a) this.f6432u).f19637r;
                k kVar = (k) this.f6431t;
                String str = (String) kVar.f19506a.get(Integer.valueOf(this.f6430s));
                if (str != null) {
                    C2286e eVar = (C2286e) kVar.f19510e.get(str);
                    if (eVar != null) {
                        bVar = eVar.f19499a;
                    } else {
                        bVar = null;
                    }
                    if (bVar == null) {
                        kVar.f19512g.remove(str);
                        kVar.f19511f.put(str, obj);
                        return;
                    }
                    C2283b bVar2 = eVar.f19499a;
                    h.c("null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>", bVar2);
                    if (kVar.f19509d.remove(str)) {
                        bVar2.a(obj);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((k) this.f6431t).a(this.f6430s, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.f6432u));
                return;
            default:
                ((C2633b) ((C1141g) this.f6431t).f14232c).c(this.f6430s, (Serializable) this.f6432u);
                return;
        }
    }
}
