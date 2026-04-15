// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.network;

import net.minecraft.entity.item.EntityItem;
import codechicken.nei.util.LogHelper;
import java.util.Iterator;
import codechicken.nei.PlayerSave;
import java.util.Set;
import codechicken.nei.util.ItemStackMap;
import codechicken.nei.widget.action.NEIActions;
import java.util.LinkedList;
import net.minecraft.inventory.IInventory;
import codechicken.nei.container.ContainerPotionCreator;
import net.minecraft.inventory.InventoryBasic;
import codechicken.nei.container.ContainerEnchantmentModifier;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Container;
import codechicken.lib.util.ServerUtils;
import codechicken.nei.container.ContainerCreativeInv;
import codechicken.nei.container.ExtendedCreativeInv;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import codechicken.lib.inventory.container.ContainerExtended;
import net.minecraft.inventory.Slot;
import codechicken.lib.inventory.container.SlotDummy;
import net.minecraft.entity.player.EntityPlayer;
import codechicken.nei.util.NEIServerUtils;
import codechicken.nei.NEIServerConfig;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.entity.player.EntityPlayerMP;
import codechicken.lib.packet.PacketCustom;
import codechicken.lib.packet.ICustomPacketHandler;

public class NEIServerPacketHandler implements ICustomPacketHandler.IServerPacketHandler
{
    public static final String channel = "NEI";
    
    public void handlePacket(final PacketCustom packet, final EntityPlayerMP sender, final INetHandlerPlayServer netHandler) {
        if (!NEIServerConfig.authenticatePacket(sender, packet)) {
            return;
        }
        switch (packet.getType()) {
            case 1: {
                this.handleGiveItem(sender, packet);
                break;
            }
            case 4: {
                NEIServerUtils.deleteAllItems(sender);
                break;
            }
            case 5: {
                this.setInventorySlot(sender, packet);
                break;
            }
            case 6: {
                NEIServerUtils.toggleMagnetMode(sender);
                break;
            }
            case 7: {
                NEIServerUtils.setHourForward(sender.field_70170_p, packet.readUByte(), true);
                break;
            }
            case 8: {
                NEIServerUtils.healPlayer((EntityPlayer)sender);
                break;
            }
            case 9: {
                NEIServerUtils.toggleRaining(sender.field_70170_p, true);
                break;
            }
            case 10: {
                this.sendLoginState(sender);
                break;
            }
            case 11: {
                sender.func_71110_a(sender.field_71070_bA, sender.field_71070_bA.func_75138_a());
                break;
            }
            case 12: {
                this.handleActionDisableStateChange(sender, packet);
                break;
            }
            case 13: {
                NEIServerUtils.setGamemode(sender, packet.readUByte());
                break;
            }
            case 14: {
                NEIServerUtils.cycleCreativeInv(sender, packet.readInt());
                break;
            }
            case 15: {
                this.handleMobSpawnerID(sender.field_70170_p, packet.readPos(), packet.readString());
                break;
            }
            case 20: {
                this.handleContainerPacket(sender, packet);
                break;
            }
            case 21: {
                this.openEnchantmentGui(sender);
                break;
            }
            case 22: {
                this.modifyEnchantment(sender, packet.readUByte(), packet.readUByte(), packet.readBoolean());
                break;
            }
            case 23: {
                processCreativeInv(sender, packet.readBoolean());
                break;
            }
            case 24: {
                this.openPotionGui(sender, packet);
                break;
            }
            case 25: {
                this.handleDummySlotSet(sender, packet);
                break;
            }
        }
    }
    
    private void handleDummySlotSet(final EntityPlayerMP sender, final PacketCustom packet) {
        final Slot slot = sender.field_71070_bA.func_75139_a((int)packet.readShort());
        if (slot instanceof SlotDummy) {
            slot.func_75215_d(packet.readItemStack());
        }
    }
    
    private void handleContainerPacket(final EntityPlayerMP sender, final PacketCustom packet) {
        if (sender.field_71070_bA instanceof ContainerExtended) {
            ((ContainerExtended)sender.field_71070_bA).handleInputPacket(packet);
        }
    }
    
    private void handleMobSpawnerID(final World world, final BlockPos coord, final String mobtype) {
        final TileEntity tile = world.func_175625_s(coord);
        if (tile instanceof TileEntityMobSpawner) {
            ((TileEntityMobSpawner)tile).func_145881_a().func_190894_a(new ResourceLocation(mobtype));
            tile.func_70296_d();
            final IBlockState state = world.func_180495_p(coord);
            world.func_184138_a(coord, state, state, 4);
        }
    }
    
    private void handleActionDisableStateChange(final EntityPlayerMP sender, final PacketCustom packet) {
        final String name = packet.readString();
        if (NEIServerConfig.canPlayerPerformAction(sender.func_70005_c_(), name)) {
            NEIServerConfig.setDisableActionState(sender.field_71093_bK, name, packet.readBoolean());
        }
    }
    
    public static void processCreativeInv(final EntityPlayerMP sender, final boolean open) {
        if (open) {
            ServerUtils.openSMPContainer(sender, (Container)new ContainerCreativeInv((EntityPlayer)sender, new ExtendedCreativeInv(NEIServerConfig.getSaveForPlayer(sender.func_70005_c_()), Side.SERVER)), (player, windowId) -> {
                final PacketCustom packet2 = new PacketCustom((Object)"NEI", 23);
                packet2.writeBoolean(true);
                packet2.writeByte((int)windowId);
                packet2.sendToPlayer((EntityPlayer)player);
            });
        }
        else {
            sender.func_71128_l();
            final PacketCustom packet = new PacketCustom((Object)"NEI", 23);
            packet.writeBoolean(false);
            packet.sendToPlayer((EntityPlayer)sender);
        }
    }
    
