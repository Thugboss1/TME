// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block.subtile.functional;

import vazkii.botania.api.subtile.RadiusDescriptor;
import com.meteor.extrabotany.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import java.util.Iterator;
import java.util.List;
import com.meteor.extrabotany.common.item.equipment.tool.ItemNatureOrb;
import net.minecraft.potion.PotionEffect;
import com.meteor.extrabotany.common.brew.ModPotions;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.AxisAlignedBB;
import com.meteor.extrabotany.api.subtile.SubTileFunctionalNature;

public class SubTileMirrortunia extends SubTileFunctionalNature
{
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.redstoneSignal > 0) {
            return;
        }
        final float range = 13.0f;
        final AxisAlignedBB axis = new AxisAlignedBB((double)(this.getPos().func_177958_n() - range), (double)(this.getPos().func_177956_o() - range), (double)(this.getPos().func_177952_p() - range), (double)(this.getPos().func_177958_n() + range), (double)(this.getPos().func_177956_o() + range), (double)(this.getPos().func_177952_p() + range));
        final List<EntityPlayer> entities = this.getWorld().func_72872_a((Class)EntityPlayer.class, axis);
        for (final EntityPlayer player : entities) {
            if (this.mana >= 90 && this.ticksExisted % 50 == 0) {
                this.mana -= 90;
                if (this.isEnabled()) {
                    player.func_70690_d(new PotionEffect(ModPotions.reflect, 120, 4));
                }
                else {
                    player.func_70690_d(new PotionEffect(ModPotions.reflect, 120, 3));
                }
                ItemNatureOrb.clearPotions(player);
            }
        }
    }
    
    @Override
    public int getRate() {
        return 20;
    }
    
    @Override
    public boolean willConsume() {
        return true;
    }
    
    public int getColor() {
        return 4286945;
    }
    
    public int getMaxMana() {
        return 2000;
    }
    
    @Override
    public boolean acceptsRedstone() {
        return true;
    }
    
    public LexiconEntry getEntry() {
        return LexiconData.mirrortunia;
    }
    
    public RadiusDescriptor getRadius() {
        return (RadiusDescriptor)new RadiusDescriptor.Square(this.toBlockPos(), 13);
    }
}
