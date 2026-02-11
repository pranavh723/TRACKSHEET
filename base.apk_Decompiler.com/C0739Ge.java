package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.webkit.JsResult;

/* renamed from: com.google.android.gms.internal.ads.Ge  reason: case insensitive filesystem */
public final class C0739Ge implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9744a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ JsResult f9745b;

    public /* synthetic */ C0739Ge(JsResult jsResult, int i6) {
        this.f9744a = i6;
        this.f9745b = jsResult;
    }

    public final void onClick(DialogInterface dialogInterface, int i6) {
        switch (this.f9744a) {
            case 0:
                this.f9745b.cancel();
                return;
            default:
                this.f9745b.confirm();
                return;
        }
    }
}
