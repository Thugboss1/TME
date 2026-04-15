// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.tool.elementium;

import javax.annotation.Nonnull;
import net.minecraft.entity.item.EntityItem;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Random;
import vazkii.botania.common.item.ModItems;
import vazkii.botania.common.entity.EntityDoppleganger;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.monster.EntityWitherSkeleton;
import net.minecraft.init.Items;
import net.minecraft.entity.monster.AbstractSkeleton;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.common.MinecraftForge;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.common.item.equipment.tool.manasteel.ItemManasteelAxe;

public class ItemElementiumAxe extends ItemManasteelAxe
{
    public ItemElementiumAxe() {
        super(BotaniaAPI.elementiumToolMaterial, "elementiumAxe");
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void onEntityDrops(final LivingDropsEvent event) {
        if (event.isRecentlyHit() && event.getSource().func_76346_g() != null && event.getSource().func_76346_g() instanceof EntityPlayer) {
            final ItemStack weapon = ((EntityPlayer)event.getSource().func_76346_g()).func_184614_ca();
            if (!weapon.func_190926_b() && weapon.func_77973_b() == this) {
                final Random rand = event.getEntityLiving().field_70170_p.field_73012_v;
                final int looting = EnchantmentHelper.func_77506_a(Enchantments.field_185308_t, weapon);
                if (event.getEntityLiving() instanceof AbstractSkeleton && rand.nextInt(26) <= 3 + looting) {
                    this.addDrop(event, new ItemStack(Items.field_151144_bL, 1, (int)((event.getEntityLiving() instanceof EntityWitherSkeleton) ? 1 : 0)));
                }
                else if (event.getEntityLiving() instanceof EntityZombie && !(event.getEntityLiving() instanceof EntityPigZombie) && rand.nextInt(26) <= 2 + 2 * looting) {
                    this.addDrop(event, new ItemStack(Items.field_151144_bL, 1, 2));
                }
                else if (event.getEntityLiving() instanceof EntityCreeper && rand.nextInt(26) <= 2 + 2 * looting) {
                    this.addDrop(event, new ItemStack(Items.field_151144_bL, 1, 4));
                }
                else if (event.getEntityLiving() instanceof EntityPlayer && rand.nextInt(11) <= 1 + looting) {
                    final ItemStack stack = new ItemStack(Items.field_151144_bL, 1, 3);
                    ItemNBTHelper.setString(stack, "SkullOwner", event.getEntityLiving().func_70005_c_());
                    this.addDrop(event, stack);
                }
                else if (event.getEntityLiving() instanceof EntityDoppleganger && rand.nextInt(13) < 1 + looting) {
                    this.addDrop(event, new ItemStack(ModItems.gaiaHead));
                }
            }
        }
    }
    
    private void addDrop(final LivingDropsEvent event, final ItemStack drop) {
        final EntityItem entityitem = new EntityItem(event.getEntityLiving().field_70170_p, event.getEntityLiving().field_70165_t, event.getEntityLiving().field_70163_u, event.getEntityLiving().field_70161_v, drop);
        entityitem.func_174867_a(10);
        event.getDrops().add(entityitem);
    }
    
    @Override
    public boolean func_82789_a(final ItemStack toRepair, @Nonnull final ItemStack repairBy) {
        return (repairBy.func_77973_b() == ModItems.manaResource && repairBy.func_77952_i() == 7) || super.func_82789_a(toRepair, repairBy);
    }
}
