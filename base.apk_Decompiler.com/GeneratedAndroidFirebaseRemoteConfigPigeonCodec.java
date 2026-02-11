package io.flutter.plugins.firebase.firebaseremoteconfig;

import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import n5.h;

class GeneratedAndroidFirebaseRemoteConfigPigeonCodec extends StandardMessageCodec {
    public Object readValueOfType(byte b6, ByteBuffer byteBuffer) {
        List list;
        h.e("buffer", byteBuffer);
        if (b6 != -127) {
            return super.readValueOfType(b6, byteBuffer);
        }
        Object readValue = readValue(byteBuffer);
        if (readValue instanceof List) {
            list = (List) readValue;
        } else {
            list = null;
        }
        if (list != null) {
            return RemoteConfigPigeonSettings.Companion.fromList(list);
        }
        return null;
    }

    public void writeValue(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
        h.e("stream", byteArrayOutputStream);
        if (obj instanceof RemoteConfigPigeonSettings) {
            byteArrayOutputStream.write(129);
            writeValue(byteArrayOutputStream, ((RemoteConfigPigeonSettings) obj).toList());
            return;
        }
        super.writeValue(byteArrayOutputStream, obj);
    }
}
