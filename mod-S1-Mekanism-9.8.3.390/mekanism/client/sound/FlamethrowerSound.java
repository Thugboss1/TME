// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.sound;

import mekanism.client.ClientTickHandler;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class FlamethrowerSound extends PlayerSound
{
    private static final ResourceLocation IDLE_SOUND;
    private static final ResourceLocation ON_SOUND;
    private boolean active;
    
    private FlamethrowerSound(@Nonnull final EntityPlayer player, final boolean active) {
        super(player, active ? FlamethrowerSound.ON_SOUND : FlamethrowerSound.IDLE_SOUND);
        this.active = active;
    }
    
    @Override
    public boolean shouldPlaySound(@Nonnull final EntityPlayer player) {
        return ClientTickHandler.hasFlamethrower(player) && ClientTickHandler.isFlamethrowerOn(player) == this.active;
    }
    
    static {
        IDLE_SOUND = new ResourceLocation("mekanism", "item.flamethrower.idle");
        ON_SOUND = new ResourceLocation("mekanism", "item.flamethrower.active");
    }
    
    public static class Active extends FlamethrowerSound
    {
        public Active(@Nonnull final EntityPlayer player) {
            super(player, true, null);
        }
    }
    
    public static class Idle extends FlamethrowerSound
    {
        public Idle(@Nonnull final EntityPlayer player) {
            super(player, false, null);
        }
    }
}
