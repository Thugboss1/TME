// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api;

import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.eventhandler.Event;
import java.util.HashSet;
import org.apache.logging.log4j.LogManager;
import javax.annotation.Nullable;
import java.util.Objects;
import net.minecraft.util.ResourceLocation;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import mekanism.api.util.BlockInfo;
import java.util.Set;

public class MekanismAPI
{
    public static final String API_VERSION = "9.8.1";
    public static boolean debug;
    private static Set<BlockInfo> cardboardBoxIgnore;
    private static Set<String> cardboardBoxModIgnore;
    private static MekanismRecipeHelper helper;
    
    public static boolean isBlockCompatible(@Nonnull final Block block, final int meta) {
        return !MekanismAPI.cardboardBoxModIgnore.contains(Objects.requireNonNull(block.getRegistryName()).func_110624_b()) && MekanismAPI.cardboardBoxIgnore.stream().noneMatch(i -> i.block == block && (i.meta == 32767 || i.meta == meta));
    }
    
    public static void addBoxBlacklist(@Nullable final Block block, final int meta) {
        if (block != null) {
            MekanismAPI.cardboardBoxIgnore.add(new BlockInfo(block, meta));
        }
    }
    
    public static void removeBoxBlacklist(@Nonnull final Block block, final int meta) {
        MekanismAPI.cardboardBoxIgnore.remove(new BlockInfo(block, meta));
    }
    
    public static Set<BlockInfo> getBoxIgnore() {
        return MekanismAPI.cardboardBoxIgnore;
    }
    
    public static MekanismRecipeHelper recipeHelper() {
        if (MekanismAPI.helper == null) {
            try {
                MekanismAPI.helper = (MekanismRecipeHelper)Class.forName("mekanism.common.recipe.APIHandler").newInstance();
            }
            catch (final ClassNotFoundException | InstantiationException | IllegalAccessException e) {
                LogManager.getLogger("MekanismAPI").error("Could not find API Handler", (Throwable)e);
            }
        }
        return MekanismAPI.helper;
    }
    
    public static void addBoxBlacklistMod(@Nonnull final String modid) {
        MekanismAPI.cardboardBoxModIgnore.add(modid);
    }
    
    public static void removeBoxBlacklistMod(@Nonnull final String modid) {
        MekanismAPI.cardboardBoxModIgnore.remove(modid);
    }
    
    public static Set<String> getBoxModIgnore() {
        return MekanismAPI.cardboardBoxModIgnore;
    }
    
    static {
        MekanismAPI.debug = false;
        MekanismAPI.cardboardBoxIgnore = new HashSet<BlockInfo>();
        MekanismAPI.cardboardBoxModIgnore = new HashSet<String>();
        MekanismAPI.helper = null;
    }
    
    public static class BoxBlacklistEvent extends Event
    {
        public void blacklist(@Nonnull final ResourceLocation blockLocation, final int meta) {
            this.blacklist((Block)ForgeRegistries.BLOCKS.getValue(blockLocation), meta);
        }
        
        public void blacklist(@Nullable final Block block, final int meta) {
            MekanismAPI.addBoxBlacklist(block, meta);
        }
        
        public void blacklistWildcard(@Nonnull final ResourceLocation blockLocation) {
            this.blacklistWildcard((Block)ForgeRegistries.BLOCKS.getValue(blockLocation));
        }
        
        public void blacklistWildcard(@Nullable final Block block) {
            MekanismAPI.addBoxBlacklist(block, 32767);
        }
        
        public void blacklistMod(@Nonnull final String modid) {
            MekanismAPI.addBoxBlacklistMod(modid);
        }
        
        public void removeBlacklist(@Nonnull final Block block, final int meta) {
            MekanismAPI.removeBoxBlacklist(block, meta);
        }
        
        public void removeWildcardBlacklist(@Nonnull final Block block) {
            MekanismAPI.removeBoxBlacklist(block, 32767);
        }
        
        public void removeModBlacklist(@Nonnull final String modid) {
            MekanismAPI.removeBoxBlacklistMod(modid);
        }
    }
}
