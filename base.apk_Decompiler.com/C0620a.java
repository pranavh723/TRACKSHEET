package b1;

import Y0.A;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.os.Build;
import java.util.List;
import n5.h;

/* renamed from: b1.a  reason: case insensitive filesystem */
public abstract class C0620a {

    /* renamed from: a  reason: collision with root package name */
    public static final String f8419a;

    static {
        String g6 = A.g("SystemJobScheduler");
        h.d("tagWithPrefix(...)", g6);
        f8419a = g6;
    }

    public static final List a(JobScheduler jobScheduler) {
        h.e("<this>", jobScheduler);
        try {
            List<JobInfo> allPendingJobs = jobScheduler.getAllPendingJobs();
            h.d("getAllPendingJobs(...)", allPendingJobs);
            return allPendingJobs;
        } catch (Throwable th) {
            A.e().d(f8419a, "getAllPendingJobs() is not reliable on this device.", th);
            return null;
        }
    }

    public static final JobScheduler b(Context context) {
        h.e("<this>", context);
        Object systemService = context.getSystemService("jobscheduler");
        h.c("null cannot be cast to non-null type android.app.job.JobScheduler", systemService);
        JobScheduler jobScheduler = (JobScheduler) systemService;
        if (Build.VERSION.SDK_INT < 34) {
            return jobScheduler;
        }
        JobScheduler q6 = jobScheduler.forNamespace("androidx.work.systemjobscheduler");
        h.d("forNamespace(...)", q6);
        return q6;
    }
}
