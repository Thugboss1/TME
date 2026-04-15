// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.util;

import javax.annotation.Nullable;
import java.util.Map;
import net.minecraft.command.ICommandManager;
import net.minecraft.command.CommandBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.command.CommandResultStats;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.player.InventoryPlayer;
import mezz.jei.network.packets.PacketJei;
import mezz.jei.network.packets.PacketCheatPermission;
import mezz.jei.JustEnoughItems;
import net.minecraft.command.ICommand;
import net.minecraft.server.MinecraftServer;
import com.google.common.base.Throwables;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.CommandEvent;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.nbt.NBTTagCompound;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;

public final class CommandUtilServer
{
    private CommandUtilServer() {
    }
    
    public static String[] getGiveCommandParameters(final EntityPlayer sender, final ItemStack itemStack, final int amount) {
        final String senderName = sender.func_70005_c_();
        final Item item = itemStack.func_77973_b();
        final ResourceLocation itemResourceLocation = item.getRegistryName();
        if (itemResourceLocation == null) {
            final String stackInfo = ErrorUtil.getItemStackInfo(itemStack);
            throw new IllegalArgumentException("item.getRegistryName() returned null for: " + stackInfo);
        }
        final List<String> commandStrings = new ArrayList<String>();
        commandStrings.add(senderName);
        commandStrings.add(itemResourceLocation.toString());
        commandStrings.add(String.valueOf(amount));
        commandStrings.add(String.valueOf(itemStack.func_77960_j()));
        final NBTTagCompound tagCompound = itemStack.func_77978_p();
        if (tagCompound != null) {
            commandStrings.add(tagCompound.toString());
        }
        return commandStrings.toArray(new String[0]);
    }
    
    public static void writeChatMessage(final EntityPlayer player, final String translationKey, final TextFormatting color) {
        final TextComponentTranslation component = new TextComponentTranslation(translationKey, new Object[0]);
        component.func_150256_b().func_150238_a(color);
        player.func_145747_a((ITextComponent)component);
    }
    
