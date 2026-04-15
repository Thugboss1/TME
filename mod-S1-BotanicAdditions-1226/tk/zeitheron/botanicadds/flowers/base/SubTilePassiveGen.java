// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.flowers.base;

import vazkii.botania.common.block.ModBlocks;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import com.zeitheron.hammercore.net.IPacket;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import tk.zeitheron.botanicadds.net.PacketFXLine;
import com.zeitheron.hammercore.net.HCNet;
import net.minecraft.world.IBlockAccess;
import vazkii.botania.api.subtile.ISubTileContainer;
import net.minecraft.util.EnumFacing;
import vazkii.botania.api.subtile.SubTileGenerating;

public class SubTilePassiveGen extends SubTileGenerating
{
    public void onUpdate() {
        if (this.preventDecay()) {
            this.passiveDecayTicks = 0;
        }
        this.generateMana();
        if (this.voidShareMana()) {
            for (final EnumFacing dir : EnumFacing.field_176754_o) {
                final BlockPos tpos = this.getPos().func_177972_a(dir);
                final TileEntity tile = this.getWorld().func_175625_s(tpos);
                if (tile instanceof ISubTileContainer) {
                    final boolean rain = this.getClass().isAssignableFrom(((ISubTileContainer)tile).getSubTile().getClass());
                    if (rain && this.mana > 0) {
                        this.mana = Math.max(0, this.mana - 5);
                        if (!this.supertile.func_145831_w().field_72995_K && Math.random() <= 0.05000000074505806) {
                            final AxisAlignedBB aabb = this.getWorld().func_180495_p(this.getPos()).func_185900_c((IBlockAccess)this.getWorld(), this.getPos());
                            final AxisAlignedBB aabb2 = this.getWorld().func_180495_p(tpos).func_185900_c((IBlockAccess)this.getWorld(), tpos);
                            Vec3d start = getCenter(aabb);
                            Vec3d end = getCenter(aabb2);
                            start = start.func_72441_c(0.0, -0.48, 0.0).func_72441_c((double)this.getPos().func_177958_n(), (double)this.getPos().func_177956_o(), (double)this.getPos().func_177952_p());
                            end = end.func_72441_c(0.0, -0.48, 0.0).func_72441_c((double)tpos.func_177958_n(), (double)tpos.func_177956_o(), (double)tpos.func_177952_p());
                            HCNet.INSTANCE.sendToAllAround((IPacket)new PacketFXLine(start, end, 20, this.getColor()), new NetworkRegistry.TargetPoint(this.getWorld().field_73011_w.getDimension(), (double)this.getPos().func_177958_n(), (double)this.getPos().func_177956_o(), (double)this.getPos().func_177952_p(), 100.0));
                        }
                    }
                }
            }
        }
        super.onUpdate();
    }
    
    public static Vec3d getCenter(final AxisAlignedBB aabb) {
        return new Vec3d(aabb.field_72340_a + (aabb.field_72336_d - aabb.field_72340_a) * 0.5, aabb.field_72338_b + (aabb.field_72337_e - aabb.field_72338_b) * 0.5, aabb.field_72339_c + (aabb.field_72334_f - aabb.field_72339_c) * 0.5);
    }
    
    public void generateMana() {
    }
    
    public boolean preventDecay() {
        return true;
    }
    
    public boolean voidShareMana() {
        return true;
    }
    
    public boolean isPassiveFlower() {
        return true;
    }
    
    public boolean canGeneratePassively() {
        return false;
    }
    
    public boolean isOnSpecialSoil() {
        return this.getWorld().func_180495_p(this.getPos().func_177977_b()).func_177230_c() == ModBlocks.enchantedSoil;
    }
}
