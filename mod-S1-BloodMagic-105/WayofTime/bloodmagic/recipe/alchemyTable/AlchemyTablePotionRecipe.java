// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.recipe.alchemyTable;

import net.minecraft.potion.PotionUtils;
import java.util.Iterator;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.potion.PotionEffect;
import net.minecraft.item.ItemStack;

public class AlchemyTablePotionRecipe extends AlchemyTableRecipe
{
    public static final ItemStack basePotionFlaskStack;
    public static final int temporaryMaximumEffectsOnThePotionFlaskYesThisIsALongFieldItIsJustSoIRemember = 3;
    protected PotionEffect baseEffect;
    protected double baseAddedImpurity;
    
    public AlchemyTablePotionRecipe(final int lpDrained, final int ticksRequired, final int tierRequired, final List<ItemStack> inputItems, final PotionEffect baseEffect) {
        super(AlchemyTablePotionRecipe.basePotionFlaskStack, lpDrained, ticksRequired, tierRequired, new Object[0]);
        this.baseAddedImpurity = 5.0;
        final ArrayList<Object> recipe = new ArrayList<Object>();
        recipe.addAll(inputItems);
        recipe.add(AlchemyTablePotionRecipe.basePotionFlaskStack);
        this.input = recipe;
        this.baseEffect = baseEffect;
    }
    
    public AlchemyTablePotionRecipe(final int lpDrained, final int ticksRequired, final int tierRequired, final ItemStack inputItem, final PotionEffect baseEffect) {
        this(lpDrained, ticksRequired, tierRequired, Collections.singletonList(inputItem), baseEffect);
    }
    
    @Override
    public ItemStack getRecipeOutput(final List<ItemStack> inputList) {
        int flaskLocation = -1;
        for (int x = 0; x < inputList.size(); ++x) {
            final ItemStack slot = inputList.get(x);
            if (slot != null) {
                final boolean match = slot.func_77973_b() == RegistrarBloodMagicItems.POTION_FLASK;
                if (match) {
                    flaskLocation = x;
                }
            }
        }
        if (flaskLocation != -1) {
            return this.getModifiedFlaskForInput(inputList.get(flaskLocation));
        }
        return this.getModifiedFlaskForInput(ItemStack.field_190927_a);
    }
    
    @Override
    public boolean matches(final List<ItemStack> checkedList, final World world, final BlockPos pos) {
        final ArrayList<Object> required = new ArrayList<Object>(this.input);
        for (final ItemStack slot : checkedList) {
            if (slot != null) {
                boolean inRecipe = false;
                for (final Object aRequired : required) {
                    boolean match = false;
                    final Object next = aRequired;
                    if (next instanceof ItemStack) {
                        match = OreDictionary.itemMatches((ItemStack)next, slot, false);
                    }
                    else if (next instanceof List) {
                        for (Iterator<ItemStack> itr = ((List)next).iterator(); itr.hasNext() && !match; match = OreDictionary.itemMatches((ItemStack)itr.next(), slot, false)) {}
                    }
                    if (match) {
                        if (next instanceof ItemStack && ((ItemStack)next).func_77973_b() == RegistrarBloodMagicItems.POTION_FLASK && !this.isPotionFlaskValidInput(slot)) {
                            break;
                        }
                        inRecipe = true;
                        required.remove(next);
                        break;
                    }
                }
                if (!inRecipe) {
                    return false;
                }
                continue;
            }
        }
        return required.isEmpty();
    }
    
    public boolean isPotionFlaskValidInput(final ItemStack stack) {
        final List<PotionEffect> effectList = PotionUtils.func_185189_a(stack);
        if (effectList.size() >= 3) {
            return false;
        }
        for (final PotionEffect eff : effectList) {
            if (eff.func_188419_a() == this.baseEffect.func_188419_a()) {
                return false;
            }
        }
        return true;
    }
    
    public ItemStack getModifiedFlaskForInput(final ItemStack inputStack) {
        if (inputStack.func_190926_b()) {
            final ItemStack outputStack = new ItemStack(RegistrarBloodMagicItems.POTION_FLASK);
            final List<PotionEffect> effectList = new ArrayList<PotionEffect>();
            effectList.add(this.baseEffect);
            PotionUtils.func_185184_a(outputStack, (Collection)effectList);
            return outputStack;
        }
        final ItemStack outputStack = inputStack.func_77946_l();
        final List<PotionEffect> effectList = PotionUtils.func_185189_a(outputStack);
        effectList.add(this.baseEffect);
        PotionUtils.func_185184_a(outputStack, (Collection)effectList);
        return outputStack;
    }
    
    static {
        basePotionFlaskStack = new ItemStack(RegistrarBloodMagicItems.POTION_FLASK, 1, 32767);
    }
}
