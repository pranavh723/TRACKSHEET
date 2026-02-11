package dev.fluttercommunity.workmanager;

import F4.a;
import F4.e;
import N2.c;
import Y0.C0468k;
import Y0.C0478v;
import Y0.x;
import Y0.y;
import Y0.z;
import Y4.g;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.session.b;
import androidx.work.WorkerParameters;
import com.google.android.gms.internal.measurement.G1;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.loader.FlutterLoader;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.text.DateFormat;
import java.util.Date;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import q5.C2610a;
import q5.C2613d;
import u.h;
import u.k;
import v5.f;

public final class BackgroundWorker extends z implements MethodChannel.MethodCallHandler {

    /* renamed from: C  reason: collision with root package name */
    public static final FlutterLoader f19223C = new FlutterLoader();

    /* renamed from: A  reason: collision with root package name */
    public h f19224A;

    /* renamed from: B  reason: collision with root package name */
    public final k f19225B = G1.i(new A1.h(4, this));

    /* renamed from: v  reason: collision with root package name */
    public final WorkerParameters f19226v;

    /* renamed from: w  reason: collision with root package name */
    public MethodChannel f19227w;

    /* renamed from: x  reason: collision with root package name */
    public final int f19228x = new Random().nextInt();

    /* renamed from: y  reason: collision with root package name */
    public FlutterEngine f19229y;

    /* renamed from: z  reason: collision with root package name */
    public long f19230z;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BackgroundWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        n5.h.e("applicationContext", context);
        n5.h.e("workerParams", workerParameters);
        this.f19226v = workerParameters;
    }

    public final boolean a() {
        C0468k kVar = this.f19226v.f8384b;
        kVar.getClass();
        Object obj = Boolean.FALSE;
        Object obj2 = kVar.f6837a.get("be.tramckrijte.workmanager.IS_IN_DEBUG_MODE_KEY");
        if (obj2 instanceof Boolean) {
            obj = obj2;
        }
        return ((Boolean) obj).booleanValue();
    }

    public final void b(y yVar) {
        h hVar;
        y yVar2;
        String str;
        long currentTimeMillis = System.currentTimeMillis() - this.f19230z;
        if (a()) {
            DateFormat dateFormat = e.f2010a;
            Context applicationContext = getApplicationContext();
            n5.h.d("getApplicationContext(...)", applicationContext);
            WorkerParameters workerParameters = this.f19226v;
            String a6 = workerParameters.f8384b.a("be.tramckrijte.workmanager.DART_TASK");
            n5.h.b(a6);
            String a7 = workerParameters.f8384b.a("be.tramckrijte.workmanager.INPUT_DATA");
            if (yVar == null) {
                yVar2 = new C0478v();
            } else {
                yVar2 = yVar;
            }
            StringBuilder sb = new StringBuilder();
            List z3 = b.z("👷‍♀️", "👷‍♂️");
            C2610a aVar = C2613d.f21217r;
            if (!z3.isEmpty()) {
                sb.append((String) z3.get(C2613d.f21217r.b(z3.size())));
                sb.append(' ');
                sb.append(e.f2010a.format(new Date()));
                String sb2 = sb.toString();
                StringBuilder sb3 = new StringBuilder("\n            • Result: ");
                if (yVar2 instanceof x) {
                    str = "🎉";
                } else {
                    str = "🔥";
                }
                sb3.append(str);
                sb3.append(' ');
                sb3.append(yVar2.getClass().getSimpleName());
                sb3.append("\n            • dartTask: ");
                sb3.append(a6);
                sb3.append("\n            • inputData: ");
                if (a7 == null) {
                    a7 = "not found";
                }
                sb3.append(a7);
                sb3.append("\n            • Elapsed time: ");
                sb3.append(TimeUnit.MILLISECONDS.toSeconds(currentTimeMillis) + " seconds.");
                sb3.append("\n            ");
                e.a(applicationContext, this.f19228x, sb2, f.M(sb3.toString()));
            } else {
                throw new NoSuchElementException("Collection is empty.");
            }
        }
        if (!(yVar == null || (hVar = this.f19224A) == null)) {
            hVar.a(yVar);
        }
        new Handler(Looper.getMainLooper()).post(new a(this, 0));
    }

    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        n5.h.e("call", methodCall);
        n5.h.e("r", result);
        if (n5.h.a(methodCall.method, "backgroundChannelInitialized")) {
            MethodChannel methodChannel = this.f19227w;
            if (methodChannel != null) {
                WorkerParameters workerParameters = this.f19226v;
                String a6 = workerParameters.f8384b.a("be.tramckrijte.workmanager.DART_TASK");
                n5.h.b(a6);
                methodChannel.invokeMethod("onResultSend", Z4.x.a0(new g("be.tramckrijte.workmanager.DART_TASK", a6), new g("be.tramckrijte.workmanager.INPUT_DATA", workerParameters.f8384b.a("be.tramckrijte.workmanager.INPUT_DATA"))), new F4.b(this));
                return;
            }
            n5.h.i("backgroundChannel");
            throw null;
        }
    }

    public final void onStopped() {
        b((y) null);
    }

    public final c startWork() {
        this.f19230z = System.currentTimeMillis();
        this.f19229y = new FlutterEngine(getApplicationContext());
        FlutterLoader flutterLoader = f19223C;
        if (!flutterLoader.initialized()) {
            flutterLoader.startInitialization(getApplicationContext());
        }
        flutterLoader.ensureInitializationCompleteAsync(getApplicationContext(), (String[]) null, new Handler(Looper.getMainLooper()), new a(this, 1));
        return this.f19225B;
    }
}
