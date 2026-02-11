package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* renamed from: com.google.android.gms.internal.ads.gz  reason: case insensitive filesystem */
public class C1184gz extends C1266iv {

    /* renamed from: s  reason: collision with root package name */
    public final int f14347s;

    public C1184gz() {
        this.f14347s = 1;
    }

    public static C1184gz a(int i6, IOException iOException) {
        int i7;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i7 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i7 = 1004;
        } else if (message == null || !J7.l(message).matches("cleartext.*not permitted.*")) {
            i7 = 2001;
        } else {
            i7 = 2007;
        }
        if (i7 == 2007) {
            return new C1184gz("Cleartext HTTP traffic not permitted. See https://developer.android.com/guide/topics/media/issues/cleartext-not-permitted", iOException, 2007, 1);
        }
        return new C1184gz(i7, i6, iOException);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1184gz(int i6, int i7, IOException iOException) {
        super(i6 == 2000 ? i7 != 1 ? 2000 : 2001 : i6, (Exception) iOException);
        this.f14347s = i7;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1184gz(String str, int i6, int i7) {
        super(str, i6 == 2000 ? i7 != 1 ? 2000 : 2001 : i6);
        this.f14347s = i7;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1184gz(String str, IOException iOException, int i6, int i7) {
        super(i6 == 2000 ? i7 != 1 ? 2000 : 2001 : i6, str, iOException);
        this.f14347s = i7;
    }
}
