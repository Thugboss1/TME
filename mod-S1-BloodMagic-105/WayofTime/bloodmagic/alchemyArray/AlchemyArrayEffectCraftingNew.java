// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.alchemyArray;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.api.impl.recipe.RecipeAlchemyArray;

public class AlchemyArrayEffectCraftingNew extends AlchemyArrayEffect
{
    private final RecipeAlchemyArray recipe;
    
    public AlchemyArrayEffectCraftingNew(final RecipeAlchemyArray recipe) {
        this(recipe.getOutput().toString() + 200, recipe);
    }
    
    public AlchemyArrayEffectCraftingNew(final String key, final RecipeAlchemyArray recipeAlchemyArray) {
        super(key);
        this.recipe = recipeAlchemyArray;
    }
    
    @Override
    public boolean update(final TileEntity tile, final int ticksActive) {
        if (tile.func_145831_w().field_72995_K) {
            return false;
        }
        if (ticksActive >= 200) {
            final BlockPos pos = tile.func_174877_v();
            final ItemStack output = this.recipe.getOutput().func_77946_l();
            final EntityItem outputEntity = new EntityItem(tile.func_145831_w(), pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, output);
            tile.func_145831_w().func_72838_d((Entity)outputEntity);
            return true;
        }
        return false;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public AlchemyArrayEffect getNewCopy() {
        return new AlchemyArrayEffectCraftingNew(this.key, this.recipe);
    }
}
