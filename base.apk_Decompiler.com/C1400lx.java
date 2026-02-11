package com.google.android.gms.internal.ads;

import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;
import n.C2477s;
import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.lx  reason: case insensitive filesystem */
public final class C1400lx {

    /* renamed from: c  reason: collision with root package name */
    public static final C1400lx f15138c = new C1400lx("TINK", 0);

    /* renamed from: d  reason: collision with root package name */
    public static final C1400lx f15139d = new C1400lx("CRUNCHY", 0);

    /* renamed from: e  reason: collision with root package name */
    public static final C1400lx f15140e = new C1400lx("NO_PREFIX", 0);

    /* renamed from: f  reason: collision with root package name */
    public static final C1400lx f15141f = new C1400lx("TINK", 1);

    /* renamed from: g  reason: collision with root package name */
    public static final C1400lx f15142g = new C1400lx("CRUNCHY", 1);

    /* renamed from: h  reason: collision with root package name */
    public static final C1400lx f15143h = new C1400lx("NO_PREFIX", 1);

    /* renamed from: i  reason: collision with root package name */
    public static final C1400lx f15144i = new C1400lx("TINK", 2);
    public static final C1400lx j = new C1400lx("NO_PREFIX", 2);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15145a;

    /* renamed from: b  reason: collision with root package name */
    public final String f15146b;

    public /* synthetic */ C1400lx(String str, int i6) {
        this.f15145a = i6;
        this.f15146b = str;
    }

    public static C1400lx a(C1128fn fnVar) {
        String str;
        String str2;
        fnVar.k(2);
        int v6 = fnVar.v();
        int i6 = v6 >> 1;
        int i7 = v6 & 1;
        int v7 = fnVar.v() >> 3;
        if (i6 == 4 || i6 == 5 || i6 == 7 || i6 == 8) {
            str = "dvhe";
        } else if (i6 == 9) {
            str = "dvav";
        } else if (i6 != 10) {
            return null;
        } else {
            str = "dav1";
        }
        int i8 = v7 | (i7 << 5);
        StringBuilder c2 = C2717e.c(str);
        String str3 = ".";
        if (i6 < 10) {
            str2 = ".0";
        } else {
            str2 = str3;
        }
        c2.append(str2);
        c2.append(i6);
        if (i8 < 10) {
            str3 = ".0";
        }
        c2.append(str3);
        c2.append(i8);
        return new C1400lx(c2.toString(), 3);
    }

    public static String f(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e4) {
                Log.e("PlayCore", "Unable to format ".concat(str2), e4);
                str2 = str2 + " [" + TextUtils.join(", ", objArr) + "]";
            }
        }
        return C2477s.e(str, " : ", str2);
    }

    public void b(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", f(this.f15146b, str, objArr));
        }
    }

    public void c(RemoteException remoteException, String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", f(this.f15146b, str, objArr), remoteException);
        }
    }

    public void d(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            Log.i("PlayCore", f(this.f15146b, str, objArr));
        }
    }

    public void e(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            Log.w("PlayCore", f(this.f15146b, str, objArr));
        }
    }

    public String toString() {
        switch (this.f15145a) {
            case 0:
                return this.f15146b;
            case 1:
                return this.f15146b;
            case 2:
                return this.f15146b;
            default:
                return super.toString();
        }
    }

    public C1400lx(String str) {
        this.f15145a = 4;
        int myUid = Process.myUid();
        int myPid = Process.myPid();
        this.f15146b = ("UID: [" + myUid + "]  PID: [" + myPid + "] ").concat(str);
    }
}