    private void handleGiveItem(final EntityPlayerMP player, final PacketCustom packet) {
        NEIServerUtils.givePlayerItem(player, packet.readItemStack(), packet.readBoolean(), packet.readBoolean());
    }
    
    private void setInventorySlot(final EntityPlayerMP player, final PacketCustom packet) {
        final boolean container = packet.readBoolean();
        final int slot = packet.readShort();
        final ItemStack item = packet.readItemStack();
        final ItemStack old = NEIServerUtils.getSlotContents((EntityPlayer)player, slot, container);
        final boolean deleting = item.func_190926_b() || (!old.func_190926_b() && NEIServerUtils.areStacksSameType(item, old) && item.func_190916_E() < old.func_190916_E());
        if (NEIServerConfig.canPlayerPerformAction(player.func_70005_c_(), deleting ? "delete" : "item")) {
            NEIServerUtils.setSlotContents((EntityPlayer)player, slot, item, container);
        }
    }
    
    @Deprecated
    private void modifyEnchantment(final EntityPlayerMP player, final int e, final int lvl, final boolean add) {
        final ContainerEnchantmentModifier containerem = (ContainerEnchantmentModifier)player.field_71070_bA;
        if (add) {
            containerem.addEnchantment(e, lvl);
        }
        else {
            containerem.removeEnchantment(e);
        }
    }
    
    private void openEnchantmentGui(final EntityPlayerMP player) {
        ServerUtils.openSMPContainer(player, (Container)new ContainerEnchantmentModifier(player.field_71071_by, player.field_70170_p), (player1, windowId) -> {
            final PacketCustom packet = new PacketCustom((Object)"NEI", 21);
            packet.writeByte((int)windowId);
            packet.sendToPlayer((EntityPlayer)player1);
        });
    }
    
    private void openPotionGui(final EntityPlayerMP player, final PacketCustom packet) {
        final InventoryBasic b = new InventoryBasic("potionStore", true, 9);
        for (int i = 0; i < b.func_70302_i_(); ++i) {
            b.func_70299_a(i, packet.readItemStack());
        }
        ServerUtils.openSMPContainer(player, (Container)new ContainerPotionCreator(player.field_71071_by, (IInventory)b), (player1, windowId) -> {
            final PacketCustom packet2 = new PacketCustom((Object)"NEI", 24);
            packet2.writeByte((int)windowId);
            packet2.sendToPlayer((EntityPlayer)player1);
        });
    }
    
    public static void sendActionDisabledState(final int dim, final String name, final boolean disable) {
        new PacketCustom((Object)"NEI", 11).writeString(name).writeBoolean(disable).sendToDimension(dim);
    }
    
    public static void sendActionStateChange(final EntityPlayerMP player, final String name, final boolean enable) {
        new PacketCustom((Object)"NEI", 12).writeString(name).writeBoolean(enable).sendToPlayer((EntityPlayer)player);
    }
    
    private void sendLoginState(final EntityPlayerMP player) {
        final LinkedList<String> actions = new LinkedList<String>();
        final LinkedList<String> disabled = new LinkedList<String>();
        final LinkedList<String> enabled = new LinkedList<String>();
        final LinkedList<ItemStack> bannedItems = new LinkedList<ItemStack>();
        final PlayerSave playerSave = NEIServerConfig.getSaveForPlayer(player.func_70005_c_());
        for (final String name : NEIActions.nameActionMap.keySet()) {
            if (NEIServerConfig.canPlayerPerformAction(player.func_70005_c_(), name)) {
                actions.add(name);
            }
            if (NEIServerConfig.isActionDisabled(player.field_71093_bK, name)) {
                disabled.add(name);
            }
            if (playerSave.isActionEnabled(name)) {
                enabled.add(name);
            }
        }
        for (final ItemStackMap.Entry<Set<String>> entry : NEIServerConfig.bannedItems.entries()) {
            if (!NEIServerConfig.isPlayerInList(player.func_70005_c_(), entry.value, true)) {
                bannedItems.add(entry.key);
            }
        }
        final PacketCustom packet = new PacketCustom((Object)"NEI", 10);
        packet.writeByte(actions.size());
        for (final String s : actions) {
            packet.writeString(s);
        }
        packet.writeByte(disabled.size());
        for (final String s : disabled) {
            packet.writeString(s);
        }
        packet.writeByte(enabled.size());
        for (final String s : enabled) {
            packet.writeString(s);
        }
        packet.writeInt(bannedItems.size());
        for (final ItemStack stack : bannedItems) {
            packet.writeItemStack(stack);
        }
        packet.sendToPlayer((EntityPlayer)player);
    }
    
    public static void sendServerSideCheck(final EntityPlayerMP player) {
        LogHelper.debug((Object)("Sending ServerSide check to: " + player.func_70005_c_()));
        final PacketCustom packet = new PacketCustom((Object)"NEI", 1);
        packet.writeByte(0);
        packet.writeString(player.field_70170_p.func_72912_H().func_76065_j());
        packet.sendToPlayer((EntityPlayer)player);
    }
    
    public static void sendTrackedMagnetItem(final EntityPlayerMP player, final EntityItem item) {
        final PacketCustom packet = new PacketCustom((Object)"NEI", 13);
        packet.writeInt(item.func_145782_y());
        packet.sendToPlayer((EntityPlayer)player);
    }
}
