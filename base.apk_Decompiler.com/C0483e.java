package Z0;

import E0.a;
import android.content.Context;
import android.content.SharedPreferences;
import n5.h;
import z0.C2950a;

/* renamed from: Z0.e  reason: case insensitive filesystem */
public final class C0483e extends C2950a {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f7052c = 1;

    /* renamed from: d  reason: collision with root package name */
    public final Context f7053d;

    public C0483e(Context context, int i6, int i7) {
        super(i6, i7);
        this.f7053d = context;
    }

    public final void b(a aVar) {
        switch (this.f7052c) {
            case 0:
                h.e("db", aVar);
                if (this.f23143b >= 10) {
                    aVar.I(new Object[]{"reschedule_needed", 1});
                    return;
                } else {
                    this.f7053d.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
                    return;
                }
            default:
                h.e("db", aVar);
                aVar.m("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                Context context = this.f7053d;
                SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
                if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
                    long j = 0;
                    long j5 = sharedPreferences.getLong("last_cancel_all_time_ms", 0);
                    if (sharedPreferences.getBoolean("reschedule_needed", false)) {
                        j = 1;
                    }
                    aVar.i();
                    try {
                        aVar.I(new Object[]{"last_cancel_all_time_ms", Long.valueOf(j5)});
                        aVar.I(new Object[]{"reschedule_needed", Long.valueOf(j)});
                        sharedPreferences.edit().clear().apply();
                        aVar.J();
                    } finally {
                        aVar.h();
                    }
                }
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("androidx.work.util.id", 0);
                if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
                    int i6 = sharedPreferences2.getInt("next_job_scheduler_id", 0);
                    int i7 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
                    aVar.i();
                    try {
                        aVar.I(new Object[]{"next_job_scheduler_id", Integer.valueOf(i6)});
                        aVar.I(new Object[]{"next_alarm_manager_id", Integer.valueOf(i7)});
                        sharedPreferences2.edit().clear().apply();
                        aVar.J();
                        return;
                    } finally {
                        aVar.h();
                    }
                } else {
                    return;
                }
        }
    }

    public C0483e(Context context) {
        super(9, 10);
        this.f7053d = context;
    }
}
