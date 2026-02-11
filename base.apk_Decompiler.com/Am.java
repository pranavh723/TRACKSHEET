package com.google.android.gms.internal.ads;

import B2.C;
import L1.m;
import O1.d;
import P1.K;
import android.app.Activity;
import android.app.DownloadManager;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Environment;
import java.util.HashMap;

public final /* synthetic */ class Am implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8889a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f8890b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f8891c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f8892d;

    public Am(C1993zb zbVar, String str, String str2) {
        this.f8889a = 2;
        this.f8890b = str;
        this.f8891c = str2;
        this.f8892d = zbVar;
    }

    public final void onClick(DialogInterface dialogInterface, int i6) {
        switch (this.f8889a) {
            case 0:
                HashMap hashMap = new HashMap();
                hashMap.put("dialog_action", "confirm");
                Em em = (Em) this.f8890b;
                em.g4(em.f9531w, "rtsdc", hashMap);
                C c2 = m.f2706B.f2712e;
                Activity activity = (Activity) this.f8891c;
                activity.startActivity(c2.p(activity));
                em.h4();
                d dVar = (d) this.f8892d;
                if (dVar != null) {
                    dVar.r();
                    return;
                }
                return;
            case 1:
                HashMap hashMap2 = new HashMap();
                hashMap2.put("dialog_action", "confirm");
                Em em2 = (Em) this.f8890b;
                em2.g4(em2.f9531w, "dialog_click", hashMap2);
                em2.i4((Activity) this.f8891c, (d) this.f8892d);
                return;
            default:
                C1993zb zbVar = (C1993zb) this.f8892d;
                DownloadManager downloadManager = (DownloadManager) zbVar.f18012v.getSystemService("download");
                try {
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse((String) this.f8890b));
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_PICTURES, (String) this.f8891c);
                    K k5 = m.f2706B.f2710c;
                    request.allowScanningByMediaScanner();
                    request.setNotificationVisibility(1);
                    downloadManager.enqueue(request);
                    return;
                } catch (IllegalStateException unused) {
                    zbVar.r("Could not store picture.");
                    return;
                }
        }
    }

    public /* synthetic */ Am(Em em, Activity activity, d dVar, int i6) {
        this.f8889a = i6;
        this.f8890b = em;
        this.f8891c = activity;
        this.f8892d = dVar;
    }
}
