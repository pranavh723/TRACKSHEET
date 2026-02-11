package io.flutter.embedding.android;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class KeyData {
    private static final int BYTES_PER_FIELD = 8;
    public static final String CHANNEL = "flutter/keydata";
    private static final int FIELD_COUNT = 6;
    private static final String TAG = "KeyData";
    String character;
    DeviceType deviceType;
    long logicalKey;
    long physicalKey;
    boolean synthesized;
    long timestamp;
    Type type;

    public enum DeviceType {
        kKeyboard(0),
        kDirectionalPad(1),
        kGamepad(2),
        kJoystick(3),
        kHdmi(4);
        
        private final long value;

        private DeviceType(long j) {
            this.value = j;
        }

        public static DeviceType fromLong(long j) {
            int i6 = (int) j;
            if (i6 == 0) {
                return kKeyboard;
            }
            if (i6 == 1) {
                return kDirectionalPad;
            }
            if (i6 == 2) {
                return kGamepad;
            }
            if (i6 == 3) {
                return kJoystick;
            }
            if (i6 == 4) {
                return kHdmi;
            }
            throw new AssertionError("Unexpected DeviceType value");
        }

        public long getValue() {
            return this.value;
        }
    }

    public enum Type {
        kDown(0),
        kUp(1),
        kRepeat(2);
        
        private long value;

        private Type(long j) {
            this.value = j;
        }

        public static Type fromLong(long j) {
            int i6 = (int) j;
            if (i6 == 0) {
                return kDown;
            }
            if (i6 == 1) {
                return kUp;
            }
            if (i6 == 2) {
                return kRepeat;
            }
            throw new AssertionError("Unexpected Type value");
        }

        public long getValue() {
            return this.value;
        }
    }

    public KeyData() {
    }

    public ByteBuffer toBytes() {
        byte[] bArr;
        int i6;
        long j;
        try {
            String str = this.character;
            if (str == null) {
                bArr = null;
            } else {
                bArr = str.getBytes("UTF-8");
            }
            if (bArr == null) {
                i6 = 0;
            } else {
                i6 = bArr.length;
            }
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i6 + 56);
            allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
            allocateDirect.putLong((long) i6);
            allocateDirect.putLong(this.timestamp);
            allocateDirect.putLong(this.type.getValue());
            allocateDirect.putLong(this.physicalKey);
            allocateDirect.putLong(this.logicalKey);
            if (this.synthesized) {
                j = 1;
            } else {
                j = 0;
            }
            allocateDirect.putLong(j);
            allocateDirect.putLong(this.deviceType.getValue());
            if (bArr != null) {
                allocateDirect.put(bArr);
            }
            return allocateDirect;
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError("UTF-8 not supported");
        }
    }

    public KeyData(ByteBuffer byteBuffer) {
        long j = byteBuffer.getLong();
        this.timestamp = byteBuffer.getLong();
        this.type = Type.fromLong(byteBuffer.getLong());
        this.physicalKey = byteBuffer.getLong();
        this.logicalKey = byteBuffer.getLong();
        this.synthesized = byteBuffer.getLong() != 0;
        this.deviceType = DeviceType.fromLong(byteBuffer.getLong());
        if (((long) byteBuffer.remaining()) == j) {
            this.character = null;
            if (j != 0) {
                int i6 = (int) j;
                byte[] bArr = new byte[i6];
                byteBuffer.get(bArr, 0, i6);
                try {
                    this.character = new String(bArr, "UTF-8");
                } catch (UnsupportedEncodingException unused) {
                    throw new AssertionError("UTF-8 unsupported");
                }
            }
        } else {
            throw new AssertionError(String.format("Unexpected char length: charSize is %d while buffer has position %d, capacity %d, limit %d", new Object[]{Long.valueOf(j), Integer.valueOf(byteBuffer.position()), Integer.valueOf(byteBuffer.capacity()), Integer.valueOf(byteBuffer.limit())}));
        }
    }
}
