package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.s  reason: case insensitive filesystem */
public final class C2164s implements L {

    /* renamed from: b  reason: collision with root package name */
    public static final C2164s f18764b = new C2164s(0);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f18765a;

    public /* synthetic */ C2164s(int i6) {
        this.f18765a = i6;
    }

    public final W a(Class cls) {
        switch (this.f18765a) {
            case 0:
                Class<C2167v> cls2 = C2167v.class;
                if (cls2.isAssignableFrom(cls)) {
                    try {
                        return (W) C2167v.k(cls.asSubclass(cls2)).j(3);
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
        switch (this.f18765a) {
            case 0:
                return C2167v.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
