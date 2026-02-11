package M1;

import Q1.j;
import Q1.k;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.AdActivity;
import com.google.android.gms.internal.ads.C0750Ib;
import com.google.android.gms.internal.ads.C0757Jb;
import com.google.android.gms.internal.ads.C0764Kb;
import com.google.android.gms.internal.ads.C0771Lb;
import com.google.android.gms.internal.ads.C0778Mb;
import com.google.android.gms.internal.ads.C0785Nb;
import com.google.android.gms.internal.ads.C0862Yb;
import com.google.android.gms.internal.ads.C0869Zb;
import com.google.android.gms.internal.ads.F5;
import com.google.android.gms.internal.ads.H7;
import p2.C2574b;
import p2.C2575c;

/* renamed from: M1.c  reason: case insensitive filesystem */
public final class C0131c extends C0157p {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AdActivity f2955b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0153n f2956c;

    public C0131c(C0153n nVar, AdActivity adActivity) {
        this.f2955b = adActivity;
        this.f2956c = nVar;
    }

    public final /* bridge */ /* synthetic */ Object a() {
        C0153n.x(this.f2955b, "ad_overlay");
        return null;
    }

    public final Object b(T t4) {
        return t4.e0(new C2574b(this.f2955b));
    }

    public final Object c() {
        Object ib;
        Object obj;
        AdActivity adActivity = this.f2955b;
        H7.a(adActivity);
        boolean booleanValue = ((Boolean) r.f3035d.f3038c.a(H7.sa)).booleanValue();
        C0153n nVar = this.f2956c;
        if (booleanValue) {
            try {
                C2574b bVar = new C2574b(adActivity);
                IBinder b6 = j.b(adActivity).b("com.google.android.gms.ads.ChimeraAdOverlayCreatorImpl");
                int i6 = C0778Mb.f10814r;
                if (b6 == null) {
                    obj = null;
                } else {
                    IInterface queryLocalInterface = b6.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlayCreator");
                    if (queryLocalInterface instanceof C0785Nb) {
                        obj = (C0785Nb) queryLocalInterface;
                    } else {
                        obj = new C0771Lb(b6);
                    }
                }
                C0771Lb lb = (C0771Lb) obj;
                Parcel R6 = lb.R();
                F5.e(R6, bVar);
                Parcel L12 = lb.L1(R6, 1);
                IBinder readStrongBinder = L12.readStrongBinder();
                L12.recycle();
                int i7 = C0757Jb.f10431r;
                if (readStrongBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface2 = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
                if (queryLocalInterface2 instanceof C0764Kb) {
                    return (C0764Kb) queryLocalInterface2;
                }
                return new C0750Ib(readStrongBinder);
            } catch (Exception e4) {
                throw new Exception(e4);
            } catch (k | RemoteException | NullPointerException e6) {
                C0869Zb a6 = C0862Yb.a(adActivity.getApplicationContext());
                nVar.getClass();
                a6.b("ClientApiBroker.createAdOverlay", e6);
                return null;
            }
        } else {
            M0 m02 = (M0) nVar.f3026w;
            try {
                C2574b bVar2 = new C2574b(adActivity);
                C0771Lb lb2 = (C0771Lb) ((C0785Nb) m02.d(adActivity));
                Parcel R7 = lb2.R();
                F5.e(R7, bVar2);
                Parcel L13 = lb2.L1(R7, 1);
                IBinder readStrongBinder2 = L13.readStrongBinder();
                L13.recycle();
                if (readStrongBinder2 == null) {
                    return null;
                }
                IInterface queryLocalInterface3 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
                if (queryLocalInterface3 instanceof C0764Kb) {
                    ib = (C0764Kb) queryLocalInterface3;
                } else {
                    ib = new C0750Ib(readStrongBinder2);
                }
                return ib;
            } catch (RemoteException e7) {
                j.j("Could not create remote AdOverlay.", e7);
                return null;
            } catch (C2575c e8) {
                j.j("Could not create remote AdOverlay.", e8);
                return null;
            }
        }
    }
}
