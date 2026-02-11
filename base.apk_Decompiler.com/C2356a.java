package i5;

/* renamed from: i5.a  reason: case insensitive filesystem */
public abstract class C2356a {

    /* renamed from: a  reason: collision with root package name */
    public static final Integer f19948a;

    static {
        Integer num;
        Integer num2 = null;
        try {
            Object obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get((Object) null);
            if (obj instanceof Integer) {
                num = (Integer) obj;
                if (num != null && num.intValue() > 0) {
                    num2 = num;
                }
                f19948a = num2;
            }
        } catch (Throwable unused) {
        }
        num = null;
        num2 = num;
        f19948a = num2;
    }
}
