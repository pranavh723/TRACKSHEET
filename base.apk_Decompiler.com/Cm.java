package com.google.android.gms.internal.ads;

import O1.d;
import android.content.DialogInterface;
import java.util.HashMap;

public final /* synthetic */ class Cm implements DialogInterface.OnCancelListener {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f9216r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Em f9217s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ d f9218t;

    public /* synthetic */ Cm(Em em, d dVar, int i6) {
        this.f9216r = i6;
        this.f9217s = em;
        this.f9218t = dVar;
    }

    public final void onCancel(DialogInterface dialogInterface) {
        switch (this.f9216r) {
            case 0:
                Em em = this.f9217s;
                em.f9530v.a(em.f9531w);
                HashMap hashMap = new HashMap();
                hashMap.put("dialog_action", "dismiss");
                em.g4(em.f9531w, "rtsdc", hashMap);
                d dVar = this.f9218t;
                if (dVar != null) {
                    dVar.r();
                    return;
                }
                return;
            default:
                Em em2 = this.f9217s;
                em2.f9530v.a(em2.f9531w);
                HashMap hashMap2 = new HashMap();
                hashMap2.put("dialog_action", "dismiss");
                em2.g4(em2.f9531w, "dialog_click", hashMap2);
                d dVar2 = this.f9218t;
                if (dVar2 != null) {
                    dVar2.r();
                    return;
                }
                return;
        }
    }
}
