// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.multiblocks;

import net.minecraft.init.Blocks;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import com.google.common.collect.UnmodifiableIterator;
import blusunrize.immersiveengineering.api.ApiUtils;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityFeedthrough;
import java.util.Iterator;
import blusunrize.immersiveengineering.api.energy.wires.WireType;
import java.util.Set;
import java.util.Collection;
import net.minecraft.util.EnumBlockRenderType;
import com.google.common.collect.ImmutableSet;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import blusunrize.immersiveengineering.api.energy.wires.WireApi;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_Connector;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.MultiblockHandler;

public class MultiblockFeedthrough implements MultiblockHandler.IMultiblock
{
    public static MultiblockFeedthrough instance;
    static ItemStack[][][] structure;
    private ItemStack renderStack;
    
    @Override
    public ItemStack[][][] getStructureManual() {
        return MultiblockFeedthrough.structure;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean overwriteBlockRender(final ItemStack stack, final int iterator) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean canRenderFormedStructure() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderFormedStructure() {
        if (this.renderStack == null || this.renderStack.func_190926_b()) {
            this.renderStack = new ItemStack((Block)IEContent.blockConnectors, 1, BlockTypes_Connector.FEEDTHROUGH.getMeta());
        }
        GlStateManager.func_179137_b(0.5, 0.5, 1.5);
        GlStateManager.func_179114_b(-45.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-30.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179139_a(1.75, 1.75, 1.75);
        GlStateManager.func_179129_p();
        ClientUtils.mc().func_175599_af().func_181564_a(this.renderStack, ItemCameraTransforms.TransformType.GUI);
        GlStateManager.func_179089_o();
    }
    
    @Override
    public IBlockState getBlockstateFromStack(final int index, final ItemStack stack) {
        final IBlockState ret = super.getBlockstateFromStack(index, stack);
        if (stack == MultiblockFeedthrough.structure[0][0][0]) {
            return ret.func_177226_a((IProperty)IEProperties.FACING_ALL, (Comparable)EnumFacing.SOUTH);
        }
        return ret;
    }
    
    @Override
    public float getManualScale() {
        return 12.0f;
    }
    
    @Override
    public String getUniqueName() {
        return "IE:Feedthrough";
    }
    
    @Override
    public boolean isBlockTrigger(final IBlockState state) {
        return WireApi.getWireType(state) != null;
    }
    
    @Override
    public boolean createStructure(final World world, final BlockPos pos, EnumFacing side, final EntityPlayer player) {
        final IBlockState stateHere = world.func_180495_p(pos).func_185899_b((IBlockAccess)world, pos);
        if (stateHere.func_177227_a().contains(IEProperties.FACING_ALL)) {
            side = (EnumFacing)stateHere.func_177229_b((IProperty)IEProperties.FACING_ALL);
        }
        Set<ImmersiveNetHandler.Connection> connHere = ImmersiveNetHandler.INSTANCE.getConnections(world, pos);
        if (connHere == null) {
            connHere = (Set<ImmersiveNetHandler.Connection>)ImmutableSet.of();
        }
        if (connHere.size() > 1) {
            return false;
        }
        final WireType wire = WireApi.getWireType(stateHere);
        if (wire == null) {
            return false;
        }
        final BlockPos middlePos = pos.func_177972_a(side);
        final IBlockState middle = world.func_180495_p(middlePos).func_185899_b((IBlockAccess)world, middlePos);
        if (!middle.func_185917_h() || middle.func_177230_c().hasTileEntity(middle) || middle.func_185901_i() != EnumBlockRenderType.MODEL) {
            return false;
        }
        final BlockPos otherPos = pos.func_177967_a(side, 2);
        final IBlockState otherConn = world.func_180495_p(otherPos).func_185899_b((IBlockAccess)world, otherPos);
        if (WireApi.getWireType(otherConn) != wire) {
            return false;
        }
        if (otherConn.func_177229_b((IProperty)IEProperties.FACING_ALL) != side.func_176734_d()) {
            return false;
        }
        Set<ImmersiveNetHandler.Connection> connOther = ImmersiveNetHandler.INSTANCE.getConnections(world, otherPos);
        if (connOther == null) {
            connOther = (Set<ImmersiveNetHandler.Connection>)ImmutableSet.of();
        }
        if (connOther.size() > 1) {
            return false;
        }
        ImmersiveNetHandler.Connection c = null;
        if (connOther.stream().anyMatch(c -> c.end.equals((Object)pos))) {
            return false;
        }
        final Iterator<ImmersiveNetHandler.Connection> iterator = connOther.iterator();
        while (iterator.hasNext()) {
            c = iterator.next();
            if (connHere.stream().anyMatch(c2 -> c2.end.equals((Object)c.end))) {
                return false;
            }
        }
        final ItemStack hammer = player.func_184614_ca().func_77973_b().getToolClasses(player.func_184614_ca()).contains("IE_HAMMER") ? player.func_184614_ca() : player.func_184592_cb();
        if (MultiblockHandler.fireMultiblockFormationEventPost(player, this, pos, hammer).isCanceled()) {
            return false;
        }
        if (!world.field_72995_K) {
            final IBlockState state = IEContent.blockConnectors.func_176223_P().func_177226_a((IProperty)IEContent.blockConnectors.property, (Comparable)BlockTypes_Connector.FEEDTHROUGH).func_177226_a((IProperty)IEProperties.FACING_ALL, (Comparable)side);
            final BlockPos masterPos = pos.func_177972_a(side);
            final TileEntityFeedthrough master = this.setBlock(world, masterPos, state, wire, middle, 0);
            if (master != null) {
                this.moveConnectionsToMaster(connOther, world, true, master);
                this.moveConnectionsToMaster(connHere, world, false, master);
                master.markContainingBlockForUpdate(null);
            }
            this.setBlock(world, pos, state, wire, middle, -1);
            this.setBlock(world, pos.func_177967_a(side, 2), state, wire, middle, 1);
        }
        return true;
    }
    
    private void moveConnectionsToMaster(final Collection<ImmersiveNetHandler.Connection> conns, final World world, final boolean positive, final TileEntityFeedthrough master) {
        final BlockPos masterPos = master.func_174877_v();
        for (final ImmersiveNetHandler.Connection c : ImmutableSet.copyOf((Collection)conns)) {
            final ImmersiveNetHandler.Connection reverse = ImmersiveNetHandler.INSTANCE.getReverseConnection(world.field_73011_w.getDimension(), c);
            if (positive) {
                master.connPositive = c.end;
            }
            else {
                master.hasNegative = true;
            }
            ApiUtils.moveConnectionEnd(reverse, masterPos, world);
        }
    }
    
    @Nullable
    private TileEntityFeedthrough setBlock(final World world, final BlockPos here, final IBlockState newState, final WireType wire, final IBlockState middle, final int offset) {
        world.func_175656_a(here, newState);
        final TileEntity te = world.func_175625_s(here);
        if (te instanceof TileEntityFeedthrough) {
            final TileEntityFeedthrough feedthrough = (TileEntityFeedthrough)te;
            feedthrough.reference = wire;
            feedthrough.stateForMiddle = middle;
            feedthrough.offset = offset;
            world.func_175664_x(here);
            world.func_175641_c(here, feedthrough.func_145838_q(), 253, 0);
            return feedthrough;
        }
        return null;
    }
    
    @Override
    public IngredientStack[] getTotalMaterials() {
        return new IngredientStack[] { new IngredientStack(new ItemStack((Block)IEContent.blockConnectors, 2)), new IngredientStack(new ItemStack(Blocks.field_150342_X, 1).func_190924_f("Arbitrary solid block")) };
    }
    
    static {
        MultiblockFeedthrough.instance = new MultiblockFeedthrough();
        MultiblockFeedthrough.structure = new ItemStack[1][1][3];
        MultiblockFeedthrough.structure[0][0][0] = new ItemStack((Block)IEContent.blockConnectors, 1);
        MultiblockFeedthrough.structure[0][0][1] = new ItemStack(Blocks.field_150342_X, 1).func_190924_f("tile.immersiveengineering.arb_solid.name");
        MultiblockFeedthrough.structure[0][0][2] = new ItemStack((Block)IEContent.blockConnectors, 1);
    }
}
