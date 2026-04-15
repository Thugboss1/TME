// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.tiles.jars;

import thaumcraft.api.aura.AuraHelper;
import com.zeitheron.hammercore.utils.WorldUtil;
import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.net.HCNet;
import net.minecraft.util.EnumParticleTypes;
import com.zeitheron.hammercore.utils.SoundUtil;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import thaumcraft.api.aspects.Aspect;
import com.zeitheron.thaumicadditions.tiles.TileAbstractJarFillable;

public class TileAdaminiteJar extends TileAbstractJarFillable
{
    private int time;
    
    public TileAdaminiteJar() {
        this.time = 0;
    }
    
    @Override
    public int getCapacity() {
        return 2000;
    }
    
    @Override
    public void func_73660_a() {
        super.func_73660_a();
        ++this.time;
        if (!this.field_145850_b.field_72995_K && this.time % 1000 == 0 && this.field_145850_b.field_73012_v.nextBoolean() && this.aspect == Aspect.FLUX && this.amount >= this.getCapacity() * 0.9) {
            SoundUtil.playSoundEffect(this.field_145850_b, SoundEvents.field_187539_bB.field_187506_b.toString(), this.field_174879_c, 4.0f, (1.0f + (this.field_145850_b.field_73012_v.nextFloat() - this.field_145850_b.field_73012_v.nextFloat()) * 0.2f) * 0.7f, SoundCategory.BLOCKS);
            HCNet.spawnParticle(this.field_145850_b, EnumParticleTypes.EXPLOSION_LARGE, this.func_174877_v().func_177958_n() + 0.5, this.func_174877_v().func_177956_o() + 0.5, this.func_174877_v().func_177952_p() + 0.5, 1.0, 0.0, 0.0, new int[0]);
            WorldUtil.spawnItemStack(this.field_145850_b, this.field_174879_c, new ItemStack(this.func_145838_q()));
            this.field_145850_b.func_175655_b(this.field_174879_c, false);
            AuraHelper.polluteAura(this.field_145850_b, this.field_174879_c, (float)this.amount, true);
        }
    }
}
