package io.flutter.embedding.android;

import android.content.Context;
import android.graphics.Matrix;
import android.os.Build;
import android.util.TypedValue;
import android.view.InputDevice;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Map;

public class AndroidTouchProcessor {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final int BYTES_PER_FIELD = 8;
    static final int DEFAULT_HORIZONTAL_SCROLL_FACTOR = 48;
    static final int DEFAULT_VERTICAL_SCROLL_FACTOR = 48;
    private static final Matrix IDENTITY_TRANSFORM = new Matrix();
    private static final int IMPLICIT_VIEW_ID = 0;
    static final int POINTER_DATA_FIELD_COUNT = 36;
    private static final int POINTER_DATA_FLAG_BATCHED = 1;
    private static final String TAG = "AndroidTouchProcessor";
    private static final int TOOL_TYPE_BITS = 3;
    private static final int TOOL_TYPE_MASK = 7;
    private int cachedVerticalScrollFactor;
    private final MotionEventTracker motionEventTracker;
    private final Map<Integer, float[]> ongoingPans = new HashMap();
    private final FlutterRenderer renderer;
    private final boolean trackMotionEvents;

    public @interface PointerChange {
        public static final int ADD = 1;
        public static final int CANCEL = 0;
        public static final int DOWN = 4;
        public static final int HOVER = 3;
        public static final int MOVE = 5;
        public static final int PAN_ZOOM_END = 9;
        public static final int PAN_ZOOM_START = 7;
        public static final int PAN_ZOOM_UPDATE = 8;
        public static final int REMOVE = 2;
        public static final int UP = 6;
    }

    public @interface PointerDeviceKind {
        public static final int INVERTED_STYLUS = 3;
        public static final int MOUSE = 1;
        public static final int STYLUS = 2;
        public static final int TOUCH = 0;
        public static final int TRACKPAD = 4;
        public static final int UNKNOWN = 5;
    }

    public @interface PointerSignalKind {
        public static final int NONE = 0;
        public static final int SCALE = 3;
        public static final int SCROLL = 1;
        public static final int SCROLL_INERTIA_CANCEL = 2;
        public static final int UNKNOWN = 4;
    }

    public AndroidTouchProcessor(FlutterRenderer flutterRenderer, boolean z3) {
        this.renderer = flutterRenderer;
        this.motionEventTracker = MotionEventTracker.getInstance();
        this.trackMotionEvents = z3;
    }

    private void addPointerForIndex(MotionEvent motionEvent, int i6, int i7, int i8, Matrix matrix, ByteBuffer byteBuffer) {
        addPointerForIndex(motionEvent, i6, i7, i8, matrix, byteBuffer, (Context) null);
    }

