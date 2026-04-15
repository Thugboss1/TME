// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import net.minecraft.block.properties.IProperty;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;
import java.util.Iterator;
import net.minecraft.entity.EntityLivingBase;
import java.util.List;
import mekanism.api.Coord4D;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import mekanism.common.util.LangUtils;
import net.minecraft.util.EnumActionResult;
import mekanism.common.entity.EntityBalloon;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import mekanism.api.Pos3D;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import mekanism.api.EnumColor;
import net.minecraft.block.BlockDispenser;
import mekanism.common.base.IMetaItem;

public class ItemBalloon extends ItemMekanism implements IMetaItem
{
    public ItemBalloon() {
        this.func_77627_a(true);
        BlockDispenser.field_149943_a.func_82595_a((Object)this, (Object)new DispenserBehavior());
    }
    
    @Override
    public String getTexture(final int meta) {
        return "Balloon";
    }
    
    @Override
    public int getVariants() {
        return EnumColor.DYES.length;
    }
    
    @SideOnly(Side.CLIENT)
    public int getColorFromItemStack(final ItemStack stack, final int renderPass) {
        final EnumColor dye = this.getColor(stack);
        return (int)(dye.getColor(0) * 255.0f) << 16 | (int)(dye.getColor(1) * 255.0f) << 8 | (int)(dye.getColor(2) * 255.0f);
    }
    
