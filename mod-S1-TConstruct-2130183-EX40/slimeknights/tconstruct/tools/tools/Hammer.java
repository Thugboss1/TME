// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.tools;

import slimeknights.tconstruct.library.materials.HeadMaterialStats;
import slimeknights.tconstruct.library.materials.HandleMaterialStats;
import slimeknights.tconstruct.library.tools.ToolNBT;
import slimeknights.tconstruct.library.utils.ToolHelper;
import com.google.common.collect.ImmutableList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import slimeknights.tconstruct.library.client.particle.Particles;
import slimeknights.tconstruct.TConstruct;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import java.util.List;
import slimeknights.tconstruct.library.materials.Material;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import slimeknights.tconstruct.library.tinkering.Category;
import slimeknights.tconstruct.library.tools.IToolPart;
import slimeknights.tconstruct.tools.TinkerTools;
import slimeknights.tconstruct.library.tinkering.PartMaterialType;

public class Hammer extends Pickaxe
{
    public static final float DURABILITY_MODIFIER = 2.5f;
    
    public Hammer() {
        super(new PartMaterialType[] { PartMaterialType.handle(TinkerTools.toughToolRod), PartMaterialType.head(TinkerTools.hammerHead), PartMaterialType.head(TinkerTools.largePlate), PartMaterialType.head(TinkerTools.largePlate) });
        this.addCategory(Category.WEAPON);
    }
    
    @Override
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            this.addDefaultSubItems((List<ItemStack>)subItems, new Material[0]);
            this.addInfiTool((List<ItemStack>)subItems, "InfiMiner");
        }
    }
    
    @Override
    public float miningSpeedModifier() {
        return 0.4f;
    }
    
    @Override
    public float damagePotential() {
        return 1.2f;
    }
    
    @Override
    public double attackSpeed() {
        return 0.800000011920929;
    }
    
    @Override
    public boolean dealDamage(final ItemStack stack, final EntityLivingBase player, final Entity entity, float damage) {
        if (entity instanceof EntityLivingBase && ((EntityLivingBase)entity).func_70668_bt() == EnumCreatureAttribute.UNDEAD) {
            damage += 3 + TConstruct.random.nextInt(4);
        }
        final boolean hit = super.dealDamage(stack, player, entity, damage);
        if (hit && this.readyForSpecialAttack(player)) {
            TinkerTools.proxy.spawnAttackParticle(Particles.HAMMER_ATTACK, (Entity)player, 0.8);
        }
        return hit;
    }
    
    @Override
    public ImmutableList<BlockPos> getAOEBlocks(final ItemStack stack, final World world, final EntityPlayer player, final BlockPos origin) {
        return ToolHelper.calcAOEBlocks(stack, world, player, origin, 3, 3, 1);
    }
    
    @Override
    public int[] getRepairParts() {
        return new int[] { 1, 2, 3 };
    }
    
    @Override
    public float getRepairModifierForPart(final int index) {
        return (index == 1) ? 2.5f : 1.5f;
    }
    
    public ToolNBT buildTagData(final List<Material> materials) {
        final HandleMaterialStats handle = materials.get(0).getStatsOrUnknown("handle");
        final HeadMaterialStats head = materials.get(1).getStatsOrUnknown("head");
        final HeadMaterialStats plate1 = materials.get(2).getStatsOrUnknown("head");
        final HeadMaterialStats plate2 = materials.get(3).getStatsOrUnknown("head");
        final ToolNBT data = new ToolNBT();
        data.head(head, head, plate1, plate2);
        data.handle(handle);
        data.harvestLevel = head.harvestLevel;
        final ToolNBT toolNBT = data;
        toolNBT.durability *= (int)2.5f;
        return data;
    }
}
