// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.property.IExtendedBlockState;
import blusunrize.immersiveengineering.api.energy.wires.TileEntityImmersiveConnectable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import java.util.Arrays;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.util.BlockRenderLayer;
import blusunrize.immersiveengineering.client.models.IOBJModelCallback;
import net.minecraftforge.common.property.Properties;
import blusunrize.immersiveengineering.api.IEProperties;
import blusunrize.immersiveengineering.common.blocks.ItemBlockIEBase;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.material.Material;
import blusunrize.immersiveengineering.common.blocks.BlockIETileProvider;

public class BlockMetalDevice1 extends BlockIETileProvider<BlockTypes_MetalDevice1>
{
    public BlockMetalDevice1() {
        super("metal_device1", Material.field_151573_f, PropertyEnum.func_177709_a("type", (Class)BlockTypes_MetalDevice1.class), ItemBlockIEBase.class, new Object[] { IEProperties.FACING_ALL, IEProperties.MULTIBLOCKSLAVE, IEProperties.BOOLEANS[0], Properties.AnimationProperty, IOBJModelCallback.PROPERTY, IEProperties.OBJ_TEXTURE_REMAP });
        this.func_149711_c(3.0f);
        this.func_149752_b(15.0f);
        this.field_149786_r = 0;
        this.setMetaBlockLayer(BlockTypes_MetalDevice1.CHARGING_STATION.getMeta(), BlockRenderLayer.SOLID, BlockRenderLayer.TRANSLUCENT);
        this.setMetaBlockLayer(BlockTypes_MetalDevice1.FLUID_PIPE.getMeta(), BlockRenderLayer.CUTOUT);
        this.setMetaBlockLayer(BlockTypes_MetalDevice1.SAMPLE_DRILL.getMeta(), BlockRenderLayer.CUTOUT);
        this.setMetaBlockLayer(BlockTypes_MetalDevice1.FLOODLIGHT.getMeta(), BlockRenderLayer.SOLID, BlockRenderLayer.TRANSLUCENT);
        this.setMetaBlockLayer(BlockTypes_MetalDevice1.ELECTRIC_LANTERN.getMeta(), BlockRenderLayer.SOLID, BlockRenderLayer.TRANSLUCENT);
        this.setMetaBlockLayer(BlockTypes_MetalDevice1.FURNACE_HEATER.getMeta(), BlockRenderLayer.CUTOUT);
        this.setMetaLightOpacity(BlockTypes_MetalDevice1.FURNACE_HEATER.getMeta(), 255);
        this.setMetaLightOpacity(BlockTypes_MetalDevice1.DYNAMO.getMeta(), 255);
        this.setMetaLightOpacity(BlockTypes_MetalDevice1.THERMOELECTRIC_GEN.getMeta(), 255);
        this.setNotNormalBlock(BlockTypes_MetalDevice1.BLAST_FURNACE_PREHEATER.getMeta());
        this.setNotNormalBlock(BlockTypes_MetalDevice1.ELECTRIC_LANTERN.getMeta());
        this.setNotNormalBlock(BlockTypes_MetalDevice1.CHARGING_STATION.getMeta());
        this.setNotNormalBlock(BlockTypes_MetalDevice1.FLUID_PIPE.getMeta());
        this.setNotNormalBlock(BlockTypes_MetalDevice1.SAMPLE_DRILL.getMeta());
        this.setNotNormalBlock(BlockTypes_MetalDevice1.TESLA_COIL.getMeta());
        this.setNotNormalBlock(BlockTypes_MetalDevice1.FLOODLIGHT.getMeta());
        this.setNotNormalBlock(BlockTypes_MetalDevice1.TURRET_CHEM.getMeta());
        this.setNotNormalBlock(BlockTypes_MetalDevice1.TURRET_GUN.getMeta());
        this.setNotNormalBlock(BlockTypes_MetalDevice1.BELLJAR.getMeta());
        this.setMetaMobilityFlag(BlockTypes_MetalDevice1.BLAST_FURNACE_PREHEATER.getMeta(), EnumPushReaction.BLOCK);
        this.setMetaMobilityFlag(BlockTypes_MetalDevice1.SAMPLE_DRILL.getMeta(), EnumPushReaction.BLOCK);
        this.setMetaMobilityFlag(BlockTypes_MetalDevice1.TESLA_COIL.getMeta(), EnumPushReaction.BLOCK);
        this.setMetaMobilityFlag(BlockTypes_MetalDevice1.TURRET_CHEM.getMeta(), EnumPushReaction.BLOCK);
        this.setMetaMobilityFlag(BlockTypes_MetalDevice1.TURRET_GUN.getMeta(), EnumPushReaction.BLOCK);
        this.setMetaMobilityFlag(BlockTypes_MetalDevice1.BELLJAR.getMeta(), EnumPushReaction.BLOCK);
    }
    
