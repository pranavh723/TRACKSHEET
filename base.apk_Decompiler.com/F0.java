package B2;

import android.os.Bundle;
import java.util.Objects;
import java.util.concurrent.Callable;

public final class F0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f628a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ h2 f629b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Bundle f630c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ I0 f631d;

    public F0(I0 i02, h2 h2Var, Bundle bundle, int i6) {
        this.f628a = i6;
        switch (i6) {
            case 1:
                this.f629b = h2Var;
                this.f630c = bundle;
                Objects.requireNonNull(i02);
                this.f631d = i02;
                return;
            default:
                this.f629b = h2Var;
                this.f630c = bundle;
                Objects.requireNonNull(i02);
                this.f631d = i02;
                return;
        }
    }

    public final /* synthetic */ Object call() {
        switch (this.f628a) {
            case 0:
                I0 i02 = this.f631d;
                i02.f761r.A();
                return i02.f761r.b0(this.f629b, this.f630c);
            default:
                I0 i03 = this.f631d;
                i03.f761r.A();
                return i03.f761r.b0(this.f629b, this.f630c);
        }
    }
}
