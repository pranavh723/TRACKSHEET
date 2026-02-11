package P1;

import android.content.DialogInterface;
import com.google.android.gms.internal.ads.Al;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: P1.h  reason: case insensitive filesystem */
public final /* synthetic */ class C0339h implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0341j f4549a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f4550b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f4551c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f4552d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f4553e;

    public /* synthetic */ C0339h(C0341j jVar, AtomicInteger atomicInteger, int i6, int i7, int i8) {
        this.f4549a = jVar;
        this.f4550b = atomicInteger;
        this.f4551c = i6;
        this.f4552d = i7;
        this.f4553e = i8;
    }

    public final void onClick(DialogInterface dialogInterface, int i6) {
        AtomicInteger atomicInteger = this.f4550b;
        int i7 = atomicInteger.get();
        C0341j jVar = this.f4549a;
        if (i7 != this.f4551c) {
            if (atomicInteger.get() == this.f4552d) {
                jVar.f4556b.j(Al.f8886s, true);
            } else if (atomicInteger.get() == this.f4553e) {
                jVar.f4556b.j(Al.f8887t, true);
            } else {
                jVar.f4556b.j(Al.f8885r, true);
            }
        }
        jVar.b();
    }
}
