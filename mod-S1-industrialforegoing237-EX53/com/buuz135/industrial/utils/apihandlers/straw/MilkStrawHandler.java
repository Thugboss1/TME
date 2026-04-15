// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils.apihandlers.straw;

import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.buuz135.industrial.proxy.FluidsRegistry;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class MilkStrawHandler extends StrawHandlerBase
{
    public MilkStrawHandler() {
        super(FluidsRegistry.MILK.getName());
        this.setRegistryName("milk");
    }
    
    @Override
    public void onDrink(final World world, final BlockPos pos, final FluidStack stack, final EntityPlayer player, final boolean fromFluidContainer) {
        player.curePotionEffects(new ItemStack(Items.field_151117_aB));
    }
}
