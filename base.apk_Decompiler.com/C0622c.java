package b1;

import F5.c;
import P5.d;
import W1.l;
import Y0.A;
import Y0.B;
import Y0.C0458a;
import Y0.C0459b;
import Y0.C0461d;
import Y0.C0462e;
import Y0.C0466i;
import Y0.I;
import Y0.M;
import Z0.C0484f;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import g1.C2295b;
import g1.j;
import g1.k;
import g1.r;
import g1.w;
import h1.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import n5.h;
import w4.C2801C;

/* renamed from: b1.c  reason: case insensitive filesystem */
public final class C0622c implements C0484f {

    /* renamed from: w  reason: collision with root package name */
    public static final String f8424w = A.g("SystemJobScheduler");

    /* renamed from: r  reason: collision with root package name */
    public final Context f8425r;

    /* renamed from: s  reason: collision with root package name */
    public final JobScheduler f8426s;

    /* renamed from: t  reason: collision with root package name */
    public final C0621b f8427t;

    /* renamed from: u  reason: collision with root package name */
    public final WorkDatabase f8428u;

    /* renamed from: v  reason: collision with root package name */
    public final C0459b f8429v;

    public C0622c(Context context, WorkDatabase workDatabase, C0459b bVar) {
        JobScheduler b6 = C0620a.b(context);
        C0621b bVar2 = new C0621b(context, bVar.f6806d, bVar.f6813l);
        this.f8425r = context;
        this.f8426s = b6;
        this.f8427t = bVar2;
        this.f8428u = workDatabase;
        this.f8429v = bVar;
    }

