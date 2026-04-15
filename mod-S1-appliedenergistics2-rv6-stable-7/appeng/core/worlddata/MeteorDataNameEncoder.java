// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.worlddata;

import com.google.common.base.Preconditions;
import javax.annotation.Nonnull;

public class MeteorDataNameEncoder
{
    private static final char DATA_SEPARATOR = '_';
    private static final char BASE_EXTENSION_SEPARATOR = '.';
    private static final String FILE_EXTENSION = "dat";
    private final char dataSeparator;
    @Nonnull
    private final String fileExtension;
    private final char baseExtSeparator;
    private final int bitScale;
    
    public MeteorDataNameEncoder(final int bitScale) {
        this('_', '.', "dat", bitScale);
    }
    
    private MeteorDataNameEncoder(final char dataSeparator, final char baseExtSeparator, @Nonnull final String fileExtension, final int bitScale) {
        Preconditions.checkNotNull((Object)fileExtension);
        Preconditions.checkArgument(!fileExtension.isEmpty());
        Preconditions.checkArgument(bitScale >= 0);
        this.dataSeparator = dataSeparator;
        this.baseExtSeparator = baseExtSeparator;
        this.fileExtension = fileExtension;
        this.bitScale = bitScale;
    }
    
    public String encode(final int dimension, final int chunkX, final int chunkZ) {
        final int shiftedX = chunkX >> this.bitScale;
        final int shiftedZ = chunkZ >> this.bitScale;
        return String.format("%d%c%d%c%d%c%s", dimension, this.dataSeparator, shiftedX, this.dataSeparator, shiftedZ, this.baseExtSeparator, this.fileExtension);
    }
}
