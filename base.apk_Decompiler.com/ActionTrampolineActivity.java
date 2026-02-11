package androidx.glance.appwidget.action;

import android.app.Activity;
import android.os.Bundle;
import f0.C2263g;

public class ActionTrampolineActivity extends Activity {
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C2263g.b(this, getIntent());
        finish();
    }
}
