// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.api.subtile;

import vazkii.botania.common.Botania;
import com.meteor.extrabotany.api.item.INatureOrb;
import com.meteor.extrabotany.common.block.tile.TilePedestal;
import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.api.subtile.SubTileFunctional;

public class SubTileFunctionalNature extends SubTileFunctional
{
    private static final String TAG_ENABLED = "enabled";
    public boolean enabled;
    protected int range;
    
    public SubTileFunctionalNature() {
        this.enabled = false;
        this.range = 7;
    }
    
    public void writeToPacketNBT(final NBTTagCompound cmp) {
        super.writeToPacketNBT(cmp);
        cmp.func_74757_a("enabled", this.enabled);
    }
    
    public void readFromPacketNBT(final NBTTagCompound cmp) {
        super.readFromPacketNBT(cmp);
        this.enabled = cmp.func_74767_n("enabled");
    }
    
    public boolean acceptsRedstone() {
        return true;
    }
    
    public void onUpdate() {
        super.onUpdate();
        this.enabled = false;
        for (int x = -this.range; x < this.range; ++x) {
            for (int z = -this.range; z < this.range; ++z) {
                if (this.supertile.func_145831_w().func_175625_s(this.getPos().func_177982_a(x, 0, z)) instanceof TilePedestal) {
                    final TilePedestal te = (TilePedestal)this.supertile.func_145831_w().func_175625_s(this.getPos().func_177982_a(x, 0, z));
                    if (te.getItem().func_77973_b() instanceof INatureOrb) {
                        final INatureOrb o = (INatureOrb)te.getItem().func_77973_b();
                        if (o.getXP(te.getItem()) >= this.getRate()) {
                            this.enabled = true;
                            Botania.proxy.sparkleFX((double)(te.func_174877_v().func_177958_n() + 0.5f), (double)(te.func_174877_v().func_177956_o() + 1.8f), (double)(te.func_174877_v().func_177952_p() + 0.5f), 0.08f, 1.0f, 0.08f, 1.0f, 10);
                            if (this.willConsume() && this.ticksExisted % 20 == 0) {
                                o.addXP(te.getItem(), -this.getRate());
                                break;
                            }
                            break;
                        }
                    }
                }
            }
        }
        if (this.isEnabled()) {
            Botania.proxy.sparkleFX((double)(this.getPos().func_177958_n() + 0.5f), (double)(this.getPos().func_177956_o() + 1.2f), (double)(this.getPos().func_177952_p() + 0.5f), 0.08f, 1.0f, 0.08f, 1.0f, 10);
        }
    }
    
    public boolean isEnabled() {
        return this.enabled && this.redstoneSignal == 0;
    }
    
    public int getRate() {
        return 0;
    }
    
    public boolean willConsume() {
        return false;
    }
}
