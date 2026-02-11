package B2;

import android.os.Parcel;
import com.google.android.gms.internal.measurement.C2132x;
import com.google.android.gms.internal.measurement.C2137y;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: B2.v1  reason: case insensitive filesystem */
public final class C0077v1 extends C2132x implements O {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ AtomicReference f1366r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C1 f1367s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0077v1(C1 c12, AtomicReference atomicReference) {
        super("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
        this.f1366r = atomicReference;
        this.f1367s = c12;
    }

    public final void I3(T1 t12) {
        AtomicReference atomicReference = this.f1366r;
        synchronized (atomicReference) {
            Z z3 = ((C0088z0) this.f1367s.f768s).f1414w;
            C0088z0.l(z3);
            z3.f906F.g("[sgtm] Got upload batches from service. count", Integer.valueOf(t12.f860r.size()));
            atomicReference.set(t12);
            atomicReference.notifyAll();
        }
    }

    public final boolean N(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 2) {
            return false;
        }
        C2137y.d(parcel);
        I3((T1) C2137y.a(parcel, T1.CREATOR));
        return true;
    }
}
