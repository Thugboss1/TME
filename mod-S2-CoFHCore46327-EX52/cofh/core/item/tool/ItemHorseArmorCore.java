// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.item.tool;

import net.minecraft.world.World;
import net.minecraft.entity.EntityLiving;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.passive.HorseArmorType;
import net.minecraft.item.Item;

public class ItemHorseArmorCore extends Item
{
    protected final HorseArmorType type;
    protected boolean showInCreative;
    
    public ItemHorseArmorCore(final HorseArmorType type) {
        this.showInCreative = true;
        this.type = type;
    }
    
    public ItemHorseArmorCore setShowInCreative(final boolean showInCreative) {
        this.showInCreative = showInCreative;
        return this;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab) && this.showInCreative) {
            items.add((Object)new ItemStack((Item)this, 1, 0));
        }
    }
    
    public HorseArmorType getHorseArmorType(final ItemStack stack) {
        return this.type;
    }
    
    public String getHorseArmorTexture(final EntityLiving wearer, final ItemStack stack) {
        return this.type.func_188574_d();
    }
    
    public void onHorseArmorTick(final World world, final EntityLiving wearer, final ItemStack itemStack) {
    }
}
