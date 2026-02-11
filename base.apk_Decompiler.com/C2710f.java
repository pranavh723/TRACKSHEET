package u5;

import P5.d;
import Z4.t;
import android.support.v4.media.session.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m5.l;

/* renamed from: u5.f  reason: case insensitive filesystem */
public abstract class C2710f extends C2711g {
    public static String E(C2709e eVar, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("");
        int i6 = 0;
        for (Object next : eVar) {
            i6++;
            if (i6 > 1) {
                sb.append(str);
            }
            d.a(sb, next, (l) null);
        }
        sb.append("");
        return sb.toString();
    }

    public static List F(C2709e eVar) {
        Iterator it = eVar.iterator();
        if (!it.hasNext()) {
            return t.f7150r;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return b.y(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
