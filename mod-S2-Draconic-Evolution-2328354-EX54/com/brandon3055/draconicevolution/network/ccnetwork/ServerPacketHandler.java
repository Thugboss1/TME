// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.network.ccnetwork;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import com.brandon3055.draconicevolution.capabilities.ShieldStateProvider;
import com.brandon3055.draconicevolution.capabilities.IShieldState;
import com.brandon3055.draconicevolution.handlers.CustomArmorHandler;
import com.brandon3055.draconicevolution.items.tools.IAOEWeapon;
import com.brandon3055.draconicevolution.items.tools.MiningToolBase;
import net.minecraft.util.NonNullList;
import com.brandon3055.brandonscore.handlers.HandHelper;
import net.minecraft.util.text.TextComponentTranslation;
import com.brandon3055.draconicevolution.api.itemconfig.ToolConfigHelper;
import com.brandon3055.draconicevolution.api.itemconfig.IConfigurableItem;
import baubles.api.cap.IBaublesItemHandler;
import java.util.Iterator;
import java.util.List;
import net.minecraft.command.ICommandSender;
import com.brandon3055.brandonscore.lib.ChatHelper;
import com.brandon3055.draconicevolution.items.tools.Magnet;
import baubles.api.BaublesApi;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.entity.player.EntityPlayerMP;
import codechicken.lib.packet.PacketCustom;
import codechicken.lib.packet.ICustomPacketHandler;

public class ServerPacketHandler implements ICustomPacketHandler.IServerPacketHandler
{
    public void handlePacket(final PacketCustom packet, final EntityPlayerMP sender, final INetHandlerPlayServer handler) {
        switch (packet.getType()) {
            case 1: {
                this.toggleDislocators((EntityPlayer)sender);
                break;
            }
            case 2: {
                this.changeToolProfile((EntityPlayer)sender, packet.readBoolean());
                break;
            }
            case 3: {
                this.cycleToolAOE((EntityPlayer)sender, packet.readBoolean());
                break;
            }
            case 4: {
                this.cycleAttackAOE((EntityPlayer)sender, packet.readBoolean());
                break;
            }
            case 5: {
                this.toggleShields((EntityPlayer)sender);
                break;
            }
        }
    }
    
    private void toggleDislocators(final EntityPlayer player) {
        final List<ItemStack> dislocators = new ArrayList<ItemStack>();
        for (final ItemStack stack : player.field_71071_by.field_70462_a) {
            if (!stack.func_190926_b() && stack.func_77973_b() == DEFeatures.magnet) {
                dislocators.add(stack);
            }
        }
        for (final ItemStack stack : player.field_71071_by.field_184439_c) {
            if (!stack.func_190926_b() && stack.func_77973_b() == DEFeatures.magnet) {
                dislocators.add(stack);
            }
        }
        final IBaublesItemHandler handler = BaublesApi.getBaublesHandler(player);
        if (handler != null) {
            for (int i = 0; i < handler.getSlots(); ++i) {
                final ItemStack stack2 = handler.getStackInSlot(i);
                if (!stack2.func_190926_b() && stack2.func_77973_b() == DEFeatures.magnet) {
                    dislocators.add(stack2);
                }
            }
        }
        for (final ItemStack dislocator : dislocators) {
            Magnet.toggleEnabled(dislocator);
            final boolean enabled = Magnet.isEnabled(dislocator);
            ChatHelper.indexedTrans((ICommandSender)player, "chat.item_dislocator_" + (enabled ? "activate" : "deactivate") + ".msg", -30553055, new Object[0]);
        }
    }
    
    private void changeToolProfile(final EntityPlayer player, final boolean armor) {
        if (armor) {
            int i = 0;
            final NonNullList<ItemStack> armorInventory = (NonNullList<ItemStack>)player.field_71071_by.field_70460_b;
            for (int i2 = armorInventory.size() - 1; i2 >= 0; --i2) {
                final ItemStack stack = (ItemStack)armorInventory.get(i2);
                if (!stack.func_190926_b() && stack.func_77973_b() instanceof IConfigurableItem) {
                    ToolConfigHelper.incrementProfile(stack);
                    final int newProfile = ToolConfigHelper.getProfile(stack);
                    final String name = ToolConfigHelper.getProfileName(stack, newProfile);
                    ChatHelper.indexedTrans((ICommandSender)player, new TextComponentTranslation("config.de.armor_profile_" + i + ".msg", new Object[0]).func_150254_d() + " " + name, -30553045 + i, new Object[0]);
                }
                ++i;
            }
        }
        else {
            final ItemStack stack2 = HandHelper.getMainFirst(player);
            if (!stack2.func_190926_b() && stack2.func_77973_b() instanceof IConfigurableItem) {
                ToolConfigHelper.incrementProfile(stack2);
            }
        }
    }
    
    private void cycleToolAOE(final EntityPlayer player, final boolean depth) {
        final ItemStack stack = player.func_184614_ca();
        if (stack.func_77973_b() instanceof MiningToolBase) {
            final MiningToolBase tool = (MiningToolBase)stack.func_77973_b();
            int value = depth ? tool.getDigDepth(stack) : tool.getDigAOE(stack);
            final int maxValue = depth ? tool.getMaxDigDepth(stack) : tool.getMaxDigAOE(stack);
            if (++value > maxValue) {
                value = 0;
            }
            if (depth) {
                tool.setMiningDepth(stack, value);
            }
            else {
                tool.setMiningAOE(stack, value);
            }
        }
    }
    
    private void cycleAttackAOE(final EntityPlayer player, final boolean reverse) {
        final ItemStack stack = player.func_184614_ca();
        if (stack.func_77973_b() instanceof IAOEWeapon) {
            final IAOEWeapon weapon = (IAOEWeapon)stack.func_77973_b();
            double value = weapon.getWeaponAOE(stack);
            final double maxValue = weapon.getMaxWeaponAOE(stack);
            if (reverse) {
                value -= 0.5;
                if (value < 0.0) {
                    value = maxValue;
                }
            }
            else {
                value += 0.5;
                if (value > maxValue) {
                    value = 0.0;
                }
            }
            weapon.setWeaponAOE(stack, value);
        }
    }
    
    private void toggleShields(final EntityPlayer player) {
        final CustomArmorHandler.ArmorSummery summery = new CustomArmorHandler.ArmorSummery().getSummery(player);
        if (summery != null) {
            final IShieldState shieldToggle = (IShieldState)player.getCapability((Capability)ShieldStateProvider.PLAYER_CAP, (EnumFacing)null);
            shieldToggle.setShieldState(!shieldToggle.getShieldState());
            ChatHelper.indexedTrans((ICommandSender)player, "chat.shields_" + (shieldToggle.getShieldState() ? "activated" : "deactivated") + ".msg", -30553055, new Object[0]);
        }
    }
}
