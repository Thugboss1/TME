// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.client.audio;

import net.minecraft.util.math.MathHelper;
import net.minecraft.util.SoundCategory;
import me.paulf.wings.server.sound.WingsSounds;
import me.paulf.wings.server.flight.Flight;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.audio.MovingSound;

public final class WingsSound extends MovingSound
{
    private final EntityPlayer player;
    private final Flight flight;
    
    public WingsSound(final EntityPlayer player, final Flight flight) {
        this(player, flight, true, 0, Math.nextAfter(0.0f, 1.0));
    }
    
    private WingsSound(final EntityPlayer player, final Flight flight, final boolean repeat, final int repeatDelay, final float volume) {
        super(WingsSounds.ITEM_WINGS_FLYING, SoundCategory.PLAYERS);
        this.player = player;
        this.flight = flight;
        this.field_147659_g = repeat;
        this.field_147665_h = repeatDelay;
        this.field_147662_b = volume;
    }
    
    public void func_73660_a() {
        if (this.player.field_70128_L) {
            this.field_147668_j = true;
        }
        else if (this.flight.getFlyingAmount(1.0f) > 0.0f) {
            this.field_147660_d = (float)this.player.field_70165_t;
            this.field_147661_e = (float)this.player.field_70163_u;
            this.field_147658_f = (float)this.player.field_70161_v;
            final float velocity = MathHelper.func_76133_a(this.player.field_70159_w * this.player.field_70159_w + this.player.field_70179_y * this.player.field_70179_y + this.player.field_70181_x * this.player.field_70181_x);
            if (velocity >= 0.01f) {
                final float halfVel = velocity * 0.5f;
                this.field_147662_b = MathHelper.func_76131_a(halfVel * halfVel, 0.0f, 1.0f);
            }
            else {
                this.field_147662_b = 0.0f;
            }
            final float cutoff = 0.8f;
            if (this.field_147662_b > 0.8f) {
                this.field_147663_c = 1.0f + (this.field_147662_b - 0.8f);
            }
            else {
                this.field_147663_c = 1.0f;
            }
        }
        else {
            this.field_147662_b = 0.0f;
        }
    }
}
