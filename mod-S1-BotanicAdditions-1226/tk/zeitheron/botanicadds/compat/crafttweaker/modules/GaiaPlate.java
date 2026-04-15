// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.compat.crafttweaker.modules;

import java.util.function.Consumer;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import tk.zeitheron.botanicadds.compat.crafttweaker.core.BaseAction;
import stanhebben.zenscript.annotations.ZenMethod;
import tk.zeitheron.botanicadds.api.GaiaPlateRecipes;
import tk.zeitheron.botanicadds.compat.crafttweaker.CraftTweakerCompat;
import java.util.function.Function;
import com.zeitheron.hammercore.utils.ArrayHelper;
import net.minecraft.item.ItemStack;
import tk.zeitheron.botanicadds.compat.crafttweaker.core.InputHelper;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.botanicadds.GaiaPlate")
@ZenRegister
public class GaiaPlate
{
    @ZenMethod
    public static void add(final IItemStack output, final int mana, final IItemStack... inputs) {
        final Object[] inputsObj = ArrayHelper.transform((Object[])inputs, (Function)InputHelper::toStack, ItemStack[]::new);
        CraftTweakerCompat.compat().addLateAction(new Add(new GaiaPlateRecipes.RecipeGaiaPlate(InputHelper.toStack(output), mana, inputsObj)));
    }
    
    @ZenMethod
    public static void remove(final IItemStack output) {
        final ItemStack out = InputHelper.toStack(output);
        CraftTweakerCompat.compat().addLateAction(new Remove(out));
    }
    
    private static final class Add extends BaseAction
    {
        private Add(final GaiaPlateRecipes.RecipeGaiaPlate rec) {
            super("GaiaPlate", () -> GaiaPlateRecipes.gaiaRecipes.add(rec));
        }
    }
    
    private static final class Remove extends BaseAction
    {
        private Remove(final ItemStack rec) {
            super("GaiaPlate", () -> GaiaPlateRecipes.gaiaRecipes.stream().filter(r -> rec.func_77969_a(r.getOutput())).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()).forEach(GaiaPlateRecipes.gaiaRecipes::remove));
        }
    }
}
