// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.machines;

import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.brandon3055.draconicevolution.client.render.tile.RenderTileEnergyStorageCore;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraft.item.Item;
import com.brandon3055.brandonscore.registry.Feature;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.draconicevolution.blocks.tileentity.TileEnergyStorageCore;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyInteger;
import com.brandon3055.brandonscore.registry.IRenderOverride;
import net.minecraft.block.ITileEntityProvider;
import com.brandon3055.brandonscore.blocks.BlockBCore;

public class EnergyStorageCore extends BlockBCore implements ITileEntityProvider, IRenderOverride
{
    public static final PropertyInteger RENDER_TYPE;
    public static final PropertyBool ACTIVE;
    
    public EnergyStorageCore() {
        super(Material.field_151573_f);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)EnergyStorageCore.RENDER_TYPE, (Comparable)0).func_177226_a((IProperty)EnergyStorageCore.ACTIVE, (Comparable)false));
    }
    
    public boolean uberIsBlockFullCube() {
        return false;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)EnergyStorageCore.RENDER_TYPE, (IProperty)EnergyStorageCore.ACTIVE });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((boolean)state.func_177229_b((IProperty)EnergyStorageCore.ACTIVE)) ? 1 : 0;
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)EnergyStorageCore.ACTIVE, (Comparable)(meta == 1));
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        final TileEntity core = worldIn.func_175625_s(pos);
        return state.func_177226_a((IProperty)EnergyStorageCore.RENDER_TYPE, (Comparable)0).func_177226_a((IProperty)EnergyStorageCore.ACTIVE, (Comparable)(core instanceof TileEnergyStorageCore && ((TileEnergyStorageCore)core).active.value));
    }
    
    public AxisAlignedBB func_180646_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        return this.func_176221_a(state, worldIn, pos).func_177229_b((IProperty)EnergyStorageCore.ACTIVE) ? new AxisAlignedBB(0.0, 0.0, 0.0, 0.0, 0.0, 0.0) : super.func_180646_a(state, worldIn, pos);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_176225_a(final IBlockState state, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        return !(boolean)state.func_177229_b((IProperty)EnergyStorageCore.ACTIVE);
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileEntity core = world.func_175625_s(pos);
        if (core instanceof TileEnergyStorageCore && !world.field_72995_K) {
            ((TileEnergyStorageCore)core).onStructureClicked(world, pos, state, playerIn);
        }
        return true;
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TileEnergyStorageCore();
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer(final Feature feature) {
        final Item item = Item.func_150898_a((Block)this);
        ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(ResourceHelperDE.RESOURCE_PREFIX + feature.getName(), "inventory"));
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEnergyStorageCore.class, (TileEntitySpecialRenderer)new RenderTileEnergyStorageCore());
    }
    
    public boolean registerNormal(final Feature feature) {
        return false;
    }
    
    static {
        RENDER_TYPE = PropertyInteger.func_177719_a("modelrender", 0, 2);
        ACTIVE = PropertyBool.func_177716_a("active");
    }
}
