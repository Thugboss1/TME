// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.functional;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.RadiusDescriptor;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.passive.EntityOcelot;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAIAvoidEntity;
import java.util.Collection;
import net.minecraft.entity.ai.EntityAITasks;
import java.util.ArrayList;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.EntityLiving;
import vazkii.botania.api.subtile.SubTileFunctional;

public class SubTileTigerseye extends SubTileFunctional
{
    private static final int RANGE = 10;
    private static final int RANGE_Y = 4;
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.supertile.func_145831_w().field_72995_K) {
            return;
        }
        final int cost = 70;
        boolean shouldAfffect = this.mana >= 70;
        final List<EntityLiving> entities = this.supertile.func_145831_w().func_72872_a((Class)EntityLiving.class, new AxisAlignedBB(this.supertile.func_174877_v().func_177982_a(-10, -4, -10), this.supertile.func_174877_v().func_177982_a(11, 5, 11)));
        for (final EntityLiving entity : entities) {
            final List<EntityAITasks.EntityAITaskEntry> entries = new ArrayList<EntityAITasks.EntityAITaskEntry>(entity.field_70714_bg.field_75782_a);
            entries.addAll(entity.field_70715_bh.field_75782_a);
            boolean avoidsOcelots = false;
            if (shouldAfffect) {
                for (final EntityAITasks.EntityAITaskEntry entry : entries) {
                    if (entry.field_75733_a instanceof EntityAIAvoidEntity) {
                        avoidsOcelots = (this.messWithRunAwayAI((EntityAIAvoidEntity)entry.field_75733_a) || avoidsOcelots);
                    }
                    if (entry.field_75733_a instanceof EntityAINearestAttackableTarget) {
                        this.messWithGetTargetAI((EntityAINearestAttackableTarget)entry.field_75733_a);
                    }
                }
            }
            if (entity instanceof EntityCreeper) {
                ((EntityCreeper)entity).field_70833_d = 2;
                entity.func_70624_b((EntityLivingBase)null);
            }
            if (avoidsOcelots) {
                this.mana -= 70;
                this.sync();
                shouldAfffect = false;
            }
        }
    }
    
    private boolean messWithRunAwayAI(final EntityAIAvoidEntity aiEntry) {
        if (aiEntry.field_181064_i == EntityOcelot.class) {
            aiEntry.field_181064_i = EntityPlayer.class;
            return true;
        }
        return false;
    }
    
    private void messWithGetTargetAI(final EntityAINearestAttackableTarget aiEntry) {
        if (aiEntry.field_75307_b == EntityPlayer.class) {
            aiEntry.field_75307_b = EntityEnderCrystal.class;
        }
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Square(this.toBlockPos(), 10);
    }
    
    @Override
    public int getColor() {
        return 11642392;
    }
    
    @Override
    public int getMaxMana() {
        return 1000;
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.tigerseye;
    }
}
