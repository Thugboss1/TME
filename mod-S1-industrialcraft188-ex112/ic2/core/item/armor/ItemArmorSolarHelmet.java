// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item.armor;

import ic2.api.item.ElectricItem;
import ic2.core.block.generator.tileentity.TileEntitySolarGenerator;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.inventory.EntityEquipmentSlot;
import ic2.core.ref.ItemName;

public class ItemArmorSolarHelmet extends ItemArmorUtility
{
    public ItemArmorSolarHelmet() {
        super(ItemName.solar_helmet, "solar", EntityEquipmentSlot.HEAD);
        this.func_77656_e(0);
    }
    
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack stack) {
        boolean ret = false;
        if (player.field_71071_by.field_70460_b.get(2) != null) {
            final double chargeAmount = TileEntitySolarGenerator.getSkyLight(player.func_130014_f_(), player.func_180425_c());
            if (chargeAmount > 0.0) {
                ret = (ElectricItem.manager.charge((ItemStack)player.field_71071_by.field_70460_b.get(2), chargeAmount, Integer.MAX_VALUE, true, false) > 0.0);
            }
        }
        if (ret) {
            player.field_71069_bz.func_75142_b();
        }
    }
    
    @Override
    public int func_77619_b() {
        return 0;
    }
}
