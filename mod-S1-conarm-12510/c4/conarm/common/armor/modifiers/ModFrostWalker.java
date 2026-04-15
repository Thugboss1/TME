// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers;

import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.EntityLiving;
import c4.conarm.common.armor.traits.ArmorTraits;
import slimeknights.tconstruct.library.modifiers.IToolMod;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.block.Block;
import net.minecraft.util.EnumFacing;
import c4.conarm.common.ConstructsRegistry;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockLiquid;
import net.minecraft.init.Blocks;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.enchantment.EnchantmentFrostWalker;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import slimeknights.tconstruct.library.utils.ModifierTagHolder;
import net.minecraft.world.World;
import c4.conarm.common.armor.utils.ArmorHelper;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import c4.conarm.lib.modifiers.ArmorModifierTrait;

public class ModFrostWalker extends ArmorModifierTrait
{
    public ModFrostWalker() {
        super("frostwalker", 39321, 2, 0);
    }
    
    @Override
    public float onHurt(final ItemStack armor, final EntityPlayer player, final DamageSource source, final float damage, final float newDamage, final LivingHurtEvent evt) {
        if (source == DamageSource.field_190095_e) {
            ArmorHelper.damageArmor(armor, source, 3, player);
            evt.setCanceled(true);
        }
        return newDamage;
    }
    
    public void onArmorTick(final ItemStack armor, final World world, final EntityPlayer player) {
        if (!world.field_72995_K) {
            final ModifierTagHolder modtag = ModifierTagHolder.getModifier(armor, this.identifier);
            final PositionData data = (PositionData)modtag.getTagData((Class)PositionData.class);
            if (data.pos.func_177958_n() != player.func_180425_c().func_177958_n() || data.pos.func_177952_p() != player.func_180425_c().func_177952_p()) {
                final NBTTagCompound tag = TinkerUtil.getModifierTag(armor, this.getIdentifier());
                final int level = ModifierNBT.readTag(tag).level;
                EnchantmentFrostWalker.func_185266_a((EntityLivingBase)player, world, player.func_180425_c(), level);
                if (level > 1) {
                    magmatizeNearby((EntityLivingBase)player, world, player.func_180425_c());
                }
                data.pos = player.func_180425_c();
                modtag.save();
            }
        }
    }
    
    public static void magmatizeNearby(final EntityLivingBase entity, final World worldIn, final BlockPos pos) {
        final float f = 2.0f;
        final BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos(0, 0, 0);
        for (final BlockPos.MutableBlockPos blockpos$mutableblockpos2 : BlockPos.func_177975_b(pos.func_177963_a((double)(-f), -1.0, (double)(-f)), pos.func_177963_a((double)f, -1.0, (double)f))) {
            if (blockpos$mutableblockpos2.func_177957_d(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v) <= f * f) {
                blockpos$mutableblockpos.func_181079_c(blockpos$mutableblockpos2.func_177958_n(), blockpos$mutableblockpos2.func_177956_o() + 1, blockpos$mutableblockpos2.func_177952_p());
                final IBlockState iblockstate = worldIn.func_180495_p((BlockPos)blockpos$mutableblockpos);
                if (iblockstate.func_185904_a() != Material.field_151579_a) {
                    continue;
                }
                final IBlockState iblockstate2 = worldIn.func_180495_p((BlockPos)blockpos$mutableblockpos2);
                if (iblockstate2.func_185904_a() != Material.field_151587_i || (iblockstate2.func_177230_c() != Blocks.field_150353_l && iblockstate2.func_177230_c() != Blocks.field_150356_k) || (int)iblockstate2.func_177229_b((IProperty)BlockLiquid.field_176367_b) != 0 || !worldIn.func_190527_a((Block)ConstructsRegistry.softObsidian, (BlockPos)blockpos$mutableblockpos2, false, EnumFacing.DOWN, (Entity)null)) {
                    continue;
                }
                final IBlockState state = ConstructsRegistry.softObsidian.func_176223_P();
                worldIn.func_175656_a((BlockPos)blockpos$mutableblockpos2, state);
                worldIn.func_175684_a(blockpos$mutableblockpos2.func_185334_h(), (Block)ConstructsRegistry.softObsidian, MathHelper.func_76136_a(entity.func_70681_au(), 60, 120));
            }
        }
    }
    
    public boolean canApplyTogether(final IToolMod otherModifier) {
        return !otherModifier.getIdentifier().equals(ArmorTraits.autoforge.getIdentifier()) && super.canApplyTogether(otherModifier);
    }
    
    @Override
    public boolean canApplyCustom(final ItemStack stack) {
        return EntityLiving.func_184640_d(stack) == EntityEquipmentSlot.FEET && super.canApplyCustom(stack);
    }
    
    public static class PositionData extends ModifierNBT
    {
        public BlockPos pos;
        
        public void read(final NBTTagCompound tag) {
            super.read(tag);
            this.pos = new BlockPos(tag.func_74769_h("x"), tag.func_74769_h("y"), tag.func_74769_h("z"));
        }
        
        public void write(final NBTTagCompound tag) {
            super.write(tag);
            tag.func_74768_a("x", this.pos.func_177958_n());
            tag.func_74768_a("y", this.pos.func_177956_o());
            tag.func_74768_a("z", this.pos.func_177952_p());
        }
    }
}
