// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.api.itemupgrade;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import com.brandon3055.brandonscore.utils.InfoHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public class UpgradeHelper
{
    public static final String UPGRADE_TAG = "DEUpgrades";
    
    public static int getUpgradeLevel(final ItemStack stack, final String upgrade) {
        if (!stack.func_77942_o() || !stack.func_77978_p().func_74764_b("DEUpgrades")) {
            return 0;
        }
        final NBTTagCompound upgradeTag = stack.func_190925_c("DEUpgrades");
        return upgradeTag.func_74771_c(upgrade);
    }
    
    public static void setUpgradeLevel(final ItemStack stack, final String upgrade, final int level) {
        final NBTTagCompound upgradeTag = stack.func_190925_c("DEUpgrades");
        upgradeTag.func_74774_a(upgrade, (byte)level);
    }
    
    public static Map<String, Integer> getUpgrades(final ItemStack stack) {
        final Map<String, Integer> upgrades = new HashMap<String, Integer>();
        if (!stack.func_77942_o() || !stack.func_77978_p().func_74764_b("DEUpgrades")) {
            return upgrades;
        }
        final NBTTagCompound upgradeTag = stack.func_190925_c("DEUpgrades");
        for (final String upgrade : upgradeTag.func_150296_c()) {
            if (upgradeTag.func_150297_b(upgrade, 1)) {
                upgrades.put(upgrade, (int)upgradeTag.func_74771_c(upgrade));
            }
        }
        return upgrades;
    }
    
    public static void setUpgrades(final ItemStack stack, final Map<String, Integer> upgrades) {
        if (!(stack.func_77973_b() instanceof IUpgradableItem)) {
            return;
        }
        final IUpgradableItem item = (IUpgradableItem)stack.func_77973_b();
        for (final String upgrade : upgrades.keySet()) {
            if (item.getValidUpgrades(stack).contains(upgrade)) {
                setUpgradeLevel(stack, upgrade, upgrades.get(upgrade));
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static List<String> getUpgradeStats(final ItemStack stack) {
        final ArrayList<String> list = new ArrayList<String>();
        if (stack.func_77973_b() instanceof IUpgradableItem) {
            for (final String upgrade : ((IUpgradableItem)stack.func_77973_b()).getValidUpgrades(stack)) {
                list.add(InfoHelper.ITC() + I18n.func_135052_a("upgrade.de." + upgrade + ".name", new Object[0]) + " " + InfoHelper.HITC() + I18n.func_135052_a("upgrade.level." + getUpgradeLevel(stack, upgrade), new Object[0]));
            }
        }
        return list;
    }
}
