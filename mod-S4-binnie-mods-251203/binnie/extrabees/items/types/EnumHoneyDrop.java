// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.items.types;

import binnie.core.util.I18N;
import binnie.extrabees.modules.ModuleCore;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import forestry.api.recipes.RecipeManagers;
import binnie.extrabees.utils.Utils;
import net.minecraft.item.ItemStack;

public enum EnumHoneyDrop implements IEBEnumItem
{
    ENERGY(10242418, 14905713, ""), 
    ACID(4961601, 4841020, "acid"), 
    POISON(13698745, 16712674, "poison"), 
    APPLE(13062738, 13183530, "juice"), 
    CITRUS, 
    ICE(11462882, 9895925, "liquidnitrogen"), 
    MILK(14737632, 16777215, "milk"), 
    SEED(8176242, 12762791, "seedoil"), 
    ALCOHOL(14411853, 10872909, "short.mead"), 
    FRUIT, 
    VEGETABLE, 
    PUMPKIN, 
    MELON, 
    RED(13388876, 16711680, "for.honey"), 
    YELLOW(15066419, 16768256, "for.honey"), 
    BLUE(10072818, 8959, "for.honey"), 
    GREEN(6717235, 39168, "for.honey"), 
    BLACK(1644825, 5723991, "for.honey"), 
    WHITE(14079702, 16777215, "for.honey"), 
    BROWN(8349260, 6042895, "for.honey"), 
    ORANGE(15905331, 16751872, "for.honey"), 
    CYAN(5020082, 65509, "for.honey"), 
    PURPLE(11691749, 11403519, "for.honey"), 
    GRAY(5000268, 12237498, "for.honey"), 
    LIGHTBLUE(10072818, 40447, "for.honey"), 
    PINK(15905484, 16744671, "for.honey"), 
    LIMEGREEN(8375321, 65288, "for.honey"), 
    MAGENTA(15040472, 16711884, "for.honey"), 
    LIGHTGRAY(10066329, 13224393, "for.honey");
    
    private final int primaryColor;
    private final int secondaryColor;
    private final String liquidName;
    private ItemStack remnant;
    private boolean isActive;
    
    private EnumHoneyDrop() {
        this(16777215, 16777215, "");
        this.isActive = false;
    }
    
    private EnumHoneyDrop(final int primaryColor, final int secondaryColor, final String liquidName) {
        this.isActive = true;
        this.remnant = ItemStack.field_190927_a;
        this.primaryColor = primaryColor;
        this.secondaryColor = secondaryColor;
        this.liquidName = liquidName;
    }
    
    public static EnumHoneyDrop get(final ItemStack itemStack) {
        final int i = itemStack.func_77952_i();
        if (i >= 0 && i < values().length) {
            return values()[i];
        }
        return values()[0];
    }
    
    public void addRemnant(final ItemStack stack) {
        this.remnant = stack;
    }
    
    public void addRecipe() {
        final FluidStack liquid = Utils.getFluidFromName(this.getLiquidName(), 200);
        if (liquid != null) {
            RecipeManagers.squeezerManager.addRecipe(10, this.get(1), liquid, this.getRemnant(), 100);
        }
    }
    
    @Override
    public boolean isActive() {
        return FluidRegistry.isFluidRegistered(this.getLiquidName()) || this.isActive;
    }
    
    @Override
    public ItemStack get(final int amount) {
        return new ItemStack(ModuleCore.honeyDrop, amount, this.ordinal());
    }
    
    @Override
    public String getName(final ItemStack itemStack) {
        return I18N.localise("extrabees.item.honeydrop." + this.name().toLowerCase());
    }
    
    public int getSpriteColour(final int renderPass) {
        if (renderPass == 0) {
            return this.primaryColor;
        }
        if (renderPass == 1) {
            return this.secondaryColor;
        }
        return 16777215;
    }
    
    public String getLiquidName() {
        return this.liquidName;
    }
    
    public ItemStack getRemnant() {
        return this.remnant;
    }
}
