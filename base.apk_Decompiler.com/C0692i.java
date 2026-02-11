package c5;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.Serializable;
import m5.p;
import n5.h;

/* renamed from: c5.i  reason: case insensitive filesystem */
public final class C0692i implements C0691h, Serializable {

    /* renamed from: r  reason: collision with root package name */
    public static final C0692i f8569r = new Object();

    public final C0689f B(C0690g gVar) {
        h.e(Constants.KEY, gVar);
        return null;
    }

    public final C0691h P(C0690g gVar) {
        h.e(Constants.KEY, gVar);
        return this;
    }

    public final int hashCode() {
        return 0;
    }

    public final C0691h r(C0691h hVar) {
        h.e("context", hVar);
        return hVar;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }

    public final Object p(Object obj, p pVar) {
        return obj;
    }
}
