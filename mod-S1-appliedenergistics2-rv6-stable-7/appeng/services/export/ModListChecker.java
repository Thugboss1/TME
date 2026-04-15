// 
// Decompiled by Procyon v0.6.0
// 

package appeng.services.export;

import java.util.Iterator;
import org.apache.commons.codec.digest.DigestUtils;
import com.google.common.base.Preconditions;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.common.ModContainer;
import java.util.List;

final class ModListChecker implements Checker<List<ModContainer>>
{
    private final String configHashValue;
    @Nonnull
    private final ExportConfig config;
    
    ModListChecker(@Nonnull final ExportConfig config) {
        this.config = (ExportConfig)Preconditions.checkNotNull((Object)config);
        this.configHashValue = (String)Preconditions.checkNotNull((Object)config.getCache());
    }
    
    @Nonnull
    @Override
    public CheckType isEqual(@Nonnull final List<ModContainer> modContainers) {
        Preconditions.checkNotNull((Object)modContainers);
        final StringBuilder builder = new StringBuilder();
        for (final ModContainer container : modContainers) {
            builder.append(container.getModId());
            builder.append(container.getVersion());
        }
        final String allModsAndVersions = builder.toString();
        final String hex = DigestUtils.md5Hex(allModsAndVersions);
        if (hex.equals(this.configHashValue)) {
            return CheckType.EQUAL;
        }
        this.config.setCache(hex);
        return CheckType.UNEQUAL;
    }
}
