package com.google.android.gms.internal.ads;

import M1.r;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

public final /* synthetic */ class Mj implements Pt {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Nj f10838a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ double f10839b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f10840c;

    public /* synthetic */ Mj(Nj nj, double d6, boolean z3) {
        this.f10838a = nj;
        this.f10839b = d6;
        this.f10840c = z3;
    }

    public final Object apply(Object obj) {
        byte[] bArr = ((C1978z3) obj).f17935b;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDensity = (int) (this.f10839b * 160.0d);
        if (!this.f10840c) {
            options.inPreferredConfig = Bitmap.Config.RGB_565;
        }
        D7 d7 = H7.f9940R5;
        r rVar = r.f3035d;
        boolean booleanValue = ((Boolean) rVar.f3038c.a(d7)).booleanValue();
        Nj nj = this.f10838a;
        if (booleanValue) {
            options.inJustDecodeBounds = true;
            nj.a(bArr, options);
            options.inJustDecodeBounds = false;
            int i6 = options.outWidth * options.outHeight;
            if (i6 > 0) {
                options.inSampleSize = 1 << ((33 - Integer.numberOfLeadingZeros((i6 - 1) / ((Integer) rVar.f3038c.a(H7.S5)).intValue())) / 2);
            }
        }
        return nj.a(bArr, options);
    }
}
