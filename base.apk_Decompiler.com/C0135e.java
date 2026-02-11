package M1;

import Q1.j;
import Q1.k;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.C0742Ha;
import com.google.android.gms.internal.ads.C1512od;
import com.google.android.gms.internal.ads.C1600qd;
import com.google.android.gms.internal.ads.C1643rd;
import com.google.android.gms.internal.ads.D5;
import p2.C2574b;

/* renamed from: M1.e  reason: case insensitive filesystem */
public final class C0135e extends C0157p {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f2960b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0742Ha f2961c;

    public C0135e(Context context, C0742Ha ha) {
        this.f2960b = context;
        this.f2961c = ha;
    }

    public final /* bridge */ /* synthetic */ Object a() {
        return null;
    }

    public final Object b(T t4) {
        return t4.p1(new C2574b(this.f2960b), this.f2961c, 250930000);
    }

    public final Object c() {
        Object obj;
        Context context = this.f2960b;
        C2574b bVar = new C2574b(context);
        try {
            IBinder b6 = j.b(context).b("com.google.android.gms.ads.DynamiteSignalGeneratorCreatorImpl");
            int i6 = C1600qd.f16097r;
            if (b6 == null) {
                obj = null;
            } else {
                IInterface queryLocalInterface = b6.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalGeneratorCreator");
                if (queryLocalInterface instanceof C1643rd) {
                    obj = (C1643rd) queryLocalInterface;
                } else {
                    obj = new D5(b6, "com.google.android.gms.ads.internal.signals.ISignalGeneratorCreator", 0);
                }
            }
            return ((C1512od) obj).F3(bVar, this.f2961c);
        } catch (Exception e4) {
            throw new Exception(e4);
        } catch (k | RemoteException | NullPointerException unused) {
            return null;
        }
    }
}
