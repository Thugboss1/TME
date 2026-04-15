// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.entity;

import net.minecraft.util.EnumParticleTypes;
import javax.annotation.Nullable;
import net.minecraft.world.storage.loot.LootTableList;
import com.buuz135.industrial.proxy.CommonProxy;
import net.minecraft.util.ResourceLocation;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.item.Item;
import net.minecraft.world.World;
import net.minecraft.entity.monster.EntitySlime;

public class EntityPinkSlime extends EntitySlime
{
    public EntityPinkSlime(final World worldIn) {
        super(worldIn);
    }
    
    public boolean func_70601_bi() {
        return false;
    }
    
    protected EntityPinkSlime createInstance() {
        return new EntityPinkSlime(this.field_70170_p);
    }
    
    protected Item func_146068_u() {
        return (this.func_70809_q() == 1) ? ItemRegistry.pinkSlime : null;
    }
    
    @Nullable
    protected ResourceLocation func_184647_J() {
        return (this.func_70809_q() == 1) ? CommonProxy.PINK_SLIME_LOOT : LootTableList.field_186419_a;
    }
    
    protected EnumParticleTypes func_180487_n() {
        return EnumParticleTypes.END_ROD;
    }
}
