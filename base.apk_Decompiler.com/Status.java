package com.google.android.gms.common.api;

import V4.i;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.a;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.measurement.E1;
import f2.C2267b;
import io.flutter.Build;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import j2.C2371a;
import java.util.Arrays;
import n.C2477s;

public final class Status extends C2371a implements ReflectedParcelable {
    public static final Parcelable.Creator<Status> CREATOR = new a(18);

    /* renamed from: r  reason: collision with root package name */
    public final int f8685r;

    /* renamed from: s  reason: collision with root package name */
    public final String f8686s;

    /* renamed from: t  reason: collision with root package name */
    public final PendingIntent f8687t;

    /* renamed from: u  reason: collision with root package name */
    public final C2267b f8688u;

    public Status(int i6, String str, PendingIntent pendingIntent, C2267b bVar) {
        this.f8685r = i6;
        this.f8686s = str;
        this.f8687t = pendingIntent;
        this.f8688u = bVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0006, code lost:
        r4 = (com.google.android.gms.common.api.Status) r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof com.google.android.gms.common.api.Status
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            com.google.android.gms.common.api.Status r4 = (com.google.android.gms.common.api.Status) r4
            int r0 = r4.f8685r
            int r2 = r3.f8685r
            if (r2 != r0) goto L_0x002e
            java.lang.String r0 = r3.f8686s
            java.lang.String r2 = r4.f8686s
            boolean r0 = i2.y.l(r0, r2)
            if (r0 == 0) goto L_0x002e
            android.app.PendingIntent r0 = r3.f8687t
            android.app.PendingIntent r2 = r4.f8687t
            boolean r0 = i2.y.l(r0, r2)
            if (r0 == 0) goto L_0x002e
            f2.b r0 = r3.f8688u
            f2.b r4 = r4.f8688u
            boolean r4 = i2.y.l(r0, r4)
            if (r4 == 0) goto L_0x002e
            r4 = 1
            return r4
        L_0x002e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.Status.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f8685r), this.f8686s, this.f8687t, this.f8688u});
    }

    public final String toString() {
        i iVar = new i((Object) this);
        String str = this.f8686s;
        if (str == null) {
            int i6 = this.f8685r;
            switch (i6) {
                case FlutterRenderer.ViewportMetrics.unsetValue /*-1*/:
                    str = "SUCCESS_CACHE";
                    break;
                case 0:
                    str = "SUCCESS";
                    break;
                case 2:
                    str = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    str = "SERVICE_DISABLED";
                    break;
                case 4:
                    str = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    str = "INVALID_ACCOUNT";
                    break;
                case 6:
                    str = "RESOLUTION_REQUIRED";
                    break;
                case 7:
                    str = "NETWORK_ERROR";
                    break;
                case 8:
                    str = "INTERNAL_ERROR";
                    break;
                case 10:
                    str = "DEVELOPER_ERROR";
                    break;
                case 13:
                    str = "ERROR";
                    break;
                case 14:
                    str = "INTERRUPTED";
                    break;
                case 15:
                    str = "TIMEOUT";
                    break;
                case 16:
                    str = "CANCELED";
                    break;
                case 17:
                    str = "API_NOT_CONNECTED";
                    break;
                case 18:
                    str = "DEAD_CLIENT";
                    break;
                case 19:
                    str = "REMOTE_EXCEPTION";
                    break;
                case 20:
                    str = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case 21:
                    str = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case Build.API_LEVELS.API_22 /*22*/:
                    str = "RECONNECTION_TIMED_OUT";
                    break;
                default:
                    str = C2477s.c(i6, "unknown status code: ");
                    break;
            }
        }
        iVar.c("statusCode", str);
        iVar.c("resolution", this.f8687t);
        return iVar.toString();
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.V(parcel, 1, 4);
        parcel.writeInt(this.f8685r);
        E1.L(parcel, 2, this.f8686s);
        E1.K(parcel, 3, this.f8687t, i6);
        E1.K(parcel, 4, this.f8688u, i6);
        E1.T(parcel, R6);
    }
}
