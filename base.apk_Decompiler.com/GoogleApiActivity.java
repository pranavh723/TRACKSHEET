package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.internal.ads.C1440mt;
import f2.C2267b;
import h2.C2324d;

public class GoogleApiActivity extends Activity implements DialogInterface.OnCancelListener {

    /* renamed from: s  reason: collision with root package name */
    public static final /* synthetic */ int f8681s = 0;

    /* renamed from: r  reason: collision with root package name */
    public int f8682r = 0;

    public final void onActivityResult(int i6, int i7, Intent intent) {
        super.onActivityResult(i6, i7, intent);
        if (i6 == 1) {
            boolean booleanExtra = getIntent().getBooleanExtra("notify_manager", true);
            this.f8682r = 0;
            setResult(i7, intent);
            if (booleanExtra) {
                C2324d e4 = C2324d.e(this);
                if (i7 == -1) {
                    C1440mt mtVar = e4.f19704D;
                    mtVar.sendMessage(mtVar.obtainMessage(3));
                } else if (i7 == 0) {
                    e4.f(new C2267b(13, (PendingIntent) null), getIntent().getIntExtra("failing_client_id", -1));
                }
            }
        } else if (i6 == 2) {
            this.f8682r = 0;
            setResult(i7, intent);
        }
        finish();
    }

    public final void onCancel(DialogInterface dialogInterface) {
        this.f8682r = 0;
        setResult(0);
        finish();
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x008e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onCreate(android.os.Bundle r12) {
        /*
            r11 = this;
            super.onCreate(r12)
            if (r12 == 0) goto L_0x000d
            java.lang.String r0 = "resolution"
            int r12 = r12.getInt(r0)
            r11.f8682r = r12
        L_0x000d:
            int r12 = r11.f8682r
            r1 = 1
            if (r12 == r1) goto L_0x00c3
            android.content.Intent r12 = r11.getIntent()
            android.os.Bundle r12 = r12.getExtras()
            java.lang.String r2 = "GoogleApiActivity"
            if (r12 != 0) goto L_0x0027
            java.lang.String r12 = "Activity started without extras"
            android.util.Log.e(r2, r12)
            r11.finish()
            return
        L_0x0027:
            java.lang.String r0 = "pending_intent"
            java.lang.Object r0 = r12.get(r0)
            r3 = r0
            android.app.PendingIntent r3 = (android.app.PendingIntent) r3
            java.lang.String r0 = "error_code"
            java.lang.Object r0 = r12.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r3 != 0) goto L_0x0046
            if (r0 == 0) goto L_0x003d
            goto L_0x0046
        L_0x003d:
            java.lang.String r12 = "Activity started without resolution"
            android.util.Log.e(r2, r12)
            r11.finish()
            return
        L_0x0046:
            if (r3 == 0) goto L_0x00b3
            android.content.IntentSender r5 = r3.getIntentSender()     // Catch:{ ActivityNotFoundException -> 0x0069, SendIntentException -> 0x005d }
            r10 = 0
            r6 = 1
            r7 = 0
            r8 = 0
            r9 = 0
            r4 = r11
            r4.startIntentSenderForResult(r5, r6, r7, r8, r9, r10)     // Catch:{ ActivityNotFoundException -> 0x005b, SendIntentException -> 0x0058 }
            r4.f8682r = r1     // Catch:{ ActivityNotFoundException -> 0x005b, SendIntentException -> 0x0058 }
            return
        L_0x0058:
            r0 = move-exception
        L_0x0059:
            r12 = r0
            goto L_0x0060
        L_0x005b:
            r0 = move-exception
            goto L_0x006b
        L_0x005d:
            r0 = move-exception
            r4 = r11
            goto L_0x0059
        L_0x0060:
            java.lang.String r0 = "Failed to launch pendingIntent"
            android.util.Log.e(r2, r0, r12)
            r11.finish()
            goto L_0x00c4
        L_0x0069:
            r0 = move-exception
            r4 = r11
        L_0x006b:
            java.lang.String r5 = "notify_manager"
            boolean r12 = r12.getBoolean(r5, r1)
            if (r12 == 0) goto L_0x008e
            h2.d r12 = h2.C2324d.e(r11)
            f2.b r0 = new f2.b
            r2 = 22
            r3 = 0
            r0.<init>(r2, r3)
            android.content.Intent r2 = r11.getIntent()
            java.lang.String r3 = "failing_client_id"
            r5 = -1
            int r2 = r2.getIntExtra(r3, r5)
            r12.f(r0, r2)
            goto L_0x00ad
        L_0x008e:
            java.lang.String r12 = r3.toString()
            java.lang.String r3 = "Activity not found while launching "
            java.lang.String r5 = "."
            java.lang.String r12 = A.d.k(r3, r12, r5)
            java.lang.String r3 = android.os.Build.FINGERPRINT
            java.lang.String r5 = "generic"
            boolean r3 = r3.contains(r5)
            if (r3 == 0) goto L_0x00aa
            java.lang.String r3 = " This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store."
            java.lang.String r12 = r12.concat(r3)
        L_0x00aa:
            android.util.Log.e(r2, r12, r0)
        L_0x00ad:
            r4.f8682r = r1
            r11.finish()
            goto L_0x00c4
        L_0x00b3:
            r4 = r11
            i2.y.h(r0)
            int r12 = r0.intValue()
            f2.e r0 = f2.e.f19413d
            r0.d(r11, r12, r11)
            r4.f8682r = r1
            return
        L_0x00c3:
            r4 = r11
        L_0x00c4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.GoogleApiActivity.onCreate(android.os.Bundle):void");
    }

    public final void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("resolution", this.f8682r);
        super.onSaveInstanceState(bundle);
    }
}
