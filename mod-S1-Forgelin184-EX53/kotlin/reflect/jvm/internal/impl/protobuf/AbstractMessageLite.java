// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.InputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.OutputStream;

public abstract class AbstractMessageLite implements MessageLite
{
    protected int memoizedHashCode;
    
    public AbstractMessageLite() {
        this.memoizedHashCode = 0;
    }
    
    public void writeDelimitedTo(final OutputStream output) throws IOException {
        final int serialized = this.getSerializedSize();
        final int bufferSize = CodedOutputStream.computePreferredBufferSize(CodedOutputStream.computeRawVarint32Size(serialized) + serialized);
        final CodedOutputStream codedOutput = CodedOutputStream.newInstance(output, bufferSize);
        codedOutput.writeRawVarint32(serialized);
        this.writeTo(codedOutput);
        codedOutput.flush();
    }
    
    UninitializedMessageException newUninitializedMessageException() {
        return new UninitializedMessageException(this);
    }
    
    public abstract static class Builder<BuilderType extends Builder> implements MessageLite.Builder
    {
        public abstract BuilderType clone();
        
        @Override
        public abstract BuilderType mergeFrom(final CodedInputStream p0, final ExtensionRegistryLite p1) throws IOException;
        
        protected static UninitializedMessageException newUninitializedMessageException(final MessageLite message) {
            return new UninitializedMessageException(message);
        }
        
        static final class LimitedInputStream extends FilterInputStream
        {
            private int limit;
            
            LimitedInputStream(final InputStream in, final int limit) {
                super(in);
                this.limit = limit;
            }
            
            @Override
            public int available() throws IOException {
                return Math.min(super.available(), this.limit);
            }
            
            @Override
            public int read() throws IOException {
                if (this.limit <= 0) {
                    return -1;
                }
                final int result = super.read();
                if (result >= 0) {
                    --this.limit;
                }
                return result;
            }
            
            @Override
            public int read(final byte[] b, final int off, int len) throws IOException {
                if (this.limit <= 0) {
                    return -1;
                }
                len = Math.min(len, this.limit);
                final int result = super.read(b, off, len);
                if (result >= 0) {
                    this.limit -= result;
                }
                return result;
            }
            
            @Override
            public long skip(final long n) throws IOException {
                final long result = super.skip(Math.min(n, this.limit));
                if (result >= 0L) {
                    this.limit -= (int)result;
                }
                return result;
            }
        }
    }
}
