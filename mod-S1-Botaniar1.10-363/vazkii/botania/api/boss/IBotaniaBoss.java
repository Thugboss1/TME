// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.boss;

import vazkii.botania.api.internal.ShaderCallback;
import java.util.UUID;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.ScaledResolution;
import java.awt.Rectangle;
import net.minecraft.util.ResourceLocation;

public interface IBotaniaBoss
{
    ResourceLocation getBossBarTexture();
    
    Rectangle getBossBarTextureRect();
    
    Rectangle getBossBarHPTextureRect();
    
    @SideOnly(Side.CLIENT)
    int bossBarRenderCallback(final ScaledResolution p0, final int p1, final int p2);
    
    UUID getBossInfoUuid();
    
    int getBossBarShaderProgram(final boolean p0);
    
    ShaderCallback getBossBarShaderCallback(final boolean p0, final int p1);
}
