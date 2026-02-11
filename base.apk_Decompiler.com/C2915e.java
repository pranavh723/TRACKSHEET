package x5;

import java.util.concurrent.ScheduledFuture;
import m5.l;

/* renamed from: x5.e  reason: case insensitive filesystem */
public final class C2915e implements i0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f23019a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f23020b;

    public /* synthetic */ C2915e(int i6, Object obj) {
        this.f23019a = i6;
        this.f23020b = obj;
    }

    public final String toString() {
        switch (this.f23019a) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) this.f23020b) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + ((l) this.f23020b).getClass().getSimpleName() + '@' + C2931v.l(this) + ']';
            default:
                return "DisposeOnCancel[" + ((G) this.f23020b) + ']';
        }
    }
}
