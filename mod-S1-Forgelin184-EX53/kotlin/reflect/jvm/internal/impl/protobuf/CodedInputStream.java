// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import java.io.IOException;
import java.io.InputStream;

public final class CodedInputStream
{
    private final byte[] buffer;
    private final boolean bufferIsImmutable;
    private int bufferSize;
    private int bufferSizeAfterLimit;
    private int bufferPos;
    private final InputStream input;
    private int lastTag;
    private boolean enableAliasing;
    private int totalBytesRetired;
    private int currentLimit;
    private int recursionDepth;
    private int recursionLimit;
    private int sizeLimit;
    private RefillCallback refillCallback;
    
    public static CodedInputStream newInstance(final InputStream input) {
        return new CodedInputStream(input);
    }
    
    static CodedInputStream newInstance(final LiteralByteString byteString) {
        final CodedInputStream result = new CodedInputStream(byteString);
        try {
            result.pushLimit(byteString.size());
        }
        catch (final InvalidProtocolBufferException ex) {
            throw new IllegalArgumentException(ex);
        }
        return result;
    }
    
    public int readTag() throws IOException {
        if (this.isAtEnd()) {
            return this.lastTag = 0;
        }
        this.lastTag = this.readRawVarint32();
        if (WireFormat.getTagFieldNumber(this.lastTag) == 0) {
            throw InvalidProtocolBufferException.invalidTag();
        }
        return this.lastTag;
    }
    
    public void checkLastTagWas(final int value) throws InvalidProtocolBufferException {
        if (this.lastTag != value) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }
    
