// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.entity;

import net.minecraft.util.SoundCategory;
import cofh.thermaldynamics.init.TDSounds;
import net.minecraft.client.audio.MovingSound;

public class SoundWoosh extends MovingSound
{
    private final EntityTransport transport;
    
    protected SoundWoosh(final EntityTransport transport) {
        super(TDSounds.ductTransportWoosh, SoundCategory.NEUTRAL);
        this.transport = transport;
        this.field_147659_g = true;
        this.field_147665_h = 0;
        this.field_147662_b = 1.0E-4f;
    }
    
    public void func_73660_a() {
        if (this.transport == null || this.transport.field_70128_L) {
            if (this.field_147662_b > 0.0f) {
                this.field_147662_b -= 0.25f;
            }
            else {
                this.field_147668_j = true;
            }
        }
        else {
            if (this.transport.pause > 0) {
                if (this.field_147662_b > 0.0f) {
                    this.field_147662_b -= 0.25f;
                }
                else {
                    this.field_147662_b = 0.0f;
                }
            }
            else if (this.field_147662_b < 0.5) {
                this.field_147662_b += 0.0625f;
            }
            else {
                this.field_147662_b = 0.5f;
            }
            this.field_147660_d = (float)this.transport.field_70165_t;
            this.field_147661_e = (float)this.transport.field_70163_u;
            this.field_147658_f = (float)this.transport.field_70161_v;
        }
    }
}
