package com.google.android.gms.internal.ads;

import O1.d;
import android.content.DialogInterface;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;

/* renamed from: com.google.android.gms.internal.ads.Fe  reason: case insensitive filesystem */
public final class C0732Fe implements DialogInterface.OnCancelListener {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f9631r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Object f9632s;

    public /* synthetic */ C0732Fe(int i6, Object obj) {
        this.f9631r = i6;
        this.f9632s = obj;
    }

    public final void onCancel(DialogInterface dialogInterface) {
        switch (this.f9631r) {
            case 0:
                ((JsResult) this.f9632s).cancel();
                return;
            case 1:
                ((JsPromptResult) this.f9632s).cancel();
                return;
            default:
                d dVar = (d) this.f9632s;
                if (dVar != null) {
                    dVar.r();
                    return;
                }
                return;
        }
    }
}
