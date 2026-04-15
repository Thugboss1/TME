// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.machines;

import net.minecraft.util.registry.IRegistry;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import com.brandon3055.draconicevolution.items.MobSoul;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.renderer.block.model.IBakedModel;
import codechicken.lib.model.ModelRegistryHelper;
import com.brandon3055.draconicevolution.client.render.item.RenderItemStabilizedSpawner;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import com.brandon3055.draconicevolution.DraconicEvolution;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.brandon3055.draconicevolution.client.render.tile.RenderTileStabilizedSpawner;
import com.brandon3055.brandonscore.registry.Feature;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import com.brandon3055.draconicevolution.blocks.tileentity.TileStabilizedSpawner;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import com.brandon3055.brandonscore.registry.IRenderOverride;
import net.minecraft.block.ITileEntityProvider;
import com.brandon3055.brandonscore.blocks.BlockMobSafe;

public class StabilizedSpawner extends BlockMobSafe implements ITileEntityProvider, IRenderOverride
{
    public StabilizedSpawner() {
        super(Material.field_151576_e);
    }
    
    public boolean uberIsBlockFullCube() {
        return false;
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TileStabilizedSpawner();
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer(final Feature feature) {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileStabilizedSpawner.class, (TileEntitySpecialRenderer)new RenderTileStabilizedSpawner());
        final ModelResourceLocation modelLocation = new ModelResourceLocation(DraconicEvolution.MOD_PREFIX + feature.getName() + "#inventory");
        ModelLoader.registerItemVariants(Item.func_150898_a((Block)this), new ResourceLocation[] { (ResourceLocation)modelLocation });
        final IBakedModel bakedModel = (IBakedModel)new RenderItemStabilizedSpawner(iBakedModels -> {
            new ModelResourceLocation(DraconicEvolution.MOD_PREFIX + feature.getName());
            final ModelResourceLocation modelResourceLocation;
            return (Object)iBakedModels.func_82594_a((Object)modelResourceLocation);
        });
        ModelRegistryHelper.register(modelLocation, bakedModel);
        ModelLoader.setCustomMeshDefinition(Item.func_150898_a((Block)this), stack -> modelLocation);
    }
    
    public boolean registerNormal(final Feature feature) {
        return false;
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        super.func_180663_b(worldIn, pos, state);
    }
    
    public void setStackData(final ItemStack stack, final String entityString, final TileStabilizedSpawner.SpawnerTier tier) {
        this.setStackDataTier(stack, tier);
        this.setStackDataEntity(stack, entityString);
    }
    
    public void setStackDataTier(final ItemStack stack, final TileStabilizedSpawner.SpawnerTier tier) {
        final NBTTagCompound managedData = stack.func_190925_c("BCTileData").func_74775_l("BCManagedData");
        managedData.func_74774_a("spawnerTier", (byte)tier.ordinal());
        stack.func_190925_c("BCTileData").func_74782_a("BCManagedData", (NBTBase)managedData);
    }
    
    public void setStackDataEntity(final ItemStack stack, final String entityString) {
        if (entityString != null) {
            final ItemStack soul = new ItemStack((Item)DEFeatures.mobSoul);
            DEFeatures.mobSoul.setEntity(MobSoul.getCachedRegName(entityString), soul);
            final NBTTagCompound managedData = stack.func_190925_c("BCTileData").func_74775_l("BCManagedData");
            stack.func_190925_c("BCTileData").func_74775_l("BCManagedData");
            managedData.func_74782_a("mobSoul", (NBTBase)soul.serializeNBT());
            stack.func_190925_c("BCTileData").func_74782_a("BCManagedData", (NBTBase)managedData);
        }
    }
    
    public boolean isSideSolid(final IBlockState base_state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    public boolean canConnectRedstone(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return true;
    }
}
