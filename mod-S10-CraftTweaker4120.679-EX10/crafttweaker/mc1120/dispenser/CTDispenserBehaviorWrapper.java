// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.dispenser;

import crafttweaker.api.dispenser.DispenserSound;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.item.ItemStack;
import net.minecraft.dispenser.IBlockSource;
import crafttweaker.api.dispenser.IDispenserSoundFunction;
import crafttweaker.api.dispenser.IDispenserBehavior;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;

public class CTDispenserBehaviorWrapper extends BehaviorDefaultDispenseItem
{
    private final IDispenserBehavior dispenserBehavior;
    private final IDispenserSoundFunction dispenserSoundFunction;
    
    public CTDispenserBehaviorWrapper(final IDispenserBehavior dispenserBehavior, final IDispenserSoundFunction dispenserSoundFunction) {
        this.dispenserBehavior = dispenserBehavior;
        this.dispenserSoundFunction = dispenserSoundFunction;
    }
    
    protected ItemStack func_82487_b(final IBlockSource source, final ItemStack stack) {
        return CraftTweakerMC.getItemStack(this.dispenserBehavior.apply(CraftTweakerMC.getBlockSource(source), CraftTweakerMC.getIItemStack(stack)).mutable());
    }
    
    protected void func_82485_a(final IBlockSource source) {
        final DispenserSound sound = (this.dispenserSoundFunction == null) ? DispenserSound.DISPENSE : this.dispenserSoundFunction.apply(CraftTweakerMC.getBlockSource(source));
        source.func_82618_k().func_175718_b(sound.getSoundType(), source.func_180699_d(), 0);
    }
}
