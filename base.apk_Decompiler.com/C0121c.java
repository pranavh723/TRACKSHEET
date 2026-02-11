package J0;

import N.H;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import java.lang.reflect.Field;

/* renamed from: J0.c  reason: case insensitive filesystem */
public final class C0121c extends Property {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2411a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0121c(int i6, Class cls, String str) {
        super(cls, str);
        this.f2411a = i6;
    }

    public final Object get(Object obj) {
        switch (this.f2411a) {
            case 0:
                C0124f fVar = (C0124f) obj;
                return null;
            case 1:
                C0124f fVar2 = (C0124f) obj;
                return null;
            case 2:
                View view = (View) obj;
                return null;
            case 3:
                View view2 = (View) obj;
                return null;
            case 4:
                View view3 = (View) obj;
                return null;
            case 5:
                return Float.valueOf(B.f2387a.n((View) obj));
            case 6:
                Field field = H.f3262a;
                return ((View) obj).getClipBounds();
            default:
                return Float.valueOf(((SwitchCompat) obj).f7476Q);
        }
    }

    public final void set(Object obj, Object obj2) {
        switch (this.f2411a) {
            case 0:
                C0124f fVar = (C0124f) obj;
                PointF pointF = (PointF) obj2;
                fVar.getClass();
                fVar.f2414a = Math.round(pointF.x);
                int round = Math.round(pointF.y);
                fVar.f2415b = round;
                int i6 = fVar.f2419f + 1;
                fVar.f2419f = i6;
                if (i6 == fVar.f2420g) {
                    B.a(fVar.f2418e, fVar.f2414a, round, fVar.f2416c, fVar.f2417d);
                    fVar.f2419f = 0;
                    fVar.f2420g = 0;
                    return;
                }
                return;
            case 1:
                C0124f fVar2 = (C0124f) obj;
                PointF pointF2 = (PointF) obj2;
                fVar2.getClass();
                fVar2.f2416c = Math.round(pointF2.x);
                int round2 = Math.round(pointF2.y);
                fVar2.f2417d = round2;
                int i7 = fVar2.f2420g + 1;
                fVar2.f2420g = i7;
                if (fVar2.f2419f == i7) {
                    B.a(fVar2.f2418e, fVar2.f2414a, fVar2.f2415b, fVar2.f2416c, round2);
                    fVar2.f2419f = 0;
                    fVar2.f2420g = 0;
                    return;
                }
                return;
            case 2:
                View view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                B.a(view, view.getLeft(), view.getTop(), Math.round(pointF3.x), Math.round(pointF3.y));
                return;
            case 3:
                View view2 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                B.a(view2, Math.round(pointF4.x), Math.round(pointF4.y), view2.getRight(), view2.getBottom());
                return;
            case 4:
                View view3 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int round3 = Math.round(pointF5.x);
                int round4 = Math.round(pointF5.y);
                B.a(view3, round3, round4, view3.getWidth() + round3, view3.getHeight() + round4);
                return;
            case 5:
                float floatValue = ((Float) obj2).floatValue();
                B.f2387a.s((View) obj, floatValue);
                return;
            case 6:
                Field field = H.f3262a;
                ((View) obj).setClipBounds((Rect) obj2);
                return;
            default:
                ((SwitchCompat) obj).setThumbPosition(((Float) obj2).floatValue());
                return;
        }
    }
}
