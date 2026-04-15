// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.patreon.decrypt;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Date;
import javax.crypto.Cipher;
import java.io.InputStream;

public class DecryptInputStream extends InputStream
{
    private InputStream src;
    private Cipher cipher;
    private byte[] encryptedBuffer;
    private byte[] currentBlock;
    private int blockCount;
    private int blockOffset;
    private boolean endReached;
    private long prevExpirationTime;
    
    public DecryptInputStream(final InputStream src, final Cipher cipher) {
        this.encryptedBuffer = new byte[256];
        this.prevExpirationTime = -1L;
        this.src = src;
        this.cipher = cipher;
    }
    
    @Override
    public int read() throws IOException {
        if (this.endReached) {
            return -1;
        }
        if (this.currentBlock == null || this.currentBlock.length == this.blockOffset) {
            int offset = 0;
            while (offset < 256) {
                final int read = this.src.read(this.encryptedBuffer, offset, 256 - offset);
                if (read == -1) {
                    this.endReached = true;
                    if (offset == 0) {
                        throw new RuntimeException("Online mod data missing confirmation block!");
                    }
                    throw new RuntimeException("Encrypted block too short!");
                }
                else {
                    offset += read;
                }
            }
            try {
                this.currentBlock = this.cipher.doFinal(this.encryptedBuffer);
                long expirationTime = 0L;
                int blockIndex = 0;
                this.blockOffset = 0;
                while (this.blockOffset < 8) {
                    expirationTime |= (long)(this.currentBlock[this.blockOffset] & 0xFF) << 8 * this.blockOffset;
                    ++this.blockOffset;
                }
                for (int i = 0; i < 2; ++i) {
                    blockIndex |= (this.currentBlock[this.blockOffset] & 0xFF) << 8 * i;
                    ++this.blockOffset;
                }
                if (System.currentTimeMillis() > expirationTime) {
                    this.endReached = true;
                    throw new RuntimeException("Online mod data expired! Date: " + new Date(expirationTime));
                }
                if (this.prevExpirationTime != -1L && expirationTime != this.prevExpirationTime) {
                    this.endReached = true;
                    throw new RuntimeException("Online mod data expiration date mismatch! Dates: " + new Date(expirationTime) + " VS " + new Date(this.prevExpirationTime));
                }
                if (blockIndex != this.blockCount) {
                    this.endReached = true;
                    throw new RuntimeException("Online mod data block index mismatch! " + blockIndex + " VS " + this.blockCount);
                }
                this.prevExpirationTime = expirationTime;
                ++this.blockCount;
                if (this.blockOffset == this.currentBlock.length) {
                    this.endReached = true;
                    return -1;
                }
            }
            catch (final GeneralSecurityException e) {
                throw new RuntimeException(e);
            }
        }
        return this.currentBlock[this.blockOffset++];
    }
    
    @Override
    public void close() throws IOException {
        super.close();
        this.src.close();
        this.encryptedBuffer = null;
        this.currentBlock = null;
    }
}
