// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.items.tools;

import com.brandon3055.draconicevolution.integration.BaublesHelper;
import net.minecraft.entity.EntityLivingBase;
import baubles.api.BaubleType;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.brandon3055.brandonscore.utils.Utils;
import net.minecraft.client.util.ITooltipFlag;
import com.brandon3055.brandonscore.lib.EnergyHelper;
import java.util.Collection;
import java.util.List;
import java.util.ArrayList;
import com.brandon3055.draconicevolution.integration.ModHelper;
import net.minecraft.util.EnumActionResult;
import net.minecraft.command.ICommandSender;
import com.brandon3055.brandonscore.lib.ChatHelper;
import net.minecraft.client.resources.I18n;
import com.brandon3055.brandonscore.utils.InfoHelper;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.draconicevolution.DEConfig;
import com.brandon3055.draconicevolution.entity.EntityPersistentItem;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import java.util.Iterator;
import com.brandon3055.draconicevolution.api.itemupgrade.UpgradeHelper;
import net.minecraft.item.Item;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.common.Optional;
import baubles.api.IBauble;
import com.brandon3055.draconicevolution.api.itemupgrade.IUpgradableItem;
import com.brandon3055.draconicevolution.api.IInvCharge;
import com.brandon3055.brandonscore.items.ItemEnergyBase;

@Optional.Interface(iface = "baubles.api.IBauble", modid = "baubles")
public class DraconiumCapacitor extends ItemEnergyBase implements IInvCharge, IUpgradableItem, IBauble
{
    public static final int wyvernTransfer = 8000000;
    public static final int draconicTransfer = 64000000;
    
