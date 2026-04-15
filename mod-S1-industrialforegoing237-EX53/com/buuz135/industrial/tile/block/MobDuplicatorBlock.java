// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import com.buuz135.industrial.book.BookCategory;
import java.util.Arrays;
import com.buuz135.industrial.config.CustomConfiguration;
import com.buuz135.industrial.utils.RecipeUtils;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.init.Items;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import java.util.List;
import com.buuz135.industrial.tile.mob.MobDuplicatorTile;

public class MobDuplicatorBlock extends CustomAreaOrientedBlock<MobDuplicatorTile>
{
    public int essenceNeeded;
    public List<String> blacklistedEntities;
    public boolean enableExactCopy;
    
    public MobDuplicatorBlock() {
        super("mob_duplicator", MobDuplicatorTile.class, Material.field_151576_e, 5000, 80, RangeType.UP, 5, 2, true);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pwp", "cmc", "ere", 'p', ItemRegistry.plastic, 'w', Items.field_151075_bm, 'c', Items.field_151064_bs, 'm', MachineCaseItem.INSTANCE, 'e', "gemEmerald", 'r', Items.field_151137_ax);
    }
    
    @Override
    public void getMachineConfig() {
        super.getMachineConfig();
        this.essenceNeeded = CustomConfiguration.config.getInt("essenceNeeded", "machines." + this.getRegistryName().func_110623_a().toString(), 12, 1, Integer.MAX_VALUE, "Essence needed based on mob's health (mobHealth*essenceNeeded)");
        this.blacklistedEntities = Arrays.asList(CustomConfiguration.config.getStringList("blacklistedEntities", "machines." + this.getRegistryName().func_110623_a().toString(), new String[0], "A list of blacklisted entities like minecraft:creeper"));
        this.enableExactCopy = CustomConfiguration.config.getBoolean("enableExactCopy", "machines." + this.getRegistryName().func_110623_a().toString(), false, "Set to true to enable exact copy in the Mob Duplicator.");
    }
    
    public BookCategory getCategory() {
        return BookCategory.MOB;
    }
}
