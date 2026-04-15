// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.potion;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;
import net.minecraft.potion.Potion;

public abstract class BOPPotion extends Potion
{
    private static final ResourceLocation POTIONS_LOCATION;
    
    protected BOPPotion(final boolean isBadEffectIn, final int liquidColorIn, final int x, final int y) {
        super(isBadEffectIn, liquidColorIn);
        this.func_76399_b(x, y);
    }
    
    public boolean func_76400_d() {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public void renderInventoryEffect(final int x, final int y, final PotionEffect effect, final Minecraft mc) {
        mc.func_110434_K().func_110577_a(BOPPotion.POTIONS_LOCATION);
        final int iconIndex = this.func_76392_e();
        mc.field_71462_r.func_73729_b(x + 6, y + 7, 0 + iconIndex % 8 * 18, 198 + iconIndex / 8 * 18, 18, 18);
    }
    
    @SideOnly(Side.CLIENT)
    public void renderHUDEffect(final int x, final int y, final PotionEffect effect, final Minecraft mc, final float alpha) {
        mc.func_110434_K().func_110577_a(BOPPotion.POTIONS_LOCATION);
        final int iconIndex = this.func_76392_e();
        mc.field_71456_v.func_73729_b(x + 3, y + 3, iconIndex % 8 * 18, 198 + iconIndex / 8 * 18, 18, 18);
    }
    
    static {
        POTIONS_LOCATION = new ResourceLocation("biomesoplenty:textures/potions/bop_potion_fx.png");
    }
}
