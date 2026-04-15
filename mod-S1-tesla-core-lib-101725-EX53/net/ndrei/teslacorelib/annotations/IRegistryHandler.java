// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.annotations;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraftforge.registries.IForgeRegistry;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u001e\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u001e\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bH\u0016J\u001e\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bH\u0016J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0012" }, d2 = { "Lnet/ndrei/teslacorelib/annotations/IRegistryHandler;", "", "construct", "", "asm", "Lnet/minecraftforge/fml/common/discovery/ASMDataTable;", "init", "postInit", "preInit", "registerBlocks", "registry", "Lnet/minecraftforge/registries/IForgeRegistry;", "Lnet/minecraft/block/Block;", "registerItems", "Lnet/minecraft/item/Item;", "registerRecipes", "Lnet/minecraft/item/crafting/IRecipe;", "registerRenderers", "tesla-core-lib" })
public interface IRegistryHandler
{
    void construct(@NotNull final ASMDataTable p0);
    
    void preInit(@NotNull final ASMDataTable p0);
    
    void init(@NotNull final ASMDataTable p0);
    
    void postInit(@NotNull final ASMDataTable p0);
    
    void registerItems(@NotNull final ASMDataTable p0, @NotNull final IForgeRegistry<Item> p1);
    
    void registerBlocks(@NotNull final ASMDataTable p0, @NotNull final IForgeRegistry<Block> p1);
    
    void registerRecipes(@NotNull final ASMDataTable p0, @NotNull final IForgeRegistry<IRecipe> p1);
    
    void registerRenderers(@NotNull final ASMDataTable p0);
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 3)
    public static final class DefaultImpls
    {
        public static void construct(final IRegistryHandler $this, @NotNull final ASMDataTable asm) {
            Intrinsics.checkParameterIsNotNull((Object)asm, "asm");
        }
        
        public static void preInit(final IRegistryHandler $this, @NotNull final ASMDataTable asm) {
            Intrinsics.checkParameterIsNotNull((Object)asm, "asm");
        }
        
        public static void init(final IRegistryHandler $this, @NotNull final ASMDataTable asm) {
            Intrinsics.checkParameterIsNotNull((Object)asm, "asm");
        }
        
        public static void postInit(final IRegistryHandler $this, @NotNull final ASMDataTable asm) {
            Intrinsics.checkParameterIsNotNull((Object)asm, "asm");
        }
        
        public static void registerItems(final IRegistryHandler $this, @NotNull final ASMDataTable asm, @NotNull final IForgeRegistry<Item> registry) {
            Intrinsics.checkParameterIsNotNull((Object)asm, "asm");
            Intrinsics.checkParameterIsNotNull((Object)registry, "registry");
        }
        
        public static void registerBlocks(final IRegistryHandler $this, @NotNull final ASMDataTable asm, @NotNull final IForgeRegistry<Block> registry) {
            Intrinsics.checkParameterIsNotNull((Object)asm, "asm");
            Intrinsics.checkParameterIsNotNull((Object)registry, "registry");
        }
        
        public static void registerRecipes(final IRegistryHandler $this, @NotNull final ASMDataTable asm, @NotNull final IForgeRegistry<IRecipe> registry) {
            Intrinsics.checkParameterIsNotNull((Object)asm, "asm");
            Intrinsics.checkParameterIsNotNull((Object)registry, "registry");
        }
        
        public static void registerRenderers(final IRegistryHandler $this, @NotNull final ASMDataTable asm) {
            Intrinsics.checkParameterIsNotNull((Object)asm, "asm");
        }
    }
}
