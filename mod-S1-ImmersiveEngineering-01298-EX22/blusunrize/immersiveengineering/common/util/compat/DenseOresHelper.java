// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat;

import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.lang.reflect.Field;
import java.util.Collection;
import blusunrize.immersiveengineering.common.util.IELogger;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.api.crafting.ArcFurnaceRecipe;
import blusunrize.immersiveengineering.api.crafting.CrusherRecipe;
import java.util.ArrayList;
import java.util.HashMap;

public class DenseOresHelper extends IECompatModule
{
    @Override
    public void preInit() {
    }
    
    @Override
    public void registerRecipes() {
    }
    
    @Override
    public void init() {
    }
    
    @Override
    public void postInit() {
        HashMap map = null;
        Field f_baseOreDictionary = null;
        try {
            final Class c_DenseOresRegistry = Class.forName("com.rwtema.denseores.DenseOresRegistry");
            final Class c_DenseOre = Class.forName("com.rwtema.denseores.DenseOre");
            f_baseOreDictionary = c_DenseOre.getField("baseOreDictionaryEntry");
            map = (HashMap)c_DenseOresRegistry.getField("ores").get(null);
        }
        catch (final Exception ex) {}
        if (map != null && f_baseOreDictionary != null) {
            final ArrayList<CrusherRecipe> crushRecipes = new ArrayList<CrusherRecipe>();
            final ArrayList<ArcFurnaceRecipe> arcRecipes = new ArrayList<ArcFurnaceRecipe>();
            for (final Object o : map.values()) {
                try {
                    final String baseOre = (String)f_baseOreDictionary.get(o);
                    final String denseOre = "dense" + baseOre;
                    boolean c = false;
                    for (final CrusherRecipe recipe : CrusherRecipe.recipeList) {
                        if (recipe.oreInputString != null && recipe.oreInputString.equals(baseOre)) {
                            final ItemStack out = Utils.copyStackWithAmount(recipe.output, recipe.output.func_190916_E() * 4);
                            final CrusherRecipe r = new CrusherRecipe(out, denseOre, (int)(recipe.getTotalProcessEnergy() / CrusherRecipe.energyModifier) * 2);
                            if (recipe.secondaryOutput != null) {
                                final Object[] newSec = new Object[recipe.secondaryOutput.length * 2];
                                for (int i = 0; i < recipe.secondaryOutput.length; ++i) {
                                    newSec[i * 2] = Utils.copyStackWithAmount(recipe.secondaryOutput[i], recipe.secondaryOutput[i].func_190916_E() * 2);
                                    newSec[i * 2 + 1] = recipe.secondaryChance[i] * 2.0f;
                                }
                                r.addToSecondaryOutput(newSec);
                            }
                            crushRecipes.add(r);
                            c = true;
                        }
                    }
                    boolean a = false;
                    for (final ArcFurnaceRecipe recipe2 : ArcFurnaceRecipe.recipeList) {
                        if (recipe2.oreInputString != null && recipe2.oreInputString.equals(baseOre)) {
                            final ItemStack out2 = Utils.copyStackWithAmount(recipe2.output, recipe2.output.func_190916_E() * 4);
                            final int time = (int)(recipe2.getTotalProcessTime() / ArcFurnaceRecipe.timeModifier);
                            final int perTick = (int)(recipe2.getTotalProcessEnergy() / recipe2.getTotalProcessTime() / ArcFurnaceRecipe.energyModifier);
                            final ArcFurnaceRecipe r2 = new ArcFurnaceRecipe(out2, denseOre, recipe2.slag, time, perTick, new Object[0]);
                            arcRecipes.add(r2);
                            a = true;
                        }
                    }
                    IELogger.info((Object)("Supporting DenseOre: " + denseOre + "(" + baseOre + "), Crushing:" + (c ? "[X]" : "[ ]") + ", Arc Smelting:" + (a ? "[X]" : "[ ]")));
                }
                catch (final Exception e) {
                    e.printStackTrace();
                }
            }
            CrusherRecipe.recipeList.addAll(crushRecipes);
            ArcFurnaceRecipe.recipeList.addAll(arcRecipes);
        }
    }
}
