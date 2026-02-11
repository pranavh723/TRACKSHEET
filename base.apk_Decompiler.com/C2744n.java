package v0;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import c5.C0686c;
import n5.h;
import x5.C2928s;
import x5.C2930u;
import x5.C2931v;

/* renamed from: v0.n  reason: case insensitive filesystem */
public final class C2744n extends Binder implements C2734d {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ C2745o f22040r;

    public C2744n(C2745o oVar) {
        this.f22040r = oVar;
        attachInterface(this, C2734d.f22014o);
    }

    public final boolean onTransact(int i6, Parcel parcel, Parcel parcel2, int i7) {
        String str = C2734d.f22014o;
        if (i6 >= 1 && i6 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i6 == 1598968902) {
            parcel2.writeString(str);
            return true;
        } else if (i6 != 1) {
            return super.onTransact(i6, parcel, parcel2, i7);
        } else {
            w1(parcel.createStringArray());
            return true;
        }
    }

    public final void w1(String[] strArr) {
        h.e("tables", strArr);
        C2745o oVar = this.f22040r;
        C2931v.p(oVar.f22044d, (C2928s) null, (C2930u) null, new C2743m(strArr, oVar, (C0686c) null), 3);
    }

    public final IBinder asBinder() {
        return this;
    }
}
