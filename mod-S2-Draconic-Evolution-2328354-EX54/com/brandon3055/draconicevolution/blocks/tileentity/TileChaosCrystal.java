// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.tileentity;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.nbt.NBTTagCompound;
import com.brandon3055.draconicevolution.entity.EntityChaosImplosion;
import com.brandon3055.draconicevolution.DEConfig;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.util.SoundCategory;
import com.brandon3055.draconicevolution.lib.DESoundHandler;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import com.brandon3055.brandonscore.lib.datamanager.ManagedInt;
import com.brandon3055.brandonscore.lib.datamanager.ManagedLong;
import com.brandon3055.brandonscore.lib.datamanager.ManagedBool;
import net.minecraft.util.ITickable;
import com.brandon3055.brandonscore.blocks.TileBCBase;

public class TileChaosCrystal extends TileBCBase implements ITickable
{
    public int tick;
    public final ManagedBool guardianDefeated;
    private final ManagedLong posLock;
    private final ManagedInt dimLock;
    private int soundTimer;
    boolean validateOldHash;
    int oldhash;
    
    public TileChaosCrystal() {
        this.tick = 0;
        this.guardianDefeated = (ManagedBool)this.register("guardianDefeated", (IManagedData)new ManagedBool(false)).syncViaTile().saveToTile().trigerUpdate().finish();
        this.posLock = (ManagedLong)this.register("pos_lock", (IManagedData)new ManagedLong(-1L)).saveToTile().finish();
        this.dimLock = (ManagedInt)this.register("dim_lock", (IManagedData)new ManagedInt(1)).saveToTile().finish();
        this.validateOldHash = false;
        this.oldhash = 0;
    }
    
    public void func_73660_a() {
        ++this.tick;
        if (this.validateOldHash) {
            final int hash = (this.field_174879_c.toString() + String.valueOf(this.field_145850_b.field_73011_w.getDimension())).hashCode();
            if (hash == this.oldhash) {
                this.setLockPos();
            }
            else {
                this.field_145850_b.func_175698_g(this.field_174879_c);
            }
            this.validateOldHash = false;
        }
        if (this.tick > 1 && !this.field_145850_b.field_72995_K && this.hasBeenMoved()) {
            this.field_145850_b.func_175698_g(this.field_174879_c);
        }
        if (this.field_145850_b.field_72995_K && this.soundTimer-- <= 0) {
            this.soundTimer = 3600 + this.field_145850_b.field_73012_v.nextInt(1200);
            this.field_145850_b.func_184134_a(this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5, DESoundHandler.chaosChamberAmbient, SoundCategory.AMBIENT, 1.5f, this.field_145850_b.field_73012_v.nextFloat() * 0.4f + 0.8f, false);
        }
        if (!this.field_145850_b.field_72995_K && this.guardianDefeated.value && this.field_145850_b.field_73012_v.nextInt(50) == 0) {
            final int x = 5 - this.field_145850_b.field_73012_v.nextInt(11);
            final int z = 5 - this.field_145850_b.field_73012_v.nextInt(11);
            final EntityLightningBolt bolt = new EntityLightningBolt(this.field_145850_b, (double)(this.field_174879_c.func_177958_n() + x), (double)this.field_145850_b.func_175672_r(this.field_174879_c.func_177982_a(x, 0, z)).func_177956_o(), (double)(this.field_174879_c.func_177952_p() + z), false);
            bolt.field_70158_ak = true;
            this.field_145850_b.func_72942_c((Entity)bolt);
        }
    }
    
    public void detonate() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        if (DEConfig.disableChaosIslandExplosion || this.hasBeenMoved()) {
            this.field_145850_b.func_175698_g(this.field_174879_c);
        }
        else {
            final EntityChaosImplosion vortex = new EntityChaosImplosion(this.field_145850_b);
            vortex.func_70107_b(this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5);
            this.field_145850_b.func_72838_d((Entity)vortex);
        }
    }
    
    public void setDefeated() {
        this.guardianDefeated.value = true;
        super.update();
    }
    
    public void readExtraNBT(final NBTTagCompound compound) {
        super.readExtraNBT(compound);
        if (compound.func_74764_b("LocationHash")) {
            this.oldhash = compound.func_74762_e("LocationHash");
            this.validateOldHash = true;
        }
    }
    
    public void setLockPos() {
        this.posLock.value = this.field_174879_c.func_177986_g();
        this.dimLock.value = this.field_145850_b.field_73011_w.getDimension();
    }
    
    private boolean hasBeenMoved() {
        return this.posLock.value != this.field_174879_c.func_177986_g() || this.dimLock.value != this.field_145850_b.field_73011_w.getDimension();
    }
    
    public AxisAlignedBB getRenderBoundingBox() {
        return super.getRenderBoundingBox().func_72314_b(1.0, 3.0, 1.0);
    }
    
    public boolean saveToItem() {
        return false;
    }
}
