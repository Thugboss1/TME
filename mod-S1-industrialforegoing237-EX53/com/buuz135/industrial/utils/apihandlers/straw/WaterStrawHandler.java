// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils.apihandlers.straw;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class WaterStrawHandler extends StrawHandlerBase
{
    public WaterStrawHandler() {
        super("water");
        this.setRegistryName("water");
    }
    
    @Override
    public void onDrink(final World world, final BlockPos pos, final FluidStack stack, final EntityPlayer player, final boolean fromFluidContainer) {
        player.func_70066_B();
        final NBTTagCompound tag = player.getEntityData();
        if (tag.func_74764_b("lavaDrink") && world.func_82737_E() - tag.func_74763_f("lavaDrink") < 120L) {
            player.func_70099_a(new ItemStack(Blocks.field_150343_Z), player.func_70047_e());
            tag.func_74772_a("lavaDrink", 0L);
            world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187739_dZ, SoundCategory.PLAYERS, 1.5f, world.field_73012_v.nextFloat() * 0.1f + 0.9f);
        }
    }
}
