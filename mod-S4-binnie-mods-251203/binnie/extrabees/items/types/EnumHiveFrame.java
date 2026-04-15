// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.items.types;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import binnie.core.util.I18N;
import binnie.extrabees.utils.EnumBeeBooleanModifier;
import javax.annotation.Nullable;
import binnie.extrabees.utils.EnumBeeModifier;
import forestry.api.apiculture.IBeeGenome;
import forestry.api.apiculture.IBee;
import forestry.api.apiculture.IBeeHousing;
import binnie.core.Mods;
import net.minecraft.item.ItemStack;
import binnie.core.util.RecipeUtil;
import binnie.extrabees.items.ItemHiveFrame;
import binnie.extrabees.utils.BeeModifierLogic;
import net.minecraft.item.Item;
import forestry.api.apiculture.IBeeModifier;
import forestry.api.apiculture.IHiveFrame;

public enum EnumHiveFrame implements IHiveFrame, IBeeModifier
{
    COCOA {
        @Override
        protected void init(final RecipeUtil recipeUtil, final ItemStack impregnatedFrame) {
            this.logic.setModifier(EnumBeeModifier.LIFESPAN, 0.75f, 0.25f);
            this.logic.setModifier(EnumBeeModifier.PRODUCTION, 1.5f, 5.0f);
            recipeUtil.addRecipe("cocoa_frame", new ItemStack(EnumHiveFrame.COCOA.item), " c ", "cFc", " c ", 'F', impregnatedFrame, 'c', new ItemStack(Items.field_151100_aR, 1, 3));
        }
    }, 
    CAGE {
        @Override
        protected void init(final RecipeUtil recipeUtil, final ItemStack impregnatedFrame) {
            this.logic.setModifier(EnumBeeModifier.TERRITORY, 0.5f, 0.1f);
            this.logic.setModifier(EnumBeeModifier.LIFESPAN, 0.75f, 0.5f);
            this.logic.setModifier(EnumBeeModifier.PRODUCTION, 0.75f, 0.5f);
            recipeUtil.addShapelessRecipe("cage_frame", new ItemStack(EnumHiveFrame.CAGE.item), impregnatedFrame, Blocks.field_150411_aY);
        }
    }, 
    SOUL(80) {
        @Override
        protected void init(final RecipeUtil recipeUtil, final ItemStack impregnatedFrame) {
            this.logic.setModifier(EnumBeeModifier.MUTATION, 1.5f, 5.0f);
            this.logic.setModifier(EnumBeeModifier.LIFESPAN, 0.75f, 0.5f);
            this.logic.setModifier(EnumBeeModifier.PRODUCTION, 0.25f, 0.1f);
            recipeUtil.addShapelessRecipe("soul_frame", new ItemStack(EnumHiveFrame.SOUL.item), impregnatedFrame, Blocks.field_150425_aM);
        }
    }, 
    CLAY {
        @Override
        protected void init(final RecipeUtil recipeUtil, final ItemStack impregnatedFrame) {
            this.logic.setModifier(EnumBeeModifier.LIFESPAN, 1.5f, 5.0f);
            this.logic.setModifier(EnumBeeModifier.MUTATION, 0.5f, 0.2f);
            this.logic.setModifier(EnumBeeModifier.PRODUCTION, 0.75f, 0.2f);
            recipeUtil.addRecipe("clay_frame", new ItemStack(EnumHiveFrame.CLAY.item), " c ", "cFc", " c ", 'F', impregnatedFrame, 'c', Items.field_151119_aD);
        }
    }, 
    DEBUG {
        @Override
        protected void init(final RecipeUtil recipeUtil, final ItemStack impregnatedFrame) {
            this.logic.setModifier(EnumBeeModifier.LIFESPAN, 1.0E-4f, 1.0E-4f);
        }
    };
    
    private final Item item;
    private final int maxDamage;
    protected final BeeModifierLogic logic;
    
    private EnumHiveFrame() {
        this(240);
    }
    
    private EnumHiveFrame(final int maxDamage) {
        this.maxDamage = maxDamage;
        this.logic = new BeeModifierLogic();
        this.item = (Item)new ItemHiveFrame(this).setRegistryName("hive_frame." + this.name().toLowerCase());
    }
    
    protected void init(final RecipeUtil recipeUtil, final ItemStack impregnatedFrame) {
    }
    
    public static void init() {
        final RecipeUtil recipeUtil = new RecipeUtil("extrabees");
        final ItemStack impregnatedFrame = Mods.Forestry.stack("frame_impregnated");
        for (final EnumHiveFrame frame : values()) {
            frame.init(recipeUtil, impregnatedFrame);
        }
    }
    
    public int getMaxDamage() {
        return this.maxDamage;
    }
    
    public ItemStack frameUsed(final IBeeHousing house, final ItemStack frame, final IBee queen, final int wear) {
        frame.func_77964_b(frame.func_77952_i() + wear);
        if (frame.func_77952_i() >= frame.func_77958_k()) {
            return ItemStack.field_190927_a;
        }
        return frame;
    }
    
    public float getTerritoryModifier(final IBeeGenome genome, final float currentModifier) {
        return this.logic.getModifier(EnumBeeModifier.TERRITORY, currentModifier);
    }
    
    public float getMutationModifier(final IBeeGenome genome, final IBeeGenome mate, final float currentModifier) {
        return this.logic.getModifier(EnumBeeModifier.MUTATION, currentModifier);
    }
    
    public float getLifespanModifier(final IBeeGenome genome, @Nullable final IBeeGenome mate, final float currentModifier) {
        return this.logic.getModifier(EnumBeeModifier.LIFESPAN, currentModifier);
    }
    
    public float getProductionModifier(final IBeeGenome genome, final float currentModifier) {
        return this.logic.getModifier(EnumBeeModifier.PRODUCTION, currentModifier);
    }
    
    public float getFloweringModifier(final IBeeGenome genome, final float currentModifier) {
        return this.logic.getModifier(EnumBeeModifier.FLOWERING, currentModifier);
    }
    
    public float getGeneticDecay(final IBeeGenome genome, final float currentModifier) {
        return this.logic.getModifier(EnumBeeModifier.GENETIC_DECAY, currentModifier);
    }
    
    public boolean isSealed() {
        return this.logic.getModifier(EnumBeeBooleanModifier.SEALED);
    }
    
    public boolean isSelfLighted() {
        return this.logic.getModifier(EnumBeeBooleanModifier.SELF_LIGHTED);
    }
    
    public boolean isSunlightSimulated() {
        return this.logic.getModifier(EnumBeeBooleanModifier.SUNLIGHT_STIMULATED);
    }
    
    public boolean isHellish() {
        return this.logic.getModifier(EnumBeeBooleanModifier.HELLISH);
    }
    
    public String getName() {
        return I18N.localise("extrabees.item.frame." + this.toString().toLowerCase() + ".name");
    }
    
    public IBeeModifier getBeeModifier() {
        return (IBeeModifier)this;
    }
    
    public Item getItem() {
        return this.item;
    }
    
    @SideOnly(Side.CLIENT)
    public void addInformation(final ItemStack stack, final List<String> tooltip, final ITooltipFlag flagIn) {
        this.logic.addInformation(stack, tooltip, flagIn);
    }
}
