package com.google.android.gms.internal.ads;

import Q1.j;
import S1.a;
import S1.e;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;

/* renamed from: com.google.android.gms.internal.ads.Ha  reason: case insensitive filesystem */
public final class C0742Ha extends E5 implements C0756Ja {
    public C0742Ha() {
        super("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [com.google.android.gms.internal.ads.Ja, com.google.android.gms.internal.ads.D5] */
    public static C0756Ja c4(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
        if (queryLocalInterface instanceof C0756Ja) {
            return (C0756Ja) queryLocalInterface;
        }
        return new D5(iBinder, "com.google.android.gms.ads.internal.mediation.client.IAdapterCreator", 0);
    }

    public final C1422mb C(String str) {
        try {
            return new C1641rb((RtbAdapter) Class.forName(str, false, C1554pb.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
        } catch (Throwable unused) {
            throw new RemoteException();
        }
    }

    public final C0770La E(String str) {
        try {
            Class<?> cls = Class.forName(str, false, C0742Ha.class.getClassLoader());
            if (e.class.isAssignableFrom(cls)) {
                return new C0854Xa((e) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
            }
            if (a.class.isAssignableFrom(cls)) {
                return new C0854Xa((a) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
            }
            j.i("Could not instantiate mediation adapter: " + str + " (not a valid adapter).");
            throw new RemoteException();
        } catch (Throwable th) {
            j.j("Could not instantiate mediation adapter: " + str + ". ", th);
        }
        throw new RemoteException();
    }

    public final boolean H(String str) {
        try {
            return a.class.isAssignableFrom(Class.forName(str, false, C0742Ha.class.getClassLoader()));
        } catch (Throwable unused) {
            j.i("Could not load custom event implementation class as Adapter: " + str + ", assuming old custom event implementation.");
            return false;
        }
    }

    public final boolean Z(String str) {
        try {
            return T1.a.class.isAssignableFrom(Class.forName(str, false, C0742Ha.class.getClassLoader()));
        } catch (Throwable unused) {
            j.i("Could not load custom event implementation class: " + str + ", trying Adapter implementation class.");
            return false;
        }
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 == 1) {
            String readString = parcel.readString();
            F5.b(parcel);
            C0770La E = E(readString);
            parcel2.writeNoException();
            F5.e(parcel2, E);
            return true;
        } else if (i6 == 2) {
            String readString2 = parcel.readString();
            F5.b(parcel);
            boolean Z5 = Z(readString2);
            parcel2.writeNoException();
            parcel2.writeInt(Z5 ? 1 : 0);
            return true;
        } else if (i6 == 3) {
            String readString3 = parcel.readString();
            F5.b(parcel);
            C1422mb C6 = C(readString3);
            parcel2.writeNoException();
            F5.e(parcel2, C6);
            return true;
        } else if (i6 != 4) {
            return false;
        } else {
            String readString4 = parcel.readString();
            F5.b(parcel);
            boolean H3 = H(readString4);
            parcel2.writeNoException();
            parcel2.writeInt(H3 ? 1 : 0);
            return true;
        }
    }
}
