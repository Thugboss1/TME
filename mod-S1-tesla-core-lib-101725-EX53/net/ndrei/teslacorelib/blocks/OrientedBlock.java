// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.blocks;

import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import org.jetbrains.annotations.Nullable;
import net.ndrei.teslacorelib.TeslaCoreLib;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.ndrei.teslacorelib.render.SidedTileEntityRenderer;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.GameRegistry;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.minecraft.block.Block;
import net.minecraftforge.registries.IForgeRegistry;
import kotlin.Metadata;
import net.minecraft.block.ITileEntityProvider;
import net.ndrei.teslacorelib.tileentities.SidedTileEntity;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u00032\u00020\u0004B-\b\u0014\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0002\u0010\fB7\b\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0016\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0016J\b\u0010!\u001a\u00020\u001dH\u0017R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u00118UX\u0095\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\"" }, d2 = { "Lnet/ndrei/teslacorelib/blocks/OrientedBlock;", "T", "Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;", "Lnet/ndrei/teslacorelib/blocks/AxisAlignedBlock;", "Lnet/minecraft/block/ITileEntityProvider;", "modId", "", "tab", "Lnet/minecraft/creativetab/CreativeTabs;", "registryName", "teClass", "Ljava/lang/Class;", "(Ljava/lang/String;Lnet/minecraft/creativetab/CreativeTabs;Ljava/lang/String;Ljava/lang/Class;)V", "material", "Lnet/minecraft/block/material/Material;", "(Ljava/lang/String;Lnet/minecraft/creativetab/CreativeTabs;Ljava/lang/String;Ljava/lang/Class;Lnet/minecraft/block/material/Material;)V", "specialRenderer", "Lnet/minecraft/client/renderer/tileentity/TileEntitySpecialRenderer;", "specialRenderer$annotations", "()V", "getSpecialRenderer", "()Lnet/minecraft/client/renderer/tileentity/TileEntitySpecialRenderer;", "createNewTileEntity", "Lnet/minecraft/tileentity/TileEntity;", "worldIn", "Lnet/minecraft/world/World;", "meta", "", "registerBlock", "", "registry", "Lnet/minecraftforge/registries/IForgeRegistry;", "Lnet/minecraft/block/Block;", "registerRenderer", "tesla-core-lib" })
public abstract class OrientedBlock<T extends SidedTileEntity> extends AxisAlignedBlock implements ITileEntityProvider
{
    private final Class<T> teClass;
    
    public void registerBlock(@NotNull final IForgeRegistry<Block> registry) {
        Intrinsics.checkParameterIsNotNull((Object)registry, "registry");
        super.registerBlock(registry);
        final Class<T> teClass = this.teClass;
        final StringBuilder sb = new StringBuilder();
        final ResourceLocation registryName = this.getRegistryName();
        if (registryName == null) {
            Intrinsics.throwNpe();
        }
        GameRegistry.registerTileEntity((Class)teClass, sb.append(registryName.toString()).append("_tile").toString());
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer() {
        super.registerRenderer();
        ClientRegistry.bindTileEntitySpecialRenderer((Class)this.teClass, (TileEntitySpecialRenderer)this.getSpecialRenderer());
    }
    
    @SideOnly(Side.CLIENT)
    @NotNull
    @java.lang.Deprecated
    protected TileEntitySpecialRenderer<SidedTileEntity> getSpecialRenderer() {
        return SidedTileEntityRenderer.INSTANCE;
    }
    
    @Nullable
    public TileEntity func_149915_a(@NotNull final World worldIn, final int meta) {
        Intrinsics.checkParameterIsNotNull((Object)worldIn, "worldIn");
        SidedTileEntity sidedTileEntity;
        try {
            sidedTileEntity = this.teClass.newInstance();
        }
        catch (final InstantiationException e) {
            TeslaCoreLib.INSTANCE.getLogger().error((Object)e);
            sidedTileEntity = null;
        }
        catch (final IllegalAccessException e2) {
            TeslaCoreLib.INSTANCE.getLogger().error((Object)e2);
            sidedTileEntity = null;
        }
        return sidedTileEntity;
    }
    
    protected OrientedBlock(@NotNull final String modId, @Nullable final CreativeTabs tab, @NotNull final String registryName, @NotNull final Class<T> teClass, @NotNull final Material material) {
        Intrinsics.checkParameterIsNotNull((Object)modId, "modId");
        Intrinsics.checkParameterIsNotNull((Object)registryName, "registryName");
        Intrinsics.checkParameterIsNotNull((Object)teClass, "teClass");
        Intrinsics.checkParameterIsNotNull((Object)material, "material");
        super(modId, tab, registryName, material);
        this.teClass = teClass;
        this.setHarvestLevel("pickaxe", 0);
        this.func_149711_c(3.0f);
    }
    
    protected OrientedBlock(@NotNull final String modId, @NotNull final CreativeTabs tab, @NotNull final String registryName, @NotNull final Class<T> teClass) {
        Intrinsics.checkParameterIsNotNull((Object)modId, "modId");
        Intrinsics.checkParameterIsNotNull((Object)tab, "tab");
        Intrinsics.checkParameterIsNotNull((Object)registryName, "registryName");
        Intrinsics.checkParameterIsNotNull((Object)teClass, "teClass");
        final Material field_151576_e = Material.field_151576_e;
        Intrinsics.checkExpressionValueIsNotNull((Object)field_151576_e, "Material.ROCK");
        this(modId, tab, registryName, teClass, field_151576_e);
    }
}
