package M1;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.ads.E5;

/* renamed from: M1.v0  reason: case insensitive filesystem */
public abstract class C0169v0 extends E5 implements C0173x0 {
    public C0169v0() {
        super("com.google.android.gms.ads.internal.client.IVideoController");
    }

    public static C0173x0 c4(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoController");
        if (queryLocalInterface instanceof C0173x0) {
            return (C0173x0) queryLocalInterface;
        }
        return new C0167u0(iBinder);
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [android.os.IInterface] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b4(int r3, android.os.Parcel r4, android.os.Parcel r5) {
        /*
            r2 = this;
            switch(r3) {
                case 1: goto L_0x00aa;
                case 2: goto L_0x00a3;
                case 3: goto L_0x0095;
                case 4: goto L_0x0088;
                case 5: goto L_0x007d;
                case 6: goto L_0x0072;
                case 7: goto L_0x0067;
                case 8: goto L_0x0041;
                case 9: goto L_0x0035;
                case 10: goto L_0x0027;
                case 11: goto L_0x001b;
                case 12: goto L_0x000d;
                case 13: goto L_0x0005;
                default: goto L_0x0003;
            }
        L_0x0003:
            r3 = 0
            return r3
        L_0x0005:
            r2.n()
            r5.writeNoException()
            goto L_0x00b0
        L_0x000d:
            boolean r3 = r2.a()
            r5.writeNoException()
            java.lang.ClassLoader r4 = com.google.android.gms.internal.ads.F5.f9578a
            r5.writeInt(r3)
            goto L_0x00b0
        L_0x001b:
            M1.y0 r3 = r2.d()
            r5.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r5, r3)
            goto L_0x00b0
        L_0x0027:
            boolean r3 = r2.s()
            r5.writeNoException()
            java.lang.ClassLoader r4 = com.google.android.gms.internal.ads.F5.f9578a
            r5.writeInt(r3)
            goto L_0x00b0
        L_0x0035:
            float r3 = r2.b()
            r5.writeNoException()
            r5.writeFloat(r3)
            goto L_0x00b0
        L_0x0041:
            android.os.IBinder r3 = r4.readStrongBinder()
            if (r3 != 0) goto L_0x0049
            r3 = 0
            goto L_0x005d
        L_0x0049:
            java.lang.String r0 = "com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks"
            android.os.IInterface r0 = r3.queryLocalInterface(r0)
            boolean r1 = r0 instanceof M1.C0175y0
            if (r1 == 0) goto L_0x0057
            r3 = r0
            M1.y0 r3 = (M1.C0175y0) r3
            goto L_0x005d
        L_0x0057:
            M1.y0 r0 = new M1.y0
            r0.<init>(r3)
            r3 = r0
        L_0x005d:
            com.google.android.gms.internal.ads.F5.b(r4)
            r2.c3(r3)
            r5.writeNoException()
            goto L_0x00b0
        L_0x0067:
            float r3 = r2.c()
            r5.writeNoException()
            r5.writeFloat(r3)
            goto L_0x00b0
        L_0x0072:
            float r3 = r2.f()
            r5.writeNoException()
            r5.writeFloat(r3)
            goto L_0x00b0
        L_0x007d:
            int r3 = r2.g()
            r5.writeNoException()
            r5.writeInt(r3)
            goto L_0x00b0
        L_0x0088:
            boolean r3 = r2.o()
            r5.writeNoException()
            java.lang.ClassLoader r4 = com.google.android.gms.internal.ads.F5.f9578a
            r5.writeInt(r3)
            goto L_0x00b0
        L_0x0095:
            boolean r3 = com.google.android.gms.internal.ads.F5.f(r4)
            com.google.android.gms.internal.ads.F5.b(r4)
            r2.V(r3)
            r5.writeNoException()
            goto L_0x00b0
        L_0x00a3:
            r2.k()
            r5.writeNoException()
            goto L_0x00b0
        L_0x00aa:
            r2.l()
            r5.writeNoException()
        L_0x00b0:
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: M1.C0169v0.b4(int, android.os.Parcel, android.os.Parcel):boolean");
    }
}
