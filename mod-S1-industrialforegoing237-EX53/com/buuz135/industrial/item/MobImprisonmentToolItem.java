// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.item;

import com.buuz135.industrial.utils.RecipeUtils;
import net.minecraft.init.Items;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.item.Item;
import net.minecraft.util.text.TextFormatting;
import com.buuz135.industrial.proxy.BlockRegistry;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLiving;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;

public class MobImprisonmentToolItem extends IFCustomItem
{
    public MobImprisonmentToolItem() {
        super("mob_imprisonment_tool");
        this.func_77625_d(1);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (player.func_130014_f_().field_72995_K) {
            return EnumActionResult.FAIL;
        }
        if (!this.containsEntity(stack)) {
            return EnumActionResult.FAIL;
        }
        final Entity entity = this.getEntityFromStack(stack, worldIn, true);
        final BlockPos blockPos = pos.func_177972_a(facing);
        entity.func_70080_a(blockPos.func_177958_n() + 0.5, (double)blockPos.func_177956_o(), blockPos.func_177952_p() + 0.5, 0.0f, 0.0f);
        stack.func_77982_d(new NBTTagCompound());
        player.func_184611_a(hand, stack);
        worldIn.func_72838_d(entity);
        if (entity instanceof EntityLiving) {
            ((EntityLiving)entity).func_70642_aH();
        }
        return EnumActionResult.SUCCESS;
    }
    
    public boolean func_111207_a(final ItemStack stack, final EntityPlayer playerIn, final EntityLivingBase target, final EnumHand hand) {
        if (target.func_130014_f_().field_72995_K) {
            return false;
        }
        if (target instanceof EntityPlayer || !target.func_184222_aU() || !target.func_70089_S()) {
            return false;
        }
        if (this.containsEntity(stack)) {
            return false;
        }
        final String entityID = EntityList.func_191301_a((Entity)target).toString();
        if (this.isBlacklisted(entityID)) {
            return false;
        }
        final NBTTagCompound nbt = new NBTTagCompound();
        nbt.func_74778_a("entity", entityID);
        nbt.func_74768_a("id", EntityList.getID((Class)target.getClass()));
        target.func_189511_e(nbt);
        stack.func_77982_d(nbt);
        playerIn.func_184609_a(hand);
        playerIn.func_184611_a(hand, stack);
        target.func_70106_y();
        return true;
    }
    
    public boolean isBlacklisted(final String entity) {
        return false;
    }
    
    public boolean containsEntity(final ItemStack stack) {
        return !stack.func_190926_b() && stack.func_77942_o() && stack.func_77978_p().func_74764_b("entity");
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
        if (this.containsEntity(stack) && EntityList.func_191302_a(new ResourceLocation(this.getID(stack))) != null) {
            tooltip.add("Mob: " + new TextComponentTranslation(EntityList.func_191302_a(new ResourceLocation(this.getID(stack))), new Object[0]).func_150261_e());
            tooltip.add("Health: " + stack.func_77978_p().func_74769_h("Health"));
            if (BlockRegistry.mobDuplicatorBlock.blacklistedEntities.contains(stack.func_77978_p().func_74779_i("entity"))) {
                tooltip.add(TextFormatting.RED + "Entity blacklisted in the Mob Duplicator");
            }
        }
    }
    
    public Entity getEntityFromStack(final ItemStack stack, final World world, final boolean withInfo) {
        final Entity entity = EntityList.func_188429_b(new ResourceLocation(stack.func_77978_p().func_74779_i("entity")), world);
        if (withInfo) {
            entity.func_70020_e(stack.func_77978_p());
        }
        return entity;
    }
    
    public String getID(final ItemStack stack) {
        return stack.func_77978_p().func_74779_i("entity");
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Item)this), " p ", "pgp", " p ", 'p', ItemRegistry.plastic, 'g', new ItemStack(Items.field_151073_bk));
    }
    
    public String func_77653_i(final ItemStack stack) {
        if (!this.containsEntity(stack)) {
            return new TextComponentTranslation(super.func_77667_c(stack) + ".name", new Object[0]).func_150261_e();
        }
        return new TextComponentTranslation(super.func_77667_c(stack) + ".name", new Object[0]).func_150261_e() + " (" + EntityList.func_191302_a(new ResourceLocation(this.getID(stack))) + ")";
    }
}