    private float getHorizontalScrollFactor(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            return ViewConfiguration.get(context).getScaledHorizontalScrollFactor();
        }
        return (float) getVerticalScrollFactorPre26(context);
    }

    private int getPointerChangeForAction(int i6) {
        if (i6 == 0) {
            return 4;
        }
        if (i6 == 1) {
            return 6;
        }
        if (i6 == 5) {
            return 4;
        }
        if (i6 == 6) {
            return 6;
        }
        if (i6 == 2) {
            return 5;
        }
        if (i6 == 7) {
            return 3;
        }
        if (i6 == 3) {
            return 0;
        }
        return i6 == 8 ? 3 : -1;
    }

    private int getPointerChangeForPanZoom(int i6) {
        if (i6 == 4) {
            return 7;
        }
        if (i6 == 5) {
            return 8;
        }
        return (i6 == 6 || i6 == 0) ? 9 : -1;
    }

    private int getPointerDeviceTypeForToolType(int i6) {
        if (i6 == 1) {
            return 0;
        }
        if (i6 == 2) {
            return 2;
        }
        if (i6 != 3) {
            return i6 != 4 ? 5 : 3;
        }
        return 1;
    }

    private float getVerticalScrollFactor(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            return getVerticalScrollFactorAbove26(context);
        }
        return (float) getVerticalScrollFactorPre26(context);
    }

    private float getVerticalScrollFactorAbove26(Context context) {
        return ViewConfiguration.get(context).getScaledVerticalScrollFactor();
    }

    private int getVerticalScrollFactorPre26(Context context) {
        if (this.cachedVerticalScrollFactor == 0) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(16842829, typedValue, true)) {
                return 48;
            }
            this.cachedVerticalScrollFactor = (int) typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.cachedVerticalScrollFactor;
    }

    private int uniquePointerIdByType(MotionEvent motionEvent, int i6) {
        return (motionEvent.getToolType(i6) & 7) | (motionEvent.getPointerId(i6) << 3);
    }

    public boolean onGenericMotionEvent(MotionEvent motionEvent, Context context) {
        boolean z3;
        boolean isFromSource = motionEvent.isFromSource(2);
        if (motionEvent.getActionMasked() == 7 || motionEvent.getActionMasked() == 8) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!isFromSource || !z3) {
            return false;
        }
        int pointerChangeForAction = getPointerChangeForAction(motionEvent.getActionMasked());
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(motionEvent.getPointerCount() * 288);
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        addPointerForIndex(motionEvent, motionEvent.getActionIndex(), pointerChangeForAction, 0, IDENTITY_TRANSFORM, allocateDirect, context);
        if (allocateDirect.position() % 288 == 0) {
            this.renderer.dispatchPointerDataPacket(allocateDirect, allocateDirect.position());
            return true;
        }
        throw new AssertionError("Packet position is not on field boundary.");
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return onTouchEvent(motionEvent, IDENTITY_TRANSFORM);
    }

    private void addPointerForIndex(MotionEvent motionEvent, int i6, int i7, int i8, Matrix matrix, ByteBuffer byteBuffer, Context context) {
        int i9;
        int i10;
        long j;
        int i11;
        int i12;
        double d6;
        double d7;
        double d8;
        double d9;
        double d10;
        double d11;
        InputDevice.MotionRange motionRange;
        MotionEvent motionEvent2 = motionEvent;
        int i13 = i6;
        int i14 = i7;
        ByteBuffer byteBuffer2 = byteBuffer;
        Context context2 = context;
        if (i14 != -1) {
            int uniquePointerIdByType = uniquePointerIdByType(motionEvent, i6);
            int pointerDeviceTypeForToolType = getPointerDeviceTypeForToolType(motionEvent.getToolType(i6));
            float[] fArr = {motionEvent.getX(i6), motionEvent.getY(i6)};
            matrix.mapPoints(fArr);
            int i15 = uniquePointerIdByType;
            if (pointerDeviceTypeForToolType == 1) {
                i9 = 0;
                i10 = 1;
                j = (long) (motionEvent2.getButtonState() & 31);
                if (j == 0 && motionEvent2.getSource() == 8194 && i14 == 4) {
                    this.ongoingPans.put(Integer.valueOf(i15), fArr);
                }
            } else {
                i10 = 1;
                i9 = 0;
                j = pointerDeviceTypeForToolType == 2 ? (long) ((motionEvent2.getButtonState() >> 4) & 15) : 0;
            }
            boolean containsKey = this.ongoingPans.containsKey(Integer.valueOf(i15));
            if (containsKey) {
                i11 = getPointerChangeForPanZoom(i14);
                if (i11 == -1) {
                    return;
                }
            } else {
                i11 = -1;
            }
            long id = this.trackMotionEvents ? this.motionEventTracker.track(motionEvent2).getId() : 0;
            boolean z3 = containsKey;
            int i16 = motionEvent2.getActionMasked() == 8 ? i10 : i9;
            int i17 = i11;
            byteBuffer2.putLong(id);
            byteBuffer2.putLong(motionEvent2.getEventTime() * 1000);
            if (z3) {
                i12 = i17;
                byteBuffer2.putLong((long) i12);
                byteBuffer2.putLong(4);
            } else {
                i12 = i17;
                byteBuffer2.putLong((long) i14);
                byteBuffer2.putLong((long) pointerDeviceTypeForToolType);
            }
            byteBuffer2.putLong((long) i16);
            byteBuffer2.putLong((long) i15);
            byteBuffer2.putLong(0);
            if (z3) {
                float[] fArr2 = this.ongoingPans.get(Integer.valueOf(i15));
                byteBuffer2.putDouble((double) fArr2[i9]);
                byteBuffer2.putDouble((double) fArr2[i10]);
            } else {
                byteBuffer2.putDouble((double) fArr[i9]);
                byteBuffer2.putDouble((double) fArr[i10]);
            }
            byteBuffer2.putDouble(0.0d);
            byteBuffer2.putDouble(0.0d);
            byteBuffer2.putLong(j);
            byteBuffer2.putLong(0);
            byteBuffer2.putLong(0);
            byteBuffer2.putDouble((double) motionEvent.getPressure(i6));
            if (motionEvent2.getDevice() == null || (motionRange = motionEvent2.getDevice().getMotionRange(2)) == null) {
                d7 = 0.0d;
                d6 = 1.0d;
            } else {
                d7 = (double) motionRange.getMin();
                d6 = (double) motionRange.getMax();
            }
            byteBuffer2.putDouble(d7);
            byteBuffer2.putDouble(d6);
            if (pointerDeviceTypeForToolType == 2) {
                byteBuffer2.putDouble((double) motionEvent2.getAxisValue(24, i13));
                d8 = 0.0d;
                byteBuffer2.putDouble(0.0d);
            } else {
                d8 = 0.0d;
                byteBuffer2.putDouble(0.0d);
                byteBuffer2.putDouble(0.0d);
            }
            byteBuffer2.putDouble((double) motionEvent.getSize(i6));
            byteBuffer2.putDouble((double) motionEvent.getToolMajor(i6));
            byteBuffer2.putDouble((double) motionEvent.getToolMinor(i6));
            byteBuffer2.putDouble(d8);
            byteBuffer2.putDouble(d8);
            byteBuffer2.putDouble((double) motionEvent2.getAxisValue(8, i13));
            if (pointerDeviceTypeForToolType == 2) {
                byteBuffer2.putDouble((double) motionEvent2.getAxisValue(25, i13));
            } else {
                byteBuffer2.putDouble(d8);
            }
            byteBuffer2.putLong((long) i8);
            if (i16 == i10) {
                if (context2 != null) {
                    d11 = (double) getHorizontalScrollFactor(context2);
                    d10 = (double) getVerticalScrollFactor(context2);
                } else {
                    d11 = 48.0d;
                    d10 = 48.0d;
                }
                byteBuffer2.putDouble(d11 * ((double) (-motionEvent2.getAxisValue(10, i13))));
                byteBuffer2.putDouble(d10 * ((double) (-motionEvent2.getAxisValue(9, i13))));
            } else {
                byteBuffer2.putDouble(0.0d);
                byteBuffer2.putDouble(0.0d);
            }
            if (z3) {
                float[] fArr3 = this.ongoingPans.get(Integer.valueOf(i15));
                byteBuffer2.putDouble((double) (fArr[i9] - fArr3[i9]));
                byteBuffer2.putDouble((double) (fArr[1] - fArr3[1]));
                d9 = 0.0d;
            } else {
                d9 = 0.0d;
                byteBuffer2.putDouble(0.0d);
                byteBuffer2.putDouble(0.0d);
            }
            byteBuffer2.putDouble(d9);
            byteBuffer2.putDouble(d9);
            byteBuffer2.putDouble(1.0d);
            byteBuffer2.putDouble(d9);
            byteBuffer2.putLong(0);
            if (z3 && i12 == 9) {
                this.ongoingPans.remove(Integer.valueOf(i15));
            }
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent, Matrix matrix) {
        int actionMasked = motionEvent.getActionMasked();
        int pointerChangeForAction = getPointerChangeForAction(motionEvent.getActionMasked());
        boolean z3 = actionMasked == 0 || actionMasked == 5;
        boolean z6 = !z3 && (actionMasked == 1 || actionMasked == 6);
        int i6 = (!z6 || getPointerDeviceTypeForToolType(motionEvent.getToolType(motionEvent.getActionIndex())) != 0) ? 0 : 1;
        int pointerCount = motionEvent.getPointerCount();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect((pointerCount + i6) * 288);
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        if (z3) {
            addPointerForIndex(motionEvent, motionEvent.getActionIndex(), pointerChangeForAction, 0, matrix, allocateDirect);
        } else {
            int i7 = pointerChangeForAction;
            if (z6) {
                for (int i8 = 0; i8 < pointerCount; i8++) {
                    if (i8 != motionEvent.getActionIndex() && motionEvent.getToolType(i8) == 1) {
                        addPointerForIndex(motionEvent, i8, 5, 1, matrix, allocateDirect);
                    }
                }
                addPointerForIndex(motionEvent, motionEvent.getActionIndex(), i7, 0, matrix, allocateDirect);
                if (i6 != 0) {
                    addPointerForIndex(motionEvent, motionEvent.getActionIndex(), 2, 0, matrix, allocateDirect);
                }
            } else {
                int i9 = i7;
                for (int i10 = 0; i10 < pointerCount; i10++) {
                    addPointerForIndex(motionEvent, i10, i9, 0, matrix, allocateDirect);
                }
            }
        }
        if (allocateDirect.position() % 288 == 0) {
            this.renderer.dispatchPointerDataPacket(allocateDirect, allocateDirect.position());
            return true;
        }
        throw new AssertionError("Packet position is not on field boundary");
    }
}
