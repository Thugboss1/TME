// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils.apihandlers.straw;

import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.potion.PotionEffect;
import net.minecraftforge.fluids.Fluid;
import java.util.ArrayList;
import net.minecraft.potion.Potion;
import com.buuz135.industrial.utils.Triple;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class PotionStrawHandler extends StrawHandlerBase
{
    private List<Triple<Potion, Integer, Integer>> potions;
    
    public PotionStrawHandler(final String fluidName) {
        super(fluidName);
        this.potions = new ArrayList<Triple<Potion, Integer, Integer>>();
    }
    
    public PotionStrawHandler(final Fluid fluid) {
        super(fluid.getName());
        this.potions = new ArrayList<Triple<Potion, Integer, Integer>>();
    }
    
    public PotionStrawHandler addPotion(final PotionEffect effect) {
        return this.addPotion(effect.func_188419_a(), effect.func_76459_b(), effect.func_76458_c());
    }
    
    public PotionStrawHandler addPotion(final Potion potion, final Integer duration, final Integer amplifier) {
        this.potions.add(new Triple<Potion, Integer, Integer>(potion, duration, amplifier));
        return this;
    }
    
    @Override
    public void onDrink(final World world, final BlockPos pos, final FluidStack stack, final EntityPlayer player, final boolean fromFluidContainer) {
        for (final Triple<Potion, Integer, Integer> triple : this.potions) {
            player.func_70690_d(new PotionEffect((Potion)triple.getA(), (int)triple.getB(), (int)triple.getC()));
        }
    }
}
