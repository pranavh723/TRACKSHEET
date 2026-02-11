package P1;

import L1.m;
import Q1.j;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.C0710Cd;
import com.google.android.gms.internal.ads.C0724Ed;
import com.google.android.gms.internal.ads.Cl;
import java.util.HashMap;

/* renamed from: P1.f  reason: case insensitive filesystem */
public final /* synthetic */ class C0337f implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0341j f4541a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f4542b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f4543c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f4544d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f4545e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f4546f;

    public /* synthetic */ C0337f(C0341j jVar, int i6, int i7, int i8, int i9, int i10) {
        this.f4541a = jVar;
        this.f4542b = i6;
        this.f4543c = i7;
        this.f4544d = i8;
        this.f4545e = i9;
        this.f4546f = i10;
    }

    /* JADX WARNING: type inference failed for: r7v8, types: [android.content.DialogInterface$OnClickListener, java.lang.Object] */
    public final void onClick(DialogInterface dialogInterface, int i6) {
        int i7 = this.f4542b;
        C0341j jVar = this.f4541a;
        if (i6 == i7) {
            if (!(jVar.f4555a instanceof Activity)) {
                j.h("Can not create dialog without Activity Context");
                return;
            }
            String str = jVar.f4557c;
            String str2 = "No debug information";
            if (!TextUtils.isEmpty(str)) {
                Uri build = new Uri.Builder().encodedQuery(str.replaceAll("\\+", "%20")).build();
                StringBuilder sb = new StringBuilder();
                K k5 = m.f2706B.f2710c;
                HashMap l5 = K.l(build);
                for (String str3 : l5.keySet()) {
                    sb.append(str3);
                    sb.append(" = ");
                    sb.append((String) l5.get(str3));
                    sb.append("\n\n");
                }
                String trim = sb.toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    str2 = trim;
                }
            }
            K k6 = m.f2706B.f2710c;
            AlertDialog.Builder j = K.j(jVar.f4555a);
            j.setMessage(str2);
            j.setTitle("Ad Information");
            j.setPositiveButton("Share", new C0334c(jVar, str2));
            j.setNegativeButton("Close", new Object());
            j.create().show();
        } else if (i6 == this.f4543c) {
            j.d("Debug mode [Creative Preview] selected.");
            C0724Ed.f9481a.execute(new C0333b(jVar, 2));
        } else if (i6 == this.f4544d) {
            j.d("Debug mode [Troubleshooting] selected.");
            C0724Ed.f9481a.execute(new C0333b(jVar, 6));
        } else if (i6 == this.f4545e) {
            Cl cl = jVar.f4556b;
            C0710Cd cd = C0724Ed.f9486f;
            C0710Cd cd2 = C0724Ed.f9481a;
            if (cl.f()) {
                cd.execute(new C0333b(jVar, 5));
            } else {
                cd2.execute(new C0336e(jVar, cd, 1));
            }
        } else if (i6 == this.f4546f) {
            Cl cl2 = jVar.f4556b;
            C0710Cd cd3 = C0724Ed.f9486f;
            C0710Cd cd4 = C0724Ed.f9481a;
            if (cl2.f()) {
                cd3.execute(new C0333b(jVar, 0));
            } else {
                cd4.execute(new C0336e(jVar, cd3, 0));
            }
        }
    }
}
