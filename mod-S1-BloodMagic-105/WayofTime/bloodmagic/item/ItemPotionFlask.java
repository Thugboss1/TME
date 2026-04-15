// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import java.util.function.Consumer;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.util.ActionResult;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.EnumAction;
import java.util.Iterator;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.PotionUtils;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.BloodMagic;
import WayofTime.bloodmagic.client.IMeshProvider;
import net.minecraft.item.Item;

public class ItemPotionFlask extends Item implements IMeshProvider
{
    public ItemPotionFlask() {
        this.func_77655_b("bloodmagic.potionFlask");
        this.func_77637_a(BloodMagic.TAB_BM);
        this.func_77625_d(1);
        this.func_77656_e(8);
        this.setNoRepair();
    }
    
    public ItemStack func_77654_b(final ItemStack stack, final World world, final EntityLivingBase entityLiving) {
        final EntityPlayer player = (entityLiving instanceof EntityPlayer) ? entityLiving : null;
        final int remainingUses = stack.func_77958_k() - stack.func_77952_i();
        if (remainingUses <= 0) {
            NBTHelper.checkNBT(stack);
            stack.func_77978_p().func_74757_a("empty", true);
            return stack;
        }
        if (player == null || !player.field_71075_bZ.field_75098_d) {
            stack.func_77964_b(stack.func_77952_i() + 1);
        }
        if (!world.field_72995_K) {
            for (final PotionEffect potioneffect : PotionUtils.func_185189_a(stack)) {
                entityLiving.func_70690_d(new PotionEffect(potioneffect));
            }
        }
        return stack;
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 32;
    }
    
    public EnumAction func_77661_b(final ItemStack stack) {
        return EnumAction.DRINK;
    }
    
    public boolean isDamaged(final ItemStack stack) {
        return false;
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        final int remainingUses = stack.func_77958_k() - stack.func_77952_i();
        if (remainingUses > 0 || !stack.func_77942_o() || !stack.func_77978_p().func_74764_b("empty")) {
            return EnumActionResult.PASS;
        }
        final RayTraceResult trace = this.func_77621_a(world, player, true);
        if (trace.field_72313_a == RayTraceResult.Type.BLOCK && world.func_180495_p(trace.func_178782_a()).func_185904_a() == Material.field_151586_h) {
            world.func_184148_a(player, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187615_H, SoundCategory.NEUTRAL, 1.0f, 1.0f);
            player.func_184611_a(hand, new ItemStack((Item)this));
            return EnumActionResult.SUCCESS;
        }
        return super.func_180614_a(player, world, pos, hand, facing, hitX, hitY, hitZ);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        final int remainingUses = stack.func_77958_k() - stack.func_77952_i();
        if (remainingUses <= 0) {
            NBTHelper.checkNBT(stack);
            stack.func_77978_p().func_74757_a("empty", true);
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
        }
        player.func_184598_c(hand);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        PotionUtils.func_185182_a(stack, (List)tooltip, 1.0f);
        tooltip.add("");
        tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.potion.uses", stack.func_77958_k() - stack.func_77952_i()));
    }
    
    @SideOnly(Side.CLIENT)
    public ItemMeshDefinition getMeshDefinition() {
        return stack -> {
            boolean full = true;
            if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("empty")) {
                full = false;
            }
            return new ModelResourceLocation(this.getRegistryName(), "full=" + full);
        };
    }
    
    public void gatherVariants(final Consumer<String> variants) {
        variants.accept("full=true");
        variants.accept("full=false");
    }
}
