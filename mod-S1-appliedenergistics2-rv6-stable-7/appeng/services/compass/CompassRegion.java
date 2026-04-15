// 
// Decompiled by Procyon v0.6.0
// 

package appeng.services.compass;

import java.nio.channels.FileChannel;
import com.google.common.base.Preconditions;
import javax.annotation.Nonnull;
import java.nio.ByteBuffer;
import java.io.RandomAccessFile;
import appeng.core.worlddata.MeteorDataNameEncoder;
import java.io.File;

public final class CompassRegion
{
    private final int lowX;
    private final int lowZ;
    private final int world;
    private final File worldCompassFolder;
    private final MeteorDataNameEncoder encoder;
    private boolean hasFile;
    private RandomAccessFile raf;
    private ByteBuffer buffer;
    
    public CompassRegion(final int cx, final int cz, final int worldID, @Nonnull final File worldCompassFolder) {
        this.hasFile = false;
        this.raf = null;
        Preconditions.checkNotNull((Object)worldCompassFolder);
        Preconditions.checkArgument(worldCompassFolder.isDirectory());
        this.world = worldID;
        this.worldCompassFolder = worldCompassFolder;
        this.encoder = new MeteorDataNameEncoder(0);
        final int region_x = cx >> 10;
        final int region_z = cz >> 10;
        this.lowX = region_x << 10;
        this.lowZ = region_z << 10;
        this.openFile(false);
    }
    
    void close() {
        try {
            if (this.hasFile) {
                this.buffer = null;
                this.raf.close();
                this.raf = null;
                this.hasFile = false;
            }
        }
        catch (final Throwable t) {
            throw new CompassException(t);
        }
    }
    
    boolean hasBeacon(int cx, int cz) {
        if (this.hasFile) {
            cx &= 0x3FF;
            cz &= 0x3FF;
            final int val = this.read(cx, cz);
            if (val != 0) {
                return true;
            }
        }
        return false;
    }
    
    void setHasBeacon(int cx, int cz, final int cdy, final boolean hasBeacon) {
        cx &= 0x3FF;
        cz &= 0x3FF;
        this.openFile(hasBeacon);
        if (this.hasFile) {
            final int originalVal;
            int val = originalVal = this.read(cx, cz);
            if (hasBeacon) {
                val |= 1 << cdy;
            }
            else {
                val &= ~(1 << cdy);
            }
            if (originalVal != val) {
                this.write(cx, cz, val);
            }
        }
    }
    
    @Override
    protected void finalize() throws Throwable {
        try {
            if (this.raf != null) {
                this.raf.close();
            }
        }
        finally {
            super.finalize();
        }
    }
    
    private void openFile(final boolean create) {
        if (this.hasFile) {
            return;
        }
        final File file = this.getFile();
        if (!create) {
            if (!this.isFileExistent(file)) {
                return;
            }
        }
        try {
            this.raf = new RandomAccessFile(file, "rw");
            final FileChannel fc = this.raf.getChannel();
            this.buffer = fc.map(FileChannel.MapMode.READ_WRITE, 0L, 1048576L);
            this.hasFile = true;
        }
        catch (final Throwable t) {
            throw new CompassException(t);
        }
    }
    
    private File getFile() {
        final String fileName = this.encoder.encode(this.world, this.lowX, this.lowZ);
        return new File(this.worldCompassFolder, fileName);
    }
    
    private boolean isFileExistent(final File file) {
        return file.exists() && file.isFile();
    }
    
    private int read(final int cx, final int cz) {
        try {
            return this.buffer.get(cx + cz * 1024);
        }
        catch (final IndexOutOfBoundsException outOfBounds) {
            return 0;
        }
        catch (final Throwable t) {
            throw new CompassException(t);
        }
    }
    
    private void write(final int cx, final int cz, final int val) {
        try {
            this.buffer.put(cx + cz * 1024, (byte)val);
        }
        catch (final Throwable t) {
            throw new CompassException(t);
        }
    }
}
