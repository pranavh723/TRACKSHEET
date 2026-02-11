package io.flutter.plugins.webviewflutter;

import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import n5.h;

class AndroidWebkitLibraryPigeonCodec extends StandardMessageCodec {
    public Object readValueOfType(byte b6, ByteBuffer byteBuffer) {
        h.e("buffer", byteBuffer);
        if (b6 == -127) {
            Long l5 = (Long) readValue(byteBuffer);
            if (l5 == null) {
                return null;
            }
            return FileChooserMode.Companion.ofRaw((int) l5.longValue());
        } else if (b6 == -126) {
            Long l6 = (Long) readValue(byteBuffer);
            if (l6 == null) {
                return null;
            }
            return ConsoleMessageLevel.Companion.ofRaw((int) l6.longValue());
        } else if (b6 == -125) {
            Long l7 = (Long) readValue(byteBuffer);
            if (l7 == null) {
                return null;
            }
            return OverScrollMode.Companion.ofRaw((int) l7.longValue());
        } else if (b6 == -124) {
            Long l8 = (Long) readValue(byteBuffer);
            if (l8 == null) {
                return null;
            }
            return SslErrorType.Companion.ofRaw((int) l8.longValue());
        } else if (b6 != -123) {
            return super.readValueOfType(b6, byteBuffer);
        } else {
            Long l9 = (Long) readValue(byteBuffer);
            if (l9 == null) {
                return null;
            }
            return MixedContentMode.Companion.ofRaw((int) l9.longValue());
        }
    }

    public void writeValue(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
        h.e("stream", byteArrayOutputStream);
        if (obj instanceof FileChooserMode) {
            byteArrayOutputStream.write(129);
            writeValue(byteArrayOutputStream, Long.valueOf((long) ((FileChooserMode) obj).getRaw()));
        } else if (obj instanceof ConsoleMessageLevel) {
            byteArrayOutputStream.write(130);
            writeValue(byteArrayOutputStream, Long.valueOf((long) ((ConsoleMessageLevel) obj).getRaw()));
        } else if (obj instanceof OverScrollMode) {
            byteArrayOutputStream.write(131);
            writeValue(byteArrayOutputStream, Long.valueOf((long) ((OverScrollMode) obj).getRaw()));
        } else if (obj instanceof SslErrorType) {
            byteArrayOutputStream.write(132);
            writeValue(byteArrayOutputStream, Long.valueOf((long) ((SslErrorType) obj).getRaw()));
        } else if (obj instanceof MixedContentMode) {
            byteArrayOutputStream.write(133);
            writeValue(byteArrayOutputStream, Long.valueOf((long) ((MixedContentMode) obj).getRaw()));
        } else {
            super.writeValue(byteArrayOutputStream, obj);
        }
    }
}
