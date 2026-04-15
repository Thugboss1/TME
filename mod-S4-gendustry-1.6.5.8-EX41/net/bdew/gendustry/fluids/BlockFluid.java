// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.fluids;

import scala.collection.mutable.StringBuilder;
import net.minecraft.block.material.Material;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fluids.Fluid;
import scala.reflect.ScalaSignature;
import net.minecraftforge.fluids.BlockFluidClassic;

@ScalaSignature(bytes = "\u0006\u0001-3A!\u0001\u0002\u0001\u0017\tQ!\t\\8dW\u001acW/\u001b3\u000b\u0005\r!\u0011A\u00024mk&$7O\u0003\u0002\u0006\r\u0005Iq-\u001a8ekN$(/\u001f\u0006\u0003\u000f!\tAA\u00193fo*\t\u0011\"A\u0002oKR\u001c\u0001a\u0005\u0002\u0001\u0019A\u0011Q\"E\u0007\u0002\u001d)\u00111a\u0004\u0006\u0003!!\ta\"\\5oK\u000e\u0014\u0018M\u001a;g_J<W-\u0003\u0002\u0013\u001d\t\t\"\t\\8dW\u001acW/\u001b3DY\u0006\u001c8/[2\t\u0011Q\u0001!Q1A\u0005\u0002U\tQA\u001a7vS\u0012,\u0012A\u0006\t\u0003\u001b]I!\u0001\u0007\b\u0003\u000b\u0019cW/\u001b3\t\u0011i\u0001!\u0011!Q\u0001\nY\taA\u001a7vS\u0012\u0004\u0003\u0002\u0003\u000f\u0001\u0005\u000b\u0007I\u0011A\u000f\u0002\u0011=<h.S2p]N,\u0012A\b\t\u0003?\tj\u0011\u0001\t\u0006\u0002C\u0005)1oY1mC&\u00111\u0005\t\u0002\b\u0005>|G.Z1o\u0011!)\u0003A!A!\u0002\u0013q\u0012!C8x]&\u001bwN\\:!\u0011\u00159\u0003\u0001\"\u0001)\u0003\u0019a\u0014N\\5u}Q\u0019\u0011f\u000b\u0017\u0011\u0005)\u0002Q\"\u0001\u0002\t\u000bQ1\u0003\u0019\u0001\f\t\u000bq1\u0003\u0019\u0001\u0010\t\u000b9\u0002A\u0011I\u0018\u0002\u0017\r\fg\u000eR5ta2\f7-\u001a\u000b\u0004=AJ\u0004\"B\u0019.\u0001\u0004\u0011\u0014!B<pe2$\u0007CA\u001a8\u001b\u0005!$BA\u00196\u0015\t1\u0004\"A\u0005nS:,7M]1gi&\u0011\u0001\b\u000e\u0002\r\u0013\ncwnY6BG\u000e,7o\u001d\u0005\u0006u5\u0002\raO\u0001\u0004a>\u001c\bC\u0001\u001fB\u001b\u0005i$B\u0001 @\u0003\u0011i\u0017\r\u001e5\u000b\u0005\u0001+\u0014\u0001B;uS2L!AQ\u001f\u0003\u0011\tcwnY6Q_NDQ\u0001\u0012\u0001\u0005B\u0015\u000b!\u0003Z5ta2\f7-Z%g!>\u001c8/\u001b2mKR\u0019aD\u0012&\t\u000bE\u001a\u0005\u0019A$\u0011\u0005MB\u0015BA%5\u0005\u00159vN\u001d7e\u0011\u0015Q4\t1\u0001<\u0001")
public class BlockFluid extends BlockFluidClassic
{
    private final Fluid fluid;
    private final boolean ownIcons;
    
    public Fluid fluid() {
        return this.fluid;
    }
    
    public boolean ownIcons() {
        return this.ownIcons;
    }
    
    public boolean canDisplace(final IBlockAccess world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        return !state.func_177230_c().func_149688_o(state).func_76224_d() && super.canDisplace(world, pos);
    }
    
    public boolean displaceIfPossible(final World world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        return !state.func_177230_c().func_149688_o(state).func_76224_d() && super.displaceIfPossible(world, pos);
    }
    
    public BlockFluid(final Fluid fluid, final boolean ownIcons) {
        this.fluid = fluid;
        this.ownIcons = ownIcons;
        super(fluid, Material.field_151586_h);
        this.setRegistryName("gendustry", fluid.getName());
        this.func_149663_c(new StringBuilder().append((Object)"gendustry.").append((Object)fluid.getName()).toString());
    }
}