    public static void c(JobScheduler jobScheduler, int i6) {
        try {
            jobScheduler.cancel(i6);
        } catch (Throwable th) {
            A.e().d(f8424w, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", new Object[]{Integer.valueOf(i6)}), th);
        }
    }

    public static ArrayList e(Context context, JobScheduler jobScheduler) {
        List<JobInfo> a6 = C0620a.a(jobScheduler);
        if (a6 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(a6.size());
        ComponentName componentName = new ComponentName(context, SystemJobService.class);
        for (JobInfo jobInfo : a6) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    public static k f(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new k(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public final void a(String str) {
        ArrayList arrayList;
        Context context = this.f8425r;
        JobScheduler jobScheduler = this.f8426s;
        ArrayList e4 = e(context, jobScheduler);
        if (e4 == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(2);
            Iterator it = e4.iterator();
            while (it.hasNext()) {
                JobInfo jobInfo = (JobInfo) it.next();
                k f6 = f(jobInfo);
                if (f6 != null && str.equals(f6.f19539a)) {
                    arrayList2.add(Integer.valueOf(jobInfo.getId()));
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                c(jobScheduler, ((Integer) it2.next()).intValue());
            }
            j t4 = this.f8428u.t();
            t4.getClass();
            h.e("workSpecId", str);
            d.x(t4.f19537a, false, true, new C2295b(str, 4));
        }
    }

    public final void b(r... rVarArr) {
        int i6;
        C0459b bVar = this.f8429v;
        WorkDatabase workDatabase = this.f8428u;
        l lVar = new l(workDatabase);
        int length = rVarArr.length;
        int i7 = 0;
        while (i7 < length) {
            r rVar = rVarArr[i7];
            workDatabase.b();
            try {
                r e4 = workDatabase.w().e(rVar.f19569a);
                String str = f8424w;
                String str2 = rVar.f19569a;
                if (e4 == null) {
                    A.e().h(str, "Skipping scheduling " + str2 + " because it's no longer in the DB");
                    workDatabase.p();
                } else if (e4.f19570b != M.f6771r) {
                    A.e().h(str, "Skipping scheduling " + str2 + " because it is no longer enqueued");
                    workDatabase.p();
                } else {
                    k u6 = C2801C.u(rVar);
                    g1.h a6 = workDatabase.t().a(u6);
                    if (a6 != null) {
                        i6 = a6.f19533c;
                    } else {
                        bVar.getClass();
                        Object n6 = ((WorkDatabase) lVar.f6343s).n(new f(lVar, bVar.f6811i));
                        h.d("runInTransaction(...)", n6);
                        i6 = ((Number) n6).intValue();
                    }
                    if (a6 == null) {
                        g1.h hVar = new g1.h(u6.f19539a, u6.f19540b, i6);
                        j t4 = workDatabase.t();
                        t4.getClass();
                        d.x(t4.f19537a, false, true, new c(4, t4, hVar));
                    }
                    g(rVar, i6);
                    workDatabase.p();
                }
                i7++;
            } finally {
                workDatabase.f();
            }
        }
    }

    public final boolean d() {
        return true;
    }

    public final void g(r rVar, int i6) {
        boolean z3;
        boolean z6;
        int i7;
        int i8;
        String str;
        int i9;
        String str2;
        int i10;
        int i11;
        r rVar2 = rVar;
        int i12 = i6;
        C0621b bVar = this.f8427t;
        bVar.getClass();
        C0462e eVar = rVar2.j;
        PersistableBundle persistableBundle = new PersistableBundle();
        String str3 = rVar2.f19569a;
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", str3);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", rVar2.f19587t);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", rVar2.c());
        JobInfo.Builder requiresCharging = new JobInfo.Builder(i12, bVar.f8421a).setRequiresCharging(eVar.f6821c);
        boolean z7 = eVar.f6822d;
        JobInfo.Builder extras = requiresCharging.setRequiresDeviceIdle(z7).setExtras(persistableBundle);
        NetworkRequest networkRequest = eVar.f6820b.f19662a;
        int i13 = Build.VERSION.SDK_INT;
        if (i13 < 28 || networkRequest == null) {
            B b6 = eVar.f6819a;
            if (i13 < 30 || b6 != B.f6754w) {
                int ordinal = b6.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        i11 = 2;
                        if (ordinal != 2) {
                            i11 = 3;
                            if (ordinal != 3) {
                                i11 = 4;
                                if (ordinal != 4 || i13 < 26) {
                                    A.e().a(C0621b.f8420d, "API version too low. Cannot convert network type value " + b6);
                                }
                            }
                        }
                    }
                    i11 = 1;
                } else {
                    i11 = 0;
                }
                extras.setRequiredNetworkType(i11);
            } else {
                extras.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
            }
        } else {
            h.e("builder", extras);
            extras.setRequiredNetwork(networkRequest);
        }
        if (!z7) {
            if (rVar2.f19579l == C0458a.f6801s) {
                i10 = 0;
            } else {
                i10 = 1;
            }
            extras.setBackoffCriteria(rVar2.f19580m, i10);
        }
        long a6 = rVar2.a();
        bVar.f8422b.getClass();
        long max = Math.max(a6 - System.currentTimeMillis(), 0);
        if (i13 <= 28) {
            extras.setMinimumLatency(max);
        } else if (max > 0) {
            extras.setMinimumLatency(max);
        } else if (!rVar2.f19584q && bVar.f8423c) {
            extras.setImportantWhileForeground(true);
        }
        Set<C0461d> set = eVar.f6827i;
        if (!set.isEmpty()) {
            for (C0461d dVar : set) {
                extras.addTriggerContentUri(new JobInfo.TriggerContentUri(dVar.f6817a, dVar.f6818b ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(eVar.f6825g);
            extras.setTriggerContentMaxDelay(eVar.f6826h);
        }
        extras.setPersisted(false);
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 26) {
            extras.setRequiresBatteryNotLow(eVar.f6823e);
            extras.setRequiresStorageNotLow(eVar.f6824f);
        }
        if (rVar2.f19578k > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (max > 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (i14 >= 31 && rVar2.f19584q && !z3 && !z6) {
            extras.setExpedited(true);
        }
        if (i14 >= 35 && (str2 = rVar2.f19591x) != null) {
            extras.setTraceTag(str2);
        }
        JobInfo build = extras.build();
        String str4 = f8424w;
        A.e().a(str4, "Scheduling work ID " + str3 + "Job ID " + i12);
        try {
            if (this.f8426s.schedule(build) == 0) {
                A.e().h(str4, "Unable to schedule work ID " + str3);
                if (rVar2.f19584q && rVar2.f19585r == I.f6766r) {
                    rVar2.f19584q = false;
                    A.e().a(str4, "Scheduling a non-expedited job (work ID " + str3 + ")");
                    g(rVar, i6);
                }
            }
        } catch (IllegalStateException e4) {
            String str5 = C0620a.f8419a;
            Context context = this.f8425r;
            h.e("context", context);
            WorkDatabase workDatabase = this.f8428u;
            h.e("workDatabase", workDatabase);
            C0459b bVar2 = this.f8429v;
            h.e("configuration", bVar2);
            int i15 = Build.VERSION.SDK_INT;
            if (i15 >= 31) {
                i7 = 150;
            } else {
                i7 = 100;
            }
            w w6 = workDatabase.w();
            w6.getClass();
            int size = ((List) d.x(w6.f19602a, true, false, new C0466i(5))).size();
            String str6 = "<faulty JobScheduler failed to getPendingJobs>";
            if (i15 >= 34) {
                JobScheduler b7 = C0620a.b(context);
                List a7 = C0620a.a(b7);
                if (a7 != null) {
                    ArrayList e6 = e(context, b7);
                    if (e6 != null) {
                        i8 = a7.size() - e6.size();
                    } else {
                        i8 = 0;
                    }
                    String str7 = null;
                    if (i8 == 0) {
                        str = null;
                    } else {
                        str = i8 + " of which are not owned by WorkManager";
                    }
                    Object systemService = context.getSystemService("jobscheduler");
                    h.c("null cannot be cast to non-null type android.app.job.JobScheduler", systemService);
                    ArrayList e7 = e(context, (JobScheduler) systemService);
                    if (e7 != null) {
                        i9 = e7.size();
                    } else {
                        i9 = 0;
                    }
                    if (i9 != 0) {
                        str7 = i9 + " from WorkManager in the default namespace";
                    }
                    str6 = Z4.l.c0(Z4.j.G(new String[]{a7.size() + " jobs in \"androidx.work.systemjobscheduler\" namespace", str, str7}), ",\n", (String) null, (String) null, (m5.l) null, 62);
                }
            } else {
                ArrayList e8 = e(context, C0620a.b(context));
                if (e8 != null) {
                    str6 = e8.size() + " jobs from WorkManager";
                }
            }
            String str8 = "JobScheduler " + i7 + " job limit exceeded.\nIn JobScheduler there are " + str6 + ".\nThere are " + size + " jobs tracked by WorkManager's database;\nthe Configuration limit is " + bVar2.f6812k + '.';
            A.e().c(str4, str8);
            throw new IllegalStateException(str8, e4);
        } catch (Throwable th) {
            A.e().d(str4, "Unable to schedule " + rVar2, th);
        }
    }
}
