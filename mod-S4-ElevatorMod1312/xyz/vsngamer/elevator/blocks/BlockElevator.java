// 
// Decompiled by Procyon v0.6.0
// 

package xyz.vsngamer.elevator.blocks;

import xyz.vsngamer.elevator.init.ModConfig;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import xyz.vsngamer.elevator.ElevatorModTab;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.block.Block;

public class BlockElevator extends Block
{
    public BlockElevator(final EnumDyeColor color) {
        super(Material.field_151580_n);
        this.func_149711_c(0.8f);
        this.func_149672_a(SoundType.field_185854_g);
        this.func_149647_a(ElevatorModTab.TAB);
        this.setRegistryName("elevatorid", "elevator_" + color.func_176610_l());
        this.func_149663_c("elevator_" + color.func_176610_l());
    }
    
    public boolean canCreatureSpawn(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EntityLiving.SpawnPlacementType type) {
        return ModConfig.serverConfig.mobSpawn && super.canCreatureSpawn(state, world, pos, type);
    }
}
