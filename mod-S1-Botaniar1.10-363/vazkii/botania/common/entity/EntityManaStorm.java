// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.entity;

import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.item.ModItems;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;

public class EntityManaStorm extends Entity
{
    private static final String TAG_TIME = "time";
    private static final String TAG_BURSTS_FIRED = "burstsFired";
    private static final String TAG_DEATH_TIME = "deathTime";
    public static final int TOTAL_BURSTS = 250;
    public static final int DEATH_TIME = 200;
    public int liveTime;
    public int burstsFired;
    public int deathTime;
    
    public EntityManaStorm(final World world) {
        super(world);
    }
    
    protected void func_70088_a() {
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        ++this.liveTime;
        final int diffTime = Math.max(1, 30 - (int)(this.liveTime / 45.0f));
        if (this.burstsFired < 250 && this.liveTime % diffTime == 0) {
            if (!this.field_70170_p.field_72995_K) {
                this.spawnBurst();
            }
            ++this.burstsFired;
        }
        if (this.burstsFired >= 250) {
            ++this.deathTime;
            if (this.deathTime >= 200) {
                this.func_70106_y();
                this.field_70170_p.func_72885_a((Entity)this, this.field_70165_t, this.field_70163_u, this.field_70161_v, 8.0f, true, true);
            }
        }
    }
    
    private void spawnBurst() {
        final EntityManaBurst burst = new EntityManaBurst(this.field_70170_p);
        burst.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        final float motionModifier = 0.5f;
        burst.setColor(2162464);
        burst.setMana(120);
        burst.setStartingMana(340);
        burst.setMinManaLoss(50);
        burst.setManaLossPerTick(1.0f);
        burst.setGravity(0.0f);
        final ItemStack lens = new ItemStack(ModItems.lens, 1, 5000);
        burst.setSourceLens(lens);
        final Vector3 motion = new Vector3(Math.random() - 0.5, Math.random() - 0.5, Math.random() - 0.5).normalize().multiply(motionModifier);
        burst.setMotion(motion.x, motion.y, motion.z);
        this.field_70170_p.func_72838_d((Entity)burst);
    }
    
    protected void func_70037_a(@Nonnull final NBTTagCompound cmp) {
        this.liveTime = cmp.func_74762_e("time");
        this.burstsFired = cmp.func_74762_e("burstsFired");
        this.deathTime = cmp.func_74762_e("deathTime");
    }
    
    protected void func_70014_b(@Nonnull final NBTTagCompound cmp) {
        cmp.func_74768_a("time", this.liveTime);
        cmp.func_74768_a("burstsFired", this.burstsFired);
        cmp.func_74768_a("deathTime", this.deathTime);
    }
}
