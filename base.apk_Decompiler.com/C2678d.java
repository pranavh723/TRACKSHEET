package u0;

import android.animation.ValueAnimator;

/* renamed from: u0.d  reason: case insensitive filesystem */
public final class C2678d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C2679e f21594a;

    public C2678d(C2679e eVar) {
        this.f21594a = eVar;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
        C2679e eVar = this.f21594a;
        eVar.f21598b.setAlpha(floatValue);
        eVar.f21599c.setAlpha(floatValue);
        eVar.f21609n.invalidate();
    }
}
