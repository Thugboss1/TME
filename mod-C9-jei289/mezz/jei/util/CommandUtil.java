// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.util;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.TextComponentTranslation;
import org.apache.commons.lang3.StringUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import mezz.jei.network.packets.PacketSetHotbarItemStack;
import net.minecraft.client.entity.EntityPlayerSP;
import mezz.jei.network.packets.PacketJei;
import mezz.jei.JustEnoughItems;
import mezz.jei.network.packets.PacketGiveItemStack;
import mezz.jei.config.ServerInfo;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.Minecraft;
import mezz.jei.config.Config;
import net.minecraft.item.ItemStack;

public final class CommandUtil
{
    private CommandUtil() {
    }
    
    public static void giveStack(final ItemStack itemStack, final int mouseButton) {
        final GiveMode giveMode = Config.getGiveMode();
        final Minecraft minecraft = Minecraft.func_71410_x();
        final EntityPlayerSP player = minecraft.field_71439_g;
        if (player == null) {
            Log.get().error("Can't give stack, there is no player");
            return;
        }
        if (minecraft.field_71462_r instanceof GuiContainerCreative && giveMode == GiveMode.MOUSE_PICKUP) {
            final int amount = giveMode.getStackSize(itemStack, mouseButton);
            final ItemStack sendStack = ItemHandlerHelper.copyStackWithSize(itemStack, amount);
            CommandUtilServer.mousePickupItemStack((EntityPlayer)player, sendStack);
        }
        else if (ServerInfo.isJeiOnServer()) {
            final int amount = giveMode.getStackSize(itemStack, mouseButton);
            final ItemStack sendStack = ItemHandlerHelper.copyStackWithSize(itemStack, amount);
            final PacketGiveItemStack packet = new PacketGiveItemStack(sendStack, giveMode);
            JustEnoughItems.getProxy().sendPacketToServer(packet);
        }
        else {
            final int amount = GiveMode.INVENTORY.getStackSize(itemStack, mouseButton);
            giveStackVanilla(itemStack, amount);
        }
    }
    
    public static void setHotbarStack(final ItemStack itemStack, final int hotbarSlot) {
        if (ServerInfo.isJeiOnServer()) {
            final ItemStack sendStack = ItemHandlerHelper.copyStackWithSize(itemStack, itemStack.func_77976_d());
            final PacketSetHotbarItemStack packet = new PacketSetHotbarItemStack(sendStack, hotbarSlot);
            JustEnoughItems.getProxy().sendPacketToServer(packet);
        }
    }
    
    private static void giveStackVanilla(final ItemStack itemStack, final int amount) {
        if (itemStack.func_190926_b()) {
            final String stackInfo = ErrorUtil.getItemStackInfo(itemStack);
            Log.get().error("Empty itemStack: {}", (Object)stackInfo, (Object)new IllegalArgumentException());
            return;
        }
        final Item item = itemStack.func_77973_b();
        final ResourceLocation itemResourceLocation = item.getRegistryName();
        ErrorUtil.checkNotNull(itemResourceLocation, "itemStack.getItem().getRegistryName()");
        final EntityPlayerSP sender = Minecraft.func_71410_x().field_71439_g;
        if (sender != null) {
            if (sender.func_70003_b(2, "give")) {
                sendGiveAction(sender, itemStack, amount);
            }
            else if (sender.func_184812_l_()) {
                sendCreativeInventoryActions(sender, itemStack, amount);
            }
            else {
                sendGiveAction(sender, itemStack, amount);
            }
        }
    }
    
    private static void sendGiveAction(final EntityPlayerSP sender, final ItemStack itemStack, final int amount) {
        final String[] commandParameters = CommandUtilServer.getGiveCommandParameters((EntityPlayer)sender, itemStack, amount);
        final String fullCommand = "/give " + StringUtils.join((Object[])commandParameters, " ");
        sendChatMessage(sender, fullCommand);
    }
    
    private static void sendChatMessage(final EntityPlayerSP sender, final String chatMessage) {
        if (chatMessage.length() <= 256) {
            sender.func_71165_d(chatMessage);
        }
        else {
            final ITextComponent errorMessage = (ITextComponent)new TextComponentTranslation("jei.chat.error.command.too.long", new Object[0]);
            errorMessage.func_150256_b().func_150238_a(TextFormatting.RED);
            sender.func_146105_b(errorMessage, false);
            final ITextComponent chatMessageComponent = (ITextComponent)new TextComponentString(chatMessage);
            chatMessageComponent.func_150256_b().func_150238_a(TextFormatting.RED);
            sender.func_146105_b(chatMessageComponent, false);
        }
    }
    
    private static void sendCreativeInventoryActions(final EntityPlayerSP sender, final ItemStack stack, int amount) {
        for (int i = 0; i < sender.field_71071_by.field_70462_a.size() && amount > 0; ++i) {
            final ItemStack currentStack = (ItemStack)sender.field_71071_by.field_70462_a.get(i);
            if (currentStack.func_190926_b()) {
                final ItemStack sendAllRemaining = ItemHandlerHelper.copyStackWithSize(stack, amount);
                sendSlotPacket(sendAllRemaining, i);
                amount = 0;
            }
            else if (currentStack.func_77969_a(stack) && currentStack.func_77976_d() > currentStack.func_190916_E()) {
                final int canAdd = Math.min(currentStack.func_77976_d() - currentStack.func_190916_E(), amount);
                final ItemStack fillRemainingSpace = ItemHandlerHelper.copyStackWithSize(stack, canAdd + currentStack.func_190916_E());
                sendSlotPacket(fillRemainingSpace, i);
                amount -= canAdd;
            }
        }
        if (amount > 0) {
            final ItemStack toDrop = ItemHandlerHelper.copyStackWithSize(stack, amount);
            sendSlotPacket(toDrop, -1);
        }
    }
    
    private static void sendSlotPacket(final ItemStack stack, int mainInventorySlot) {
        if (mainInventorySlot < 9 && mainInventorySlot != -1) {
            mainInventorySlot += 36;
        }
        Minecraft.func_71410_x().field_71442_b.func_78761_a(stack, mainInventorySlot);
    }
}
