// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans;

import net.minecraft.util.text.TextFormatting;
import com.supermartijn642.core.TextComponents;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.state.BlockFaceShape;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nonnull;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import net.minecraft.creativetab.CreativeTabs;
import com.supermartijn642.core.ToolType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.tileentity.TileEntity;
import java.util.function.Supplier;
import com.supermartijn642.core.block.BaseBlock;

public class TrashCanBlock extends BaseBlock
{
    private final Supplier<? extends TileEntity> tileProvider;
    private final int guiId;
    
    public TrashCanBlock(final String registryName, final Supplier<? extends TileEntity> tileProvider, final int guiId) {
        super(registryName, false, BaseBlock.Properties.create(Material.field_151573_f, MapColor.field_151670_w).hardnessAndResistance(1.5f, 6.0f).harvestLevel(1).harvestTool(ToolType.PICKAXE));
        this.tileProvider = tileProvider;
        this.guiId = guiId;
        this.func_149647_a(CreativeTabs.field_78027_g);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!worldIn.field_72995_K) {
            playerIn.openGui((Object)TrashCans.instance, this.guiId, worldIn, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
        return true;
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return new AxisAlignedBB(0.1875, 0.0, 0.1875, 0.8125, 0.75, 0.8125).func_111270_a(new AxisAlignedBB(0.125, 0.75, 0.125, 0.875, 0.8125, 0.875)).func_111270_a(new AxisAlignedBB(0.1875, 0.78125, 0.1875, 0.8125, 0.84375, 0.8125));
    }
    
    public void func_185477_a(final IBlockState state, final World worldIn, final BlockPos pos, final AxisAlignedBB entityBox, final List<AxisAlignedBB> collidingBoxes, @Nullable final Entity entityIn, final boolean isActualState) {
        AxisAlignedBB box = new AxisAlignedBB(0.1875, 0.0, 0.1875, 0.8125, 0.75, 0.8125);
        func_185492_a(pos, entityBox, (List)collidingBoxes, box);
        box = new AxisAlignedBB(0.125, 0.75, 0.125, 0.875, 0.8125, 0.875);
        func_185492_a(pos, entityBox, (List)collidingBoxes, box);
        box = new AxisAlignedBB(0.1875, 0.78125, 0.1875, 0.8125, 0.84375, 0.8125);
        func_185492_a(pos, entityBox, (List)collidingBoxes, box);
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return (face == EnumFacing.DOWN) ? BlockFaceShape.CENTER : BlockFaceShape.UNDEFINED;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return (TileEntity)this.tileProvider.get();
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public void func_190948_a(final ItemStack stack, @Nullable final World level, final List<String> text, final ITooltipFlag flag) {
        text.add(TextComponents.translation("trashcans." + this.getRegistryName().func_110623_a() + ".info").color(TextFormatting.GRAY).format());
        super.func_190948_a(stack, level, (List)text, flag);
    }
}
