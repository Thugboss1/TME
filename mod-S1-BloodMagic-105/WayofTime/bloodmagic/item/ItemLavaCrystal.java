// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item;

import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import WayofTime.bloodmagic.core.data.Binding;
import net.minecraft.item.Item;
import WayofTime.bloodmagic.core.data.SoulTicket;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.client.IVariantProvider;

public class ItemLavaCrystal extends ItemBindableBase implements IVariantProvider
{
    public ItemLavaCrystal() {
        this.func_77655_b("bloodmagic.lavaCrystal");
    }
    
    public ItemStack getContainerItem(final ItemStack stack) {
        final Binding binding = this.getBinding(stack);
        if (binding != null) {
            NetworkHelper.getSoulNetwork(binding.getOwnerId()).syphon(SoulTicket.item(stack, 25));
        }
        final ItemStack returnStack = new ItemStack((Item)this);
        returnStack.func_77982_d(stack.func_77978_p());
        return returnStack;
    }
    
    public boolean hasContainerItem(final ItemStack stack) {
        return true;
    }
    
    public int getItemBurnTime(final ItemStack stack) {
        final Binding binding = this.getBinding(stack);
        if (binding == null) {
            return -1;
        }
        if (NetworkHelper.syphonFromContainer(stack, SoulTicket.item(stack, 25))) {
            return 200;
        }
        final EntityPlayer player = PlayerHelper.getPlayerFromUUID(binding.getOwnerId());
        if (player != null) {
            player.func_70690_d(new PotionEffect(MobEffects.field_76431_k, 99));
        }
        return -1;
    }
    
    @Nullable
    public Binding getBinding(final ItemStack stack) {
        if (stack.func_77978_p() == null) {
            return null;
        }
        final NBTBase bindingTag = stack.func_77978_p().func_74781_a("binding");
        if (bindingTag == null || bindingTag.func_74732_a() != 10 || bindingTag.func_82582_d()) {
            return null;
        }
        final NBTTagCompound nbt = (NBTTagCompound)bindingTag;
        return new Binding(NBTUtil.func_186860_b(nbt.func_74775_l("id")), nbt.func_74779_i("name"));
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        pos = pos.func_177972_a(facing);
        final ItemStack itemstack = player.func_184586_b(hand);
        final Binding binding = this.getBinding(player.func_184586_b(hand));
        if (binding == null) {
            return EnumActionResult.FAIL;
        }
        if (!player.func_175151_a(pos, facing, itemstack)) {
            return EnumActionResult.FAIL;
        }
        if (worldIn.func_175623_d(pos) && NetworkHelper.getSoulNetwork(binding).syphonAndDamage(player, SoulTicket.item(player.func_184586_b(hand), 100)).isSuccess()) {
            worldIn.func_184133_a(player, pos, SoundEvents.field_187616_bj, SoundCategory.BLOCKS, 1.0f, ItemLavaCrystal.field_77697_d.nextFloat() * 0.4f + 0.8f);
            worldIn.func_180501_a(pos, Blocks.field_150480_ab.func_176223_P(), 11);
            if (player instanceof EntityPlayerMP) {
                CriteriaTriggers.field_193137_x.func_193173_a((EntityPlayerMP)player, pos, itemstack);
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.FAIL;
    }
    
    @Override
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)"type=normal");
    }
}
