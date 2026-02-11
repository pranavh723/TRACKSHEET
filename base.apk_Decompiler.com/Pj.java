package com.google.android.gms.internal.ads;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;

public final /* synthetic */ class Pj implements Pt {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f11400a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ double f11401b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f11402c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f11403d;

    public /* synthetic */ Pj(String str, double d6, int i6, int i7) {
        this.f11400a = str;
        this.f11401b = d6;
        this.f11402c = i6;
        this.f11403d = i7;
    }

    public final Object apply(Object obj) {
        return new B8(new BitmapDrawable(Resources.getSystem(), (Bitmap) obj), Uri.parse(this.f11400a), this.f11401b, this.f11402c, this.f11403d);
    }
}
