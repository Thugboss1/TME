// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.item.diagram;

import cofh.core.util.helpers.RecipeHelper;
import net.minecraft.init.Items;
import cofh.core.render.IModelRegister;
import cofh.thermalfoundation.ThermalFoundation;
import net.minecraft.item.Item;
import net.minecraft.item.EnumRarity;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemDiagramSchematic extends ItemDiagram
{
    public static ItemStack diagramSchematic;
    
    public ItemDiagramSchematic() {
        this.func_77655_b("schematic");
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
    }
    
    public String func_77653_i(final ItemStack stack) {
        final String baseName = StringHelper.localize(this.func_77667_c(stack) + ".name");
        return baseName;
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.COMMON;
    }
    
    public boolean preInit() {
        ItemDiagramSchematic.diagramSchematic = new ItemStack((Item)this);
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)this);
        return true;
    }
    
    public boolean initialize() {
        RecipeHelper.addShapelessRecipe(ItemDiagramSchematic.diagramSchematic, new Object[] { Items.field_151121_aF, Items.field_151121_aF, "dyeBlue" });
        return true;
    }
}
