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
import com.buuz135.industrial.tile.mob.MobRelocatorTile;

public class MobRelocatorBlock extends CustomAreaOrientedBlock<MobRelocatorTile>
{
    private float essenceMultiplier;
    private int damage;
    
    public MobRelocatorBlock() {
        super("mob_relocator", MobRelocatorTile.class, Material.field_151576_e, 1000, 40, RangeType.FRONT, 5, 2, true);
        this.func_149752_b(Float.MAX_VALUE);
    }
    
    @Override
    public void getMachineConfig() {
        super.getMachineConfig();
        this.essenceMultiplier = CustomConfiguration.config.getFloat("essenceMultiplier", "machines." + this.getRegistryName().func_110623_a().toString(), 1.0f, 0.0f, 2.14748365E9f, "Mob essence multiplier based on the XP orb. Essence mb = xpOrbValue*20*essenceMultiplier");
        this.damage = CustomConfiguration.config.getInt("damage", "machines." + this.getRegistryName().func_110623_a().toString(), 300, 0, Integer.MAX_VALUE, "Amount of damage that the machine will do");
    }
    
    public float getEssenceMultiplier() {
        return this.essenceMultiplier;
    }
    
    public int getDamage() {
        return this.damage;
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "psp", "bmb", "grg", 'p', ItemRegistry.plastic, 's', Items.field_151040_l, 'b', Items.field_151122_aG, 'm', MachineCaseItem.INSTANCE, 'g', "gearGold", 'r', Items.field_151137_ax);
    }
    
    public BookCategory getCategory() {
        return BookCategory.MOB;
    }
    
    @Override
    public List<String> getTooltip(final ItemStack stack) {
        final List<String> t = super.getTooltip(stack);
        t.add(new TextComponentTranslation("text.industrialforegoing.tooltip.adult_filter", new Object[0]).func_150254_d());
        t.add(new TextComponentTranslation("text.industrialforegoing.tooltip.fortune_addon", new Object[0]).func_150254_d());
        return t;
    }
}
