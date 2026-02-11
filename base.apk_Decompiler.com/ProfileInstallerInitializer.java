package androidx.profileinstaller;

import H0.b;
import android.content.Context;
import android.view.Choreographer;
import java.util.Collections;
import java.util.List;
import s0.C2635d;

public class ProfileInstallerInitializer implements b {
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    public final Object b(Context context) {
        Choreographer.getInstance().postFrameCallback(new C2635d(this, context.getApplicationContext()));
        return new Object();
    }
}
