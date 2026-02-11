package u0;

import B0.i;
import J.g;
import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.ads.C0920b;
import com.google.android.gms.internal.ads.Gm;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* renamed from: u0.g  reason: case insensitive filesystem */
public final class C2681g implements Runnable {

    /* renamed from: v  reason: collision with root package name */
    public static final ThreadLocal f21624v = new ThreadLocal();

    /* renamed from: w  reason: collision with root package name */
    public static final i f21625w = new i(5);

    /* renamed from: r  reason: collision with root package name */
    public ArrayList f21626r;

    /* renamed from: s  reason: collision with root package name */
    public long f21627s;

    /* renamed from: t  reason: collision with root package name */
    public long f21628t;

    /* renamed from: u  reason: collision with root package name */
    public ArrayList f21629u;

    public final void a(RecyclerView recyclerView, int i6, int i7) {
        if (recyclerView.f8310D && this.f21627s == 0) {
            this.f21627s = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        C0920b bVar = recyclerView.n0;
        bVar.f13333a = i6;
        bVar.f13334b = i7;
    }

    public final void b(long j) {
        C2680f fVar;
        RecyclerView recyclerView;
        ArrayList arrayList = this.f21626r;
        int size = arrayList.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            RecyclerView recyclerView2 = (RecyclerView) arrayList.get(i7);
            if (recyclerView2.getWindowVisibility() == 0) {
                C0920b bVar = recyclerView2.n0;
                bVar.f13335c = 0;
                i6 += bVar.f13335c;
            }
        }
        ArrayList arrayList2 = this.f21629u;
        arrayList2.ensureCapacity(i6);
        for (int i8 = 0; i8 < size; i8++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList.get(i8);
            if (recyclerView3.getWindowVisibility() == 0) {
                C0920b bVar2 = recyclerView3.n0;
                Math.abs(bVar2.f13333a);
                Math.abs(bVar2.f13334b);
                if (bVar2.f13335c * 2 > 0) {
                    if (arrayList2.size() <= 0) {
                        arrayList2.add(new Object());
                    } else {
                        C2680f fVar2 = (C2680f) arrayList2.get(0);
                    }
                    throw null;
                }
            }
        }
        Collections.sort(arrayList2, f21625w);
        if (arrayList2.size() > 0 && (recyclerView = fVar.f21622d) != null) {
            int i9 = (fVar = (C2680f) arrayList2.get(0)).f21623e;
            if (recyclerView.f8348u.s() <= 0) {
                Gm gm = recyclerView.f8342r;
                try {
                    recyclerView.f8318N++;
                    gm.a(i9);
                    throw null;
                } catch (Throwable th) {
                    int i10 = recyclerView.f8318N - 1;
                    recyclerView.f8318N = i10;
                    if (i10 < 1) {
                        recyclerView.f8318N = 0;
                    }
                    throw th;
                }
            } else {
                RecyclerView.j(recyclerView.f8348u.r(0));
                throw null;
            }
        }
    }

    public final void run() {
        try {
            int i6 = g.f2383a;
            Trace.beginSection("RV Prefetch");
            ArrayList arrayList = this.f21626r;
            if (arrayList.isEmpty()) {
                this.f21627s = 0;
                Trace.endSection();
                return;
            }
            int size = arrayList.size();
            long j = 0;
            for (int i7 = 0; i7 < size; i7++) {
                RecyclerView recyclerView = (RecyclerView) arrayList.get(i7);
                if (recyclerView.getWindowVisibility() == 0) {
                    j = Math.max(recyclerView.getDrawingTime(), j);
                }
            }
            if (j == 0) {
                this.f21627s = 0;
                Trace.endSection();
                return;
            }
            b(TimeUnit.MILLISECONDS.toNanos(j) + this.f21628t);
            this.f21627s = 0;
            Trace.endSection();
        } catch (Throwable th) {
            this.f21627s = 0;
            int i8 = g.f2383a;
            Trace.endSection();
            throw th;
        }
    }
}
