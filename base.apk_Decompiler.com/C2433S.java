package n;

import android.widget.AbsListView;
import java.lang.reflect.Field;

/* renamed from: n.S  reason: case insensitive filesystem */
public abstract class C2433S {

    /* renamed from: a  reason: collision with root package name */
    public static final Field f20653a;

    static {
        Field field = null;
        try {
            field = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            field.setAccessible(true);
        } catch (NoSuchFieldException e4) {
            e4.printStackTrace();
        }
        f20653a = field;
    }
}
