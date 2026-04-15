// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.blocks.tiles;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.network.NetworkManager;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.item.EntityEnderPearl;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTBase;
import net.minecraft.block.properties.IProperty;
import noppes.npcs.blocks.BlockBorder;
import noppes.npcs.CustomItems;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.AxisAlignedBB;
import noppes.npcs.controllers.data.Availability;
import net.minecraft.util.ITickable;
import com.google.common.base.Predicate;

public class TileBorder extends TileNpcEntity implements Predicate, ITickable
{
    public Availability availability;
    public AxisAlignedBB boundingbox;
    public int rotation;
    public int height;
    public String message;
    
    public TileBorder() {
        this.availability = new Availability();
        this.rotation = 0;
        this.height = 10;
        this.message = "availability.areaNotAvailble";
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.readExtraNBT(compound);
        if (this.func_145831_w() != null) {
            this.func_145831_w().func_175656_a(this.func_174877_v(), CustomItems.border.func_176223_P().func_177226_a((IProperty)BlockBorder.ROTATION, (Comparable)this.rotation));
        }
    }
    
    public void readExtraNBT(final NBTTagCompound compound) {
        this.availability.readFromNBT(compound.func_74775_l("BorderAvailability"));
        this.rotation = compound.func_74762_e("BorderRotation");
        this.height = compound.func_74762_e("BorderHeight");
        this.message = compound.func_74779_i("BorderMessage");
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        this.writeExtraNBT(compound);
        return super.func_189515_b(compound);
    }
    
    public void writeExtraNBT(final NBTTagCompound compound) {
        compound.func_74782_a("BorderAvailability", (NBTBase)this.availability.writeToNBT(new NBTTagCompound()));
        compound.func_74768_a("BorderRotation", this.rotation);
        compound.func_74768_a("BorderHeight", this.height);
        compound.func_74778_a("BorderMessage", this.message);
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        final AxisAlignedBB box = new AxisAlignedBB((double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), (double)(this.field_174879_c.func_177958_n() + 1), (double)(this.field_174879_c.func_177956_o() + this.height + 1), (double)(this.field_174879_c.func_177952_p() + 1));
        final List<Entity> list = this.field_145850_b.func_175647_a((Class)Entity.class, box, (Predicate)this);
        for (final Entity entity : list) {
            if (entity instanceof EntityEnderPearl) {
                final EntityEnderPearl pearl = (EntityEnderPearl)entity;
                if (!(pearl.func_85052_h() instanceof EntityPlayer) || this.availability.isAvailable((EntityPlayer)pearl.func_85052_h())) {
                    continue;
                }
                entity.field_70128_L = true;
            }
            else {
                final EntityPlayer player = (EntityPlayer)entity;
                if (this.availability.isAvailable(player)) {
                    continue;
                }
                BlockPos pos2 = new BlockPos((Vec3i)this.field_174879_c);
                if (this.rotation == 2) {
                    pos2 = pos2.func_177968_d();
                }
                else if (this.rotation == 0) {
                    pos2 = pos2.func_177978_c();
                }
                else if (this.rotation == 1) {
                    pos2 = pos2.func_177974_f();
                }
                else if (this.rotation == 3) {
                    pos2 = pos2.func_177976_e();
                }
                while (!this.field_145850_b.func_175623_d(pos2)) {
                    pos2 = pos2.func_177984_a();
                }
                player.func_70634_a(pos2.func_177958_n() + 0.5, (double)pos2.func_177956_o(), pos2.func_177952_p() + 0.5);
                if (this.message.isEmpty()) {
                    continue;
                }
                player.func_146105_b((ITextComponent)new TextComponentTranslation(this.message, new Object[0]), true);
            }
        }
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.handleUpdateTag(pkt.func_148857_g());
    }
    
    public void handleUpdateTag(final NBTTagCompound compound) {
        this.rotation = compound.func_74762_e("Rotation");
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.field_174879_c, 0, this.func_189517_E_());
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound compound = new NBTTagCompound();
        compound.func_74768_a("x", this.field_174879_c.func_177958_n());
        compound.func_74768_a("y", this.field_174879_c.func_177956_o());
        compound.func_74768_a("z", this.field_174879_c.func_177952_p());
        compound.func_74768_a("Rotation", this.rotation);
        return compound;
    }
    
    public boolean isEntityApplicable(final Entity var1) {
        return var1 instanceof EntityPlayerMP || var1 instanceof EntityEnderPearl;
    }
    
    public boolean apply(final Object ob) {
        return this.isEntityApplicable((Entity)ob);
    }
}
