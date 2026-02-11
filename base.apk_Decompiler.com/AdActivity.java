package com.google.android.gms.ads;

import M1.C0131c;
import M1.C0153n;
import M1.C0159q;
import Q1.j;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.internal.ads.C0764Kb;
import p2.C2574b;

public final class AdActivity extends Activity {

    /* renamed from: r  reason: collision with root package name */
    public C0764Kb f8629r;

    public final void onActivityResult(int i6, int i7, Intent intent) {
        try {
            C0764Kb kb = this.f8629r;
            if (kb != null) {
                kb.A2(i6, i7, intent);
            }
        } catch (Exception e4) {
            j.k("#007 Could not call remote method.", e4);
        }
        super.onActivityResult(i6, i7, intent);
    }

    public final void onBackPressed() {
        try {
            C0764Kb kb = this.f8629r;
            if (kb != null && !kb.O2()) {
                return;
            }
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
        }
        super.onBackPressed();
        try {
            C0764Kb kb2 = this.f8629r;
            if (kb2 != null) {
                kb2.d();
            }
        } catch (RemoteException e6) {
            j.k("#007 Could not call remote method.", e6);
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        try {
            C0764Kb kb = this.f8629r;
            if (kb != null) {
                kb.r0(new C2574b(configuration));
            }
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C0153n nVar = C0159q.f3029f.f3031b;
        nVar.getClass();
        C0131c cVar = new C0131c(nVar, this);
        Intent intent = getIntent();
        boolean z3 = false;
        if (!intent.hasExtra("com.google.android.gms.ads.internal.overlay.useClientJar")) {
            j.f("useClientJar flag not found in activity intent extras.");
        } else {
            z3 = intent.getBooleanExtra("com.google.android.gms.ads.internal.overlay.useClientJar", false);
        }
        C0764Kb kb = (C0764Kb) cVar.d(this, z3);
        this.f8629r = kb;
        if (kb != null) {
            try {
                kb.K0(bundle);
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
                finish();
            }
        } else {
            j.k("#007 Could not call remote method.", (Exception) null);
            finish();
        }
    }

    public final void onDestroy() {
        try {
            C0764Kb kb = this.f8629r;
            if (kb != null) {
                kb.m();
            }
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
        }
        super.onDestroy();
    }

    public final void onPause() {
        try {
            C0764Kb kb = this.f8629r;
            if (kb != null) {
                kb.a();
            }
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
            finish();
        }
        super.onPause();
    }

    public final void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        try {
            C0764Kb kb = this.f8629r;
            if (kb != null) {
                kb.i3(i6, strArr, iArr);
            }
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
        }
    }

    public final void onRestart() {
        super.onRestart();
        try {
            C0764Kb kb = this.f8629r;
            if (kb != null) {
                kb.o();
            }
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
            finish();
        }
    }

    public final void onResume() {
        super.onResume();
        try {
            C0764Kb kb = this.f8629r;
            if (kb != null) {
                kb.v();
            }
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
            finish();
        }
    }

    public final void onSaveInstanceState(Bundle bundle) {
        try {
            C0764Kb kb = this.f8629r;
            if (kb != null) {
                kb.g1(bundle);
            }
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
            finish();
        }
        super.onSaveInstanceState(bundle);
    }

    public final void onStart() {
        super.onStart();
        try {
            C0764Kb kb = this.f8629r;
            if (kb != null) {
                kb.t();
            }
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
            finish();
        }
    }

    public final void onStop() {
        try {
            C0764Kb kb = this.f8629r;
            if (kb != null) {
                kb.u();
            }
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
            finish();
        }
        super.onStop();
    }

    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        try {
            C0764Kb kb = this.f8629r;
            if (kb != null) {
                kb.K();
            }
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
        }
    }

    public final void setContentView(int i6) {
        super.setContentView(i6);
        C0764Kb kb = this.f8629r;
        if (kb != null) {
            try {
                kb.x();
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            }
        }
    }

    public final void setContentView(View view) {
        super.setContentView(view);
        C0764Kb kb = this.f8629r;
        if (kb != null) {
            try {
                kb.x();
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            }
        }
    }

    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
        C0764Kb kb = this.f8629r;
        if (kb != null) {
            try {
                kb.x();
            } catch (RemoteException e4) {
                j.k("#007 Could not call remote method.", e4);
            }
        }
    }
}
