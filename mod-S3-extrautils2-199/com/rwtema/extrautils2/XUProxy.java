// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.CPacketPlayerTryUseItem;
import net.minecraft.util.EnumHand;
import net.minecraft.client.Minecraft;
import com.rwtema.extrautils2.backend.SidedCallable;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import net.minecraft.item.Item;
import com.rwtema.extrautils2.tile.tesr.ITESRHookSimple;
import com.rwtema.extrautils2.tile.tesr.ITESRHook;
import com.rwtema.extrautils2.tile.XUTile;
import net.minecraft.server.management.PlayerInteractionManager;
import com.rwtema.extrautils2.utils.helpers.WorldHelper;
import net.minecraft.entity.player.EntityPlayerMP;
import com.rwtema.extrautils2.backend.ISidedFunction;
import com.rwtema.extrautils2.eventhandlers.RevengeHandler;
import com.rwtema.extrautils2.eventhandlers.SlimeSpawnHandler;
import com.rwtema.extrautils2.backend.XUBlock;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.keyhandler.KeyAlt;
import com.rwtema.extrautils2.utils.LogHelper;
import com.rwtema.extrautils2.network.PacketHandler;
import net.minecraft.world.World;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.INetHandler;
import com.rwtema.extrautils2.backend.model.IClientClearCache;
import com.rwtema.extrautils2.backend.ClientRunnable;

public class XUProxy
{
    public static final ClientRunnable sendRightClick;
    
    public void run(final ClientRunnable callable) {
    }
    
    public void clearClientCache(final IClientClearCache box) {
    }
    
    public void registerTexture(final String... texture) {
    }
    
    public boolean isClientSide() {
        return false;
    }
    
    public EntityPlayer getPlayerFromNetHandler(final INetHandler handler) {
        if (handler instanceof NetHandlerPlayServer) {
            return (EntityPlayer)((NetHandlerPlayServer)handler).field_147369_b;
        }
        return null;
    }
    
    public EntityPlayer getClientPlayer() {
        throw new RuntimeException("getClientPlayer called on server");
    }
    
    public World getClientWorld() {
        throw new RuntimeException("getClientWorld called on server");
    }
    
    public PacketHandler getNewPacketHandler() {
        LogHelper.oneTimeInfo("CreatePacketHandler Server");
        return new PacketHandler();
    }
    
    public boolean isAltSneaking(final EntityPlayer player) {
        return KeyAlt.isAltSneaking(player);
    }
    
    public void sendUsePacket(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
    }
    
    public void registerBlock(final XUBlock xuBlock) {
    }
    
    public void registerClientCommand() {
    }
    
    public void registerHandlers() {
        SlimeSpawnHandler.init();
        RevengeHandler.init();
    }
    
    public <F, T> T apply(final ISidedFunction<F, T> func, final F input) {
        return func.applyServer(input);
    }
    
    public boolean onBlockStartBreak(final World world, final ItemStack itemstack, final BlockPos pos, final EntityPlayer player, final boolean reduceParticles) {
        if (world.field_72995_K) {
            throw new IllegalStateException("Client World on Server");
        }
        final PlayerInteractionManager theItemInWorldManager = ((EntityPlayerMP)player).field_71134_c;
        WorldHelper.markBlockForUpdate(world, pos);
        return theItemInWorldManager.func_180237_b(pos);
    }
    
    public <T> T nullifyOnServer(final T object) {
        return null;
    }
    
    public <T extends XUTile & ITESRHook> void registerTESR(final Class<T> clazz) {
    }
    
    public <T extends XUTile & ITESRHookSimple> void registerTESROther(final Class<T> clazz) {
    }
    
    public Collection<ItemStack> getSubItems(final Item item) {
        return (Collection<ItemStack>)ImmutableList.of((Object)new ItemStack(item));
    }
    
    public <V> V call(final SidedCallable<V> sidedCallable) {
        return sidedCallable.callServer();
    }
    
    static {
        sendRightClick = new ClientRunnable() {
            @SideOnly(Side.CLIENT)
            @Override
            public void run() {
                final EntityPlayerSP thePlayer = Minecraft.func_71410_x().field_71439_g;
                thePlayer.field_71174_a.func_147297_a((Packet)new CPacketPlayerTryUseItem(EnumHand.MAIN_HAND));
            }
        };
    }
}
