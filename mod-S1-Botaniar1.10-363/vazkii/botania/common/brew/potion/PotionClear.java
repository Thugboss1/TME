// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.brew.potion;

import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import javax.annotation.Nonnull;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;

public class PotionClear extends PotionMod
{
    public PotionClear() {
        super("clear", false, 16777215, 0);
    }
    
    public boolean func_76403_b() {
        return true;
    }
    
    public void func_180793_a(final Entity e, final Entity e1, @Nonnull final EntityLivingBase e2, final int t, final double d) {
        e2.curePotionEffects(new ItemStack(Items.field_151117_aB));
    }
}