    public boolean skipField(final int tag, final CodedOutputStream output) throws IOException {
        switch (WireFormat.getTagWireType(tag)) {
            case 0: {
                final long value = this.readInt64();
                output.writeRawVarint32(tag);
                output.writeUInt64NoTag(value);
                return true;
            }
            case 1: {
                final long value = this.readRawLittleEndian64();
                output.writeRawVarint32(tag);
                output.writeFixed64NoTag(value);
                return true;
            }
            case 2: {
                final ByteString value2 = this.readBytes();
                output.writeRawVarint32(tag);
                output.writeBytesNoTag(value2);
                return true;
            }
            case 3: {
                output.writeRawVarint32(tag);
                this.skipMessage(output);
                final int endtag = WireFormat.makeTag(WireFormat.getTagFieldNumber(tag), 4);
                this.checkLastTagWas(endtag);
                output.writeRawVarint32(endtag);
                return true;
            }
            case 4: {
                return false;
            }
            case 5: {
                final int value3 = this.readRawLittleEndian32();
                output.writeRawVarint32(tag);
                output.writeFixed32NoTag(value3);
                return true;
            }
            default: {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }
    
    public void skipMessage(final CodedOutputStream output) throws IOException {
        int tag;
        do {
            tag = this.readTag();
        } while (tag != 0 && this.skipField(tag, output));
    }
    
    public double readDouble() throws IOException {
        return Double.longBitsToDouble(this.readRawLittleEndian64());
    }
    
    public float readFloat() throws IOException {
        return Float.intBitsToFloat(this.readRawLittleEndian32());
    }
    
    public long readUInt64() throws IOException {
        return this.readRawVarint64();
    }
    
    public long readInt64() throws IOException {
        return this.readRawVarint64();
    }
    
    public int readInt32() throws IOException {
        return this.readRawVarint32();
    }
    
    public long readFixed64() throws IOException {
        return this.readRawLittleEndian64();
    }
    
    public int readFixed32() throws IOException {
        return this.readRawLittleEndian32();
    }
    
    public boolean readBool() throws IOException {
        return this.readRawVarint64() != 0L;
    }
    
    public String readString() throws IOException {
        final int size = this.readRawVarint32();
        if (size <= this.bufferSize - this.bufferPos && size > 0) {
            final String result = new String(this.buffer, this.bufferPos, size, "UTF-8");
            this.bufferPos += size;
            return result;
        }
        if (size == 0) {
            return "";
        }
        return new String(this.readRawBytesSlowPath(size), "UTF-8");
    }
    
    public String readStringRequireUtf8() throws IOException {
        final int size = this.readRawVarint32();
        int pos = this.bufferPos;
        byte[] bytes;
        if (size <= this.bufferSize - pos && size > 0) {
            bytes = this.buffer;
            this.bufferPos = pos + size;
        }
        else {
            if (size == 0) {
                return "";
            }
            bytes = this.readRawBytesSlowPath(size);
            pos = 0;
        }
        if (!Utf8.isValidUtf8(bytes, pos, pos + size)) {
            throw InvalidProtocolBufferException.invalidUtf8();
        }
        return new String(bytes, pos, size, "UTF-8");
    }
    
    public void readGroup(final int fieldNumber, final MessageLite.Builder builder, final ExtensionRegistryLite extensionRegistry) throws IOException {
        if (this.recursionDepth >= this.recursionLimit) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        ++this.recursionDepth;
        builder.mergeFrom(this, extensionRegistry);
        this.checkLastTagWas(WireFormat.makeTag(fieldNumber, 4));
        --this.recursionDepth;
    }
    
    public void readMessage(final MessageLite.Builder builder, final ExtensionRegistryLite extensionRegistry) throws IOException {
        final int length = this.readRawVarint32();
        if (this.recursionDepth >= this.recursionLimit) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        final int oldLimit = this.pushLimit(length);
        ++this.recursionDepth;
        builder.mergeFrom(this, extensionRegistry);
        this.checkLastTagWas(0);
        --this.recursionDepth;
        this.popLimit(oldLimit);
    }
    
    public <T extends MessageLite> T readMessage(final Parser<T> parser, final ExtensionRegistryLite extensionRegistry) throws IOException {
        final int length = this.readRawVarint32();
        if (this.recursionDepth >= this.recursionLimit) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        final int oldLimit = this.pushLimit(length);
        ++this.recursionDepth;
        final T result = parser.parsePartialFrom(this, extensionRegistry);
        this.checkLastTagWas(0);
        --this.recursionDepth;
        this.popLimit(oldLimit);
        return result;
    }
    
    public ByteString readBytes() throws IOException {
        final int size = this.readRawVarint32();
        if (size <= this.bufferSize - this.bufferPos && size > 0) {
            final ByteString result = (this.bufferIsImmutable && this.enableAliasing) ? new BoundedByteString(this.buffer, this.bufferPos, size) : ByteString.copyFrom(this.buffer, this.bufferPos, size);
            this.bufferPos += size;
            return result;
        }
        if (size == 0) {
            return ByteString.EMPTY;
        }
        return new LiteralByteString(this.readRawBytesSlowPath(size));
    }
    
    public int readUInt32() throws IOException {
        return this.readRawVarint32();
    }
    
    public int readEnum() throws IOException {
        return this.readRawVarint32();
    }
    
    public int readSFixed32() throws IOException {
        return this.readRawLittleEndian32();
    }
    
    public long readSFixed64() throws IOException {
        return this.readRawLittleEndian64();
    }
    
    public int readSInt32() throws IOException {
        return decodeZigZag32(this.readRawVarint32());
    }
    
    public long readSInt64() throws IOException {
        return decodeZigZag64(this.readRawVarint64());
    }
    
    public int readRawVarint32() throws IOException {
        int pos = this.bufferPos;
        if (this.bufferSize != pos) {
            final byte[] buffer = this.buffer;
            int x;
            if ((x = buffer[pos++]) >= 0) {
                this.bufferPos = pos;
                return x;
            }
            if (this.bufferSize - pos >= 9) {
                if ((x ^= buffer[pos++] << 7) < 0L) {
                    x = (int)((long)x ^ 0xFFFFFFFFFFFFFF80L);
                }
                else if ((x ^= buffer[pos++] << 14) >= 0L) {
                    x = (int)((long)x ^ 0x3F80L);
                }
                else if ((x ^= buffer[pos++] << 21) < 0L) {
                    x = (int)((long)x ^ 0xFFFFFFFFFFE03F80L);
                }
                else {
                    final int y = buffer[pos++];
                    x ^= y << 28;
                    x = (int)((long)x ^ 0xFE03F80L);
                    if (y < 0 && buffer[pos++] < 0 && buffer[pos++] < 0 && buffer[pos++] < 0 && buffer[pos++] < 0 && buffer[pos++] < 0) {
                        return (int)this.readRawVarint64SlowPath();
                    }
                }
                this.bufferPos = pos;
                return x;
            }
        }
        return (int)this.readRawVarint64SlowPath();
    }
    
    public static int readRawVarint32(final int firstByte, final InputStream input) throws IOException {
        if ((firstByte & 0x80) == 0x0) {
            return firstByte;
        }
        int result = firstByte & 0x7F;
        int offset;
        for (offset = 7; offset < 32; offset += 7) {
            final int b = input.read();
            if (b == -1) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            result |= (b & 0x7F) << offset;
            if ((b & 0x80) == 0x0) {
                return result;
            }
        }
        while (offset < 64) {
            final int b = input.read();
            if (b == -1) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if ((b & 0x80) == 0x0) {
                return result;
            }
            offset += 7;
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }
    
    public long readRawVarint64() throws IOException {
        int pos = this.bufferPos;
        if (this.bufferSize != pos) {
            final byte[] buffer = this.buffer;
            final int y;
            if ((y = buffer[pos++]) >= 0) {
                this.bufferPos = pos;
                return y;
            }
            if (this.bufferSize - pos >= 9) {
                long x;
                if ((x = (y ^ buffer[pos++] << 7)) < 0L) {
                    x ^= 0xFFFFFFFFFFFFFF80L;
                }
                else if ((x ^= buffer[pos++] << 14) >= 0L) {
                    x ^= 0x3F80L;
                }
                else if ((x ^= buffer[pos++] << 21) < 0L) {
                    x ^= 0xFFFFFFFFFFE03F80L;
                }
                else if ((x ^= (long)buffer[pos++] << 28) >= 0L) {
                    x ^= 0xFE03F80L;
                }
                else if ((x ^= (long)buffer[pos++] << 35) < 0L) {
                    x ^= 0xFFFFFFF80FE03F80L;
                }
                else if ((x ^= (long)buffer[pos++] << 42) >= 0L) {
                    x ^= 0x3F80FE03F80L;
                }
                else if ((x ^= (long)buffer[pos++] << 49) < 0L) {
                    x ^= 0xFFFE03F80FE03F80L;
                }
                else {
                    x ^= (long)buffer[pos++] << 56;
                    x ^= 0xFE03F80FE03F80L;
                    if (x < 0L && buffer[pos++] < 0L) {
                        return this.readRawVarint64SlowPath();
                    }
                }
                this.bufferPos = pos;
                return x;
            }
        }
        return this.readRawVarint64SlowPath();
    }
    
    long readRawVarint64SlowPath() throws IOException {
        long result = 0L;
        for (int shift = 0; shift < 64; shift += 7) {
            final byte b = this.readRawByte();
            result |= (long)(b & 0x7F) << shift;
            if ((b & 0x80) == 0x0) {
                return result;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }
    
    public int readRawLittleEndian32() throws IOException {
        int pos = this.bufferPos;
        if (this.bufferSize - pos < 4) {
            this.refillBuffer(4);
            pos = this.bufferPos;
        }
        final byte[] buffer = this.buffer;
        this.bufferPos = pos + 4;
        return (buffer[pos] & 0xFF) | (buffer[pos + 1] & 0xFF) << 8 | (buffer[pos + 2] & 0xFF) << 16 | (buffer[pos + 3] & 0xFF) << 24;
    }
    
    public long readRawLittleEndian64() throws IOException {
        int pos = this.bufferPos;
        if (this.bufferSize - pos < 8) {
            this.refillBuffer(8);
            pos = this.bufferPos;
        }
        final byte[] buffer = this.buffer;
        this.bufferPos = pos + 8;
        return ((long)buffer[pos] & 0xFFL) | ((long)buffer[pos + 1] & 0xFFL) << 8 | ((long)buffer[pos + 2] & 0xFFL) << 16 | ((long)buffer[pos + 3] & 0xFFL) << 24 | ((long)buffer[pos + 4] & 0xFFL) << 32 | ((long)buffer[pos + 5] & 0xFFL) << 40 | ((long)buffer[pos + 6] & 0xFFL) << 48 | ((long)buffer[pos + 7] & 0xFFL) << 56;
    }
    
    public static int decodeZigZag32(final int n) {
        return n >>> 1 ^ -(n & 0x1);
    }
    
    public static long decodeZigZag64(final long n) {
        return n >>> 1 ^ -(n & 0x1L);
    }
    
    private CodedInputStream(final InputStream input) {
        this.enableAliasing = false;
        this.currentLimit = Integer.MAX_VALUE;
        this.recursionLimit = 64;
        this.sizeLimit = 67108864;
        this.refillCallback = null;
        this.buffer = new byte[4096];
        this.bufferSize = 0;
        this.bufferPos = 0;
        this.totalBytesRetired = 0;
        this.input = input;
        this.bufferIsImmutable = false;
    }
    
    private CodedInputStream(final LiteralByteString byteString) {
        this.enableAliasing = false;
        this.currentLimit = Integer.MAX_VALUE;
        this.recursionLimit = 64;
        this.sizeLimit = 67108864;
        this.refillCallback = null;
        this.buffer = byteString.bytes;
        this.bufferPos = byteString.getOffsetIntoBytes();
        this.bufferSize = this.bufferPos + byteString.size();
        this.totalBytesRetired = -this.bufferPos;
        this.input = null;
        this.bufferIsImmutable = true;
    }
    
    public int pushLimit(int byteLimit) throws InvalidProtocolBufferException {
        if (byteLimit < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        byteLimit += this.totalBytesRetired + this.bufferPos;
        final int oldLimit = this.currentLimit;
        if (byteLimit > oldLimit) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.currentLimit = byteLimit;
        this.recomputeBufferSizeAfterLimit();
        return oldLimit;
    }
    
    private void recomputeBufferSizeAfterLimit() {
        this.bufferSize += this.bufferSizeAfterLimit;
        final int bufferEnd = this.totalBytesRetired + this.bufferSize;
        if (bufferEnd > this.currentLimit) {
            this.bufferSizeAfterLimit = bufferEnd - this.currentLimit;
            this.bufferSize -= this.bufferSizeAfterLimit;
        }
        else {
            this.bufferSizeAfterLimit = 0;
        }
    }
    
    public void popLimit(final int oldLimit) {
        this.currentLimit = oldLimit;
        this.recomputeBufferSizeAfterLimit();
    }
    
    public int getBytesUntilLimit() {
        if (this.currentLimit == Integer.MAX_VALUE) {
            return -1;
        }
        final int currentAbsolutePosition = this.totalBytesRetired + this.bufferPos;
        return this.currentLimit - currentAbsolutePosition;
    }
    
    public boolean isAtEnd() throws IOException {
        return this.bufferPos == this.bufferSize && !this.tryRefillBuffer(1);
    }
    
    private void ensureAvailable(final int n) throws IOException {
        if (this.bufferSize - this.bufferPos < n) {
            this.refillBuffer(n);
        }
    }
    
    private void refillBuffer(final int n) throws IOException {
        if (!this.tryRefillBuffer(n)) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }
    
    private boolean tryRefillBuffer(final int n) throws IOException {
        if (this.bufferPos + n <= this.bufferSize) {
            throw new IllegalStateException(new StringBuilder(77).append("refillBuffer() called when ").append(n).append(" bytes were already available in buffer").toString());
        }
        if (this.totalBytesRetired + this.bufferPos + n > this.currentLimit) {
            return false;
        }
        if (this.refillCallback != null) {
            this.refillCallback.onRefill();
        }
        if (this.input != null) {
            final int pos = this.bufferPos;
            if (pos > 0) {
                if (this.bufferSize > pos) {
                    System.arraycopy(this.buffer, pos, this.buffer, 0, this.bufferSize - pos);
                }
                this.totalBytesRetired += pos;
                this.bufferSize -= pos;
                this.bufferPos = 0;
            }
            final int bytesRead = this.input.read(this.buffer, this.bufferSize, this.buffer.length - this.bufferSize);
            if (bytesRead == 0 || bytesRead < -1 || bytesRead > this.buffer.length) {
                throw new IllegalStateException(new StringBuilder(102).append("InputStream#read(byte[]) returned invalid result: ").append(bytesRead).append("\nThe InputStream implementation is buggy.").toString());
            }
            if (bytesRead > 0) {
                this.bufferSize += bytesRead;
                if (this.totalBytesRetired + n - this.sizeLimit > 0) {
                    throw InvalidProtocolBufferException.sizeLimitExceeded();
                }
                this.recomputeBufferSizeAfterLimit();
                return this.bufferSize >= n || this.tryRefillBuffer(n);
            }
        }
        return false;
    }
    
    public byte readRawByte() throws IOException {
        if (this.bufferPos == this.bufferSize) {
            this.refillBuffer(1);
        }
        return this.buffer[this.bufferPos++];
    }
    
    private byte[] readRawBytesSlowPath(final int size) throws IOException {
        if (size <= 0) {
            if (size == 0) {
                return Internal.EMPTY_BYTE_ARRAY;
            }
            throw InvalidProtocolBufferException.negativeSize();
        }
        else {
            if (this.totalBytesRetired + this.bufferPos + size > this.currentLimit) {
                this.skipRawBytes(this.currentLimit - this.totalBytesRetired - this.bufferPos);
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (size < 4096) {
                final byte[] bytes = new byte[size];
                final int pos = this.bufferSize - this.bufferPos;
                System.arraycopy(this.buffer, this.bufferPos, bytes, 0, pos);
                this.bufferPos = this.bufferSize;
                this.ensureAvailable(size - pos);
                System.arraycopy(this.buffer, 0, bytes, pos, size - pos);
                this.bufferPos = size - pos;
                return bytes;
            }
            final int originalBufferPos = this.bufferPos;
            final int originalBufferSize = this.bufferSize;
            this.totalBytesRetired += this.bufferSize;
            this.bufferPos = 0;
            this.bufferSize = 0;
            int sizeLeft = size - (originalBufferSize - originalBufferPos);
            final List<byte[]> chunks = new ArrayList<byte[]>();
            while (sizeLeft > 0) {
                final byte[] chunk = new byte[Math.min(sizeLeft, 4096)];
                int n;
                for (int pos2 = 0; pos2 < chunk.length; pos2 += n) {
                    n = ((this.input == null) ? -1 : this.input.read(chunk, pos2, chunk.length - pos2));
                    if (n == -1) {
                        throw InvalidProtocolBufferException.truncatedMessage();
                    }
                    this.totalBytesRetired += n;
                }
                sizeLeft -= chunk.length;
                chunks.add(chunk);
            }
            final byte[] bytes2 = new byte[size];
            int pos2 = originalBufferSize - originalBufferPos;
            System.arraycopy(this.buffer, originalBufferPos, bytes2, 0, pos2);
            for (final byte[] chunk2 : chunks) {
                System.arraycopy(chunk2, 0, bytes2, pos2, chunk2.length);
                pos2 += chunk2.length;
            }
            return bytes2;
        }
    }
    
    public void skipRawBytes(final int size) throws IOException {
        if (size <= this.bufferSize - this.bufferPos && size >= 0) {
            this.bufferPos += size;
        }
        else {
            this.skipRawBytesSlowPath(size);
        }
    }
    
    private void skipRawBytesSlowPath(final int size) throws IOException {
        if (size < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (this.totalBytesRetired + this.bufferPos + size > this.currentLimit) {
            this.skipRawBytes(this.currentLimit - this.totalBytesRetired - this.bufferPos);
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int pos = this.bufferSize - this.bufferPos;
        this.bufferPos = this.bufferSize;
        this.refillBuffer(1);
        while (size - pos > this.bufferSize) {
            pos += this.bufferSize;
            this.bufferPos = this.bufferSize;
            this.refillBuffer(1);
        }
        this.bufferPos = size - pos;
    }
    
    private interface RefillCallback
    {
        void onRefill();
    }
}
