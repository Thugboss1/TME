// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.tool;

import vazkii.botania.common.item.ModItems;
import javax.annotation.Nonnull;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.entity.EntityLivingBase;
import vazkii.botania.common.entity.EntityFallingStar;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.common.item.equipment.tool.manasteel.ItemManasteelSword;

public class ItemStarSword extends ItemManasteelSword
{
    private static final int MANA_PER_DAMAGE = 120;
    
    public ItemStarSword() {
        super(BotaniaAPI.terrasteelToolMaterial, "starSword");
    }
    
    @Override
    public void func_77663_a(final ItemStack par1ItemStack, final World world, final Entity par3Entity, final int par4, final boolean par5) {
        super.func_77663_a(par1ItemStack, world, par3Entity, par4, par5);
        if (par3Entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)par3Entity;
            final PotionEffect haste = player.func_70660_b(MobEffects.field_76422_e);
            final float check = (haste == null) ? 0.16666667f : ((haste.func_76458_c() == 1) ? 0.5f : 0.4f);
            if (player.func_184614_ca() == par1ItemStack && player.field_70733_aJ == check && !world.field_72995_K) {
                final RayTraceResult pos = ToolCommons.raytraceFromEntity(world, par3Entity, true, 48.0);
                if (pos != null && pos.func_178782_a() != null) {
                    Vector3 posVec = Vector3.fromBlockPos(pos.func_178782_a());
                    Vector3 motVec = new Vector3((0.5 * Math.random() - 0.25) * 18.0, 24.0, (0.5 * Math.random() - 0.25) * 18.0);
                    posVec = posVec.add(motVec);
                    motVec = motVec.normalize().negate().multiply(1.5);
                    final EntityFallingStar star = new EntityFallingStar(world, (EntityLivingBase)player);
                    star.func_70107_b(posVec.x, posVec.y, posVec.z);
                    star.field_70159_w = motVec.x;
                    star.field_70181_x = motVec.y;
                    star.field_70179_y = motVec.z;
                    world.func_72838_d((Entity)star);
                    if (!world.func_72896_J() && Math.abs(world.func_72820_D() - 18000L) < 1800L && Math.random() < 0.125) {
                        final EntityFallingStar bonusStar = new EntityFallingStar(world, (EntityLivingBase)player);
                        bonusStar.func_70107_b(posVec.x, posVec.y, posVec.z);
                        bonusStar.field_70159_w = motVec.x + Math.random() - 0.5;
                        bonusStar.field_70181_x = motVec.y + Math.random() - 0.5;
                        bonusStar.field_70179_y = motVec.z + Math.random() - 0.5;
                        world.func_72838_d((Entity)bonusStar);
                    }
                    ToolCommons.damageItem(par1ItemStack, 1, (EntityLivingBase)player, 120);
                    world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, ModSounds.starcaller, SoundCategory.PLAYERS, 0.4f, 1.4f);
                }
            }
        }
    }
    
    @Override
    public int getManaPerDamage() {
        return 120;
    }
    
    @Override
    public boolean func_82789_a(final ItemStack par1ItemStack, @Nonnull final ItemStack par2ItemStack) {
        return (par2ItemStack.func_77973_b() == ModItems.manaResource && par2ItemStack.func_77952_i() == 4) || super.func_82789_a(par1ItemStack, par2ItemStack);
    }
}
