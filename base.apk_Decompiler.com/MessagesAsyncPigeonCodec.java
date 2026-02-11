package io.flutter.plugins.sharedpreferences;

import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import n5.h;

class MessagesAsyncPigeonCodec extends StandardMessageCodec {
    public Object readValueOfType(byte b6, ByteBuffer byteBuffer) {
        List list;
        List list2;
        h.e("buffer", byteBuffer);
        if (b6 == -127) {
            Long l5 = (Long) readValue(byteBuffer);
            if (l5 == null) {
                return null;
            }
            return StringListLookupResultType.Companion.ofRaw((int) l5.longValue());
        } else if (b6 == -126) {
            Object readValue = readValue(byteBuffer);
            if (readValue instanceof List) {
                list2 = (List) readValue;
            } else {
                list2 = null;
            }
            if (list2 != null) {
                return SharedPreferencesPigeonOptions.Companion.fromList(list2);
            }
            return null;
        } else if (b6 != -125) {
            return super.readValueOfType(b6, byteBuffer);
        } else {
            Object readValue2 = readValue(byteBuffer);
            if (readValue2 instanceof List) {
                list = (List) readValue2;
            } else {
                list = null;
            }
            if (list != null) {
                return StringListResult.Companion.fromList(list);
            }
            return null;
        }
    }

    public void writeValue(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
        h.e("stream", byteArrayOutputStream);
        if (obj instanceof StringListLookupResultType) {
            byteArrayOutputStream.write(129);
            writeValue(byteArrayOutputStream, Long.valueOf((long) ((StringListLookupResultType) obj).getRaw()));
        } else if (obj instanceof SharedPreferencesPigeonOptions) {
            byteArrayOutputStream.write(130);
            writeValue(byteArrayOutputStream, ((SharedPreferencesPigeonOptions) obj).toList());
        } else if (obj instanceof StringListResult) {
            byteArrayOutputStream.write(131);
            writeValue(byteArrayOutputStream, ((StringListResult) obj).toList());
        } else {
            super.writeValue(byteArrayOutputStream, obj);
        }
    }
}
