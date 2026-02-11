package B2;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C2132x;
import f2.i;
import f2.j;
import i2.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import m2.b;

public final class I0 extends C2132x implements K {

    /* renamed from: r  reason: collision with root package name */
    public final Z1 f761r;

    /* renamed from: s  reason: collision with root package name */
    public Boolean f762s;

    /* renamed from: t  reason: collision with root package name */
    public String f763t = null;

    public I0(Z1 z12) {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
        y.h(z12);
        this.f761r = z12;
    }

    public final void C1(long j, String str, String str2, String str3) {
        String str4 = str2;
        String str5 = str3;
        L1(new C0(this, str4, str5, str, j));
    }

    public final void C3(h2 h2Var) {
        y.e(h2Var.f1142r);
        y.h(h2Var.f1130J);
        O(new B0(this, h2Var, 5, false));
    }

    public final void E3(h2 h2Var, Bundle bundle) {
        R(h2Var);
        String str = h2Var.f1142r;
        y.h(str);
        L1(new H0(this, bundle, str, h2Var));
    }

    public final List K3(String str, String str2, h2 h2Var) {
        R(h2Var);
        String str3 = h2Var.f1142r;
        y.h(str3);
        Z1 z12 = this.f761r;
        try {
            return (List) z12.c().y(new E0(this, str3, str, str2, 2)).get();
        } catch (InterruptedException | ExecutionException e4) {
            z12.a().f910x.g("Failed to get conditional user properties", e4);
            return Collections.EMPTY_LIST;
        }
    }

    public final void L1(Runnable runnable) {
        Z1 z12 = this.f761r;
        if (z12.c().x()) {
            runnable.run();
        } else {
            z12.c().A(runnable);
        }
    }

    public final byte[] L3(C0081x xVar, String str) {
        y.e(str);
        y.h(xVar);
        q1(str, true);
        Z1 z12 = this.f761r;
        Z a6 = z12.a();
        C0088z0 z0Var = z12.f924C;
        T t4 = z0Var.f1391A;
        String str2 = xVar.f1377r;
        a6.E.g("Log and bundle. event", t4.a(str2));
        z12.e().getClass();
        long nanoTime = System.nanoTime() / 1000000;
        try {
            byte[] bArr = (byte[]) z12.c().z(new C0062q0(this, xVar, str)).get();
            if (bArr == null) {
                z12.a().f910x.g("Log and bundle returned null. appId", Z.z(str));
                bArr = new byte[0];
            }
            z12.e().getClass();
            z12.a().E.i("Log and bundle processed. event, size, time_ms", z0Var.f1391A.a(str2), Integer.valueOf(bArr.length), Long.valueOf((System.nanoTime() / 1000000) - nanoTime));
            return bArr;
        } catch (InterruptedException e4) {
            e = e4;
            Z a7 = z12.a();
            a7.f910x.i("Failed to log and bundle. appId, event, error", Z.z(str), z0Var.f1391A.a(str2), e);
            return null;
        } catch (ExecutionException e6) {
            e = e6;
            Z a72 = z12.a();
            a72.f910x.i("Failed to log and bundle. appId, event, error", Z.z(str), z0Var.f1391A.a(str2), e);
            return null;
        }
    }

