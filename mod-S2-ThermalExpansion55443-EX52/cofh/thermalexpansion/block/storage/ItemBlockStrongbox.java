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

public class ItemBlockStrongbox extends ItemBlockTEBase implements IInventoryContainerItem, IEnchantableItem
{
    public ItemBlockStrongbox(final BlockCore block) {
        super(block);
        this.func_77625_d(1);
    }
    
    @Override
    public ItemStack setDefaultTag(final ItemStack stack, final int level) {
        ReconfigurableHelper.setFacing(stack, 3);
        stack.func_77978_p().func_74774_a("Level", (byte)level);
        return stack;
    }
    
    public String func_77667_c(final ItemStack stack) {
        return "tile.thermalexpansion.storage.strongbox.name";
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
        tooltip.add(StringHelper.getInfoText("info.thermalexpansion.storage.strongbox"));
        ItemHelper.addInventoryInformation(stack, (List)tooltip);
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return !this.isCreative(stack);
    }
    
    public int getItemEnchantability(final ItemStack stack) {
        return 10;
    }
    
    public int getSizeInventory(final ItemStack container) {
        return TileStrongbox.getCapacity(this.getLevel(container), EnchantmentHelper.func_77506_a(CoreEnchantments.holding, container));
    }
    
    public boolean canEnchant(final ItemStack stack, final Enchantment enchantment) {
        return enchantment == CoreEnchantments.holding;
    }
}
