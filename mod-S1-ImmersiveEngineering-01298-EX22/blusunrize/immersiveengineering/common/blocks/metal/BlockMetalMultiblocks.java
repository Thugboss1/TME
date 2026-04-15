// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.common.property.Properties;
import blusunrize.immersiveengineering.api.IEProperties;
import blusunrize.immersiveengineering.common.blocks.ItemBlockIEBase;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.material.Material;
import blusunrize.immersiveengineering.common.blocks.BlockIEMultiblock;

public class BlockMetalMultiblocks extends BlockIEMultiblock<BlockTypes_MetalMultiblock>
{
    public BlockMetalMultiblocks() {
        super("metal_multiblock", Material.field_151573_f, PropertyEnum.func_177709_a("type", (Class)BlockTypes_MetalMultiblock.class), ItemBlockIEBase.class, new Object[] { IEProperties.DYNAMICRENDER, IEProperties.BOOLEANS[0], Properties.AnimationProperty, IEProperties.OBJ_TEXTURE_REMAP });
        this.func_149711_c(3.0f);
        this.func_149752_b(15.0f);
        this.setMetaBlockLayer(BlockTypes_MetalMultiblock.TANK.getMeta(), BlockRenderLayer.CUTOUT);
        this.setMetaBlockLayer(BlockTypes_MetalMultiblock.DIESEL_GENERATOR.getMeta(), BlockRenderLayer.CUTOUT);
        this.setMetaBlockLayer(BlockTypes_MetalMultiblock.BOTTLING_MACHINE.getMeta(), BlockRenderLayer.SOLID, BlockRenderLayer.TRANSLUCENT);
        this.setAllNotNormalBlock();
        this.field_149786_r = 0;
    }
    
    @Override
    public boolean useCustomStateMapper() {
        return true;
    }
    
    @Override
    public String getCustomStateMapping(final int meta, final boolean itemBlock) {
        if (BlockTypes_MetalMultiblock.values()[meta].needsCustomState()) {
            return BlockTypes_MetalMultiblock.values()[meta].getCustomState();
        }
        return null;
    }
    
    @Override
    public EnumPushReaction func_149656_h(final IBlockState state) {
        return EnumPushReaction.BLOCK;
    }
    
    @Override
    public TileEntity createBasicTE(final World world, final BlockTypes_MetalMultiblock type) {
        switch (type) {
            case METAL_PRESS: {
                return new TileEntityMetalPress();
            }
            case CRUSHER: {
                return new TileEntityCrusher();
            }
            case TANK: {
                return new TileEntitySheetmetalTank();
            }
            case SILO: {
                return new TileEntitySilo();
            }
            case ASSEMBLER: {
                return new TileEntityAssembler();
            }
            case AUTO_WORKBENCH: {
                return new TileEntityAutoWorkbench();
            }
            case BOTTLING_MACHINE: {
                return new TileEntityBottlingMachine();
            }
            case SQUEEZER: {
                return new TileEntitySqueezer();
            }
            case FERMENTER: {
                return new TileEntityFermenter();
            }
            case REFINERY: {
                return new TileEntityRefinery();
            }
            case DIESEL_GENERATOR: {
                return new TileEntityDieselGenerator();
            }
            case EXCAVATOR: {
                return new TileEntityExcavator();
            }
            case BUCKET_WHEEL: {
                return new TileEntityBucketWheel();
            }
            case ARC_FURNACE: {
                return new TileEntityArcFurnace();
            }
            case LIGHTNINGROD: {
                return new TileEntityLightningrod();
            }
            case MIXER: {
                return new TileEntityMixer();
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
            if (te instanceof TileEntityMetalPress) {
                return tile.field_174879_c < 3 || (tile.field_174879_c == 7 && side == EnumFacing.UP);
            }
            if (te instanceof TileEntityCrusher) {
                return tile.field_174879_c % 5 == 0 || tile.field_174879_c == 2 || tile.field_174879_c == 9 || (tile.field_174879_c == 19 && side.func_176734_d() == tile.facing);
            }
            if (te instanceof TileEntitySheetmetalTank) {
                return tile.field_174879_c == 4 || tile.field_174879_c == 40 || (tile.field_174879_c >= 18 && tile.field_174879_c < 36);
            }
            if (te instanceof TileEntitySilo) {
                return tile.field_174879_c == 4 || tile.field_174879_c == 58 || (tile.field_174879_c >= 18 && tile.field_174879_c < 54);
            }
            if (te instanceof TileEntitySqueezer || te instanceof TileEntityFermenter) {
                return tile.field_174879_c == 0 || tile.field_174879_c == 9 || tile.field_174879_c == 5 || (tile.field_174879_c == 11 && side.func_176734_d() == tile.facing);
            }
            if (te instanceof TileEntityRefinery) {
                return tile.field_174879_c == 2 || tile.field_174879_c == 5 || tile.field_174879_c == 9 || (tile.field_174879_c == 19 && side.func_176734_d() == tile.facing) || (tile.field_174879_c == 27 && side == tile.facing);
            }
            if (te instanceof TileEntityDieselGenerator) {
                if (tile.field_174879_c == 0 || tile.field_174879_c == 2) {
                    return side.func_176740_k() == tile.facing.func_176746_e().func_176740_k();
                }
                if (tile.field_174879_c >= 15 && tile.field_174879_c <= 17) {
                    return side == EnumFacing.UP;
                }
                if (tile.field_174879_c == 23) {
                    return side == (tile.mirrored ? tile.facing.func_176735_f() : tile.facing.func_176746_e());
                }
            }
            else if (te instanceof TileEntityExcavator) {
                if (tile.field_174879_c % 18 < 9 || (tile.field_174879_c >= 18 && tile.field_174879_c < 36)) {
                    return true;
                }
            }
            else if (te instanceof TileEntityArcFurnace) {
                if (tile.field_174879_c == 2 || tile.field_174879_c == 25 || tile.field_174879_c == 52) {
                    return side.func_176734_d() == tile.facing || (tile.field_174879_c == 52 && side == EnumFacing.UP);
                }
                if (tile.field_174879_c == 82 || tile.field_174879_c == 86 || tile.field_174879_c == 88 || tile.field_174879_c == 112) {
                    return side == EnumFacing.UP;
                }
                if ((tile.field_174879_c >= 21 && tile.field_174879_c <= 23) || (tile.field_174879_c >= 46 && tile.field_174879_c <= 48) || (tile.field_174879_c >= 71 && tile.field_174879_c <= 73)) {
                    return side == tile.facing;
                }
            }
        }
        return super.isSideSolid(state, world, pos, side);
    }
    
    @Override
    public boolean allowHammerHarvest(final IBlockState state) {
        return true;
    }
}
