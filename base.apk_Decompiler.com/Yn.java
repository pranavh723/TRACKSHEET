package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.ArrayList;

public final class Yn {

    /* renamed from: b  reason: collision with root package name */
    public static final ArrayList f12947b = new ArrayList(50);

    /* renamed from: a  reason: collision with root package name */
    public final Handler f12948a;

    public Yn(Handler handler) {
        this.f12948a = handler;
    }

    public static /* bridge */ /* synthetic */ void d(Jn jn) {
        ArrayList arrayList = f12947b;
        synchronized (arrayList) {
            if (arrayList.size() < 50) {
                arrayList.add(jn);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: com.google.android.gms.internal.ads.Jn} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: com.google.android.gms.internal.ads.Jn} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: com.google.android.gms.internal.ads.Jn} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.Jn e() {
        /*
            java.util.ArrayList r0 = f12947b
            monitor-enter(r0)
            boolean r1 = r0.isEmpty()     // Catch:{ all -> 0x000f }
            if (r1 == 0) goto L_0x0011
            com.google.android.gms.internal.ads.Jn r1 = new com.google.android.gms.internal.ads.Jn     // Catch:{ all -> 0x000f }
            r1.<init>()     // Catch:{ all -> 0x000f }
            goto L_0x001d
        L_0x000f:
            r1 = move-exception
            goto L_0x001f
        L_0x0011:
            int r1 = r0.size()     // Catch:{ all -> 0x000f }
            int r1 = r1 + -1
            java.lang.Object r1 = r0.remove(r1)     // Catch:{ all -> 0x000f }
            com.google.android.gms.internal.ads.Jn r1 = (com.google.android.gms.internal.ads.Jn) r1     // Catch:{ all -> 0x000f }
        L_0x001d:
            monitor-exit(r0)     // Catch:{ all -> 0x000f }
            return r1
        L_0x001f:
            monitor-exit(r0)     // Catch:{ all -> 0x000f }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Yn.e():com.google.android.gms.internal.ads.Jn");
    }

    public final Jn a(int i6, Object obj) {
        Jn e4 = e();
        e4.f10452a = this.f12948a.obtainMessage(i6, obj);
        return e4;
    }

    public final boolean b(Runnable runnable) {
        return this.f12948a.post(runnable);
    }

    public final boolean c(int i6) {
        return this.f12948a.sendEmptyMessage(i6);
    }
}
