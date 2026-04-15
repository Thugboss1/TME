// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import com.rwtema.extrautils2.utils.Lang;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.tileentity.TileEntity;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import com.rwtema.extrautils2.utils.CapGetter;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.CPacketPlayerTryUseItemOnBlock;
import net.minecraft.client.Minecraft;
import com.rwtema.extrautils2.backend.ClientRunnable;
import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.backend.model.Textures;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Iterator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.rwtema.extrautils2.entity.chunkdata.ChunkDataModuleManager;
import com.rwtema.extrautils2.entity.chunkdata.EntityChunkData;
import com.google.common.collect.Multimap;
import net.minecraft.util.math.Vec3d;
import com.rwtema.extrautils2.interblock.FlatTransferNodeHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.MinecraftForge;
import com.rwtema.extrautils2.backend.ILeftClickHandler;
import com.rwtema.extrautils2.backend.XUItemFlatMetadata;

public class ItemFlatTransferNode extends XUItemFlatMetadata implements ILeftClickHandler
{
    public static final String ITEM_TEXTURE = "transfernodes/flat_transfernode_items";
    public static final String FLUID_TEXTURE = "transfernodes/flat_transfernode_fluids";
    public static final String SELECTION_TEXTURE = "transfernodes/flat_transfernode_selection";
    public static final String BACK_TEXTURE = "transfernodes/flat_transfernode_back";
    
