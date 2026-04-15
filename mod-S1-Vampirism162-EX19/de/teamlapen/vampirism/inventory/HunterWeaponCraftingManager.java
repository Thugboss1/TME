// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.inventory;

import net.minecraft.util.NonNullList;
import java.util.Iterator;
import de.teamlapen.vampirism.util.Helper;
import de.teamlapen.vampirism.api.entity.player.hunter.IHunterPlayer;
import de.teamlapen.vampirism.api.entity.player.skills.ISkillHandler;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import javax.annotation.Nullable;
import java.util.Map;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import com.google.common.collect.Maps;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import com.google.common.collect.Lists;
import de.teamlapen.vampirism.api.items.IHunterWeaponRecipe;
import java.util.List;
import de.teamlapen.vampirism.api.items.IHunterWeaponCraftingManager;

public class HunterWeaponCraftingManager implements IHunterWeaponCraftingManager
{
    private static final String TAG = "HWCraftingManager";
    private static final HunterWeaponCraftingManager INSTANCE;
    private final List<IHunterWeaponRecipe> recipes;
    
    public HunterWeaponCraftingManager() {
        this.recipes = Lists.newLinkedList();
    }
    
    public static HunterWeaponCraftingManager getInstance() {
        return HunterWeaponCraftingManager.INSTANCE;
    }
    
    @Override
    public IHunterWeaponRecipe addRecipe(@Nonnull final ItemStack output, final int reqLevel, @Nonnull final ISkill[] reqSkills, final int reqLava, final Object... recipeComponents) {
        String s = "";
        int i = 0;
        int j = 0;
        int k = 0;
        if (recipeComponents[i] instanceof String[]) {
            final String[] astring = (String[])recipeComponents[i++];
            for (int l = 0; l < astring.length; ++l) {
                final String s2 = astring[l];
                ++k;
                j = s2.length();
                s += s2;
            }
        }
        else {
            while (recipeComponents[i] instanceof String) {
                final String s3 = (String)recipeComponents[i++];
                ++k;
                j = s3.length();
                s += s3;
            }
        }
        final Map<Character, ItemStack> map = Maps.newHashMap();
        while (i < recipeComponents.length) {
            final Character character = (Character)recipeComponents[i];
            ItemStack itemstack = ItemStack.field_190927_a;
            if (recipeComponents[i + 1] instanceof Item) {
                itemstack = new ItemStack((Item)recipeComponents[i + 1]);
            }
            else if (recipeComponents[i + 1] instanceof Block) {
                itemstack = new ItemStack((Block)recipeComponents[i + 1], 1, 32767);
            }
            else if (recipeComponents[i + 1] instanceof ItemStack) {
                itemstack = (ItemStack)recipeComponents[i + 1];
            }
            else {
                VampirismMod.log.e("HWCraftingManager", "Cannot add %s to recipe as %s since it is not supported", recipeComponents[i + 1], character);
            }
            map.put(character, itemstack);
            i += 2;
        }
        final ItemStack[] aitemstack = new ItemStack[j * k];
        for (int i2 = 0; i2 < j * k; ++i2) {
            final char c0 = s.charAt(i2);
            if (map.containsKey(c0)) {
                aitemstack[i2] = map.get(c0).func_77946_l();
            }
            else {
                aitemstack[i2] = ItemStack.field_190927_a;
            }
        }
        final ShapedHunterWeaponRecipe recipe = new ShapedHunterWeaponRecipe(j, k, aitemstack, output, reqLevel, reqSkills, reqLava);
        this.recipes.add(recipe);
        return recipe;
    }
    
    @Override
    public IHunterWeaponRecipe addRecipe(@Nonnull final ItemStack output, final int reqLevel, @Nullable final ISkill reqSkill, final int reqLava, final Object... recipeComponents) {
        ISkill[] reqSkills;
        if (reqSkill == null) {
            reqSkills = new ISkill[0];
        }
        else {
            reqSkills = new ISkill[] { reqSkill };
        }
        return this.addRecipe(output, reqLevel, reqSkills, reqLava, recipeComponents);
    }
    
