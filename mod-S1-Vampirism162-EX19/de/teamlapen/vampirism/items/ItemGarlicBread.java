// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import net.minecraft.entity.EntityLivingBase;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampirePlayer;
import de.teamlapen.vampirism.api.entity.vampire.IVampire;
import de.teamlapen.vampirism.entity.DamageHandler;
import de.teamlapen.vampirism.api.EnumStrength;
import de.teamlapen.vampirism.player.vampire.VampirePlayer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemFood;

public class ItemGarlicBread extends ItemFood
{
    public ItemGarlicBread() {
        super(6, 0.7f, false);
        this.setRegistryName("vampirism", "garlic_bread");
        this.func_77655_b("vampirism.garlic_bread");
    }
    
    protected void func_77849_c(final ItemStack stack, final World worldIn, final EntityPlayer player) {
        if (!worldIn.field_72995_K) {
            final IVampirePlayer vampire = VampirePlayer.get(player);
            if (vampire.getLevel() > 0) {
                DamageHandler.affectVampireGarlicDirect(vampire, EnumStrength.MEDIUM);
            }
        }
    }
    
    public ItemStack func_77654_b(final ItemStack stack, final World worldIn, final EntityLivingBase entityLiving) {
        if (!worldIn.field_72995_K) {
            entityLiving.curePotionEffects(stack);
        }
        return super.func_77654_b(stack, worldIn, entityLiving);
    }
}
