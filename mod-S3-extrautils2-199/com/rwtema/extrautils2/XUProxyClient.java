// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2;

import com.rwtema.extrautils2.backend.SidedCallable;
import com.rwtema.extrautils2.tile.tesr.XUTESRHookSimple;
import com.rwtema.extrautils2.tile.tesr.ITESRHookSimple;
import com.rwtema.extrautils2.tile.tesr.XUTESRHook;
import com.rwtema.extrautils2.tile.tesr.ITESRHook;
import com.rwtema.extrautils2.tile.XUTile;
import net.minecraft.command.ICommand;
import com.rwtema.extrautils2.commands.CommandDumpTextureSheet;
import net.minecraftforge.client.ClientCommandHandler;
import com.rwtema.extrautils2.backend.ISidedFunction;
import com.rwtema.extrautils2.crafting.Radar;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.rwtema.extrautils2.render.TileScreenRenderer;
import com.rwtema.extrautils2.tile.TileScreen;
import com.rwtema.extrautils2.render.LayersHandler;
import com.rwtema.extrautils2.power.ClientPower;
import com.rwtema.extrautils2.hud.HUDHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.CPacketPlayerTryUseItem;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.keyhandler.KeyHandler;
import com.rwtema.extrautils2.network.PacketHandlerClient;
import com.rwtema.extrautils2.utils.LogHelper;
import com.rwtema.extrautils2.network.PacketHandler;
import net.minecraft.world.World;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.INetHandler;
import com.rwtema.extrautils2.backend.model.Textures;
import com.rwtema.extrautils2.backend.model.IClientClearCache;
import com.rwtema.extrautils2.backend.ClientRunnable;
import java.util.List;
import com.rwtema.extrautils2.compatibility.ItemCompat;
import net.minecraft.creativetab.CreativeTabs;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import net.minecraft.item.Item;

public class XUProxyClient extends XUProxy
{
    @Override
    public Collection<ItemStack> getSubItems(final Item item) {
        final ArrayList<ItemStack> list = new ArrayList<ItemStack>();
        ItemCompat.invokeGetSubItems(item, (item.func_77640_w() != null) ? item.func_77640_w() : CreativeTabs.field_78027_g, list);
        return list;
    }
    
    @Override
    public void run(final ClientRunnable callable) {
        callable.run();
    }
    
    @Override
    public void clearClientCache(final IClientClearCache box) {
        box.clientClear();
    }
    
    @Override
    public boolean isClientSide() {
        return true;
    }
    
    @Override
    public void registerTexture(final String... texture) {
        Textures.register(texture);
    }
    
    @Override
    public EntityPlayer getPlayerFromNetHandler(final INetHandler handler) {
        final EntityPlayer player = super.getPlayerFromNetHandler(handler);
        if (player == null) {
            return this.getClientPlayer();
        }
        return player;
    }
    
    @Override
    public EntityPlayer getClientPlayer() {
        return (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
    }
    
    @Override
    public World getClientWorld() {
        return (World)Minecraft.func_71410_x().field_71441_e;
    }
    
    @Override
    public PacketHandler getNewPacketHandler() {
        LogHelper.oneTimeInfo("CreatePacketHandler Client");
        return new PacketHandlerClient();
    }
    
    @Override
    public boolean isAltSneaking(final EntityPlayer player) {
        final Minecraft minecraft = Minecraft.func_71410_x();
        if (player == minecraft.field_71439_g) {
            return KeyHandler.getIsKeyPressed(minecraft.field_71474_y.field_151444_V);
        }
        return super.isAltSneaking(player);
    }
    
    @Override
    public void registerBlock(final XUBlock xuBlock) {
    }
    
    @Override
    public void sendUsePacket(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        Minecraft.func_71410_x().func_147114_u().func_147297_a((Packet)new CPacketPlayerTryUseItem(EnumHand.MAIN_HAND));
    }
    
    @Override
    public void registerHandlers() {
        super.registerHandlers();
        HUDHandler.init();
        ClientPower.init();
        LayersHandler.init();
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileScreen.class, (TileEntitySpecialRenderer)TileScreenRenderer.instance);
        Radar.init();
    }
    
    @Override
    public <F, T> T apply(final ISidedFunction<F, T> func, final F input) {
        return func.applyClient(input);
    }
    
    @Override
    public void registerClientCommand() {
        ClientCommandHandler.instance.func_71560_a((ICommand)new CommandDumpTextureSheet());
    }
    
    @Override
    public boolean onBlockStartBreak(final World world, final ItemStack itemstack, final BlockPos pos, final EntityPlayer player, final boolean reduceParticles) {
        if (!world.field_72995_K) {
            return super.onBlockStartBreak(world, itemstack, pos, player, reduceParticles);
        }
        final Minecraft mc = Minecraft.func_71410_x();
        if (reduceParticles) {
            final int particleSetting = mc.field_71474_y.field_74362_aa;
            mc.field_71474_y.field_74362_aa = 2;
            final boolean flag = mc.field_71442_b.func_187103_a(pos);
            mc.field_71474_y.field_74362_aa = particleSetting;
            return flag;
        }
        return mc.field_71442_b.func_187103_a(pos);
    }
    
    @Override
    public <T> T nullifyOnServer(final T object) {
        return object;
    }
    
    @Override
    public <T extends XUTile & ITESRHook> void registerTESR(final Class<T> clazz) {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)clazz, (TileEntitySpecialRenderer)new XUTESRHook<Object>());
    }
    
    @Override
    public <T extends XUTile & ITESRHookSimple> void registerTESROther(final Class<T> clazz) {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)clazz, (TileEntitySpecialRenderer)new XUTESRHookSimple<Object>());
    }
    
    @Override
    public <V> V call(final SidedCallable<V> sidedCallable) {
        return sidedCallable.callClient();
    }
}
