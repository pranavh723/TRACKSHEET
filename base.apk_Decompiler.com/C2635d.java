package s0;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.profileinstaller.ProfileInstallerInitializer;
import java.util.Random;

/* renamed from: s0.d  reason: case insensitive filesystem */
public final /* synthetic */ class C2635d implements Choreographer.FrameCallback {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ ProfileInstallerInitializer f21328r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Context f21329s;

    public /* synthetic */ C2635d(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
        this.f21328r = profileInstallerInitializer;
        this.f21329s = context;
    }

    public final void doFrame(long j) {
        Handler handler;
        this.f21328r.getClass();
        if (Build.VERSION.SDK_INT >= 28) {
            handler = Handler.createAsync(Looper.getMainLooper());
        } else {
            handler = new Handler(Looper.getMainLooper());
        }
        handler.postDelayed(new C2636e(this.f21329s, 0), (long) (new Random().nextInt(Math.max(1000, 1)) + 5000));
    }
}
