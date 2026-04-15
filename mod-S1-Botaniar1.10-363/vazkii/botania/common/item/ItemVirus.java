// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.util.DamageSource;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.ai.attributes.AbstractAttributeMap;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.passive.EntitySkeletonHorse;
import net.minecraft.entity.passive.EntityZombieHorse;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.entity.passive.AbstractChestHorse;
import net.minecraft.init.Items;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.entity.passive.EntityLlama;
import net.minecraft.entity.passive.AbstractHorse;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;

public class ItemVirus extends ItemMod
{
    private static final int SUBTYPES = 2;
    
    public ItemVirus() {
        super("virus");
        this.func_77627_a(true);
        MinecraftForge.EVENT_BUS.register((Object)ItemVirus.class);
    }
    
    public boolean func_111207_a(final ItemStack stack, final EntityPlayer player, final EntityLivingBase living, final EnumHand hand) {
        if (living instanceof AbstractHorse && !(living instanceof EntityLlama)) {
            if (player.field_70170_p.field_72995_K) {
                return true;
            }
            final AbstractHorse horse = (AbstractHorse)living;
            if (horse.func_110248_bS()) {
                final IItemHandler inv = (IItemHandler)horse.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
                ItemStack saddle = inv.getStackInSlot(0);
                if (!saddle.func_190926_b() && saddle.func_77973_b() != Items.field_151141_av) {
                    horse.func_70099_a(saddle, 0.0f);
                    saddle = ItemStack.field_190927_a;
                }
                for (int i = 1; i < inv.getSlots(); ++i) {
                    if (!inv.getStackInSlot(i).func_190926_b()) {
                        horse.func_70099_a(inv.getStackInSlot(i), 0.0f);
                    }
                }
                if (horse instanceof AbstractChestHorse && ((AbstractChestHorse)horse).func_190695_dh()) {
                    horse.func_70099_a(new ItemStack((Block)Blocks.field_150486_ae), 0.0f);
                }
                horse.func_70106_y();
                final AbstractHorse newHorse = (AbstractHorse)((stack.func_77952_i() == 0) ? new EntityZombieHorse(player.field_70170_p) : new EntitySkeletonHorse(player.field_70170_p));
                newHorse.func_110263_g(player);
                newHorse.func_70080_a(horse.field_70165_t, horse.field_70163_u, horse.field_70161_v, horse.field_70177_z, horse.field_70125_A);
                if (!saddle.func_190926_b()) {
                    ((IItemHandler)newHorse.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null)).insertItem(0, saddle, false);
                }
                final AbstractAttributeMap oldAttributes = horse.func_110140_aT();
                final AbstractAttributeMap attributes = newHorse.func_110140_aT();
                final IAttributeInstance movementSpeed = attributes.func_111151_a(SharedMonsterAttributes.field_111263_d);
                movementSpeed.func_111128_a(oldAttributes.func_111151_a(SharedMonsterAttributes.field_111263_d).func_111125_b());
                movementSpeed.func_111121_a(new AttributeModifier("Ermergerd Virus D:", movementSpeed.func_111125_b(), 0));
                final IAttributeInstance health = attributes.func_111151_a(SharedMonsterAttributes.field_111267_a);
                health.func_111128_a(oldAttributes.func_111151_a(SharedMonsterAttributes.field_111267_a).func_111125_b());
                health.func_111121_a(new AttributeModifier("Ermergerd Virus D:", health.func_111125_b(), 0));
                final IAttributeInstance jumpHeight = attributes.func_111151_a(AbstractHorse.field_110271_bv);
                jumpHeight.func_111128_a(oldAttributes.func_111151_a(AbstractHorse.field_110271_bv).func_111125_b());
                jumpHeight.func_111121_a(new AttributeModifier("Ermergerd Virus D:", jumpHeight.func_111125_b() * 0.5, 0));
                newHorse.func_184185_a(SoundEvents.field_187942_hp, 1.0f + living.field_70170_p.field_73012_v.nextFloat(), living.field_70170_p.field_73012_v.nextFloat() * 0.7f + 1.3f);
                newHorse.func_180482_a(player.field_70170_p.func_175649_E(new BlockPos((Entity)newHorse)), (IEntityLivingData)null);
                newHorse.func_70873_a(horse.func_70874_b());
                player.field_70170_p.func_72838_d((Entity)newHorse);
                newHorse.func_70656_aK();
                stack.func_190918_g(1);
                return true;
            }
        }
        return false;
    }
    
    @SubscribeEvent
    public static void onLivingHurt(final LivingHurtEvent event) {
        EntityLivingBase entity = event.getEntityLiving();
        if (entity.func_184218_aH() && entity.func_184187_bx() instanceof EntityLivingBase) {
            entity = (EntityLivingBase)entity.func_184187_bx();
        }
        if ((entity instanceof EntityZombieHorse || entity instanceof EntitySkeletonHorse) && event.getSource() == DamageSource.field_76379_h && ((AbstractHorse)entity).func_110248_bS()) {
            event.setCanceled(true);
        }
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> list) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < 2; ++i) {
                list.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        return super.func_77667_c(stack) + stack.func_77952_i();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerItemAppendMeta(this, 2, "virus");
    }
}
