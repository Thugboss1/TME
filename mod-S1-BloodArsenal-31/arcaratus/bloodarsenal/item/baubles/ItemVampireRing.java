// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.baubles;

import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.item.EnumRarity;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import arcaratus.bloodarsenal.ConfigHandler;
import baubles.api.IBauble;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.common.MinecraftForge;
import baubles.api.BaubleType;
import WayofTime.bloodmagic.client.IVariantProvider;

public class ItemVampireRing extends ItemBauble implements IVariantProvider
{
    public ItemVampireRing(final String name) {
        super(name, BaubleType.RING);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void onEntityHurt(final LivingHurtEvent event) {
        if (event.getEntity().func_130014_f_().field_72995_K) {
            return;
        }
        if (event.getSource().func_76364_f() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)event.getSource().func_76364_f();
            if (player != null) {
                final ItemStack baubleStack = BaubleUtils.getBaubleStackInPlayer(player, (IBauble)this);
                if (baubleStack.func_77973_b() instanceof ItemVampireRing) {
                    player.func_70691_i(event.getAmount() * (float)ConfigHandler.values.vampireRingMultiplier);
                }
            }
        }
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.EPIC;
    }
    
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)"type=normal");
    }
}
