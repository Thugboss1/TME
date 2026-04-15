// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.container.slot;

import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLiving;
import thaumcraft.common.entities.construct.EntityArcaneBore;

public class SlotArcaneBorePickaxe extends SlotMobEquipment
{
    public SlotArcaneBorePickaxe(final EntityArcaneBore turret, final int par3, final int par4, final int par5) {
        super((EntityLiving)turret, par3, par4, par5);
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return stack != null && !stack.func_190926_b() && stack.func_77973_b() != null && (stack.func_77973_b() instanceof ItemPickaxe || stack.func_77973_b().getToolClasses(stack).contains("pickaxe"));
    }
    
    @Override
    public void func_75218_e() {
    }
}
