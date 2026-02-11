package Z0;

import Q3.q;
import Y0.C0459b;
import androidx.work.impl.WorkDatabase;
import h1.k;
import java.util.List;

/* renamed from: Z0.g  reason: case insensitive filesystem */
public final /* synthetic */ class C0485g implements C0480b {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ k f7054r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ List f7055s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C0459b f7056t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ WorkDatabase f7057u;

    public /* synthetic */ C0485g(k kVar, List list, C0459b bVar, WorkDatabase workDatabase) {
        this.f7054r = kVar;
        this.f7055s = list;
        this.f7056t = bVar;
        this.f7057u = workDatabase;
    }

    public final void c(g1.k kVar, boolean z3) {
        this.f7054r.execute(new q(this.f7055s, kVar, this.f7056t, this.f7057u, 1));
    }
}
