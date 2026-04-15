// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.jei.mob;

import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.monster.EntityEvoker;
import net.minecraft.entity.monster.EntityVindicator;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.monster.EntityGolem;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.monster.EntityWitch;
import net.minecraft.entity.passive.EntitySquid;
import java.util.Collection;
import javax.annotation.Nullable;
import jeresources.util.CollectionHelper;
import net.minecraft.entity.EntityLivingBase;
import jeresources.util.TranslationHelper;
import jeresources.util.Font;
import jeresources.config.Settings;
import jeresources.util.RenderHelper;
import net.minecraft.client.Minecraft;
import jeresources.api.drop.LootDrop;
import java.util.List;
import mezz.jei.api.ingredients.VanillaTypes;
import javax.annotation.Nonnull;
import mezz.jei.api.ingredients.IIngredients;
import jeresources.entry.MobEntry;
import net.minecraft.item.ItemStack;
import mezz.jei.api.gui.ITooltipCallback;
import mezz.jei.api.recipe.IRecipeWrapper;

public class MobWrapper implements IRecipeWrapper, ITooltipCallback<ItemStack>
{
    private final MobEntry mob;
    private float scale;
    private int offsetY;
    
    public MobWrapper(final MobEntry mob) {
        this.mob = mob;
        this.scale = this.getScale(mob.getEntity());
        this.offsetY = this.getOffsetY(mob.getEntity());
    }
    
    public void getIngredients(@Nonnull final IIngredients ingredients) {
        ingredients.setOutputs(VanillaTypes.ITEM, (List)this.mob.getDropsItemStacks());
    }
    
    public LootDrop[] getDrops() {
        return this.mob.getDrops();
    }
    
    public void drawInfo(@Nonnull final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        final EntityLivingBase entityLivingBase = this.mob.getEntity();
        RenderHelper.scissor(minecraft, 7, 43, 59, 79);
        this.scale = this.getScale(this.mob.getEntity());
        this.offsetY = this.getOffsetY(this.mob.getEntity());
        RenderHelper.renderEntity(37, 105 - this.offsetY, this.scale, (float)(38 - mouseX), (float)(70 - this.offsetY - mouseY), entityLivingBase);
        RenderHelper.stopScissor();
        String mobName = this.mob.getMobName();
        if (Settings.showDevData) {
            final String entityString = entityLivingBase.func_70022_Q();
            if (entityString != null) {
                mobName = mobName + " (" + entityString + ")";
            }
        }
        Font.normal.print(mobName, 7, 2);
        Font.normal.print((this.mob.getBiomes().length > 1) ? TranslationHelper.translateToLocal("jer.mob.biome") : (TranslationHelper.translateToLocal("jer.mob.spawn") + " " + this.mob.getBiomes()[0]), 7, 12);
        Font.normal.print(this.mob.getLightLevel(), 7, 22);
        Font.normal.print(TranslationHelper.translateToLocal("jer.mob.exp") + ": " + this.mob.getExp(), 7, 32);
    }
    
    @Nullable
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        if (this.mob.getBiomes().length > 1 && this.isOnBiome(mouseX, mouseY)) {
            return CollectionHelper.create(this.mob.getBiomes());
        }
        return null;
    }
    
    public void onTooltip(final int slotIndex, final boolean input, final ItemStack ingredient, final List<String> tooltip) {
        tooltip.add(this.mob.getDrops()[slotIndex].toString());
        final List<String> list = this.getToolTip(ingredient);
        if (list != null) {
            tooltip.addAll(list);
        }
    }
    
    public EntityLivingBase getMob() {
        return this.mob.getEntity();
    }
    
    public List<String> getToolTip(final ItemStack stack) {
        for (final LootDrop item : this.mob.getDrops()) {
            if (stack.func_77969_a(item.item)) {
                return item.getTooltipText();
            }
            if (item.canBeCooked() && stack.func_77969_a(item.smeltedItem)) {
                return item.getTooltipText(true);
            }
        }
        return null;
    }
    
    private boolean isOnBiome(final int mouseX, final int mouseY) {
        return 2 <= mouseX && mouseX < 165 && 12 <= mouseY && mouseY < 22;
    }
    
    private float getScale(final EntityLivingBase entityLivingBase) {
        final float width = entityLivingBase.field_70130_N;
        final float height = entityLivingBase.field_70131_O;
        if (width <= height) {
            if (height < 0.9) {
                return 50.0f;
            }
            if (height < 1.0f) {
                return 35.0f;
            }
            if (height < 1.8) {
                return 33.0f;
            }
            if (height < 2.0f) {
                return 32.0f;
            }
            if (height < 3.0f) {
                return 24.0f;
            }
            if (height < 4.0f) {
                return 20.0f;
            }
            return 10.0f;
        }
        else {
            if (width < 1.0f) {
                return 38.0f;
            }
            if (width < 2.0f) {
                return 27.0f;
            }
            if (width < 3.0f) {
                return 13.0f;
            }
            return 9.0f;
        }
    }
    
    private int getOffsetY(final EntityLivingBase entityLivingBase) {
        int offsetY = 0;
        if (entityLivingBase instanceof EntitySquid) {
            offsetY = 20;
        }
        else if (entityLivingBase instanceof EntityWitch) {
            offsetY = -10;
        }
        else if (entityLivingBase instanceof EntityGhast) {
            offsetY = 15;
        }
        else if (entityLivingBase instanceof EntityWither) {
            offsetY = -15;
        }
        else if (entityLivingBase instanceof EntityDragon) {
            offsetY = 15;
        }
        else if (entityLivingBase instanceof EntityEnderman) {
            offsetY = -10;
        }
        else if (entityLivingBase instanceof EntityGolem) {
            offsetY = -10;
        }
        else if (entityLivingBase instanceof EntityAnimal) {
            offsetY = -20;
        }
        else if (entityLivingBase instanceof EntityVillager) {
            offsetY = -15;
        }
        else if (entityLivingBase instanceof EntityVindicator) {
            offsetY = -15;
        }
        else if (entityLivingBase instanceof EntityEvoker) {
            offsetY = -10;
        }
        else if (entityLivingBase instanceof EntityBlaze) {
            offsetY = -10;
        }
        else if (entityLivingBase instanceof EntityCreeper) {
            offsetY = -15;
        }
        return offsetY;
    }
}
