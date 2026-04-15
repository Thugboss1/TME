// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.profiling;

import java.util.function.Predicate;
import net.minecraft.block.state.IBlockState;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import jeresources.config.ConfigHandler;
import java.util.LinkedList;
import java.util.List;

public class ProfilingBlacklist
{
    private List<String> blacklist;
    
    public ProfilingBlacklist() {
        this.blacklist = new LinkedList<String>();
        final File scanBlacklistFile = ConfigHandler.getScanBlacklistFile();
        if (scanBlacklistFile.exists()) {
            try {
                this.blacklist = Files.readAllLines(scanBlacklistFile.toPath());
            }
            catch (final IOException ex) {}
        }
    }
    
    public boolean contains(final IBlockState blockState) {
        final String blockString = blockState.toString();
        return this.blacklist.stream().anyMatch((Predicate<? super Object>)blockString::startsWith);
    }
}
