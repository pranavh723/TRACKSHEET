package b1;

import Y0.A;
import Y0.C;
import android.content.ComponentName;
import android.content.Context;
import androidx.work.impl.background.systemjob.SystemJobService;

/* renamed from: b1.b  reason: case insensitive filesystem */
public final class C0621b {

    /* renamed from: d  reason: collision with root package name */
    public static final String f8420d = A.g("SystemJobInfoConverter");

    /* renamed from: a  reason: collision with root package name */
    public final ComponentName f8421a;

    /* renamed from: b  reason: collision with root package name */
    public final C f8422b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f8423c;

    public C0621b(Context context, C c2, boolean z3) {
        this.f8422b = c2;
        this.f8421a = new ComponentName(context.getApplicationContext(), SystemJobService.class);
        this.f8423c = z3;
    }
}
