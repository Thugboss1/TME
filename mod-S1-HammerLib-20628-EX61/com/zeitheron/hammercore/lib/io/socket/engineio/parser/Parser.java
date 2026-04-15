// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.io.socket.engineio.parser;

import java.util.Iterator;
import java.util.HashMap;
import java.util.List;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import com.zeitheron.hammercore.lib.io.socket.utf8.UTF8Exception;
import com.zeitheron.hammercore.lib.io.socket.utf8.UTF8;
import java.util.Map;

public class Parser
{
    private static final int MAX_INT_CHAR_LENGTH;
    public static final int PROTOCOL = 3;
    private static final Map<String, Integer> packets;
    private static final Map<Integer, String> packetslist;
    private static Packet<String> err;
    private static UTF8.Options utf8Options;
    
    private Parser() {
    }
    
    public static void encodePacket(final Packet packet, final EncodeCallback callback) throws UTF8Exception {
        encodePacket(packet, false, callback);
    }
    
    public static void encodePacket(final Packet packet, final boolean utf8encode, final EncodeCallback callback) throws UTF8Exception {
        if (packet.data instanceof byte[]) {
            final Packet<byte[]> packetToEncode = packet;
            final EncodeCallback<byte[]> callbackToEncode = callback;
            encodeByteArray(packetToEncode, callbackToEncode);
            return;
        }
        String encoded = String.valueOf(Parser.packets.get(packet.type));
        if (null != packet.data) {
            encoded += (utf8encode ? UTF8.encode(String.valueOf(packet.data), Parser.utf8Options) : String.valueOf(packet.data));
        }
        final EncodeCallback<String> tempCallback = callback;
        tempCallback.call(encoded);
    }
    
    private static void encodeByteArray(final Packet<byte[]> packet, final EncodeCallback<byte[]> callback) {
        final byte[] data = packet.data;
        final byte[] resultArray = new byte[1 + data.length];
        resultArray[0] = Parser.packets.get(packet.type).byteValue();
        System.arraycopy(data, 0, resultArray, 1, data.length);
        callback.call(resultArray);
    }
    
    public static Packet<String> decodePacket(final String data) {
        return decodePacket(data, false);
    }
    
    public static Packet<String> decodePacket(String data, final boolean utf8decode) {
        if (data == null) {
            return Parser.err;
        }
        int type;
        try {
            type = Character.getNumericValue(data.charAt(0));
        }
        catch (final IndexOutOfBoundsException e) {
            type = -1;
        }
        if (utf8decode) {
            try {
                data = UTF8.decode(data, Parser.utf8Options);
            }
            catch (final UTF8Exception e2) {
                return Parser.err;
            }
        }
        if (type < 0 || type >= Parser.packetslist.size()) {
            return Parser.err;
        }
        if (data.length() > 1) {
            return new Packet<String>(Parser.packetslist.get(type), data.substring(1));
        }
        return new Packet<String>(Parser.packetslist.get(type));
    }
    
    public static Packet<byte[]> decodePacket(final byte[] data) {
        final int type = data[0];
        final byte[] intArray = new byte[data.length - 1];
        System.arraycopy(data, 1, intArray, 0, intArray.length);
        return new Packet<byte[]>(Parser.packetslist.get(type), intArray);
    }
    
    public static void encodePayload(final Packet[] packets, final EncodeCallback callback) throws UTF8Exception {
        for (final Packet packet : packets) {
            if (packet.data instanceof byte[]) {
                final EncodeCallback<byte[]> _callback = callback;
                encodePayloadAsBinary(packets, _callback);
                return;
            }
        }
        if (packets.length == 0) {
            callback.call("0:");
            return;
        }
        final StringBuilder result = new StringBuilder();
        for (final Packet packet2 : packets) {
            encodePacket(packet2, false, new EncodeCallback() {
                @Override
                public void call(final Object message) {
                    result.append(setLengthHeader((String)message));
                }
            });
        }
        callback.call(result.toString());
    }
    
    private static String setLengthHeader(final String message) {
        return message.length() + ":" + message;
    }
    
    private static void encodePayloadAsBinary(final Packet[] packets, final EncodeCallback<byte[]> callback) throws UTF8Exception {
        if (packets.length == 0) {
            callback.call(new byte[0]);
            return;
        }
        final ArrayList<byte[]> results = new ArrayList<byte[]>(packets.length);
        for (final Packet packet : packets) {
            encodeOneBinaryPacket(packet, new EncodeCallback<byte[]>() {
                @Override
                public void call(final byte[] data) {
                    results.add(data);
                }
            });
        }
        callback.call(Buffer.concat(results.toArray(new byte[results.size()][])));
    }
    
    private static void encodeOneBinaryPacket(final Packet p, final EncodeCallback<byte[]> doneCallback) throws UTF8Exception {
        encodePacket(p, true, new EncodeCallback() {
            @Override
            public void call(final Object packet) {
                if (packet instanceof String) {
                    final String encodingLength = String.valueOf(((String)packet).length());
                    final byte[] sizeBuffer = new byte[encodingLength.length() + 2];
                    sizeBuffer[0] = 0;
                    for (int i = 0; i < encodingLength.length(); ++i) {
                        sizeBuffer[i + 1] = (byte)Character.getNumericValue(encodingLength.charAt(i));
                    }
                    sizeBuffer[sizeBuffer.length - 1] = -1;
                    doneCallback.call(Buffer.concat(new byte[][] { sizeBuffer, stringToByteArray((String)packet) }));
                    return;
                }
                final String encodingLength = String.valueOf(((byte[])packet).length);
                final byte[] sizeBuffer = new byte[encodingLength.length() + 2];
                sizeBuffer[0] = 1;
                for (int i = 0; i < encodingLength.length(); ++i) {
                    sizeBuffer[i + 1] = (byte)Character.getNumericValue(encodingLength.charAt(i));
                }
                sizeBuffer[sizeBuffer.length - 1] = -1;
                doneCallback.call(Buffer.concat(new byte[][] { sizeBuffer, (byte[])packet }));
            }
        });
    }
    
