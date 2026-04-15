// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils.apihandlers.straw;

import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.buuz135.industrial.proxy.FluidsRegistry;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class EssenceStrawHandler extends StrawHandlerBase
{
    public EssenceStrawHandler() {
        super(FluidsRegistry.ESSENCE.getName());
        this.setRegistryName("essence");
    }
    
    @Override
    public void onDrink(final World world, final BlockPos pos, final FluidStack stack, final EntityPlayer player, final boolean fromFluidContainer) {
        world.func_72838_d((Entity)new EntityXPOrb(world, player.field_70165_t, player.field_70163_u, player.field_70161_v, world.field_73012_v.nextInt(10) + 8));
    }
}