    public ItemFlatTransferNode() {
        super(new String[] { "transfernodes/flat_transfernode_items", "transfernodes/flat_transfernode_fluids" });
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @Nullable
    public static FlatTransferNodeHandler.FlatTransferNode getCurrentFlatTransferNode(final EntityPlayer player) {
        final int length = 5;
        final Vec3d startPos = new Vec3d(player.field_70165_t, player.field_70163_u + player.func_70047_e(), player.field_70161_v);
        final Vec3d endPos = startPos.func_72441_c(player.func_70040_Z().field_72450_a * length, player.func_70040_Z().field_72448_b * length, player.func_70040_Z().field_72449_c * length);
        final int cx0 = (int)Math.floor(Math.min(startPos.field_72450_a, endPos.field_72450_a)) >> 4;
        final int cz0 = (int)Math.floor(Math.min(startPos.field_72449_c, endPos.field_72449_c)) >> 4;
        final int cx2 = (int)Math.ceil(Math.max(startPos.field_72450_a, endPos.field_72450_a)) >> 4;
        final int cz2 = (int)Math.ceil(Math.max(startPos.field_72449_c, endPos.field_72449_c)) >> 4;
        double bestDist = -1.0;
        FlatTransferNodeHandler.FlatTransferNode bestDistNode = null;
        final World world = player.func_130014_f_();
        for (int cx3 = cx0; cx3 <= cx2; ++cx3) {
            for (int cz3 = cz0; cz3 <= cz2; ++cz3) {
                final Multimap<BlockPos, FlatTransferNodeHandler.FlatTransferNode> chunkData = (Multimap<BlockPos, FlatTransferNodeHandler.FlatTransferNode>)EntityChunkData.getChunkData(world.func_72964_e(cx3, cz3), (ChunkDataModuleManager<Multimap>)FlatTransferNodeHandler.INSTANCE, false);
                for (final FlatTransferNodeHandler.FlatTransferNode node : chunkData.values()) {
                    final AxisAlignedBB bounds = node.getBounds();
                    final RayTraceResult ray = bounds.func_72327_a(startPos, endPos);
                    if (ray != null) {
                        final double d = startPos.func_72436_e(ray.field_72307_f);
                        if (d >= bestDist && bestDist != -1.0) {
                            continue;
                        }
                        bestDist = d;
                        bestDistNode = node;
                    }
                }
            }
        }
        return bestDistNode;
    }
    
    @Override
    public boolean renderLayerIn3D(final ItemStack stack, final int renderPass) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerTextures() {
        super.registerTextures();
        Textures.register("transfernodes/flat_transfernode_selection");
        Textures.register("transfernodes/flat_transfernode_back");
    }
    
    @Override
    public EnumActionResult onItemUseFirstBase(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        if (world.field_72995_K) {
            ExtraUtils2.proxy.run(new ClientRunnable() {
                @SideOnly(Side.CLIENT)
                @Override
                public void run() {
                    final NetHandlerPlayClient connection = Minecraft.func_71410_x().func_147114_u();
                    if (connection != null) {
                        connection.func_147297_a((Packet)new CPacketPlayerTryUseItemOnBlock(pos, side, hand, hitX, hitY, hitZ));
                    }
                }
            });
            return EnumActionResult.SUCCESS;
        }
        if (!player.func_70093_af()) {
            final FlatTransferNodeHandler.FlatTransferNode node = getCurrentFlatTransferNode(player);
            if (node != null) {
                player.openGui((Object)ExtraUtils2.instance, FlatTransferNodeHandler.guiIdSides[node.side.ordinal()], world, node.pos.func_177958_n(), node.pos.func_177956_o(), node.pos.func_177952_p());
                return EnumActionResult.SUCCESS;
            }
        }
        final TileEntity te = world.func_175625_s(pos);
        if (te != null) {
            final FlatTransferNodeHandler.FlatTransferNode.Type type = FlatTransferNodeHandler.FlatTransferNode.Type.values()[stack.func_77960_j() % 2];
            if ((type == FlatTransferNodeHandler.FlatTransferNode.Type.ITEM && CapGetter.ItemHandler.hasInterface((ICapabilityProvider)te, side)) || (type == FlatTransferNodeHandler.FlatTransferNode.Type.FLUIDS && CapGetter.FluidHandler.hasInterface((ICapabilityProvider)te, side))) {
                final FlatTransferNodeHandler.FlatTransferNode newNode = new FlatTransferNodeHandler.FlatTransferNode(pos.func_185334_h(), side, type, !ExtraUtils2.proxy.isAltSneaking(player));
                final Chunk chunk = world.func_175726_f(pos);
                boolean flag = false;
                for (final FlatTransferNodeHandler.FlatTransferNode node2 : EntityChunkData.getChunkData(chunk, (ChunkDataModuleManager<Multimap>)FlatTransferNodeHandler.INSTANCE, false).get((Object)pos)) {
                    if (node2.side == side) {
                        flag = true;
                        break;
                    }
                }
                if (!flag) {
                    EntityChunkData.getChunkData(chunk, (ChunkDataModuleManager<Multimap>)FlatTransferNodeHandler.INSTANCE, true).put((Object)newNode.pos, (Object)newNode);
                    EntityChunkData.markChunkDirty(chunk);
                    if (!player.field_71075_bZ.field_75098_d) {
                        StackHelper.decrease(stack);
                    }
                }
            }
        }
        return EnumActionResult.SUCCESS;
    }
    
    @SubscribeEvent
    public void run(final PlayerInteractEvent.RightClickBlock event) {
    }
    
    @Override
    public boolean leftClick(final World world, final EntityPlayer player, final ItemStack stack) {
        final FlatTransferNodeHandler.FlatTransferNode node = getCurrentFlatTransferNode(player);
        if (node == null) {
            return false;
        }
        if (!world.field_72995_K) {
            node.isDead = true;
            final Chunk chunk = world.func_175726_f(node.pos);
            final Multimap<BlockPos, FlatTransferNodeHandler.FlatTransferNode> chunkData = (Multimap<BlockPos, FlatTransferNodeHandler.FlatTransferNode>)EntityChunkData.getChunkData(chunk, (ChunkDataModuleManager<Multimap>)FlatTransferNodeHandler.INSTANCE, false);
            if (chunkData != null && chunkData.remove((Object)node.pos, (Object)node)) {
                node.dropItemStack(world);
                EntityChunkData.markChunkDirty(chunk);
            }
        }
        return true;
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        switch (stack.func_77960_j()) {
            case 0: {
                return super.func_77667_c(stack) + ".item";
            }
            case 1: {
                return super.func_77667_c(stack) + ".fluid";
            }
            default: {
                return super.func_77667_c(stack);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
        super.addInformation(stack, playerIn, tooltip, advanced);
        tooltip.add(Lang.translate("Thinner than the thinnest of pancakes."));
        tooltip.add(Lang.translate("Small enough to fit between blocks."));
        tooltip.add("");
        tooltip.add(Lang.translateArgs("Hold %s when placing to reverse push/pull.", Minecraft.func_71410_x().field_71474_y.field_151444_V.getDisplayName()));
    }
}
