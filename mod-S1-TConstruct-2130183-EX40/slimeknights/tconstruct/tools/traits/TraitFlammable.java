// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.traits;

import slimeknights.tconstruct.library.utils.ToolHelper;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import slimeknights.tconstruct.library.traits.AbstractTrait;

public class TraitFlammable extends AbstractTrait
{
    public TraitFlammable() {
        super("flammable", 16777215);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @Override
    public void onPlayerHurt(final ItemStack tool, final EntityPlayer player, final EntityLivingBase attacker, final LivingHurtEvent event) {
        attacker.func_70015_d(3);
    }
    
    @Override
    public void onBlock(final ItemStack tool, final EntityPlayer player, final LivingHurtEvent event) {
        if (event.getSource().func_76347_k()) {
            event.setCanceled(true);
            ToolHelper.damageTool(tool, 3, (EntityLivingBase)player);
        }
        if (event.getSource().func_76346_g() != null) {
            event.getSource().func_76346_g().func_70015_d(3);
        }
    }
}
