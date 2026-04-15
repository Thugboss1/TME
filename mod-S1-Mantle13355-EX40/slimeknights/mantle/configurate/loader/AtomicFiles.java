// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate.loader;

import java.io.FilterWriter;
import java.io.IOException;
import java.io.Writer;
import java.nio.file.OpenOption;
import java.nio.file.StandardCopyOption;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import com.google.common.base.Preconditions;
import java.io.BufferedWriter;
import java.util.concurrent.Callable;
import java.nio.charset.Charset;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;

public class AtomicFiles
{
    private static final FileAttribute<?>[] EMPTY_ATTRIBUTE_ARR;
    
    private AtomicFiles() {
    }
    
    public static Callable<BufferedWriter> createAtomicWriterFactory(final Path path, final Charset charset) {
        Preconditions.checkNotNull((Object)path, (Object)"path");
        return () -> createAtomicBufferedWriter(path, charset);
    }
    
    private static Path getTemporaryPath(final Path parent, final String key) {
        final String fileName = System.nanoTime() + ((String)Preconditions.checkNotNull((Object)key, (Object)"key")).replaceAll("\\\\|/|:", "-") + ".tmp";
        return parent.resolve(fileName);
    }
    
    public static BufferedWriter createAtomicBufferedWriter(Path path, final Charset charset) throws IOException {
        path = path.toAbsolutePath();
        final Path writePath = getTemporaryPath(path.getParent(), path.getFileName().toString());
        if (Files.exists(path, new LinkOption[0])) {
            Files.copy(path, writePath, StandardCopyOption.COPY_ATTRIBUTES, StandardCopyOption.REPLACE_EXISTING);
        }
        final BufferedWriter output = Files.newBufferedWriter(writePath, charset, new OpenOption[0]);
        return new BufferedWriter(new AtomicFileWriter(writePath, path, output));
    }
    
    static {
        EMPTY_ATTRIBUTE_ARR = new FileAttribute[0];
    }
    
    private static class AtomicFileWriter extends FilterWriter
    {
        private final Path targetPath;
        private final Path writePath;
        
        protected AtomicFileWriter(final Path writePath, final Path targetPath, final Writer wrapping) throws IOException {
            super(wrapping);
            this.writePath = writePath;
            this.targetPath = targetPath;
        }
        
        @Override
        public void close() throws IOException {
            super.close();
            Files.move(this.writePath, this.targetPath, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        }
    }
}
