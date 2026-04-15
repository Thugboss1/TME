// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import blusunrize.immersiveengineering.api.IPostBlock;
import net.minecraft.util.NonNullList;
import net.minecraft.item.Item;
import net.minecraft.util.math.Vec3i;
import blusunrize.immersiveengineering.api.energy.wires.IWireCoil;
import java.util.ArrayList;
import blusunrize.immersiveengineering.api.energy.wires.WireType;
import blusunrize.immersiveengineering.api.TargetingInfo;
import blusunrize.immersiveengineering.api.energy.wires.IImmersiveConnectable;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.api.energy.wires.TileEntityImmersiveConnectable;
import net.minecraftforge.common.property.IExtendedBlockState;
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
import blusunrize.immersiveengineering.api.IEProperties;
import blusunrize.immersiveengineering.common.blocks.ItemBlockIEBase;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.material.Material;
import blusunrize.immersiveengineering.common.blocks.BlockIETileProvider;

public class BlockConnector extends BlockIETileProvider<BlockTypes_Connector>
{
    public BlockConnector() {
        super("connector", Material.field_151573_f, PropertyEnum.func_177709_a("type", (Class)BlockTypes_Connector.class), ItemBlockIEBase.class, new Object[] { IEProperties.FACING_ALL, IEProperties.BOOLEANS[0], IEProperties.BOOLEANS[1], IEProperties.MULTIBLOCKSLAVE, IOBJModelCallback.PROPERTY, IEProperties.TILEENTITY_PASSTHROUGH });
        this.func_149711_c(3.0f);
        this.func_149752_b(15.0f);
        this.field_149786_r = 0;
        this.setMetaBlockLayer(BlockTypes_Connector.RELAY_HV.getMeta(), BlockRenderLayer.SOLID, BlockRenderLayer.TRANSLUCENT);
        this.setMetaBlockLayer(BlockTypes_Connector.CONNECTOR_PROBE.getMeta(), BlockRenderLayer.SOLID, BlockRenderLayer.CUTOUT, BlockRenderLayer.TRANSLUCENT);
        this.setMetaBlockLayer(BlockTypes_Connector.FEEDTHROUGH.getMeta(), BlockRenderLayer.SOLID, BlockRenderLayer.CUTOUT, BlockRenderLayer.CUTOUT_MIPPED, BlockRenderLayer.TRANSLUCENT);
        this.setAllNotNormalBlock();
        this.setMetaMobilityFlag(BlockTypes_Connector.TRANSFORMER.getMeta(), EnumPushReaction.BLOCK);
        this.setMetaMobilityFlag(BlockTypes_Connector.TRANSFORMER_HV.getMeta(), EnumPushReaction.BLOCK);
        this.setMetaMobilityFlag(BlockTypes_Connector.ENERGY_METER.getMeta(), EnumPushReaction.BLOCK);
        this.setMetaMobilityFlag(BlockTypes_Connector.FEEDTHROUGH.getMeta(), EnumPushReaction.BLOCK);
    }
    
    @Override
    public boolean useCustomStateMapper() {
        return true;
    }
    
