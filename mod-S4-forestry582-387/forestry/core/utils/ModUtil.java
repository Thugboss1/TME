// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import net.minecraftforge.fml.common.API;
import net.minecraftforge.fml.common.versioning.VersionRange;
import net.minecraftforge.fml.common.versioning.ArtifactVersion;
import net.minecraftforge.fml.common.versioning.DefaultArtifactVersion;
import net.minecraftforge.fml.common.versioning.VersionParser;
import net.minecraftforge.fml.common.ModContainer;
import javax.annotation.Nullable;
import net.minecraftforge.fml.common.Loader;

public abstract class ModUtil
{
    public static boolean isModLoaded(final String modname) {
        return Loader.isModLoaded(modname);
    }
    
    public static boolean isModLoaded(final String modname, @Nullable final String versionRangeString) {
        if (!isModLoaded(modname)) {
            return false;
        }
        if (versionRangeString != null) {
            final ModContainer mod = Loader.instance().getIndexedModList().get(modname);
            final ArtifactVersion modVersion = mod.getProcessedVersion();
            final VersionRange versionRange = VersionParser.parseRange(versionRangeString);
            final DefaultArtifactVersion requiredVersion = new DefaultArtifactVersion(modname, versionRange);
            return requiredVersion.containsVersion(modVersion);
        }
        return true;
    }
    
    public static boolean isAPILoaded(final String apiName) {
        return isAPILoaded(apiName, null);
    }
    
    public static boolean isAPILoaded(final String apiName, @Nullable final String versionRangeString) {
        final Package apiPackage = Package.getPackage(apiName);
        if (apiPackage == null) {
            return false;
        }
        final API apiAnnotation = apiPackage.getAnnotation(API.class);
        if (apiAnnotation == null) {
            return false;
        }
        if (versionRangeString == null) {
            return true;
        }
        final String apiVersionString = apiAnnotation.apiVersion();
        if (apiVersionString == null) {
            return false;
        }
        final VersionRange versionRange = VersionParser.parseRange(versionRangeString);
        final DefaultArtifactVersion givenVersion = new DefaultArtifactVersion(apiName, apiVersionString);
        final DefaultArtifactVersion requiredVersion = new DefaultArtifactVersion(apiName, versionRange);
        return requiredVersion.containsVersion((ArtifactVersion)givenVersion);
    }
}
