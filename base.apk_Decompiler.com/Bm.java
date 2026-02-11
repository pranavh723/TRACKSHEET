package com.google.android.gms.internal.ads;

import O1.d;
import android.content.DialogInterface;
import android.webkit.JsPromptResult;
import android.widget.EditText;
import java.util.HashMap;

public final /* synthetic */ class Bm implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9004a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f9005b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f9006c;

    public /* synthetic */ Bm(int i6, Object obj, Object obj2) {
        this.f9004a = i6;
        this.f9005b = obj;
        this.f9006c = obj2;
    }

    public final void onClick(DialogInterface dialogInterface, int i6) {
        switch (this.f9004a) {
            case 0:
                Em em = (Em) this.f9005b;
                em.f9530v.a(em.f9531w);
                HashMap hashMap = new HashMap();
                hashMap.put("dialog_action", "dismiss");
                em.g4(em.f9531w, "rtsdc", hashMap);
                d dVar = (d) this.f9006c;
                if (dVar != null) {
                    dVar.r();
                    return;
                }
                return;
            case 1:
                Em em2 = (Em) this.f9005b;
                em2.f9530v.a(em2.f9531w);
                HashMap hashMap2 = new HashMap();
                hashMap2.put("dialog_action", "dismiss");
                em2.g4(em2.f9531w, "dialog_click", hashMap2);
                d dVar2 = (d) this.f9006c;
                if (dVar2 != null) {
                    dVar2.r();
                    return;
                }
                return;
            default:
                ((JsPromptResult) this.f9005b).confirm(((EditText) this.f9006c).getText().toString());
                return;
        }
    }
}
