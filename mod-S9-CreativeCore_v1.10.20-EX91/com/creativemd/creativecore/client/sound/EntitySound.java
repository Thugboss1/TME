// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.client.sound;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.Vec3d;
import com.creativemd.creativecore.common.utils.mc.TickUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.audio.MovingSound;

@SideOnly(Side.CLIENT)
public class EntitySound extends MovingSound
{
    public Entity entity;
    
    public EntitySound(final SoundEvent soundIn, final Entity entity, final float volume, final float pitch, final SoundCategory categoryIn) {
        super(soundIn, categoryIn);
        this.entity = entity;
        this.field_147662_b = volume;
        this.field_147663_c = pitch;
    }
    
    public void func_73660_a() {
        final Entity view = Minecraft.func_71410_x().func_175606_aa();
        final float partialTicks = TickUtils.getPartialTickTime();
        final Vec3d viewVec = view.func_174824_e(partialTicks);
        final AxisAlignedBB bb = this.entity.func_174813_aQ();
        if (bb.func_72318_a(viewVec)) {
            this.field_147660_d = (float)viewVec.field_72450_a;
            this.field_147661_e = (float)viewVec.field_72448_b;
            this.field_147658_f = (float)viewVec.field_72449_c;
            return;
        }
        if (viewVec.field_72450_a > bb.field_72340_a) {
            if (viewVec.field_72450_a > bb.field_72336_d) {
                this.field_147660_d = (float)bb.field_72336_d;
            }
            else {
                this.field_147660_d = (float)viewVec.field_72450_a;
            }
        }
        else {
            this.field_147660_d = (float)bb.field_72340_a;
        }
        if (viewVec.field_72448_b > bb.field_72338_b) {
            if (viewVec.field_72448_b > bb.field_72337_e) {
                this.field_147661_e = (float)bb.field_72337_e;
            }
            else {
                this.field_147661_e = (float)viewVec.field_72448_b;
            }
        }
        else {
            this.field_147661_e = (float)bb.field_72338_b;
        }
        if (viewVec.field_72449_c > bb.field_72339_c) {
            if (viewVec.field_72449_c > bb.field_72334_f) {
                this.field_147658_f = (float)bb.field_72334_f;
            }
            else {
                this.field_147658_f = (float)viewVec.field_72449_c;
            }
        }
        else {
            this.field_147658_f = (float)bb.field_72339_c;
        }
    }
}
