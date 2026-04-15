// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.block;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u00014A!\u0001\u0002\u0001\u0017\t\t\u0012\n^3n\u00052|7m[&fKB$\u0015\r^1\u000b\u0005\r!\u0011!\u00022m_\u000e\\'BA\u0003\u0007\u0003\ra\u0017N\u0019\u0006\u0003\u000f!\tAA\u00193fo*\t\u0011\"A\u0002oKR\u001c\u0001a\u0005\u0002\u0001\u0019A\u0011QBD\u0007\u0002\u0005%\u0011qB\u0001\u0002\u0011\u0013R,WN\u00117pG.$vn\u001c7uSBD\u0001\"\u0005\u0001\u0003\u0002\u0003\u0006IAE\u0001\u0002EB\u00111cF\u0007\u0002))\u00111!\u0006\u0006\u0003-!\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0005a!\"!\u0002\"m_\u000e\\\u0007\"\u0002\u000e\u0001\t\u0003Y\u0012A\u0002\u001fj]&$h\b\u0006\u0002\u001d;A\u0011Q\u0002\u0001\u0005\u0006#e\u0001\rA\u0005\u0005\u0006?\u0001!\t\u0005I\u0001\ra2\f7-\u001a\"m_\u000e\\\u0017\t\u001e\u000b\u000bC\u001dz\u0003hP%P)ZC\u0006C\u0001\u0012&\u001b\u0005\u0019#\"\u0001\u0013\u0002\u000bM\u001c\u0017\r\\1\n\u0005\u0019\u001a#a\u0002\"p_2,\u0017M\u001c\u0005\u0006Qy\u0001\r!K\u0001\u0006gR\f7m\u001b\t\u0003U5j\u0011a\u000b\u0006\u0003YU\tA!\u001b;f[&\u0011af\u000b\u0002\n\u0013R,Wn\u0015;bG.DQ\u0001\r\u0010A\u0002E\na\u0001\u001d7bs\u0016\u0014\bC\u0001\u001a7\u001b\u0005\u0019$B\u0001\u00195\u0015\t)T#\u0001\u0004f]RLG/_\u0005\u0003oM\u0012A\"\u00128uSRL\b\u000b\\1zKJDQ!\u000f\u0010A\u0002i\nQa^8sY\u0012\u0004\"aO\u001f\u000e\u0003qR!!O\u000b\n\u0005yb$!B,pe2$\u0007\"\u0002!\u001f\u0001\u0004\t\u0015a\u00019pgB\u0011!iR\u0007\u0002\u0007*\u0011A)R\u0001\u0005[\u0006$\bN\u0003\u0002G+\u0005!Q\u000f^5m\u0013\tA5I\u0001\u0005CY>\u001c7\u000eU8t\u0011\u0015Qe\u00041\u0001L\u0003\u0011\u0019\u0018\u000eZ3\u0011\u00051kU\"A#\n\u00059+%AC#ok64\u0015mY5oO\")\u0001K\ba\u0001#\u0006!\u0001.\u001b;Y!\t\u0011#+\u0003\u0002TG\t)a\t\\8bi\")QK\ba\u0001#\u0006!\u0001.\u001b;Z\u0011\u00159f\u00041\u0001R\u0003\u0011A\u0017\u000e\u001e.\t\u000bes\u0002\u0019\u0001.\u0002\u00119,wo\u0015;bi\u0016\u0004\"a\u00170\u000e\u0003qS!!\u0018\u000b\u0002\u000bM$\u0018\r^3\n\u0005}c&aC%CY>\u001c7n\u0015;bi\u0016\u0004")
public class ItemBlockKeepData extends ItemBlockTooltip
{
    private final Block b;
    
    public boolean placeBlockAt(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final IBlockState newState) {
        boolean b;
        if (super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, newState)) {
            if (!world.field_72995_K && this.b instanceof BlockKeepData) {
                ((BlockKeepData)this.b).restoreTileEntity(world, pos, stack, player);
            }
            b = true;
        }
        else {
            b = false;
        }
        return b;
    }
    
    public ItemBlockKeepData(final Block b) {
        super(this.b = b);
    }
}
