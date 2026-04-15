// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.multipart;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.GlStateManager;
import mcmultipart.api.event.DrawMultipartHighlightEvent;
import mekanism.common.block.states.BlockStateMachine;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.util.ResourceLocation;
import java.util.function.Function;
import net.minecraftforge.common.capabilities.Capability;
import mcmultipart.api.multipart.MultipartCapabilityHelper;
import mekanism.common.capabilities.Capabilities;
import mekanism.common.MekanismBlocks;
import net.minecraftforge.common.MinecraftForge;
import mcmultipart.api.multipart.IMultipartRegistry;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import mekanism.common.tile.TileEntityGlowPanel;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import mcmultipart.api.item.ItemBlockMultipart;
import net.minecraft.item.ItemBlock;
import mcmultipart.multipart.MultipartRegistry;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import mcmultipart.api.slot.IPartSlot;
import mcmultipart.api.slot.EnumCenterSlot;
import mcmultipart.api.world.IMultipartBlockAccess;
import mcmultipart.api.container.IMultipartContainer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import java.util.Collections;
import mekanism.common.block.BlockTransmitter;
import mekanism.common.block.states.BlockStateTransmitter;
import mekanism.common.tile.transmitter.TileEntityTransmitter;
import net.minecraft.util.math.AxisAlignedBB;
import mcmultipart.api.multipart.IMultipart;
import java.util.Iterator;
import java.util.Collection;
import mcmultipart.api.multipart.MultipartOcclusionHelper;
import mcmultipart.api.container.IPartInfo;
import mcmultipart.api.multipart.IMultipartTile;
import mcmultipart.api.ref.MCMPCapabilities;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import mcmultipart.api.addon.MCMPAddon;
import mcmultipart.api.addon.IMCMPAddon;

@MCMPAddon
public class MultipartMekanism implements IMCMPAddon
{
    public static MultipartTransmitter TRANSMITTER_MP;
    public static MultipartGlowPanel GLOWPANEL_MP;
    
