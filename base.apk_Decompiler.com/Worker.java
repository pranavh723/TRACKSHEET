package androidx.work;

import A1.l;
import N2.c;
import Y0.C0474q;
import Y0.S;
import Y0.y;
import Y0.z;
import android.content.Context;
import com.google.android.gms.internal.measurement.G1;
import java.util.concurrent.Executor;
import n5.h;

public abstract class Worker extends z {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        h.e("context", context);
        h.e("workerParams", workerParameters);
    }

    public abstract y doWork();

    public C0474q getForegroundInfo() {
        throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for `getForegroundInfo()`");
    }

    public c getForegroundInfoAsync() {
        Executor backgroundExecutor = getBackgroundExecutor();
        h.d("getBackgroundExecutor(...)", backgroundExecutor);
        return G1.i(new l(15, backgroundExecutor, new S(this, 1)));
    }

    public final c startWork() {
        Executor backgroundExecutor = getBackgroundExecutor();
        h.d("getBackgroundExecutor(...)", backgroundExecutor);
        return G1.i(new l(15, backgroundExecutor, new S(this, 0)));
    }
}
