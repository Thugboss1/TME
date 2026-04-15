// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.util;

import mekanism.client.MekanismClient;
import mekanism.common.security.SecurityData;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import mekanism.api.EnumColor;
import java.util.Iterator;
import mekanism.common.frequency.Frequency;
import mekanism.common.Mekanism;
import mekanism.common.security.SecurityFrequency;
import mekanism.common.security.ISecurityTile;
import net.minecraft.tileentity.TileEntity;
import java.util.UUID;
import mekanism.common.security.IOwnerItem;
import mekanism.common.security.ISecurityItem;
import mekanism.common.config.MekanismConfig;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;

public final class SecurityUtils
{
    public static boolean canAccess(final EntityPlayer player, final ItemStack stack) {
        if (!MekanismConfig.current().general.allowProtection.val()) {
            return true;
        }
        if (!(stack.func_77973_b() instanceof ISecurityItem) && stack.func_77973_b() instanceof IOwnerItem) {
            final UUID owner = ((IOwnerItem)stack.func_77973_b()).getOwnerUUID(stack);
            return owner == null || owner.equals(player.func_110124_au());
        }
        if (stack.func_190926_b() || !(stack.func_77973_b() instanceof ISecurityItem)) {
            return true;
        }
        final ISecurityItem security = (ISecurityItem)stack.func_77973_b();
        return MekanismUtils.isOp(player) || canAccess(security.getSecurity(stack), player, security.getOwnerUUID(stack));
    }
    
    public static boolean canAccess(final EntityPlayer player, final TileEntity tile) {
        if (!(tile instanceof ISecurityTile)) {
            return true;
        }
        final ISecurityTile security = (ISecurityTile)tile;
        return MekanismUtils.isOp(player) || canAccess(security.getSecurity().getMode(), player, security.getSecurity().getOwnerUUID());
    }
    
    private static boolean canAccess(ISecurityTile.SecurityMode mode, final EntityPlayer player, final UUID owner) {
        if (!MekanismConfig.current().general.allowProtection.val()) {
            return true;
        }
        if (owner == null || player.func_110124_au().equals(owner)) {
            return true;
        }
        final SecurityFrequency freq = getFrequency(owner);
        if (freq == null) {
            return true;
        }
        if (freq.override) {
            mode = freq.securityMode;
        }
        return mode == ISecurityTile.SecurityMode.PUBLIC || (mode == ISecurityTile.SecurityMode.TRUSTED && freq.trusted.contains(player.func_70005_c_()));
    }
    
    public static SecurityFrequency getFrequency(final UUID uuid) {
        if (uuid != null) {
            for (final Frequency f : Mekanism.securityFrequencies.getFrequencies()) {
                if (f instanceof SecurityFrequency && f.ownerUUID.equals(uuid)) {
                    return (SecurityFrequency)f;
                }
            }
        }
        return null;
    }
    
    public static String getOwnerDisplay(final EntityPlayer player, final String ownerName) {
        if (ownerName == null) {
            return EnumColor.RED + LangUtils.localize("gui.noOwner");
        }
        return EnumColor.GREY + LangUtils.localize("gui.owner") + ": " + (player.func_70005_c_().equals(ownerName) ? EnumColor.BRIGHT_GREEN : EnumColor.RED) + ownerName;
    }
    
    public static void displayNoAccess(final EntityPlayer player) {
        player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.DARK_BLUE + "[Mekanism]" + " " + EnumColor.RED + LangUtils.localize("gui.noAccessDesc")));
    }
    
    public static ISecurityTile.SecurityMode getSecurity(final ISecurityTile security, final Side side) {
        if (side == Side.SERVER) {
            final SecurityFrequency freq = security.getSecurity().getFrequency();
            if (freq != null && freq.override) {
                return freq.securityMode;
            }
        }
        else if (side == Side.CLIENT) {
            final SecurityData data = MekanismClient.clientSecurityMap.get(security.getSecurity().getOwnerUUID());
            if (data != null && data.override) {
                return data.mode;
            }
        }
        return security.getSecurity().getMode();
    }
    
    public static String getSecurityDisplay(final ItemStack stack, final Side side) {
        final ISecurityItem security = (ISecurityItem)stack.func_77973_b();
        ISecurityTile.SecurityMode mode = security.getSecurity(stack);
        if (security.getOwnerUUID(stack) != null) {
            if (side == Side.SERVER) {
                final SecurityFrequency freq = getFrequency(security.getOwnerUUID(stack));
                if (freq != null && freq.override) {
                    mode = freq.securityMode;
                }
            }
            else if (side == Side.CLIENT) {
                final SecurityData data = MekanismClient.clientSecurityMap.get(security.getOwnerUUID(stack));
                if (data != null && data.override) {
                    mode = data.mode;
                }
            }
        }
        return mode.getDisplay();
    }
    
    public static String getSecurityDisplay(final TileEntity tile, final Side side) {
        final ISecurityTile security = (ISecurityTile)tile;
        ISecurityTile.SecurityMode mode = security.getSecurity().getMode();
        if (security.getSecurity().getOwnerUUID() != null) {
            if (side == Side.SERVER) {
                final SecurityFrequency freq = getFrequency(security.getSecurity().getOwnerUUID());
                if (freq != null && freq.override) {
                    mode = freq.securityMode;
                }
            }
            else if (side == Side.CLIENT) {
                final SecurityData data = MekanismClient.clientSecurityMap.get(security.getSecurity().getOwnerUUID());
                if (data != null && data.override) {
                    mode = data.mode;
                }
            }
        }
        return mode.getDisplay();
    }
    
    public static boolean isOverridden(final ItemStack stack, final Side side) {
        final ISecurityItem security = (ISecurityItem)stack.func_77973_b();
        if (security.getOwnerUUID(stack) == null) {
            return false;
        }
        if (side == Side.SERVER) {
            final SecurityFrequency freq = getFrequency(security.getOwnerUUID(stack));
            return freq != null && freq.override;
        }
        final SecurityData data = MekanismClient.clientSecurityMap.get(security.getOwnerUUID(stack));
        return data != null && data.override;
    }
    
    public static boolean isOverridden(final TileEntity tile, final Side side) {
        final ISecurityTile security = (ISecurityTile)tile;
        if (security.getSecurity().getOwnerUUID() == null) {
            return false;
        }
        if (side == Side.SERVER) {
            final SecurityFrequency freq = getFrequency(security.getSecurity().getOwnerUUID());
            return freq != null && freq.override;
        }
        final SecurityData data = MekanismClient.clientSecurityMap.get(security.getSecurity().getOwnerUUID());
        return data != null && data.override;
    }
}