    public static boolean hasConnectionWith(final TileEntity tile, final EnumFacing side) {
        if (tile != null && tile.hasCapability(MCMPCapabilities.MULTIPART_TILE, (EnumFacing)null)) {
            final IMultipartTile multipartTile = (IMultipartTile)tile.getCapability(MCMPCapabilities.MULTIPART_TILE, (EnumFacing)null);
            if (multipartTile instanceof MultipartTile && ((MultipartTile)multipartTile).getID().equals("transmitter")) {
                final IPartInfo partInfo = ((MultipartTile)multipartTile).getInfo();
                if (partInfo != null) {
                    for (final IPartInfo info : partInfo.getContainer().getParts().values()) {
                        final IMultipart multipart = info.getPart();
                        final Collection<AxisAlignedBB> origBounds = getTransmitterSideBounds(multipartTile, side);
                        if (MultipartOcclusionHelper.testBoxIntersection((Collection)origBounds, (Collection)multipart.getOcclusionBoxes(info))) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }
    
    public static Collection<AxisAlignedBB> getTransmitterSideBounds(final IMultipartTile tile, final EnumFacing side) {
        if (tile.getTileEntity() instanceof TileEntityTransmitter) {
            final TileEntityTransmitter transmitter = (TileEntityTransmitter)tile.getTileEntity();
            final boolean large = transmitter.getTransmitterType().getSize() == BlockStateTransmitter.TransmitterType.Size.LARGE;
            final AxisAlignedBB ret = large ? BlockTransmitter.largeSides[side.ordinal()] : BlockTransmitter.smallSides[side.ordinal()];
            return Collections.singletonList(ret);
        }
        return (Collection<AxisAlignedBB>)Collections.emptyList();
    }
    
    static IMultipartContainer getContainer(final IBlockAccess world, final BlockPos pos) {
        IMultipartContainer container = null;
        if (world instanceof IMultipartBlockAccess) {
            container = ((IMultipartBlockAccess)world).getPartInfo().getContainer();
        }
        else {
            final TileEntity possibleContainer = world.func_175625_s(pos);
            if (possibleContainer instanceof IMultipartContainer) {
                container = (IMultipartContainer)possibleContainer;
            }
        }
        return container;
    }
    
    public static boolean hasCenterSlot(final IBlockAccess world, final BlockPos pos) {
        boolean hasCenterSlot = false;
        final IMultipartContainer container = getContainer(world, pos);
        if (container != null) {
            hasCenterSlot = container.getPart((IPartSlot)EnumCenterSlot.CENTER).isPresent();
        }
        return hasCenterSlot;
    }
    
    public static TileEntity unwrapTileEntity(final IBlockAccess world) {
        TileEntity tile = null;
        if (world instanceof IMultipartBlockAccess) {
            tile = ((IMultipartBlockAccess)world).getPartInfo().getTile().getTileEntity();
        }
        return tile;
    }
    
    public static boolean placeMultipartBlock(final Block block, final ItemStack is, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final IBlockState state) {
        return ItemBlockMultipart.placeAt(is, player, player.func_184600_cs(), world, pos, side, hitX, hitY, hitZ, block::getStateForPlacement, is.func_77960_j(), MultipartRegistry.INSTANCE.getPart(block), (ItemBlock)is.func_77973_b()::placeBlockAt, ItemBlockMultipart::placePartAt);
    }
    
    @SubscribeEvent
    public void onAttachTile(final AttachCapabilitiesEvent<TileEntity> event) {
        final TileEntity tile = (TileEntity)event.getObject();
        if (tile instanceof TileEntityTransmitter) {
            this.register(event, "transmitter");
        }
        else if (tile instanceof TileEntityGlowPanel) {
            this.register(event, "glow_panel");
        }
    }
    
    public void registerParts(final IMultipartRegistry registry) {
        MinecraftForge.EVENT_BUS.register((Object)this);
        registry.registerPartWrapper(MekanismBlocks.Transmitter, (IMultipart)(MultipartMekanism.TRANSMITTER_MP = new MultipartTransmitter()));
        registry.registerPartWrapper(MekanismBlocks.GlowPanel, (IMultipart)(MultipartMekanism.GLOWPANEL_MP = new MultipartGlowPanel()));
        MultipartCapabilityHelper.registerCapabilityJoiner((Capability)Capabilities.TILE_NETWORK_CAPABILITY, (Function)MultipartTileNetworkJoiner::new);
    }
    
    private void register(final AttachCapabilitiesEvent<TileEntity> e, final String id) {
        e.addCapability(new ResourceLocation("mekanism", id), (ICapabilityProvider)new ICapabilityProvider() {
            private MultipartTile tile;
            
            public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
                return capability == MCMPCapabilities.MULTIPART_TILE;
            }
            
            @Nullable
            public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
                if (capability == MCMPCapabilities.MULTIPART_TILE) {
                    if (this.tile == null) {
                        this.tile = new MultipartTile((TileEntity)e.getObject(), id);
                    }
                    return (T)MCMPCapabilities.MULTIPART_TILE.cast((Object)this.tile);
                }
                return null;
            }
        });
    }
    
    public void init() {
        this.registerMicroMaterials();
    }
    
    public void registerMicroMaterials() {
        for (int i = 0; i < 16; ++i) {
            FMLInterModComms.sendMessage("ForgeMicroblock", "microMaterial", new ItemStack(MekanismBlocks.BasicBlock, 1, i));
            if (!BlockStateMachine.MachineType.get(BlockStateMachine.MachineBlock.MACHINE_BLOCK_1, i).hasModel) {
                FMLInterModComms.sendMessage("ForgeMicroblock", "microMaterial", new ItemStack(MekanismBlocks.MachineBlock, 1, i));
            }
            if (!BlockStateMachine.MachineType.get(BlockStateMachine.MachineBlock.MACHINE_BLOCK_2, i).hasModel) {
                FMLInterModComms.sendMessage("ForgeMicroblock", "microMaterial", new ItemStack(MekanismBlocks.MachineBlock2, 1, i));
            }
        }
        FMLInterModComms.sendMessage("ForgeMicroblock", "microMaterial", new ItemStack(MekanismBlocks.BasicBlock2, 1, 0));
        FMLInterModComms.sendMessage("ForgeMicroblock", "microMaterial", new ItemStack(MekanismBlocks.CardboardBox));
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void drawBlockHighlightEvent(final DrawMultipartHighlightEvent ev) {
        final IBlockState state = ev.getPartInfo().getState();
        if (state.func_177230_c() == MekanismBlocks.GlowPanel || state.func_177230_c() == MekanismBlocks.Transmitter) {
            final EntityPlayer player = ev.getPlayer();
            final AxisAlignedBB bb = state.func_177230_c().func_180640_a(state, ev.getPartInfo().getPartWorld(), ev.getPartInfo().getPartPos());
            GlStateManager.func_179147_l();
            GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
            GlStateManager.func_187441_d(2.0f);
            GlStateManager.func_179090_x();
            GlStateManager.func_179132_a(false);
            final double x = player.field_70142_S + (player.field_70165_t - player.field_70142_S) * ev.getPartialTicks();
            final double y = player.field_70137_T + (player.field_70163_u - player.field_70137_T) * ev.getPartialTicks();
            final double z = player.field_70136_U + (player.field_70161_v - player.field_70136_U) * ev.getPartialTicks();
            RenderGlobal.func_189697_a(bb.func_186662_g(0.002).func_72317_d(-x, -y, -z), 0.0f, 0.0f, 0.0f, 0.4f);
            GlStateManager.func_179132_a(true);
            GlStateManager.func_179098_w();
            GlStateManager.func_179084_k();
            ev.setCanceled(true);
        }
    }
}
