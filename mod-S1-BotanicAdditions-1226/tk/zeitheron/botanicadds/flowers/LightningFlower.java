// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.flowers;

import tk.zeitheron.botanicadds.init.LexiconBA;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.Entity;
import tk.zeitheron.botanicadds.flowers.base.Flower;
import tk.zeitheron.botanicadds.flowers.base.SubTilePassiveGen;

@Flower("lightning_flower")
public class LightningFlower extends SubTilePassiveGen
{
    public int cooldown;
    
    @Override
    public void generateMana() {
        if (this.cooldown > 0) {
            --this.cooldown;
        }
        if (this.getWorld().func_175727_C(this.getPos()) && this.getWorld().func_72911_I() && !this.supertile.func_145831_w().field_72995_K && this.cooldown <= 0 && this.mana < this.getMaxMana()) {
            for (int i = 0; i < this.getWorld().field_73007_j.size(); ++i) {
                final Entity e = this.getWorld().field_73007_j.get(i);
                if (e instanceof EntityLightningBolt && e.func_70011_f((double)this.getPos().func_177958_n(), (double)this.getPos().func_177956_o(), (double)this.getPos().func_177952_p()) < 128.0) {
                    final boolean cap = e.getEntityData().func_74767_n("BA_LightningFlower");
                    if (!cap) {
                        final Vec3d p = SubTilePassiveGen.getCenter(this.getWorld().func_180495_p(this.getPos()).func_185900_c((IBlockAccess)this.getWorld(), this.getPos())).func_72441_c((double)this.getPos().func_177958_n(), (double)this.getPos().func_177956_o(), (double)this.getPos().func_177952_p());
                        if (this.shouldSyncPassiveGeneration()) {
                            this.sync();
                        }
                        this.addMana(this.isOnSpecialSoil() ? 4000 : 2000);
                        this.cooldown = 1000;
                        e.func_70106_y();
                        final EntityLightningBolt ne = new EntityLightningBolt(this.getWorld(), p.field_72450_a, p.field_72448_b, p.field_72449_c, false);
                        this.getWorld().func_72942_c((Entity)ne);
                        ne.getEntityData().func_74757_a("BA_LightningFlower", true);
                        break;
                    }
                }
            }
            if (Math.random() <= 1.0E-4) {
                final Vec3d p2 = SubTilePassiveGen.getCenter(this.getWorld().func_180495_p(this.getPos()).func_185900_c((IBlockAccess)this.getWorld(), this.getPos())).func_72441_c((double)this.getPos().func_177958_n(), (double)this.getPos().func_177956_o(), (double)this.getPos().func_177952_p());
                this.getWorld().func_72942_c((Entity)new EntityLightningBolt(this.getWorld(), p2.field_72450_a, p2.field_72448_b, p2.field_72449_c, true));
            }
        }
    }
    
    public int getDelayBetweenPassiveGeneration() {
        return 1;
    }
    
    public int getValueForPassiveGeneration() {
        return 0;
    }
    
    public int getMaxMana() {
        return this.isOnSpecialSoil() ? 4000 : 2000;
    }
    
    public int getColor() {
        return 5496799;
    }
    
    public LexiconEntry getEntry() {
        return LexiconBA.lightning_flower;
    }
}