    public EnumColor getColor(final ItemStack stack) {
        return EnumColor.DYES[stack.func_77952_i()];
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tabs, @Nonnull final NonNullList<ItemStack> list) {
        if (!this.func_194125_a(tabs)) {
            return;
        }
        for (int i = 0; i < EnumColor.DYES.length; ++i) {
            final EnumColor color = EnumColor.DYES[i];
            if (color != null) {
                final ItemStack stack = new ItemStack((Item)this);
                stack.func_77964_b(i);
                list.add((Object)stack);
            }
        }
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer entityplayer, @Nonnull final EnumHand hand) {
        final ItemStack itemstack = entityplayer.func_184586_b(hand);
        if (!world.field_72995_K) {
            final Pos3D pos = new Pos3D((hand == EnumHand.MAIN_HAND) ? -0.4 : 0.4, 0.0, 0.3).rotateYaw(entityplayer.field_70761_aq).translate(new Pos3D((Entity)entityplayer));
            world.func_72838_d((Entity)new EntityBalloon(world, pos.field_72450_a - 0.5, pos.field_72448_b - 0.25, pos.field_72449_c - 0.5, this.getColor(itemstack)));
        }
        if (!entityplayer.field_71075_bZ.field_75098_d) {
            itemstack.func_190918_g(1);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)itemstack);
    }
    
    @Nonnull
    public String func_77653_i(@Nonnull final ItemStack stack) {
        final EnumColor color = this.getColor(stack);
        String dyeName = color.getDyedName();
        if (LangUtils.canLocalize(this.func_77667_c(stack) + "." + color.dyeName)) {
            return LangUtils.localize(this.func_77667_c(stack) + "." + color.dyeName);
        }
        if (this.getColor(stack) == EnumColor.BLACK) {
            dyeName = EnumColor.DARK_GREY + color.getDyeName();
        }
        return dyeName + " " + LangUtils.localize("tooltip.balloon");
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!player.func_70093_af()) {
            return EnumActionResult.PASS;
        }
        final AxisAlignedBB bound = new AxisAlignedBB(pos, pos.func_177982_a(1, 3, 1));
        final List<EntityBalloon> balloonsNear = player.field_70170_p.func_72872_a((Class)EntityBalloon.class, bound);
        if (balloonsNear.size() > 0) {
            return EnumActionResult.FAIL;
        }
        if (world.func_180495_p(pos).func_177230_c().func_176200_f((IBlockAccess)world, pos)) {
            pos = pos.func_177977_b();
        }
        if (!world.isSideSolid(pos, EnumFacing.UP)) {
            return EnumActionResult.FAIL;
        }
        if (this.canReplace(world, pos.func_177984_a()) && this.canReplace(world, pos.func_177981_b(2))) {
            world.func_175698_g(pos.func_177984_a());
            world.func_175698_g(pos.func_177981_b(2));
            if (!world.field_72995_K) {
                world.func_72838_d((Entity)new EntityBalloon(world, new Coord4D(pos, world), this.getColor(stack)));
                stack.func_190918_g(1);
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.FAIL;
    }
    
    public boolean func_111207_a(final ItemStack stack, final EntityPlayer player, final EntityLivingBase entity, final EnumHand hand) {
        if (player.func_70093_af()) {
            if (!player.field_70170_p.field_72995_K) {
                final AxisAlignedBB bound = new AxisAlignedBB(entity.field_70165_t - 0.2, entity.field_70163_u - 0.5, entity.field_70161_v - 0.2, entity.field_70165_t + 0.2, entity.field_70163_u + entity.field_70131_O + 4.0, entity.field_70161_v + 0.2);
                final List<EntityBalloon> balloonsNear = player.field_70170_p.func_72872_a((Class)EntityBalloon.class, bound);
                for (final EntityBalloon balloon : balloonsNear) {
                    if (balloon.latchedEntity == entity) {
                        return true;
                    }
                }
                player.field_70170_p.func_72838_d((Entity)new EntityBalloon(entity, this.getColor(stack)));
                stack.func_190918_g(1);
            }
            return true;
        }
        return false;
    }
    
    private boolean canReplace(final World world, final BlockPos pos) {
        return world.func_175623_d(pos) || world.func_180495_p(pos).func_177230_c().func_176200_f((IBlockAccess)world, pos);
    }
    
    public class DispenserBehavior extends BehaviorDefaultDispenseItem
    {
        @Nonnull
        public ItemStack func_82487_b(final IBlockSource source, final ItemStack stack) {
            final Coord4D coord = new Coord4D(source.func_82615_a(), source.func_82617_b(), source.func_82616_c(), source.func_82618_k().field_73011_w.getDimension());
            final EnumFacing side = (EnumFacing)source.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a);
            final List<EntityLivingBase> entities = source.func_82618_k().func_72872_a((Class)EntityLivingBase.class, coord.offset(side).getBoundingBox());
            boolean latched = false;
            for (final EntityLivingBase entity : entities) {
                final AxisAlignedBB bound = new AxisAlignedBB(entity.field_70165_t - 0.2, entity.field_70163_u - 0.5, entity.field_70161_v - 0.2, entity.field_70165_t + 0.2, entity.field_70163_u + entity.field_70131_O + 4.0, entity.field_70161_v + 0.2);
                final List<EntityBalloon> balloonsNear = source.func_82618_k().func_72872_a((Class)EntityBalloon.class, bound);
                boolean hasBalloon = false;
                for (final EntityBalloon balloon : balloonsNear) {
                    if (balloon.latchedEntity == entity) {
                        hasBalloon = true;
                        break;
                    }
                }
                if (!hasBalloon) {
                    source.func_82618_k().func_72838_d((Entity)new EntityBalloon(entity, ItemBalloon.this.getColor(stack)));
                    latched = true;
                }
            }
            if (!latched) {
                Pos3D pos = new Pos3D(coord).translate(0.0, -0.5, 0.0);
                switch (side) {
                    case DOWN: {
                        pos = pos.translate(0.0, -2.5, 0.0);
                        break;
                    }
                    case UP: {
                        pos = pos.translate(0.0, 0.0, 0.0);
                        break;
                    }
                    case NORTH: {
                        pos = pos.translate(0.0, -1.0, -0.5);
                        break;
                    }
                    case SOUTH: {
                        pos = pos.translate(0.0, -1.0, 0.5);
                        break;
                    }
                    case WEST: {
                        pos = pos.translate(-0.5, -1.0, 0.0);
                        break;
                    }
                    case EAST: {
                        pos = pos.translate(0.5, -1.0, 0.0);
                        break;
                    }
                }
                if (!source.func_82618_k().field_72995_K) {
                    source.func_82618_k().func_72838_d((Entity)new EntityBalloon(source.func_82618_k(), pos.field_72450_a, pos.field_72448_b, pos.field_72449_c, ItemBalloon.this.getColor(stack)));
                }
            }
            stack.func_190918_g(1);
            return stack;
        }
    }
}
