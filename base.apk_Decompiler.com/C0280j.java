package O4;

import A.j;
import B2.C0026e0;
import M4.o0;
import M4.p0;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: O4.j  reason: case insensitive filesystem */
public final class C0280j {

    /* renamed from: e  reason: collision with root package name */
    public static final Logger f4147e = Logger.getLogger(C0280j.class.getName());

    /* renamed from: a  reason: collision with root package name */
    public final O0 f4148a;

    /* renamed from: b  reason: collision with root package name */
    public final p0 f4149b;

    /* renamed from: c  reason: collision with root package name */
    public U f4150c;

    /* renamed from: d  reason: collision with root package name */
    public j f4151d;

    public C0280j(d2 d2Var, O0 o02, p0 p0Var) {
        this.f4148a = o02;
        this.f4149b = p0Var;
    }

    public final void a(C0026e0 e0Var) {
        this.f4149b.d();
        if (this.f4150c == null) {
            this.f4150c = d2.e();
        }
        j jVar = this.f4151d;
        if (jVar != null) {
            o0 o0Var = (o0) jVar.f99s;
            if (!o0Var.f3201t && !o0Var.f3200s) {
                return;
            }
        }
        long a6 = this.f4150c.a();
        this.f4151d = this.f4149b.c(e0Var, a6, TimeUnit.NANOSECONDS, this.f4148a);
        f4147e.log(Level.FINE, "Scheduling DNS resolution backoff for {0}ns", Long.valueOf(a6));
    }
}
