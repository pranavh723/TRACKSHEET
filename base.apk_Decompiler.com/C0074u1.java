package B2;

import android.os.Parcel;
import com.google.android.gms.internal.measurement.C2132x;
import com.google.android.gms.internal.measurement.C2137y;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: B2.u1  reason: case insensitive filesystem */
public final class C0074u1 extends C2132x implements M {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ AtomicReference f1354r;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0074u1(C1 c12, AtomicReference atomicReference) {
        super("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
        this.f1354r = atomicReference;
    }

    public final boolean N(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 2) {
            return false;
        }
        ArrayList<O1> createTypedArrayList = parcel.createTypedArrayList(O1.CREATOR);
        C2137y.d(parcel);
        V2(createTypedArrayList);
        return true;
    }

    public final void V2(List list) {
        AtomicReference atomicReference = this.f1354r;
        synchronized (atomicReference) {
            atomicReference.set(list);
            atomicReference.notifyAll();
        }
    }
}
