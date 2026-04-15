// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.network;

import codechicken.lib.inventory.InventoryUtils;
import codechicken.lib.util.ArrayUtils;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import codechicken.nei.util.LogHelper;
import codechicken.nei.ClientHandler;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import codechicken.nei.LayoutManager;
import codechicken.nei.util.NEIClientUtils;
import codechicken.nei.NEIClientConfig;
import codechicken.nei.util.NEIServerUtils;
import codechicken.nei.gui.GuiPotionCreator;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.inventory.Container;
import codechicken.nei.gui.GuiExtendedCreativeInv;
import net.minecraft.entity.player.EntityPlayer;
import codechicken.nei.container.ContainerCreativeInv;
import codechicken.nei.PlayerSave;
import codechicken.nei.container.ExtendedCreativeInv;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.client.gui.GuiScreen;
import codechicken.lib.util.ClientUtils;
import codechicken.nei.gui.GuiEnchantmentModifier;
import codechicken.nei.handler.MagnetModeHandler;
import net.minecraft.world.World;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.client.Minecraft;
import codechicken.lib.packet.PacketCustom;
import codechicken.lib.packet.ICustomPacketHandler;

public class NEIClientPacketHandler implements ICustomPacketHandler.IClientPacketHandler
{
    public static final String channel = "NEI";
    
    public void handlePacket(final PacketCustom packet, final Minecraft mc, final INetHandlerPlayClient netHandler) {
        switch (packet.getType()) {
            case 1: {
                this.handleServerSideCheck(packet.readUByte(), packet.readString(), (World)mc.field_71441_e);
                break;
            }
            case 10: {
                this.handleLoginState(packet);
                break;
            }
            case 11: {
                this.handleActionDisableStateChange(packet);
                break;
            }
            case 12: {
                this.handleActionEnabled(packet);
                break;
            }
            case 13: {
                MagnetModeHandler.INSTANCE.trackMagnetItem(packet.readInt(), (World)mc.field_71441_e);
                break;
            }
            case 14: {
                this.handleGameMode(mc, packet.readUByte());
                break;
            }
            case 21: {
                ClientUtils.openSMPGui((int)packet.readUByte(), (GuiScreen)new GuiEnchantmentModifier(mc.field_71439_g.field_71071_by, (World)mc.field_71441_e));
                break;
            }
            case 23: {
                if (packet.readBoolean()) {
                    ClientUtils.openSMPGui((int)packet.readUByte(), (GuiScreen)new GuiExtendedCreativeInv(new ContainerCreativeInv((EntityPlayer)mc.field_71439_g, new ExtendedCreativeInv(null, Side.CLIENT))));
                    break;
                }
                mc.func_147108_a((GuiScreen)new GuiInventory((EntityPlayer)mc.field_71439_g));
                break;
            }
            case 24: {
                ClientUtils.openSMPGui((int)packet.readUByte(), (GuiScreen)new GuiPotionCreator(mc.field_71439_g.field_71071_by));
                break;
            }
        }
    }
    
    private void handleGameMode(final Minecraft mc, final int mode) {
        mc.field_71442_b.func_78746_a(NEIServerUtils.getGameType(mode));
    }
    
    private void handleActionEnabled(final PacketCustom packet) {
        final String name = packet.readString();
        if (packet.readBoolean()) {
            NEIClientConfig.enabledActions.add(name);
        }
        else {
            NEIClientConfig.enabledActions.remove(name);
        }
    }
    
    private void handleActionDisableStateChange(final PacketCustom packet) {
        final String name = packet.readString();
        if (packet.readBoolean()) {
            NEIClientConfig.disabledActions.add(name);
        }
        else {
            NEIClientConfig.disabledActions.remove(name);
        }
    }
    
    private void handleLoginState(final PacketCustom packet) {
        NEIClientConfig.permissibleActions.clear();
        for (int num = packet.readUByte(), i = 0; i < num; ++i) {
            NEIClientConfig.permissibleActions.add(packet.readString());
        }
        NEIClientConfig.disabledActions.clear();
        for (int num = packet.readUByte(), i = 0; i < num; ++i) {
            NEIClientConfig.disabledActions.add(packet.readString());
        }
        NEIClientConfig.enabledActions.clear();
        for (int num = packet.readUByte(), i = 0; i < num; ++i) {
            NEIClientConfig.enabledActions.add(packet.readString());
        }
        NEIClientConfig.bannedItems.clear();
        for (int num = packet.readInt(), i = 0; i < num; ++i) {
            NEIClientConfig.bannedItems.add(packet.readItemStack());
        }
        if (NEIClientUtils.getGuiContainer() != null) {
            LayoutManager.instance().refresh(NEIClientUtils.getGuiContainer());
        }
    }
    
    private void handleServerSideCheck(final int serverProtocol, final String worldName, final World world) {
        if (serverProtocol > 0) {
            NEIClientUtils.printChatMessage((ITextComponent)new TextComponentTranslation("nei.chat.mismatch.client", new Object[0]));
        }
        else if (serverProtocol < 0) {
            NEIClientUtils.printChatMessage((ITextComponent)new TextComponentTranslation("nei.chat.mismatch.server", new Object[0]));
        }
        else {
            try {
                ClientHandler.INSTANCE.loadWorld(world);
                NEIClientConfig.loadWorld(getSaveName(worldName));
                NEIClientConfig.setHasSMPCounterPart(true);
                sendRequestLoginInfo();
            }
            catch (final Exception e) {
                LogHelper.errorError("Error handling SMP Check", e);
            }
        }
    }
    
