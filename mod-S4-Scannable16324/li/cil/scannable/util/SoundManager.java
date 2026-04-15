// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.util;

import net.minecraft.util.ResourceLocation;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public enum SoundManager
{
    INSTANCE;
    
    private static final SoundEvent SCANNER_CHARGE;
    private static final SoundEvent SCANNER_ACTIVATE;
    @Nullable
    private PositionedSoundRecord currentChargingSound;
    
    public void playChargingSound() {
        this.currentChargingSound = PositionedSoundRecord.func_184371_a(SoundManager.SCANNER_CHARGE, 1.0f);
        Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)this.currentChargingSound);
    }
    
    public void stopChargingSound() {
        if (this.currentChargingSound != null) {
            Minecraft.func_71410_x().func_147118_V().func_147683_b((ISound)this.currentChargingSound);
            this.currentChargingSound = null;
        }
    }
    
    public void playActivateSound() {
        Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundManager.SCANNER_ACTIVATE, 1.0f));
    }
    
    static {
        SCANNER_CHARGE = new SoundEvent(new ResourceLocation("scannable", "scanner_charge"));
        SCANNER_ACTIVATE = new SoundEvent(new ResourceLocation("scannable", "scanner_activate"));
    }
}
