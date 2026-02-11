package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

public final class KE extends ContentObserver {

    /* renamed from: a  reason: collision with root package name */
    public final ContentResolver f10535a;

    /* renamed from: b  reason: collision with root package name */
    public final Uri f10536b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0862Yb f10537c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public KE(C0862Yb yb, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.f10537c = yb;
        this.f10535a = contentResolver;
        this.f10536b = uri;
    }

    public final void onChange(boolean z3) {
        C0862Yb yb = this.f10537c;
        yb.i(IE.b((Context) yb.f12872r, (C1960ym) yb.f12880z, (C1262iq) yb.f12879y));
    }
}
