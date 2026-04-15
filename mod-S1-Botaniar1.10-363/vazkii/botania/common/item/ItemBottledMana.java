// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import net.minecraft.item.Item;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraft.item.EnumAction;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.Random;
import net.minecraft.world.World;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.init.Items;
import net.minecraft.util.DamageSource;
import vazkii.botania.common.entity.EntityPixie;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.init.SoundEvents;
import vazkii.botania.common.entity.EntitySignalFlare;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.init.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;

public class ItemBottledMana extends ItemMod
{
    private static final String TAG_SEED = "randomSeed";
    
    public ItemBottledMana() {
        super("manaBottle");
        this.func_77625_d(1);
        this.func_77656_e(6);
    }
    
    public void effect(final ItemStack stack, final EntityLivingBase living, final int id) {
        switch (id) {
            case 0: {
                living.field_70159_w = (Math.random() - 0.5) * 3.0;
                living.field_70179_y = (Math.random() - 0.5) * 3.0;
                break;
            }
            case 1: {
                if (!living.field_70170_p.field_72995_K && !living.field_70170_p.field_73011_w.func_177500_n()) {
                    living.field_70170_p.func_175656_a(new BlockPos((Entity)living), Blocks.field_150358_i.func_176223_P());
                    break;
                }
                break;
            }
            case 2: {
                if (!living.field_70170_p.field_72995_K) {
                    living.func_70015_d(4);
                    break;
                }
                break;
            }
            case 3: {
                if (!living.field_70170_p.field_72995_K) {
                    living.field_70170_p.func_72876_a((Entity)null, living.field_70165_t, living.field_70163_u, living.field_70161_v, 0.25f, false);
                    break;
                }
                break;
            }
            case 4: {
                if (!living.field_70170_p.field_73011_w.func_177500_n()) {
                    if (!living.field_70170_p.field_72995_K) {
                        living.func_70690_d(new PotionEffect(MobEffects.field_76429_m, 300, 5));
                    }
                    living.field_70181_x = 6.0;
                    break;
                }
                break;
            }
            case 5: {
                if (!living.field_70170_p.field_72995_K) {
                    living.func_70606_j((float)(living.field_70170_p.field_73012_v.nextInt(19) + 1));
                    break;
                }
                break;
            }
            case 6: {
                if (!living.field_70170_p.field_72995_K) {
                    living.func_70690_d(new PotionEffect(MobEffects.field_76444_x, 2400, 9));
                    break;
                }
                break;
            }
            case 7: {
                if (!living.field_70170_p.field_72995_K && living instanceof EntityPlayer) {
                    final EntityPlayer player = (EntityPlayer)living;
                    for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
                        final ItemStack stackAt = player.field_71071_by.func_70301_a(i);
                        if (stackAt != stack) {
                            if (!stackAt.func_190926_b()) {
                                player.func_70099_a(stackAt, 0.0f);
                            }
                            player.field_71071_by.func_70299_a(i, ItemStack.field_190927_a);
                        }
                    }
                    break;
                }
                break;
            }
            case 8: {
                living.field_70125_A = (float)Math.random() * 360.0f;
                living.field_70177_z = (float)Math.random() * 180.0f;
                break;
            }
            case 9: {
                final int x = MathHelper.func_76128_c(living.field_70165_t);
                MathHelper.func_76128_c(living.field_70163_u);
                final int z = MathHelper.func_76128_c(living.field_70161_v);
                int j = 256;
                while (j > 0) {
                    final Block block = living.field_70170_p.func_180495_p(new BlockPos(x, j, z)).func_177230_c();
                    if (!block.isAir(living.field_70170_p.func_180495_p(new BlockPos(x, j, z)), (IBlockAccess)living.field_70170_p, new BlockPos(x, j, z))) {
                        if (living instanceof EntityPlayerMP) {
                            final EntityPlayerMP mp = (EntityPlayerMP)living;
                            mp.field_71135_a.func_147364_a(living.field_70165_t, j + 1.6, living.field_70161_v, living.field_70177_z, living.field_70125_A);
                            break;
                        }
                        break;
                    }
                    else {
                        --j;
                    }
                }
                break;
            }
            case 10: {
                if (!living.field_70170_p.field_72995_K) {
                    living.func_70690_d(new PotionEffect(MobEffects.field_76424_c, 60, 200));
                    break;
                }
                break;
            }
            case 11: {
                if (!living.field_70170_p.field_72995_K) {
                    living.func_70690_d(new PotionEffect(MobEffects.field_76439_r, 6000, 0));
                    break;
                }
                break;
            }
            case 12: {
                if (!living.field_70170_p.field_72995_K) {
                    final EntitySignalFlare flare = new EntitySignalFlare(living.field_70170_p);
                    flare.func_70107_b(living.field_70165_t, living.field_70163_u, living.field_70161_v);
                    flare.setColor(living.field_70170_p.field_73012_v.nextInt(16));
                    flare.func_184185_a(SoundEvents.field_187539_bB, 40.0f, (1.0f + (living.field_70170_p.field_73012_v.nextFloat() - living.field_70170_p.field_73012_v.nextFloat()) * 0.2f) * 0.7f);
                    living.field_70170_p.func_72838_d((Entity)flare);
                    final int range = 5;
                    final List<EntityLivingBase> entities = living.field_70170_p.func_72872_a((Class)EntityLivingBase.class, new AxisAlignedBB(living.field_70165_t - range, living.field_70163_u - range, living.field_70161_v - range, living.field_70165_t + range, living.field_70163_u + range, living.field_70161_v + range));
                    for (final EntityLivingBase entity : entities) {
                        if (entity != living && (!(entity instanceof EntityPlayer) || FMLCommonHandler.instance().getMinecraftServerInstance() == null || FMLCommonHandler.instance().getMinecraftServerInstance().func_71219_W())) {
                            entity.func_70690_d(new PotionEffect(MobEffects.field_76421_d, 50, 5));
                        }
                    }
                    break;
                }
                break;
            }
            case 13: {
                if (!living.field_70170_p.field_72995_K) {
                    final EntityPixie pixie = new EntityPixie(living.field_70170_p);
                    pixie.func_70107_b(living.field_70165_t, living.field_70163_u + 1.5, living.field_70161_v);
                    living.field_70170_p.func_72838_d((Entity)pixie);
                    break;
                }
                break;
            }
            case 14: {
                if (!living.field_70170_p.field_72995_K) {
                    living.func_70690_d(new PotionEffect(MobEffects.field_76431_k, 160, 3));
                    living.func_70690_d(new PotionEffect(MobEffects.field_76440_q, 160, 0));
                    break;
                }
                break;
            }
            case 15: {
                if (!living.field_70170_p.field_72995_K && living instanceof EntityPlayer) {
                    living.func_70097_a(DamageSource.field_76376_m, living.func_110143_aJ() - 1.0f);
                    final ItemStack skull = new ItemStack(Items.field_151144_bL, 1, 3);
                    ItemNBTHelper.setString(skull, "SkullOwner", living.func_70005_c_());
                    living.func_70099_a(skull, 0.0f);
                    break;
                }
                break;
            }
        }
    }
    
    public void func_77663_a(final ItemStack par1ItemStack, final World world, final Entity par3Entity, final int par4, final boolean par5) {
    }
    
    private void randomEffect(final EntityLivingBase player, final ItemStack stack) {
        this.effect(stack, player, new Random(this.getSeed(stack)).nextInt(16));
    }
    
    private long getSeed(final ItemStack stack) {
        final long seed = ItemNBTHelper.getLong(stack, "randomSeed", -1L);
        if (seed == -1L) {
            return this.randomSeed(stack);
        }
        return seed;
    }
    
    private long randomSeed(final ItemStack stack) {
        final long seed = Math.abs(ItemBottledMana.field_77697_d.nextLong());
        ItemNBTHelper.setLong(stack, "randomSeed", seed);
        return seed;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack par1ItemStack, final World world, final List<String> stacks, final ITooltipFlag flags) {
        stacks.add(I18n.func_135052_a("botaniamisc.bottleTooltip", new Object[0]));
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        player.func_184598_c(hand);
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
    }
    
    @Nonnull
    public ItemStack func_77654_b(@Nonnull final ItemStack par1ItemStack, final World world, final EntityLivingBase living) {
        this.randomEffect(living, par1ItemStack);
        par1ItemStack.func_77964_b(par1ItemStack.func_77952_i() + 1);
        this.randomSeed(par1ItemStack);
        if (par1ItemStack.func_77952_i() == 6) {
            return new ItemStack(Items.field_151069_bo);
        }
        return par1ItemStack;
    }
    
    public int func_77626_a(final ItemStack par1ItemStack) {
        return 20;
    }
    
    @Nonnull
    public EnumAction func_77661_b(final ItemStack par1ItemStack) {
        return EnumAction.DRINK;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerItemAppendMeta(this, 6, "manaBottle");
    }
}