    @Override
    public boolean useCustomStateMapper() {
        return true;
    }
    
    @Override
    public String getCustomStateMapping(final int meta, final boolean itemBlock) {
        if (BlockTypes_MetalDevice1.values()[meta] == BlockTypes_MetalDevice1.ELECTRIC_LANTERN) {
            return "lantern";
        }
        if (BlockTypes_MetalDevice1.values()[meta] == BlockTypes_MetalDevice1.CHARGING_STATION) {
            return "charging_station";
        }
        if (BlockTypes_MetalDevice1.values()[meta] == BlockTypes_MetalDevice1.FLUID_PIPE) {
            return "pipe";
        }
        if (BlockTypes_MetalDevice1.values()[meta] == BlockTypes_MetalDevice1.SAMPLE_DRILL) {
            return "core_drill";
        }
        if (BlockTypes_MetalDevice1.values()[meta] == BlockTypes_MetalDevice1.FLOODLIGHT) {
            return "floodlight";
        }
        if (BlockTypes_MetalDevice1.values()[meta] == BlockTypes_MetalDevice1.BELLJAR) {
            return "belljar";
        }
        return null;
    }
    
    @Override
    protected BlockStateContainer func_180661_e() {
        final BlockStateContainer base = super.func_180661_e();
        IUnlistedProperty[] unlisted = (base instanceof ExtendedBlockState) ? ((ExtendedBlockState)base).getUnlistedProperties().toArray(new IUnlistedProperty[0]) : new IUnlistedProperty[0];
        unlisted = Arrays.copyOf(unlisted, unlisted.length + 1);
        unlisted[unlisted.length - 1] = (IUnlistedProperty)IEProperties.CONNECTIONS;
        return (BlockStateContainer)new ExtendedBlockState((Block)this, (IProperty[])base.func_177623_d().toArray(new IProperty[0]), unlisted);
    }
    
