// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.io.socket.parser;

import com.zeitheron.hammercore.lib.zlib.error.JSONException;
import com.zeitheron.hammercore.lib.zlib.json.JSONTokener;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.logging.Level;
import com.zeitheron.hammercore.lib.io.socket.hasbinary.HasBinary;
import java.util.logging.Logger;

public final class IOParser implements Parser
{
    private static final Logger logger;
    
    private static Packet<String> error() {
        return new Packet<String>(4, "parser error");
    }
    
    private IOParser() {
    }
    
    static {
        logger = Logger.getLogger(IOParser.class.getName());
    }
    
    public static final class Encoder implements Parser.Encoder
    {
        @Override
        public void encode(final Packet obj, final Callback callback) {
            if ((obj.type == 2 || obj.type == 3) && HasBinary.hasBinary(obj.data)) {
                obj.type = ((obj.type == 2) ? 5 : 6);
            }
            if (IOParser.logger.isLoggable(Level.FINE)) {
                IOParser.logger.fine(String.format("encoding packet %s", obj));
            }
            if (5 == obj.type || 6 == obj.type) {
                this.encodeAsBinary(obj, callback);
            }
            else {
                final String encoding = this.encodeAsString(obj);
                callback.call(new String[] { encoding });
            }
        }
        
        private String encodeAsString(final Packet obj) {
            final StringBuilder str = new StringBuilder("" + obj.type);
            if (5 == obj.type || 6 == obj.type) {
                str.append(obj.attachments);
                str.append("-");
            }
            if (obj.nsp != null && obj.nsp.length() != 0 && !"/".equals(obj.nsp)) {
                str.append(obj.nsp);
                str.append(",");
            }
            if (obj.id >= 0) {
                str.append(obj.id);
            }
            if (obj.data != null) {
                str.append(obj.data);
            }
            if (IOParser.logger.isLoggable(Level.FINE)) {
                IOParser.logger.fine(String.format("encoded %s as %s", obj, str));
            }
            return str.toString();
        }
        
        private void encodeAsBinary(final Packet obj, final Callback callback) {
            final Binary.DeconstructedPacket deconstruction = Binary.deconstructPacket(obj);
            final String pack = this.encodeAsString(deconstruction.packet);
            final List<Object> buffers = new ArrayList<Object>(Arrays.asList(deconstruction.buffers));
            buffers.add(0, pack);
            callback.call(buffers.toArray());
        }
    }
    
    public static final class Decoder implements Parser.Decoder
    {
        BinaryReconstructor reconstructor;
        private Callback onDecodedCallback;
        
        public Decoder() {
            this.reconstructor = null;
        }
        
        @Override
        public void add(final String obj) {
            final Packet packet = decodeString(obj);
            if (5 == packet.type || 6 == packet.type) {
                this.reconstructor = new BinaryReconstructor(packet);
                if (this.reconstructor.reconPack.attachments == 0 && this.onDecodedCallback != null) {
                    this.onDecodedCallback.call(packet);
                }
            }
            else if (this.onDecodedCallback != null) {
                this.onDecodedCallback.call(packet);
            }
        }
        
        @Override
        public void add(final byte[] obj) {
            if (this.reconstructor == null) {
                throw new RuntimeException("got binary data when not reconstructing a packet");
            }
            final Packet packet = this.reconstructor.takeBinaryData(obj);
            if (packet != null) {
                this.reconstructor = null;
                if (this.onDecodedCallback != null) {
                    this.onDecodedCallback.call(packet);
                }
            }
        }
        
        private static Packet decodeString(final String str) {
            int i = 0;
            final int length = str.length();
            final Packet<Object> p = new Packet<Object>(Character.getNumericValue(str.charAt(0)));
            if (p.type < 0 || p.type > Parser.types.length - 1) {
                return error();
            }
            if (5 == p.type || 6 == p.type) {
                if (!str.contains("-") || length <= i + 1) {
                    return error();
                }
                final StringBuilder attachments = new StringBuilder();
                while (str.charAt(++i) != '-') {
                    attachments.append(str.charAt(i));
                }
                p.attachments = Integer.parseInt(attachments.toString());
            }
            if (length > i + 1 && '/' == str.charAt(i + 1)) {
                final StringBuilder nsp = new StringBuilder();
                do {
                    ++i;
                    final char c = str.charAt(i);
                    if (',' == c) {
                        break;
                    }
                    nsp.append(c);
                } while (i + 1 != length);
                p.nsp = nsp.toString();
            }
            else {
                p.nsp = "/";
            }
            if (length > i + 1) {
                final Character next = str.charAt(i + 1);
                if (Character.getNumericValue(next) > -1) {
                    final StringBuilder id = new StringBuilder();
                    do {
                        ++i;
                        final char c2 = str.charAt(i);
                        if (Character.getNumericValue(c2) < 0) {
                            --i;
                            break;
                        }
                        id.append(c2);
                    } while (i + 1 != length);
                    try {
                        p.id = Integer.parseInt(id.toString());
                    }
                    catch (final NumberFormatException e) {
                        return error();
                    }
                }
            }
            if (length > i + 1) {
                try {
                    str.charAt(++i);
                    p.data = new JSONTokener(str.substring(i)).nextValue();
                }
                catch (final JSONException e2) {
                    IOParser.logger.log(Level.WARNING, "An error occured while retrieving data from JSONTokener", e2);
                    return error();
                }
            }
            if (IOParser.logger.isLoggable(Level.FINE)) {
                IOParser.logger.fine(String.format("decoded %s as %s", str, p));
            }
            return p;
        }
        
        @Override
        public void destroy() {
            if (this.reconstructor != null) {
                this.reconstructor.finishReconstruction();
            }
            this.onDecodedCallback = null;
        }
        
        @Override
        public void onDecoded(final Callback callback) {
            this.onDecodedCallback = callback;
        }
    }
    
    static class BinaryReconstructor
    {
        public Packet reconPack;
        List<byte[]> buffers;
        
        BinaryReconstructor(final Packet packet) {
            this.reconPack = packet;
            this.buffers = new ArrayList<byte[]>();
        }
        
        public Packet takeBinaryData(final byte[] binData) {
            this.buffers.add(binData);
            if (this.buffers.size() == this.reconPack.attachments) {
                final Packet packet = Binary.reconstructPacket(this.reconPack, this.buffers.toArray(new byte[this.buffers.size()][]));
                this.finishReconstruction();
                return packet;
            }
            return null;
        }
        
        public void finishReconstruction() {
            this.reconPack = null;
            this.buffers = new ArrayList<byte[]>();
        }
    }
}
