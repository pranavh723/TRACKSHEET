package w2;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;

/* renamed from: w2.o  reason: case insensitive filesystem */
public final class C2783o extends ContextWrapper {

    /* renamed from: a  reason: collision with root package name */
    public Activity f22232a;

    public final Object getSystemService(String str) {
        Activity activity = this.f22232a;
        if (activity != null) {
            return activity.getSystemService(str);
        }
        return super.getSystemService(str);
    }

    public final void startActivity(Intent intent) {
        Activity activity = this.f22232a;
        if (activity != null) {
            activity.startActivity(intent);
            return;
        }
        intent.setFlags(268435456);
        super.startActivity(intent);
    }
}
