package io.flutter.plugins.sharedpreferences;

import Z4.j;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.util.Set;
import n5.h;

public final class StringListObjectInputStream extends ObjectInputStream {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public StringListObjectInputStream(InputStream inputStream) {
        super(inputStream);
        h.e("input", inputStream);
    }

    public Class<?> resolveClass(ObjectStreamClass objectStreamClass) {
        String str;
        Set K4 = j.K(new String[]{"java.util.Arrays$ArrayList", "java.util.ArrayList", "java.lang.String", "[Ljava.lang.String;"});
        if (objectStreamClass != null) {
            str = objectStreamClass.getName();
        } else {
            str = null;
        }
        if (str == null || K4.contains(str)) {
            return super.resolveClass(objectStreamClass);
        }
        throw new ClassNotFoundException(objectStreamClass.getName());
    }
}
