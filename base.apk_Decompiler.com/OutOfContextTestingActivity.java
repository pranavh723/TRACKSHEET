package com.google.android.gms.ads;

import M1.C0133d;
import M1.C0153n;
import M1.C0159q;
import M1.C0160q0;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.widget.LinearLayout;
import com.google.android.gms.internal.ads.C0742Ha;
import com.stoopidideas.attendex.R;
import p2.C2574b;

public final class OutOfContextTestingActivity extends Activity {
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C0153n nVar = C0159q.f3029f.f3031b;
        C0742Ha ha = new C0742Ha();
        nVar.getClass();
        C0160q0 q0Var = (C0160q0) new C0133d(this, ha).d(this, false);
        if (q0Var == null) {
            finish();
            return;
        }
        setContentView(R.layout.admob_empty_layout);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.layout);
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        String stringExtra = intent.getStringExtra("adUnit");
        if (stringExtra == null) {
            finish();
            return;
        }
        try {
            q0Var.V1(stringExtra, new C2574b(this), new C2574b(linearLayout));
        } catch (RemoteException unused) {
            finish();
        }
    }
}
