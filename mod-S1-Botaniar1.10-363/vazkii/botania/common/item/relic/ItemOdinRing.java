// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.relic;

import java.util.ArrayList;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.common.item.equipment.bauble.ItemBauble;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.items.IItemHandler;
import vazkii.botania.common.item.ModItems;
import baubles.api.BaublesApi;
import baubles.api.BaubleType;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.util.DamageSource;
import java.util.List;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "botania")
public class ItemOdinRing extends ItemRelicBauble
{
    private static final List<String> damageNegations;
    
    public ItemOdinRing() {
        super("odinRing");
        ItemOdinRing.damageNegations.add(DamageSource.field_76369_e.field_76373_n);
        ItemOdinRing.damageNegations.add(DamageSource.field_76379_h.field_76373_n);
        ItemOdinRing.damageNegations.add(DamageSource.field_76371_c.field_76373_n);
        if (ConfigHandler.ringOfOdinFireResist) {
            ItemOdinRing.damageNegations.add(DamageSource.field_76372_a.field_76373_n);
            ItemOdinRing.damageNegations.add(DamageSource.field_76370_b.field_76373_n);
        }
        ItemOdinRing.damageNegations.add(DamageSource.field_76368_d.field_76373_n);
        ItemOdinRing.damageNegations.add(DamageSource.field_76366_f.field_76373_n);
    }
    
    @Override
    public void onValidPlayerWornTick(final ItemStack stack, final EntityPlayer player) {
        if (player.func_70027_ad() && ConfigHandler.ringOfOdinFireResist) {
            player.func_70066_B();
        }
    }
    
    @SubscribeEvent
    public static void onPlayerAttacked(final LivingAttackEvent event) {
        if (event.getEntityLiving() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)event.getEntityLiving();
            if (!getOdinRing(player).func_190926_b() && ItemOdinRing.damageNegations.contains(event.getSource().field_76373_n)) {
                event.setCanceled(true);
            }
        }
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.RING;
    }
    
    public static ItemStack getOdinRing(final EntityPlayer player) {
        final IItemHandler baubles = (IItemHandler)BaublesApi.getBaublesHandler(player);
        final int slot = BaublesApi.isBaubleEquipped(player, ModItems.odinRing);
        if (slot < 0) {
            return ItemStack.field_190927_a;
        }
        return baubles.getStackInSlot(slot);
    }
    
    @Override
    public void onEquippedOrLoadedIntoWorld(final ItemStack stack, final EntityLivingBase player) {
        if (!player.field_70170_p.field_72995_K) {
            final Multimap<String, AttributeModifier> attributes = (Multimap<String, AttributeModifier>)HashMultimap.create();
            this.fillModifiers(attributes, stack);
            player.func_110140_aT().func_111147_b((Multimap)attributes);
        }
    }
    
    @Override
    public void onUnequipped(final ItemStack stack, final EntityLivingBase player) {
        if (!player.field_70170_p.field_72995_K) {
            final Multimap<String, AttributeModifier> attributes = (Multimap<String, AttributeModifier>)HashMultimap.create();
            this.fillModifiers(attributes, stack);
            player.func_110140_aT().func_111148_a((Multimap)attributes);
        }
    }
    
    private void fillModifiers(final Multimap<String, AttributeModifier> attributes, final ItemStack stack) {
        if (stack.func_190926_b()) {
            return;
        }
        attributes.put((Object)SharedMonsterAttributes.field_111267_a.func_111108_a(), (Object)new AttributeModifier(ItemBauble.getBaubleUUID(stack), "Odin Ring", 20.0, 0).func_111168_a(false));
    }
    
    @Override
    public ResourceLocation getAdvancement() {
        return new ResourceLocation("botania", "challenge/odin_ring");
    }
    
    static {
        damageNegations = new ArrayList<String>();
    }
}
