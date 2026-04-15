// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.potion;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;
import net.minecraft.potion.Potion;

public class PotionBloodArsenal extends Potion
{
    public static final ResourceLocation potionTexture;
    
    public PotionBloodArsenal(final String name, final String regName, final boolean badEffect, final int potionColor, final int iconIndexX, final int iconIndexY) {
        super(badEffect, potionColor);
        this.func_76390_b(name);
        this.setRegistryName(regName);
        this.func_76399_b(iconIndexX, iconIndexY);
    }
    
    public boolean shouldRenderInvText(final PotionEffect effect) {
        return true;
    }
    
    public boolean shouldRender(final PotionEffect effect) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public int func_76392_e() {
        Minecraft.func_71410_x().field_71446_o.func_110577_a(PotionBloodArsenal.potionTexture);
        return super.func_76392_e();
    }
    
    static {
        potionTexture = new ResourceLocation("bloodarsenal", "textures/misc/potions.png");
    }
}
