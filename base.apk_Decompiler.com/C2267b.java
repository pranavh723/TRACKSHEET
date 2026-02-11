package f2;

import A.d;
import V4.i;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.a;
import com.google.android.gms.internal.measurement.E1;
import io.flutter.Build;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import io.flutter.plugins.firebase.crashlytics.Constants;
import j2.C2371a;
import java.util.Arrays;

/* renamed from: f2.b  reason: case insensitive filesystem */
public final class C2267b extends C2371a {
    public static final Parcelable.Creator<C2267b> CREATOR = new a(12);

    /* renamed from: v  reason: collision with root package name */
    public static final C2267b f19401v = new C2267b(0);

    /* renamed from: r  reason: collision with root package name */
    public final int f19402r;

    /* renamed from: s  reason: collision with root package name */
    public final int f19403s;

    /* renamed from: t  reason: collision with root package name */
    public final PendingIntent f19404t;

    /* renamed from: u  reason: collision with root package name */
    public final String f19405u;

    public C2267b(int i6, int i7, PendingIntent pendingIntent, String str) {
        this.f19402r = i6;
        this.f19403s = i7;
        this.f19404t = pendingIntent;
        this.f19405u = str;
    }

    public static String b(int i6) {
        if (i6 == 99) {
            return "UNFINISHED";
        }
        if (i6 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i6) {
            case FlutterRenderer.ViewportMetrics.unsetValue /*-1*/:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i6) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case Build.API_LEVELS.API_22 /*22*/:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case Build.API_LEVELS.API_23 /*23*/:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    case Build.API_LEVELS.API_25 /*25*/:
                        return "API_INSTALL_REQUIRED";
                    default:
                        return d.h(i6, "UNKNOWN_ERROR_CODE(", ")");
                }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (f2.C2267b) r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof f2.C2267b
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            f2.b r5 = (f2.C2267b) r5
            int r1 = r5.f19403s
            int r3 = r4.f19403s
            if (r3 != r1) goto L_0x0027
            android.app.PendingIntent r1 = r4.f19404t
            android.app.PendingIntent r3 = r5.f19404t
            boolean r1 = i2.y.l(r1, r3)
            if (r1 == 0) goto L_0x0027
            java.lang.String r1 = r4.f19405u
            java.lang.String r5 = r5.f19405u
            boolean r5 = i2.y.l(r1, r5)
            if (r5 == 0) goto L_0x0027
            return r0
        L_0x0027:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: f2.C2267b.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f19403s), this.f19404t, this.f19405u});
    }

    public final String toString() {
        i iVar = new i((Object) this);
        iVar.c("statusCode", b(this.f19403s));
        iVar.c("resolution", this.f19404t);
        iVar.c(Constants.MESSAGE, this.f19405u);
        return iVar.toString();
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.V(parcel, 1, 4);
        parcel.writeInt(this.f19402r);
        E1.V(parcel, 2, 4);
        parcel.writeInt(this.f19403s);
        E1.K(parcel, 3, this.f19404t, i6);
        E1.L(parcel, 4, this.f19405u);
        E1.T(parcel, R6);
    }

    public C2267b(int i6) {
        this(1, i6, (PendingIntent) null, (String) null);
    }

    public C2267b(int i6, PendingIntent pendingIntent) {
        this(1, i6, pendingIntent, (String) null);
    }
}
