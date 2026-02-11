package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.i  reason: case insensitive filesystem */
public final class C1229i {

    /* renamed from: a  reason: collision with root package name */
    public final C1185h f14485a;

    public C1229i(C1185h hVar) {
        this.f14485a = hVar;
    }

    public final void a() {
        Exception exc;
        try {
            ((C1229i) Class.forName("androidx.media3.effect.PreviewingSingleInputVideoGraph$Factory").getConstructor(new Class[]{C0717Dd.class}).newInstance(new Object[]{this.f14485a})).a();
        } catch (Exception e4) {
            if (e4 instanceof C1556pd) {
                exc = (C1556pd) e4;
            } else {
                exc = new Exception(e4);
            }
            throw exc;
        }
    }
}
