// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.tools;

import slimeknights.tconstruct.library.tools.ToolNBT;
import java.util.List;
import slimeknights.tconstruct.library.client.particle.Particles;
import net.minecraft.entity.Entity;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import slimeknights.tconstruct.library.utils.ToolHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemAxe;
import net.minecraft.block.state.IBlockState;
import slimeknights.tconstruct.library.tinkering.Category;
import slimeknights.tconstruct.library.tools.IToolPart;
import slimeknights.tconstruct.tools.TinkerTools;
import slimeknights.tconstruct.library.tinkering.PartMaterialType;
import net.minecraft.block.material.Material;
import com.google.common.collect.ImmutableSet;
import slimeknights.tconstruct.library.tools.AoeToolCore;

public class Hatchet extends AoeToolCore
{
    public static final ImmutableSet<Material> effective_materials;
    
    public Hatchet() {
        this(new PartMaterialType[] { PartMaterialType.handle(TinkerTools.toolRod), PartMaterialType.head(TinkerTools.axeHead), PartMaterialType.extra(TinkerTools.binding) });
    }
    
    protected Hatchet(final PartMaterialType... requiredComponents) {
        super(requiredComponents);
        this.addCategory(Category.HARVEST);
        this.addCategory(Category.WEAPON);
        this.setHarvestLevel("axe", 0);
    }
    
    @Override
    public boolean isEffective(final IBlockState state) {
        return Hatchet.effective_materials.contains((Object)state.func_185904_a()) || ItemAxe.field_150917_c.contains(state.func_177230_c());
    }
    
    @Override
    public float damagePotential() {
        return 1.1f;
    }
    
    @Override
    public double attackSpeed() {
        return 1.100000023841858;
    }
    
    @Override
    public float knockback() {
        return 1.3f;
    }
    
    @Override
    public float func_150893_a(final ItemStack stack, final IBlockState state) {
        if (state.func_177230_c().func_149688_o(state) == Material.field_151584_j) {
            return ToolHelper.calcDigSpeed(stack, state);
        }
        return super.func_150893_a(stack, state);
    }
    
    @Override
    public void afterBlockBreak(final ItemStack stack, final World world, final IBlockState state, final BlockPos pos, final EntityLivingBase player, int damage, final boolean wasEffective) {
        if (state.func_177230_c().isLeaves(state, (IBlockAccess)world, pos)) {
            damage = 0;
        }
        super.afterBlockBreak(stack, world, state, pos, player, damage, wasEffective);
    }
    
    @Override
    public boolean dealDamage(final ItemStack stack, final EntityLivingBase player, final Entity entity, final float damage) {
        final boolean hit = super.dealDamage(stack, player, entity, damage);
        if (hit && this.readyForSpecialAttack(player)) {
            TinkerTools.proxy.spawnAttackParticle(Particles.HATCHET_ATTACK, (Entity)player, 0.8);
        }
        return hit;
    }
    
    public boolean canDisableShield(final ItemStack stack, final ItemStack shield, final EntityLivingBase entity, final EntityLivingBase attacker) {
        return true;
    }
    
    @Override
    protected ToolNBT buildTagData(final List<slimeknights.tconstruct.library.materials.Material> materials) {
        final ToolNBT buildDefaultTag;
        final ToolNBT data = buildDefaultTag = this.buildDefaultTag(materials);
        buildDefaultTag.attack += 0.5f;
        return data;
    }
    
    static {
        effective_materials = ImmutableSet.of((Object)Material.field_151575_d, (Object)Material.field_151582_l, (Object)Material.field_151585_k, (Object)Material.field_151572_C, (Object)Material.field_151570_A);
    }
}
