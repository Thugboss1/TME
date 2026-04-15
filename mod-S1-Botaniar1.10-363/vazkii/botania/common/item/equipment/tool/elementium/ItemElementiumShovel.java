// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.tool.elementium;

import java.util.Arrays;
import net.minecraft.block.state.IBlockState;
import vazkii.botania.common.item.ModItems;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec3i;
import net.minecraft.block.BlockFalling;
import net.minecraft.entity.Entity;
import vazkii.botania.common.item.equipment.tool.ToolCommons;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.block.material.Material;
import java.util.List;
import vazkii.botania.common.item.equipment.tool.manasteel.ItemManasteelShovel;

public class ItemElementiumShovel extends ItemManasteelShovel
{
    public static final List<Material> materialsShovel;
    
    public ItemElementiumShovel() {
        super(BotaniaAPI.elementiumToolMaterial, "elementiumShovel");
    }
    
    public boolean onBlockStartBreak(final ItemStack stack, final BlockPos pos, final EntityPlayer player) {
        final World world = player.field_70170_p;
        final Material mat = world.func_180495_p(pos).func_185904_a();
        if (!ToolCommons.materialsShovel.contains(mat)) {
            return false;
        }
        final RayTraceResult block = ToolCommons.raytraceFromEntity(world, (Entity)player, true, 10.0);
        if (block == null) {
            return false;
        }
        final Block blk = world.func_180495_p(pos).func_177230_c();
        if (blk instanceof BlockFalling) {
            ToolCommons.removeBlocksInIteration(player, stack, world, pos, new Vec3i(0, -12, 0), new Vec3i(1, 12, 1), state -> state.func_177230_c() == blk, false);
        }
        return false;
    }
    
    @Override
    public boolean func_82789_a(final ItemStack toRepair, @Nonnull final ItemStack repairBy) {
        return (repairBy.func_77973_b() == ModItems.manaResource && repairBy.func_77952_i() == 7) || super.func_82789_a(toRepair, repairBy);
    }
    
    static {
        materialsShovel = Arrays.asList(Material.field_151577_b, Material.field_151578_c, Material.field_151595_p, Material.field_151597_y, Material.field_151596_z, Material.field_151571_B);
    }
}
