// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.recipes;

import appeng.api.exceptions.MissingIngredientException;
import appeng.api.exceptions.RegistrationException;
import net.minecraft.item.ItemStack;

@Deprecated
public interface IIngredient
{
    ItemStack getItemStack() throws RegistrationException, MissingIngredientException;
    
    ItemStack[] getItemStackSet() throws RegistrationException, MissingIngredientException;
    
    boolean isAir();
    
    String getNameSpace();
    
    String getItemName();
    
    int getDamageValue();
    
    int getQty();
    
    void bake() throws RegistrationException, MissingIngredientException;
}
