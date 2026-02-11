package androidx.work.impl.background.systemjob;

import A.d;
import C.K;
import C.L;
import Q3.C0364b;
import V4.i;
import Y0.A;
import Y0.V;
import Z0.C0480b;
import Z0.C0482d;
import Z0.C0487i;
import Z0.C0488j;
import Z0.v;
import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.Looper;
import android.os.PersistableBundle;
import com.google.android.gms.internal.ads.C0986cd;
import g1.k;
import i1.C2336a;
import java.util.Arrays;
import java.util.HashMap;
import n.C2477s;

public class SystemJobService extends JobService implements C0480b {

    /* renamed from: v  reason: collision with root package name */
    public static final String f8401v = A.g("SystemJobService");

    /* renamed from: r  reason: collision with root package name */
    public v f8402r;

    /* renamed from: s  reason: collision with root package name */
    public final HashMap f8403s = new HashMap();

    /* renamed from: t  reason: collision with root package name */
    public final C0488j f8404t = new C0488j(0);

    /* renamed from: u  reason: collision with root package name */
    public i f8405u;

    public static void a(String str) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(d.k("Cannot invoke ", str, " on a background thread"));
        }
    }

    public static k b(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new k(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public final void c(k kVar, boolean z3) {
        a("onExecuted");
        A.e().a(f8401v, C2477s.h(new StringBuilder(), kVar.f19539a, " executed on JobScheduler"));
        JobParameters jobParameters = (JobParameters) this.f8403s.remove(kVar);
        this.f8404t.a(kVar);
        if (jobParameters != null) {
            jobFinished(jobParameters, z3);
        }
    }

    public final void onCreate() {
        super.onCreate();
        try {
            v z3 = v.z(getApplicationContext());
            this.f8402r = z3;
            C0482d dVar = z3.f7097f;
            this.f8405u = new i(dVar, z3.f7095d);
            dVar.a(this);
        } catch (IllegalStateException e4) {
            if (Application.class.equals(getApplication().getClass())) {
                A.e().h(f8401v, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
                return;
            }
            throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e4);
        }
    }

    public final void onDestroy() {
        super.onDestroy();
        v vVar = this.f8402r;
        if (vVar != null) {
            C0482d dVar = vVar.f7097f;
            synchronized (dVar.f7051k) {
                dVar.j.remove(this);
            }
        }
    }

    public final boolean onStartJob(JobParameters jobParameters) {
        a("onStartJob");
        v vVar = this.f8402r;
        String str = f8401v;
        if (vVar == null) {
            A.e().a(str, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        k b6 = b(jobParameters);
        if (b6 == null) {
            A.e().c(str, "WorkSpec id not found!");
            return false;
        }
        HashMap hashMap = this.f8403s;
        if (hashMap.containsKey(b6)) {
            A e4 = A.e();
            e4.a(str, "Job is already being executed by SystemJobService: " + b6);
            return false;
        }
        A e6 = A.e();
        e6.a(str, "onStartJob for " + b6);
        hashMap.put(b6, jobParameters);
        int i6 = Build.VERSION.SDK_INT;
        V v6 = new V(0);
        if (jobParameters.getTriggeredContentUris() != null) {
            v6.f6798t = Arrays.asList(jobParameters.getTriggeredContentUris());
        }
        if (jobParameters.getTriggeredContentAuthorities() != null) {
            v6.f6797s = Arrays.asList(jobParameters.getTriggeredContentAuthorities());
        }
        if (i6 >= 28) {
            v6.f6799u = K.g(jobParameters);
        }
        i iVar = this.f8405u;
        C0487i c2 = this.f8404t.c(b6);
        iVar.getClass();
        C0364b bVar = new C0364b(iVar, c2, v6, 8);
        C2336a aVar = (C2336a) iVar.f6148t;
        aVar.getClass();
        ((h1.k) ((C0986cd) aVar).f13671s).execute(bVar);
        return true;
    }

    public final boolean onStopJob(JobParameters jobParameters) {
        boolean contains;
        int i6;
        a("onStopJob");
        if (this.f8402r == null) {
            A.e().a(f8401v, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        k b6 = b(jobParameters);
        if (b6 == null) {
            A.e().c(f8401v, "WorkSpec id not found!");
            return false;
        }
        A e4 = A.e();
        String str = f8401v;
        e4.a(str, "onStopJob for " + b6);
        this.f8403s.remove(b6);
        C0487i a6 = this.f8404t.a(b6);
        if (a6 != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                i6 = L.a(jobParameters);
            } else {
                i6 = -512;
            }
            i iVar = this.f8405u;
            iVar.getClass();
            iVar.G(a6, i6);
        }
        C0482d dVar = this.f8402r.f7097f;
        String str2 = b6.f19539a;
        synchronized (dVar.f7051k) {
            contains = dVar.f7050i.contains(str2);
        }
        return !contains;
    }
}
