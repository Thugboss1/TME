// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import net.minecraft.util.text.TextComponentTranslation;
import java.util.List;
import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.init.Items;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import com.buuz135.industrial.config.CustomConfiguration;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.agriculture.MobSlaughterFactoryTile;

public class MobSlaughterFactoryBlock extends CustomAreaOrientedBlock<MobSlaughterFactoryTile>
{
    private float meatValue;
    private int damage;
    
    public MobSlaughterFactoryBlock() {
        super("mob_slaughter_factory", MobSlaughterFactoryTile.class, Material.field_151576_e, 1000, 40, RangeType.FRONT, 5, 2, true);
    }
    
    @Override
    public void getMachineConfig() {
        super.getMachineConfig();
        this.meatValue = CustomConfiguration.config.getFloat("meatValue", "machines." + this.getRegistryName().func_110623_a().toString(), 5.0f, 1.0f, 2.14748365E9f, "Mob health multiplier, mobHealth * meatValue = meat mb produced");
        this.damage = CustomConfiguration.config.getInt("damage", "machines." + this.getRegistryName().func_110623_a().toString(), 300, 0, Integer.MAX_VALUE, "Amount of damage that the machine will do");
    }
    
    public float getMeatValue() {
        return this.meatValue;
    }
    
    public int getDamage() {
        return this.damage;
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pgp", "sms", "ara", 'p', ItemRegistry.plastic, 'g', "gearGold", 's', Items.field_151040_l, 'm', MachineCaseItem.INSTANCE, 'a', Items.field_151036_c, 'r', Items.field_151137_ax);
    }
    
    public BookCategory getCategory() {
        return BookCategory.MOB;
    }
    
    @Override
    public List<String> getTooltip(final ItemStack stack) {
        final List<String> t = super.getTooltip(stack);
        t.add(new TextComponentTranslation("text.industrialforegoing.tooltip.adult_filter", new Object[0]).func_150254_d());
        return t;
    }
}
