// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3i;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.FluidTankProperties;
import blusunrize.immersiveengineering.common.Config;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.EnumHand;
import net.minecraftforge.common.model.IModelState;
import blusunrize.immersiveengineering.common.util.chickenbones.Matrix4;
import net.minecraft.util.math.RayTraceResult;
import blusunrize.immersiveengineering.api.AdvancedAABB;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.common.model.TRSRTransformation;
import java.util.Optional;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraftforge.client.ForgeHooksClient;
import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraft.client.Minecraft;
import net.minecraft.init.Blocks;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraft.tileentity.TileEntity;
import java.util.Collection;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import blusunrize.immersiveengineering.common.util.Utils;
import java.util.Map;
import java.util.Collections;
import net.minecraft.world.World;
import java.util.Iterator;
import net.minecraftforge.oredict.OreDictionary;
import com.google.common.collect.Lists;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.blocks.wooden.BlockTypes_WoodenDecoration;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.client.model.obj.OBJModel;
import java.util.HashMap;
import javax.annotation.Nullable;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import java.util.function.Function;
import java.util.ArrayList;
import java.util.Set;
import net.minecraft.util.math.BlockPos;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.client.models.IOBJModelCallback;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.api.fluid.IFluidPipe;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntityFluidPipe extends TileEntityIEBase implements IFluidPipe, IEBlockInterfaces.IAdvancedHasObjProperty, IOBJModelCallback<IBlockState>, IEBlockInterfaces.IColouredTile, IEBlockInterfaces.IPlayerInteraction, IEBlockInterfaces.IHammerInteraction, IEBlockInterfaces.IPlacementInteraction, IEBlockInterfaces.IAdvancedSelectionBounds, IEBlockInterfaces.IAdvancedCollisionBounds, IEBlockInterfaces.IAdditionalDrops, IEBlockInterfaces.INeighbourChangeTile
{
    static ConcurrentHashMap<BlockPos, Set<DirectionalFluidOutput>> indirectConnections;
    public static ArrayList<Function<ItemStack, Boolean>> validPipeCovers;
    public static ArrayList<Function<ItemStack, Boolean>> climbablePipeCovers;
    public int[] sideConfig;
    public ItemStack pipeCover;
    private byte connections;
    @Nullable
    private EnumDyeColor color;
    PipeFluidHandler[] sidedHandlers;
    public static HashMap<String, OBJModel.OBJState> cachedOBJStates;
    static String[] CONNECTIONS;
    
    public TileEntityFluidPipe() {
        this.sideConfig = new int[] { 0, 0, 0, 0, 0, 0 };
        this.pipeCover = ItemStack.field_190927_a;
        this.connections = 0;
        this.color = null;
        this.sidedHandlers = new PipeFluidHandler[] { new PipeFluidHandler(this, EnumFacing.DOWN), new PipeFluidHandler(this, EnumFacing.UP), new PipeFluidHandler(this, EnumFacing.NORTH), new PipeFluidHandler(this, EnumFacing.SOUTH), new PipeFluidHandler(this, EnumFacing.WEST), new PipeFluidHandler(this, EnumFacing.EAST) };
    }
    
    public static void initCovers() {
        final ArrayList<ItemStack> scaffolds = Lists.newArrayList((Object[])new ItemStack[] { new ItemStack((Block)IEContent.blockWoodenDecoration, 1, BlockTypes_WoodenDecoration.SCAFFOLDING.getMeta()), new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_0.getMeta()), new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_1.getMeta()), new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_2.getMeta()), new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.ALUMINUM_SCAFFOLDING_0.getMeta()), new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.ALUMINUM_SCAFFOLDING_1.getMeta()), new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.ALUMINUM_SCAFFOLDING_2.getMeta()) });
        TileEntityFluidPipe.validPipeCovers.add(new Function<ItemStack, Boolean>() {
            @Nullable
            @Override
            public Boolean apply(final ItemStack input) {
                if (input.func_190926_b()) {
                    return Boolean.FALSE;
                }
                for (final ItemStack stack : scaffolds) {
                    if (OreDictionary.itemMatches(stack, input, false)) {
                        return Boolean.TRUE;
                    }
                }
                return Boolean.FALSE;
            }
        });
        TileEntityFluidPipe.climbablePipeCovers.add(new Function<ItemStack, Boolean>() {
            @Nullable
            @Override
            public Boolean apply(final ItemStack input) {
                if (input.func_190926_b()) {
                    return Boolean.FALSE;
                }
                for (final ItemStack stack : scaffolds) {
                    if (OreDictionary.itemMatches(stack, input, false)) {
                        return Boolean.TRUE;
                    }
                }
                return Boolean.FALSE;
            }
        });
    }
    
    public static Set<DirectionalFluidOutput> getConnectedFluidHandlers(final BlockPos node, final World world) {
        if (TileEntityFluidPipe.indirectConnections.containsKey(node)) {
            return TileEntityFluidPipe.indirectConnections.get(node);
        }
        final ArrayList<BlockPos> openList = new ArrayList<BlockPos>();
        final ArrayList<BlockPos> closedList = new ArrayList<BlockPos>();
        final Set<DirectionalFluidOutput> fluidHandlers = Collections.newSetFromMap(new ConcurrentHashMap<DirectionalFluidOutput, Boolean>());
        openList.add(node);
        while (!openList.isEmpty() && closedList.size() < 1024) {
            final BlockPos next = openList.get(0);
            final TileEntity pipeTile = Utils.getExistingTileEntity(world, next);
            if (!closedList.contains(next) && pipeTile instanceof IFluidPipe) {
                if (pipeTile instanceof TileEntityFluidPipe) {
                    closedList.add(next);
                }
                for (int i = 0; i < 6; ++i) {
                    final EnumFacing fd = EnumFacing.func_82600_a(i);
                    if (((IFluidPipe)pipeTile).hasOutputConnection(fd)) {
                        final BlockPos nextPos = next.func_177972_a(fd);
                        final TileEntity adjacentTile = Utils.getExistingTileEntity(world, nextPos);
                        if (adjacentTile != null) {
                            if (adjacentTile instanceof TileEntityFluidPipe) {
                                openList.add(nextPos);
                            }
                            else if (adjacentTile.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, fd.func_176734_d())) {
                                final IFluidHandler handler = (IFluidHandler)adjacentTile.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, fd.func_176734_d());
                                if (handler != null) {
                                    final IFluidTankProperties[] tankInfo = handler.getTankProperties();
                                    if (tankInfo != null && tankInfo.length > 0) {
                                        fluidHandlers.add(new DirectionalFluidOutput(handler, adjacentTile, fd));
                                    }
                                }
                            }
                        }
                    }
                }
            }
            openList.remove(0);
        }
        if (FMLCommonHandler.instance().getEffectiveSide() == Side.SERVER && !TileEntityFluidPipe.indirectConnections.containsKey(node)) {
            TileEntityFluidPipe.indirectConnections.put(node, Collections.newSetFromMap(new ConcurrentHashMap<DirectionalFluidOutput, Boolean>()));
            TileEntityFluidPipe.indirectConnections.get(node).addAll(fluidHandlers);
        }
        return fluidHandlers;
    }
    
    public void onLoad() {
        super.onLoad();
        if (!this.field_145850_b.field_72995_K) {
            boolean changed = false;
            for (final EnumFacing f : EnumFacing.field_82609_l) {
                changed |= this.updateConnectionByte(f);
            }
            if (changed) {
                this.field_145850_b.func_175685_c(this.field_174879_c, this.func_145838_q(), false);
                this.markContainingBlockForUpdate(null);
            }
        }
    }
    
    public void func_145843_s() {
        super.func_145843_s();
        if (!this.field_145850_b.field_72995_K) {
            TileEntityFluidPipe.indirectConnections.clear();
        }
    }
    
    @Override
    public void onEntityCollision(final World world, final Entity entity) {
        if (!(entity instanceof EntityLivingBase) || ((EntityLivingBase)entity).func_70617_f_() || this.pipeCover.func_190926_b()) {
            return;
        }
        boolean climb = false;
        for (final Function<ItemStack, Boolean> f : TileEntityFluidPipe.climbablePipeCovers) {
            if (f != null && f.apply(this.pipeCover) == Boolean.TRUE) {
                climb = true;
                break;
            }
        }
        if (!climb) {
            return;
        }
        final float f2 = 0.15f;
        if (entity.field_70159_w < -f2) {
            entity.field_70159_w = -f2;
        }
        if (entity.field_70159_w > f2) {
            entity.field_70159_w = f2;
        }
        if (entity.field_70179_y < -f2) {
            entity.field_70179_y = -f2;
        }
        if (entity.field_70179_y > f2) {
            entity.field_70179_y = f2;
        }
        entity.field_70143_R = 0.0f;
        if (entity.field_70181_x < -0.15) {
            entity.field_70181_x = -0.15;
        }
        if (entity.field_70181_x < 0.0 && entity instanceof EntityPlayer && entity.func_70093_af()) {
            entity.field_70181_x = 0.05;
            return;
        }
        if (entity.field_70123_F) {
            entity.field_70181_x = 0.2;
        }
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.sideConfig = nbt.func_74759_k("sideConfig");
        if (this.sideConfig == null || this.sideConfig.length != 6) {
            this.sideConfig = new int[] { 0, 0, 0, 0, 0, 0 };
        }
        this.pipeCover = new ItemStack(nbt.func_74775_l("pipeCover"));
        final EnumDyeColor oldColor = this.color;
        if (nbt.func_150297_b("color", 3)) {
            this.color = EnumDyeColor.func_176764_b(nbt.func_74762_e("color"));
        }
        else {
            this.color = null;
        }
        final byte oldConns = this.connections;
        this.connections = nbt.func_74771_c("connections");
        if (this.field_145850_b != null && this.field_145850_b.field_72995_K && (this.connections != oldConns || this.color != oldColor)) {
            final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            this.field_145850_b.func_184138_a(this.field_174879_c, state, state, 3);
        }
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        nbt.func_74783_a("sideConfig", this.sideConfig);
        if (!this.pipeCover.func_190926_b()) {
            nbt.func_74782_a("pipeCover", (NBTBase)this.pipeCover.func_77955_b(new NBTTagCompound()));
        }
        nbt.func_74774_a("connections", this.connections);
        if (this.color != null) {
            nbt.func_74768_a("color", this.color.func_176765_a());
        }
    }
    
    boolean canOutputPressurized(final TileEntity output, final boolean consumePower) {
        return output instanceof IFluidPipe && ((IFluidPipe)output).canOutputPressurized(consumePower);
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY && facing != null && this.sideConfig[facing.ordinal()] == 0) || super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY && facing != null && this.sideConfig[facing.ordinal()] == 0) {
            return (T)this.sidedHandlers[facing.ordinal()];
        }
        return super.getCapability(capability, facing);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<BakedQuad> modifyQuads(final IBlockState object, final List<BakedQuad> quads) {
        if (!this.pipeCover.func_190926_b()) {
            final Block b = Block.func_149634_a(this.pipeCover.func_77973_b());
            final IBlockState state = (b != null) ? b.func_176203_a(this.pipeCover.func_77960_j()) : Blocks.field_150348_b.func_176223_P();
            final IBakedModel model = Minecraft.func_71410_x().func_175602_ab().func_175023_a().func_178125_b(state);
            final BlockRenderLayer curL = MinecraftForgeClient.getRenderLayer();
            if (model != null) {
                for (final BlockRenderLayer layer : BlockRenderLayer.values()) {
                    ForgeHooksClient.setRenderLayer(layer);
                    for (final EnumFacing facing : EnumFacing.field_82609_l) {
                        quads.addAll(model.func_188616_a(state, facing, 0L));
                    }
                    quads.addAll(model.func_188616_a(state, (EnumFacing)null, 0L));
                }
            }
            ForgeHooksClient.setRenderLayer(curL);
        }
        return quads;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public String getCacheKey(final IBlockState object) {
        return this.getRenderCacheKey();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public Optional<TRSRTransformation> applyTransformations(final IBlockState object, final String group, final Optional<TRSRTransformation> transform) {
        return transform;
    }
    
    @Override
    public Collection<ItemStack> getExtraDrops(final EntityPlayer player, final IBlockState state) {
        if (!this.pipeCover.func_190926_b()) {
            return Lists.newArrayList((Object[])new ItemStack[] { this.pipeCover });
        }
        return null;
    }
    
    @Override
    public void onNeighborBlockChange(final BlockPos otherPos) {
        final EnumFacing dir = EnumFacing.func_176737_a((float)(otherPos.func_177958_n() - this.field_174879_c.func_177958_n()), (float)(otherPos.func_177956_o() - this.field_174879_c.func_177956_o()), (float)(otherPos.func_177952_p() - this.field_174879_c.func_177952_p()));
        if (this.updateConnectionByte(dir)) {
            this.field_145850_b.func_175695_a(this.field_174879_c, this.func_145838_q(), dir);
            this.markContainingBlockForUpdate(null);
        }
    }
    
    public boolean updateConnectionByte(final EnumFacing dir) {
        final byte oldConn = this.connections;
        final int i = dir.func_176745_a();
        final int mask = 1 << i;
        this.connections &= (byte)~mask;
        final TileEntity con = Utils.getExistingTileEntity(this.field_145850_b, this.func_174877_v().func_177972_a(dir));
        if (this.sideConfig[i] == 0 && con != null && con.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, dir.func_176734_d())) {
            final IFluidHandler handler = (IFluidHandler)con.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, dir.func_176734_d());
            if (handler != null) {
                final IFluidTankProperties[] tankInfo = handler.getTankProperties();
                if (tankInfo != null && tankInfo.length > 0) {
                    this.connections |= (byte)mask;
                }
            }
        }
        return oldConn != this.connections;
    }
    
    public byte getAvailableConnectionByte() {
        byte connections = 0;
        for (int i = 5; i >= 0; --i) {
            final EnumFacing dir = EnumFacing.func_82600_a(i);
            final TileEntity con = Utils.getExistingTileEntity(this.field_145850_b, this.func_174877_v().func_177972_a(dir));
            connections <<= 1;
            if (con != null && con.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, dir.func_176734_d())) {
                final IFluidHandler handler = (IFluidHandler)con.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, dir.func_176734_d());
                if (handler != null) {
                    final IFluidTankProperties[] tankInfo = handler.getTankProperties();
                    if (tankInfo != null && tankInfo.length > 0) {
                        connections |= 0x1;
                    }
                }
            }
        }
        return connections;
    }
    
    public int getConnectionStyle(final int connection) {
        if (this.sideConfig[connection] == -1) {
            return 0;
        }
        if ((this.connections & 1 << connection) == 0x0) {
            return 0;
        }
        if (this.connections != 3 && this.connections != 12 && this.connections != 48) {
            return 1;
        }
        final TileEntity con = this.field_145850_b.func_175625_s(this.func_174877_v().func_177972_a(EnumFacing.func_82600_a(connection)));
        if (con instanceof TileEntityFluidPipe) {
            final byte tileConnections = ((TileEntityFluidPipe)con).connections;
            if (this.connections == tileConnections) {
                return 0;
            }
        }
        return 1;
    }
    
    public void toggleSide(final int side) {
        final int[] sideConfig = this.sideConfig;
        ++sideConfig[side];
        if (this.sideConfig[side] > 0) {
            this.sideConfig[side] = -1;
        }
        this.func_70296_d();
        final EnumFacing fd = EnumFacing.func_82600_a(side);
        final TileEntity connected = this.field_145850_b.func_175625_s(this.func_174877_v().func_177972_a(fd));
        if (connected instanceof TileEntityFluidPipe) {
            ((TileEntityFluidPipe)connected).sideConfig[fd.func_176734_d().ordinal()] = this.sideConfig[side];
            connected.func_70296_d();
            this.field_145850_b.func_175641_c(this.func_174877_v().func_177972_a(fd), this.func_145838_q(), 0, 0);
        }
        this.updateConnectionByte(EnumFacing.func_82600_a(side));
        this.field_145850_b.func_175641_c(this.func_174877_v(), this.func_145838_q(), 0, 0);
    }
    
    @Override
    public boolean func_145842_c(final int id, final int arg) {
        if (id == 0) {
            this.markContainingBlockForUpdate(null);
            return true;
        }
        return false;
    }
    
    public float[] getBlockBounds() {
        return null;
    }
    
    @Override
    public List<AxisAlignedBB> getAdvancedColisionBounds() {
        final List<AxisAlignedBB> list = Lists.newArrayList();
        if (!this.pipeCover.func_190926_b()) {
            list.add(new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0).func_186662_g(-0.03125).func_186670_a(this.func_174877_v()));
            return list;
        }
        if (this.connections == 48) {
            list.add(new AxisAlignedBB(0.0, 0.25, 0.25, 1.0, 0.75, 0.75).func_186670_a(this.func_174877_v()));
            if ((this.connections & 0x10) == 0x0) {
                list.add(new AxisAlignedBB(0.0, 0.125, 0.125, 0.125, 0.875, 0.875).func_186670_a(this.func_174877_v()));
            }
            if ((this.connections & 0x20) == 0x0) {
                list.add(new AxisAlignedBB(0.875, 0.125, 0.125, 1.0, 0.875, 0.875).func_186670_a(this.func_174877_v()));
            }
        }
        else if (this.connections == 12) {
            list.add(new AxisAlignedBB(0.25, 0.25, 0.0, 0.75, 0.75, 1.0).func_186670_a(this.func_174877_v()));
            if ((this.connections & 0x4) == 0x0) {
                list.add(new AxisAlignedBB(0.125, 0.125, 0.0, 0.875, 0.875, 0.125).func_186670_a(this.func_174877_v()));
            }
            if ((this.connections & 0x8) == 0x0) {
                list.add(new AxisAlignedBB(0.125, 0.125, 0.875, 0.875, 0.875, 1.0).func_186670_a(this.func_174877_v()));
            }
        }
        else if (this.connections == 3) {
            list.add(new AxisAlignedBB(0.25, 0.0, 0.25, 0.75, 1.0, 0.75).func_186670_a(this.func_174877_v()));
            if ((this.connections & 0x1) == 0x0) {
                list.add(new AxisAlignedBB(0.125, 0.0, 0.125, 0.875, 0.125, 0.875).func_186670_a(this.func_174877_v()));
            }
            if ((this.connections & 0x2) == 0x0) {
                list.add(new AxisAlignedBB(0.125, 0.875, 0.125, 0.875, 1.0, 0.875).func_186670_a(this.func_174877_v()));
            }
        }
        else {
            list.add(new AxisAlignedBB(0.25, 0.25, 0.25, 0.75, 0.75, 0.75).func_186670_a(this.func_174877_v()));
            for (int i = 0; i < 6; ++i) {
                if ((this.connections & 1 << i) != 0x0) {
                    list.add(new AxisAlignedBB((i == 4) ? 0.0 : ((i == 5) ? 0.875 : 0.125), (i == 0) ? 0.0 : ((i == 1) ? 0.875 : 0.125), (i == 2) ? 0.0 : ((i == 3) ? 0.875 : 0.125), (i == 4) ? 0.125 : ((i == 5) ? 1.0 : 0.875), (i == 0) ? 0.125 : ((i == 1) ? 1.0 : 0.875), (i == 2) ? 0.125 : ((i == 3) ? 1.0 : 0.875)).func_186670_a(this.func_174877_v()));
                }
            }
        }
        return list;
    }
    
    @Override
    public List<AxisAlignedBB> getAdvancedSelectionBounds() {
        final List<AxisAlignedBB> list = Lists.newArrayList();
        byte availableConnections = this.getAvailableConnectionByte();
        final double[] baseAABB = this.pipeCover.func_190926_b() ? new double[] { 0.25, 0.75, 0.25, 0.75, 0.25, 0.75 } : new double[] { 0.002, 0.998, 0.002, 0.998, 0.002, 0.998 };
        for (int i = 0; i < 6; ++i) {
            final double depth = (this.getConnectionStyle(i) == 0) ? 0.25 : 0.125;
            final double size = (this.getConnectionStyle(i) == 0) ? 0.25 : 0.125;
            if ((availableConnections & 0x1) == 0x1) {
                list.add(new AdvancedAABB(new AxisAlignedBB((i == 4) ? 0.0 : ((i == 5) ? (1.0 - depth) : size), (i == 0) ? 0.0 : ((i == 1) ? (1.0 - depth) : size), (i == 2) ? 0.0 : ((i == 3) ? (1.0 - depth) : size), (i == 4) ? depth : ((i == 5) ? 1.0 : (1.0 - size)), (i == 0) ? depth : ((i == 1) ? 1.0 : (1.0 - size)), (i == 2) ? depth : ((i == 3) ? 1.0 : (1.0 - size))).func_186670_a(this.func_174877_v()), EnumFacing.func_82600_a(i)));
            }
            if ((this.connections & 1 << i) != 0x0) {
                final double[] array = baseAABB;
                final int n = i;
                array[n] += ((i % 2 == 1) ? 0.125 : -0.125);
            }
            baseAABB[i] = Math.min(Math.max(baseAABB[i], 0.0), 1.0);
            availableConnections >>= 1;
        }
        list.add(new AdvancedAABB(new AxisAlignedBB(baseAABB[4], baseAABB[0], baseAABB[2], baseAABB[5], baseAABB[1], baseAABB[3]).func_186670_a(this.func_174877_v()), null));
        return list;
    }
    
    @Override
    public boolean isOverrideBox(final AxisAlignedBB box, final EntityPlayer player, final RayTraceResult mop, final ArrayList<AxisAlignedBB> list) {
        if (box instanceof AdvancedAABB && box.func_186662_g(0.002).func_72318_a(mop.field_72307_f)) {
            final AxisAlignedBB changedBox = (((AdvancedAABB)box).fd != null) ? box.func_72314_b((((AdvancedAABB)box).fd.func_82601_c() != 0) ? 0.0 : 0.03125, (((AdvancedAABB)box).fd.func_96559_d() != 0) ? 0.0 : 0.03125, (((AdvancedAABB)box).fd.func_82599_e() != 0) ? 0.0 : 0.03125) : box;
            list.add(changedBox);
            return true;
        }
        return false;
    }
    
    String getRenderCacheKey() {
        final StringBuilder key = new StringBuilder();
        for (int i = 0; i < 6; ++i) {
            if ((this.connections & 1 << i) != 0x0) {
                key.append((this.getConnectionStyle(i) == 1) ? "2" : "1");
            }
            else {
                key.append("0");
            }
        }
        if (!this.pipeCover.func_190926_b()) {
            key.append("scaf:").append(this.pipeCover);
        }
        key.append(this.color);
        return key.toString();
    }
    
    private static short getConnectionsFromKey(final String key) {
        short ret = 0;
        for (int i = 0; i < 6; ++i) {
            final char c = key.charAt(i);
            switch (c) {
                case '2': {
                    ret |= (short)(1 << i | 1 << i + 8);
                    break;
                }
                case '1': {
                    ret |= (short)(1 << i);
                    break;
                }
            }
        }
        return ret;
    }
    
    private static int getConnectionStyle(final int dir, final short conns) {
        return 0x1 & conns >> dir + 8;
    }
    
    @Override
    public OBJModel.OBJState getOBJState() {
        final String key = this.getRenderCacheKey();
        return getStateFromKey(key);
    }
    
    public static OBJModel.OBJState getStateFromKey(final String key) {
        if (!TileEntityFluidPipe.cachedOBJStates.containsKey(key)) {
            final ArrayList<String> parts = new ArrayList<String>();
            Matrix4 rotationMatrix = new Matrix4(TRSRTransformation.identity().getMatrix());
            final short connections = getConnectionsFromKey(key);
            final int totalConnections = Integer.bitCount(connections & 0xFF);
            final boolean straightY = (connections & 0x3) == 0x3;
            final boolean straightZ = (connections & 0xC) == 0xC;
            final boolean straightX = (connections & 0x30) == 0x30;
            switch (totalConnections) {
                case 0: {
                    parts.add("center");
                    break;
                }
                case 1: {
                    parts.add("stopper");
                    if ((connections & 0x2) != 0x0) {
                        rotationMatrix.rotate(3.141592653589793, 0.0, 0.0, 1.0);
                    }
                    else if ((connections & 0x4) != 0x0) {
                        rotationMatrix.rotate(1.5707963267948966, 1.0, 0.0, 0.0);
                    }
                    else if ((connections & 0x8) != 0x0) {
                        rotationMatrix.rotate(-1.5707963267948966, 1.0, 0.0, 0.0);
                    }
                    else if ((connections & 0x10) != 0x0) {
                        rotationMatrix.rotate(-1.5707963267948966, 0.0, 0.0, 1.0);
                    }
                    else if ((connections & 0x20) != 0x0) {
                        rotationMatrix.rotate(1.5707963267948966, 0.0, 0.0, 1.0);
                    }
                    parts.add("con_yMin");
                    break;
                }
                case 2: {
                    if (straightY) {
                        parts.add("pipe_y");
                        if (getConnectionStyle(0, connections) == 1) {
                            parts.add("con_yMin");
                        }
                        if (getConnectionStyle(1, connections) == 1) {
                            parts.add("con_yMax");
                            break;
                        }
                        break;
                    }
                    else if (straightZ) {
                        parts.add("pipe_z");
                        if (getConnectionStyle(2, connections) == 1) {
                            parts.add("con_zMin");
                        }
                        if (getConnectionStyle(3, connections) == 1) {
                            parts.add("con_zMax");
                            break;
                        }
                        break;
                    }
                    else {
                        if (!straightX) {
                            parts.add("curve");
                            parts.add("con_yMin");
                            parts.add("con_zMin");
                            final byte connectTo = (byte)(connections & 0x3C);
                            if ((connections & 0x3) != 0x0) {
                                if (connectTo == 16) {
                                    rotationMatrix.rotate(1.5707963267948966, 0.0, 1.0, 0.0);
                                }
                                else if (connectTo == 32) {
                                    rotationMatrix.rotate(-1.5707963267948966, 0.0, 1.0, 0.0);
                                }
                                else if (connectTo == 8) {
                                    rotationMatrix.rotate(3.141592653589793, 0.0, 1.0, 0.0);
                                }
                                if ((connections & 0x2) != 0x0) {
                                    rotationMatrix.rotate(3.141592653589793, 0.0, 0.0, 1.0);
                                }
                            }
                            else {
                                rotationMatrix.rotate(-1.5707963267948966, 0.0, 0.0, 1.0);
                                if (connectTo == 40) {
                                    rotationMatrix.rotate(3.141592653589793, 1.0, 0.0, 0.0);
                                }
                                else if (connectTo == 24) {
                                    rotationMatrix.rotate(-1.5707963267948966, 1.0, 0.0, 0.0);
                                }
                                else if (connectTo == 36) {
                                    rotationMatrix.rotate(1.5707963267948966, 1.0, 0.0, 0.0);
                                }
                            }
                            break;
                        }
                        parts.add("pipe_x");
                        if (getConnectionStyle(4, connections) == 1) {
                            parts.add("con_xMin");
                        }
                        if (getConnectionStyle(5, connections) == 1) {
                            parts.add("con_xMax");
                            break;
                        }
                        break;
                    }
                    break;
                }
                case 3: {
                    if (straightX || straightZ || straightY) {
                        parts.add("tcross");
                        parts.add("con_yMin");
                        parts.add("con_zMin");
                        parts.add("con_zMax");
                        if (straightX) {
                            rotationMatrix.rotate(1.5707963267948966, 0.0, 1.0, 0.0);
                            if ((connections & 0x4) != 0x0) {
                                rotationMatrix.rotate(1.5707963267948966, 0.0, 0.0, 1.0);
                                break;
                            }
                            if ((connections & 0x8) != 0x0) {
                                rotationMatrix.rotate(-1.5707963267948966, 0.0, 0.0, 1.0);
                                break;
                            }
                            if ((connections & 0x2) != 0x0) {
                                rotationMatrix.rotate(3.141592653589793, 0.0, 0.0, 1.0);
                                break;
                            }
                            break;
                        }
                        else if (straightY) {
                            rotationMatrix.rotate(1.5707963267948966, 1.0, 0.0, 0.0);
                            if ((connections & 0x10) != 0x0) {
                                rotationMatrix.rotate(-1.5707963267948966, 0.0, 0.0, 1.0);
                                break;
                            }
                            if ((connections & 0x20) != 0x0) {
                                rotationMatrix.rotate(1.5707963267948966, 0.0, 0.0, 1.0);
                                break;
                            }
                            if ((connections & 0x8) != 0x0) {
                                rotationMatrix.rotate(3.141592653589793, 0.0, 0.0, 1.0);
                                break;
                            }
                            break;
                        }
                        else {
                            if ((connections & 0x10) != 0x0) {
                                rotationMatrix.rotate(-1.5707963267948966, 0.0, 0.0, 1.0);
                                break;
                            }
                            if ((connections & 0x20) != 0x0) {
                                rotationMatrix.rotate(1.5707963267948966, 0.0, 0.0, 1.0);
                                break;
                            }
                            if ((connections & 0x2) != 0x0) {
                                rotationMatrix.rotate(3.141592653589793, 0.0, 0.0, 1.0);
                                break;
                            }
                            break;
                        }
                    }
                    else {
                        parts.add("tcurve");
                        parts.add("con_yMin");
                        parts.add("con_zMin");
                        parts.add("con_xMax");
                        if ((connections & 0x8) != 0x0) {
                            if ((connections & 0x10) != 0x0) {
                                rotationMatrix.rotate(3.141592653589793, 0.0, 1.0, 0.0);
                            }
                            else {
                                rotationMatrix.rotate(-1.5707963267948966, 0.0, 1.0, 0.0);
                            }
                        }
                        else if ((connections & 0x10) != 0x0) {
                            rotationMatrix.rotate(1.5707963267948966, 0.0, 1.0, 0.0);
                        }
                        if ((connections & 0x2) != 0x0) {
                            rotationMatrix.rotate(1.5707963267948966, 0.0, 0.0, 1.0);
                            break;
                        }
                        break;
                    }
                    break;
                }
                case 4: {
                    final boolean cross = (straightX && straightZ) || (straightX && straightY) || (straightZ && straightY);
                    if (cross) {
                        parts.add("cross");
                        parts.add("con_yMin");
                        parts.add("con_yMax");
                        parts.add("con_zMin");
                        parts.add("con_zMax");
                        if (!straightY) {
                            rotationMatrix.rotate(1.5707963267948966, 0.0, 0.0, 1.0);
                            break;
                        }
                        if (straightX) {
                            rotationMatrix.rotate(1.5707963267948966, 0.0, 1.0, 0.0);
                            break;
                        }
                        break;
                    }
                    else {
                        parts.add("tcross2");
                        parts.add("con_yMin");
                        parts.add("con_zMin");
                        parts.add("con_zMax");
                        parts.add("con_xMax");
                        if (straightZ) {
                            if ((connections & 0x10) != 0x0) {
                                rotationMatrix.rotate(3.141592653589793, 0.0, 1.0, 0.0);
                            }
                            if ((connections & 0x2) != 0x0) {
                                rotationMatrix.rotate(1.5707963267948966, 0.0, 0.0, 1.0);
                                break;
                            }
                            break;
                        }
                        else if (straightY) {
                            rotationMatrix.rotate(1.5707963267948966, 1.0, 0.0, 0.0);
                            if ((connections & 0x8) != 0x0) {
                                rotationMatrix.rotate(1.5707963267948966, 0.0, 0.0, 1.0);
                                if ((connections & 0x10) != 0x0) {
                                    rotationMatrix.rotate(1.5707963267948966, 0.0, 0.0, 1.0);
                                    break;
                                }
                                break;
                            }
                            else {
                                if ((connections & 0x10) != 0x0) {
                                    rotationMatrix.rotate(-1.5707963267948966, 0.0, 0.0, 1.0);
                                    break;
                                }
                                break;
                            }
                        }
                        else {
                            rotationMatrix.rotate(1.5707963267948966, 0.0, 1.0, 0.0);
                            if ((connections & 0x8) != 0x0) {
                                rotationMatrix.rotate(3.141592653589793, 0.0, 1.0, 0.0);
                            }
                            if ((connections & 0x2) != 0x0) {
                                rotationMatrix.rotate(1.5707963267948966, 0.0, 0.0, 1.0);
                                break;
                            }
                            break;
                        }
                    }
                    break;
                }
                case 5: {
                    parts.add("tcross3");
                    parts.add("con_yMin");
                    parts.add("con_yMax");
                    parts.add("con_zMin");
                    parts.add("con_zMax");
                    parts.add("con_xMax");
                    if (straightZ) {
                        if (straightY) {
                            if ((connections & 0x10) != 0x0) {
                                rotationMatrix.rotate(3.141592653589793, 0.0, 1.0, 0.0);
                                break;
                            }
                            break;
                        }
                        else {
                            if (straightX) {
                                rotationMatrix.rotate(((connections & 0x2) != 0x0) ? 1.5707963267948966 : -1.5707963267948966, 0.0, 0.0, 1.0);
                                break;
                            }
                            break;
                        }
                    }
                    else {
                        if (!straightX) {
                            break;
                        }
                        rotationMatrix.rotate(1.5707963267948966, 0.0, 1.0, 0.0);
                        if ((connections & 0x8) != 0x0) {
                            rotationMatrix.rotate(3.141592653589793, 0.0, 1.0, 0.0);
                            break;
                        }
                        break;
                    }
                    break;
                }
                case 6: {
                    parts.add("con_yMin");
                    parts.add("con_yMax");
                    parts.add("con_zMin");
                    parts.add("con_zMax");
                    parts.add("con_xMin");
                    parts.add("con_xMax");
                    break;
                }
            }
            final Matrix4 matrix6;
            final Matrix4 matrix5;
            final Matrix4 matrix4;
            final Matrix4 tempMatr = matrix4 = (matrix5 = (matrix6 = new Matrix4()));
            final double m03 = 0.5;
            matrix4.m23 = m03;
            matrix5.m13 = m03;
            matrix6.m03 = m03;
            rotationMatrix.leftMultiply(tempMatr);
            tempMatr.invert();
            rotationMatrix = rotationMatrix.multiply(tempMatr);
            TileEntityFluidPipe.cachedOBJStates.put(key, new OBJModel.OBJState((List)parts, true, (IModelState)new TRSRTransformation(rotationMatrix.toMatrix4f())));
        }
        return TileEntityFluidPipe.cachedOBJStates.get(key);
    }
    
    @Override
    public int getRenderColour(final int tintIndex) {
        return 16777215;
    }
    
    @Override
    public boolean interact(final EnumFacing side, final EntityPlayer player, final EnumHand hand, final ItemStack heldItem, final float hitX, final float hitY, final float hitZ) {
        if (heldItem.func_190926_b() && player.func_70093_af() && !this.pipeCover.func_190926_b()) {
            if (!this.field_145850_b.field_72995_K && this.field_145850_b.func_82736_K().func_82766_b("doTileDrops") && !player.field_71075_bZ.field_75098_d) {
                final EntityItem entityitem = player.func_71019_a(this.pipeCover.func_77946_l(), false);
                if (entityitem != null) {
                    entityitem.func_174868_q();
                }
            }
            this.pipeCover = ItemStack.field_190927_a;
            this.markContainingBlockForUpdate(null);
            this.field_145850_b.func_175641_c(this.func_174877_v(), this.func_145838_q(), 255, 0);
            return true;
        }
        if (!heldItem.func_190926_b() && !player.func_70093_af()) {
            for (final Function<ItemStack, Boolean> func : TileEntityFluidPipe.validPipeCovers) {
                if (func.apply(heldItem) == Boolean.TRUE && !OreDictionary.itemMatches(this.pipeCover, heldItem, true)) {
                    if (!this.field_145850_b.field_72995_K && !this.pipeCover.func_190926_b() && this.field_145850_b.func_82736_K().func_82766_b("doTileDrops")) {
                        final EntityItem entityitem2 = player.func_71019_a(this.pipeCover.func_77946_l(), false);
                        if (entityitem2 != null) {
                            entityitem2.func_174868_q();
                        }
                    }
                    this.pipeCover = Utils.copyStackWithAmount(heldItem, 1);
                    if (!player.field_71075_bZ.field_75098_d) {
                        heldItem.func_190918_g(1);
                    }
                    this.markContainingBlockForUpdate(null);
                    this.field_145850_b.func_175641_c(this.func_174877_v(), this.func_145838_q(), 255, 0);
                    return true;
                }
            }
            final int heldDye = Utils.getDye(heldItem);
            if (heldDye != -1) {
                this.color = EnumDyeColor.func_176766_a(heldDye);
                this.markContainingBlockForUpdate(null);
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean hammerUseSide(final EnumFacing side, final EntityPlayer player, final float hitX, final float hitY, final float hitZ) {
        if (this.field_145850_b.field_72995_K) {
            return true;
        }
        EnumFacing fd = side;
        final List<AxisAlignedBB> boxes = this.getAdvancedSelectionBounds();
        for (final AxisAlignedBB box : boxes) {
            if (box instanceof AdvancedAABB && box.func_186662_g(0.002).func_72318_a(new Vec3d((double)(this.func_174877_v().func_177958_n() + hitX), (double)(this.func_174877_v().func_177956_o() + hitY), (double)(this.func_174877_v().func_177952_p() + hitZ))) && ((AdvancedAABB)box).fd != null) {
                fd = ((AdvancedAABB)box).fd;
            }
        }
        if (fd != null) {
            this.toggleSide(fd.ordinal());
            this.markContainingBlockForUpdate(null);
            TileEntityFluidPipe.indirectConnections.clear();
            return true;
        }
        return false;
    }
    
    @Override
    public void onTilePlaced(final World world, final BlockPos pos, final IBlockState state, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase placer, final ItemStack stack) {
        for (final EnumFacing dir : EnumFacing.values()) {
            final TileEntity te;
            if ((te = world.func_175625_s(pos.func_177972_a(dir))) instanceof TileEntityFluidPipe && ((TileEntityFluidPipe)te).color != this.color) {
                this.toggleSide(dir.ordinal());
            }
        }
    }
    
    @Override
    public boolean canOutputPressurized(final boolean consumePower) {
        return false;
    }
    
    @Override
    public boolean hasOutputConnection(final EnumFacing side) {
        return side != null && this.sideConfig[side.ordinal()] == 0;
    }
    
    @Override
    public int getRenderColour(final IBlockState object, final String group) {
        if (this.color != null) {
            return this.color.func_193350_e() | 0xFF000000;
        }
        return -1;
    }
    
    static {
        TileEntityFluidPipe.indirectConnections = new ConcurrentHashMap<BlockPos, Set<DirectionalFluidOutput>>();
        TileEntityFluidPipe.validPipeCovers = new ArrayList<Function<ItemStack, Boolean>>();
        TileEntityFluidPipe.climbablePipeCovers = new ArrayList<Function<ItemStack, Boolean>>();
        TileEntityFluidPipe.cachedOBJStates = new HashMap<String, OBJModel.OBJState>();
        TileEntityFluidPipe.CONNECTIONS = new String[] { "con_yMin", "con_yMax", "con_zMin", "con_zMax", "con_xMin", "con_xMax" };
    }
    
    static class PipeFluidHandler implements IFluidHandler
    {
        TileEntityFluidPipe pipe;
        EnumFacing facing;
        
        public PipeFluidHandler(final TileEntityFluidPipe pipe, final EnumFacing facing) {
            this.pipe = pipe;
            this.facing = facing;
        }
        
        public IFluidTankProperties[] getTankProperties() {
            return new IFluidTankProperties[] { (IFluidTankProperties)new FluidTankProperties((FluidStack)null, Config.IEConfig.Machines.pipe_transferrate_pressurized, true, false) };
        }
        
        public int fill(final FluidStack resource, final boolean doFill) {
            if (resource == null) {
                return 0;
            }
            int canAccept = resource.amount;
            if (canAccept <= 0) {
                return 0;
            }
            final ArrayList<DirectionalFluidOutput> outputList = new ArrayList<DirectionalFluidOutput>(TileEntityFluidPipe.getConnectedFluidHandlers(this.pipe.func_174877_v(), this.pipe.field_145850_b));
            if (outputList.size() < 1) {
                return 0;
            }
            final BlockPos ccFrom = new BlockPos((Vec3i)this.pipe.func_174877_v().func_177972_a(this.facing));
            int sum = 0;
            final HashMap<DirectionalFluidOutput, Integer> sorting = new HashMap<DirectionalFluidOutput, Integer>();
            for (final DirectionalFluidOutput output : outputList) {
                final BlockPos cc = Utils.toCC(output.containingTile);
                if (!cc.equals((Object)ccFrom) && this.pipe.field_145850_b.func_175667_e(cc) && !this.pipe.equals(output.containingTile)) {
                    final int limit = this.getTranferrableAmount(resource, output);
                    final int tileSpecificAcceptedFluid = Math.min(limit, canAccept);
                    final int temp = output.output.fill(Utils.copyFluidStackWithAmount(resource, tileSpecificAcceptedFluid, true), false);
                    if (temp <= 0) {
                        continue;
                    }
                    sorting.put(output, temp);
                    sum += temp;
                }
            }
            if (sum > 0) {
                int f = 0;
                for (final DirectionalFluidOutput output2 : sorting.keySet()) {
                    int amount = sorting.get(output2);
                    if (sum > resource.amount) {
                        final int limit2 = this.getTranferrableAmount(resource, output2);
                        final int tileSpecificAcceptedFluid2 = Math.min(limit2, canAccept);
                        final float prio = amount / (float)sum;
                        amount = (int)Math.ceil(MathHelper.func_76131_a((float)amount, 1.0f, Math.min(resource.amount * prio, (float)tileSpecificAcceptedFluid2)));
                        amount = Math.min(amount, canAccept);
                    }
                    final int r = output2.output.fill(Utils.copyFluidStackWithAmount(resource, amount, true), doFill);
                    if (r > Config.IEConfig.Machines.pipe_transferrate) {
                        this.pipe.canOutputPressurized(output2.containingTile, true);
                    }
                    f += r;
                    canAccept -= r;
                    if (canAccept <= 0) {
                        break;
                    }
                }
                return f;
            }
            return 0;
        }
        
        private int getTranferrableAmount(final FluidStack resource, final DirectionalFluidOutput output) {
            return ((resource.tag != null && resource.tag.func_74764_b("pressurized")) || this.pipe.canOutputPressurized(output.containingTile, false)) ? Config.IEConfig.Machines.pipe_transferrate_pressurized : Config.IEConfig.Machines.pipe_transferrate;
        }
        
        @Nullable
        public FluidStack drain(final FluidStack resource, final boolean doDrain) {
            return null;
        }
        
        @Nullable
        public FluidStack drain(final int maxDrain, final boolean doDrain) {
            return null;
        }
    }
    
    public static class DirectionalFluidOutput
    {
        IFluidHandler output;
        EnumFacing direction;
        TileEntity containingTile;
        
        public DirectionalFluidOutput(final IFluidHandler output, final TileEntity containingTile, final EnumFacing direction) {
            this.output = output;
            this.direction = direction;
            this.containingTile = containingTile;
        }
    }
}
