// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item;

import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import java.util.ArrayList;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import WayofTime.bloodmagic.util.helper.ItemHelper;
import java.util.Map;
import WayofTime.bloodmagic.livingArmour.LivingArmourHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import WayofTime.bloodmagic.BloodMagic;
import WayofTime.bloodmagic.client.IVariantProvider;
import WayofTime.bloodmagic.iface.IUpgradeTrainer;
import net.minecraft.item.Item;

public class ItemUpgradeTrainer extends Item implements IUpgradeTrainer, IVariantProvider
{
    public ItemUpgradeTrainer() {
        this.func_77637_a(BloodMagic.TAB_TOMES);
        this.func_77655_b("bloodmagic.upgradeTrainer");
        this.func_77627_a(true);
        this.func_77625_d(1);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_150895_a(final CreativeTabs creativeTab, final NonNullList<ItemStack> list) {
        if (!this.func_194125_a(creativeTab)) {
            return;
        }
        list.add((Object)new ItemStack((Item)this));
        for (final Map.Entry<String, Integer> entry : LivingArmourHandler.upgradeMaxLevelMap.entrySet()) {
            final String key = entry.getKey();
            final ItemStack stack = new ItemStack((Item)this);
            ItemHelper.LivingUpgrades.setKey(stack, key);
            list.add((Object)stack);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (!stack.func_77942_o()) {
            return;
        }
        final LivingArmourUpgrade upgrade = ItemHelper.LivingUpgrades.getUpgrade(stack);
        if (upgrade != null) {
            tooltip.add(TextHelper.localize(upgrade.getTranslationKey(), new Object[0]));
        }
    }
    
    public List<String> getTrainedUpgrades(final ItemStack stack) {
        final List<String> keyList = new ArrayList<String>();
        final String key = ItemHelper.LivingUpgrades.getKey(stack);
        if (!key.isEmpty()) {
            keyList.add(key);
        }
        return keyList;
    }
    
    public boolean setTrainedUpgrades(final ItemStack stack, final List<String> keys) {
        if (keys.isEmpty()) {
            return false;
        }
        ItemHelper.LivingUpgrades.setKey(stack, keys.get(0));
        return true;
    }
    
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)"type=upgradetrainer");
    }
}
