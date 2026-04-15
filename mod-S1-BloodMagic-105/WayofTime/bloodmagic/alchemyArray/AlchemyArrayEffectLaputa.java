// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.alchemyArray;

import net.minecraft.nbt.NBTTagCompound;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import WayofTime.bloodmagic.util.Utils;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import WayofTime.bloodmagic.event.TeleposeEvent;
import WayofTime.bloodmagic.tile.TileAlchemyArray;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;

public class AlchemyArrayEffectLaputa extends AlchemyArrayEffect
{
    public static final int TELEPOSE_DELAY = 4;
    private BlockPos currentPos;
    private int radius;
    private int teleportHeightOffset;
    
    public AlchemyArrayEffectLaputa(final String key) {
        super(key);
        this.currentPos = BlockPos.field_177992_a;
        this.radius = -1;
        this.teleportHeightOffset = 5;
    }
    
    @Override
    public boolean update(final TileEntity tile, final int ticksActive) {
        if (ticksActive < 100) {
            return false;
        }
        final World world = tile.func_145831_w();
        if (this.radius == -1) {
            ((TileAlchemyArray)tile).setItemDrop(false);
            this.radius = this.getRandomRadius(world.field_73012_v);
            this.teleportHeightOffset = this.getRandomHeightOffset(world.field_73012_v);
            this.currentPos = new BlockPos(-this.radius, -this.radius, -this.radius);
        }
        final BlockPos pos = tile.func_174877_v();
        if (world.field_72995_K) {
            return false;
        }
        int j = -this.radius;
        int i = -this.radius;
        int k = -this.radius;
        if (this.currentPos != null) {
            j = this.currentPos.func_177956_o();
            i = this.currentPos.func_177958_n();
            k = this.currentPos.func_177952_p();
        }
        int checks = 0;
        final int maxChecks = 100;
        if (j <= this.radius) {
            while (i <= this.radius) {
                while (k <= this.radius) {
                    if (i == 0 && j == 0 && k == 0) {
                        ++k;
                    }
                    else {
                        if (++checks >= maxChecks) {
                            this.currentPos = new BlockPos(i, j, k);
                            return false;
                        }
                        if (this.checkIfSphere((float)this.radius, (float)i, (float)j, (float)k)) {
                            final BlockPos newPos = pos.func_177982_a(i, j, k);
                            final BlockPos offsetPos = newPos.func_177981_b(this.teleportHeightOffset);
                            final IBlockState state = world.func_180495_p(newPos);
                            final TeleposeEvent event = new TeleposeEvent(world, newPos, world, offsetPos);
                            if (state.func_185887_b(world, newPos) > 0.0f && !MinecraftForge.EVENT_BUS.post((Event)event) && Utils.swapLocations(event.initalWorld, event.initialBlockPos, event.finalWorld, event.finalBlockPos)) {
                                ++k;
                                this.currentPos = new BlockPos(i, j, k);
                                return false;
                            }
                        }
                        ++k;
                    }
                }
                ++i;
                k = -this.radius;
            }
            ++j;
            i = -this.radius;
            this.currentPos = new BlockPos(i, j, k);
            return false;
        }
        return true;
    }
    
    public boolean checkIfSphere(final float radius, final float xOff, final float yOff, final float zOff) {
        final float possOffset = 0.5f;
        return xOff * xOff + yOff * yOff + zOff * zOff <= (radius + possOffset) * (radius + possOffset);
    }
    
    public int getRandomRadius(final Random rand) {
        return rand.nextInt(5) + 4;
    }
    
    public int getRandomHeightOffset(final Random rand) {
        return this.radius * 2 + 1 + rand.nextInt(5);
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74768_a("radius", this.radius);
        tag.func_74768_a("teleportHeightOffset", this.teleportHeightOffset);
        tag.func_74768_a("xCoord", this.currentPos.func_177958_n());
        tag.func_74768_a("yCoord", this.currentPos.func_177956_o());
        tag.func_74768_a("zCoord", this.currentPos.func_177952_p());
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.radius = tag.func_74762_e("radius");
        this.teleportHeightOffset = tag.func_74762_e("teleportHeightOffset");
        this.currentPos = new BlockPos(tag.func_74762_e("xCoord"), tag.func_74762_e("yCoord"), tag.func_74762_e("zCoord"));
    }
    
    @Override
    public AlchemyArrayEffect getNewCopy() {
        return new AlchemyArrayEffectLaputa(this.key);
    }
}