    @Override
    public String getCustomStateMapping(final int meta, final boolean itemBlock) {
        if (meta == BlockTypes_Connector.TRANSFORMER.getMeta()) {
            return "transformer";
        }
        if (meta == BlockTypes_Connector.TRANSFORMER_HV.getMeta()) {
            return "transformer_hv";
        }
        if (meta == BlockTypes_Connector.BREAKERSWITCH.getMeta()) {
            return "breaker_switch";
        }
        if (meta == BlockTypes_Connector.REDSTONE_BREAKER.getMeta()) {
            return "redstone_breaker";
        }
        if (meta == BlockTypes_Connector.ENERGY_METER.getMeta()) {
            return "energy_meter";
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
        if (state instanceof IExtendedBlockState) {
            final IExtendedBlockState ext = (IExtendedBlockState)state;
            final TileEntity te = world.func_175625_s(pos);
            if (!(te instanceof TileEntityImmersiveConnectable)) {
                return state;
            }
            state = (IBlockState)ext.withProperty((IUnlistedProperty)IEProperties.CONNECTIONS, (Object)((TileEntityImmersiveConnectable)te).genConnBlockstate());
        }
        return state;
    }
    
    public boolean isSideSolid(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final IBlockState s = world.func_180495_p(pos);
        return s.func_177229_b((IProperty)this.property) == BlockTypes_Connector.ENERGY_METER;
    }
    
    @Override
    public boolean canIEBlockBePlaced(final World world, final BlockPos pos, final IBlockState newState, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityPlayer player, final ItemStack stack) {
        switch (BlockTypes_Connector.values()[stack.func_77952_i()]) {
            case TRANSFORMER:
            case TRANSFORMER_HV: {
                for (int hh = 1; hh <= 2; ++hh) {
                    final BlockPos pos2 = pos.func_177981_b(hh);
                    if (world.func_189509_E(pos2) || !world.func_180495_p(pos2).func_177230_c().func_176200_f((IBlockAccess)world, pos2)) {
                        return false;
                    }
                }
                break;
            }
            case ENERGY_METER: {
                final BlockPos pos3 = pos.func_177984_a();
                return !world.func_189509_E(pos3) && world.func_180495_p(pos3).func_177230_c().func_176200_f((IBlockAccess)world, pos3);
            }
            case FEEDTHROUGH: {
                final EnumFacing f = new TileEntityFeedthrough().getFacingForPlacement((EntityLivingBase)player, pos, side, hitX, hitY, hitZ);
                final BlockPos forward = pos.func_177967_a(f, 1);
                final BlockPos backward = pos.func_177967_a(f, -1);
                return world.func_180495_p(forward).func_177230_c().func_176200_f((IBlockAccess)world, forward) && world.func_180495_p(backward).func_177230_c().func_176200_f((IBlockAccess)world, backward);
            }
        }
        return true;
    }
    
    @Override
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        super.func_189540_a(state, world, pos, blockIn, fromPos);
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileEntityConnectorLV) {
            final TileEntityConnectorLV connector = (TileEntityConnectorLV)te;
            if (world.func_175623_d(pos.func_177972_a(connector.facing))) {
                this.func_176226_b(connector.func_145831_w(), pos, world.func_180495_p(pos), 0);
                connector.func_145831_w().func_175698_g(pos);
                return;
            }
        }
        if (te instanceof TileEntityConnectorRedstone) {
            final TileEntityConnectorRedstone connector2 = (TileEntityConnectorRedstone)te;
            if (world.func_175623_d(pos.func_177972_a(connector2.facing))) {
                this.func_176226_b(connector2.func_145831_w(), pos, world.func_180495_p(pos), 0);
                connector2.func_145831_w().func_175698_g(pos);
                return;
            }
            if (connector2.isRSInput()) {
                connector2.rsDirty = true;
            }
        }
    }
    
    @Override
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        if (player != null && player.func_70093_af()) {
            TileEntity te = world.func_175625_s(pos);
            if (te instanceof IImmersiveConnectable) {
                TargetingInfo subTarget = null;
                if (target.field_72307_f != null) {
                    subTarget = new TargetingInfo(target.field_178784_b, (float)target.field_72307_f.field_72450_a - pos.func_177958_n(), (float)target.field_72307_f.field_72448_b - pos.func_177956_o(), (float)target.field_72307_f.field_72449_c - pos.func_177952_p());
                }
                else {
                    subTarget = new TargetingInfo(target.field_178784_b, 0.0f, 0.0f, 0.0f);
                }
                final BlockPos masterPos = ((IImmersiveConnectable)te).getConnectionMaster(null, subTarget);
                if (masterPos != pos) {
                    te = world.func_175625_s(masterPos);
                }
                if (te instanceof IImmersiveConnectable) {
                    final IImmersiveConnectable connectable = (IImmersiveConnectable)te;
                    WireType wire = connectable.getCableLimiter(subTarget);
                    if (wire != null) {
                        return wire.getWireCoil();
                    }
                    final ArrayList<ItemStack> applicableWires = new ArrayList<ItemStack>();
                    final NonNullList<ItemStack> pInventory = (NonNullList<ItemStack>)player.field_71071_by.field_70462_a;
                    for (int i = 0; i < pInventory.size(); ++i) {
                        final ItemStack s = (ItemStack)pInventory.get(i);
                        if (s.func_77973_b() instanceof IWireCoil) {
                            final IWireCoil coilItem = (IWireCoil)s.func_77973_b();
                            wire = coilItem.getWireType(s);
                            if (connectable.canConnectCable(wire, subTarget, (Vec3i)pos.func_177973_b((Vec3i)masterPos)) && coilItem.canConnectCable(s, te)) {
                                final ItemStack coil = wire.getWireCoil();
                                boolean unique = true;
                                int insertIndex = applicableWires.size();
                                for (int j = 0; j < applicableWires.size(); ++j) {
                                    final ItemStack priorWire = applicableWires.get(j);
                                    if (coil.func_77973_b() == priorWire.func_77973_b()) {
                                        if (coil.func_77960_j() == priorWire.func_77960_j()) {
                                            unique = false;
                                            break;
                                        }
                                        if (coil.func_77960_j() < priorWire.func_77960_j()) {
                                            insertIndex = j;
                                            break;
                                        }
                                    }
                                    else {
                                        final int coilID = Item.field_150901_e.func_148757_b((Object)coil.func_77973_b());
                                        final int priorID = Item.field_150901_e.func_148757_b((Object)priorWire.func_77973_b());
                                        if (coilID < priorID) {
                                            insertIndex = j;
                                            break;
                                        }
                                    }
                                }
                                if (unique) {
                                    applicableWires.add(insertIndex, coil);
                                }
                            }
                        }
                    }
                    if (applicableWires.size() > 0) {
                        final ItemStack heldItem = (ItemStack)pInventory.get(player.field_71071_by.field_70461_c);
                        if (heldItem.func_77973_b() instanceof IWireCoil) {
                            for (int k = 0; k < applicableWires.size(); ++k) {
                                if (heldItem.func_77969_a((ItemStack)applicableWires.get(k))) {
                                    return applicableWires.get((k + 1) % applicableWires.size());
                                }
                            }
                        }
                        return applicableWires.get(0);
                    }
                }
            }
        }
        return super.getPickBlock(state, target, world, pos, player);
    }
    
    @Override
    public TileEntity createBasicTE(final World world, final BlockTypes_Connector type) {
        switch (type) {
            case CONNECTOR_LV: {
                return new TileEntityConnectorLV();
            }
            case RELAY_LV: {
                return new TileEntityRelayLV();
            }
            case CONNECTOR_MV: {
                return new TileEntityConnectorMV();
            }
            case RELAY_MV: {
                return new TileEntityRelayMV();
            }
            case CONNECTOR_HV: {
                return new TileEntityConnectorHV();
            }
            case RELAY_HV: {
                return new TileEntityRelayHV();
            }
            case CONNECTOR_STRUCTURAL: {
                return new TileEntityConnectorStructural();
            }
            case TRANSFORMER: {
                return new TileEntityTransformer();
            }
            case TRANSFORMER_HV: {
                return new TileEntityTransformerHV();
            }
            case BREAKERSWITCH: {
                return new TileEntityBreakerSwitch();
            }
            case REDSTONE_BREAKER: {
                return new TileEntityRedstoneBreaker();
            }
            case ENERGY_METER: {
                return new TileEntityEnergyMeter();
            }
            case CONNECTOR_REDSTONE: {
                return new TileEntityConnectorRedstone();
            }
            case CONNECTOR_PROBE: {
                return new TileEntityConnectorProbe();
            }
            case FEEDTHROUGH: {
                return new TileEntityFeedthrough();
            }
            default: {
                return null;
            }
        }
    }
    
    public IBlockState func_180642_a(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        IBlockState ret = super.func_180642_a(world, pos, facing, hitX, hitY, hitZ, meta, placer);
        if (meta == BlockTypes_Connector.TRANSFORMER.getMeta()) {
            final BlockPos pos2 = pos.func_177967_a(facing, -1);
            final IBlockState placedAgainst = world.func_180495_p(pos2);
            final Block block = placedAgainst.func_177230_c();
            if (block instanceof IPostBlock && ((IPostBlock)block).canConnectTransformer((IBlockAccess)world, pos2)) {
                ret = ret.func_177226_a((IProperty)IEProperties.BOOLEANS[1], (Comparable)true);
            }
            final TileEntity tile = world.func_175625_s(pos2);
            if (tile instanceof IPostBlock && ((IPostBlock)tile).canConnectTransformer((IBlockAccess)world, pos2)) {
                ret = ret.func_177226_a((IProperty)IEProperties.BOOLEANS[1], (Comparable)true);
            }
        }
        return ret;
    }
    
    @Override
    public boolean allowHammerHarvest(final IBlockState state) {
        return true;
    }
    
    @Override
    public int getLightOpacity(final IBlockState state, final IBlockAccess w, final BlockPos pos) {
        if (state.func_177229_b((IProperty)this.property) == BlockTypes_Connector.FEEDTHROUGH) {
            final TileEntity te = w.func_175625_s(pos);
            if (te instanceof TileEntityFeedthrough && ((TileEntityFeedthrough)te).offset == 0) {
                return 255;
            }
        }
        return super.getLightOpacity(state, w, pos);
    }
}
