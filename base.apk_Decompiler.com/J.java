package N3;

import Y0.P;
import com.google.android.gms.internal.ads.C1285jD;
import x3.u0;

public final class J extends C1285jD {

    /* renamed from: r  reason: collision with root package name */
    public final I f3407r;

    public J(String str, I i6) {
        super(str);
        P.d("Provided message must not be null.", str);
        u0.l("A FirebaseFirestoreException should never be thrown for OK", i6 != I.OK, new Object[0]);
        this.f3407r = i6;
    }

    public J(String str, I i6, Exception exc) {
        super(str, exc);
        P.d("Provided message must not be null.", str);
        u0.l("A FirebaseFirestoreException should never be thrown for OK", i6 != I.OK, new Object[0]);
        P.d("Provided code must not be null.", i6);
        this.f3407r = i6;
    }
}
