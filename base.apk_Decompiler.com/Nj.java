package com.google.android.gms.internal.ads;

import P1.F;
import P1.u;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Looper;
import android.os.SystemClock;
import m2.C2399a;
import n.C2477s;

public final class Nj {

    /* renamed from: a  reason: collision with root package name */
    public final u f11129a;

    /* renamed from: b  reason: collision with root package name */
    public final C2399a f11130b;

    /* renamed from: c  reason: collision with root package name */
    public final C1838vw f11131c;

    public Nj(u uVar, C2399a aVar, C1838vw vwVar) {
        this.f11129a = uVar;
        this.f11130b = aVar;
        this.f11131c = vwVar;
    }

    public final Bitmap a(byte[] bArr, BitmapFactory.Options options) {
        C2399a aVar = this.f11130b;
        aVar.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z3 = false;
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        aVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        if (decodeByteArray != null) {
            long j = elapsedRealtime2 - elapsedRealtime;
            int width = decodeByteArray.getWidth();
            int height = decodeByteArray.getHeight();
            int allocationByteCount = decodeByteArray.getAllocationByteCount();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                z3 = true;
            }
            StringBuilder k5 = C2477s.k("Decoded image w: ", width, " h:", height, " bytes: ");
            k5.append(allocationByteCount);
            k5.append(" time: ");
            k5.append(j);
            k5.append(" on ui thread: ");
            k5.append(z3);
            F.m(k5.toString());
        }
        return decodeByteArray;
    }
}
