// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.common.item;

import artifacts.common.init.ModSoundEvents;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import artifacts.Artifacts;
import baubles.api.BaubleType;
import mcp.MethodsReturnNonnullByDefault;

@MethodsReturnNonnullByDefault
public class BaubleWhoopieCushion extends BaubleBase
{
    public BaubleWhoopieCushion() {
        super("whoopie_cushion", BaubleType.BELT);
        this.func_77656_e(0);
    }
    
    @Override
    public void registerModel() {
        super.registerModel();
        Artifacts.proxy.registerItemRenderer(this, 1, this.name);
    }
    
    public void onWornTick(final ItemStack stack, final EntityLivingBase player) {
        if (stack.func_77960_j() == 1 && !player.func_70093_af()) {
            stack.func_77964_b(0);
        }
        else if (stack.func_77960_j() == 0 && player.func_70093_af()) {
            stack.func_77964_b(1);
            if (player.func_70681_au().nextInt(3) == 0) {
                player.func_184185_a(ModSoundEvents.FART, 1.0f, 0.9f + player.func_70681_au().nextFloat() * 0.2f);
            }
        }
    }
}
