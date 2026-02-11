package P1;

import L1.m;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;

/* renamed from: P1.l  reason: case insensitive filesystem */
public final class C0343l implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ Context f4568r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ String f4569s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ boolean f4570t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ boolean f4571u;

    public C0343l(Context context, String str, boolean z3, boolean z6) {
        this.f4568r = context;
        this.f4569s = str;
        this.f4570t = z3;
        this.f4571u = z6;
    }

    public final void run() {
        K k5 = m.f2706B.f2710c;
        Context context = this.f4568r;
        AlertDialog.Builder j = K.j(context);
        j.setMessage(this.f4569s);
        if (this.f4570t) {
            j.setTitle("Error");
        } else {
            j.setTitle("Info");
        }
        if (this.f4571u) {
            j.setNeutralButton("Dismiss", (DialogInterface.OnClickListener) null);
        } else {
            j.setPositiveButton("Learn More", new C0338g(2, context));
            j.setNegativeButton("Dismiss", (DialogInterface.OnClickListener) null);
        }
        j.create().show();
    }
}
