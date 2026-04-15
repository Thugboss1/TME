// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.lens;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.init.Items;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityFireworkRocket;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.projectile.EntityThrowable;
import vazkii.botania.api.internal.IManaBurst;

public class LensFirework extends Lens
{
    @Override
    public boolean collideBurst(final IManaBurst burst, final EntityThrowable entity, final RayTraceResult pos, final boolean isManaBlock, boolean dead, final ItemStack stack) {
        if (!entity.field_70170_p.field_72995_K && !burst.isFake()) {
            final BlockPos coords = burst.getBurstSourceBlockPos();
            if (pos.field_72308_g == null && !isManaBlock && (pos.func_178782_a() == null || !pos.func_178782_a().equals((Object)coords))) {
                final ItemStack fireworkStack = this.generateFirework(burst.getColor());
                final EntityFireworkRocket rocket = new EntityFireworkRocket(entity.field_70170_p, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, fireworkStack);
                entity.field_70170_p.func_72838_d((Entity)rocket);
            }
        }
        else {
            dead = false;
        }
        return dead;
    }
    
    public ItemStack generateFirework(final int color) {
        final ItemStack stack = new ItemStack(Items.field_151152_bP);
        final NBTTagCompound explosion = new NBTTagCompound();
        explosion.func_74783_a("Colors", new int[] { color });
        int type = 1;
        final double rand = Math.random();
        if (rand > 0.25) {
            if (rand > 0.9) {
                type = 2;
            }
            else {
                type = 0;
            }
        }
        explosion.func_74768_a("Type", type);
        if (Math.random() < 0.05) {
            if (Math.random() < 0.5) {
                explosion.func_74757_a("Flicker", true);
            }
            else {
                explosion.func_74757_a("Trail", true);
            }
        }
        ItemNBTHelper.setCompound(stack, "Explosion", explosion);
        final NBTTagCompound fireworks = new NBTTagCompound();
        fireworks.func_74768_a("Flight", (int)(Math.random() * 3.0 + 2.0));
        final NBTTagList explosions = new NBTTagList();
        explosions.func_74742_a((NBTBase)explosion);
        fireworks.func_74782_a("Explosions", (NBTBase)explosions);
        ItemNBTHelper.setCompound(stack, "Fireworks", fireworks);
        return stack;
    }
}
