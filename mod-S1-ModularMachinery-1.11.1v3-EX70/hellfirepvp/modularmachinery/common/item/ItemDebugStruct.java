// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.item;

import hellfirepvp.modularmachinery.common.machine.DynamicMachine;
import net.minecraft.tileentity.TileEntity;
import hellfirepvp.modularmachinery.common.util.BlockArray;
import java.util.List;
import java.util.Map;
import net.minecraft.block.properties.IProperty;
import hellfirepvp.modularmachinery.common.block.BlockController;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import hellfirepvp.modularmachinery.common.tiles.TileMachineController;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import hellfirepvp.modularmachinery.common.CommonProxy;
import net.minecraft.item.Item;

public class ItemDebugStruct extends Item
{
    public ItemDebugStruct() {
        this.func_77625_d(1);
        this.func_77637_a(CommonProxy.creativeTabModularMachinery);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (worldIn.field_72995_K) {
            return EnumActionResult.SUCCESS;
        }
        final TileEntity te = worldIn.func_175625_s(pos);
        if (te != null && te instanceof TileMachineController) {
            final DynamicMachine dm = ((TileMachineController)te).getBlueprintMachine();
            if (dm != null) {
                BlockArray pattern = dm.getPattern();
                if (pattern != null) {
                    EnumFacing face = EnumFacing.NORTH;
                    player.func_145747_a((ITextComponent)new TextComponentString("Attempting structure matching:"));
                    player.func_145747_a((ITextComponent)new TextComponentString("Structure is facing: " + ((EnumFacing)worldIn.func_180495_p(pos).func_177229_b((IProperty)BlockController.FACING)).name()));
                    DynamicMachine.ModifierReplacementMap replacements = dm.getModifiersAsMatchingReplacements();
                    do {
                        if (face == worldIn.func_180495_p(pos).func_177229_b((IProperty)BlockController.FACING)) {
                            final BlockPos mismatch = pattern.getRelativeMismatchPosition(worldIn, pos, replacements);
                            if (mismatch != null) {
                                player.func_145747_a((ITextComponent)new TextComponentString("Failed at relative position: " + mismatch.toString()));
                            }
                        }
                        face = face.func_176735_f();
                        pattern = pattern.rotateYCCW();
                        replacements = replacements.rotateYCCW();
                    } while (face != EnumFacing.NORTH);
                }
            }
        }
        return EnumActionResult.SUCCESS;
    }
}