    public static boolean hasPermission(final EntityPlayerMP sender, final ItemStack itemStack) {
        if (sender.func_184812_l_()) {
            return true;
        }
        final MinecraftServer minecraftServer = sender.field_71133_b;
        final ICommand giveCommand = getGiveCommand(sender);
        if (giveCommand == null || !giveCommand.func_184882_a(minecraftServer, (ICommandSender)sender)) {
            return sender.func_70003_b(minecraftServer.func_110455_j(), "give");
        }
        final String[] commandParameters = getGiveCommandParameters((EntityPlayer)sender, itemStack, itemStack.func_190916_E());
        final CommandEvent event = new CommandEvent(giveCommand, (ICommandSender)sender, commandParameters);
        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
            final Throwable exception = event.getException();
            if (exception != null) {
                Throwables.throwIfUnchecked(exception);
            }
            return false;
        }
        return true;
    }
    
    public static void executeGive(final EntityPlayerMP sender, final ItemStack itemStack, final GiveMode giveMode) {
        if (hasPermission(sender, itemStack)) {
            if (giveMode == GiveMode.INVENTORY) {
                giveToInventory(sender, itemStack);
            }
            else if (giveMode == GiveMode.MOUSE_PICKUP) {
                mousePickupItemStack((EntityPlayer)sender, itemStack);
            }
        }
        else {
            JustEnoughItems.getProxy().sendPacketToClient(new PacketCheatPermission(false), sender);
        }
    }
    
    public static void setHotbarSlot(final EntityPlayerMP sender, final ItemStack itemStack, final int hotbarSlot) {
        if (hasPermission(sender, itemStack)) {
            if (!InventoryPlayer.func_184435_e(hotbarSlot)) {
                Log.get().error("Tried to set slot that is not in the hotbar: {}", (Object)hotbarSlot);
                return;
            }
            final ItemStack stackInSlot = sender.field_71071_by.func_70301_a(hotbarSlot);
            if (ItemStack.func_77989_b(stackInSlot, itemStack)) {
                return;
            }
            final int count = itemStack.func_190916_E();
            final ItemStack originalStack = itemStack.func_77946_l();
            sender.field_71071_by.func_70299_a(hotbarSlot, itemStack);
            sender.field_70170_p.func_184148_a((EntityPlayer)null, sender.field_70165_t, sender.field_70163_u, sender.field_70161_v, SoundEvents.field_187638_cR, SoundCategory.PLAYERS, 0.2f, ((sender.func_70681_au().nextFloat() - sender.func_70681_au().nextFloat()) * 0.7f + 1.0f) * 2.0f);
            sender.field_71069_bz.func_75142_b();
            sender.func_174794_a(CommandResultStats.Type.AFFECTED_ITEMS, count);
            notifyGive(sender, originalStack, count);
        }
        else {
            JustEnoughItems.getProxy().sendPacketToClient(new PacketCheatPermission(false), sender);
        }
    }
    
    public static void mousePickupItemStack(final EntityPlayer sender, final ItemStack itemStack) {
        final ItemStack existingStack = sender.field_71071_by.func_70445_o();
        int giveCount;
        if (ItemHandlerHelper.canItemStacksStack(existingStack, itemStack)) {
            final int newCount = Math.min(existingStack.func_77976_d(), existingStack.func_190916_E() + itemStack.func_190916_E());
            giveCount = newCount - existingStack.func_190916_E();
            existingStack.func_190920_e(newCount);
        }
        else {
            sender.field_71071_by.func_70437_b(itemStack);
            giveCount = itemStack.func_190916_E();
        }
        if (sender instanceof EntityPlayerMP) {
            final EntityPlayerMP playerMP = (EntityPlayerMP)sender;
            notifyGive(playerMP, itemStack, giveCount);
            playerMP.func_71113_k();
        }
    }
    
    private static void giveToInventory(final EntityPlayerMP sender, final ItemStack itemStack) {
        final int count = itemStack.func_190916_E();
        final ItemStack originalStack = itemStack.func_77946_l();
        final boolean addedToInventory = sender.field_71071_by.func_70441_a(itemStack);
        if (addedToInventory) {
            sender.field_70170_p.func_184148_a((EntityPlayer)null, sender.field_70165_t, sender.field_70163_u, sender.field_70161_v, SoundEvents.field_187638_cR, SoundCategory.PLAYERS, 0.2f, ((sender.func_70681_au().nextFloat() - sender.func_70681_au().nextFloat()) * 0.7f + 1.0f) * 2.0f);
            sender.field_71069_bz.func_75142_b();
        }
        if (addedToInventory && itemStack.func_190926_b()) {
            sender.func_174794_a(CommandResultStats.Type.AFFECTED_ITEMS, count);
        }
        else {
            sender.func_174794_a(CommandResultStats.Type.AFFECTED_ITEMS, count - itemStack.func_190916_E());
            final EntityItem entityitem = sender.func_71019_a(itemStack, false);
            if (entityitem != null) {
                entityitem.func_174868_q();
                entityitem.func_145797_a(sender.func_70005_c_());
            }
        }
        notifyGive(sender, originalStack, count);
    }
    
    private static void notifyGive(final EntityPlayerMP sender, final ItemStack itemStack, final int count) {
        if (!sender.func_184812_l_() && count > 0) {
            final ICommand giveCommand = getGiveCommand(sender);
            if (giveCommand != null) {
                final ItemStack copy = ItemHandlerHelper.copyStackWithSize(itemStack, 1);
                CommandBase.func_152373_a((ICommandSender)sender, giveCommand, "commands.give.success", new Object[] { copy.func_151000_E(), count, sender.func_70005_c_() });
            }
        }
    }
    
    @Nullable
    private static ICommand getGiveCommand(final EntityPlayerMP sender) {
        final MinecraftServer minecraftServer = sender.field_71133_b;
        final ICommandManager commandManager = minecraftServer.func_71187_D();
        final Map<String, ICommand> commands = commandManager.func_71555_a();
        return commands.get("give");
    }
}
