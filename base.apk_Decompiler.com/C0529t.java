package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.t  reason: case insensitive filesystem */
public final class C0529t implements L {

    /* renamed from: b  reason: collision with root package name */
    public static final C0529t f7771b = new C0529t(0);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7772a;

    public /* synthetic */ C0529t(int i6) {
        this.f7772a = i6;
    }

    public final V a(Class cls) {
        switch (this.f7772a) {
            case 0:
                Class<C0532w> cls2 = C0532w.class;
                if (cls2.isAssignableFrom(cls)) {
                    try {
                        return (V) C0532w.d(cls.asSubclass(cls2)).c(3);
                    } catch (Exception e4) {
                        throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e4);
                    }
                } else {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    public final boolean b(Class cls) {
        switch (this.f7772a) {
            case 0:
                return C0532w.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
