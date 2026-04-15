// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.machines;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.brandon3055.draconicevolution.client.render.tile.RenderTileEntityDetector;
import com.brandon3055.brandonscore.registry.Feature;
import com.brandon3055.draconicevolution.blocks.tileentity.TileEntityDetector;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.properties.PropertyBool;
import com.brandon3055.brandonscore.registry.IRenderOverride;
import net.minecraft.block.ITileEntityProvider;
import com.brandon3055.brandonscore.blocks.BlockBCore;

public class EntityDetector extends BlockBCore implements ITileEntityProvider, IRenderOverride
{
    public static final PropertyBool ADVANCED;
    public static final AxisAlignedBB AABB;
    
    public EntityDetector() {
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)EntityDetector.ADVANCED, (Comparable)false));
        this.canProvidePower = true;
        this.addName(0, "entity_detector_basic");
        this.addName(1, "entity_detector_advanced");
    }
    
    public boolean uberIsBlockFullCube() {
        return false;
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        list.add((Object)new ItemStack((Block)this));
        list.add((Object)new ItemStack((Block)this, 1, 1));
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((boolean)state.func_177229_b((IProperty)EntityDetector.ADVANCED)) ? 1 : 0;
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)EntityDetector.ADVANCED, (Comparable)(meta == 1));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)EntityDetector.ADVANCED });
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((boolean)state.func_177229_b((IProperty)EntityDetector.ADVANCED)) ? 1 : 0;
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        world.func_175656_a(pos, state.func_177226_a((IProperty)EntityDetector.ADVANCED, (Comparable)(stack.func_77952_i() == 1)));
        super.func_180633_a(world, pos, state, placer, stack);
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return new AxisAlignedBB(0.0626, 0.0, 0.0626, 0.9375, 0.125, 0.9375);
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TileEntityDetector();
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer(final Feature feature) {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityDetector.class, (TileEntitySpecialRenderer)new RenderTileEntityDetector());
    }
    
    public boolean registerNormal(final Feature feature) {
        return true;
    }
    
    static {
        ADVANCED = PropertyBool.func_177716_a("advanced");
        AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);
    }
}
