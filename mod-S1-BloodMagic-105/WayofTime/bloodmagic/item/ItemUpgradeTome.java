// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item;

import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import java.util.Map;
import WayofTime.bloodmagic.livingArmour.LivingArmourHandler;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import WayofTime.bloodmagic.item.armour.ItemLivingArmour;
import net.minecraft.inventory.EntityEquipmentSlot;
import WayofTime.bloodmagic.util.helper.ItemHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import WayofTime.bloodmagic.BloodMagic;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.item.Item;

public class ItemUpgradeTome extends Item implements IVariantProvider
{
    public ItemUpgradeTome() {
        this.func_77637_a(BloodMagic.TAB_TOMES);
        this.func_77655_b("bloodmagic.upgradeTome");
        this.func_77627_a(true);
        this.func_77625_d(1);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (world.field_72995_K) {
            return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
        }
        final LivingArmourUpgrade upgrade = ItemHelper.LivingUpgrades.getUpgrade(stack);
        if (upgrade == null) {
            return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
        }
        final ItemStack chestStack = player.func_184582_a(EntityEquipmentSlot.CHEST);
        if (chestStack.func_77973_b() instanceof ItemLivingArmour) {
            final LivingArmour armour = ItemLivingArmour.getLivingArmourFromStack(chestStack);
            if (armour == null) {
                return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
            }
            if (armour.upgradeArmour(player, upgrade)) {
                ItemLivingArmour.setLivingArmour(chestStack, armour);
                stack.func_190918_g(1);
            }
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    public String func_77667_c(final ItemStack stack) {
        if (!stack.func_77942_o()) {
            return super.func_77667_c(stack);
        }
        final LivingArmourUpgrade upgrade = ItemHelper.LivingUpgrades.getUpgrade(stack);
        if (upgrade != null && upgrade.isDowngrade()) {
            return "item.bloodmagic.downgradeTome";
        }
        return super.func_77667_c(stack);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_150895_a(final CreativeTabs creativeTab, final NonNullList<ItemStack> list) {
        if (!this.func_194125_a(creativeTab)) {
            return;
        }
        for (final Map.Entry<String, Integer> entry : LivingArmourHandler.upgradeMaxLevelMap.entrySet()) {
            final String key = entry.getKey();
            for (int maxLevel = entry.getValue(), i = 0; i < maxLevel; ++i) {
                final ItemStack stack = new ItemStack((Item)this);
                ItemHelper.LivingUpgrades.setKey(stack, key);
                ItemHelper.LivingUpgrades.setLevel(stack, i);
                list.add((Object)stack);
            }
        }
    }
    
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)"type=upgradetome");
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (!stack.func_77942_o()) {
            return;
        }
        final LivingArmourUpgrade upgrade = ItemHelper.LivingUpgrades.getUpgrade(stack);
        if (upgrade != null) {
            tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.livingArmour.upgrade.level", TextHelper.localize(upgrade.getTranslationKey(), new Object[0]), upgrade.getUpgradeLevel() + 1));
        }
    }
}