    private static String getSaveName(final String worldName) {
        if (Minecraft.func_71410_x().func_71356_B()) {
            return "local/" + ClientUtils.getWorldSaveName();
        }
        return "remote/" + ClientUtils.getServerIP().replace(':', '~') + "/" + worldName;
    }
    
    public static void sendGiveItem(final ItemStack stack, final boolean infinite, final boolean doSpawn) {
        final PacketCustom packet = new PacketCustom((Object)"NEI", 1);
        packet.writeItemStack(stack);
        packet.writeBoolean(infinite);
        packet.writeBoolean(doSpawn);
        packet.sendToServer();
    }
    
    public static void sendDeleteAllItems() {
        final PacketCustom packet = new PacketCustom((Object)"NEI", 4);
        packet.sendToServer();
    }
    
    @Deprecated
    public static void sendStateLoad(final ItemStack[] state) {
        sendDeleteAllItems();
        for (int slot = 0; slot < state.length; ++slot) {
            final ItemStack item = state[slot];
            if (!item.func_190926_b()) {
                sendSetSlot(slot, item, false);
            }
        }
        final PacketCustom packet = new PacketCustom((Object)"NEI", 11);
        packet.sendToServer();
    }
    
    public static void sendSetSlot(final int slot, final ItemStack stack, final boolean container) {
        final PacketCustom packet = new PacketCustom((Object)"NEI", 5);
        packet.writeBoolean(container);
        packet.writeShort(slot);
        packet.writeItemStack(stack);
        packet.sendToServer();
    }
    
    private static void sendRequestLoginInfo() {
        final PacketCustom packet = new PacketCustom((Object)"NEI", 10);
        packet.sendToServer();
    }
    
    public static void sendToggleMagnetMode() {
        final PacketCustom packet = new PacketCustom((Object)"NEI", 6);
        packet.sendToServer();
    }
    
    public static void sendSetTime(final int hour) {
        final PacketCustom packet = new PacketCustom((Object)"NEI", 7);
        packet.writeByte(hour);
        packet.sendToServer();
    }
    
    public static void sendHeal() {
        final PacketCustom packet = new PacketCustom((Object)"NEI", 8);
        packet.sendToServer();
    }
    
    public static void sendToggleRain() {
        final PacketCustom packet = new PacketCustom((Object)"NEI", 9);
        packet.sendToServer();
    }
    
    public static void sendOpenEnchantmentWindow() {
        final PacketCustom packet = new PacketCustom((Object)"NEI", 21);
        packet.sendToServer();
    }
    
    public static void sendModifyEnchantment(final int enchID, final int level, final boolean add) {
        final PacketCustom packet = new PacketCustom((Object)"NEI", 22);
        packet.writeByte(enchID);
        packet.writeByte(level);
        packet.writeBoolean(add);
        packet.sendToServer();
    }
    
    public static void sendActionDisableStateChange(final String name, final boolean enable) {
        final PacketCustom packet = new PacketCustom((Object)"NEI", 12);
        packet.writeString(name);
        packet.writeBoolean(enable);
        packet.sendToServer();
    }
    
    public static void sendGameMode(final int mode) {
        new PacketCustom((Object)"NEI", 13).writeByte(mode).sendToServer();
    }
    
    public static void sendCreativeInv(final boolean open) {
        final PacketCustom packet = new PacketCustom((Object)"NEI", 23);
        packet.writeBoolean(open);
        packet.sendToServer();
    }
    
    public static void sendCreativeScroll(final int steps) {
        final PacketCustom packet = new PacketCustom((Object)"NEI", 14);
        packet.writeInt(steps);
        packet.sendToServer();
    }
    
    public static void sendMobSpawnerID(final int x, final int y, final int z, final String mobtype) {
        final PacketCustom packet = new PacketCustom((Object)"NEI", 15);
        packet.writePos(new BlockPos(x, y, z));
        packet.writeString(mobtype);
        packet.sendToServer();
    }
    
    public static PacketCustom createContainerPacket() {
        return new PacketCustom((Object)"NEI", 20);
    }
    
    public static void sendOpenPotionWindow() {
        final ItemStack[] potionStore = new ItemStack[9];
        ArrayUtils.fillArray((Object[])potionStore, (Object)ItemStack.field_190927_a);
        InventoryUtils.readItemStacksFromTag(potionStore, NEIClientConfig.global.nbt.func_74775_l("potionStore").func_150295_c("items", 10));
        final PacketCustom packet = new PacketCustom((Object)"NEI", 24);
        for (final ItemStack stack : potionStore) {
            packet.writeItemStack(stack);
        }
        packet.sendToServer();
    }
    
    public static void sendDummySlotSet(final int slotNumber, final ItemStack stack) {
        final PacketCustom packet = new PacketCustom((Object)"NEI", 25);
        packet.writeShort(slotNumber);
        packet.writeItemStack(stack);
        packet.sendToServer();
    }
}