    public static void decodePayload(final String data, final DecodePayloadCallback<String> callback) {
        if (data == null || data.length() == 0) {
            callback.call(Parser.err, 0, 1);
            return;
        }
        StringBuilder length = new StringBuilder();
        for (int i = 0, l = data.length(); i < l; ++i) {
            final char chr = data.charAt(i);
            if (':' != chr) {
                length.append(chr);
            }
            else {
                int n;
                try {
                    n = Integer.parseInt(length.toString());
                }
                catch (final NumberFormatException e) {
                    callback.call(Parser.err, 0, 1);
                    return;
                }
                String msg;
                try {
                    msg = data.substring(i + 1, i + 1 + n);
                }
                catch (final IndexOutOfBoundsException e2) {
                    callback.call(Parser.err, 0, 1);
                    return;
                }
                if (msg.length() != 0) {
                    final Packet<String> packet = decodePacket(msg, false);
                    if (Parser.err.type.equals(packet.type) && Parser.err.data.equals(packet.data)) {
                        callback.call(Parser.err, 0, 1);
                        return;
                    }
                    final boolean ret = callback.call(packet, i + n, l);
                    if (!ret) {
                        return;
                    }
                }
                i += n;
                length = new StringBuilder();
            }
        }
        if (length.length() > 0) {
            callback.call(Parser.err, 0, 1);
        }
    }
    
    public static void decodePayload(final byte[] data, final DecodePayloadCallback callback) {
        ByteBuffer bufferTail = ByteBuffer.wrap(data);
        final List<Object> buffers = new ArrayList<Object>();
        while (bufferTail.capacity() > 0) {
            final StringBuilder strLen = new StringBuilder();
            final boolean isString = (bufferTail.get(0) & 0xFF) == 0x0;
            int i = 1;
            while (true) {
                final int b = bufferTail.get(i) & 0xFF;
                if (b == 255) {
                    bufferTail.position(strLen.length() + 1);
                    bufferTail = bufferTail.slice();
                    final int msgLength = Integer.parseInt(strLen.toString());
                    bufferTail.position(1);
                    bufferTail.limit(msgLength + 1);
                    final byte[] msg = new byte[bufferTail.remaining()];
                    bufferTail.get(msg);
                    if (isString) {
                        buffers.add(byteArrayToString(msg));
                    }
                    else {
                        buffers.add(msg);
                    }
                    bufferTail.clear();
                    bufferTail.position(msgLength + 1);
                    bufferTail = bufferTail.slice();
                    break;
                }
                if (strLen.length() > Parser.MAX_INT_CHAR_LENGTH) {
                    callback.call(Parser.err, 0, 1);
                    return;
                }
                strLen.append(b);
                ++i;
            }
        }
        for (int total = buffers.size(), j = 0; j < total; ++j) {
            final Object buffer = buffers.get(j);
            if (buffer instanceof String) {
                final DecodePayloadCallback<String> tempCallback = callback;
                tempCallback.call(decodePacket((String)buffer, true), j, total);
            }
            else if (buffer instanceof byte[]) {
                final DecodePayloadCallback<byte[]> tempCallback2 = callback;
                tempCallback2.call(decodePacket((byte[])buffer), j, total);
            }
        }
    }
    
    private static String byteArrayToString(final byte[] bytes) {
        final StringBuilder builder = new StringBuilder();
        for (final byte b : bytes) {
            builder.appendCodePoint(b & 0xFF);
        }
        return builder.toString();
    }
    
    private static byte[] stringToByteArray(final String string) {
        final int len = string.length();
        final byte[] bytes = new byte[len];
        for (int i = 0; i < len; ++i) {
            bytes[i] = (byte)Character.codePointAt(string, i);
        }
        return bytes;
    }
    
    static {
        MAX_INT_CHAR_LENGTH = String.valueOf(Integer.MAX_VALUE).length();
        packets = new HashMap<String, Integer>() {
            {
                this.put("open", 0);
                this.put("close", 1);
                this.put("ping", 2);
                this.put("pong", 3);
                this.put("message", 4);
                this.put("upgrade", 5);
                this.put("noop", 6);
            }
        };
        packetslist = new HashMap<Integer, String>();
        for (final Map.Entry<String, Integer> entry : Parser.packets.entrySet()) {
            Parser.packetslist.put(entry.getValue(), entry.getKey());
        }
        Parser.err = new Packet<String>("error", "parser error");
        Parser.utf8Options = new UTF8.Options();
        Parser.utf8Options.strict = false;
    }
    
    public interface DecodePayloadCallback<T>
    {
        boolean call(final Packet<T> p0, final int p1, final int p2);
    }
    
    public interface EncodeCallback<T>
    {
        void call(final T p0);
    }
}
