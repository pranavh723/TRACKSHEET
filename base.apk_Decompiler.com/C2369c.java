package j1;

import Y0.z;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import c1.m;
import e5.C2250c;
import g1.r;

/* renamed from: j1.c  reason: case insensitive filesystem */
public final class C2369c extends C2250c {

    /* renamed from: r  reason: collision with root package name */
    public /* synthetic */ Object f20182r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ ConstraintTrackingWorker f20183s;

    /* renamed from: t  reason: collision with root package name */
    public int f20184t;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2369c(ConstraintTrackingWorker constraintTrackingWorker, C2250c cVar) {
        super(cVar);
        this.f20183s = constraintTrackingWorker;
    }

    public final Object invokeSuspend(Object obj) {
        this.f20182r = obj;
        this.f20184t |= Integer.MIN_VALUE;
        return ConstraintTrackingWorker.c(this.f20183s, (z) null, (m) null, (r) null, this);
    }
}
