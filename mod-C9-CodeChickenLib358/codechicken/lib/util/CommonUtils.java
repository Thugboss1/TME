// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.util;

import net.minecraftforge.fml.relauncher.FMLInjectionData;
import net.minecraftforge.common.DimensionManager;
import java.io.File;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.world.World;

public class CommonUtils
{
    public static boolean isClientWorld(final World world) {
        return world.field_72995_K;
    }
    
    public static boolean isServerWorld(final World world) {
        return !world.field_72995_K;
    }
    
    public static boolean isClient() {
        return FMLCommonHandler.instance().getSide().isClient();
    }
    
    public static File getSaveLocation(final World world) {
        final File base = DimensionManager.getCurrentSaveRootDirectory();
        return (world.field_73011_w.getDimension() == 0) ? base : new File(base, world.field_73011_w.getSaveFolder());
    }
    
    public static File getSaveLocation(final int dim) {
        return getSaveLocation((World)DimensionManager.getWorld(dim));
    }
    
    public static String getWorldName(final World world) {
        return world.func_72912_H().func_76065_j();
    }
    
    public static int getDimension(final World world) {
        return world.field_73011_w.getDimension();
    }
    
    public static File getMinecraftDir() {
        return (File)FMLInjectionData.data()[6];
    }
    
    public static String getRelativePath(final File parent, final File child) {
        if (parent.isFile() || !child.getPath().startsWith(parent.getPath())) {
            return null;
        }
        return child.getPath().substring(parent.getPath().length() + 1);
    }
}
