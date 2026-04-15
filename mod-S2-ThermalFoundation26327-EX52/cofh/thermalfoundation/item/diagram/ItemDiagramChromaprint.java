// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.item.diagram;

import cofh.thermalfoundation.item.ItemDye;
import cofh.core.util.helpers.RecipeHelper;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.Item;
import cofh.core.render.IModelRegister;
import cofh.thermalfoundation.ThermalFoundation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.EnumRarity;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import cofh.api.item.IToolDye;
import cofh.core.util.core.IInitializer;

public class ItemDiagramChromaprint extends ItemDiagram implements IInitializer, IToolDye
{
    public static ItemStack diagramChromaprint;
    
    public ItemDiagramChromaprint() {
        this.func_77656_e(8);
        this.func_77655_b("chromaprint");
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
    }
    
    public ItemStack getContainerItem(final ItemStack stack) {
        ItemStack ret = stack.func_77946_l();
        ret.func_77964_b(stack.func_77952_i() + 1);
        if (ret.func_77952_i() > ret.func_77958_k()) {
            ret = ItemStack.field_190927_a;
        }
        return ret;
    }
    
    public boolean hasContainerItem(final ItemStack stack) {
        return true;
    }
    
    public String func_77653_i(final ItemStack stack) {
        final String baseName = StringHelper.localize(this.func_77667_c(stack) + ".name");
        return baseName;
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return this.hasColor(stack) ? EnumRarity.UNCOMMON : EnumRarity.COMMON;
    }
    
    public boolean hasColor(final ItemStack item) {
        return true;
    }
    
    public int getColor(final ItemStack item) {
        return 16777215;
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("diagram_chromaprint"));
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)this);
        OreDictionary.registerOre("dye", ItemDiagramChromaprint.diagramChromaprint = new ItemStack((Item)this));
        return true;
    }
    
    public boolean initialize() {
        RecipeHelper.addShapelessRecipe(ItemDiagramChromaprint.diagramChromaprint, new Object[] { "paper", "paper", "dyeRed", "dyeGreen", "dyeBlue" });
        RecipeHelper.addShapelessRecipe(ItemDiagramChromaprint.diagramChromaprint, new Object[] { "paper", "paper", "dyeCyan", "dyeYellow", "dyeMagenta", "dyeBlack" });
        RecipeHelper.addShapelessRecipe(ItemDye.dyeBlack, new Object[] { ItemDiagramChromaprint.diagramChromaprint, "dyeBlack" });
        RecipeHelper.addShapelessRecipe(ItemDye.dyeRed, new Object[] { ItemDiagramChromaprint.diagramChromaprint, "dyeRed" });
        RecipeHelper.addShapelessRecipe(ItemDye.dyeGreen, new Object[] { ItemDiagramChromaprint.diagramChromaprint, "dyeGreen" });
        RecipeHelper.addShapelessRecipe(ItemDye.dyeBrown, new Object[] { ItemDiagramChromaprint.diagramChromaprint, "dyeBrown" });
        RecipeHelper.addShapelessRecipe(ItemDye.dyeBlue, new Object[] { ItemDiagramChromaprint.diagramChromaprint, "dyeBlue" });
        RecipeHelper.addShapelessRecipe(ItemDye.dyePurple, new Object[] { ItemDiagramChromaprint.diagramChromaprint, "dyePurple" });
        RecipeHelper.addShapelessRecipe(ItemDye.dyeCyan, new Object[] { ItemDiagramChromaprint.diagramChromaprint, "dyeCyan" });
        RecipeHelper.addShapelessRecipe(ItemDye.dyeLightGray, new Object[] { ItemDiagramChromaprint.diagramChromaprint, "dyeLightGray" });
        RecipeHelper.addShapelessRecipe(ItemDye.dyeGray, new Object[] { ItemDiagramChromaprint.diagramChromaprint, "dyeGray" });
        RecipeHelper.addShapelessRecipe(ItemDye.dyePink, new Object[] { ItemDiagramChromaprint.diagramChromaprint, "dyePink" });
        RecipeHelper.addShapelessRecipe(ItemDye.dyeLime, new Object[] { ItemDiagramChromaprint.diagramChromaprint, "dyeLime" });
        RecipeHelper.addShapelessRecipe(ItemDye.dyeYellow, new Object[] { ItemDiagramChromaprint.diagramChromaprint, "dyeYellow" });
        RecipeHelper.addShapelessRecipe(ItemDye.dyeLightBlue, new Object[] { ItemDiagramChromaprint.diagramChromaprint, "dyeLightBlue" });
        RecipeHelper.addShapelessRecipe(ItemDye.dyeMagenta, new Object[] { ItemDiagramChromaprint.diagramChromaprint, "dyeMagenta" });
        RecipeHelper.addShapelessRecipe(ItemDye.dyeOrange, new Object[] { ItemDiagramChromaprint.diagramChromaprint, "dyeOrange" });
        RecipeHelper.addShapelessRecipe(ItemDye.dyeWhite, new Object[] { ItemDiagramChromaprint.diagramChromaprint, "dyeWhite" });
        return true;
    }
}
