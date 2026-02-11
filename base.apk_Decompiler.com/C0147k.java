package M1;

import Q1.j;
import Q1.k;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.C0742Ha;
import com.google.android.gms.internal.ads.C0862Yb;
import com.google.android.gms.internal.ads.C0869Zb;
import com.google.android.gms.internal.ads.F5;
import com.google.android.gms.internal.ads.H7;
import p2.C2574b;
import p2.C2575c;

/* renamed from: M1.k  reason: case insensitive filesystem */
public final class C0147k extends C0157p {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f3011b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f3012c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0742Ha f3013d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C0153n f3014e;

    public C0147k(C0153n nVar, Context context, String str, C0742Ha ha) {
        this.f3011b = context;
        this.f3012c = str;
        this.f3013d = ha;
        this.f3014e = nVar;
    }

    public final Object a() {
        C0153n.x(this.f3011b, "native_ad");
        return new F();
    }

    public final Object b(T t4) {
        return t4.W0(new C2574b(this.f3011b), this.f3012c, this.f3013d, 250930000);
    }

    public final Object c() {
        Object e4;
        H h6;
        Context context = this.f3011b;
        H7.a(context);
        boolean booleanValue = ((Boolean) r.f3035d.f3038c.a(H7.sa)).booleanValue();
        C0742Ha ha = this.f3013d;
        String str = this.f3012c;
        C0153n nVar = this.f3014e;
        if (booleanValue) {
            try {
                C2574b bVar = new C2574b(context);
                IBinder b6 = j.b(context).b("com.google.android.gms.ads.ChimeraAdLoaderBuilderCreatorImpl");
                if (b6 == null) {
                    h6 = null;
                } else {
                    IInterface queryLocalInterface = b6.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilderCreator");
                    if (queryLocalInterface instanceof H) {
                        h6 = (H) queryLocalInterface;
                    } else {
                        h6 = new H(b6);
                    }
                }
                Parcel R6 = h6.R();
                F5.e(R6, bVar);
                R6.writeString(str);
                F5.e(R6, ha);
                R6.writeInt(250930000);
                Parcel L12 = h6.L1(R6, 1);
                IBinder readStrongBinder = L12.readStrongBinder();
                L12.recycle();
                if (readStrongBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface2 = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
                if (queryLocalInterface2 instanceof G) {
                    return (G) queryLocalInterface2;
                }
                return new E(readStrongBinder);
            } catch (Exception e6) {
                throw new Exception(e6);
            } catch (k e7) {
                e = e7;
                C0869Zb a6 = C0862Yb.a(context);
                nVar.getClass();
                a6.b("ClientApiBroker.createAdLoaderBuilder", e);
                return null;
            } catch (RemoteException e8) {
                e = e8;
                C0869Zb a62 = C0862Yb.a(context);
                nVar.getClass();
                a62.b("ClientApiBroker.createAdLoaderBuilder", e);
                return null;
            } catch (NullPointerException e9) {
                e = e9;
                C0869Zb a622 = C0862Yb.a(context);
                nVar.getClass();
                a622.b("ClientApiBroker.createAdLoaderBuilder", e);
                return null;
            }
        } else {
            M0 m02 = (M0) nVar.f3023t;
            try {
                C2574b bVar2 = new C2574b(context);
                H h7 = (H) m02.d(context);
                Parcel R7 = h7.R();
                F5.e(R7, bVar2);
                R7.writeString(str);
                F5.e(R7, ha);
                R7.writeInt(250930000);
                Parcel L13 = h7.L1(R7, 1);
                IBinder readStrongBinder2 = L13.readStrongBinder();
                L13.recycle();
                if (readStrongBinder2 == null) {
                    return null;
                }
                IInterface queryLocalInterface3 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
                if (queryLocalInterface3 instanceof G) {
                    e4 = (G) queryLocalInterface3;
                } else {
                    e4 = new E(readStrongBinder2);
                }
                return e4;
            } catch (RemoteException e10) {
                e = e10;
                j.j("Could not create remote builder for AdLoader.", e);
                return null;
            } catch (C2575c e11) {
                e = e11;
                j.j("Could not create remote builder for AdLoader.", e);
                return null;
            }
        }
    }
}
