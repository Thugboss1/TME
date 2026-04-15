// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.crafttweaker;

import appeng.core.AELog;
import stanhebben.zenscript.annotations.ZenMethod;
import net.minecraft.tileentity.TileEntity;
import appeng.api.AEApi;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.appliedenergistics2.Spatial")
public class SpatialRegistry
{
    private SpatialRegistry() {
    }
    
    @ZenMethod
    public static void whitelistEntity(final String entityClassName) {
        final Class<? extends TileEntity> entityClass = loadClass(entityClassName);
        if (entityClass != null) {
            AEApi.instance().registries().movable().whiteListTileEntity(entityClass);
        }
    }
    
    private static Class<? extends TileEntity> loadClass(final String className) {
        try {
            return (Class<? extends TileEntity>)Class.forName(className);
        }
        catch (final Exception e) {
            AELog.warn(e, "Failed to load TileEntity class '" + className + "'");
            return null;
        }
    }
}
