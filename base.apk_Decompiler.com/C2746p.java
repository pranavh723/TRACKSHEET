package v0;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.MultiInstanceInvalidationService;
import n5.h;

/* renamed from: v0.p  reason: case insensitive filesystem */
public final class C2746p extends Binder implements C2736f {

    /* renamed from: s  reason: collision with root package name */
    public static final /* synthetic */ int f22051s = 0;

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ MultiInstanceInvalidationService f22052r;

    public C2746p(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f22052r = multiInstanceInvalidationService;
        attachInterface(this, C2736f.f22016p);
    }

    public final void G3(C2734d dVar, int i6) {
        h.e("callback", dVar);
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f22052r;
        synchronized (multiInstanceInvalidationService.f8371t) {
            multiInstanceInvalidationService.f8371t.unregister(dVar);
            String str = (String) multiInstanceInvalidationService.f8370s.remove(Integer.valueOf(i6));
        }
    }

    public final int X3(C2734d dVar, String str) {
        h.e("callback", dVar);
        int i6 = 0;
        if (str == null) {
            return 0;
        }
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f22052r;
        synchronized (multiInstanceInvalidationService.f8371t) {
            try {
                int i7 = multiInstanceInvalidationService.f8369r + 1;
                multiInstanceInvalidationService.f8369r = i7;
                if (multiInstanceInvalidationService.f8371t.register(dVar, Integer.valueOf(i7))) {
                    multiInstanceInvalidationService.f8370s.put(Integer.valueOf(i7), str);
                    i6 = i7;
                } else {
                    multiInstanceInvalidationService.f8369r--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i6;
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [v0.c, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v8, types: [v0.c, java.lang.Object] */
    public final boolean onTransact(int i6, Parcel parcel, Parcel parcel2, int i7) {
        String str = C2736f.f22016p;
        if (i6 >= 1 && i6 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i6 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        C2734d dVar = null;
        if (i6 == 1) {
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                Object queryLocalInterface = readStrongBinder.queryLocalInterface(C2734d.f22014o);
                if (queryLocalInterface == null || !(queryLocalInterface instanceof C2734d)) {
                    ? obj = new Object();
                    obj.f22013r = readStrongBinder;
                    dVar = obj;
                } else {
                    dVar = (C2734d) queryLocalInterface;
                }
            }
            int X32 = X3(dVar, parcel.readString());
            parcel2.writeNoException();
            parcel2.writeInt(X32);
            return true;
        } else if (i6 == 2) {
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                Object queryLocalInterface2 = readStrongBinder2.queryLocalInterface(C2734d.f22014o);
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof C2734d)) {
                    ? obj2 = new Object();
                    obj2.f22013r = readStrongBinder2;
                    dVar = obj2;
                } else {
                    dVar = (C2734d) queryLocalInterface2;
                }
            }
            G3(dVar, parcel.readInt());
            parcel2.writeNoException();
            return true;
        } else if (i6 != 3) {
            return super.onTransact(i6, parcel, parcel2, i7);
        } else {
            s3(parcel.readInt(), parcel.createStringArray());
            return true;
        }
    }

    public final void s3(int i6, String[] strArr) {
        h.e("tables", strArr);
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f22052r;
        synchronized (multiInstanceInvalidationService.f8371t) {
            String str = (String) multiInstanceInvalidationService.f8370s.get(Integer.valueOf(i6));
            if (str == null) {
                Log.w("ROOM", "Remote invalidation client ID not registered");
                return;
            }
            int beginBroadcast = multiInstanceInvalidationService.f8371t.beginBroadcast();
            int i7 = 0;
            while (i7 < beginBroadcast) {
                try {
                    Object broadcastCookie = multiInstanceInvalidationService.f8371t.getBroadcastCookie(i7);
                    h.c("null cannot be cast to non-null type kotlin.Int", broadcastCookie);
                    Integer num = (Integer) broadcastCookie;
                    int intValue = num.intValue();
                    String str2 = (String) multiInstanceInvalidationService.f8370s.get(num);
                    if (i6 != intValue && str.equals(str2)) {
                        try {
                            ((C2734d) multiInstanceInvalidationService.f8371t.getBroadcastItem(i7)).w1(strArr);
                        } catch (RemoteException e4) {
                            Log.w("ROOM", "Error invoking a remote callback", e4);
                        }
                    }
                    i7++;
                } catch (Throwable th) {
                    multiInstanceInvalidationService.f8371t.finishBroadcast();
                    throw th;
                }
            }
            multiInstanceInvalidationService.f8371t.finishBroadcast();
        }
    }

    public final IBinder asBinder() {
        return this;
    }
}
