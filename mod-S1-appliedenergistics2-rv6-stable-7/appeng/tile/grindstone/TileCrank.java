// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.grindstone;

import java.util.List;
import java.util.Collections;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import appeng.util.Platform;
import appeng.api.implementations.tiles.ICrankable;
import net.minecraft.util.ITickable;
import appeng.helpers.ICustomCollision;
import appeng.tile.AEBaseTile;

public class TileCrank extends AEBaseTile implements ICustomCollision, ITickable
{
    private final int ticksPerRotation = 18;
    private float visibleRotation;
    private int charge;
    private int hits;
    private int rotation;
    
    public TileCrank() {
        this.visibleRotation = 0.0f;
        this.charge = 0;
        this.hits = 0;
        this.rotation = 0;
    }
    
    public void func_73660_a() {
        if (this.rotation > 0) {
            final float visibleRotation = this.getVisibleRotation();
            final int n = 360;
            this.getClass();
            this.setVisibleRotation(visibleRotation - n / 18);
            ++this.charge;
            final int charge = this.charge;
            this.getClass();
            if (charge >= 18) {
                final int charge2 = this.charge;
                this.getClass();
                this.charge = charge2 - 18;
                final ICrankable g = this.getGrinder();
                if (g != null) {
                    g.applyTurn();
                }
            }
            --this.rotation;
        }
    }
    
    private ICrankable getGrinder() {
        if (Platform.isClient()) {
            return null;
        }
        final EnumFacing grinder = this.getUp().func_176734_d();
        final TileEntity te = this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(grinder));
        if (te instanceof ICrankable) {
            return (ICrankable)te;
        }
        return null;
    }
    
    @Override
    protected boolean readFromStream(final ByteBuf data) throws IOException {
        final boolean c = super.readFromStream(data);
        this.rotation = data.readInt();
        return c;
    }
    
    @Override
    protected void writeToStream(final ByteBuf data) throws IOException {
        super.writeToStream(data);
        data.writeInt(this.rotation);
    }
    
    @Override
    public void setOrientation(final EnumFacing inForward, final EnumFacing inUp) {
        super.setOrientation(inForward, inUp);
        final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        this.func_145838_q().func_189540_a(state, this.field_145850_b, this.field_174879_c, state.func_177230_c(), this.field_174879_c);
    }
    
    @Override
    public boolean requiresTESR() {
        return true;
    }
    
    public boolean power() {
        if (Platform.isClient()) {
            return false;
        }
        if (this.rotation < 3) {
            final ICrankable g = this.getGrinder();
            if (g != null) {
                if (g.canTurn()) {
                    this.hits = 0;
                    final int rotation = this.rotation;
                    this.getClass();
                    this.rotation = rotation + 18;
                    this.markForUpdate();
                    return true;
                }
                ++this.hits;
                if (this.hits > 10) {
                    this.field_145850_b.func_175655_b(this.field_174879_c, false);
                }
            }
        }
        return false;
    }
    
    @Override
    public Iterable<AxisAlignedBB> getSelectedBoundingBoxesFromPool(final World w, final BlockPos pos, final Entity thePlayer, final boolean b) {
        final double xOff = -0.15 * this.getUp().func_82601_c();
        final double yOff = -0.15 * this.getUp().func_96559_d();
        final double zOff = -0.15 * this.getUp().func_82599_e();
        return Collections.singletonList(new AxisAlignedBB(xOff + 0.15, yOff + 0.15, zOff + 0.15, xOff + 0.85, yOff + 0.85, zOff + 0.85));
    }
    
    @Override
    public void addCollidingBlockToList(final World w, final BlockPos pos, final AxisAlignedBB bb, final List<AxisAlignedBB> out, final Entity e) {
        final double xOff = -0.15 * this.getUp().func_82601_c();
        final double yOff = -0.15 * this.getUp().func_96559_d();
        final double zOff = -0.15 * this.getUp().func_82599_e();
        out.add(new AxisAlignedBB(xOff + 0.15, yOff + 0.15, zOff + 0.15, xOff + 0.85, yOff + 0.85, zOff + 0.85));
    }
    
    public float getVisibleRotation() {
        return this.visibleRotation;
    }
    
    private void setVisibleRotation(final float visibleRotation) {
        this.visibleRotation = visibleRotation;
    }
}
