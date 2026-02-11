package io.flutter.embedding.engine.dart;

import java.nio.ByteBuffer;

public interface PlatformMessageHandler {
    void handleMessageFromDart(String str, ByteBuffer byteBuffer, int i6, long j);

    void handlePlatformMessageResponse(int i6, ByteBuffer byteBuffer);
}
