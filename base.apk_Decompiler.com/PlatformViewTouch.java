package io.flutter.embedding.engine.systemchannels;

public class PlatformViewTouch {
    public final int action;
    public final int buttonState;
    public final int deviceId;
    public final Number downTime;
    public final int edgeFlags;
    public final Number eventTime;
    public final int flags;
    public final int metaState;
    public final long motionEventId;
    public final int pointerCount;
    public final Object rawPointerCoords;
    public final Object rawPointerPropertiesList;
    public final int source;
    public final int viewId;
    public final float xPrecision;
    public final float yPrecision;

    public PlatformViewTouch(int i6, Number number, Number number2, int i7, int i8, Object obj, Object obj2, int i9, int i10, float f6, float f7, int i11, int i12, int i13, int i14, long j) {
        this.viewId = i6;
        this.downTime = number;
        this.eventTime = number2;
        this.action = i7;
        this.pointerCount = i8;
        this.rawPointerPropertiesList = obj;
        this.rawPointerCoords = obj2;
        this.metaState = i9;
        this.buttonState = i10;
        this.xPrecision = f6;
        this.yPrecision = f7;
        this.deviceId = i11;
        this.edgeFlags = i12;
        this.source = i13;
        this.flags = i14;
        this.motionEventId = j;
    }
}
