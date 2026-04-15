// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import net.minecraft.util.DamageSource;
import net.minecraft.entity.projectile.EntityArrow;
import de.teamlapen.vampirism.api.entity.vampire.IVampireMob;
import de.teamlapen.vampirism.core.ModBlocks;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.api.items.IEntityCrossbowArrow;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import de.teamlapen.vampirism.config.Balance;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.entity.EntityCrossbowArrow;
import de.teamlapen.vampirism.api.items.IVampirismCrossbowArrow;

public class ItemCrossbowArrow extends VampirismItem implements IVampirismCrossbowArrow<EntityCrossbowArrow>
{
    private static final String regName = "crossbow_arrow";
    
    @Nonnull
    public static EnumArrowType getType(@Nonnull final ItemStack stack) {
        if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("type")) {
            final String type = stack.func_77978_p().func_74779_i("type");
            for (final EnumArrowType enumType : EnumArrowType.values()) {
                if (enumType.name.equals(type)) {
                    return enumType;
                }
            }
        }
        return EnumArrowType.NORMAL;
    }
    
    @Nonnull
    public static ItemStack setType(@Nonnull final ItemStack stack, final EnumArrowType type) {
        final NBTTagCompound nbt = stack.func_77942_o() ? stack.func_77978_p() : new NBTTagCompound();
        nbt.func_74778_a("type", type.name);
        stack.func_77982_d(nbt);
        return stack;
    }
    
    public ItemCrossbowArrow() {
        super("crossbow_arrow");
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        final EnumArrowType type = getType(stack);
        if (type != EnumArrowType.NORMAL) {
            tooltip.add(UtilLib.translate("item.vampirism.crossbow_arrow." + type.name + ".tooltip"));
        }
    }
    
    @Override
    public EntityCrossbowArrow createEntity(final ItemStack stack, final World world, final EntityPlayer player, final double heightOffset, final double centerOffset, final boolean rightHand) {
        final EntityCrossbowArrow entity = EntityCrossbowArrow.createWithShooter(world, (EntityLivingBase)player, heightOffset, centerOffset, rightHand, stack);
        final EnumArrowType type = getType(stack);
        entity.func_70239_b(type.baseDamage * Balance.general.CROSSBOW_ARROW_DAMAGE_MULT);
        if (type == EnumArrowType.SPITFIRE) {
            entity.func_70015_d(100);
        }
        return entity;
    }
    
    public String func_77653_i(final ItemStack stack) {
        final EnumArrowType type = getType(stack);
        if (type != EnumArrowType.NORMAL) {
            return UtilLib.translate("item.vampirism.crossbow_arrow." + type.name + ".name");
        }
        return super.func_77653_i(stack);
    }
    
    public ItemStack getStack(final EnumArrowType type) {
        return setType(new ItemStack((Item)this), type);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (final EnumArrowType type : EnumArrowType.values()) {
                items.add((Object)setType(new ItemStack((Item)this), type));
            }
        }
    }
    
    @Override
    public boolean isBurning(final ItemStack arrow) {
        final EnumArrowType type = getType(arrow);
        return type == EnumArrowType.SPITFIRE;
    }
    
    @Override
    public boolean isCanBeInfinite(final ItemStack stack) {
        final EnumArrowType type = getType(stack);
        return type != EnumArrowType.VAMPIRE_KILLER && type != EnumArrowType.SPITFIRE;
    }
    
    @Override
    public void onHitBlock(final ItemStack arrow, final BlockPos blockPos, final IEntityCrossbowArrow arrowEntity, final Entity shootingEntity) {
        final EntityCrossbowArrow entity = (EntityCrossbowArrow)arrowEntity;
        final EnumArrowType type = getType(arrow);
        if (type == EnumArrowType.SPITFIRE) {
            for (int dx = -1; dx < 2; ++dx) {
                for (int dy = -2; dy < 2; ++dy) {
                    for (int dz = -1; dz < 2; ++dz) {
                        final BlockPos pos = blockPos.func_177982_a(dx, dy, dz);
                        if ((entity.func_130014_f_().func_180495_p(pos).func_185904_a() == Material.field_151579_a || entity.func_130014_f_().func_180495_p(pos).func_177230_c().func_176200_f((IBlockAccess)entity.func_130014_f_(), pos)) && entity.func_130014_f_().func_180495_p(pos.func_177977_b()).func_185913_b() && entity.getRNG().nextInt(4) != 0) {
                            entity.func_130014_f_().func_175656_a(pos, ModBlocks.alchemical_fire.func_176223_P());
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public void onHitEntity(final ItemStack arrow, final EntityLivingBase entity, final IEntityCrossbowArrow arrowEntity, final Entity shootingEntity) {
        final EnumArrowType type = getType(arrow);
        if (type == EnumArrowType.VAMPIRE_KILLER && entity instanceof IVampireMob) {
            final float max = entity.func_110138_aP();
            if (max < Balance.general.ARROW_VAMPIRE_KILLER_MAX_HEALTH) {
                entity.func_70097_a(DamageSource.func_76353_a((EntityArrow)arrowEntity, shootingEntity), max);
            }
        }
    }
    
    public enum EnumArrowType
    {
        NORMAL("normal", 2.0, 16777215), 
        VAMPIRE_KILLER("vampire_killer", 0.5, 7995507), 
        SPITFIRE("spitfire", 0.5, 16720401);
        
        public final int color;
        final String name;
        final double baseDamage;
        
        private EnumArrowType(final String name, final double baseDamage, final int color) {
            this.name = name;
            this.baseDamage = baseDamage;
            this.color = color;
        }
    }
}