    @Override
    public void addRecipe(final IHunterWeaponRecipe recipe) {
        this.recipes.add(recipe);
    }
    
    @Override
    public IHunterWeaponRecipe addShapelessRecipe(@Nonnull final ItemStack output, final int reqLevel, @Nullable final ISkill reqSkill, final int reqLava, final Object... recipeComponents) {
        ISkill[] reqSkills;
        if (reqSkill == null) {
            reqSkills = new ISkill[0];
        }
        else {
            reqSkills = new ISkill[] { reqSkill };
        }
        return this.addShapelessRecipe(output, reqLevel, reqSkills, reqLava, recipeComponents);
    }
    
    @Override
    public IHunterWeaponRecipe addShapelessRecipe(@Nonnull final ItemStack output, final int reqLevel, @Nonnull final ISkill[] reqSkills, final int reqLava, final Object... recipeComponents) {
        final List<ItemStack> list = Lists.newArrayList();
        for (final Object object : recipeComponents) {
            if (object instanceof ItemStack) {
                list.add(((ItemStack)object).func_77946_l());
            }
            else if (object instanceof Item) {
                list.add(new ItemStack((Item)object));
            }
            else {
                if (!(object instanceof Block)) {
                    throw new IllegalArgumentException("Invalid shapeless recipe: unknown type " + object.getClass().getName() + "!");
                }
                list.add(new ItemStack((Block)object));
            }
        }
        final IHunterWeaponRecipe recipe = new ShapelessHunterWeaponRecipe(list, output, reqLevel, reqSkills, reqLava);
        this.recipes.add(recipe);
        return recipe;
    }
    
    @Nullable
    @Override
    public IHunterWeaponRecipe findMatchingRecipe(final InventoryCrafting craftMatrix, final World world, final int playerLevel, final ISkillHandler<IHunterPlayer> skillHandler, final int lava) {
        for (final IHunterWeaponRecipe iRecipe : this.recipes) {
            if (iRecipe.matches(craftMatrix, world) && playerLevel >= iRecipe.getMinHunterLevel() && lava >= iRecipe.getRequiredLavaUnits() && Helper.areSkillsEnabled(skillHandler, iRecipe.getRequiredSkills())) {
                return iRecipe;
            }
        }
        return null;
    }
    
    @Nonnull
    @Override
    public ItemStack findMatchingRecipeResult(final InventoryCrafting craftMatrix, final World world, final int playerLevel, final ISkillHandler<IHunterPlayer> skillHandler, final int lava) {
        final IHunterWeaponRecipe recipe = this.findMatchingRecipe(craftMatrix, world, playerLevel, skillHandler, lava);
        return (recipe == null) ? ItemStack.field_190927_a : recipe.getCraftingResult(craftMatrix);
    }
    
    public List<IHunterWeaponRecipe> getRecipes() {
        return this.recipes;
    }
    
    @Override
    public NonNullList<ItemStack> getRemainingItems(final InventoryCrafting craftMatrix, final World world, final int playerLevel, final ISkillHandler<IHunterPlayer> skillHandler, final int lava) {
        final IHunterWeaponRecipe recipe = this.findMatchingRecipe(craftMatrix, world, playerLevel, skillHandler, lava);
        if (recipe != null) {
            return recipe.getRemainingItems(craftMatrix);
        }
        final NonNullList<ItemStack> remaining = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        for (int i = 0; i < craftMatrix.func_70302_i_(); ++i) {
            final ItemStack stack = craftMatrix.func_70301_a(i);
            if (!stack.func_190926_b()) {
                remaining.add((Object)stack);
            }
        }
        return remaining;
    }
    
    static {
        INSTANCE = new HunterWeaponCraftingManager();
    }
}