    public DraconiumCapacitor() {
        this.func_77627_a(true);
        this.addName(0, "wyvern").addName(1, "draconic").addName(2, "creative");
        this.func_77625_d(1);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            subItems.add((Object)new ItemStack((Item)DEFeatures.draconiumCapacitor, 1, 0));
            final ItemStack wyvernCharged = new ItemStack((Item)DEFeatures.draconiumCapacitor, 1, 0);
            this.setEnergy(wyvernCharged, this.getMaxEnergyStored(wyvernCharged));
            subItems.add((Object)wyvernCharged);
            final ItemStack uberWyvern = new ItemStack((Item)DEFeatures.draconiumCapacitor, 1, 0);
            for (final String upgrade : this.getValidUpgrades(uberWyvern)) {
                UpgradeHelper.setUpgradeLevel(uberWyvern, upgrade, this.getMaxUpgradeLevel(uberWyvern, upgrade));
            }
            this.setEnergy(uberWyvern, this.getCapacity(uberWyvern));
            subItems.add((Object)uberWyvern);
            subItems.add((Object)new ItemStack((Item)DEFeatures.draconiumCapacitor, 1, 1));
            final ItemStack draconicCharged = new ItemStack((Item)DEFeatures.draconiumCapacitor, 1, 1);
            this.setEnergy(draconicCharged, this.getMaxEnergyStored(wyvernCharged));
            subItems.add((Object)draconicCharged);
            final ItemStack uberDraconic = new ItemStack((Item)DEFeatures.draconiumCapacitor, 1, 1);
            for (final String upgrade2 : this.getValidUpgrades(uberDraconic)) {
                UpgradeHelper.setUpgradeLevel(uberDraconic, upgrade2, this.getMaxUpgradeLevel(uberDraconic, upgrade2));
            }
            this.setEnergy(uberDraconic, this.getCapacity(uberDraconic));
            subItems.add((Object)uberDraconic);
            subItems.add((Object)new ItemStack((Item)DEFeatures.draconiumCapacitor, 1, 2));
        }
    }
    
    public boolean hasCustomEntity(final ItemStack stack) {
        return true;
    }
    
    public Entity createEntity(final World world, final Entity location, final ItemStack itemstack) {
        return (Entity)new EntityPersistentItem(world, location, itemstack);
    }
    
    public int getCapacity(final ItemStack stack) {
        final int tier = stack.func_77952_i();
        final int upgrade = UpgradeHelper.getUpgradeLevel(stack, "rfCap");
        switch (tier) {
            case 0: {
                return DEConfig.wyvernFluxCapBaseCap + upgrade * (DEConfig.wyvernFluxCapBaseCap / 2);
            }
            case 1: {
                return DEConfig.draconicFluxCapBaseCap + upgrade * (DEConfig.draconicFluxCapBaseCap / 2);
            }
            case 2: {
                return Integer.MAX_VALUE;
            }
            default: {
                return 0;
            }
        }
    }
    
    public int getMaxReceive(final ItemStack stack) {
        final int tier = stack.func_77952_i();
        switch (tier) {
            case 0: {
                return 8000000;
            }
            case 1: {
                return 64000000;
            }
            case 2: {
                return Integer.MAX_VALUE;
            }
            default: {
                return 0;
            }
        }
    }
    
    public int getMaxExtract(final ItemStack stack) {
        final int tier = stack.func_77952_i();
        switch (tier) {
            case 0: {
                return 8000000;
            }
            case 1: {
                return 64000000;
            }
            case 2: {
                return Integer.MAX_VALUE;
            }
            default: {
                return 0;
            }
        }
    }
    
    public int getEnergyStored(final ItemStack container) {
        if (container.func_77952_i() == 2) {
            return 1073741823;
        }
        return super.getEnergyStored(container);
    }
    
    public int receiveEnergy(final ItemStack container, final int maxReceive, final boolean simulate) {
        if (container.func_77952_i() == 2) {
            return maxReceive;
        }
        return super.receiveEnergy(container, maxReceive, simulate);
    }
    
    public int extractEnergy(final ItemStack container, final int maxExtract, final boolean simulate) {
        if (container.func_77952_i() == 2) {
            return maxExtract;
        }
        return super.extractEnergy(container, maxExtract, simulate);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (player.func_70093_af()) {
            final int mode = ItemNBTHelper.getShort(stack, "Mode", (short)0);
            final int newMode = (mode == 4) ? 0 : (mode + 1);
            ItemNBTHelper.setShort(stack, "Mode", (short)newMode);
            if (world.field_72995_K) {
                ChatHelper.indexedMsg((ICommandSender)player, InfoHelper.ITC() + I18n.func_135052_a("info.de.capacitorMode.txt", new Object[0]) + ": " + InfoHelper.HITC() + I18n.func_135052_a("info.de.capacitorMode" + ItemNBTHelper.getShort(stack, "Mode", (short)0) + ".txt", new Object[0]));
            }
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
    }
    
    public void func_77663_a(final ItemStack container, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        if (!(entity instanceof EntityPlayer)) {
            return;
        }
        if (ModHelper.isBaublesInstalled) {
            this.updateEnergy(container, (EntityPlayer)entity, getBaubles((EntityPlayer)entity));
        }
        else {
            this.updateEnergy(container, (EntityPlayer)entity, new ArrayList<ItemStack>());
        }
    }
    
    public void updateEnergy(final ItemStack capacitor, final EntityPlayer player, final List<ItemStack> stacks) {
        final int mode = ItemNBTHelper.getShort(capacitor, "Mode", (short)0);
        if (mode == 0) {
            return;
        }
        if (mode == 4) {
            stacks.addAll((Collection<? extends ItemStack>)player.field_71071_by.field_70460_b);
            stacks.addAll((Collection<? extends ItemStack>)player.field_71071_by.field_70462_a);
            stacks.addAll((Collection<? extends ItemStack>)player.field_71071_by.field_184439_c);
        }
        else {
            if (mode == 1 || mode == 3) {
                stacks.addAll((Collection<? extends ItemStack>)player.field_71071_by.field_70460_b);
            }
            else {
                stacks.clear();
            }
            if (mode == 2 || mode == 3) {
                stacks.add(player.func_184592_cb());
                stacks.add(player.func_184614_ca());
            }
        }
        for (final ItemStack stack : stacks) {
            final int max = Math.min(this.getEnergyStored(capacitor), this.getMaxExtract(capacitor));
            if (EnergyHelper.canReceiveEnergy(stack)) {
                final Item item = stack.func_77973_b();
                if (item instanceof IInvCharge && !((IInvCharge)item).canCharge(stack, player)) {
                    continue;
                }
                this.extractEnergy(capacitor, EnergyHelper.insertEnergy(stack, max, false), false);
            }
        }
    }
    
    public boolean canCharge(final ItemStack stack, final EntityPlayer player) {
        return false;
    }
    
    public boolean func_77636_d(final ItemStack stack) {
        return ItemNBTHelper.getShort(stack, "Mode", (short)0) > 0;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World playerIn, final List<String> tooltip, final ITooltipFlag advanced) {
        if (InfoHelper.holdShiftForDetails((List)tooltip)) {
            tooltip.add(I18n.func_135052_a("info.de.changwMode.txt", new Object[0]));
            tooltip.add(InfoHelper.ITC() + I18n.func_135052_a("info.de.capacitorMode.txt", new Object[0]) + ": " + InfoHelper.HITC() + I18n.func_135052_a("info.de.capacitorMode" + ItemNBTHelper.getShort(stack, "Mode", (short)0) + ".txt", new Object[0]));
        }
        ToolBase.holdCTRLForUpgrades(tooltip, stack);
        InfoHelper.addEnergyInfo(stack, (List)tooltip);
        if (stack.func_77952_i() == 2) {
            tooltip.add(InfoHelper.HITC() + I18n.func_135052_a("info.creativeCapacitor.txt", new Object[0]) + " " + Utils.formatNumber(1073741823L) + " RF/t");
        }
    }
    
    public List<String> getValidUpgrades(final ItemStack stack) {
        return new ArrayList<String>() {
            {
                this.add("rfCap");
            }
        };
    }
    
    public int getMaxUpgradeLevel(final ItemStack stack, final String upgrade) {
        return (stack.func_77952_i() == 0) ? 3 : ((stack.func_77952_i() == 1) ? 4 : 0);
    }
    
    @Optional.Method(modid = "baubles")
    public BaubleType getBaubleType(final ItemStack itemstack) {
        return BaubleType.TRINKET;
    }
    
    @Optional.Method(modid = "baubles")
    public void onWornTick(final ItemStack itemstack, final EntityLivingBase player) {
        if (!(player instanceof EntityPlayer)) {
            return;
        }
        this.updateEnergy(itemstack, (EntityPlayer)player, getBaubles((EntityPlayer)player));
    }
    
    private static List<ItemStack> getBaubles(final EntityPlayer entity) {
        return BaublesHelper.getBaubles(entity);
    }
}
