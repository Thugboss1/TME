// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.tool.elementium;

import vazkii.botania.common.item.ModItems;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.api.item.IPixieSpawner;
import vazkii.botania.common.item.equipment.tool.manasteel.ItemManasteelSword;

public class ItemElementiumSword extends ItemManasteelSword implements IPixieSpawner
{
    public ItemElementiumSword() {
        super(BotaniaAPI.elementiumToolMaterial, "elementiumSword");
    }
    
    @Override
    public float getPixieChance(final ItemStack stack) {
        return 0.05f;
    }
    
    @Override
    public boolean func_82789_a(final ItemStack toRepair, @Nonnull final ItemStack repairBy) {
        return (repairBy.func_77973_b() == ModItems.manaResource && repairBy.func_77952_i() == 7) || super.func_82789_a(toRepair, repairBy);
    }
}
