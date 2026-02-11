package S3;

import X3.f;
import com.google.android.gms.internal.measurement.G1;
import java.util.concurrent.TimeUnit;
import s2.e;

/* renamed from: S3.e  reason: case insensitive filesystem */
public final class C0383e {

    /* renamed from: f  reason: collision with root package name */
    public static final long f5576f = TimeUnit.SECONDS.toMillis(15);

    /* renamed from: g  reason: collision with root package name */
    public static final long f5577g = TimeUnit.MINUTES.toMillis(1);

    /* renamed from: a  reason: collision with root package name */
    public final e f5578a;

    /* renamed from: b  reason: collision with root package name */
    public final G1 f5579b;

    /* renamed from: c  reason: collision with root package name */
    public final C0382d f5580c;

    /* renamed from: d  reason: collision with root package name */
    public final C0382d f5581d;

    /* renamed from: e  reason: collision with root package name */
    public final int f5582e = 50;

    public C0383e(G1 g12, f fVar, C0391m mVar) {
        C0382d dVar = new C0382d(mVar, 0);
        C0382d dVar2 = new C0382d(mVar, 1);
        this.f5579b = g12;
        this.f5578a = new e(this, fVar);
        this.f5580c = dVar;
        this.f5581d = dVar2;
    }
}
