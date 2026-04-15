// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils.apihandlers.straw;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class LavaStrawHandler extends StrawHandlerBase
{
    public LavaStrawHandler() {
        super("lava");
        this.setRegistryName("lava");
    }
    
    @Override
    public void onDrink(final World world, final BlockPos pos, final FluidStack stack, final EntityPlayer player, final boolean fromFluidContainer) {
        player.func_70097_a(DamageSource.field_76371_c, 7.0f);
        player.func_70015_d(30);
        final NBTTagCompound tag = player.getEntityData();
        tag.func_74772_a("lavaDrink", world.func_82737_E());
    }
}
