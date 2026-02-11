package o4;

import android.os.Message;
import com.google.android.gms.internal.measurement.C2051g2;
import java.util.Comparator;

/* renamed from: o4.Y  reason: case insensitive filesystem */
public final class C2530Y implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return C2051g2.e(Long.valueOf(((Message) obj).getWhen()), Long.valueOf(((Message) obj2).getWhen()));
    }
}
