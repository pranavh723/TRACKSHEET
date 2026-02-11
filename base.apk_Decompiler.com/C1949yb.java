package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.webkit.JsPromptResult;

/* renamed from: com.google.android.gms.internal.ads.yb  reason: case insensitive filesystem */
public final class C1949yb implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f17759a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f17760b;

    public /* synthetic */ C1949yb(int i6, Object obj) {
        this.f17759a = i6;
        this.f17760b = obj;
    }

    public final void onClick(DialogInterface dialogInterface, int i6) {
        switch (this.f17759a) {
            case 0:
                ((C1993zb) this.f17760b).r("User canceled the download.");
                return;
            default:
                ((JsPromptResult) this.f17760b).cancel();
                return;
        }
    }
}
