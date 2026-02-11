package com.google.android.gms.internal.ads;

import C.C0105o;
import android.content.pm.ApkChecksum;
import android.content.pm.PackageManager$OnChecksumsReadyListener;
import java.util.List;

public final class F4 implements PackageManager$OnChecksumsReadyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9576a;

    /* renamed from: b  reason: collision with root package name */
    public final Bw f9577b;

    public /* synthetic */ F4(Bw bw) {
        this.f9576a = 1;
        this.f9577b = bw;
    }

    public final void onChecksumsReady(List list) {
        int i6 = 0;
        Bw bw = this.f9577b;
        switch (this.f9576a) {
            case 0:
                if (list == null) {
                    bw.f("");
                    return;
                }
                try {
                    int size = list.size();
                    while (i6 < size) {
                        ApkChecksum c2 = C0105o.c(list.get(i6));
                        if (c2.getType() == 8) {
                            C1837vv d6 = C1837vv.f17312d.d();
                            byte[] A2 = c2.getValue();
                            bw.f(d6.g(A2.length, A2));
                            return;
                        }
                        i6++;
                    }
                } catch (Throwable unused) {
                }
                bw.f("");
                return;
            default:
                if (list == null) {
                    bw.f((Object) null);
                    return;
                }
                try {
                    int size2 = list.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        ApkChecksum c6 = C0105o.c(list.get(i7));
                        if (c6.getType() == 8) {
                            byte[] A6 = c6.getValue();
                            char[] cArr = C1277j5.f14660a;
                            int length = A6.length;
                            char[] cArr2 = new char[(length + length)];
                            while (i6 < A6.length) {
                                byte b6 = A6[i6];
                                char[] cArr3 = C1277j5.f14660a;
                                int i8 = i6 + i6;
                                cArr2[i8] = cArr3[(b6 & 255) >>> 4];
                                cArr2[i8 + 1] = cArr3[b6 & 15];
                                i6++;
                            }
                            bw.f(new String(cArr2));
                            return;
                        }
                    }
                    bw.f((Object) null);
                    return;
                } catch (Throwable unused2) {
                    bw.f((Object) null);
                    return;
                }
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.Bw, java.lang.Object] */
    public F4() {
        this.f9576a = 0;
        this.f9577b = new Object();
    }
}
