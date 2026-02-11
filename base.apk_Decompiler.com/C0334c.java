package P1;

import L1.m;
import android.content.DialogInterface;
import android.content.Intent;

/* renamed from: P1.c  reason: case insensitive filesystem */
public final /* synthetic */ class C0334c implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0341j f4536a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f4537b;

    public /* synthetic */ C0334c(C0341j jVar, String str) {
        this.f4536a = jVar;
        this.f4537b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i6) {
        K k5 = m.f2706B.f2710c;
        K.p(this.f4536a.f4555a, Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", this.f4537b), "Share via"));
    }
}