    /* JADX WARNING: type inference failed for: r2v0 */
    /* JADX WARNING: type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARNING: type inference failed for: r2v2 */
    /* JADX WARNING: type inference failed for: r2v12, types: [B2.O] */
    /* JADX WARNING: type inference failed for: r2v14 */
    /* JADX WARNING: type inference failed for: r2v17, types: [B2.M] */
    /* JADX WARNING: type inference failed for: r2v19 */
    /* JADX WARNING: type inference failed for: r2v22 */
    /* JADX WARNING: type inference failed for: r2v23 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean N(int r11, android.os.Parcel r12, android.os.Parcel r13) {
        /*
            r10 = this;
            B2.Z1 r1 = r10.f761r
            r2 = 0
            r0 = 0
            r3 = 1
            switch(r11) {
                case 1: goto L_0x03a0;
                case 2: goto L_0x0385;
                case 3: goto L_0x0008;
                case 4: goto L_0x0372;
                case 5: goto L_0x034a;
                case 6: goto L_0x0337;
                case 7: goto L_0x02bf;
                case 8: goto L_0x0008;
                case 9: goto L_0x02a4;
                case 10: goto L_0x0289;
                case 11: goto L_0x0273;
                case 12: goto L_0x0259;
                case 13: goto L_0x022b;
                case 14: goto L_0x0204;
                case 15: goto L_0x01e1;
                case 16: goto L_0x01c3;
                case 17: goto L_0x01a9;
                case 18: goto L_0x0197;
                case 19: goto L_0x017d;
                case 20: goto L_0x016b;
                case 21: goto L_0x014c;
                case 22: goto L_0x0008;
                case 23: goto L_0x0008;
                case 24: goto L_0x00c3;
                case 25: goto L_0x00b1;
                case 26: goto L_0x009f;
                case 27: goto L_0x008d;
                case 28: goto L_0x0008;
                case 29: goto L_0x0058;
                case 30: goto L_0x003e;
                case 31: goto L_0x0009;
                default: goto L_0x0008;
            }
        L_0x0008:
            return r0
        L_0x0009:
            android.os.Parcelable$Creator<B2.h2> r11 = B2.h2.CREATOR
            android.os.Parcelable r11 = com.google.android.gms.internal.measurement.C2137y.a(r12, r11)
            B2.h2 r11 = (B2.h2) r11
            android.os.Parcelable$Creator r0 = android.os.Bundle.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.measurement.C2137y.a(r12, r0)
            android.os.Bundle r0 = (android.os.Bundle) r0
            android.os.IBinder r1 = r12.readStrongBinder()
            if (r1 != 0) goto L_0x0020
            goto L_0x0034
        L_0x0020:
            java.lang.String r2 = "com.google.android.gms.measurement.internal.ITriggerUrisCallback"
            android.os.IInterface r4 = r1.queryLocalInterface(r2)
            boolean r5 = r4 instanceof B2.M
            if (r5 == 0) goto L_0x002e
            r2 = r4
            B2.M r2 = (B2.M) r2
            goto L_0x0034
        L_0x002e:
            B2.L r4 = new B2.L
            r4.<init>(r1, r2, r3)
            r2 = r4
        L_0x0034:
            com.google.android.gms.internal.measurement.C2137y.d(r12)
            r10.i2(r11, r0, r2)
            r13.writeNoException()
            return r3
        L_0x003e:
            android.os.Parcelable$Creator<B2.h2> r11 = B2.h2.CREATOR
            android.os.Parcelable r11 = com.google.android.gms.internal.measurement.C2137y.a(r12, r11)
            B2.h2 r11 = (B2.h2) r11
            android.os.Parcelable$Creator<B2.d> r0 = B2.C0022d.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.measurement.C2137y.a(r12, r0)
            B2.d r0 = (B2.C0022d) r0
            com.google.android.gms.internal.measurement.C2137y.d(r12)
            r10.g3(r11, r0)
            r13.writeNoException()
            return r3
        L_0x0058:
            android.os.Parcelable$Creator<B2.h2> r11 = B2.h2.CREATOR
            android.os.Parcelable r11 = com.google.android.gms.internal.measurement.C2137y.a(r12, r11)
            B2.h2 r11 = (B2.h2) r11
            android.os.Parcelable$Creator<B2.S1> r0 = B2.S1.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.measurement.C2137y.a(r12, r0)
            B2.S1 r0 = (B2.S1) r0
            android.os.IBinder r1 = r12.readStrongBinder()
            if (r1 != 0) goto L_0x006f
            goto L_0x0083
        L_0x006f:
            java.lang.String r2 = "com.google.android.gms.measurement.internal.IUploadBatchesCallback"
            android.os.IInterface r4 = r1.queryLocalInterface(r2)
            boolean r5 = r4 instanceof B2.O
            if (r5 == 0) goto L_0x007d
            r2 = r4
            B2.O r2 = (B2.O) r2
            goto L_0x0083
        L_0x007d:
            B2.N r4 = new B2.N
            r4.<init>(r1, r2, r3)
            r2 = r4
        L_0x0083:
            com.google.android.gms.internal.measurement.C2137y.d(r12)
            r10.o2(r11, r0, r2)
            r13.writeNoException()
            return r3
        L_0x008d:
            android.os.Parcelable$Creator<B2.h2> r11 = B2.h2.CREATOR
            android.os.Parcelable r11 = com.google.android.gms.internal.measurement.C2137y.a(r12, r11)
            B2.h2 r11 = (B2.h2) r11
            com.google.android.gms.internal.measurement.C2137y.d(r12)
            r10.b2(r11)
            r13.writeNoException()
            return r3
        L_0x009f:
            android.os.Parcelable$Creator<B2.h2> r11 = B2.h2.CREATOR
            android.os.Parcelable r11 = com.google.android.gms.internal.measurement.C2137y.a(r12, r11)
            B2.h2 r11 = (B2.h2) r11
            com.google.android.gms.internal.measurement.C2137y.d(r12)
            r10.C3(r11)
            r13.writeNoException()
            return r3
        L_0x00b1:
            android.os.Parcelable$Creator<B2.h2> r11 = B2.h2.CREATOR
            android.os.Parcelable r11 = com.google.android.gms.internal.measurement.C2137y.a(r12, r11)
            B2.h2 r11 = (B2.h2) r11
            com.google.android.gms.internal.measurement.C2137y.d(r12)
            r10.p0(r11)
            r13.writeNoException()
            return r3
        L_0x00c3:
            android.os.Parcelable$Creator<B2.h2> r11 = B2.h2.CREATOR
            android.os.Parcelable r11 = com.google.android.gms.internal.measurement.C2137y.a(r12, r11)
            B2.h2 r11 = (B2.h2) r11
            android.os.Parcelable$Creator r4 = android.os.Bundle.CREATOR
            android.os.Parcelable r4 = com.google.android.gms.internal.measurement.C2137y.a(r12, r4)
            android.os.Bundle r4 = (android.os.Bundle) r4
            com.google.android.gms.internal.measurement.C2137y.d(r12)
            r10.R(r11)
            java.lang.String r12 = r11.f1142r
            i2.y.h(r12)
            B2.h r5 = r1.d0()
            B2.G r6 = B2.H.f691Y0
            boolean r2 = r5.B(r2, r6)
            java.lang.String r5 = "Failed to get trigger URIs. appId"
            if (r2 == 0) goto L_0x011b
            B2.v0 r2 = r1.c()
            B2.F0 r6 = new B2.F0
            r6.<init>(r10, r11, r4, r0)
            B2.t0 r11 = r2.z(r6)
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ TimeoutException -> 0x0109, InterruptedException -> 0x0107, ExecutionException -> 0x0104 }
            r6 = 10000(0x2710, double:4.9407E-320)
            java.lang.Object r11 = r11.get(r6, r0)     // Catch:{ TimeoutException -> 0x0109, InterruptedException -> 0x0107, ExecutionException -> 0x0104 }
            java.util.List r11 = (java.util.List) r11     // Catch:{ TimeoutException -> 0x0109, InterruptedException -> 0x0107, ExecutionException -> 0x0104 }
            goto L_0x0143
        L_0x0104:
            r0 = move-exception
        L_0x0105:
            r11 = r0
            goto L_0x010b
        L_0x0107:
            r0 = move-exception
            goto L_0x0105
        L_0x0109:
            r0 = move-exception
            goto L_0x0105
        L_0x010b:
            B2.Z r0 = r1.a()
            B2.Y r12 = B2.Z.z(r12)
            B2.X r0 = r0.f910x
            r0.h(r12, r11, r5)
            java.util.List r11 = java.util.Collections.EMPTY_LIST
            goto L_0x0143
        L_0x011b:
            B2.v0 r0 = r1.c()
            B2.F0 r2 = new B2.F0
            r2.<init>(r10, r11, r4, r3)
            B2.t0 r11 = r0.y(r2)
            java.lang.Object r11 = r11.get()     // Catch:{ InterruptedException -> 0x0132, ExecutionException -> 0x012f }
            java.util.List r11 = (java.util.List) r11     // Catch:{ InterruptedException -> 0x0132, ExecutionException -> 0x012f }
            goto L_0x0143
        L_0x012f:
            r0 = move-exception
        L_0x0130:
            r11 = r0
            goto L_0x0134
        L_0x0132:
            r0 = move-exception
            goto L_0x0130
        L_0x0134:
            B2.Z r0 = r1.a()
            B2.Y r12 = B2.Z.z(r12)
            B2.X r0 = r0.f910x
            r0.h(r12, r11, r5)
            java.util.List r11 = java.util.Collections.EMPTY_LIST
        L_0x0143:
            r13.writeNoException()
            r13.writeTypedList(r11)
            r4 = r10
            goto L_0x0336
        L_0x014c:
            android.os.Parcelable$Creator<B2.h2> r11 = B2.h2.CREATOR
            android.os.Parcelable r11 = com.google.android.gms.internal.measurement.C2137y.a(r12, r11)
            B2.h2 r11 = (B2.h2) r11
            com.google.android.gms.internal.measurement.C2137y.d(r12)
            B2.j r11 = r10.y2(r11)
            r13.writeNoException()
            if (r11 != 0) goto L_0x0164
            r13.writeInt(r0)
            return r3
        L_0x0164:
            r13.writeInt(r3)
            r11.writeToParcel(r13, r3)
            return r3
        L_0x016b:
            android.os.Parcelable$Creator<B2.h2> r11 = B2.h2.CREATOR
            android.os.Parcelable r11 = com.google.android.gms.internal.measurement.C2137y.a(r12, r11)
            B2.h2 r11 = (B2.h2) r11
            com.google.android.gms.internal.measurement.C2137y.d(r12)
            r10.t3(r11)
            r13.writeNoException()
            return r3
        L_0x017d:
            android.os.Parcelable$Creator r11 = android.os.Bundle.CREATOR
            android.os.Parcelable r11 = com.google.android.gms.internal.measurement.C2137y.a(r12, r11)
            android.os.Bundle r11 = (android.os.Bundle) r11
            android.os.Parcelable$Creator<B2.h2> r0 = B2.h2.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.measurement.C2137y.a(r12, r0)
            B2.h2 r0 = (B2.h2) r0
            com.google.android.gms.internal.measurement.C2137y.d(r12)
            r10.E3(r0, r11)
            r13.writeNoException()
            return r3
        L_0x0197:
            android.os.Parcelable$Creator<B2.h2> r11 = B2.h2.CREATOR
            android.os.Parcelable r11 = com.google.android.gms.internal.measurement.C2137y.a(r12, r11)
            B2.h2 r11 = (B2.h2) r11
            com.google.android.gms.internal.measurement.C2137y.d(r12)
            r10.W1(r11)
            r13.writeNoException()
            return r3
        L_0x01a9:
            java.lang.String r11 = r12.readString()
            java.lang.String r0 = r12.readString()
            java.lang.String r1 = r12.readString()
            com.google.android.gms.internal.measurement.C2137y.d(r12)
            java.util.List r11 = r10.z2(r11, r0, r1)
            r13.writeNoException()
            r13.writeTypedList(r11)
            return r3
        L_0x01c3:
            java.lang.String r11 = r12.readString()
            java.lang.String r0 = r12.readString()
            android.os.Parcelable$Creator<B2.h2> r1 = B2.h2.CREATOR
            android.os.Parcelable r1 = com.google.android.gms.internal.measurement.C2137y.a(r12, r1)
            B2.h2 r1 = (B2.h2) r1
            com.google.android.gms.internal.measurement.C2137y.d(r12)
            java.util.List r11 = r10.K3(r11, r0, r1)
            r13.writeNoException()
            r13.writeTypedList(r11)
            return r3
        L_0x01e1:
            java.lang.String r11 = r12.readString()
            java.lang.String r1 = r12.readString()
            java.lang.String r2 = r12.readString()
            java.lang.ClassLoader r4 = com.google.android.gms.internal.measurement.C2137y.f18635a
            int r4 = r12.readInt()
            if (r4 == 0) goto L_0x01f6
            r0 = r3
        L_0x01f6:
            com.google.android.gms.internal.measurement.C2137y.d(r12)
            java.util.List r11 = r10.z0(r11, r1, r2, r0)
            r13.writeNoException()
            r13.writeTypedList(r11)
            return r3
        L_0x0204:
            java.lang.String r11 = r12.readString()
            java.lang.String r1 = r12.readString()
            java.lang.ClassLoader r2 = com.google.android.gms.internal.measurement.C2137y.f18635a
            int r2 = r12.readInt()
            if (r2 == 0) goto L_0x0215
            r0 = r3
        L_0x0215:
            android.os.Parcelable$Creator<B2.h2> r2 = B2.h2.CREATOR
            android.os.Parcelable r2 = com.google.android.gms.internal.measurement.C2137y.a(r12, r2)
            B2.h2 r2 = (B2.h2) r2
            com.google.android.gms.internal.measurement.C2137y.d(r12)
            java.util.List r11 = r10.O0(r11, r1, r0, r2)
            r13.writeNoException()
            r13.writeTypedList(r11)
            return r3
        L_0x022b:
            android.os.Parcelable$Creator<B2.f> r11 = B2.C0028f.CREATOR
            android.os.Parcelable r11 = com.google.android.gms.internal.measurement.C2137y.a(r12, r11)
            B2.f r11 = (B2.C0028f) r11
            com.google.android.gms.internal.measurement.C2137y.d(r12)
            i2.y.h(r11)
            B2.c2 r12 = r11.f1032t
            i2.y.h(r12)
            java.lang.String r12 = r11.f1030r
            i2.y.e(r12)
            java.lang.String r12 = r11.f1030r
            r10.q1(r12, r3)
            B2.f r12 = new B2.f
            r12.<init>(r11)
            B2.p r11 = new B2.p
            r11.<init>((B2.I0) r10, (B2.C0028f) r12)
            r10.L1(r11)
            r13.writeNoException()
            return r3
        L_0x0259:
            android.os.Parcelable$Creator<B2.f> r11 = B2.C0028f.CREATOR
            android.os.Parcelable r11 = com.google.android.gms.internal.measurement.C2137y.a(r12, r11)
            B2.f r11 = (B2.C0028f) r11
            android.os.Parcelable$Creator<B2.h2> r0 = B2.h2.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.measurement.C2137y.a(r12, r0)
            B2.h2 r0 = (B2.h2) r0
            com.google.android.gms.internal.measurement.C2137y.d(r12)
            r10.n2(r11, r0)
            r13.writeNoException()
            return r3
        L_0x0273:
            android.os.Parcelable$Creator<B2.h2> r11 = B2.h2.CREATOR
            android.os.Parcelable r11 = com.google.android.gms.internal.measurement.C2137y.a(r12, r11)
            B2.h2 r11 = (B2.h2) r11
            com.google.android.gms.internal.measurement.C2137y.d(r12)
            java.lang.String r11 = r10.z3(r11)
            r13.writeNoException()
            r13.writeString(r11)
            return r3
        L_0x0289:
            long r5 = r12.readLong()
            java.lang.String r7 = r12.readString()
            java.lang.String r8 = r12.readString()
            java.lang.String r9 = r12.readString()
            com.google.android.gms.internal.measurement.C2137y.d(r12)
            r4 = r10
            r4.C1(r5, r7, r8, r9)
            r13.writeNoException()
            return r3
        L_0x02a4:
            r4 = r10
            android.os.Parcelable$Creator<B2.x> r11 = B2.C0081x.CREATOR
            android.os.Parcelable r11 = com.google.android.gms.internal.measurement.C2137y.a(r12, r11)
            B2.x r11 = (B2.C0081x) r11
            java.lang.String r0 = r12.readString()
            com.google.android.gms.internal.measurement.C2137y.d(r12)
            byte[] r11 = r10.L3(r11, r0)
            r13.writeNoException()
            r13.writeByteArray(r11)
            return r3
        L_0x02bf:
            r4 = r10
            android.os.Parcelable$Creator<B2.h2> r11 = B2.h2.CREATOR
            android.os.Parcelable r11 = com.google.android.gms.internal.measurement.C2137y.a(r12, r11)
            B2.h2 r11 = (B2.h2) r11
            int r5 = r12.readInt()
            if (r5 == 0) goto L_0x02cf
            r0 = r3
        L_0x02cf:
            com.google.android.gms.internal.measurement.C2137y.d(r12)
            r10.R(r11)
            java.lang.String r11 = r11.f1142r
            i2.y.h(r11)
            B2.v0 r12 = r1.c()
            B2.A0 r5 = new B2.A0
            r5.<init>((B2.I0) r10, (java.lang.String) r11)
            B2.t0 r12 = r12.y(r5)
            java.lang.Object r12 = r12.get()     // Catch:{ InterruptedException -> 0x0314, ExecutionException -> 0x0311 }
            java.util.List r12 = (java.util.List) r12     // Catch:{ InterruptedException -> 0x0314, ExecutionException -> 0x0311 }
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch:{ InterruptedException -> 0x0314, ExecutionException -> 0x0311 }
            int r6 = r12.size()     // Catch:{ InterruptedException -> 0x0314, ExecutionException -> 0x0311 }
            r5.<init>(r6)     // Catch:{ InterruptedException -> 0x0314, ExecutionException -> 0x0311 }
            java.util.Iterator r12 = r12.iterator()     // Catch:{ InterruptedException -> 0x0314, ExecutionException -> 0x0311 }
        L_0x02fa:
            boolean r6 = r12.hasNext()     // Catch:{ InterruptedException -> 0x0314, ExecutionException -> 0x0311 }
            if (r6 == 0) goto L_0x031f
            java.lang.Object r6 = r12.next()     // Catch:{ InterruptedException -> 0x0314, ExecutionException -> 0x0311 }
            B2.d2 r6 = (B2.d2) r6     // Catch:{ InterruptedException -> 0x0314, ExecutionException -> 0x0311 }
            if (r0 != 0) goto L_0x0316
            java.lang.String r7 = r6.f1021c     // Catch:{ InterruptedException -> 0x0314, ExecutionException -> 0x0311 }
            boolean r7 = B2.f2.O(r7)     // Catch:{ InterruptedException -> 0x0314, ExecutionException -> 0x0311 }
            if (r7 != 0) goto L_0x02fa
            goto L_0x0316
        L_0x0311:
            r0 = move-exception
        L_0x0312:
            r12 = r0
            goto L_0x0321
        L_0x0314:
            r0 = move-exception
            goto L_0x0312
        L_0x0316:
            B2.c2 r7 = new B2.c2     // Catch:{ InterruptedException -> 0x0314, ExecutionException -> 0x0311 }
            r7.<init>(r6)     // Catch:{ InterruptedException -> 0x0314, ExecutionException -> 0x0311 }
            r5.add(r7)     // Catch:{ InterruptedException -> 0x0314, ExecutionException -> 0x0311 }
            goto L_0x02fa
        L_0x031f:
            r2 = r5
            goto L_0x0330
        L_0x0321:
            B2.Z r0 = r1.a()
            B2.Y r11 = B2.Z.z(r11)
            java.lang.String r1 = "Failed to get user properties. appId"
            B2.X r0 = r0.f910x
            r0.h(r11, r12, r1)
        L_0x0330:
            r13.writeNoException()
            r13.writeTypedList(r2)
        L_0x0336:
            return r3
        L_0x0337:
            r4 = r10
            android.os.Parcelable$Creator<B2.h2> r11 = B2.h2.CREATOR
            android.os.Parcelable r11 = com.google.android.gms.internal.measurement.C2137y.a(r12, r11)
            B2.h2 r11 = (B2.h2) r11
            com.google.android.gms.internal.measurement.C2137y.d(r12)
            r10.n3(r11)
            r13.writeNoException()
            return r3
        L_0x034a:
            r4 = r10
            android.os.Parcelable$Creator<B2.x> r11 = B2.C0081x.CREATOR
            android.os.Parcelable r11 = com.google.android.gms.internal.measurement.C2137y.a(r12, r11)
            B2.x r11 = (B2.C0081x) r11
            java.lang.String r0 = r12.readString()
            r12.readString()
            com.google.android.gms.internal.measurement.C2137y.d(r12)
            i2.y.h(r11)
            i2.y.e(r0)
            r10.q1(r0, r3)
            B2.D0 r12 = new B2.D0
            r12.<init>((B2.I0) r10, (B2.C0081x) r11, (java.lang.String) r0)
            r10.L1(r12)
            r13.writeNoException()
            return r3
        L_0x0372:
            r4 = r10
            android.os.Parcelable$Creator<B2.h2> r11 = B2.h2.CREATOR
            android.os.Parcelable r11 = com.google.android.gms.internal.measurement.C2137y.a(r12, r11)
            B2.h2 r11 = (B2.h2) r11
            com.google.android.gms.internal.measurement.C2137y.d(r12)
            r10.n1(r11)
            r13.writeNoException()
            return r3
        L_0x0385:
            r4 = r10
            android.os.Parcelable$Creator<B2.c2> r11 = B2.c2.CREATOR
            android.os.Parcelable r11 = com.google.android.gms.internal.measurement.C2137y.a(r12, r11)
            B2.c2 r11 = (B2.c2) r11
            android.os.Parcelable$Creator<B2.h2> r0 = B2.h2.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.measurement.C2137y.a(r12, r0)
            B2.h2 r0 = (B2.h2) r0
            com.google.android.gms.internal.measurement.C2137y.d(r12)
            r10.w2(r11, r0)
            r13.writeNoException()
            return r3
        L_0x03a0:
            r4 = r10
            android.os.Parcelable$Creator<B2.x> r11 = B2.C0081x.CREATOR
            android.os.Parcelable r11 = com.google.android.gms.internal.measurement.C2137y.a(r12, r11)
            B2.x r11 = (B2.C0081x) r11
            android.os.Parcelable$Creator<B2.h2> r0 = B2.h2.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.measurement.C2137y.a(r12, r0)
            B2.h2 r0 = (B2.h2) r0
            com.google.android.gms.internal.measurement.C2137y.d(r12)
            r10.f2(r11, r0)
            r13.writeNoException()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.I0.N(int, android.os.Parcel, android.os.Parcel):boolean");
    }

    public final void O(Runnable runnable) {
        Z1 z12 = this.f761r;
        if (z12.c().x()) {
            runnable.run();
        } else {
            z12.c().C(runnable);
        }
    }

    public final List O0(String str, String str2, boolean z3, h2 h2Var) {
        R(h2Var);
        String str3 = h2Var.f1142r;
        y.h(str3);
        Z1 z12 = this.f761r;
        try {
            List<d2> list = (List) z12.c().y(new E0(this, str3, str, str2, 0)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (d2 d2Var : list) {
                if (!z3) {
                    if (!f2.O(d2Var.f1021c)) {
                    }
                }
                arrayList.add(new c2(d2Var));
            }
            return arrayList;
        } catch (InterruptedException e4) {
            e = e4;
            Object obj = e;
            Z a6 = z12.a();
            a6.f910x.h(Z.z(str3), obj, "Failed to query user properties. appId");
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e6) {
            e = e6;
            Object obj2 = e;
            Z a62 = z12.a();
            a62.f910x.h(Z.z(str3), obj2, "Failed to query user properties. appId");
            return Collections.EMPTY_LIST;
        }
    }

    public final void R(h2 h2Var) {
        y.h(h2Var);
        String str = h2Var.f1142r;
        y.e(str);
        q1(str, false);
        this.f761r.j0().v(h2Var.f1143s);
    }

    public final void W1(h2 h2Var) {
        String str = h2Var.f1142r;
        y.e(str);
        q1(str, false);
        L1(new B0(this, h2Var, 3));
    }

    public final void b2(h2 h2Var) {
        R(h2Var);
        L1(new B0(this, h2Var, 1));
    }

    public final void f2(C0081x xVar, h2 h2Var) {
        y.h(xVar);
        R(h2Var);
        L1(new D0(this, xVar, h2Var));
    }

    public final void g3(h2 h2Var, C0022d dVar) {
        R(h2Var);
        L1(new D0((Object) this, h2Var, (Object) dVar, 4));
    }

    public final void i2(h2 h2Var, Bundle bundle, M m6) {
        R(h2Var);
        String str = h2Var.f1142r;
        y.h(str);
        this.f761r.c().A(new G0((Object) this, (Object) h2Var, (Object) bundle, (Object) m6, (Object) str, 0));
    }

    public final void n1(h2 h2Var) {
        R(h2Var);
        L1(new B0(this, h2Var, 0));
    }

    public final void n2(C0028f fVar, h2 h2Var) {
        y.h(fVar);
        y.h(fVar.f1032t);
        R(h2Var);
        C0028f fVar2 = new C0028f(fVar);
        fVar2.f1030r = h2Var.f1142r;
        L1(new D0(this, fVar2, h2Var));
    }

    public final void n3(h2 h2Var) {
        R(h2Var);
        L1(new B0(this, h2Var, 2));
    }

    public final void o2(h2 h2Var, S1 s12, O o6) {
        R(h2Var);
        String str = h2Var.f1142r;
        y.h(str);
        this.f761r.c().A(new H0(this, str, s12, o6, 0));
    }

    public final void p0(h2 h2Var) {
        y.e(h2Var.f1142r);
        y.h(h2Var.f1130J);
        O(new B0(this, h2Var, 6, false));
    }

    public final void q1(String str, boolean z3) {
        boolean isEmpty = TextUtils.isEmpty(str);
        Z1 z12 = this.f761r;
        if (!isEmpty) {
            if (z3) {
                try {
                    if (this.f762s == null) {
                        boolean z6 = true;
                        if (!"com.google.android.gms".equals(this.f763t) && !b.j(z12.f924C.f1409r, Binder.getCallingUid())) {
                            if (!j.a(z12.f924C.f1409r).d(Binder.getCallingUid())) {
                                z6 = false;
                            }
                        }
                        this.f762s = Boolean.valueOf(z6);
                    }
                    if (this.f762s.booleanValue()) {
                        return;
                    }
                } catch (SecurityException e4) {
                    Z a6 = z12.a();
                    a6.f910x.g("Measurement Service called with invalid calling package. appId", Z.z(str));
                    throw e4;
                }
            }
            if (this.f763t == null) {
                Context context = z12.f924C.f1409r;
                int callingUid = Binder.getCallingUid();
                AtomicBoolean atomicBoolean = i.f19416a;
                if (b.n(callingUid, context, str)) {
                    this.f763t = str;
                }
            }
            if (!str.equals(this.f763t)) {
                throw new SecurityException("Unknown calling package name '" + str + "'.");
            }
            return;
        }
        z12.a().f910x.f("Measurement Service called without app package");
        throw new SecurityException("Measurement Service called without app package");
    }

    public final void t3(h2 h2Var) {
        y.e(h2Var.f1142r);
        y.h(h2Var.f1130J);
        O(new B0(this, h2Var, 4));
    }

    public final void w2(c2 c2Var, h2 h2Var) {
        y.h(c2Var);
        R(h2Var);
        L1(new D0(this, c2Var, h2Var));
    }

    public final C0040j y2(h2 h2Var) {
        R(h2Var);
        String str = h2Var.f1142r;
        y.e(str);
        Z1 z12 = this.f761r;
        try {
            return (C0040j) z12.c().z(new A0(this, h2Var)).get(10000, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e4) {
            Z a6 = z12.a();
            a6.f910x.h(Z.z(str), e4, "Failed to get consent. appId");
            return new C0040j((Bundle) null);
        }
    }

    public final List z0(String str, String str2, String str3, boolean z3) {
        q1(str, true);
        Z1 z12 = this.f761r;
        String str4 = str;
        try {
            List<d2> list = (List) z12.c().y(new E0(this, str4, str2, str3, 1)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (d2 d2Var : list) {
                if (!z3) {
                    if (!f2.O(d2Var.f1021c)) {
                    }
                }
                arrayList.add(new c2(d2Var));
            }
            return arrayList;
        } catch (InterruptedException e4) {
            e = e4;
            Object obj = e;
            Z a6 = z12.a();
            a6.f910x.h(Z.z(str4), obj, "Failed to get user properties as. appId");
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e6) {
            e = e6;
            Object obj2 = e;
            Z a62 = z12.a();
            a62.f910x.h(Z.z(str4), obj2, "Failed to get user properties as. appId");
            return Collections.EMPTY_LIST;
        }
    }

    public final List z2(String str, String str2, String str3) {
        q1(str, true);
        Z1 z12 = this.f761r;
        try {
            return (List) z12.c().y(new E0(this, str, str2, str3, 3)).get();
        } catch (InterruptedException | ExecutionException e4) {
            z12.a().f910x.g("Failed to get conditional user properties as", e4);
            return Collections.EMPTY_LIST;
        }
    }

    public final String z3(h2 h2Var) {
        R(h2Var);
        Z1 z12 = this.f761r;
        try {
            return (String) z12.c().y(new A0(z12, h2Var)).get(30000, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e4) {
            Z a6 = z12.a();
            a6.f910x.h(Z.z(h2Var.f1142r), e4, "Failed to get app instance id. appId");
            return null;
        }
    }
}
