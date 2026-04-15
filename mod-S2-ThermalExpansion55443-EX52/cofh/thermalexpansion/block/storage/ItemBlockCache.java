// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.storage;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import cofh.core.init.CoreEnchantments;
import cofh.core.util.helpers.ItemHelper;
import cofh.core.util.helpers.StringHelper;
import cofh.core.util.helpers.SecurityHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import cofh.core.util.helpers.ReconfigurableHelper;
import net.minecraft.item.ItemStack;
import cofh.core.block.BlockCore;
import cofh.core.item.IEnchantableItem;
import cofh.api.item.IInventoryContainerItem;
import cofh.thermalexpansion.block.ItemBlockTEBase;

public class ItemBlockCache extends ItemBlockTEBase implements IInventoryContainerItem, IEnchantableItem
{
    public ItemBlockCache(final BlockCore block) {
        super(block);
        this.func_77625_d(1);
    }
    
    public boolean isLocked(final ItemStack stack) {
        return stack.func_77978_p().func_74767_n("Lock");
    }
    
    @Override
    public ItemStack setDefaultTag(final ItemStack stack, final int level) {
        ReconfigurableHelper.setFacing(stack, 3);
        stack.func_77978_p().func_74774_a("Level", (byte)level);
        return stack;
    }
    
    public String func_77667_c(final ItemStack stack) {
        return "tile.thermalexpansion.storage.cache.name";
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        SecurityHelper.addOwnerInformation(stack, (List)tooltip);
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        SecurityHelper.addAccessInformation(stack, (List)tooltip);
        tooltip.add(StringHelper.getInfoText("info.thermalexpansion.storage.cache"));
        if (this.isCreative(stack)) {
            tooltip.add(StringHelper.localize("info.cofh.capacity") + ": " + StringHelper.localize("info.cofh.infinite"));
        }
        else {
            tooltip.add(StringHelper.localize("info.cofh.capacity") + ": " + StringHelper.formatNumber((long)this.getSizeInventory(stack)));
        }
        if (stack.func_77978_p().func_74764_b("Item")) {
            final ItemStack stored = ItemHelper.readItemStackFromNBT(stack.func_77978_p().func_74775_l("Item"));
            tooltip.add(StringHelper.localize("info.cofh.contents") + ":");
            if (this.isCreative(stack)) {
                tooltip.add("    §6" + StringHelper.getItemName(stored));
            }
            else {
                tooltip.add("    §6" + StringHelper.formatNumber((long)stored.func_190916_E()) + " " + StringHelper.getItemName(stored));
            }
            if (this.isLocked(stack)) {
                tooltip.add("§e" + StringHelper.localize("info.cofh.locked"));
            }
            else {
                tooltip.add("§e" + StringHelper.localize("info.cofh.unlocked"));
            }
        }
        else {
            tooltip.add(StringHelper.localize("info.cofh.empty"));
        }
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return true;
    }
    
    public int getItemEnchantability(final ItemStack stack) {
        return 10;
    }
    
    public int getSizeInventory(final ItemStack container) {
        return TileCache.getMaxCapacity(this.getLevel(container), EnchantmentHelper.func_77506_a(CoreEnchantments.holding, container));
    }
    
    public boolean canEnchant(final ItemStack stack, final Enchantment enchantment) {
        return enchantment == CoreEnchantments.holding;
    }
}