    @Override
    public IBlockState getExtendedState(IBlockState state, final IBlockAccess world, final BlockPos pos) {
        state = super.getExtendedState(state, world, pos);
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEntityImmersiveConnectable && state instanceof IExtendedBlockState) {
            state = (IBlockState)((IExtendedBlockState)state).withProperty((IUnlistedProperty)IEProperties.CONNECTIONS, (Object)((TileEntityImmersiveConnectable)tile).genConnBlockstate());
        }
        if (tile instanceof TileEntityElectricLantern) {
            state = state.func_177226_a((IProperty)IEProperties.BOOLEANS[0], (Comparable)((TileEntityElectricLantern)tile).active);
        }
        if (tile instanceof TileEntityFloodlight) {
            state = state.func_177226_a((IProperty)IEProperties.BOOLEANS[0], (Comparable)((TileEntityFloodlight)tile).active);
        }
        return state;
    }
    
    @Override
    public boolean canIEBlockBePlaced(final World world, final BlockPos pos, final IBlockState newState, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityPlayer player, final ItemStack stack) {
        if (stack.func_77952_i() == BlockTypes_MetalDevice1.BLAST_FURNACE_PREHEATER.getMeta() || stack.func_77952_i() == BlockTypes_MetalDevice1.SAMPLE_DRILL.getMeta() || stack.func_77952_i() == BlockTypes_MetalDevice1.BELLJAR.getMeta()) {
            for (int hh = 1; hh <= 2; ++hh) {
                final BlockPos pos2 = pos.func_177982_a(0, hh, 0);
                if (world.func_189509_E(pos2) || !world.func_180495_p(pos2).func_177230_c().func_176200_f((IBlockAccess)world, pos2)) {
                    return false;
                }
            }
        }
        else {
            if (stack.func_77952_i() == BlockTypes_MetalDevice1.TESLA_COIL.getMeta()) {
                final BlockPos newPos = pos.func_177972_a(side);
                return !world.func_189509_E(newPos) && world.func_180495_p(newPos).func_177230_c().func_176200_f((IBlockAccess)world, newPos);
            }
            if (stack.func_77952_i() == BlockTypes_MetalDevice1.TURRET_CHEM.getMeta() || stack.func_77952_i() == BlockTypes_MetalDevice1.TURRET_GUN.getMeta()) {
                final BlockPos newPos = pos.func_177984_a();
                return !world.func_189509_E(newPos) && world.func_180495_p(newPos).func_177230_c().func_176200_f((IBlockAccess)world, newPos);
            }
        }
        return true;
    }
    
    public boolean isSideSolid(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEntityTeslaCoil) {
            return !((TileEntityTeslaCoil)tile).dummy;
        }
        if (tile instanceof TileEntityTurret) {
            return !((TileEntityTurret)tile).dummy;
        }
        if (tile instanceof TileEntityFluidPipe) {
            return !((TileEntityFluidPipe)tile).pipeCover.func_190926_b();
        }
        return (!(tile instanceof TileEntityElectricLantern) && !(tile instanceof TileEntityChargingStation) && !(tile instanceof TileEntityFloodlight)) || side == EnumFacing.DOWN;
    }
    
    @Override
    public TileEntity createBasicTE(final World world, final BlockTypes_MetalDevice1 type) {
        switch (type) {
            case BLAST_FURNACE_PREHEATER: {
                return new TileEntityBlastFurnacePreheater();
            }
            case FURNACE_HEATER: {
                return new TileEntityFurnaceHeater();
            }
            case DYNAMO: {
                return new TileEntityDynamo();
            }
            case THERMOELECTRIC_GEN: {
                return new TileEntityThermoelectricGen();
            }
            case ELECTRIC_LANTERN: {
                return new TileEntityElectricLantern();
            }
            case CHARGING_STATION: {
                return new TileEntityChargingStation();
            }
            case FLUID_PIPE: {
                return new TileEntityFluidPipe();
            }
            case SAMPLE_DRILL: {
                return new TileEntitySampleDrill();
            }
            case TESLA_COIL: {
                return new TileEntityTeslaCoil();
            }
            case FLOODLIGHT: {
                return new TileEntityFloodlight();
            }
            case TURRET_CHEM: {
                return new TileEntityTurretChem();
            }
            case TURRET_GUN: {
                return new TileEntityTurretGun();
            }
            case BELLJAR: {
                return new TileEntityBelljar();
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block block, final BlockPos fromPos) {
        super.func_189540_a(state, world, pos, block, fromPos);
        if (!world.field_72995_K && world.func_180495_p(pos).func_177229_b((IProperty)this.property) == BlockTypes_MetalDevice1.FLUID_PIPE) {
            TileEntityFluidPipe.indirectConnections.clear();
        }
    }
    
    public IBlockState func_180642_a(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        if (!worldIn.field_72995_K) {
            TileEntityFluidPipe.indirectConnections.clear();
        }
        return super.func_180642_a(worldIn, pos, facing, hitX, hitY, hitZ, meta, placer);
    }
    
    @Override
    public boolean allowHammerHarvest(final IBlockState state) {
        return true;
    }
    
    @Override
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        if (state.func_177229_b((IProperty)this.property) == BlockTypes_MetalDevice1.FLUID_PIPE) {
            final TileEntity te = world.func_175625_s(pos);
            if (te instanceof TileEntityFluidPipe) {
                final TileEntityFluidPipe here = (TileEntityFluidPipe)te;
                for (int i = 0; i < 6; ++i) {
                    if (here.sideConfig[i] == -1) {
                        final EnumFacing f = EnumFacing.field_82609_l[i];
                        final TileEntity there = world.func_175625_s(pos.func_177972_a(f));
                        if (there instanceof TileEntityFluidPipe) {
                            ((TileEntityFluidPipe)there).toggleSide(f.func_176734_d().ordinal());
                        }
                    }
                }
            }
        }
        super.func_180663_b(world, pos, state);
    }
}
