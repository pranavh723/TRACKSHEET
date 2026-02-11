package M1;

import Q1.j;
import Q1.k;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.C0862Yb;
import com.google.android.gms.internal.ads.C0869Zb;
import com.google.android.gms.internal.ads.F5;
import com.google.android.gms.internal.ads.H7;
import p2.C2574b;
import p2.C2575c;

/* renamed from: M1.l  reason: case insensitive filesystem */
public final class C0149l extends C0157p {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f3015b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0153n f3016c;

    public C0149l(C0153n nVar, Context context) {
        this.f3015b = context;
        this.f3016c = nVar;
    }

    public final Object a() {
        C0153n.x(this.f3015b, "mobile_ads_settings");
        return new C0130b0();
    }

    public final Object b(T t4) {
        return t4.B3(new C2574b(this.f3015b), 250930000);
    }

    public final Object c() {
        Object a0Var;
        C0134d0 d0Var;
        Context context = this.f3015b;
        H7.a(context);
        boolean booleanValue = ((Boolean) r.f3035d.f3038c.a(H7.sa)).booleanValue();
        C0153n nVar = this.f3016c;
        if (booleanValue) {
            try {
                C2574b bVar = new C2574b(context);
                IBinder b6 = j.b(context).b("com.google.android.gms.ads.ChimeraMobileAdsSettingManagerCreatorImpl");
                if (b6 == null) {
                    d0Var = null;
                } else {
                    IInterface queryLocalInterface = b6.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManagerCreator");
                    if (queryLocalInterface instanceof C0134d0) {
                        d0Var = (C0134d0) queryLocalInterface;
                    } else {
                        d0Var = new C0134d0(b6);
                    }
                }
                Parcel R6 = d0Var.R();
                F5.e(R6, bVar);
                R6.writeInt(250930000);
                Parcel L12 = d0Var.L1(R6, 1);
                IBinder readStrongBinder = L12.readStrongBinder();
                L12.recycle();
                if (readStrongBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface2 = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
                if (queryLocalInterface2 instanceof C0132c0) {
                    return (C0132c0) queryLocalInterface2;
                }
                return new C0128a0(readStrongBinder);
            } catch (Exception e4) {
                throw new Exception(e4);
            } catch (k e6) {
                e = e6;
                C0869Zb a6 = C0862Yb.a(context);
                nVar.getClass();
                a6.b("ClientApiBroker.getMobileAdsSettingsManager", e);
                return null;
            } catch (RemoteException e7) {
                e = e7;
                C0869Zb a62 = C0862Yb.a(context);
                nVar.getClass();
                a62.b("ClientApiBroker.getMobileAdsSettingsManager", e);
                return null;
            } catch (NullPointerException e8) {
                e = e8;
                C0869Zb a622 = C0862Yb.a(context);
                nVar.getClass();
                a622.b("ClientApiBroker.getMobileAdsSettingsManager", e);
                return null;
            }
        } else {
            M0 m02 = (M0) nVar.f3024u;
            try {
                C2574b bVar2 = new C2574b(context);
                C0134d0 d0Var2 = (C0134d0) m02.d(context);
                Parcel R7 = d0Var2.R();
                F5.e(R7, bVar2);
                R7.writeInt(250930000);
                Parcel L13 = d0Var2.L1(R7, 1);
                IBinder readStrongBinder2 = L13.readStrongBinder();
                L13.recycle();
                if (readStrongBinder2 == null) {
                    return null;
                }
                IInterface queryLocalInterface3 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
                if (queryLocalInterface3 instanceof C0132c0) {
                    a0Var = (C0132c0) queryLocalInterface3;
                } else {
                    a0Var = new C0128a0(readStrongBinder2);
                }
                return a0Var;
            } catch (RemoteException e9) {
                e = e9;
                j.j("Could not get remote MobileAdsSettingManager.", e);
                return null;
            } catch (C2575c e10) {
                e = e10;
                j.j("Could not get remote MobileAdsSettingManager.", e);
                return null;
            }
        }
    }
}
