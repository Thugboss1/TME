// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.light;

import cofh.thermaldynamics.multiblock.MultiBlockGrid;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.network.PacketBase;
import cofh.thermaldynamics.duct.Attachment;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import cofh.core.util.helpers.ServerHelper;
import javax.annotation.Nonnull;
import cofh.thermaldynamics.duct.tiles.DuctToken;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import cofh.thermaldynamics.duct.tiles.DuctUnit;

public class DuctUnitLight extends DuctUnit<DuctUnitLight, GridLight, Void>
{
    private static final Void[] voids;
    boolean lit;
    private static DuctUnitLight lightingUpdate;
    
    @Override
    protected Void[] createTileCache() {
        return DuctUnitLight.voids;
    }
    
    @Override
    protected DuctUnitLight[] createDuctCache() {
        return new DuctUnitLight[6];
    }
    
    public DuctUnitLight(final TileGrid parent, final Duct duct) {
        super(parent, duct);
        this.lit = false;
    }
    
    @Override
    public boolean isInputTile(@Nullable final TileEntity tile, final byte side) {
        final BlockPos offset = this.pos().func_177972_a(EnumFacing.field_82609_l[side]);
        return this.world().func_175667_e(offset) && this.world().func_180495_p(offset).func_185897_m();
    }
    
    @Nonnull
    @Override
    public DuctToken<DuctUnitLight, GridLight, Void> getToken() {
        return DuctToken.LIGHT;
    }
    
    @Override
    public GridLight createGrid() {
        return new GridLight(this.world());
    }
    
    @Override
    public boolean canConnectToOtherDuct(final DuctUnit<DuctUnitLight, GridLight, Void> adjDuct, final byte side, final byte oppositeSide) {
        return true;
    }
    
    @Nullable
    @Override
    public Void cacheTile(@Nonnull final TileEntity tile, final byte side) {
        return null;
    }
    
    @Override
    public int getLightValue() {
        if (this.isLit()) {
            return 15 - ((DuctUnitLight.lightingUpdate != null && DuctUnitLight.lightingUpdate != this) ? 1 : 0);
        }
        return 0;
    }
    
    protected void updateLighting() {
        DuctUnitLight.lightingUpdate = this;
        this.parent.updateLighting();
        DuctUnitLight.lightingUpdate = null;
    }
    
    public boolean isLit() {
        return (ServerHelper.isClientWorld(this.world()) || this.grid == null) ? this.lit : ((GridLight)this.grid).lit;
    }
    
    @Override
    public void onPlaced(final EntityLivingBase living, final ItemStack stack) {
        super.onPlaced(living, stack);
        if (ServerHelper.isServerWorld(this.world())) {
            this.lit = this.world().func_175640_z(this.pos());
        }
    }
    
    @Override
    public void onNeighborBlockChange() {
        super.onNeighborBlockChange();
        if (ServerHelper.isClientWorld(this.world())) {
            return;
        }
        this.lit = false;
        final EnumFacing[] valid_directions = EnumFacing.field_82609_l;
        for (int i = 0; !this.lit && i < valid_directions.length; ++i) {
            final Attachment attachment = this.parent.getAttachment(i);
            if (attachment == null || !attachment.shouldRSConnect()) {
                final EnumFacing dir = valid_directions[i];
                this.lit = this.world().func_175709_b(this.pos().func_177972_a(dir), dir);
            }
        }
        if (this.grid != null && ((GridLight)this.grid).lit != this.lit) {
            ((GridLight)this.grid).upToDate = false;
        }
    }
    
    @Override
    public void writeToTilePacket(final PacketBase packet) {
        packet.addBool(this.lit || (this.grid != null && ((GridLight)this.grid).lit));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void handleTilePacket(final PacketBase payload) {
        super.handleTilePacket(payload);
        final boolean b = payload.getBool();
        if (b != this.lit) {
            this.lit = b;
            this.checkLight();
        }
    }
    
    @Override
    public TextureAtlasSprite getBaseIcon() {
        return super.getBaseIcon();
    }
    
    public void checkLight() {
        this.updateLighting();
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        super.writeToNBT(nbt);
        nbt.func_74757_a("isLit", this.lit);
        return nbt;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        super.readFromNBT(nbt);
        this.lit = nbt.func_74767_n("isLit");
    }
    
    static {
        voids = new Void[6];
        DuctUnitLight.lightingUpdate = null;
    }
}
