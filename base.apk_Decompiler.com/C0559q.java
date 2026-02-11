package androidx.fragment.app;

import android.app.Dialog;
import android.content.DialogInterface;

/* renamed from: androidx.fragment.app.q  reason: case insensitive filesystem */
public final class C0559q implements DialogInterface.OnCancelListener {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ C0562u f8017r;

    public C0559q(C0562u uVar) {
        this.f8017r = uVar;
    }

    public final void onCancel(DialogInterface dialogInterface) {
        C0562u uVar = this.f8017r;
        Dialog dialog = uVar.f8039A;
        if (dialog != null) {
            uVar.onCancel(dialog);
        }
    }
}
