package u3;

import android.os.Bundle;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.concurrent.Callable;

/* renamed from: u3.k  reason: case insensitive filesystem */
public final class C2696k implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f21752a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C2697l f21753b;

    public C2696k(C2697l lVar, long j) {
        this.f21753b = lVar;
        this.f21752a = j;
    }

    public final Object call() {
        Bundle bundle = new Bundle();
        bundle.putInt(Constants.FATAL, 1);
        bundle.putLong(Constants.TIMESTAMP, this.f21752a);
        this.f21753b.f21765k.w(bundle);
        return null;
    }
}
