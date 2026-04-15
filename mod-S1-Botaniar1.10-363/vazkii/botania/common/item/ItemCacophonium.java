// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.ActionResult;
import net.minecraft.item.EnumAction;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import vazkii.botania.common.block.tile.TileCacophonium;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import java.lang.reflect.InvocationTargetException;
import vazkii.botania.common.Botania;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import vazkii.botania.common.lib.LibObfuscation;
import net.minecraft.util.SoundEvent;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class ItemCacophonium extends ItemMod
{
    private static final String TAG_SOUND = "sound";
    private static final String TAG_SOUND_NAME = "soundName";
    
    public ItemCacophonium() {
        super("cacophonium");
        this.func_77625_d(1);
    }
    
    public boolean func_111207_a(final ItemStack stack, final EntityPlayer player, final EntityLivingBase entity, final EnumHand hand) {
        if (entity instanceof EntityLiving) {
            final EntityLiving living = (EntityLiving)entity;
            SoundEvent sound = null;
            if (living instanceof EntityCreeper) {
                sound = SoundEvents.field_187572_ar;
            }
            else if (living instanceof EntitySlime) {
                sound = (((EntitySlime)living).func_189101_db() ? SoundEvents.field_187900_fz : SoundEvents.field_187886_fs);
            }
            else {
                try {
                    sound = (SoundEvent)ReflectionHelper.findMethod((Class)EntityLiving.class, LibObfuscation.GET_LIVING_SOUND[0], LibObfuscation.GET_LIVING_SOUND[1], new Class[0]).invoke(living, new Object[0]);
                }
                catch (final InvocationTargetException | IllegalAccessException ignored) {
                    Botania.LOGGER.debug("Couldn't get living sound");
                }
            }
            if (sound != null) {
                String s = EntityList.func_75621_b((Entity)entity);
                if (s == null) {
                    s = "generic";
                }
                ItemNBTHelper.setString(stack, "sound", sound.getRegistryName().toString());
                ItemNBTHelper.setString(stack, "soundName", "entity." + s + ".name");
                player.func_184611_a(hand, stack);
                if (player.field_70170_p.field_72995_K) {
                    player.func_184609_a(hand);
                }
                return true;
            }
        }
        return false;
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float xs, final float ys, final float zs) {
        final ItemStack stack = player.func_184586_b(hand);
        if (getSound(stack) != null) {
            final Block block = world.func_180495_p(pos).func_177230_c();
            if (block == Blocks.field_150323_B) {
                world.func_175656_a(pos, ModBlocks.cacophonium.func_176223_P());
                ((TileCacophonium)world.func_175625_s(pos)).stack = stack.func_77946_l();
                stack.func_190918_g(1);
                return EnumActionResult.SUCCESS;
            }
        }
        return EnumActionResult.PASS;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> list, final ITooltipFlag flags) {
        if (isDOIT(stack)) {
            list.add(I18n.func_135052_a("botaniamisc.justDoIt", new Object[0]));
        }
        else if (getSound(stack) != null) {
            list.add(I18n.func_135052_a(ItemNBTHelper.getString(stack, "soundName", ""), new Object[0]));
        }
    }
    
    @Nonnull
    public EnumAction func_77661_b(final ItemStack par1ItemStack) {
        return EnumAction.BLOCK;
    }
    
    public int func_77626_a(final ItemStack par1ItemStack) {
        return 72000;
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (getSound(stack) != null) {
            player.func_184598_c(hand);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public void onUsingTick(final ItemStack stack, final EntityLivingBase player, final int count) {
        if (count % (isDOIT(stack) ? 20 : 6) == 0) {
            playSound(player.field_70170_p, stack, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundCategory.PLAYERS, 0.9f);
        }
    }
    
    public static void playSound(final World world, final ItemStack stack, final double x, final double y, final double z, final SoundCategory category, final float volume) {
        if (stack.func_190926_b()) {
            return;
        }
        final SoundEvent sound = getSound(stack);
        if (sound != null) {
            world.func_184148_a((EntityPlayer)null, x, y, z, sound, category, volume, (sound == ModSounds.doit) ? 1.0f : ((world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat()) * 0.2f + 1.0f));
        }
    }
    
    @Nullable
    private static SoundEvent getSound(final ItemStack stack) {
        if (isDOIT(stack)) {
            return ModSounds.doit;
        }
        return (SoundEvent)SoundEvent.field_187505_a.func_82594_a((Object)new ResourceLocation(ItemNBTHelper.getString(stack, "sound", "")));
    }
    
    private static boolean isDOIT(final ItemStack stack) {
        return !stack.func_190926_b() && stack.func_82833_r().equalsIgnoreCase("shia labeouf");
    }
}
