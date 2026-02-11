package p2;

import E2.c;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.ads.D5;
import i2.y;
import java.lang.reflect.Field;
import n.C2477s;

/* renamed from: p2.b  reason: case insensitive filesystem */
public final class C2574b extends c implements C2573a {

    /* renamed from: s  reason: collision with root package name */
    public final Object f21126s;

    public C2574b(Object obj) {
        super("com.google.android.gms.dynamic.IObjectWrapper");
        this.f21126s = obj;
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [com.google.android.gms.internal.ads.D5, p2.a] */
    public static C2573a L1(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
        if (queryLocalInterface instanceof C2573a) {
            return (C2573a) queryLocalInterface;
        }
        return new D5(iBinder, "com.google.android.gms.dynamic.IObjectWrapper", 3);
    }

    public static Object j2(C2573a aVar) {
        if (aVar instanceof C2574b) {
            return ((C2574b) aVar).f21126s;
        }
        IBinder asBinder = aVar.asBinder();
        Field[] declaredFields = asBinder.getClass().getDeclaredFields();
        Field field = null;
        int i6 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i6++;
                field = field2;
            }
        }
        if (i6 == 1) {
            y.h(field);
            if (!field.isAccessible()) {
                field.setAccessible(true);
                try {
                    return field.get(asBinder);
                } catch (NullPointerException e4) {
                    throw new IllegalArgumentException("Binder object is null.", e4);
                } catch (IllegalAccessException e6) {
                    throw new IllegalArgumentException("Could not access the field in remoteBinder.", e6);
                }
            } else {
                throw new IllegalArgumentException("IObjectWrapper declared field not private!");
            }
        } else {
            throw new IllegalArgumentException(C2477s.c(declaredFields.length, "Unexpected number of IObjectWrapper declared fields: "));
        }
    }
}
