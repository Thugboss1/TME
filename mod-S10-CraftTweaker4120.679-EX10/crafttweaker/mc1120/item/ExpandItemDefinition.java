// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.item;

import crafttweaker.api.dispenser.IBlockSource;
import crafttweaker.api.dispenser.DispenserSound;
import crafttweaker.mc1120.dispenser.ShootingProjectileBehavior;
import crafttweaker.api.entity.IEntityDefinition;
import crafttweaker.mc1120.actions.ActionAddDispenserBehavior;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.dispenser.IDispenserSoundFunction;
import crafttweaker.api.dispenser.IDispenserBehavior;
import crafttweaker.mc1120.actions.ActionRemoveDispenserBehavior;
import crafttweaker.mc1120.CraftTweaker;
import net.minecraft.item.ItemFood;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenGetter;
import net.minecraft.item.ItemArrow;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.item.Item;
import crafttweaker.api.item.IItemDefinition;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.item.IItemDefinition")
@ZenRegister
public class ExpandItemDefinition
{
    private static Item getInternal(final IItemDefinition expanded) {
        return CraftTweakerMC.getItem(expanded);
    }
    
    @ZenGetter
    @ZenMethod
    public static boolean isArrow(final IItemDefinition item) {
        return item instanceof ItemArrow;
    }
    
    @ZenMethod
    public static void setAlwaysEdible(final IItemDefinition item) {
        final Item food = getInternal(item);
        if (food instanceof ItemFood) {
            ((ItemFood)food).func_77848_i();
        }
    }
    
    @ZenMethod
    public static void removeDispenserBehavior(final IItemDefinition item) {
        CraftTweaker.LATE_ACTIONS.add(new ActionRemoveDispenserBehavior(item));
    }
    
    @ZenMethod
    public static void addDispenserBehavior(final IItemDefinition item, final IDispenserBehavior behavior, @Optional final IDispenserSoundFunction soundFunction) {
        CraftTweaker.LATE_ACTIONS.add(new ActionAddDispenserBehavior(item, behavior, soundFunction));
    }
    
    @ZenMethod
    public static void addShootingProjectileDispenserBehavior(final IItemDefinition item, final IEntityDefinition projectile, @Optional(valueDouble = 6.0) final float inaccuracy, @Optional(valueDouble = 1.1) final float velocity) {
        addDispenserBehavior(item, new ShootingProjectileBehavior(projectile, inaccuracy, velocity), source -> DispenserSound.LAUNCH);
    }
}
