package M1;

import Q1.j;
import Q1.k;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.C0729Fb;
import com.google.android.gms.internal.ads.C0736Gb;
import com.google.android.gms.internal.ads.C0742Ha;
import com.google.android.gms.internal.ads.C0743Hb;
import com.google.android.gms.internal.ads.D5;
import p2.C2574b;

/* renamed from: M1.f  reason: case insensitive filesystem */
public final class C0137f extends C0157p {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f2977b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0742Ha f2978c;

    public C0137f(Context context, C0742Ha ha) {
        this.f2977b = context;
        this.f2978c = ha;
    }

    public final /* bridge */ /* synthetic */ Object a() {
        return null;
    }

    public final Object b(T t4) {
        return t4.d1(new C2574b(this.f2977b), this.f2978c, 250930000);
    }

    public final Object c() {
        Object obj;
        Context context = this.f2977b;
        C2574b bVar = new C2574b(context);
        try {
            IBinder b6 = j.b(context).b("com.google.android.gms.ads.DynamiteOfflineUtilsCreatorImpl");
            int i6 = C0736Gb.f9743r;
            if (b6 == null) {
                obj = null;
            } else {
                IInterface queryLocalInterface = b6.queryLocalInterface("com.google.android.gms.ads.internal.offline.IOfflineUtilsCreator");
                if (queryLocalInterface instanceof C0743Hb) {
                    obj = (C0743Hb) queryLocalInterface;
                } else {
                    obj = new D5(b6, "com.google.android.gms.ads.internal.offline.IOfflineUtilsCreator", 0);
                }
            }
            return ((C0729Fb) obj).F3(bVar, this.f2978c);
        } catch (Exception e4) {
            throw new Exception(e4);
        } catch (k | RemoteException | NullPointerException unused) {
            return null;
        }
    }
}
