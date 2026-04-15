// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.crafting;

import org.apache.commons.lang3.Validate;
import net.minecraft.nbt.NBTTagCompound;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import com.rwtema.extrautils2.compatibility.XUShapedRecipe;

public class UpgradeRecipe extends XUShapedRecipe
{
    private final int row;
    private final int column;
    
    public UpgradeRecipe(final ResourceLocation location, final ItemStack result, final int row, final int column, final Object... recipe) {
        super(location, result, recipe);
        this.row = row;
        this.column = column;
    }
    
    @Override
    public ItemStack func_77572_b(final InventoryCrafting var1) {
        final ItemStack craftingResult = super.func_77572_b(var1);
        final ItemStack stackInRowAndColumn = var1.func_70463_b(this.row, this.column);
        if (StackHelper.isNonNull(craftingResult) && StackHelper.isNonNull(stackInRowAndColumn) && stackInRowAndColumn.func_77942_o()) {
            craftingResult.func_77982_d(((NBTTagCompound)Validate.notNull((Object)stackInRowAndColumn.func_77978_p())).func_74737_b());
        }
        return craftingResult;
    }
}
