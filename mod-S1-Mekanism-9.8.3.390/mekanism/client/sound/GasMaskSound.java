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
public class GasMaskSound extends PlayerSound
{
    private static final ResourceLocation SOUND;
    
    public GasMaskSound(@Nonnull final EntityPlayer player) {
        super(player, GasMaskSound.SOUND);
    }
    
    @Override
    public boolean shouldPlaySound(@Nonnull final EntityPlayer player) {
        return ClientTickHandler.isGasMaskOn(player);
    }
    
    static {
        SOUND = new ResourceLocation("mekanism", "item.gasMask");
    }
}
