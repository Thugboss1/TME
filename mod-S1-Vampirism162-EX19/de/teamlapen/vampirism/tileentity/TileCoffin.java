// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.tileentity;

import net.minecraft.util.SoundCategory;
import de.teamlapen.vampirism.core.ModSounds;
import net.minecraft.world.IBlockAccess;
import de.teamlapen.vampirism.blocks.BlockCoffin;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.network.NetworkManager;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.ITickable;
import net.minecraft.tileentity.TileEntity;

public class TileCoffin extends TileEntity implements ITickable
{
    public int lidPos;
    public int color;
    private boolean lastTickOccupied;
    
    public TileCoffin() {
        this.color = 15;
    }
    
    public void changeColor(final int color) {
        this.color = color;
        this.func_70296_d();
    }
    
    public AxisAlignedBB getRenderBoundingBox() {
        return new AxisAlignedBB((double)(this.field_174879_c.func_177958_n() - 4), (double)this.field_174879_c.func_177956_o(), (double)(this.field_174879_c.func_177952_p() - 4), (double)(this.field_174879_c.func_177958_n() + 4), (double)(this.field_174879_c.func_177956_o() + 2), (double)(this.field_174879_c.func_177952_p() + 4));
    }
    
    @Nullable
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.func_174877_v(), 1, this.func_189517_E_());
    }
    
    public NBTTagCompound func_189517_E_() {
        return this.func_189515_b(new NBTTagCompound());
    }
    
    public void func_70296_d() {
        super.func_70296_d();
        this.field_145850_b.func_184138_a(this.func_174877_v(), this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 3);
    }
    
    @SideOnly(Side.CLIENT)
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity packet) {
        this.func_145839_a(packet.func_148857_g());
    }
    
    public void func_145839_a(final NBTTagCompound par1NBTTagCompound) {
        super.func_145839_a(par1NBTTagCompound);
        this.color = par1NBTTagCompound.func_74762_e("color");
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }
    
    public void func_73660_a() {
        if (!this.func_145830_o() || !this.field_145850_b.field_72995_K || !BlockCoffin.isHead((IBlockAccess)this.field_145850_b, this.field_174879_c)) {
            return;
        }
        final boolean occupied = BlockCoffin.isOccupied((IBlockAccess)this.field_145850_b, this.field_174879_c);
        if (this.lastTickOccupied != occupied) {
            this.field_145850_b.func_184134_a((double)this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o() + 0.5, (double)this.field_174879_c.func_177952_p(), ModSounds.coffin_lid, SoundCategory.BLOCKS, 0.5f, this.field_145850_b.field_73012_v.nextFloat() * 0.1f + 0.9f, true);
            this.lastTickOccupied = occupied;
        }
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        final NBTTagCompound nbt = super.func_189515_b(compound);
        nbt.func_74768_a("color", this.color);
        return nbt;
    }
}
