// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.entity.expand;

import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenSetter;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.entity.IEntityItem;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.entity.IEntityItem")
@ZenRegister
public class ExpandEntityItem
{
    @ZenSetter("item")
    @ZenMethod
    public static void setItem(final IEntityItem itemEntity, final IItemStack stack) {
        CraftTweakerMC.getEntityItem(itemEntity).func_92058_a(CraftTweakerMC.getItemStack(stack));
    }
}
