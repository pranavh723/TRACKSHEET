package io.flutter.plugins.sharedpreferences;

import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import n5.h;

public final class ListEncoder implements SharedPreferencesListEncoder {
    public List<String> decode(String str) {
        h.e("listString", str);
        Object readObject = new StringListObjectInputStream(new ByteArrayInputStream(Base64.decode(str, 0))).readObject();
        h.c("null cannot be cast to non-null type kotlin.collections.List<*>", readObject);
        ArrayList arrayList = new ArrayList();
        for (Object next : (List) readObject) {
            if (next instanceof String) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public String encode(List<String> list) {
        h.e("list", list);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
        objectOutputStream.writeObject(list);
        objectOutputStream.flush();
        String encodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        h.d("encodeToString(...)", encodeToString);
        return encodeToString;
    }
}
