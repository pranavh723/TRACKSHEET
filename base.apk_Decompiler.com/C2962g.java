package z4;

import A1.o;
import Q3.q;
import android.os.Handler;
import android.os.Looper;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.firebaseremoteconfig.b;
import java.util.Objects;

/* renamed from: z4.g  reason: case insensitive filesystem */
public final class C2962g implements MethodChannel.Result {

    /* renamed from: a  reason: collision with root package name */
    public final MethodChannel.Result f23181a;

    /* renamed from: b  reason: collision with root package name */
    public final Handler f23182b = new Handler(Looper.getMainLooper());

    public C2962g(MethodChannel.Result result) {
        this.f23181a = result;
    }

    public final void error(String str, String str2, Object obj) {
        this.f23182b.post(new q(this, str, str2, obj, 12));
    }

    public final void notImplemented() {
        Handler handler = this.f23182b;
        MethodChannel.Result result = this.f23181a;
        Objects.requireNonNull(result);
        handler.post(new o(25, result));
    }

    public final void success(Object obj) {
        this.f23182b.post(new b(15, this, obj));
    }
}
