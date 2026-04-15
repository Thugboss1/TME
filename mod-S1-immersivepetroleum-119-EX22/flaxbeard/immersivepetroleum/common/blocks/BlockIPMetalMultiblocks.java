// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.blocks;

import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMultiblockMetal;
import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import flaxbeard.immersivepetroleum.common.blocks.metal.TileEntityPumpjack;
import flaxbeard.immersivepetroleum.common.blocks.metal.TileEntityDistillationTower;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraftforge.common.property.Properties;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.material.Material;
import flaxbeard.immersivepetroleum.common.blocks.metal.BlockTypes_IPMetalMultiblock;

public class BlockIPMetalMultiblocks extends BlockIPMultiblock<BlockTypes_IPMetalMultiblock>
{
    public BlockIPMetalMultiblocks() {
        super("metal_multiblock", Material.field_151573_f, PropertyEnum.func_177709_a("type", (Class)BlockTypes_IPMetalMultiblock.class), ItemBlockIPBase.class, new Object[] { IEProperties.DYNAMICRENDER, IEProperties.BOOLEANS[0], Properties.AnimationProperty, IEProperties.OBJ_TEXTURE_REMAP });
        this.func_149711_c(3.0f);
        this.func_149752_b(15.0f);
        this.setAllNotNormalBlock();
        this.field_149786_r = 0;
    }
    
    @Override
    public boolean useCustomStateMapper() {
        return true;
    }
    
    @Override
    public String getCustomStateMapping(final int meta, final boolean itemBlock) {
        if (BlockTypes_IPMetalMultiblock.values()[meta].needsCustomState()) {
            return BlockTypes_IPMetalMultiblock.values()[meta].getCustomState();
        }
        return null;
    }
    
    public TileEntity func_149915_a(final World world, final int meta) {
        switch (BlockTypes_IPMetalMultiblock.values()[meta]) {
            case DISTILLATION_TOWER: {
                return (TileEntity)new TileEntityDistillationTower();
            }
            case DISTILLATION_TOWER_PARENT: {
                return (TileEntity)new TileEntityDistillationTower.TileEntityDistillationTowerParent();
            }
            case PUMPJACK: {
                return (TileEntity)new TileEntityPumpjack();
            }
            case PUMPJACK_PARENT: {
                return (TileEntity)new TileEntityPumpjack.TileEntityPumpjackParent();
            }
            default: {
                return null;
            }
        }
    }
    
    public boolean isSideSolid(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileEntityMultiblockPart) {
            final TileEntityMultiblockPart tile = (TileEntityMultiblockPart)te;
            if (tile instanceof TileEntityMultiblockMetal && ((TileEntityMultiblockMetal)tile).isRedstonePos()) {
                return true;
            }
            if (te instanceof TileEntityDistillationTower) {
                return tile.field_174879_c <= 1 || (tile.field_174879_c >= 16 && tile.field_174879_c <= 18) || (tile.field_174879_c / 16 > 0 && tile.field_174879_c / 16 % 4 == 0 && side == EnumFacing.UP) || (tile.field_174879_c / 16 == 15 && side == EnumFacing.UP);
            }
            if (te instanceof TileEntityPumpjack) {
                return tile.field_174879_c == 2 || tile.field_174879_c == 20 || tile.field_174879_c == 11 || tile.field_174879_c == 9;
            }
        }
        return super.isSideSolid(state, world, pos, side);
    }
    
    @Override
    public boolean allowHammerHarvest(final IBlockState state) {
        return true;
    }
    
    @Override
    public void func_180634_a(final World worldIn, final BlockPos pos, final IBlockState state, final Entity entityIn) {
        super.func_180634_a(worldIn, pos, state, entityIn);
        if (entityIn instanceof EntityLivingBase && !((EntityLivingBase)entityIn).func_70617_f_() && this.isLadder(state, (IBlockAccess)worldIn, pos, (EntityLivingBase)entityIn)) {
            final float f5 = 0.15f;
            if (entityIn.field_70159_w < -f5) {
                entityIn.field_70159_w = -f5;
            }
            if (entityIn.field_70159_w > f5) {
                entityIn.field_70159_w = f5;
            }
            if (entityIn.field_70179_y < -f5) {
                entityIn.field_70179_y = -f5;
            }
            if (entityIn.field_70179_y > f5) {
                entityIn.field_70179_y = f5;
            }
            entityIn.field_70143_R = 0.0f;
            if (entityIn.field_70181_x < -0.15) {
                entityIn.field_70181_x = -0.15;
            }
            if (entityIn.field_70181_x < 0.0 && entityIn instanceof EntityPlayer && entityIn.func_70093_af()) {
                entityIn.field_70181_x = 0.05;
                return;
            }
            if (entityIn.field_70123_F) {
                entityIn.field_70181_x = 0.2;
            }
        }
    }
    
    public boolean isLadder(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EntityLivingBase entity) {
        final TileEntity te = world.func_175625_s(pos);
        return te instanceof TileEntityDistillationTower && ((TileEntityDistillationTower)te).isLadder();
    }
    
    @Deprecated
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
    }
}
