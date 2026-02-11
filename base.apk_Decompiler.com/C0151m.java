package M1;

import Q1.j;
import Q1.k;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.widget.FrameLayout;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.google.android.gms.internal.ads.C0862Yb;
import com.google.android.gms.internal.ads.C0869Zb;
import com.google.android.gms.internal.ads.F5;
import com.google.android.gms.internal.ads.H7;
import com.google.android.gms.internal.ads.N8;
import com.google.android.gms.internal.ads.O8;
import com.google.android.gms.internal.ads.P8;
import com.google.android.gms.internal.ads.Q8;
import com.google.android.gms.internal.ads.R8;
import com.google.android.gms.internal.ads.S8;
import p2.C2574b;
import p2.C2575c;

/* renamed from: M1.m  reason: case insensitive filesystem */
public final class C0151m extends C0157p {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ NativeAdView f3017b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ FrameLayout f3018c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Context f3019d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C0153n f3020e;

    public C0151m(C0153n nVar, NativeAdView nativeAdView, FrameLayout frameLayout, Context context) {
        this.f3017b = nativeAdView;
        this.f3018c = frameLayout;
        this.f3019d = context;
        this.f3020e = nVar;
    }

    public final Object a() {
        C0153n.x(this.f3019d, "native_ad_view_delegate");
        return new O8();
    }

    public final Object b(T t4) {
        return t4.e1(new C2574b(this.f3017b), new C2574b(this.f3018c));
    }

    public final Object c() {
        Object n8;
        Object obj;
        Context context = this.f3019d;
        H7.a(context);
        boolean booleanValue = ((Boolean) r.f3035d.f3038c.a(H7.sa)).booleanValue();
        FrameLayout frameLayout = this.f3018c;
        NativeAdView nativeAdView = this.f3017b;
        C0153n nVar = this.f3020e;
        if (booleanValue) {
            try {
                C2574b bVar = new C2574b(context);
                C2574b bVar2 = new C2574b(nativeAdView);
                C2574b bVar3 = new C2574b(frameLayout);
                IBinder b6 = j.b(context).b("com.google.android.gms.ads.ChimeraNativeAdViewDelegateCreatorImpl");
                int i6 = R8.f11617r;
                if (b6 == null) {
                    obj = null;
                } else {
                    IInterface queryLocalInterface = b6.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegateCreator");
                    if (queryLocalInterface instanceof S8) {
                        obj = (S8) queryLocalInterface;
                    } else {
                        obj = new Q8(b6);
                    }
                }
                Q8 q8 = (Q8) obj;
                Parcel R6 = q8.R();
                F5.e(R6, bVar);
                F5.e(R6, bVar2);
                F5.e(R6, bVar3);
                R6.writeInt(250930000);
                Parcel L12 = q8.L1(R6, 1);
                IBinder readStrongBinder = L12.readStrongBinder();
                L12.recycle();
                int i7 = O8.f11199r;
                if (readStrongBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface2 = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
                if (queryLocalInterface2 instanceof P8) {
                    return (P8) queryLocalInterface2;
                }
                return new N8(readStrongBinder);
            } catch (Exception e4) {
                throw new Exception(e4);
            } catch (k | RemoteException | NullPointerException e6) {
                C0869Zb a6 = C0862Yb.a(context);
                nVar.getClass();
                a6.b("ClientApiBroker.createNativeAdViewDelegate", e6);
                return null;
            }
        } else {
            M0 m02 = (M0) nVar.f3025v;
            try {
                C2574b bVar4 = new C2574b(context);
                C2574b bVar5 = new C2574b(nativeAdView);
                C2574b bVar6 = new C2574b(frameLayout);
                Q8 q82 = (Q8) ((S8) m02.d(context));
                Parcel R7 = q82.R();
                F5.e(R7, bVar4);
                F5.e(R7, bVar5);
                F5.e(R7, bVar6);
                R7.writeInt(250930000);
                Parcel L13 = q82.L1(R7, 1);
                IBinder readStrongBinder2 = L13.readStrongBinder();
                L13.recycle();
                if (readStrongBinder2 == null) {
                    return null;
                }
                IInterface queryLocalInterface3 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
                if (queryLocalInterface3 instanceof P8) {
                    n8 = (P8) queryLocalInterface3;
                } else {
                    n8 = new N8(readStrongBinder2);
                }
                return n8;
            } catch (RemoteException e7) {
                e = e7;
                j.j("Could not create remote NativeAdViewDelegate.", e);
                return null;
            } catch (C2575c e8) {
                e = e8;
                j.j("Could not create remote NativeAdViewDelegate.", e);
                return null;
            }
        }
    }
}
