package q2;

import A.d;
import android.os.Parcel;
import com.google.android.gms.internal.ads.D5;
import p2.C2573a;
import p2.C2574b;
import v2.C2752a;

/* renamed from: q2.i  reason: case insensitive filesystem */
public final class C2604i extends D5 {
    public final C2573a F3(C2574b bVar, String str, int i6) {
        Parcel R6 = R();
        C2752a.c(R6, bVar);
        R6.writeString(str);
        R6.writeInt(i6);
        return d.n(N(R6, 2));
    }

    public final C2573a b4(C2574b bVar, String str, int i6, C2574b bVar2) {
        Parcel R6 = R();
        C2752a.c(R6, bVar);
        R6.writeString(str);
        R6.writeInt(i6);
        C2752a.c(R6, bVar2);
        return d.n(N(R6, 8));
    }

    public final C2573a c4(C2574b bVar, String str, int i6) {
        Parcel R6 = R();
        C2752a.c(R6, bVar);
        R6.writeString(str);
        R6.writeInt(i6);
        return d.n(N(R6, 4));
    }
}
